package com.cyberai.app;

import android.app.Activity;
import android.os.Bundle;
import android.content.Intent;
import android.widget.*;
import android.graphics.Color;
import android.view.Gravity;

public class MainActivity extends Activity {
  LinearLayout log; EditText command;
  void line(String s) { TextView t=new TextView(this); t.setText(s); t.setTextColor(Color.rgb(160,255,180)); t.setTextSize(13); t.setPadding(8,5,8,5); log.addView(t); }
  public void onCreate(Bundle b) { super.onCreate(b); getWindow().getDecorView().setBackgroundColor(Color.rgb(8,15,12));
    LinearLayout root=new LinearLayout(this); root.setOrientation(1); root.setPadding(14,18,14,14); setContentView(root);
    TextView title=new TextView(this); title.setText("CYBER-AI  /  JHON"); title.setTextColor(Color.GREEN); title.setTextSize(24); root.addView(title);
    TextView info=new TextView(this); info.setText("Defensive security assistant • Termux bridge\nConnect Termux separately and enable: Settings → Allow external apps"); info.setTextColor(Color.LTGRAY); info.setPadding(0,8,0,12); root.addView(info);
    ScrollView scroll=new ScrollView(this); log=new LinearLayout(this); log.setOrientation(1); scroll.addView(log); root.addView(scroll,new LinearLayout.LayoutParams(-1,0,1));
    line("JHON ready. Safe diagnostic commands only in this starter build.");
    command=new EditText(this); command.setSingleLine(true); command.setHint("Try: pwd, ls, whoami, uname -a"); command.setTextColor(Color.WHITE); command.setHintTextColor(Color.GRAY); root.addView(command);
    Button run=new Button(this); run.setText("APPROVE & RUN IN TERMUX"); root.addView(run);
    run.setOnClickListener(v -> { String c=command.getText().toString().trim(); if(!allowed(c)){ line("Blocked: this starter supports read-only diagnostics only."); return; }
      new android.app.AlertDialog.Builder(this).setTitle("Approve command?").setMessage(c).setNegativeButton("Cancel",null).setPositiveButton("Run",(d,w)->runTermux(c)).show(); });
  }
  boolean allowed(String c) { return c.equals("pwd")||c.equals("ls")||c.equals("whoami")||c.equals("id")||c.equals("date")||c.equals("uname -a")||c.equals("python --version")||c.equals("pkg list-installed"); }
  void runTermux(String c) { try { Intent i=new Intent("com.termux.RUN_COMMAND"); i.setClassName("com.termux","com.termux.app.RunCommandService"); i.putExtra("com.termux.RUN_COMMAND_PATH","/data/data/com.termux/files/usr/bin/sh"); i.putExtra("com.termux.RUN_COMMAND_ARGUMENTS",new String[]{"-lc",c}); i.putExtra("com.termux.RUN_COMMAND_WORKDIR","/data/data/com.termux/files/home"); i.putExtra("com.termux.RUN_COMMAND_BACKGROUND",false); startService(i); line("Sent to Termux: "+c+" (check Termux for output)"); } catch(Exception e) { line("Termux connection failed: install Termux and enable external commands. "+e.getMessage()); } }
}
