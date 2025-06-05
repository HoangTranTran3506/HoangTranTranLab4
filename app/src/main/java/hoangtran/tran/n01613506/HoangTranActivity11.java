/** HoangTranTran - CENG258 - N01613506 **/
package hoangtran.tran.n01613506;


import android.content.Intent;
import android.os.Bundle;
import android.util.Log;
import android.view.Menu;
import android.view.MenuItem;
import android.widget.EditText;
import android.widget.ImageButton;
import androidx.activity.EdgeToEdge;
import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.Toolbar;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import com.google.android.material.snackbar.Snackbar;

public class HoangTranActivity11 extends AppCompatActivity {
    private EditText editNumber;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);

        editNumber = findViewById(R.id.editNumber);
        ImageButton btnStart = findViewById(R.id.btnStart);

        Toolbar toolbar = findViewById(R.id.toolbar);
        setSupportActionBar(toolbar);

        btnStart.setOnClickListener(v -> Snackbar.make(v, getString(R.string.full_name), Snackbar.LENGTH_INDEFINITE)
                .setAction(getString(R.string.start), view -> {
                    String input = editNumber.getText().toString().trim();
                    Intent intent = new Intent(HoangTranActivity11.this, TranActivity22.class);
                    if (!input.isEmpty()) {
                        try {
                            long value = Long.parseLong(input);
                            intent.putExtra("number", value);
                        } catch (NumberFormatException e) {
                            Log.e(getString(R.string.tag), getString(R.string.invalid_msg), e);
                        }
                    }
                    editNumber.setText("");
                    startActivity(intent);
                }).show());



        ViewCompat.setOnApplyWindowInsetsListener(

                findViewById(R.id.main), (v, insets) ->

                {
                    Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
                    v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
                    return insets;
                });
    }

    @Override
    protected void onResume() {
        super.onResume();
        Log.d(getString(R.string.tag), getString(R.string.full_name) + " " + getString(R.string.std_id) + getString(R.string.resume));
    }

    @Override
    public boolean onCreateOptionsMenu(Menu menu) {
        getMenuInflater().inflate(R.menu.menu_main, menu);
        return true;
    }

    @Override
    public boolean onOptionsItemSelected(@NonNull MenuItem item) {
        if (MenuHelper.handleMenuSelection(this, item)) {
            return true;
        }
        return super.onOptionsItemSelected(item);
    }


}
