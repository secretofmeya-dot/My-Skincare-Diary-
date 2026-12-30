package com.myskincarediary.app;

import android.Manifest;
import android.app.*;
import android.content.*;
import android.content.pm.PackageManager;
import android.os.Build;
import android.os.Bundle;
import android.webkit.*;
import android.widget.Toast;
import java.util.Calendar;

public class MainActivity extends Activity {
    private WebView web;
    @Override public void onCreate(Bundle b) {
        super.onCreate(b);
        getWindow().setStatusBarColor(android.graphics.Color.rgb(250,246,242));
        getWindow().setNavigationBarColor(android.graphics.Color.rgb(250,246,242));
        if (Build.VERSION.SDK_INT >= 23) getWindow().getDecorView().setSystemUiVisibility(android.view.View.SYSTEM_UI_FLAG_LIGHT_STATUS_BAR | android.view.View.SYSTEM_UI_FLAG_LIGHT_NAVIGATION_BAR);
        if (Build.VERSION.SDK_INT >= 33 && checkSelfPermission(Manifest.permission.POST_NOTIFICATIONS) != PackageManager.PERMISSION_GRANTED) requestPermissions(new String[]{Manifest.permission.POST_NOTIFICATIONS}, 10);
        ReminderReceiver.createChannel(this);
        web = new WebView(this); web.setBackgroundColor(android.graphics.Color.rgb(250,246,242));
        WebSettings s = web.getSettings(); s.setJavaScriptEnabled(true); s.setDomStorageEnabled(true); s.setAllowFileAccess(true); s.setAllowContentAccess(false);
        web.addJavascriptInterface(new NativeBridge(), "AndroidReminders");
        setContentView(web); web.loadUrl("file:///android_asset/index.html");
    }
    public class NativeBridge {
        @JavascriptInterface public void schedule(String id, String title, String message, int hour, int minute, boolean enabled) {
            Intent i = new Intent(MainActivity.this, ReminderReceiver.class); i.putExtra("title", title); i.putExtra("message", message);
            int request = id.hashCode(); PendingIntent pi = PendingIntent.getBroadcast(MainActivity.this, request, i, PendingIntent.FLAG_UPDATE_CURRENT | PendingIntent.FLAG_IMMUTABLE);
            AlarmManager am = (AlarmManager)getSystemService(ALARM_SERVICE); am.cancel(pi);
            if (!enabled) return;
            Calendar c = Calendar.getInstance(); c.set(Calendar.HOUR_OF_DAY, hour); c.set(Calendar.MINUTE, minute); c.set(Calendar.SECOND, 0);
            if (c.getTimeInMillis() <= System.currentTimeMillis()) c.add(Calendar.DAY_OF_YEAR, 1);
            if (Build.VERSION.SDK_INT >= 23) am.setInexactRepeating(AlarmManager.RTC_WAKEUP, c.getTimeInMillis(), AlarmManager.INTERVAL_DAY, pi);
            else am.setRepeating(AlarmManager.RTC_WAKEUP, c.getTimeInMillis(), AlarmManager.INTERVAL_DAY, pi);
            getSharedPreferences("reminders", MODE_PRIVATE).edit().putString(id, title+"\n"+message+"\n"+hour+"\n"+minute+"\n1440").apply();
        }
        @JavascriptInterface public void scheduleInterval(String id, String title, String message, int hour, int minute, int intervalHours, boolean enabled) {
            Intent i = new Intent(MainActivity.this, ReminderReceiver.class); i.putExtra("title", title); i.putExtra("message", message);
            int request = id.hashCode(); PendingIntent pi = PendingIntent.getBroadcast(MainActivity.this, request, i, PendingIntent.FLAG_UPDATE_CURRENT | PendingIntent.FLAG_IMMUTABLE);
            AlarmManager am = (AlarmManager)getSystemService(ALARM_SERVICE); am.cancel(pi);
            if (!enabled) { getSharedPreferences("reminders", MODE_PRIVATE).edit().remove(id).apply(); return; }
            Calendar c = Calendar.getInstance(); c.set(Calendar.HOUR_OF_DAY, hour); c.set(Calendar.MINUTE, minute); c.set(Calendar.SECOND, 0);
            if (c.getTimeInMillis() <= System.currentTimeMillis()) c.add(Calendar.DAY_OF_YEAR, 1);
            long interval = Math.max(1, intervalHours) * 60L * 60L * 1000L;
            if (Build.VERSION.SDK_INT >= 23) am.setInexactRepeating(AlarmManager.RTC_WAKEUP, c.getTimeInMillis(), interval, pi);
            else am.setRepeating(AlarmManager.RTC_WAKEUP, c.getTimeInMillis(), interval, pi);
            getSharedPreferences("reminders", MODE_PRIVATE).edit().putString(id, title+"\n"+message+"\n"+hour+"\n"+minute+"\n"+(intervalHours*60)).apply();
        }
        @JavascriptInterface public void toast(String message) { runOnUiThread(() -> Toast.makeText(MainActivity.this, message, Toast.LENGTH_SHORT).show()); }
    }
    @Override public void onBackPressed() { if (web != null && web.canGoBack()) web.goBack(); else super.onBackPressed(); }
}
