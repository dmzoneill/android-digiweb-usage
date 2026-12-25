package ie.fio.dave.digiwebusage;

import static android.content.Context.MODE_PRIVATE;

import android.content.Intent;
import android.content.SharedPreferences;
import android.net.Uri;
import android.os.Bundle;
import android.view.View;
import android.widget.EditText;
import androidx.appcompat.app.AppCompatActivity;

/** Main screen for entering the Digiweb forum and broadband credentials. */
public final class DigiwebUsage extends AppCompatActivity {
  @Override
  protected void onCreate(final Bundle savedInstanceState) {
    super.onCreate(savedInstanceState);
    setContentView(R.layout.activity_main);

    DigiwebShared.appcontext = this.getApplicationContext();
    DigiwebShared.app = this;

    String prefsName = "digiweb_preferences";
    SharedPreferences prefs = getSharedPreferences(prefsName, MODE_PRIVATE);

    EditText edtText1 = (EditText) findViewById(R.id.forumusernameeditbox);
    edtText1.setText(prefs.getString("forumusernameeditbox", ""));

    EditText edtText2 = (EditText) findViewById(R.id.forumpasswordeditbox);
    edtText2.setText(prefs.getString("forumpasswordeditbox", ""));

    EditText edtText3 = (EditText) findViewById(R.id.broadbandusernameeditbox);
    edtText3.setText(prefs.getString("broadbandusernameeditbox", ""));

    EditText edtText4 = (EditText) findViewById(R.id.broadbandpasswordeditbox);
    edtText4.setText(prefs.getString("broadbandpasswordeditbox", ""));
  }

  /**
   * Saves the entered credentials and starts the usage lookup.
   *
   * @param view the button that was clicked
   */
  public void onSavedConnectClick(final View view) {
    String prefsName = "digiweb_preferences";
    SharedPreferences stored = getSharedPreferences(prefsName, MODE_PRIVATE);
    SharedPreferences.Editor edit = stored.edit();
    edit.clear();
    EditText fu = (EditText) findViewById(R.id.forumusernameeditbox);
    edit.putString("forumusernameeditbox", trimmed(fu));
    EditText fp = (EditText) findViewById(R.id.forumpasswordeditbox);
    edit.putString("forumpasswordeditbox", trimmed(fp));
    EditText bbUser = (EditText) findViewById(R.id.broadbandusernameeditbox);
    edit.putString("broadbandusernameeditbox", trimmed(bbUser));
    EditText bp = (EditText) findViewById(R.id.broadbandpasswordeditbox);
    edit.putString("broadbandpasswordeditbox", trimmed(bp));
    edit.commit();

    new DigiWebAsync().execute("Save");
  }

  /**
   * Opens the Digiweb support forums in the browser.
   *
   * @param view the button that was clicked
   */
  public void onDigiwebForumsClick(final View view) {
    String url = "http://support.smarttelecom.ie/forums/";
    Intent i = new Intent(Intent.ACTION_VIEW);
    i.setData(Uri.parse(url));
    startActivity(i);
  }

  private static String trimmed(final EditText field) {
    return field.getText().toString().trim();
  }
}
