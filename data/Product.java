package data;

public abstract class Product{
    protected String ID;
    protected String brand;
    protected String name;
    public Product(String ID, String brand, String name){
        this.ID = ID;
        this.brand = brand;
        this.name = name;
    }
    public abstract int getPrice();
    public void render(){
        System.out.println(this.ID + ", " + this.brand + ", " + this.name);
    }
}