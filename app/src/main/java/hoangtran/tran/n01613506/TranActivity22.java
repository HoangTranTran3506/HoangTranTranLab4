/** HoangTranTran - CENG258 - N01613506 **/
package hoangtran.tran.n01613506;
import android.content.Intent;
import android.os.Bundle;
import android.util.Log;
import android.view.Menu;
import android.view.MenuItem;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.Toolbar;

public class TranActivity22 extends AppCompatActivity {
    private static final String TAG = "TranActivity22";
    private static int imageIndex = 0;
    private final int[] imageResources = {
            R.drawable.bee,
            R.drawable.macaron,
            R.drawable.cake
    };

    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_second);

        TextView textDisplay = findViewById(R.id.textDisplay);
        ImageView imageView = findViewById(R.id.imageView);

        Toolbar toolbar = findViewById(R.id.toolbar);
        setSupportActionBar(toolbar);

        // Get the passed data
        Intent intent = getIntent();
        long userInput = intent.getLongExtra("number",-1);

        // Display the data
        if (userInput != -1) {
            String displayText = "Number: " + userInput;
            textDisplay.setText(displayText);
        }
        else{
            textDisplay.setText(R.string.no_num);
        }

        // Set rotating image
        imageView.setImageResource(imageResources[imageIndex]);
        imageIndex = (imageIndex + 1) % imageResources.length;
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
    @Override
    public void onBackPressed() {
        TextView textDisplay = findViewById(R.id.textDisplay);
        Log.d(TAG, "Back Pressed - Value: " + textDisplay.getText().toString());
        super.onBackPressed();
    }

}


