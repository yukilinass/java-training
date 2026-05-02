package data;

public class Memory extends Product{
    private int size;
    public Memory(String ID, String brand, String name, int size){
        super(ID, brand, name);
        this.size = size;
    }
    public int getPrice(){
        return this.size * 1000;
    }
}
