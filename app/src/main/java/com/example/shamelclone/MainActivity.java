package com.example.shamelclone;

import android.app.Activity;
import android.os.Bundle;
import android.graphics.Color;
import android.graphics.Typeface;
import android.view.Gravity;
import android.view.View;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.ScrollView;
import android.widget.TextView;

/** Starter interface project. Connect authorized content/API sources to populate sections. */
public class MainActivity extends Activity {
    private LinearLayout content;
    private final int bg = Color.rgb(16,19,27), card = Color.rgb(31,37,49), accent = Color.rgb(229,57,53);

    @Override public void onCreate(Bundle state) {
        super.onCreate(state);
        getWindow().getDecorView().setLayoutDirection(View.LAYOUT_DIRECTION_RTL);
        LinearLayout root = new LinearLayout(this); root.setOrientation(LinearLayout.VERTICAL); root.setBackgroundColor(bg);
        TextView header = label("شامل TV", 26, Color.WHITE, true); header.setGravity(Gravity.CENTER); header.setPadding(16,24,16,18); root.addView(header);
        LinearLayout nav = new LinearLayout(this); nav.setOrientation(LinearLayout.HORIZONTAL); nav.setGravity(Gravity.CENTER);
        String[] tabs = {"الرئيسية", "مباشر", "أفلام", "مسلسلات", "الإعدادات"};
        for (String tab : tabs) { Button b = button(tab); nav.addView(b, new LinearLayout.LayoutParams(0, 52, 1)); b.setOnClickListener(v -> showSection(tab)); }
        root.addView(nav);
        ScrollView scroll = new ScrollView(this); content = new LinearLayout(this); content.setOrientation(LinearLayout.VERTICAL); content.setPadding(16,12,16,20); scroll.addView(content); root.addView(scroll, new LinearLayout.LayoutParams(-1,0,1));
        setContentView(root); showSection("الرئيسية");
    }

    private void showSection(String title) {
        content.removeAllViews();
        TextView heading = label(title, 22, Color.WHITE, true); heading.setPadding(8,14,8,12); content.addView(heading);
        if (title.equals("الرئيسية")) {
            addCard("البث المباشر", "تصفح القنوات المباشرة"); addCard("الأفلام", "مكتبة الأفلام"); addCard("المسلسلات", "مكتبة المسلسلات");
        } else if (title.equals("الإعدادات")) {
            addCard("مصدر المحتوى", "اربط مصدرًا تملك حق استخدامه ضمن إعدادات المشروع"); addCard("حول التطبيق", "مشروع Android قابل للتطوير");
        } else {
            addCard(title, "القائمة فارغة حاليًا — أضف بيانات المحتوى المصرح بها في المشروع.");
        }
    }
    private void addCard(String title, String description) {
        LinearLayout box = new LinearLayout(this); box.setOrientation(LinearLayout.VERTICAL); box.setBackgroundColor(card); box.setPadding(18,16,18,16);
        LinearLayout.LayoutParams lp = new LinearLayout.LayoutParams(-1,-2); lp.setMargins(0,0,0,12); content.addView(box,lp);
        TextView t = label(title,18,Color.WHITE,true); box.addView(t);
        TextView d = label(description,14,Color.LTGRAY,false); d.setPadding(0,8,0,0); box.addView(d);
    }
    private TextView label(String text,int size,int color,boolean bold) { TextView v = new TextView(this); v.setText(text); v.setTextSize(size); v.setTextColor(color); if(bold)v.setTypeface(Typeface.DEFAULT,Typeface.BOLD); return v; }
    private Button button(String text) { Button b = new Button(this); b.setText(text); b.setTextSize(12); b.setTextColor(Color.WHITE); b.setBackgroundTintList(android.content.res.ColorStateList.valueOf(accent)); b.setFocusable(true); return b; }
}
