package com.NBC.JDBCcrud;

import java.util.ArrayList;
import java.util.List;

import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;
import org.springframework.jdbc.core.JdbcTemplate;

import com.NBC.Entity.Teller;
import com.NBC.Resources.SpringConfig;
import com.NBC.RowMapper.TellerRowMapper;

/**
 * Hello world!
 */
public class App {
    public static void main(String[] args) {
        ApplicationContext context = new AnnotationConfigApplicationContext(SpringConfig.class);
        JdbcTemplate jdbccon= (JdbcTemplate) context.getBean(JdbcTemplate.class);
        String insquery = "insert into teller values(?,?,?,?)";
        
        //int res = jdbccon.update(query,21,"vishal sir ",1,16);
        String upquery="update teller set teller_name=? where teller_id=?";
        
        String delQuery = "delete from teller where teller_id=? ";
        int res = jdbccon.update(delQuery,21);
        if(res>=1) {
        	System.out.println("delete success");
        }
        
        
        TellerRowMapper tmp = new TellerRowMapper();
        
        List<Teller> tlrlist = jdbccon.query("select * from teller", tmp);
        for(Teller t : tlrlist) {
        	System.out.println(t);
        }
        
    }
}
