package data;

public class CPU extends Product implements Renderable{
    private double clockRate;
    private int core;
    public CPU(String ID, String brand, String name, double clockRate, int core){
        super(ID, brand, name);
        this.clockRate = clockRate;
        this.core = core;
    }
    public int getPrice(){
        return this.core * 1000 + (int)(this.clockRate * 2000);
    }
    public void render(){
        System.out.println(this.ID + ", " + this.brand + ", " + this.name + ", " + this.clockRate + ", " + this.core);
    }
}