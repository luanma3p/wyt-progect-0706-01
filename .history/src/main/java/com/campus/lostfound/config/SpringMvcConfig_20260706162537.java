/*
 * @Author: 王雅婷 1730884267@qq.com
 * @Date: 2026-07-06 16:25:31
 * @LastEditors: 王雅婷 1730884267@qq.com
 * @LastEditTime: 2026-07-06 16:25:35
 * @FilePath: \wyt-progect-0706-01\src\main\java\com\campus\lostfound\config\SpringMvcConfig.java
 * @Description: 这是默认设置,请设置`customMade`, 打开koroFileHeader查看配置 进行设置: https://github.com/OBKoro1/koro1FileHeader/wiki/%E9%85%8D%E7%BD%AE
 */
package com.campus.lostfound.config;

import org.springframework.context.annotation.ComponentScan;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.servlet.config.annotation.EnableWebMvc;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurerAdapter;

@Configuration
@ComponentScan(basePackages = {"com.campus.lostfound.controller"})
@EnableWebMvc
public class SpringMvcConfig extends WebMvcConfigurerAdapter {
}