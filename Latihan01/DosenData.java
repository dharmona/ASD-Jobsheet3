package Latihan01;

public class DosenData {
    // a. Menampilkan semua data dosen [cite: 481]
    public void dataSemuaDosen(Dosen[] arrayOfDosen) {
        System.out.println("==== DATA SEMUA DOSEN ====");
        for (Dosen d : arrayOfDosen) {
            System.out.println("Kode          : " + d.kode);
            System.out.println("Nama          : " + d.nama);
            System.out.println("Jenis Kelamin : " + (d.jenisKelamin ? "Pria" : "Wanita"));
            System.out.println("Usia          : " + d.usia);
            System.out.println("---------------------------");
        }
    }

    // b. Jumlah dosen per jenis kelamin [cite: 481]
    public void jumlahDosenPerJenisKelamin(Dosen[] arrayOfDosen) {
        int pria = 0, wanita = 0;
        for (Dosen d : arrayOfDosen) {
            if (d.jenisKelamin) pria++;
            else wanita++;
        }
        System.out.println("Jumlah Dosen Pria   : " + pria);
        System.out.println("Jumlah Dosen Wanita : " + wanita);
    }

    // c. Rerata usia per jenis kelamin [cite: 484]
    public void rerataUsiaDosenPerJenisKelamin(Dosen[] arrayOfDosen) {
        int totalUsiaPria = 0, countPria = 0;
        int totalUsiaWanita = 0, countWanita = 0;

        for (Dosen d : arrayOfDosen) {
            if (d.jenisKelamin) {
                totalUsiaPria += d.usia;
                countPria++;
            } else {
                totalUsiaWanita += d.usia;
                countWanita++;
            }
        }
        System.out.println("Rerata Usia Pria   : " + (countPria > 0 ? (double)totalUsiaPria/countPria : 0));
        System.out.println("Rerata Usia Wanita : " + (countWanita > 0 ? (double)totalUsiaWanita/countWanita : 0));
    }

    // d. Dosen paling tua [cite: 485]
    public void infoDosenPalingTua(Dosen[] arrayOfDosen) {
        Dosen tertua = arrayOfDosen[0];
        for (Dosen d : arrayOfDosen) {
            if (d.usia > tertua.usia) tertua = d;
        }
        System.out.println("Dosen Paling Tua: " + tertua.nama + " (" + tertua.usia + " tahun)");
    }

    // e. Dosen paling muda [cite: 486]
    public void infoDosenPalingMuda(Dosen[] arrayOfDosen) {
        Dosen termuda = arrayOfDosen[0];
        for (Dosen d : arrayOfDosen) {
            if (d.usia < termuda.usia) termuda = d;
        }
        System.out.println("Dosen Paling Muda: " + termuda.nama + " (" + termuda.usia + " tahun)");
    }
}