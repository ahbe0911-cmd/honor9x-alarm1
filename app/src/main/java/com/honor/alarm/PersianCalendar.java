package com.honor.alarm;
import android.icu.util.Calendar;
import android.icu.util.ULocale;
public final class PersianCalendar {
 private static Calendar calendar(){return Calendar.getInstance(new ULocale("fa_IR@calendar=persian"));}
 public static int[] date(long millis){Calendar c=calendar();c.setTimeInMillis(millis);return new int[]{c.get(Calendar.YEAR),c.get(Calendar.MONTH)+1,c.get(Calendar.DAY_OF_MONTH)};}
 public static long time(int y,int m,int d,int h,int min){Calendar c=calendar();c.clear();c.setLenient(false);c.set(y,m-1,d,h,min,0);return c.getTimeInMillis();}
 public static int days(int y,int m){Calendar c=calendar();c.clear();c.set(y,m-1,1);return c.getActualMaximum(Calendar.DAY_OF_MONTH);}
 public static int weekday(int y,int m,int d){Calendar c=calendar();c.setTimeInMillis(time(y,m,d,12,0));return c.get(Calendar.DAY_OF_WEEK)%7;}
 public static long nextMonthly(long after,int day,int hour,int minute){int[] p=date(after);int y=p[0],m=p[1];for(int i=0;i<24;i++){if(day<=days(y,m)){long t=time(y,m,day,hour,minute);if(t>after)return t;}if(++m>12){m=1;y++;}}throw new IllegalArgumentException("Invalid day");}
 public static final String[] MONTHS={"فروردین","اردیبهشت","خرداد","تیر","مرداد","شهریور","مهر","آبان","آذر","دی","بهمن","اسفند"};
}