import java.util.Scanner;

public class conversioBinDec {
    public static void main(String[] args) {
        Scanner escaner = new Scanner(System.in);
        System.out.println("Selecciona un mode");
        System.out.println("1. Binari a Decimal");
        System.out.println("2. Decimal a Binari");
        System.out.println("Introdueix un valor"); 
        String input = escaner.nextLine();
        System.out.println(binariADecimal(input));

        escaner.close();
    }
    public static double binariADecimal(String bin) {
        double result = 0;
        String[] charArray = bin.split("");
        int[] numArray = new int[charArray.length];
        for (int i = 0; i < numArray.length; i++) {
            numArray[i] = Integer.parseInt(charArray[i]);
        }
        for (int i = numArray.length - 1; i >= 0; i--){
            if(numArray[i] == 1){
                result = result + Math.pow(2, (numArray.length - i - 1));
            }

        }

        return result;
    }
}