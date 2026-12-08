package id.web.andreaskamalnathan.resepmasakan;

import android.content.DialogInterface;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.util.Log;
import android.view.ContextMenu;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import android.widget.Toast;

import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.google.android.material.floatingactionbutton.FloatingActionButton;

import java.util.ArrayList;
import java.util.List;

public class MainActivity extends AppCompatActivity {

    private static final String TAG = MainActivity.class.getSimpleName();
    private static final int REQUEST_TAMBAH_RESEP = 1;

    private RecyclerView rvResep;
    private ResepAdapter adapter;
    private List<Resep> daftarResep;
    private int posisiTerpilih = -1;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);
        Log.d(TAG, "onCreate dipanggil");

        siapkanDataAwal();

        rvResep = findViewById(R.id.rv_resep);
        rvResep.setLayoutManager(new LinearLayoutManager(this));

        adapter = new ResepAdapter(this, daftarResep, new ResepAdapter.OnItemClickListener() {
            @Override
            public void onItemClick(Resep resep, int position) {
                Log.d(TAG, "Membuka detail resep: " + resep.getNama());
                Intent intent = new Intent(MainActivity.this, DetailResepActivity.class);
                intent.putExtra(DetailResepActivity.EXTRA_DETAIL_NAMA, resep.getNama());
                intent.putExtra(DetailResepActivity.EXTRA_DETAIL_KATEGORI, resep.getKategori());
                intent.putExtra(DetailResepActivity.EXTRA_DETAIL_DURASI, resep.getDurasiMenit());
                intent.putExtra(DetailResepActivity.EXTRA_DETAIL_BAHAN, resep.getBahan());
                intent.putExtra(DetailResepActivity.EXTRA_DETAIL_LANGKAH, resep.getLangkah());
                intent.putExtra(DetailResepActivity.EXTRA_DETAIL_FAVORIT, resep.isFavorit());
                startActivity(intent);
            }

            @Override
            public void onItemLongClick(Resep resep, int position, View itemView) {
                posisiTerpilih = position;
                openContextMenu(itemView);
            }
        });
        rvResep.setAdapter(adapter);
        registerForContextMenu(rvResep);

        FloatingActionButton fabTambah = findViewById(R.id.fab_tambah);
        fabTambah.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Log.d(TAG, "FAB Tambah Resep diklik");
                Intent intent = new Intent(MainActivity.this, TambahResepActivity.class);
                startActivityForResult(intent, REQUEST_TAMBAH_RESEP);
            }
        });
    }

    private void siapkanDataAwal() {
        daftarResep = new ArrayList<>();
        daftarResep.add(new Resep(
                "Nasi Goreng Kampung",
                "Makan Malam",
                20,
                "Nasi putih, bawang merah, bawang putih, cabai rawit, telur, kecap manis",
                "Tumis bumbu halus hingga harum, masukkan telur dan orak-arik, tambahkan nasi dan kecap, aduk rata.",
                true,
                android.R.drawable.ic_menu_gallery
        ));
        daftarResep.add(new Resep(
                "Telur Dadar Sayur",
                "Sarapan",
                10,
                "3 butir telur, daun bawang, wortel parut, garam, merica",
                "Kocok telur bersama sayuran dan bumbu, lalu goreng dengan minyak panas hingga matang kecokelatan.",
                false,
                android.R.drawable.ic_menu_today
        ));
        daftarResep.add(new Resep(
                "Ayam Kecap Pedas",
                "Makan Siang",
                35,
                "500 gr ayam potong, kecap manis, bawang bombay, bawang putih, cabai merah",
                "Ungkep ayam sebentar, tumis bawang dan cabai, masukkan ayam serta kecap, masak hingga bumbu meresap.",
                true,
                android.R.drawable.ic_menu_compass
        ));
    }

    @Override
    public boolean onCreateOptionsMenu(Menu menu) {
        getMenuInflater().inflate(R.menu.menu_main, menu);
        return true;
    }

    @Override
    public boolean onOptionsItemSelected(MenuItem item) {
        int id = item.getItemId();
        if (id == R.id.action_tentang) {
            tampilkanDialogTentang();
            return true;
        } else if (id == R.id.action_referensi) {
            bukaReferensiMasak();
            return true;
        }
        return super.onOptionsItemSelected(item);
    }

    private void tampilkanDialogTentang() {
        AlertDialog.Builder builder = new AlertDialog.Builder(this);
        builder.setTitle(R.string.dialog_tentang_judul);
        builder.setMessage(R.string.dialog_tentang_pesan);
        builder.setPositiveButton(R.string.ok, new DialogInterface.OnClickListener() {
            @Override
            public void onClick(DialogInterface dialog, int which) {
                dialog.dismiss();
            }
        });
        builder.show();
    }

    private void bukaReferensiMasak() {
        Uri uri = Uri.parse(getString(R.string.url_referensi_masak));
        Intent intent = new Intent(Intent.ACTION_VIEW, uri);
        if (intent.resolveActivity(getPackageManager()) != null) {
            startActivity(intent);
        } else {
            Log.w(TAG, "Tidak ada aplikasi browser yang tersedia untuk membuka URL");
        }
    }

    @Override
    protected void onActivityResult(int requestCode, int resultCode, Intent data) {
        super.onActivityResult(requestCode, resultCode, data);
        if (requestCode == REQUEST_TAMBAH_RESEP && resultCode == RESULT_OK && data != null) {
            String nama = data.getStringExtra(TambahResepActivity.EXTRA_NAMA);
            String kategori = data.getStringExtra(TambahResepActivity.EXTRA_KATEGORI);
            int durasi = data.getIntExtra(TambahResepActivity.EXTRA_DURASI, 15);
            String bahan = data.getStringExtra(TambahResepActivity.EXTRA_BAHAN);
            String langkah = data.getStringExtra(TambahResepActivity.EXTRA_LANGKAH);
            boolean favorit = data.getBooleanExtra(TambahResepActivity.EXTRA_FAVORIT, false);

            int fallbackIcon = favorit
                    ? android.R.drawable.btn_star_big_on
                    : android.R.drawable.ic_menu_gallery;
            int iconResId = data.getIntExtra(TambahResepActivity.EXTRA_ICON_RES_ID, fallbackIcon);

            Resep resepBaru = new Resep(nama, kategori, durasi, bahan, langkah, favorit, iconResId);
            daftarResep.add(0, resepBaru);
            adapter.notifyItemInserted(0);
            rvResep.scrollToPosition(0);

            Toast.makeText(
                    this,
                    getString(R.string.pesan_resep_ditambahkan, nama),
                    Toast.LENGTH_SHORT
            ).show();
        }
    }

    @Override
    public void onCreateContextMenu(ContextMenu menu, View v, ContextMenu.ContextMenuInfo menuInfo) {
        super.onCreateContextMenu(menu, v, menuInfo);
        if (posisiTerpilih >= 0 && posisiTerpilih < daftarResep.size()) {
            menu.setHeaderTitle(daftarResep.get(posisiTerpilih).getNama());
            menu.add(0, 101, 0, R.string.ctx_hapus_resep);
        }
    }

    @Override
    public boolean onContextItemSelected(MenuItem item) {
        if (item.getItemId() == 101 && posisiTerpilih >= 0 && posisiTerpilih < daftarResep.size()) {
            Resep dihapus = daftarResep.remove(posisiTerpilih);
            adapter.notifyItemRemoved(posisiTerpilih);
            Toast.makeText(
                    this,
                    getString(R.string.pesan_resep_dihapus, dihapus.getNama()),
                    Toast.LENGTH_SHORT
            ).show();
            posisiTerpilih = -1;
            return true;
        }
        return super.onContextItemSelected(item);
    }
}