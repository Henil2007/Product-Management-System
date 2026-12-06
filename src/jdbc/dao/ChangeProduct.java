package jdbc.dao;

import jdbc.bean.ProductBean;
import jdbc.util.DBConnection;

import java.sql.Connection;
import java.sql.SQLException;
import java.sql.Statement;

public class ChangeProduct {

    Statement stmt = null;

    public int addProduct(ProductBean pbean) {

        String insertQuery = "insert into product (product_name,category,price,quantity,manufacturer) values('"+pbean.getName()+"','"+pbean.getCategory()+"',"+pbean.getPrice()+","+pbean.getQuantity()+",'"+pbean.getManufactures()+"')";

        Connection conn = DBConnection.getConnection();

        int rowsAffected = 0;

        if (conn != null) {
            try {
                stmt = conn.createStatement();

                rowsAffected = stmt.executeUpdate(insertQuery);

            } catch (SQLException e) {
                e.printStackTrace();
            }
        }
        else {
            System.out.println("DB not connected");
        }

        return rowsAffected;
    }

    public int updateProduct(ProductBean pbean) {

        String updateQuery = "update product set product_name = '"+pbean.getName()+"',category = '"+pbean.getCategory()+"',price = "+pbean.getPrice()+",quantity = "+pbean.getQuantity()+",manufacturer = '"+pbean.getManufactures()+"' where product_id = " + pbean.getPid();

        Connection conn = DBConnection.getConnection();

        int rowsAffected = 0;

        if (conn != null) {
            try {
                stmt = conn.createStatement();

                rowsAffected = stmt.executeUpdate(updateQuery);
            } catch (SQLException e) {
                e.printStackTrace();
            }
        }
        else {
            System.out.println("DB not connected");
        }

        return rowsAffected;
    }

    public int deleteProduct(int id) {

        String deleteQuery = "delete from product where product_id = " + id;

        Connection conn = DBConnection.getConnection();

        int rowsAffected = 0;

        if (conn != null) {
            try {
                stmt = conn.createStatement();

                rowsAffected = stmt.executeUpdate(deleteQuery);
            } catch (SQLException e) {
                e.printStackTrace();
            }
        }
        else {
            System.out.println("DB not connected");
        }

        return rowsAffected;
    }
}
