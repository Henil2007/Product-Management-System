package jdbc.bean;

public class ProductBean {
    private int pid;
    private String name;
    private String category;
    private double price;
    private int quantity;
    private String manufactures;

    public ProductBean(int pid, String name, String category, double price, int quantity, String manufactures) {
        this.pid = pid;
        this.name = name;
        this.category = category;
        this.price = price;
        this.quantity = quantity;
        this.manufactures = manufactures;
    }

    public ProductBean(String name, String category, double price, int quantity, String manufactures) {
        this.name = name;
        this.category = category;
        this.price = price;
        this.quantity = quantity;
        this.manufactures = manufactures;
    }

    public int getPid() {
        return pid;
    }

    public void setPid(int pid) {
        this.pid = pid;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getCategory() {
        return category;
    }

    public void setCategory(String category) {
        this.category = category;
    }

    public double getPrice() {
        return price;
    }

    public void setPrice(double price) {
        this.price = price;
    }

    public int getQuantity() {
        return quantity;
    }

    public void setQuantity(int quantity) {
        this.quantity = quantity;
    }

    public String getManufactures() {
        return manufactures;
    }

    public void setManufactures(String manufactures) {
        this.manufactures = manufactures;
    }
}
