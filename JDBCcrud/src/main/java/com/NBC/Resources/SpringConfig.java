package com.NBC.Resources;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.datasource.DriverManagerDataSource;

@Configuration
public class SpringConfig {
	@Bean
	public DriverManagerDataSource mydatasource() {
		
		DriverManagerDataSource dts = new DriverManagerDataSource();
		dts.setDriverClassName("com.mysql.cj.jdbc.Driver");
//		com.mysql.cj.jdbc.Driver

		dts.setUrl("jdbc:mysql://localhost:3306/nbc");
		dts.setUsername("gaurav");
		dts.setPassword("password");
		return dts;
	}
	
	@Bean
	public JdbcTemplate myjdbctemplate() {
		JdbcTemplate jdbctemp = new JdbcTemplate();
		jdbctemp.setDataSource(mydatasource());
		return jdbctemp;
	}
}
