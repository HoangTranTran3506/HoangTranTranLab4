package hoangtran.tran.n01613506;

import android.app.Activity;
import android.content.Intent;
import android.net.Uri;
import android.view.MenuItem;

public class MenuHelper {
    public static boolean handleMenuSelection(Activity activity, MenuItem item) {
        int itemId = item.getItemId();

        if (itemId == R.id.action_dial) {
            Intent dialIntent = new Intent(Intent.ACTION_DIAL);
            dialIntent.setData(Uri.parse("tel:1234567890"));
            activity.startActivity(dialIntent);
            return true;

        } else if (itemId == R.id.action_exit) {
            activity.finishAffinity();
            System.exit(0);
            return true;

        } else if (itemId == R.id.action_help) {
            Intent helpIntent = new Intent(Intent.ACTION_VIEW,
                    Uri.parse("https://github.com/HoangTranTran3506/HoangTranTranLab4"));
            activity.startActivity(helpIntent);
            return true;

        } else {
            return false;
        }
    }
}
