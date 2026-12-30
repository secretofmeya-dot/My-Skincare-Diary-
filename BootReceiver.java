package com.myskincarediary.app;
import android.app.*; import android.content.*; import android.os.Build; import java.util.*;
public class BootReceiver extends BroadcastReceiver {
 @Override public void onReceive(Context c, Intent i) {
  if (!Intent.ACTION_BOOT_COMPLETED.equals(i.getAction())) return;
  AlarmManager am=(AlarmManager)c.getSystemService(Context.ALARM_SERVICE);
  Map<String,?> all=c.getSharedPreferences("reminders",Context.MODE_PRIVATE).getAll();
  for(Map.Entry<String,?> e:all.entrySet()) try {
   String[] v=((String)e.getValue()).split("\\n"); if(v.length<5) continue;
   Intent ri=new Intent(c,ReminderReceiver.class).putExtra("title",v[0]).putExtra("message",v[1]);
   PendingIntent pi=PendingIntent.getBroadcast(c,e.getKey().hashCode(),ri,PendingIntent.FLAG_UPDATE_CURRENT|PendingIntent.FLAG_IMMUTABLE);
   Calendar cal=Calendar.getInstance();cal.set(Calendar.HOUR_OF_DAY,Integer.parseInt(v[2]));cal.set(Calendar.MINUTE,Integer.parseInt(v[3]));cal.set(Calendar.SECOND,0);if(cal.getTimeInMillis()<=System.currentTimeMillis())cal.add(Calendar.DAY_OF_YEAR,1);
   long interval=Long.parseLong(v[4])*60L*1000L;
   if(Build.VERSION.SDK_INT>=23)am.setInexactRepeating(AlarmManager.RTC_WAKEUP,cal.getTimeInMillis(),interval,pi);else am.setRepeating(AlarmManager.RTC_WAKEUP,cal.getTimeInMillis(),interval,pi);
  } catch(Exception ignored) {}
 }
}
