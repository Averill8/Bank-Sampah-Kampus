package Presentasi;

public class Logam extends JenisSampah {
public Logam(int berat) {
super(berat, 5000);
}

@Override
public int hitungNilai() {
return getBerat() * getHarga();
}
}
