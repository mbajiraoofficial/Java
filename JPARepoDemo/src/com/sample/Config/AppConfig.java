package com.sample.Config;

import java.util.Properties;


import javax.sql.DataSource;

import org.springframework.context.annotation.*;
import org.springframework.data.jpa.repository.config.EnableJpaRepositories;
import org.springframework.jdbc.datasource.DriverManagerDataSource;
import org.springframework.orm.jpa.JpaTransactionManager;
import org.springframework.orm.jpa.LocalContainerEntityManagerFactoryBean;
import org.springframework.orm.jpa.vendor.HibernateJpaVendorAdapter;
import org.springframework.transaction.annotation.EnableTransactionManagement;


import jakarta.persistence.EntityManagerFactory;

@Configuration
@ComponentScan(basePackages = "com.sample")
@EnableTransactionManagement
@EnableJpaRepositories(basePackages = "com.sample.Repos")
public class AppConfig {

	@Bean
	public DataSource getDataSource()
	{
		DriverManagerDataSource ds=new DriverManagerDataSource();
		ds.setUrl("jdbc:mysql://localhost:3306/springjdbcDB");
		ds.setUsername("root");
		ds.setPassword("123456");
		ds.setDriverClassName("com.mysql.cj.jdbc.Driver");				
		return ds;
	}
	
	@Bean
	public LocalContainerEntityManagerFactoryBean entityManagerFactory(DataSource ds) {
	    LocalContainerEntityManagerFactoryBean emf = new LocalContainerEntityManagerFactoryBean();
	    emf.setDataSource(ds);
	    emf.setPackagesToScan("com.sample.Models");
	    emf.setJpaVendorAdapter(new HibernateJpaVendorAdapter());

	    Properties props = new Properties();
	    props.setProperty("hibernate.dialect", "org.hibernate.dialect.MySQLDialect");
	    props.setProperty("hibernate.hbm2ddl.auto", "update");
	    emf.setJpaProperties(props);

	    return emf;
	}
	
	@Bean
	public JpaTransactionManager transactionManager(EntityManagerFactory emf)
	{
		return new JpaTransactionManager(emf);
	}
	

	
}
