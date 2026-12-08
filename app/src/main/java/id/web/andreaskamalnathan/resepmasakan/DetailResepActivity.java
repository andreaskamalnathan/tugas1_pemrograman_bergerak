package id.web.andreaskamalnathan.resepmasakan;

import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.Log;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

public class DetailResepActivity extends AppCompatActivity {

    private static final String TAG = DetailResepActivity.class.getSimpleName();

    public static final String EXTRA_DETAIL_NAMA = "id.web.andreaskamalnathan.resepmasakan.EXTRA_DETAIL_NAMA";
    public static final String EXTRA_DETAIL_KATEGORI = "id.web.andreaskamalnathan.resepmasakan.EXTRA_DETAIL_KATEGORI";
    public static final String EXTRA_DETAIL_DURASI = "id.web.andreaskamalnathan.resepmasakan.EXTRA_DETAIL_DURASI";
    public static final String EXTRA_DETAIL_BAHAN = "id.web.andreaskamalnathan.resepmasakan.EXTRA_DETAIL_BAHAN";
    public static final String EXTRA_DETAIL_LANGKAH = "id.web.andreaskamalnathan.resepmasakan.EXTRA_DETAIL_LANGKAH";
    public static final String EXTRA_DETAIL_FAVORIT = "id.web.andreaskamalnathan.resepmasakan.EXTRA_DETAIL_FAVORIT";

    private String nama;
    private String kategori;
    private int durasi;
    private String bahan;
    private String langkah;
    private boolean favorit;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_detail_resep);
        Log.d(TAG, "onCreate dipanggil");

        Intent intent = getIntent();
        nama = intent.getStringExtra(EXTRA_DETAIL_NAMA);
        kategori = intent.getStringExtra(EXTRA_DETAIL_KATEGORI);
        durasi = intent.getIntExtra(EXTRA_DETAIL_DURASI, 0);
        bahan = intent.getStringExtra(EXTRA_DETAIL_BAHAN);
        langkah = intent.getStringExtra(EXTRA_DETAIL_LANGKAH);
        favorit = intent.getBooleanExtra(EXTRA_DETAIL_FAVORIT, false);

        Button btnKembali = findViewById(R.id.btn_kembali);
        btnKembali.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Log.d(TAG, "Tombol Kembali diklik, menutup DetailResepActivity");
                finish();
            }
        });

        TextView tvNama = findViewById(R.id.tv_detail_nama);
        TextView tvMeta = findViewById(R.id.tv_detail_meta);
        TextView tvBahan = findViewById(R.id.tv_detail_bahan);
        TextView tvLangkah = findViewById(R.id.tv_detail_langkah);

        tvNama.setText(nama);

        String meta = (kategori != null ? kategori : "") + " • " + durasi + " menit";
        if (favorit) {
            meta = meta + " • ★ Favorit";
        }
        tvMeta.setText(meta);

        tvBahan.setText(!TextUtils.isEmpty(bahan) ? bahan : getString(R.string.tidak_ada_bahan));
        tvLangkah.setText(!TextUtils.isEmpty(langkah) ? langkah : getString(R.string.tidak_ada_langkah));

        Button btnBagikan = findViewById(R.id.btn_bagikan);
        btnBagikan.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                bagikanResep();
            }
        });

        Button btnCariVideo = findViewById(R.id.btn_cari_video);
        btnCariVideo.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                cariVideoTutorial();
            }
        });
    }

    private void bagikanResep() {
        String teks = getString(
                R.string.teks_bagikan_resep,
                nama != null ? nama : "",
                kategori != null ? kategori : "",
                durasi,
                bahan != null ? bahan : "",
                langkah != null ? langkah : ""
        );

        Intent sendIntent = new Intent(Intent.ACTION_SEND);
        sendIntent.putExtra(Intent.EXTRA_TEXT, teks);
        sendIntent.setType("text/plain");

        Intent chooser = Intent.createChooser(sendIntent, getString(R.string.btn_bagikan_resep));
        if (chooser.resolveActivity(getPackageManager()) != null) {
            startActivity(chooser);
        } else {
            Log.w(TAG, "Tidak ada aplikasi yang bisa membagikan teks resep");
        }
    }

    private void cariVideoTutorial() {
        String query = Uri.encode("resep " + (nama != null ? nama : ""));
        Uri uri = Uri.parse("https://www.youtube.com/results?search_query=" + query);
        Intent viewIntent = new Intent(Intent.ACTION_VIEW, uri);
        try {
            startActivity(viewIntent);
        } catch (android.content.ActivityNotFoundException e) {
            Log.w(TAG, "Tidak ada aplikasi untuk membuka pencarian video", e);
        }
    }
}