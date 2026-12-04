package com.dastik.collegeschedule;
import android.app.PendingIntent;
import android.appwidget.AppWidgetManager;
import android.appwidget.AppWidgetProvider;
import android.content.*;
import android.widget.RemoteViews;
import java.util.Calendar;
public class ScheduleWidgetProvider extends AppWidgetProvider {
 static final String P="com.dastik.collegeschedule.PREV", N="com.dastik.collegeschedule.NEXT", T="com.dastik.collegeschedule.TODAY";
 static final String PREF="widget", KEY="day";
 static final String[] DAYS={"SUNDAY","MONDAY","TUESDAY","WEDNESDAY","THURSDAY","FRIDAY","SATURDAY"};
 static final String[][] S={
 {}, 
 {"08:30–09:10  Ózbek muzıka ádebiyatı · 32","09:15–09:55  Qaraqalpaq tili · 84","10:00–10:40  Химия · 94","10:45–11:25  Английский язык · 108","11:30–12:10  Физра · спортзал"},
 {"08:30–09:55  Solfedjio · 61","10:00–10:40  Физика · 91","10:45–11:25  Алгебра · 105"},
 {"08:30–09:10  Informatika · 110","09:15–09:55  Ózbek tili · 107","10:00–10:40  JSHT · 33","10:45–11:25  Tariyx (alternates) · 88","11:30–12:10  Shet El Adebiyatı · 31"},
 {"08:30–09:10  Biologiya · 94","09:15–09:55  Jáhán tariyxı · 95","10:00–10:40  Geometriya · 105","11:30–12:10  Mámleket hám huqıq / Tárbiya · 95"},
 {"09:15–09:55  Jáhán tariyxı · 88","10:00–10:40  Aktyor sheberligi · 69","10:45–11:25  Geografiya · 95","11:30–12:55  Teoriya · 31"},
 {"08:30–09:10  Algebra · 105","10:00–10:40  Maqom tariyxı · 32","10:45–11:25  Rus tili · 86","12:15–12:55  Qaraqalpaq tili · 84"}
 };
 static int today(){return Calendar.getInstance().get(Calendar.DAY_OF_WEEK)-1;}
 @Override public void onUpdate(Context c,AppWidgetManager m,int[] ids){int d=c.getSharedPreferences(PREF,0).getInt(KEY,today());for(int id:ids) update(c,m,id,d);}
 @Override public void onReceive(Context c,Intent i){super.onReceive(c,i);String a=i.getAction();if(P.equals(a)||N.equals(a)||T.equals(a)){int d=c.getSharedPreferences(PREF,0).getInt(KEY,today());d=P.equals(a)?(d+6)%7:N.equals(a)?(d+1)%7:today();c.getSharedPreferences(PREF,0).edit().putInt(KEY,d).apply();AppWidgetManager m=AppWidgetManager.getInstance(c);for(int id:m.getAppWidgetIds(new ComponentName(c,ScheduleWidgetProvider.class)))update(c,m,id,d);}}
 static PendingIntent pi(Context c,String a,int n){Intent i=new Intent(c,ScheduleWidgetProvider.class).setAction(a);return PendingIntent.getBroadcast(c,n,i,PendingIntent.FLAG_UPDATE_CURRENT|PendingIntent.FLAG_IMMUTABLE);}
 static void update(Context c,AppWidgetManager m,int id,int d){RemoteViews v=new RemoteViews(c.getPackageName(),R.layout.schedule_widget);v.setTextViewText(R.id.day_label,DAYS[d]);StringBuilder b=new StringBuilder();if(S[d].length==0)b.append("No classes today.\nEnjoy your day.");else for(String s:S[d])b.append("• ").append(s).append("\n");v.setTextViewText(R.id.schedule_text,b.toString().trim());v.setOnClickPendingIntent(R.id.previous_day,pi(c,P,1));v.setOnClickPendingIntent(R.id.next_day,pi(c,N,2));v.setOnClickPendingIntent(R.id.today_button,pi(c,T,3));m.updateAppWidget(id,v);}
}