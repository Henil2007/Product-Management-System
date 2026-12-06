package jdbc.dao;

import jdbc.bean.ProductBean;
import jdbc.util.DBConnection;

import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;

public class SelectProduct {

    Statement stmt = null;

    ResultSet rs = null;

    ProductBean pbean = null;

    public ArrayList<ProductBean> viewProducts() {

        String selectQuery = "select * from product";

        Connection conn = DBConnection.getConnection();

        ArrayList<ProductBean> list = new ArrayList<ProductBean>();

        if (conn != null) {
            try {
                stmt = conn.createStatement();
                rs = stmt.executeQuery(selectQuery);

                while (rs.next()) {
                    int id = rs.getInt(1);
                    String name = rs.getString(2);
                    String category = rs.getString(3);
                    double price = rs.getDouble(4);
                    int quantity = rs.getInt(5);
                    String manufacturer = rs.getString(6);

                    pbean = new ProductBean(id,name,category,price,quantity,manufacturer);
                    list.add(pbean);
                }
            } catch (SQLException e) {
                e.printStackTrace();
            }
        }
        else {
            System.out.println("DB not connected");
        }
        return list;
    }

    public void searchProduct(int id) {
        String searchQuery = "select * from product where product_id = " + id;

        Connection conn = DBConnection.getConnection();

        if (conn != null) {
            try {
                stmt = conn.createStatement();

                rs = stmt.executeQuery(searchQuery);

                while (rs.next()) {
                    int p_id = rs.getInt(1);
                    String name = rs.getString(2);
                    String category = rs.getString(3);
                    double price = rs.getDouble(4);
                    int quantity = rs.getInt(5);
                    String manufacturer = rs.getString(6);

                    System.out.println(p_id + " " + name + " " + category + " " + price + " " + quantity + " " + manufacturer);

                }
            } catch (SQLException e) {
                e.printStackTrace();
            }
        }
        else {
            System.out.println("DB not connected");
        }
    }

    public void lowStockProducts() {
        String lowStock = "select * from product where quantity <= 10";

        Connection conn = DBConnection.getConnection();

        if (conn != null) {
            try {
                stmt = conn.createStatement();

                rs = stmt.executeQuery(lowStock);

                while (rs.next()) {
                    int id = rs.getInt(1);
                    String name = rs.getString(2);
                    String category = rs.getString(3);
                    double price = rs.getDouble(4);
                    int quantity = rs.getInt(5);
                    String manufacturer = rs.getString(6);

                    System.out.println(id + " " + name + " " + category + " " + price + " " + quantity + " " + manufacturer);
                }
            } catch (SQLException e) {
                e.printStackTrace();
            }
        }
        else {
            System.out.println("DB not connected");
        }
    }

    public void searchByCategory(String c) {
        String categorySearch = "select * from product where category = '"+c+"'";

        Connection conn = DBConnection.getConnection();

        if (conn != null) {
            try {
                stmt = conn.createStatement();

                rs = stmt.executeQuery(categorySearch);

                while (rs.next()) {
                    int id = rs.getInt(1);
                    String name = rs.getString(2);
                    String category = rs.getString(3);
                    double price = rs.getDouble(4);
                    int quantity = rs.getInt(5);
                    String manufacturer = rs.getString(6);

                    System.out.println(id + " " + name + " " + category + " " + price + " " + quantity + " " + manufacturer);
                }
            } catch (SQLException e) {
                e.printStackTrace();
            }
        }
        else  {
            System.out.println("DB not connected");
        }
    }

}
