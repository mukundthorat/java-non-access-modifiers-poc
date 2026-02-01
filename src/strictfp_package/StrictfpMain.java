package strictfp_package;

public  strictfp class StrictfpMain {
    public static void main(String[] args) {

        Calculator calc = new Calculator();

        double result= calc.divide(10.0,3.0);
        double result2= calc.multiply(2.5,4.2);

        System.out.println("10 / 3 = "+result);
        System.out.println("2.5 * 4.2 = "+result2);
    }
}
