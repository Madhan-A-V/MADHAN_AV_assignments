class Calculator{
    int add(int a,int b){
        return a+b;
    }
    double add(double a,double b){
        return a+b;
    }
    int add(int a,int b,int c){
        return a+b+c;
    }
}

public class TestCalculator{
    public static void main(String[] args){
        Calculator c=new Calculator();
        System.out.println("Add 2 integers: "+c.add(10,20));
        System.out.println("Add 2 doubles: "+c.add(5.5,6.5));
        System.out.println("Add 3 integers: "+c.add(1,2,3));
    }
}
