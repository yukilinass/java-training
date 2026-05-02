import data.*;
import java.io.PrintWriter;
import java.util.Scanner;
import math.*;
import math.geometry.*;

public class App{
    public static void main(String[] args) throws Exception {
        //data type
        int x;
        x = 3;
        System.out.println(x);
        double y = (double)x;
        System.out.println(y);
        //cmd input
        Scanner s = new Scanner(System.in);
        System.out.println("請輸入: ");
        x = s.nextInt();
        System.out.println(x * 10);
        System.out.println("請輸入: ");
        y = s.nextDouble();
        System.out.println(y * 10);
        //array
        int[] a = new int[]{100, 90, 8};
        for(int i = 0; i< a.length; i++){
            System.out.println(a[i]);
        }
        System.out.println("請輸入學生人數:");
        int c =s.nextInt();
        System.out.println("請輸入學生成績:");
        int[] grades = new int[c];
        for(int i = 0; i< grades.length; i++){
            grades[i] =s.nextInt();
        }
        int total = 0;
        for(int i = 0; i < grades.length; i++){
            total += grades[i];
        }
        int grade = total/grades.length;
        System.out.println("平均數: " + grade);
        //class
        System.out.println("請輸入2個數字:");
        int[] d = new int[2];
        for(int i = 0; i < 2; i++){   
            d[i] = s.nextInt();
        }
        int e = BasicMath.add(d[0], d[1]);
        int f = BasicMath.multiply(d[0], d[1]);
        System.out.println(d[0] + "+" + d[1] + "=" + e);
        System.out.println(d[0] + "*" + d[1] + "=" + f);
        System.out.println(math.geometry.Rectamgle.GOLDEN_RAATIO);
        //object
        System.out.println(Point.ORIGIN_X);
        Point.renderOrigin();
        Point p1 = new Point(2, 4);
        p1.render();
        Point p2 = new Point(5, 6);
        p2.render();
        Person P1 = new Person(24, "yuki");
        P1.talk();
        Line l1 = new Line(2, 5, 8, 1);
        l1.render();
        /*
        Product c1 = new Product("P23", "intel", "i7-14700");
        c1.render();
        */
        CPU c2 = new CPU("P24", "AMD", "7800x3d", 2.4, 4);
        c2.render();
        /*
        Product pr1 = c1;
        System.out.println(pr1.ID);
        c1 = (CPU)pr1;
        c1.render();
        */
        Memory m1 = new Memory("M3", "asua", "X300", 4);
        int cpuTotalPrice = getTotalPrice(c2, 2);
        System.out.println(cpuTotalPrice);
        int memoryTotalPrice = getTotalPrice(m1, 4);
        System.out.println(memoryTotalPrice);
        //interface
        getDescription(c2);
        Dog d1 = new Dog("小白");
        getDescription(d1);
        System.out.println(Math.PI);
        System.out.println(Math.abs(-3));
        System.out.println(Math.floor(3.98));
        System.out.println(Math.round(3.499));
        System.out.println(Math.random());
        String s1 = new String("Hello");
        System.out.println(s1.length());
        System.out.println(s1.toLowerCase());
        System.out.println(s1.indexOf("llo"));
        PrintWriter writer = new PrintWriter("./data.txt");
        writer.println("第一行");
        writer.print("Hello");
        writer.print("World");
        writer.flush();
        writer.close();
        s.close();
    }
    private static int getTotalPrice(Product product, int qty){
        return product.getPrice() * qty;
    }
    private static void getDescription(Renderable renderable){
        renderable.render();
    }
}

