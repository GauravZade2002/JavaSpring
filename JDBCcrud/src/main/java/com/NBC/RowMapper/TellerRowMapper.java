package com.NBC.RowMapper;

import java.sql.ResultSet;
import java.sql.SQLException;

import org.springframework.jdbc.core.RowMapper;

import com.NBC.Entity.Teller;

public class TellerRowMapper implements RowMapper<Teller> {

	@Override
	public Teller mapRow(ResultSet rs, int rowNum) throws SQLException {
		// TODO Auto-generated method stub
		Teller tlr = new Teller();
		tlr.setTeller_id(rs.getInt("teller_id"));
		tlr.setTeller_name(rs.getString("teller_name"));
		tlr.setUsertpe(rs.getInt("usertype"));
		tlr.setCapable(rs.getInt("capable"));
		
		return tlr;
	}

	

}
