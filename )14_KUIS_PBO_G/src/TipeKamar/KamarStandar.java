/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package TipeKamar;

import pkg14_kuis_pbo_g.DataTidakValidException;
import pkg14_kuis_pbo_g.Reservasi;
import pkg14_kuis_pbo_g.Tamu;

/**
 *
 * @author Lab Informatika
 */
public class KamarStandar extends Reservasi {
	public KamarStandar(String kodeReservasi, Tamu tamu, double lamaMenginap)
		throws DataTidakValidException {
		super(kodeReservasi, tamu, lamaMenginap);
	}
	
	@Override
	public double hitungHarga(){
		return lamaMenginap * 400000;
	}
}
