package Hometask1;

import java.util.ArrayList;
import java.util.List;
import java.util.function.Consumer;
import java.util.function.Predicate;

public class Product {

    private String name;
    private String category;
    private double deyer;

    public Product(String name, String category, double deyer) {
        this.name = name;
        this.category = category;
        this.deyer = deyer;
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

    public double getDeyer() {
        return deyer;
    }

    public void setDeyer(double deyer) {
        this.deyer = deyer;
    }

    @Override
    public String toString() {
        return "Product{" +
                "name='" + name + '\'' +
                ", category='" + category + '\'' +
                ", deyer=" + deyer +
                '}';
    }

    public static void main(String[] args) {
        List<Product> products = new ArrayList<>();
        products.add(new Product("Kitab","Kitab",6.7));
        products.add(new Product("defter","Kitab",2.4));
        products.add(new Product("banan","meyve",5.6));

        Consumer<Product> consumer = product -> {
            System.out.println("Ad : " + product.name + " Cateqoriya : " + product.category + " Deyer : " + product.deyer) ;
        };

        Predicate<Product> predicate = product -> {
            if (product.getDeyer() > 3){
                System.out.println("Mehsul bahalidir");
                return true;
            }
            System.out.println("Ucuz");
            return false;
        };

        consumer.accept(new Product("Kitab","Kitab",6.7));
        predicate.test((new Product("defter","Kitab",2.4)));

    }

}
