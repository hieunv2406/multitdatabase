package com.futurenet.multidatabase.config;

import javax.sql.DataSource;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.boot.jdbc.DataSourceBuilder;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class DataSourceConfig {
  @Bean(name = "schema1DataSource")
  @ConfigurationProperties(prefix = "spring.datasource.schema1")
  public DataSource schema1DataSource() {
    return DataSourceBuilder.create().build();
  }

  @Bean(name = "schema2DataSource")
  @ConfigurationProperties(prefix = "spring.datasource.schema2")
  public DataSource schema2DataSource() {
    return DataSourceBuilder.create().build();
  }
}
