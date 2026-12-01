package Presentasi;

public class JenisSampah {
private int berat;
private int harga;

public JenisSampah(int berat, int harga) {
this.berat = berat;
this.harga = harga;
}

public int getBerat() {
return berat;
}

public int getHarga() {
return harga;
}

public int hitungNilai() {
return berat * harga;
}
}

