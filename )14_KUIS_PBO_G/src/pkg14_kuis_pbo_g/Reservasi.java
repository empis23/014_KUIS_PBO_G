/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package pkg14_kuis_pbo_g;

/**
 *
 * @author Lab Informatika
 */
public abstract class Reservasi {
	private String kodeReservasi;
	private Tamu tamu;
	protected double lamaMenginap;
	
	public Reservasi(String kodeReservasi, Tamu tamu, double lamaMenginap) throws DataTidakValidException{
	
	if (lamaMenginap <= 0) {
		throw new DataTidakValidException("Harga dasar tidak boleh <= 0");
	}
	
	if (!kodeReservasi.startsWith("HTL")) {
		throw new DataTidakValidException("Kode Tiket Harus Diawali HTL");
	}
	
	this.kodeReservasi = kodeReservasi;
	this.tamu = tamu;
	this.lamaMenginap = lamaMenginap;
	}
	
	public String getKodeReservasi(){
		return kodeReservasi;
	}
	
	public Tamu getTamu(){
		return tamu;
	}
	
	public abstract double hitungHarga();
}
