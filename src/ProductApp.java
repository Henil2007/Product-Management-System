import jdbc.bean.ProductBean;
import jdbc.dao.ChangeProduct;
import jdbc.dao.SelectProduct;

import java.util.ArrayList;
import java.util.Scanner;

public class ProductApp {

    public static void main(String[] args) {
        int choice;
        Scanner sc = new Scanner(System.in);
        ChangeProduct changeProduct = new ChangeProduct();
        SelectProduct selectProduct = new SelectProduct();
        ProductBean pbean = null;
        int id;
        String name;
        String category;
        double pirces;
        int quantity;
        String manufacturer;

        int rowsAffected = 0;

        while (true) {
            System.out.println("========================================");
            System.out.println("       PRODUCT MANAGEMENT SYSTEM");
            System.out.println("========================================");
            System.out.println("1. Add New Product");
            System.out.println("2. View All Products");
            System.out.println("3. Search Product By ID");
            System.out.println("4. Update Product");
            System.out.println("5. Delete Product");
            System.out.println("6. Display Low Stock Products");
            System.out.println("7. Search Product By Category");
            System.out.println("8. Exit");
            System.out.println("Enter your choice : ");
            choice = sc.nextInt();

            switch (choice)
            {
                case 1:
                    rowsAffected = 0;

                    sc.nextLine();
                    System.out.println("Enter Product Name : ");
                    name = sc.nextLine();

                    System.out.println("Enter category : ");
                    category = sc.nextLine();

                    System.out.println("Enter price : ");
                    pirces = sc.nextDouble();

                    System.out.println("Enter quantity : ");
                    quantity = sc.nextInt();
                    sc.nextLine();

                    System.out.println("Enter manufacturer : ");
                    manufacturer = sc.nextLine();

                    pbean = new ProductBean(name, category, pirces, quantity, manufacturer);

                    rowsAffected = changeProduct.addProduct(pbean);

                    if (rowsAffected > 0) {
                        System.out.println("Added rows = " + rowsAffected);
                    }
                    else {
                        System.out.println("No rows affected.");
                    }

                    break;

                case 2:
                    ArrayList<ProductBean> list = selectProduct.viewProducts();

                    for (int i = 0; i < list.size(); i++) {
                        ProductBean p = list.get(i);

                        System.out.println(p.getPid() + " " + p.getName() + " " + p.getCategory() + " " + p.getPrice() + " " + p.getQuantity() + " " + p.getManufactures());
                    }

                    break;

                case 3:
                    System.out.println("Enter product Id you want to search : ");
                    id = sc.nextInt();

                    selectProduct.searchProduct(id);

                    break;


                case 4:
                    rowsAffected = 0;

                    System.out.println("Enter product Id you want to update : ");
                    id = sc.nextInt();

                    sc.nextLine();
                    System.out.println("Enter Product Name : ");
                    name = sc.nextLine();

                    System.out.println("Enter category : ");
                    category = sc.nextLine();

                    System.out.println("Enter price : ");
                    pirces = sc.nextDouble();

                    System.out.println("Enter quantity : ");
                    quantity = sc.nextInt();
                    sc.nextLine();

                    System.out.println("Enter manufacturer : ");
                    manufacturer = sc.nextLine();

                    pbean = new ProductBean(id,name, category, pirces, quantity, manufacturer);

                    rowsAffected = changeProduct.updateProduct(pbean);

                    if (rowsAffected > 0) {
                        System.out.println("updated rows = " + rowsAffected);
                    }
                    else {
                        System.out.println("No rows affected.");
                    }

                    break;

                case 5:
                    rowsAffected = 0;

                    System.out.println("Enter product Id you want to delete : ");
                    id = sc.nextInt();

                    rowsAffected = changeProduct.deleteProduct(id);

                    if (rowsAffected > 0) {
                        System.out.println("deleted rows = " + rowsAffected);
                    }
                    else {
                        System.out.println("No rows affected.");
                    }

                    break;

                case 6:
                    selectProduct.lowStockProducts();

                    break;

                case 7:
                    sc.nextLine();
                    System.out.println("Enter product Category to search : ");
                    category = sc.nextLine();

                    selectProduct.searchByCategory(category);

                    break;

                case 8: System.exit(0);
            }

        }
    }
}
