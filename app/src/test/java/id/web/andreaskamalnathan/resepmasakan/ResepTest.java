package id.web.andreaskamalnathan.resepmasakan;

import org.junit.Before;
import org.junit.Test;
import org.junit.runner.RunWith;
import org.junit.runners.JUnit4;

import static org.junit.Assert.assertEquals;

@RunWith(JUnit4.class)
public class ResepTest {

    private Resep resepCepat;
    private Resep resepLama;

    @Before
    public void setUp() {
        resepCepat = new Resep(
                "Telur Dadar",
                "Sarapan",
                10,
                "Telur",
                "Goreng",
                false,
                android.R.drawable.ic_menu_gallery
        );
        resepLama = new Resep(
                "Rendang Daging",
                "Makan Siang",
                90,
                "Daging",
                "Masak",
                true,
                android.R.drawable.ic_menu_gallery
        );
    }

    @Test
    public void formatDurasiKurangDariSatuJam() {
        assertEquals("10 menit", resepCepat.getRingkasanDurasi());
    }

    @Test
    public void formatDurasiLebihDariSatuJam() {
        assertEquals("1 jam 30 menit", resepLama.getRingkasanDurasi());
    }
}