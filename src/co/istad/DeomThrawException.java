package co.istad;

public class DeomThrawException {
    public static void main(String[] args) {
        try {
            double result = divide(1000, 2);
            System.out.println("Result: " + result);
        } catch (IllegalArgumentException e) {
            System.out.println(e.getMessage());
        }
        try {
            double result = divide2(1000, 2);
            System.out.println("Result2: " + result);
        } catch (Exception e) {
            System.out.println(e.getMessage());
        }
    }
    private static double divide (double x, double y){
        if(y == 0)
            throw new IllegalArgumentException("Divide by zone is no allowed");
        return x / y;
    }

    private  static  double divide2(double x, double y) throws Exception{
        if (y == 0)
            throw new Exception("Divide by zoro is not allowed");
        return x / y;
    }
}
