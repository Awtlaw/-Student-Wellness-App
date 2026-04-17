package com.awtlaw.student_wellness_app;
import com.awtlaw.student_wellness_app.model.DBUtils;
import java.sql.Connection;
public class TestDB {

        public static void main(String[] args) {

            Connection conn = DBUtils.getConnection();

            if (conn != null) {
                System.out.println("✅ Database CONNECTED successfully!");
            } else {
                System.out.println("❌ Database connection FAILED!");
            }
        }

}
