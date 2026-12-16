package dto;

public class ProductDTO {
    private final String type;
    private final String id;
    private final String name;
    private final double price;
    private final int stock;
    private final String author;
    private final String brand;

    public ProductDTO(String type, String id, String name, double price, int stock, String author, String brand) {
        this.type = type;
        this.id = id;
        this.name = name;
        this.price = price;
        this.stock = stock;
        this.author = author;
        this.brand = brand;
    }

    public String getType() {
        return type;
    }

    public String getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public double getPrice() {
        return price;
    }

    public int getStock() {
        return stock;
    }

    public String getAuthor() {
        return author;
    }

    public String getBrand() {
        return brand;
    }
}
