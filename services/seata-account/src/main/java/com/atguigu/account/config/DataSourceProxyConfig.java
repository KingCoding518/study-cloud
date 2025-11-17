package com.atguigu.account.config;

import com.zaxxer.hikari.HikariDataSource;
import org.apache.seata.rm.datasource.DataSourceProxy;
import org.springframework.boot.autoconfigure.jdbc.DataSourceProperties;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import javax.sql.DataSource;

/**
 * @Author: KingCoding
 * @Date: 2025/11/17
 * @Description:
 */

@Configuration
public class DataSourceProxyConfig {

    @Bean
    public DataSource dataSource(DataSourceProperties dataSourceProperties) {
        // 创建真实的数据源
        HikariDataSource hikariDataSource = dataSourceProperties
                .initializeDataSourceBuilder()
                .type(HikariDataSource.class)
                .build();

        // 返回代理数据源
        return new DataSourceProxy(hikariDataSource);
    }
}
