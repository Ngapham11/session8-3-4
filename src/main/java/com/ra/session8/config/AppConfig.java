package com.ra.session8.config;

import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.context.annotation.Configuration;
import org.springframework.jdbc.datasource.DriverManagerDataSource;
import org.springframework.orm.jpa.JpaTransactionManager;
import org.springframework.orm.jpa.JpaVendorAdapter;
import org.springframework.orm.jpa.LocalContainerEntityManagerFactoryBean;
import org.springframework.orm.jpa.vendor.HibernateJpaVendorAdapter;
import org.springframework.transaction.PlatformTransactionManager;
import org.springframework.transaction.annotation.EnableTransactionManagement;
import org.springframework.web.multipart.commons.CommonsMultipartResolver;
import org.springframework.web.servlet.ViewResolver;
import org.springframework.web.servlet.config.annotation.EnableWebMvc;
import org.springframework.web.servlet.view.InternalResourceViewResolver;

import javax.persistence.EntityManager;
import javax.persistence.EntityManagerFactory;
import javax.sql.DataSource;
import java.util.Properties;

@Configuration/*Đánh dấu đây là một class cấu hình*/
@EnableWebMvc/* Đây là để kích hoạt các tính năng của Spring MVC*/
@ComponentScan(basePackages = {"com.ra.session8"})
@EnableTransactionManagement/* Kích hoạt cho phép quản lý giao dich, tức la dùng được @Transaction*/
public class AppConfig {
/*1.--------Cấu hình ViewResolver-------*/
    @Bean
    public ViewResolver viewResolver(){
        InternalResourceViewResolver resolver=new InternalResourceViewResolver();
        resolver.setPrefix("/WEB-INF/views/");
        resolver.setSuffix(".jsp");
        resolver.setContentType("text/html;charset=UTF-8");
        return resolver;
    }
/*2.------Cấu hình kết nối với Database------*/
    @Bean
   public DataSource dataSource(){
        DriverManagerDataSource dataSource=new DriverManagerDataSource();
        dataSource.setDriverClassName("com.mysql.jdbc.Driver");
        dataSource.setUrl("jdbc:mysql://localhost:3306/session8?createDatabaseIfNotExist=true");
        dataSource.setUsername("root");
        dataSource.setPassword("12345678");
        return dataSource;
    }
/*3.------- Cấu hình cơ chế hoạt động của Hibernate------*/
    @Bean
    public Properties additionalProperties(){
        Properties prop=new Properties();
        //Nói cho hibernate biết loại cơ sở dữ liệu ,à mình đang dùng là MySQL8
        prop.setProperty("hibernate.dialect","org.hibernate.dialect.MySQL8Dialect");
        //Hiển thị các câu Sql đang thực thi, giúp debug dễ hơn
        prop.setProperty("hibernate.show_sql","true");
        //Giúp cập nhật nếu entity ở java có thay đổi, nhưng không xóa dữ liệu
        prop.setProperty("hibernate.hbm2ddl.auto","update");
        return prop;
    }
/*4.---------Cấu hình cho entityManagerFacctory---------*/
    @Bean
    //để tạo các entityManager
    public LocalContainerEntityManagerFactoryBean entityManagerFactoryBean(){
        //Tạo đối tượng EntityManager để thao tác CRUD*
        LocalContainerEntityManagerFactoryBean entityManagerFactoryBean=new LocalContainerEntityManagerFactoryBean();
        // Giúp EntityManager biết kết nối với database nào*
        entityManagerFactoryBean.setDataSource(dataSource());
        //Giúp EntityManager biết đi vào packages nào *
        entityManagerFactoryBean.setPackagesToScan("com.ra.session8.model");
        //Dùng Hibernate làm công cụ triển khai cụ thể*
        JpaVendorAdapter vendorAdapter=new HibernateJpaVendorAdapter();
        // Gắn vendorAdapter vào để hibernate xử lý việc dịch các lệnh JPA sang SQL cụ thể*/
        entityManagerFactoryBean.setJpaVendorAdapter(vendorAdapter);
        //Truyền các cấu hình xử lý của Hibernate vào*
        entityManagerFactoryBean.setJpaProperties(additionalProperties());
        return entityManagerFactoryBean;
    }
/*5.-------Cấu hình cho entityManager-------*/
    @Bean
    @Qualifier(value = "entityManager")
    public EntityManager entityManager(EntityManagerFactory entityManagerFactory){
        return entityManagerFactory.createEntityManager();
    }

    @Bean
/*6.--------Cấu hình cho transaction--------*/
    public PlatformTransactionManager transactionManager(EntityManagerFactory entityManagerFactory){
        JpaTransactionManager transactionManager=new JpaTransactionManager();
        transactionManager.setEntityManagerFactory(entityManagerFactory);
        return transactionManager;
    }
/*7.--------Cấu hình uploadFile--------*/
    @Bean
    public CommonsMultipartResolver multipartResolver(){
        CommonsMultipartResolver multipartResolver=new CommonsMultipartResolver();
        multipartResolver.setMaxUploadSize(5*1024*1024);
        return multipartResolver;
    }
    /*-------Cấu hình hỗ trợ tiếng việt---------*/

}
