package math.geometry;

public class Point {
    public static int ORIGIN_X = 0;
    public static int ORIGIN_Y = 0;
    public static void renderOrigin(){
        System.out.println("(" + Point.ORIGIN_X + ", " + Point.ORIGIN_Y + ")");
    }
    //object
    private int x;
    private int y;
    public Point(int x, int y){
        this.x = x;
        this.y = y;
    }
    int getX(){
        return this.x;
    }
    int getY(){
        return this.y;
    }
    public void render(){
        System.out.println("(" + this.x + ", " + this.y + ")");
    }
}
