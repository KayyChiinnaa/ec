package pp.haikal;


import android.net.Uri;
import android.os.Bundle;
import android.app.Activity;
import android.content.Intent;
import android.database.Cursor;
import android.view.View;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.CheckBox;
import android.widget.EditText;
import android.widget.RadioButton;
import android.widget.Spinner;
import android.widget.TextView;
import android.widget.Toast;

public class MainActivity extends Activity {

    // Deklarasi semua variabel komponen
    EditText nis, nama;
    Button proses, home, personn, tambah, tampil, ubah, hapus;
    TextView hasil;
    RadioButton laki, perempuan;
    CheckBox pro, web, it, admin;
    Spinner jurusan;
    String kelamin, minat, kompetensi;
    String[] pilihan = {"ANM", "DKV", "RPL", "AKT", "BDP"};
    DatabaseHelper SiswaDB;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        // Inisialisasi Database Helper
        SiswaDB = new DatabaseHelper(this);

        // --- INISIALISASI SEMUA KOMPONEN UI ---
        nis = (EditText) findViewById(R.id.txtnis);
        nama = (EditText) findViewById(R.id.txtnama);
        proses = (Button) findViewById(R.id.btnproses);
        home = (Button) findViewById(R.id.btnhome);
        personn = (Button) findViewById(R.id.person);
     
        tambah = (Button) findViewById(R.id.btnTambah);
        tampil = (Button) findViewById(R.id.btnTampil);
        ubah = (Button) findViewById(R.id.btnUbah);
        hapus = (Button) findViewById(R.id.btnhapus);
        hasil = (TextView) findViewById(R.id.lbhasil);
        laki = (RadioButton) findViewById(R.id.rblaki);
        perempuan = (RadioButton) findViewById(R.id.rbperempuan);
        pro = (CheckBox) findViewById(R.id.cbpro);
        web = (CheckBox) findViewById(R.id.cbweb);
        it = (CheckBox) findViewById(R.id.cbit);
        admin = (CheckBox) findViewById(R.id.cbadmin);
        jurusan = (Spinner) findViewById(R.id.spjurusan);

        // Setup Spinner
        ArrayAdapter<String> adapter = new ArrayAdapter<String>(
                this, android.R.layout.simple_spinner_item, pilihan);
        adapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        jurusan.setAdapter(adapter);

        // --- SEMUA LISTENER TOMBOL ---
        setupButtonListeners();
    }

    private void setupButtonListeners() {
        // Listener Tombol TAMBAH
//        tambah.setOnClickListener(new View.OnClickListener() {
//            @Override
//            public void onClick(View arg0) {
//                boolean IsInserted = SiswaDB.insertData(nis.getText().toString(), nama.getText().toString());
//                if (IsInserted) {
//                    Toast.makeText(MainActivity.this, "Data tersimpan", Toast.LENGTH_SHORT).show();
//                } else {
//                    Toast.makeText(MainActivity.this, "Gagal tersimpan", Toast.LENGTH_SHORT).show();
//                }
//            }
//        });
    	tambah.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
               String nisText = nis.getText().toString().trim();
               String namaText = nama.getText().toString().trim();
               
               if (nisText.isEmpty() || namaText.isEmpty()){
            	   Toast.makeText(MainActivity.this,"Isi NIS dan Nama Terlebih dahulu",Toast.LENGTH_SHORT).show();
            	   return;
               }
               boolean isInserted = SiswaDB.insertData(nisText, namaText);
               if (isInserted){
            	   Toast.makeText(MainActivity.this,"Data berhasil di tambah",Toast.LENGTH_SHORT).show();
            	   nis.setText("");
            	   nama.setText("");
               }else {
            	   Toast.makeText(MainActivity.this,"Data tidak berhasil",Toast.LENGTH_SHORT).show();
            	   
               }
            }
        });
    	

        // Listener Tombol UBAH
        ubah.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View arg0) {
                boolean isUpdate = SiswaDB.updateData(nis.getText().toString(), nama.getText().toString());
                if (isUpdate) {
                    Toast.makeText(MainActivity.this, "Ubah data Berhasil", Toast.LENGTH_SHORT).show();
                } else {
                    Toast.makeText(MainActivity.this, "Ubah data Gagal", Toast.LENGTH_SHORT).show();
                }
            }
        });

        // Listener Tombol TAMPIL (Menggunakan Toast)
        tampil.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View arg0) {
                Cursor res = SiswaDB.getAllData();
                if (res.getCount() == 0) {
                    // Menampilkan pesan error dengan Toast jika tidak ada data
                    Toast.makeText(MainActivity.this, "Tidak ada data", Toast.LENGTH_LONG).show();
                    return;
                }
                
                // Membuat string untuk menampung semua data
                StringBuffer buffer = new StringBuffer();
                while (res.moveToNext()) {
                    buffer.append("NIS : " + res.getString(0) + "\n");
                    buffer.append("Nama : " + res.getString(1) + "\n\n");
                }
                
                // Menampilkan semua data dengan Toast
                Toast.makeText(MainActivity.this, buffer.toString(), Toast.LENGTH_LONG).show();
            }
        });
        
        hapus.setOnClickListener(new View.OnClickListener() {
			
			@Override
			public void onClick(View arg0) {
				// TODO Auto-generated method stub
				int IsDelete = SiswaDB.deleteData(nis.getText().toString());
				
				if(IsDelete == 1){
					Toast.makeText(MainActivity.this, "Hapus Data Berhasil", Toast.LENGTH_SHORT).show();
				}
			}
		});

        // Listener Tombol PROSES
        proses.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View arg0) {
                // Cek kelamin
                if (laki.isChecked() && !perempuan.isChecked()) {
                    kelamin = "Laki-Laki";
                } else if (!laki.isChecked() && perempuan.isChecked()) {
                    kelamin = "Perempuan";
                } else {
                    kelamin = "Belum dipilih";
                }

                // Cek minat
                minat = "";
                if (pro.isChecked()) minat += pro.getText() + " ";
                if (web.isChecked()) minat += web.getText() + " ";
                if (it.isChecked()) minat += it.getText() + " ";
                if (admin.isChecked()) minat += admin.getText() + " ";

                // Ambil jurusan dari spinner
                kompetensi = jurusan.getSelectedItem().toString();

                // Tampilkan hasil di TextView
                String hasilText = "NIS = " + nis.getText().toString() +
                        "\nNama Anda = " + nama.getText().toString() +
                        "\nGender = " + kelamin +
                        "\nMinat = " + minat +
                        "\nJurusan = " + kompetensi;
                hasil.setText(hasilText);
                
                // Tampilkan hasil dengan Toast
                Toast.makeText(getApplication(), hasilText, Toast.LENGTH_SHORT).show();
            }
        });

        // Listener Radio Button (agar eksklusif)
        laki.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                if (laki.isChecked()) perempuan.setChecked(false);
            }
        });

        perempuan.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                if (perempuan.isChecked()) laki.setChecked(false);
            }
        });

        // Listener Tombol HOME
        home.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View arg0) {
                Intent halHome = new Intent(MainActivity.this, Dasboard.class);
                startActivity(halHome);
                finish();
            }
        });

        // Listener Tombol PERSON
        personn.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View arg0) {
                Person person = new Person();
                person.setName("Rendyy");
                person.setAge(17);
                person.setEmail("Rendyy@gmail.com");
                person.setCity("Bandung");

                Intent pindah_person = new Intent(MainActivity.this, Personal.class);
                pindah_person.putExtra(Personal.EXTRA_PERSON, person);
                startActivity(pindah_person);
            }
        });

        // Listener Tombol PHONE
      
    }
}