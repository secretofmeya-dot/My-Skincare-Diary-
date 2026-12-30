package com.myskincarediary.app;
import android.app.*; import android.content.*; import android.os.Build;
public class ReminderReceiver extends BroadcastReceiver {
    static final String CHANNEL = "skincare_reminders";
    static void createChannel(Context c) { if (Build.VERSION.SDK_INT >= 26) { NotificationChannel ch = new NotificationChannel(CHANNEL, "Skincare reminders", NotificationManager.IMPORTANCE_DEFAULT); ch.setDescription("Pengingat rutinitas skincare harian"); ((NotificationManager)c.getSystemService(Context.NOTIFICATION_SERVICE)).createNotificationChannel(ch); } }
    @Override public void onReceive(Context c, Intent i) {
        createChannel(c); String title = i.getStringExtra("title"); String msg = i.getStringExtra("message");
        Notification.Builder b = Build.VERSION.SDK_INT >= 26 ? new Notification.Builder(c, CHANNEL) : new Notification.Builder(c);
        b.setSmallIcon(android.R.drawable.ic_lock_idle_alarm).setContentTitle(title == null ? "My Skincare Diary" : title).setContentText(msg == null ? "Waktunya skincare!" : msg).setAutoCancel(true);
        ((NotificationManager)c.getSystemService(Context.NOTIFICATION_SERVICE)).notify((int)System.currentTimeMillis(), b.build());
    }
}
