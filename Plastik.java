package Presentasi;

public class Plastik extends JenisSampah {
public Plastik(int berat) {
super(berat, 2000);
}

@Override
public int hitungNilai() {
return getBerat() * getHarga();
}
}
