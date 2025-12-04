package cn.zeke.middleware.ormspring;

import cn.zeke.middleware.ormframework.DefaultSqlSessionFactoryBuilder;
import cn.zeke.middleware.ormframework.Resources;
import cn.zeke.middleware.ormframework.SqlSessionFactory;
import org.springframework.beans.factory.FactoryBean;
import org.springframework.beans.factory.InitializingBean;

import java.io.Reader;

/**
 * @author zeyuzhao
 * @date 12/4/25 AM9:56
 * @description Description of the Class
 */
public class SqlSessionFactoryBean implements FactoryBean<SqlSessionFactory>, InitializingBean {
    private SqlSessionFactory sqlSessionFactory;
    private String resource;

    @Override
    public SqlSessionFactory getObject() throws Exception {
        return sqlSessionFactory;
    }

    @Override
    public Class<?> getObjectType() {
        return sqlSessionFactory.getClass();
    }

    @Override
    public void afterPropertiesSet() throws Exception {
        try (Reader reader = Resources.getResourceAsReader(resource)) {
            this.sqlSessionFactory = new DefaultSqlSessionFactoryBuilder().build(reader);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void setResource(String resource) {
        this.resource = resource;
    }
}
