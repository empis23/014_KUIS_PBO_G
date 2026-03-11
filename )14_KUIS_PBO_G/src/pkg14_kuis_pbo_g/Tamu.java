/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package pkg14_kuis_pbo_g;

/**
 *
 * @author Lab Informatika
 */
public class Tamu {
	private String NIK;
	private String nama;
	private String noTelepon;
	
	public Tamu(String NIK, String nama, String tujuan) {
		this.NIK = NIK;
		this.nama = nama;
		this.noTelepon = noTelepon;
	}
	
	public String getDetailTamu() {
		return NIK + " " + nama + " - Nomer Telepon: " + noTelepon;
	}	

	String getKodeReservasi() {
		throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
	}

	String getDetailtamu() {
		throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
	}

	String hitungHarga() {
		throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
	}
}