package id.web.andreaskamalnathan.resepmasakan;

public class Resep {
    private String nama;
    private String kategori;
    private int durasiMenit;
    private String bahan;
    private String langkah;
    private boolean favorit;
    private int iconResId;

    public Resep(String nama, String kategori, int durasiMenit,
                 String bahan, String langkah, boolean favorit, int iconResId) {
        this.nama = nama;
        this.kategori = kategori;
        this.durasiMenit = durasiMenit;
        this.bahan = bahan;
        this.langkah = langkah;
        this.favorit = favorit;
        this.iconResId = iconResId;
    }

    public String getNama() {
        return nama;
    }

    public String getKategori() {
        return kategori;
    }

    public int getDurasiMenit() {
        return durasiMenit;
    }

    public String getBahan() {
        return bahan;
    }

    public String getLangkah() {
        return langkah;
    }

    public boolean isFavorit() {
        return favorit;
    }

    public int getIconResId() {
        return iconResId;
    }

    public String getRingkasanDurasi() {
        if (durasiMenit >= 60) {
            int jam = durasiMenit / 60;
            int sisaMenit = durasiMenit % 60;
            return sisaMenit == 0 ? jam + " jam" : jam + " jam " + sisaMenit + " menit";
        }
        return durasiMenit + " menit";
    }
}