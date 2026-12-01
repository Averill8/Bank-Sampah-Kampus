package Presentasi;

import java.util.ArrayList;

public class Nasabah {
private String nama;
private int saldo;
private ArrayList<JenisSampah> daftarSetoran;

public Nasabah(String nama) {
this.nama = nama;
this.saldo = 0;
this.daftarSetoran = new ArrayList<>();
}

public String getNama() {
return nama;
}

public int getSaldo() {
return saldo;
}

public void tambahSetoran(JenisSampah s) {
daftarSetoran.add(s);
}

public int hitungTotalBerat() {
int totalBerat = 0;
for (JenisSampah s : daftarSetoran) {
totalBerat += s.getBerat();
}
return totalBerat;
}

public int hitungNilaiSetoran() {
int totalNilai = 0;
for (JenisSampah s : daftarSetoran) {
totalNilai += s.hitungNilai();
}
return totalNilai;
}

public int hitungBonus() {
if (hitungTotalBerat() >= 10) {
return (int) (hitungNilaiSetoran() * 0.05);
}
return 0;
}

public void prosesSetoran() {
saldo += hitungNilaiSetoran() + hitungBonus();
}

public String tarikSaldo(int jumlahPenarikan) {
if (jumlahPenarikan < 20000) {
return "ditolak, di bawah minimum";
} else if (jumlahPenarikan > saldo) {
return "ditolak, saldo kurang";
} else {
saldo -= jumlahPenarikan;
return "berhasil";
}
}
}
