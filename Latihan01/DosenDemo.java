package Latihan01;

import java.util.Scanner;

public class DosenDemo {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Dosen[] arrayOfDosen = new Dosen[3]; 

        for (int i = 0; i < 3; i++) {
            System.out.println("Masukkan Data Dosen ke-" + (i + 1));
            System.out.print("Kode          : ");
            String kode = sc.nextLine();
            System.out.print("Nama          : ");
            String nama = sc.nextLine();
            System.out.print("Jenis Kelamin (P/W): ");
            char jk = sc.nextLine().toUpperCase().charAt(0);
            boolean jenisKelamin = (jk == 'P');
            System.out.print("Usia          : ");
            int usia = Integer.parseInt(sc.nextLine());
            System.out.println("---------------------------");

            arrayOfDosen[i] = new Dosen(kode, nama, jenisKelamin, usia);
        }

        DosenData helper = new DosenData();
        helper.dataSemuaDosen(arrayOfDosen); 
        helper.jumlahDosenPerJenisKelamin(arrayOfDosen);
        helper.rerataUsiaDosenPerJenisKelamin(arrayOfDosen);
        helper.infoDosenPalingTua(arrayOfDosen);
        helper.infoDosenPalingMuda(arrayOfDosen);

        sc.close();
    }
}