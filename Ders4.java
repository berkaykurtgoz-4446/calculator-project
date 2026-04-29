package JavaYoutube;

import java.lang.foreign.ValueLayout.OfShort;
import java.util.Scanner;

public class Ders4 {

	public static void main(String[] args) {
		double vize, fnl, ort, gano;
		Scanner s = new Scanner(System.in);
		System.out.println("Öğrencinin İsmini Girin: ");
		String isim = s.nextLine();
		System.out.println("Vize Notunu Girin: ");
		vize = s.nextInt();
		System.out.println("Final Notunu Girin: ");
		fnl = s.nextInt();
		ort = fnl * (0.6) + vize * (0.4);
		gano = ort / 25;
		if (fnl > 55 && ort > 50) {
			System.out.println(isim + " Dersten Geçti. Ortalaması: " + ort + " GANO: " + gano);
		} else {
			System.out.println(isim + " Dersten Kaldı. Ortalaması: " + ort + " GANO: " + gano);
		}
	}

}
