
class constructor{
    String shape;
    static String color="red";
    public void area(){
        System.out.println("area");
    }

}
class triangle extends constructor{
    public void area(long l,long h){
        long x= ((l*h)/(l-h));
        long y= (l*h/l-h);
        System.out.println(  x+"  "+y+ " is area of triangle of color "+color);

    }

    public static void main(String[] args){
        triangle s1= new triangle();
        s1.area(10, 5);
    }
}    