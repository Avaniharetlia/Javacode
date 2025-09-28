class Rectangle{
    int x,y,side;
    Rectangle(int l,int b){
        x=l;
        y=b;
    }
    Rectangle(int s){
         side =s;
    }
    void calculateArea(int x,int y){
        System.out.println(x*y);
    }
    void calculateArea(int side){
      System.out.println(side*side);
    }
}
class Main{
    public static void main(String...args){
        Rectangle obj= new Rectangle(10,20);
        obj.calculateArea(10,20);
        Rectangle obj1=new Rectangle(10);
        obj1.calculateArea(30);
    }
}