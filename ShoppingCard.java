package tuy_bien_loi;

import java.text.NumberFormat;
import java.util.ArrayList;
import java.util.List;

public class ShoppingCard {
    private List<CardItem> cardItems = new ArrayList<>();
    public void addToCart(Product product, int quantity){
        boolean blExists = false;
        for (CardItem c : cardItems){
            if(c.getProduct().getId().equals(product.getId())){
                blExists = true;
                c.setQuantity(c.getQuantity() + quantity);
                break;
            }
        }
        if(!blExists){
            CardItem cNew = new CardItem(product, quantity);
            cardItems.add(cNew);
        }
        System.err.println("Da them san pham "+product.getName()+" vao gio hang");
    }

    public void removeFromCart(String productId){
        boolean blExists = false;
        for(CardItem c : cardItems){
            if(c.getProduct().getId().equals(productId)){
                blExists = true;
                cardItems.remove(c);
                break;
            }
        }
        if(blExists){
            System.out.println("Da xoa san pham khoi gio hang");
        }else{
            System.out.println(new FindNotFoundInCart().getMessage());
        }
    }

    public void displayCart(){
        if(cardItems==null || cardItems.size()==0){
            System.err.println("Chưa có sản phẩm trong giỏ hàng");
            return;
        }
        NumberFormat nf = NumberFormat.getNumberInstance();
        System.out.println("-------- Danh sách sản phẩm trong giỏ hàng --------");
        for(CardItem c: cardItems){
            System.out.println("|"+c.getProduct().getId()+"\t|"+c.getProduct().getName()+"\t|"+c.getQuantity()+"\t|"+nf.format(c.getProduct().getPrice())+"\t|");
        }
    }
    public void checkout(){
        double totalMoney = 0;
        for(CardItem c: cardItems){
            totalMoney += c.getProduct().getPrice()*c.getQuantity();
        }
        NumberFormat nf = NumberFormat.getNumberInstance();
        System.out.println("=============================");
        System.out.println("Tổng số tiền cần thanh toán là: "+nf.format(totalMoney));
    }
}
