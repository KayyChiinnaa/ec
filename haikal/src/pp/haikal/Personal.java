package pp.haikal;

import android.os.Bundle;
import android.app.Activity;

import android.widget.TextView;

public class Personal extends Activity {

	public static final String EXSTRA_PERSON = "extra_person";
	protected static final String EXTRA_PERSON = null;
	
	@Override
	protected void onCreate(Bundle savedInstanceState) {
	    super.onCreate(savedInstanceState);
	    setContentView(R.layout.activity_personal);
	    
	    TextView personal = (TextView) findViewById(R.id.txtPersonal);
	    
	    // Mengambil objek Person dari Intent
	    Person person = getIntent().getParcelableExtra(EXSTRA_PERSON);
	    
	    // Periksa apakah objek person berhasil diterima (tidak null)
	    if (person != null) {
	        String text = "Nama : " + person.getName() + ",\n" +
	                      "Email : " + person.getEmail() + ",\n" +
	                      "Umur : " + person.getAge() + ",\n" +
	                      "Asal : " + person.getCity();
	        personal.setText(text);
	    } else {
	        // Tampilkan pesan jika data tidak ditemukan
	        personal.setText("Data personal tidak ditemukan.");
	    }
	}
}