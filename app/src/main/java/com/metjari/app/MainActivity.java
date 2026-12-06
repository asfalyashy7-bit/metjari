package com.metjari.app;

import android.app.Activity;
import android.os.Bundle;
import android.widget.*;
import android.view.Gravity;
import android.graphics.Color;
import android.graphics.Typeface;
import android.content.Intent;
import android.net.Uri;
import android.os.Handler;
import java.util.*;

public class MainActivity extends Activity {

    String purple = "#7B4DFF";
    String purpleDark = "#5A2EE0";
    String WHATSAPP = "967770000000";
    String role = "زبون";
    String currentCat = "الكل";
    String currentUser = "";
    String currentTab = "الرئيسية";
    int totalSales = 0; // فاضي
    int totalProfit = 0; // فاضي
    ArrayList<String[]> products = new ArrayList<>(); // فاضي - انت تضيف
    ArrayList<String[]> cart = new ArrayList<>();
    ArrayList<String[]> staff = new ArrayList<>(); // فاضي - انت تضيف
    Uri pickedImage = null;
    ImageView pickedPreview;
    int REQ_IMG = 1001;

    @Override protected void onCreate(Bundle b) {
        super.onCreate(b);
        // لا منتجات جاهزة - تبدأ فاضي
        showSplash();
    }
    @Override protected void onActivityResult(int req, int res, Intent data){
        super.onActivityResult(req,res,data);
        if(req==REQ_IMG && res==RESULT_OK && data!=null){
            pickedImage = data.getData();
            if(pickedPreview!=null && pickedImage!=null) pickedPreview.setImageURI(pickedImage);
        }
    }
    android.graphics.drawable.GradientDrawable bg(String c, float r){
        android.graphics.drawable.GradientDrawable d = new android.graphics.drawable.GradientDrawable();
        d.setColor(Color.parseColor(c)); d.setCornerRadius(r); return d;
    }
    android.graphics.drawable.GradientDrawable bg(String c){ return bg(c,30f); }
    TextView txt(String t, float s, boolean bold, String c){
        TextView v = new TextView(this); v.setText(t); v.setTextSize(s);
        v.setTextColor(Color.parseColor(c));
        if(bold) v.setTypeface(Typeface.DEFAULT_BOLD);
        v.setGravity(Gravity.RIGHT); return v;
    }
    Button btn(String t, Runnable r){
        Button b = new Button(this); b.setText(t); b.setTextSize(15f);
        b.setTextColor(Color.WHITE); b.setBackground(bg(purple,25f));
        b.setOnClickListener(v->r.run()); return b;
    }
    Button goldBtn(String t, Runnable r){ return btn(t,r); }
    Button smallBtn(String t, Runnable r){
        Button b = new Button(this); b.setText(t); b.setTextSize(12f);
        b.setTextColor(Color.parseColor(purple)); b.setBackground(bg("#FFFFFF",20f));
        b.setOnClickListener(v->r.run()); return b;
    }
    EditText input(String hint){
        EditText e = new EditText(this); e.setHint(hint); e.setTextColor(Color.BLACK);
        e.setHintTextColor(Color.GRAY); e.setBackground(bg("#FFFFFF",25f));
        e.setPadding(30,28,30,28); return e;
    }
    int toInt(String s){ try{ return Integer.parseInt(s.trim()); }catch(Exception e){ return 0; } }

    LinearLayout customerHeader(){
        LinearLayout h = new LinearLayout(this); h.setOrientation(LinearLayout.HORIZONTAL); h.setPadding(20,15,20,10);
        TextView avatar = txt("👤",26f,false,"#FFFFFF"); avatar.setBackground(bg(purple,100f));
        avatar.setPadding(20,20,20,20); avatar.setGravity(Gravity.CENTER);
        avatar.setOnClickListener(v->showDrawer());
        LinearLayout nameCol = new LinearLayout(this); nameCol.setOrientation(
