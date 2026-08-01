package kenakata.catalog;

public class Seller {
    private String name;
    public Seller(String name){
        if (name==null || name.trim().isEmpty()){
            throw new IllegalArgumentException("name must not be empty bhai");
        }
        this.name=name;
    }
    public String name(){
        return name;
    }
}
