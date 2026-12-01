package Presentasi;

public class Main {
    public static void main(String[] args) {
        // Data uji 1: Rina (Plastik 4 kg, Kertas 2 kg | Penarikan Rp20.000)
        Nasabah rina = new Nasabah("Rina");
        rina.tambahSetoran(new Plastik(4));
        rina.tambahSetoran(new Kertas(2));
        int nilaiRina = rina.hitungNilaiSetoran();
        int bonusRina = rina.hitungBonus();
        rina.prosesSetoran();
        String hasilRina = rina.tarikSaldo(20000);
        System.out.println("==========================================");
        System.out.println("LAPORAN TRANSAKSI BANK SAMPAH KAMPUS");
        System.out.println("==========================================");
        System.out.println("Nasabah : " + rina.getNama());
        System.out.println("Nilai Setoran : Rp" + nilaiRina + " ("
                + (bonusRina > 0 ? "bonus Rp" + bonusRina : "tanpa bonus") + ")");
        System.out.println("Penarikan : Rp20000");
        System.out.println("Hasil : " + hasilRina);
        System.out.println("Saldo Akhir : Rp" + rina.getSaldo());

        // Data uji 2: Joni (Logam 6 kg, Plastik 5 kg | Penarikan Rp25.000)
        Nasabah joni = new Nasabah("Joni");
        joni.tambahSetoran(new Logam(6));
        joni.tambahSetoran(new Plastik(5));
        int nilaiJoni = joni.hitungNilaiSetoran();
        int bonusJoni = joni.hitungBonus();
        joni.prosesSetoran();
        String hasilJoni = joni.tarikSaldo(25000);
        System.out.println("==========================================");
        System.out.println("Nasabah : " + joni.getNama());
        System.out.println("Nilai Setoran : Rp" + nilaiJoni + " ("
                + (bonusJoni > 0 ? "bonus Rp" + bonusJoni : "tanpa bonus") + ")");
        System.out.println("Penarikan : Rp25000");
        System.out.println("Hasil : " + hasilJoni);
        System.out.println("Saldo Akhir : Rp" + joni.getSaldo());

        // Data uji 3: Lia (Kertas 20 kg | Penarikan Rp15.000)
        Nasabah lia = new Nasabah("Lia");
        lia.tambahSetoran(new Kertas(20));
        int nilaiLia = lia.hitungNilaiSetoran();
        int bonusLia = lia.hitungBonus();
        lia.prosesSetoran();
        String hasilLia = lia.tarikSaldo(15000);
        System.out.println("==========================================");
        System.out.println("Nasabah : " + lia.getNama());
        System.out.println(
                "Nilai Setoran : Rp" + nilaiLia + " (" + (bonusLia > 0 ? "bonus Rp" + bonusLia : "tanpa bonus") + ")");
        System.out.println("Penarikan : Rp15000");
        System.out.println("Hasil : " + hasilLia);
        System.out.println("Saldo Akhir : Rp" + lia.getSaldo());

        // Data uji tambahan 1 (batas aturan: total berat setoran tepat 10 kg)
        Nasabah rahmat = new Nasabah("Rahmat");
        rahmat.tambahSetoran(new Plastik(6));
        rahmat.tambahSetoran(new Kertas(4));
        int nilaiRahmat = rahmat.hitungNilaiSetoran();
        int bonusRahmat = rahmat.hitungBonus();
        rahmat.prosesSetoran();
        String hasilRahmat = rahmat.tarikSaldo(20000);
        System.out.println("==========================================");
        System.out.println("Nasabah : " + rahmat.getNama());
        System.out.println("Nilai Setoran : Rp" + nilaiRahmat + " ("
                + (bonusRahmat > 0 ? "bonus Rp" + bonusRahmat : "tanpa bonus") + ")");
        System.out.println("Penarikan : Rp20000");
        System.out.println("Hasil : " + hasilRahmat);
        System.out.println("Saldo Akhir : Rp" + rahmat.getSaldo());

        // Data uji tambahan 2 (batas aturan: penarikan tepat sebesar saldo)
        Nasabah evilrahmat = new Nasabah("Evil Rahmat");
        evilrahmat.tambahSetoran(new Logam(5));
        evilrahmat.tambahSetoran(new Kertas(2));
        int nilaiEvilRahmat = evilrahmat.hitungNilaiSetoran();
        int bonusEvilRahmat = evilrahmat.hitungBonus();
        evilrahmat.prosesSetoran();
        String hasilEvilRahmat = evilrahmat.tarikSaldo(28000);
        System.out.println("==========================================");
        System.out.println("Nasabah : " + evilrahmat.getNama());
        System.out.println("Nilai Setoran : Rp" + nilaiEvilRahmat + " ("
                + (bonusEvilRahmat > 0 ? "bonus Rp" + bonusEvilRahmat : "tanpa bonus") + ")");
        System.out.println("Penarikan : Rp28000");
        System.out.println("Hasil : " + hasilEvilRahmat);
        System.out.println("Saldo Akhir : Rp" + evilrahmat.getSaldo());
    }
}
