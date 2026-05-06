import java.util.Scanner;

public class UTSPD1 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        int n = 10; 
        String[] nama = new String[n];
        String[] nim = new String[n];
        int[] nilai = new int[n];
        String[] grade = new String[n];

        int jumlahDiBawahB = 0;

       
        for (int i = 0; i < n; i++) {
            System.out.println("\nData Mahasiswa ke-" + (i + 1));

            System.out.print("Nama: ");
            nama[i] = input.nextLine();

            System.out.print("NIM: ");
            nim[i] = input.nextLine();

            System.out.print("Nilai: ");
            nilai[i] = input.nextInt();
            input.nextLine(); 

            
            if (nilai[i] >= 80) {
                grade[i] = "A";
            } else if (nilai[i] >= 75) {
                grade[i] = "B+";
            } else if (nilai[i] >= 65) {
                grade[i] = "B";
            } else if (nilai[i] >= 60) {
                grade[i] = "C+";
                jumlahDiBawahB++;
            } else {
                grade[i] = "C";
                jumlahDiBawahB++;
            }
        }

       
        System.out.println("\n=== DATA MAHASISWA ===");
        for (int i = 0; i < n; i++) {
            System.out.println(
                nama[i] + " | " +
                nim[i] + " | Nilai: " +
                nilai[i] + " | Grade: " +
                grade[i]
            );
        }

        
        System.out.println("\nJumlah mahasiswa dengan grade di bawah B: " + jumlahDiBawahB);
        // Denis Putra Wardhana 25410100006
    }

}
    

