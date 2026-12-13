package com.novaos.mobile;

import android.app.Activity;
import android.content.ActivityNotFoundException;
import android.content.Intent;
import android.net.Uri;
import android.webkit.JavascriptInterface;
import android.widget.Toast;

/** Pont entre la page NovaOS et les applis natives Messages et Mail d'Android. */
public class NovaBridge {

    private final Activity activity;

    public NovaBridge(Activity activity) {
        this.activity = activity;
    }

    @JavascriptInterface
    public void openSms(String number, String text) {
        Intent i = new Intent(Intent.ACTION_SENDTO, Uri.parse("smsto:" + Uri.encode(number)));
        i.putExtra("sms_body", text);
        launch(i);
    }

    @JavascriptInterface
    public void openMail(String to, String subject, String body) {
        Intent i = new Intent(Intent.ACTION_SENDTO, Uri.parse("mailto:" + Uri.encode(to)));
        i.putExtra(Intent.EXTRA_SUBJECT, subject);
        i.putExtra(Intent.EXTRA_TEXT, body);
        launch(i);
    }

    private void launch(final Intent intent) {
        activity.runOnUiThread(() -> {
            try {
                activity.startActivity(intent);
            } catch (ActivityNotFoundException e) {
                Toast.makeText(activity, "Aucune appli compatible sur ce téléphone", Toast.LENGTH_SHORT).show();
            }
        });
    }
}
