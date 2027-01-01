package com.hendisantika.springboothibernate.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import tools.jackson.databind.JacksonModule;
import tools.jackson.datatype.hibernate7.Hibernate7Module;

/**
 * Created by IntelliJ IDEA.
 * Project : spring-boot-hibernate
 * User: hendisantika
 * Email: hendisantika@gmail.com
 * Telegram : @hendisantika34
 * Date: 2019-01-11
 * Time: 05:43
 * To change this template use File | Settings | File Templates.
 */
@Configuration
public class HibernateJacksonConfig {

    @Bean
    public JacksonModule hibernateModule() {
        return new Hibernate7Module();
    }
}