package tuy_bien_loi;

public class CardItem {
    private Product product;
    private int quantity;

    public CardItem() {
    }

    public CardItem(Product product, int quantity) {
        this.product = product;
        this.quantity = quantity;
    }

    public Product getProduct() {
        return product;
    }

    public void setProduct(Product product) {
        this.product = product;
    }

    public int getQuantity() {
        return quantity;
    }

    public void setQuantity(int quantity) {
        this.quantity = quantity;
    }
    public double calProductPrice(){
        return product.getPrice()*quantity;
    }
}
