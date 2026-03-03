package Percobaan02;

import java.util.Scanner;

public class MatakuliahDemo18 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        
        // Input jumlah elemen dari user sesuai pertanyaan 3.4.3 nomor 4 
        System.out.print("Masukkan jumlah matakuliah: ");
        int jmlElemen = Integer.parseInt(sc.nextLine());
        Matakuliah18[] arrayOfMatakuliah = new Matakuliah18[jmlElemen];

        String kode, nama, dummy;
        int sks, jumlahJam;

        for (int i = 0; i < jmlElemen; i++) {
            System.out.println("Masukkan Data Matakuliah ke-" + (i + 1)); 
            System.out.print("Kode       : ");
            kode = sc.nextLine(); 
            System.out.print("Nama       : ");
            nama = sc.nextLine(); 
            System.out.print("Sks        : ");
            dummy = sc.nextLine();
            sks = Integer.parseInt(dummy); 
            System.out.print("Jumlah Jam : ");
            dummy = sc.nextLine();
            jumlahJam = Integer.parseInt(dummy); 
            System.out.println("---------------------------");

            arrayOfMatakuliah[i] = new Matakuliah18(kode, nama, sks, jumlahJam); 
        }

        // Menampilkan hasil menggunakan cetakInfo()
        for (int i = 0; i < jmlElemen; i++) {
            System.out.println("Data Matakuliah ke-" + (i + 1));
            arrayOfMatakuliah[i].cetakInfo(); 
        }

        sc.close();
    }
}