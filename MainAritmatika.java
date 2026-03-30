// import java.util.Scanner;
// public class MainAritmatika {
//     public static void main(String[] args) {
//     Scanner in = new Scanner(System.in);
//     System.out.print("masukkan nilai 1 : ");
//     int nil1 = in.nextInt();
//     System.out.print("masukkan nilai 2 : ");
//     int nil2 = in.nextInt();
//  //memanggil method static
//     Aritmatika.hitungPengurangan(nil1, nil2);
//     System.out.print("masukkan nilai 1 : ");
//      nil1 = in.nextInt();
//     System.out.print("masukkan nilai 2 : ");
//     nil2 = in.nextInt();
//  //memanggil method static
//     Aritmatika.hitungPerkalian(nil1, nil2);
//     System.out.print("masukkan nilai 1 : ");
//     int value1 = in.nextInt();
//     System.out.print("masukkan nilai 2 : ");
//     int value2 = in.nextInt();
//  //memanggil method NONstatic harus melalui objek
//     Aritmatika a = new Aritmatika();
//     a.hitungPenjumlahan(value1, value2);
//     }
// }

// import java.util.Scanner;

// public class MainAritmatika {
//     public static void main(String[] args) {
//         Scanner in = new Scanner(System.in);

//         // Pengurangan
//         System.out.print("masukkan nilai 1 : ");
//         int nil1 = in.nextInt();
//         System.out.print("masukkan nilai 2 : ");
//         int nil2 = in.nextInt();

//         Aritmatika.hitungPengurangan(nil1, nil2);

//         // Perkalian
//         System.out.print("masukkan nilai 1 : ");
//         nil1 = in.nextInt();
//         System.out.print("masukkan nilai 2 : ");
//         nil2 = in.nextInt();

//         Aritmatika.hitungPerkalian(nil1, nil2);

//         // Penjumlahan (non-static)
//         System.out.print("masukkan nilai 1 : ");
//         int value1 = in.nextInt();
//         System.out.print("masukkan nilai 2 : ");
//         int value2 = in.nextInt();

//         Aritmatika a = new Aritmatika();
//         a.hitungPenjumlahan(value1, value2);

//         in.close();
//     }
// }

// import java.util.Scanner;

// public class MainAritmatika {
//     public static void main(String[] args) {
//         Scanner in = new Scanner(System.in);

//         // Pengurangan
//         System.out.print("masukkan nilai 1 : ");
//         int nil1 = in.nextInt();
//         System.out.print("masukkan nilai 2 : ");
//         int nil2 = in.nextInt();
//         Aritmatika.hitungPengurangan(nil1, nil2);

//         // Perkalian
//         System.out.print("masukkan nilai 1 : ");
//         nil1 = in.nextInt();
//         System.out.print("masukkan nilai 2 : ");
//         nil2 = in.nextInt();
//         Aritmatika.hitungPerkalian(nil1, nil2);

//         // Penjumlahan (yang sudah dimodifikasi)
//         System.out.print("masukkan nilai 1 : ");
//         int value1 = in.nextInt();
//         System.out.print("masukkan nilai 2 : ");
//         int value2 = in.nextInt();

//         Aritmatika a = new Aritmatika();
//         a.hitungPenjumlahan(value1, value2);

//         in.close();
//     }
// }

// import java.util.Scanner;

// public class MainAritmatika {
//     public static void main(String[] args) {
//         Scanner in = new Scanner(System.in);

//         System.out.print("masukkan nilai 1 : ");
//         int a = in.nextInt();
//         System.out.print("masukkan nilai 2 : ");
//         int b = in.nextInt();

//         Aritmatika obj = new Aritmatika();
//         obj.hitungPenjumlahan(a, b);

//         in.close();
//     }
// }

import java.util.Scanner;

public class MainAritmatika {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        Aritmatika obj = new Aritmatika();

        // input dalam bentuk String
        System.out.print("masukkan nilai 1 : ");
        String nil1 = in.next();
        System.out.print("masukkan nilai 2 : ");
        String nil2 = in.next();

        // memanggil method pembagian
        double hasil = obj.hitungPembagian(nil1, nil2);
        System.out.println("hasil pembagian adalah : " + hasil);

        in.close();
    }
}