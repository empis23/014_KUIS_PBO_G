/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package pkg14_kuis_pbo_g;

import TipeKamar.KamarDeluxe;
import TipeKamar.KamarStandar;
import TipeKamar.KamarSuite;
import java.util.Scanner;

/**
 *
 * @author Lab Informatika
 */
public class Main {

	/**
	 * @param args the command line arguments
	 */
	public static void main(String[] args) {
		Scanner input = new Scanner(System.in);
    Tamu[] daftarTamu = new Tamu[100];
    int jumlah = 0;

    String lanjut;

    do {

        try {

            System.out.println("=== TERMINAL RESEPSIONIS OOP HOTEL ===");
            System.out.println("\n--- Input Tamu Ke-" + (jumlah + 1) + " ---");

            System.out.print("Kode Booking (Awali 'HTL'): ");
            String kode = input.nextLine();

            System.out.print("NIK: ");
            String NIK = input.nextLine();

            System.out.print("Nama Lengkap: ");
            String nama = input.nextLine();

            System.out.print("Nomer Telepon: ");
            String noTelepon = input.nextLine();

            System.out.print("Lama Menginap: ");
            double lama = input.nextDouble();
            input.nextLine();

            System.out.println("Tipe Kamar:");
            System.out.println("1. Kamar Standar");
            System.out.println("2. Kamar Deluxe");
            System.out.println("3. Kamar Suite");
            System.out.print("Pilih: ");
            int jenis = input.nextInt();
            input.nextLine();

            Tamu tamu = new Tamu(NIK, nama, noTelepon);

            Reservasi reservasi = null;

            if (jenis == 1) {
                reservasi = new KamarStandar(kode, tamu, lama);
            } 
            else if (jenis == 2) {
                reservasi = new KamarDeluxe(kode, tamu, lama);
            } 
            else if (jenis == 3) {
                reservasi = new KamarSuite(kode, tamu, lama);
            } 
            else {
                System.out.println("Pilihan kamar tidak valid!");
            }

            if (jumlah < 100) {
                daftarTamu[jumlah++] = tamu;
                System.out.println("[INFO] Booking berhasil dibook!");
            }

        } catch (Exception e) {
            System.out.println("[ERROR SISTEM] Input harus angka! " + e.getMessage());
            input.nextLine();
        }

        System.out.print("Ingin reservasi lagi? (y/n): ");
        lanjut = input.nextLine();

    } while (lanjut.equalsIgnoreCase("y"));

    System.out.println("\n=========================================");
    System.out.println("            REKAPITULASI HOTEl           ");
    System.out.println("=========================================");

    if (jumlah == 0) {
        System.out.println("Belum ada kamar yang dibooking.");
    }

    for (int i = 0; i < jumlah; i++) {

        Tamu t = daftarTamu[i];

        System.out.println("Kode Reservasi : " + t.getKodeReservasi());
        System.out.println("Profil tamu       : " + t.getDetailtamu());
        System.out.println("Total Harga  : " + t.hitungHarga());

        if (t instanceof LayananEksklusif le) {
            System.out.println("Fasilitas    : " + le.getFasilitasTambahan());
        }

        System.out.println("-----------------------------------------");
    }

    System.out.println("Sesi loket diakhiri.");
    }
}