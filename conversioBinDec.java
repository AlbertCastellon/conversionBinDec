import java.util.Scanner;

public class conversioBinDec {
    public static void main(String[] args) {
        conversioBinDec p = new conversioBinDec();
        p.principal();

    }
    public void principal() {
        Scanner escaner = new Scanner(System.in);
        System.out.println("Selecciona un mode");
        System.out.println("1. Binari a Decimal");
        System.out.println("2. Decimal a Binari");
        String binari = "";
        int decimal = 0;
        int menu = escaner.nextInt();
        switch(menu) {
            case 1:
                System.out.println("Introdueix un valor");
                binari = escaner.next();
                System.out.println(binariADecimal(binari));
                break;
            case 2:
                System.out.println("Introdueix un valor");
                decimal = escaner.nextInt();
                System.out.println(decimalABinari(decimal));
                break;
        }


        escaner.close();
    }
    public double binariADecimal(String bin) {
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
    public String decimalABinari(int dec) {
        String result = "";
        do{
            if(dec%2 == 1) {
                result = result + "1";
            }else {
                result = result + "0";
            }
            dec = dec/2;
        }while (dec != 0); 
        
        return result;
    }
}