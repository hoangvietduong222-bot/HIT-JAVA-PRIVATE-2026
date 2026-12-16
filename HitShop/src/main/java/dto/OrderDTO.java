package dto;

public class OrderDTO {
    private final String id;
    private final CustomerDTO customer;
    private final ProductDTO product;
    private final int quantity;

    public OrderDTO(String id, CustomerDTO customer, ProductDTO product, int quantity) {
        this.id = id;
        this.customer = customer;
        this.product = product;
        this.quantity = quantity;
    }

    public String getId() {
        return id;
    }

    public CustomerDTO getCustomer() {
        return customer;
    }

    public ProductDTO getProduct() {
        return product;
    }

    public int getQuantity() {
        return quantity;
    }
}
