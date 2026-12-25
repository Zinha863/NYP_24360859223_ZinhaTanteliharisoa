package com.bank.app.accounts;

import com.bank.app.cards.KrediKarti;

public class VadesizHesap extends BankaHesabi {
	private String hesapTuru="vadesiz";
	
	//Getter metod
	public String getHesapTuru() {
		return hesapTuru;
	}
	
	//Constructor
	public VadesizHesap(double bakiye) {
		super(bakiye);
	}
	
	public void paraTransferi(BankaHesabi aliciHesap, BankaHesabi gonderenHesap, double miktar) {
		if (miktar <= 0 || miktar > gonderenHesap.getBakiye()) {
        System.out.println("Transfer yapılamadı: geçersiz tutar veya yetersiz bakiye!");
        return;
    }
		gonderenHesap.setBakiye(gonderenHesap.getBakiye() - miktar);
		aliciHesap.setBakiye(aliciHesap.getBakiye() + miktar);
	}
	
	public void krediKartiBorcOdeme(KrediKarti kart, double miktar) {
		 if (miktar <= 0 || miktar > getBakiye() || miktar > kart.getGuncelBorc()) {
        System.out.println("Ödeme yapılamadı: geçersiz tutar veya yetersiz bakiye!");
        return;
    }
		this.setBakiye(this.getBakiye() - miktar);
		kart.setGuncelBorc(kart.getGuncelBorc() - miktar);
	}
	
	//Ekran çıktısı
	@Override
	public String toString() {
	    return super.toString() + ", Hesap Turu: Vadesiz";
	}
}

