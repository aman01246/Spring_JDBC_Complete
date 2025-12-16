package com.bank_account;

import javax.sql.DataSource;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.PropertySource;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.namedparam.NamedParameterJdbcTemplate;
import org.springframework.jdbc.datasource.DriverManagerDataSource;

@Configuration
@ComponentScan(basePackages = "com.bank_account")
@PropertySource(value = "db.properties")
public class BankConfig {
	
	@Value("${jdbc.driver}")
	private String driver;
	
	@Value("${db.url}")
	private String url;
	
	@Value("${db.username}")
	private String username;
	
	@Value("${db.password}")
	private String password;
	
	@Bean
	public DataSource dataSource() {
		return new DriverManagerDataSource(url, username, password);
	}
	
	@Bean 
	public NamedParameterJdbcTemplate jdbcTemplate () {
		return new NamedParameterJdbcTemplate(dataSource());
	}
	
}
