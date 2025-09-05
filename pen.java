
class pen{
    public String color;
    public String type;

    public void penColor(){
        System.out.print("Writing with "+ type +" point pen of "+ color +" color." );
}
}
class oops{
    public static void main(String args[]){
        pen p1 = new pen();
        p1.color="Green";
        p1.type="Gel";
        p1.penColor(); 
    }
}