package com.petstore.util;

import com.alibaba.druid.pool.DruidDataSourceFactory;
import javax.sql.DataSource;
import java.io.InputStream;
import java.sql.Connection;
import java.util.Properties;

public class JDBCTools {
    private static DataSource ds;

    static {
        try (InputStream is = JDBCTools.class.getClassLoader()
                .getResourceAsStream("druid.properties")) {
            Properties pro = new Properties();
            pro.load(is);
            ds = DruidDataSourceFactory.createDataSource(pro);
        } catch (Exception e) {
            throw new RuntimeException("druid.properties 加载失败", e);
        }
    }

    public static Connection getConnection() throws Exception {
        return ds.getConnection();
    }
}
