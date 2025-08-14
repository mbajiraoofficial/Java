package com.sample.Config;

import org.springframework.context.annotation.*;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.datasource.DriverManagerDataSource;

import com.sample.DAO.UsersDAO;
import com.sample.DAO.UsersDAOImpl;
import com.sample.DAO.UsersDAOImpl2;

@Configuration
@ComponentScan(basePackages = "com.sample")
public class AppConfig {
	
	@Bean
	public JdbcTemplate getJdbcTemplate()
	{
		DriverManagerDataSource ds=new DriverManagerDataSource();
		ds.setDriverClassName("com.mysql.cj.jdbc.Driver");
		ds.setUrl("jdbc:mysql://localhost:3306/springjdbcDB");
		ds.setUsername("root");
		ds.setPassword("123456");
		return new JdbcTemplate(ds);
	}
	
	@Bean
	@Primary
	public UsersDAO getUserBean()
	{
		return new UsersDAOImpl();
	}
	
}
