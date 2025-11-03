package pplg1.ghifari;

import android.app.Activity;
import android.os.Bundle;
import android.widget.TextView;

public class Personal extends Activity {

    public static final String EXTRA_PERSON = "extra_person";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_personal);

        TextView personal = (TextView) findViewById(R.id.txtPersonal);
        Person person = getIntent().getParcelableExtra(EXTRA_PERSON);

        if (person != null) {
            String text = "Nama : " + person.getName() + ",\n" +
                    "Email : " + person.getEmail() + ",\n" +
                    "Umur : " + person.getAge() + ",\n" +
                    "Asal : " + person.getCity();
            personal.setText(text);
        } else {
            personal.setText("Data personal tidak ditemukan.");
        }
    }
}