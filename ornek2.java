import java.util.Scanner;

public class ornek2 {
    public static void main(String[] args) {
		try (Scanner input = new Scanner(System.in)) {
            System.out.print("Derece giriniz..:");
            int derece = input.nextInt();
            double radyan = derece*Math.PI/180;
            
            System.out.println("girdiğiniz derece radyan cinsinden: "+radyan);
        }
	}

}
