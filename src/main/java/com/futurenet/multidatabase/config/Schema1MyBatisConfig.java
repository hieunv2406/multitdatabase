package com.futurenet.multidatabase.config;

import javax.sql.DataSource;
import org.apache.ibatis.session.SqlSessionFactory;
import org.mybatis.spring.SqlSessionFactoryBean;
import org.mybatis.spring.SqlSessionTemplate;
import org.mybatis.spring.annotation.MapperScan;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
@MapperScan(
    basePackages = "com.futurenet.multidatabase.mapper.schema1",
    sqlSessionFactoryRef = "schema1SqlSessionFactory")
public class Schema1MyBatisConfig {
  @Bean(name = "schema1SqlSessionFactory")
  public SqlSessionFactory schema1SqlSessionFactory(
      @Qualifier("schema1DataSource") DataSource dataSource) throws Exception {
    SqlSessionFactoryBean bean = new SqlSessionFactoryBean();
    bean.setDataSource(dataSource);
    return bean.getObject();
  }

  @Bean(name = "schema1SqlSessionTemplate")
  public SqlSessionTemplate schema1SqlSessionTemplate(
      @Qualifier("schema1SqlSessionFactory") SqlSessionFactory sqlSessionFactory) {
    return new SqlSessionTemplate(sqlSessionFactory);
  }
}
