package id.web.andreaskamalnathan.resepmasakan;

import android.content.Intent;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.Log;
import android.view.View;
import android.widget.Button;
import android.widget.CheckBox;
import android.widget.EditText;
import android.widget.RadioButton;
import android.widget.RadioGroup;
import android.widget.Switch;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;

import java.util.ArrayList;
import java.util.Locale;

public class TambahResepActivity extends AppCompatActivity
        implements TimePickerFragment.OnTimeSelectedListener {

    private static final String TAG = TambahResepActivity.class.getSimpleName();

    public static final String EXTRA_NAMA = "id.web.andreaskamalnathan.resepmasakan.EXTRA_NAMA";
    public static final String EXTRA_KATEGORI = "id.web.andreaskamalnathan.resepmasakan.EXTRA_KATEGORI";
    public static final String EXTRA_DURASI = "id.web.andreaskamalnathan.resepmasakan.EXTRA_DURASI";
    public static final String EXTRA_BAHAN = "id.web.andreaskamalnathan.resepmasakan.EXTRA_BAHAN";
    public static final String EXTRA_LANGKAH = "id.web.andreaskamalnathan.resepmasakan.EXTRA_LANGKAH";
    public static final String EXTRA_FAVORIT = "id.web.andreaskamalnathan.resepmasakan.EXTRA_FAVORIT";
    public static final String EXTRA_JAM_RENCANA = "id.web.andreaskamalnathan.resepmasakan.EXTRA_JAM_RENCANA";
    public static final String EXTRA_ICON_RES_ID = "id.web.andreaskamalnathan.resepmasakan.EXTRA_ICON_RES_ID";

    private static final String STATE_JAM_RENCANA = "state_jam_rencana";

    private EditText etNamaResep;
    private EditText etDurasiMenit;
    private RadioGroup rgKategori;
    private CheckBox cbPedas;
    private CheckBox cbVegetarian;
    private CheckBox cbCepat;
    private Switch swFavorit;
    private RadioGroup rgIkonResep;
    private EditText etBahan;
    private EditText etLangkah;
    private TextView tvJamRencana;

    private String jamRencanaTerpilih = "";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_tambah_resep);
        Log.d(TAG, "onCreate dipanggil");

        etNamaResep = findViewById(R.id.et_nama_resep);
        etDurasiMenit = findViewById(R.id.et_durasi_menit);
        rgKategori = findViewById(R.id.rg_kategori);
        cbPedas = findViewById(R.id.cb_pedas);
        cbVegetarian = findViewById(R.id.cb_vegetarian);
        cbCepat = findViewById(R.id.cb_cepat);
        swFavorit = findViewById(R.id.sw_favorit);
        rgIkonResep = findViewById(R.id.rg_ikon_resep);
        etBahan = findViewById(R.id.et_bahan);
        etLangkah = findViewById(R.id.et_langkah);
        tvJamRencana = findViewById(R.id.tv_jam_rencana);

        if (savedInstanceState != null) {
            jamRencanaTerpilih = savedInstanceState.getString(STATE_JAM_RENCANA, "");
            perbaruiTeksJam();
        }

        Button btnPilihJam = findViewById(R.id.btn_pilih_jam);
        btnPilihJam.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                TimePickerFragment timePicker = new TimePickerFragment();
                timePicker.show(getSupportFragmentManager(), "timePicker");
            }
        });

        Button btnSimpan = findViewById(R.id.btn_simpan_resep);
        btnSimpan.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                simpanResep();
            }
        });
    }

    @Override
    public void onTimeSelected(int jam, int menit) {
        jamRencanaTerpilih = String.format(Locale.getDefault(), "%02d:%02d", jam, menit);
        perbaruiTeksJam();
    }

    private void perbaruiTeksJam() {
        if (!TextUtils.isEmpty(jamRencanaTerpilih)) {
            tvJamRencana.setText(getString(R.string.label_jam_rencana) + ": " + jamRencanaTerpilih);
        } else {
            tvJamRencana.setText(getString(R.string.label_jam_rencana));
        }
    }

    private void simpanResep() {
        String nama = etNamaResep.getText().toString().trim();
        String durasiStr = etDurasiMenit.getText().toString().trim();

        if (TextUtils.isEmpty(nama)) {
            etNamaResep.setError(getString(R.string.error_nama_kosong));
            etNamaResep.requestFocus();
            return;
        }

        if (TextUtils.isEmpty(durasiStr)) {
            etDurasiMenit.setError(getString(R.string.error_durasi_kosong));
            etDurasiMenit.requestFocus();
            return;
        }

        int durasiMenit = Integer.parseInt(durasiStr);

        int selectedId = rgKategori.getCheckedRadioButtonId();
        RadioButton rbTerpilih = findViewById(selectedId);
        String kategori = rbTerpilih != null ? rbTerpilih.getText().toString() : getString(R.string.kat_sarapan);

        ArrayList<String> tags = new ArrayList<>();
        if (cbPedas.isChecked()) {
            tags.add(getString(R.string.tag_pedas));
        }
        if (cbVegetarian.isChecked()) {
            tags.add(getString(R.string.tag_vegetarian));
        }
        if (cbCepat.isChecked()) {
            tags.add(getString(R.string.tag_cepat));
        }
        if (!tags.isEmpty()) {
            kategori = kategori + " (" + TextUtils.join(", ", tags) + ")";
        }

        String bahan = etBahan.getText().toString().trim();
        String langkah = etLangkah.getText().toString().trim();
        boolean favorit = swFavorit.isChecked();

        int iconResId = android.R.drawable.ic_menu_gallery;
        int checkedIkonId = rgIkonResep.getCheckedRadioButtonId();
        if (checkedIkonId == R.id.rb_ikon_sarapan) {
            iconResId = android.R.drawable.ic_menu_today;
        } else if (checkedIkonId == R.id.rb_ikon_favorit) {
            iconResId = android.R.drawable.btn_star_big_on;
        }

        Intent hasilIntent = new Intent();
        hasilIntent.putExtra(EXTRA_NAMA, nama);
        hasilIntent.putExtra(EXTRA_KATEGORI, kategori);
        hasilIntent.putExtra(EXTRA_DURASI, durasiMenit);
        hasilIntent.putExtra(EXTRA_BAHAN, bahan);
        hasilIntent.putExtra(EXTRA_LANGKAH, langkah);
        hasilIntent.putExtra(EXTRA_FAVORIT, favorit);
        hasilIntent.putExtra(EXTRA_JAM_RENCANA, jamRencanaTerpilih);
        hasilIntent.putExtra(EXTRA_ICON_RES_ID, iconResId);

        setResult(RESULT_OK, hasilIntent);
        finish();
    }

    @Override
    protected void onSaveInstanceState(@NonNull Bundle outState) {
        super.onSaveInstanceState(outState);
        outState.putString(STATE_JAM_RENCANA, jamRencanaTerpilih);
    }
}