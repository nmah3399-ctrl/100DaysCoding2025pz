import java.util.Scanner;

public class Day82 {

    public static void main(String[] args) {
        Scanner n = new Scanner(System.in);
        System.out.print("masukkkan angka: ");
        int angka = n.nextInt();
        
        int[] m = new int[angka];
        System.out.println("elemen array: ");
        for(int i=0; i<angka; i++){
            System.out.print("elemen ke " + i+ " = ");
            m[i] = n.nextInt();
        }
            System.out.println("Isi array:");
        for (int i = 0; i < angka; i++){
            System.out.println("data[" + i + "] = " + m[i]);
        
        }
        
    }
    
}
