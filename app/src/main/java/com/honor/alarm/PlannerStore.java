package com.honor.alarm;
import android.content.*;import android.database.sqlite.*;import android.database.Cursor;
public final class PlannerStore extends SQLiteOpenHelper {
 public PlannerStore(Context c){super(c,"planner.db",null,1);}
 public void onCreate(SQLiteDatabase db){db.execSQL("CREATE TABLE tasks (_id INTEGER PRIMARY KEY AUTOINCREMENT,title TEXT NOT NULL,day INTEGER NOT NULL,done INTEGER NOT NULL DEFAULT 0)");db.execSQL("CREATE TABLE reminders (_id INTEGER PRIMARY KEY AUTOINCREMENT,title TEXT NOT NULL,at INTEGER NOT NULL,repeat_mode TEXT NOT NULL,solar_day INTEGER NOT NULL,hour INTEGER NOT NULL,minute INTEGER NOT NULL,enabled INTEGER NOT NULL DEFAULT 1)");}
 public void onUpgrade(SQLiteDatabase db,int old,int next){}
 public long addTask(String title,long day){ContentValues v=new ContentValues();v.put("title",title);v.put("day",day);return getWritableDatabase().insertOrThrow("tasks",null,v);}
 public void done(long id,boolean done){ContentValues v=new ContentValues();v.put("done",done?1:0);getWritableDatabase().update("tasks",v,"_id=?",new String[]{Long.toString(id)});}
 public void deleteTask(long id){getWritableDatabase().delete("tasks","_id=?",new String[]{Long.toString(id)});}
 public Cursor tasks(long day){return getReadableDatabase().query("tasks",null,"day<=? AND done=0",new String[]{Long.toString(day)},null,null,"day,_id");}
 public Cursor allTasks(){return getReadableDatabase().query("tasks",null,null,null,null,null,"done,day,_id");}
 public long addReminder(String title,long at,String mode,int day,int hour,int minute){ContentValues v=new ContentValues();v.put("title",title);v.put("at",at);v.put("repeat_mode",mode);v.put("solar_day",day);v.put("hour",hour);v.put("minute",minute);return getWritableDatabase().insertOrThrow("reminders",null,v);}
}