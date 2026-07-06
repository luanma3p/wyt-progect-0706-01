/*
 * @Author: 王雅婷 1730884267@qq.com
 * @Date: 2026-07-06 16:25:37
 * @LastEditors: 王雅婷 1730884267@qq.com
 * @LastEditTime: 2026-07-06 16:25:39
 * @FilePath: \wyt-progect-0706-01\src\main\java\com\campus\lostfound\config\MyBatisConfig.java
 * @Description: 这是默认设置,请设置`customMade`, 打开koroFileHeader查看配置 进行设置: https://github.com/OBKoro1/koro1FileHeader/wiki/%E9%85%8D%E7%BD%AE
 */
package com.campus.lostfound.config;

import org.mybatis.spring.SqlSessionFactoryBean;
import org.mybatis.spring.annotation.MapperScan;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import javax.sql.DataSource;

@Configuration
@MapperScan("com.campus.lostfound.mapper")
public class MyBatisConfig {

    @Autowired
    private DataSource dataSource;

    @Bean
    public SqlSessionFactoryBean sqlSessionFactory() {
        SqlSessionFactoryBean sqlSessionFactoryBean = new SqlSessionFactoryBean();
        sqlSessionFactoryBean.setDataSource(dataSource);
        sqlSessionFactoryBean.setConfigLocation("classpath:mybatis/mybatis-config.xml");
        sqlSessionFactoryBean.setMapperLocations(
                org.springframework.core.io.ClassPathResource("classpath:mapper/*.xml"));
        return sqlSessionFactoryBean;
    }
}