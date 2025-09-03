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
    basePackages = "com.futurenet.multidatabase.mapper.schema2",
    sqlSessionFactoryRef = "schema2SqlSessionFactory")
public class Schema2MyBatisConfig {
  @Bean(name = "schema2SqlSessionFactory")
  public SqlSessionFactory schema2SqlSessionFactory(
      @Qualifier("schema2DataSource") DataSource dataSource) throws Exception {
    SqlSessionFactoryBean bean = new SqlSessionFactoryBean();
    bean.setDataSource(dataSource);
    return bean.getObject();
  }

  @Bean(name = "schema2SqlSessionTemplate")
  public SqlSessionTemplate schema2SqlSessionTemplate(
      @Qualifier("schema2SqlSessionFactory") SqlSessionFactory sqlSessionFactory) {
    return new SqlSessionTemplate(sqlSessionFactory);
  }
}
