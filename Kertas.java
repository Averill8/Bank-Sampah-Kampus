package Presentasi;

public class Kertas extends JenisSampah {
public Kertas(int berat) {
super(berat, 1500);
}

@Override
public int hitungNilai() {
return getBerat() * getHarga();
}
}
