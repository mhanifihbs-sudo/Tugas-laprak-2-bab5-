// public class Aritmatika {
//    public void hitungPenjumlahan(int a,int b){
//     int nilai = a+b;
//     System.out.println("nilai penjumlahan adalah :"+nilai);
//     }
//      public static void hitungPerkalian(int a, int b){
//     int nilai = a*b;
//      System.out.println("nilai perkalian adalah : "+nilai);
//     }
//     public static void hitungPengurangan(int a, int b){
//     int nilai = a-b;
//     System.out.println("nilai pengurangan adalah :"+nilai);
//     }
// }
 
// public class Aritmatika {

//     public void hitungPenjumlahan(int a, int b){
//         int nilai = a + b;
//         System.out.println("nilai penjumlahan adalah : " + nilai);
//     }

//     public static void hitungPerkalian(int a, int b){
//         int nilai = a * b;
//         System.out.println("nilai perkalian adalah : " + nilai);
//     }

//     public static void hitungPengurangan(int a, int b){
//         int nilai = a - b;
//         System.out.println("nilai pengurangan adalah : " + nilai);
//     }
// }

// public class Aritmatika {

//     public void hitungPenjumlahan(int a, int b){
//         int nilai = a + b;
//         System.out.println("nilai penjumlahan adalah : " + nilai);

//         // tambahan sesuai soal
//         hitungPerkalian(a, b);
//     }

//     public static void hitungPerkalian(int a, int b){
//         int nilai = a * b;
//         System.out.println("nilai perkalian adalah : " + nilai);
//     }

//     public static void hitungPengurangan(int a, int b){
//         int nilai = a - b;
//         System.out.println("nilai pengurangan adalah : " + nilai);
//     }
// }

// public class Aritmatika {

//     public void hitungPenjumlahan(int a, int b){
//         int nilai = a + b;
//         System.out.println("nilai penjumlahan adalah : " + nilai);

//         // memanggil perkalian
//         hitungPerkalian(a, b);
//     }

//     public static void hitungPerkalian(int a, int b){
//         int nilai = a * b;
//         System.out.println("nilai perkalian adalah : " + nilai);

//         // memanggil penjumlahan (menyebabkan loop)
//         Aritmatika obj = new Aritmatika();
//         obj.hitungPenjumlahan(a, b);
//     }
// }

public class Aritmatika {

    public void hitungPenjumlahan(int a, int b){
        int nilai = a + b;
        System.out.println("nilai penjumlahan adalah : " + nilai);
    }

    public static void hitungPerkalian(int a, int b){
        int nilai = a * b;
        System.out.println("nilai perkalian adalah : " + nilai);
    }

    public static void hitungPengurangan(int a, int b){
        int nilai = a - b;
        System.out.println("nilai pengurangan adalah : " + nilai);
    }

    // method baru (non-static, return double, parameter String)
    public double hitungPembagian(String nil, String nil2){
        double a = Double.parseDouble(nil);
        double b = Double.parseDouble(nil2);

        return a / b;
    }
}