package data;

public class Person {
    public int age = 0;
    public String name;
    public Person(int age, String name){
        this.age = age;
        this.name = name;
    }
    public void talk(){
        System.out.println(this.name + ": " + this.age);
    }
}
