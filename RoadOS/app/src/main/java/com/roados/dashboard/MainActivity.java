package com.roados.dashboard;

import android.app.Activity;
import android.os.Bundle;
import android.content.Intent;
import android.net.Uri;
import android.graphics.Color;
import android.graphics.Typeface;
import android.graphics.drawable.GradientDrawable;
import android.view.Gravity;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import android.widget.Toast;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;

public class MainActivity extends Activity {
    private final int BG = Color.rgb(8,13,22);
    private final int PANEL = Color.rgb(18,27,42);
    private final int CYAN = Color.rgb(83,216,255);
    private TextView clock, date;

    @Override public void onCreate(Bundle state) {
        super.onCreate(state);
        getWindow().getDecorView().setSystemUiVisibility(View.SYSTEM_UI_FLAG_LAYOUT_STABLE);
        buildUi();
        refreshClock();
    }

    private GradientDrawable shape(int color, int radius) {
        GradientDrawable d = new GradientDrawable(); d.setColor(color); d.setCornerRadius(radius); return d;
    }
    private TextView text(String value, int size, int color, boolean bold) {
        TextView t = new TextView(this); t.setText(value); t.setTextSize(size); t.setTextColor(color);
        if (bold) t.setTypeface(Typeface.DEFAULT, Typeface.BOLD);
        return t;
    }
    private LinearLayout column() { LinearLayout l = new LinearLayout(this); l.setOrientation(LinearLayout.VERTICAL); return l; }
    private LinearLayout row() { LinearLayout l = new LinearLayout(this); l.setOrientation(LinearLayout.HORIZONTAL); l.setGravity(Gravity.CENTER_VERTICAL); return l; }
    private LinearLayout.LayoutParams lp(int w, int h) { return new LinearLayout.LayoutParams(w,h); }

    private void buildUi() {
        LinearLayout root = column(); root.setPadding(24,18,24,18); root.setBackgroundColor(BG);
        LinearLayout top = row();
        LinearLayout brand = column();
        TextView logo = text("ROADOS", 22, Color.WHITE, true); logo.setLetterSpacing(.12f);
        TextView sub = text("DRIVE • CONNECT • ENJOY", 10, CYAN, true);
        brand.addView(logo); brand.addView(sub); top.addView(brand, new LinearLayout.LayoutParams(0,-2,1));
        LinearLayout timeBox = column(); timeBox.setGravity(Gravity.RIGHT);
        clock = text("--:--", 28, Color.WHITE, true); date = text("", 11, 0xFF9EACC0, false);
        timeBox.addView(clock); timeBox.addView(date); top.addView(timeBox);
        root.addView(top, lp(-1,-2));

        LinearLayout content = row(); LinearLayout.LayoutParams cp = lp(-1,0); cp.topMargin=22; cp.weight=1; root.addView(content,cp);
        LinearLayout left = column(); left.setPadding(22,20,22,20); left.setBackground(shape(PANEL,24));
        TextView welcome = text("Merhaba, yolculuğa hazır mısın?", 19, Color.WHITE, true);
        TextView hint = text("Telefonunu Bluetooth üzerinden multimedya cihazına bağla.", 12, 0xFF9EACC0, false); hint.setPadding(0,8,0,20);
        left.addView(welcome); left.addView(hint);
        LinearLayout status = row(); TextView dot=text("●",14,0xFF67E6A5,true); TextView st=text("  Bağlantı ayarları",13,Color.WHITE,true); status.addView(dot); status.addView(st); left.addView(status);
        TextView note=text("Bağlantı ve ses aktarımı telefonun ve araç ünitesinin Bluetooth desteğine bağlıdır.",11,0xFF8292A8,false); note.setPadding(0,18,0,0); left.addView(note);
        content.addView(left,new LinearLayout.LayoutParams(0,-1,1.05f));

        LinearLayout right = column(); right.setPadding(14,0,0,0); content.addView(right,new LinearLayout.LayoutParams(0,-1,.95f));
        LinearLayout r1=row(); right.addView(r1,new LinearLayout.LayoutParams(-1,0,1));
        r1.addView(tile("♫", "MÜZİK", "Müzik uygulamasını aç", new Runnable(){public void run(){openMusic();}}), new LinearLayout.LayoutParams(0,-1,1));
        r1.addView(tile("⌖", "NAVİGASYON", "Haritaları aç", new Runnable(){public void run(){openMaps();}}), new LinearLayout.LayoutParams(0,-1,1));
        LinearLayout r2=row(); LinearLayout.LayoutParams r2p=new LinearLayout.LayoutParams(-1,0,1); r2p.topMargin=12; right.addView(r2,r2p);
        r2.addView(tile("⌁", "BLUETOOTH", "Eşleştirme ayarları", new Runnable(){public void run(){openBluetooth();}}), new LinearLayout.LayoutParams(0,-1,1));
        r2.addView(tile("⚙", "AYARLAR", "Cihaz ayarları", new Runnable(){public void run(){openSettings();}}), new LinearLayout.LayoutParams(0,-1,1));

        TextView footer=text("ROADOS 1.0     •     Hafif tasarım / Yerel Android arayüzü",10,0xFF66768D,false);
        footer.setGravity(Gravity.CENTER); LinearLayout.LayoutParams fp=lp(-1,-2); fp.topMargin=14; root.addView(footer,fp);
        setContentView(root);
    }

    private View tile(String icon, String title, String desc, final Runnable action) {
        LinearLayout box=column(); box.setGravity(Gravity.CENTER); box.setPadding(8,8,8,8); box.setBackground(shape(PANEL,22));
        LinearLayout.LayoutParams p=new LinearLayout.LayoutParams(0,-1,1); p.setMargins(6,0,6,0); box.setLayoutParams(p);
        TextView i=text(icon,34,CYAN,true); i.setGravity(Gravity.CENTER); box.addView(i);
        TextView t=text(title,13,Color.WHITE,true); t.setGravity(Gravity.CENTER); t.setPadding(0,8,0,4); box.addView(t);
        TextView d=text(desc,10,0xFF9EACC0,false); d.setGravity(Gravity.CENTER); box.addView(d);
        box.setOnClickListener(new View.OnClickListener(){@Override public void onClick(View v){action.run();}});
        return box;
    }
    private void refreshClock(){
        String now=new SimpleDateFormat("HH:mm",Locale.getDefault()).format(new Date());
        String day=new SimpleDateFormat("EEEE, d MMMM",new Locale("tr","TR")).format(new Date());
        clock.setText(now); date.setText(day);
    }
    private void launch(Intent i, String fail) { try { startActivity(i); } catch(Exception e) { Toast.makeText(this,fail,Toast.LENGTH_LONG).show(); } }
    private void openBluetooth(){ launch(new Intent(android.provider.Settings.ACTION_BLUETOOTH_SETTINGS),"Bluetooth ayarları açılamadı."); }
    private void openSettings(){ launch(new Intent(android.provider.Settings.ACTION_SETTINGS),"Ayarlar açılamadı."); }
    private void openMusic(){ Intent i=new Intent("android.intent.action.MUSIC_PLAYER"); if(i.resolveActivity(getPackageManager())==null) i=new Intent(Intent.ACTION_MAIN).addCategory(Intent.CATEGORY_APP_MUSIC); launch(i,"Bu cihazda uyumlu müzik uygulaması bulunamadı."); }
    private void openMaps(){ Intent i=new Intent(Intent.ACTION_VIEW, Uri.parse("geo:0,0?q=")); launch(i,"Harita uygulaması bulunamadı."); }
}
