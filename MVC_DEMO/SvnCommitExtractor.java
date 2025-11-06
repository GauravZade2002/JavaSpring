import java.io.*;
import java.nio.charset.StandardCharsets;
import java.util.*;
import java.util.regex.*;

public class SvnCommitExtractor {

    static class CommitInfo {
        String crNumber;
        String revision;
        String txnNumber;
        String path;
        String fileName;

        CommitInfo(String crNumber, String revision, String txnNumber, String path, String fileName) {
            this.crNumber = crNumber;
            this.revision = revision;
            this.txnNumber = txnNumber;
            this.path = path;
            this.fileName = fileName;
        }
    }

    public static void main(String[] args) {
        try {
            BufferedReader console = new BufferedReader(new InputStreamReader(System.in));
            System.out.print("Enter SVN revision number: ");
            String revision = console.readLine().trim();

            // Run svn log -v -r <rev>
            String logOutput = runCommand(Arrays.asList("svn", "log", "-v", "-r", revision));

            // 1) Parse CRNumber and Txn number from the regular commit message (first line that contains "||")
            String crNumber = "UNKNOWN";
            String txnNumber = "UNKNOWN";
            boolean inMessageSection = false;
            for (String line : logOutput.split("\\r?\\n")) {
                if (line.contains("||")) {
                    String[] parts = line.split("\\|\\|");
                    if (parts.length >= 2) {
                        crNumber = parts[0].trim();
                        txnNumber = parts[1].trim();
                    }
                    break;
                }
            }

            // 2) Extract Changed paths section
            // We look for lines that typically appear like:
            //    A /trunk/New folder/New Text Document.txt
            // or
            //    M /trunk/some path (from /trunk/oldpath:123)
            // We'll capture the action letter and the path, and strip any " (from ...)" suffix.
            Pattern changedLine = Pattern.compile("^\\s*([A-Z])\\s+(.*)$");
            Pattern fromSuffix = Pattern.compile("^(.*)\\s+\\(from\\s+.*\\)$", Pattern.CASE_INSENSITIVE);

            List<CommitInfo> entries = new ArrayList<>();
            boolean inChangedPaths = false;

            for (String rawLine : logOutput.split("\\r?\\n")) {
                String line = rawLine;
                // Mark entering the changed paths block
                if (line.trim().equalsIgnoreCase("Changed paths:")) {
                    inChangedPaths = true;
                    continue;
                }
                // empty line or separator ends the changed paths block
                if (inChangedPaths && (line.trim().isEmpty() || line.startsWith("------------------------------------------------------------------------"))) {
                    inChangedPaths = false;
                }

                if (inChangedPaths) {
                    Matcher m = changedLine.matcher(line);
                    if (m.matches()) {
                        String action = m.group(1);
                        String pathPart = m.group(2).trim();

                        // strip " (from ...)" if present
                        Matcher m2 = fromSuffix.matcher(pathPart);
                        if (m2.matches()) {
                            pathPart = m2.group(1).trim();
                        }

                        // Normalize path: ensure it starts with '/'
                        if (!pathPart.startsWith("/")) {
                            // sometimes svn prints relative paths; make it absolute-like by prefixing '/'
                            pathPart = "/" + pathPart;
                        }

                        // Now compute parent path and file name
                        boolean isDir = pathPart.endsWith("/");
                        String withoutTrailing = isDir ? pathPart.substring(0, pathPart.length() - 1) : pathPart;

                        int lastSlash = withoutTrailing.lastIndexOf('/');
                        String parentPath;
                        String fileName;
                        if (lastSlash <= 0) { // e.g. "/file" or "/" root
                            parentPath = "/";
                            fileName = withoutTrailing.startsWith("/") ? withoutTrailing.substring(1) : withoutTrailing;
                        } else {
                            parentPath = withoutTrailing.substring(0, lastSlash + 1); // include trailing slash
                            if (!parentPath.startsWith("/")) parentPath = "/" + parentPath;
                            fileName = withoutTrailing.substring(lastSlash + 1);
                        }

                        // Ensure parentPath ends with '/'
                        if (!parentPath.endsWith("/")) parentPath = parentPath + "/";

                        // For root, represent as "/"
                        if (parentPath.equals("")) parentPath = "/";

                        entries.add(new CommitInfo(crNumber, revision, txnNumber, parentPath, fileName));
                    }
                }
            }

            // If no changed paths were found, optionally fall back to parsing names from log output lines (not recommended)
            if (entries.isEmpty()) {
                System.out.println("Warning: no 'Changed paths' lines detected in svn log -v output. Ensure the revision exists and has changed paths.");
            }

            // Write to file
            String excelFile = crNumber + ".xls";
            try (BufferedWriter writer = new BufferedWriter(
                    new OutputStreamWriter(new FileOutputStream(excelFile), StandardCharsets.UTF_8))) {
                writer.write("CRNumber\tRevision number\tTxn number\tPath\tFile name");
                writer.newLine();
                for (CommitInfo c : entries) {
                    writer.write(String.join("\t",
                            safe(c.crNumber),
                            safe(c.revision),
                            safe(c.txnNumber),
                            safe(c.path),
                            safe(c.fileName)));
                    writer.newLine();
                }
            }

            System.out.println("✅ Excel file created: " + excelFile);

        } catch (IOException ex) {
            System.err.println("Error: " + ex.getMessage());
            ex.printStackTrace();
        }
    }

    // run external command with ProcessBuilder and return stdout as string
    private static String runCommand(List<String> command) throws IOException {
        ProcessBuilder pb = new ProcessBuilder(command);
        pb.redirectErrorStream(true);
        Process proc = pb.start();
        StringBuilder out = new StringBuilder();
        try (BufferedReader br = new BufferedReader(new InputStreamReader(proc.getInputStream(), StandardCharsets.UTF_8))) {
            String line;
            while ((line = br.readLine()) != null) {
                out.append(line).append("\n");
            }
        }
        try { proc.waitFor(); } catch (InterruptedException ignored) {}
        return out.toString();
    }

    private static String safe(String s) {
        return s == null ? "" : s;
    }
}
