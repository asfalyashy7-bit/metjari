package com.metjari.app;

import android.os.Bundle;
import android.widget.*;
import android.view.Gravity;
import android.graphics.Color;
import android.graphics.Typeface;
import android.content.Intent;
import android.net.Uri;
import androidx.appcompat.app.AppCompatActivity;
import java.util.*;

public class MainActivity extends AppCompatActivity {

    String purple = "#6A1B9A";
    String gold = "#C9A227";
    String WHATSAPP = "967770000000";
    String role = "زبون";
    String currentCat = "الكل";
    int totalSales = 29000;
    ArrayList<String[]> products = new ArrayList<>();
    ArrayList<String[]> cart = new ArrayList<>();

    @Override protected void onCreate(Bundle b) {
        super.onCreate(b);
        products.add(new String[]{"فستان ناعم","14000","فساتين","👗","MJ-101","فستان ناعم بتصميم عصري"});
        products.add(new String[]{"فستان سهرة أنيق","15000","فساتين","✨","MJ-102","فستان سهرة فخم للمناسبات"});
        products.add(new String[]{"عباية فاخرة","16000","عبايات","🧕","MJ-103","عباية فاخرة قماش ممتاز"});
        products.add(new String[]{"فستان منقوش","13000","فساتين","🌸","MJ-104","فستان منقوش بألوان راقية"});
        products.add(new String[]{"حقيبة نسائية","12000","إكسسوارات","👜","MJ-105","حقيبة نسائية أنيقة"});
        products.add(new String[]{"ساعة نسائية","20000","إكسسوارات","⌚","MJ-106","ساعة نسائية فاخرة"});
        products.add(new String[]{"عطر فرنسي","18000","عطور","🌹","MJ-107","عطر فرنسي ثابت وفواح"});
        products.add(new String[]{"عطر عود","25000","عطور","💜","MJ-108","عطر عود شرقي فاخر"});
        showLogin();
    }

    android.graphics.drawable.GradientDrawable bg(String c){
        android.graphics.drawable.GradientDrawable d = new android.graphics.drawable.GradientDrawable();
        d.setColor(Color.parseColor(c)); d.setCornerRadius(30f); return d;
    }
    TextView txt(String t, float s, boolean bold, String c){
        TextView v = new TextView(this); v.setText(t); v.setTextSize(s);
        v.setTextColor(Color.parseColor(c));
        if(bold) v.setTypeface(Typeface.DEFAULT_BOLD);
        v.setGravity(Gravity.RIGHT); return v;
    }
    Button btn(String t, Runnable r){
        Button b = new Button(this); b.setText(t); b.setTextSize(16f);
        b.setTextColor(Color.WHITE); b.setBackground(bg(purple));
        b.setOnClickListener(v->r.run()); return b;
    }
    Button goldBtn(String t, Runnable r){
        Button b = new Button(this); b.setText(t); b.setTextSize(16f);
        b.setTextColor(Color.BLACK); b.setBackground(bg(gold));
        b.setOnClickListener(v->r.run()); return b;
    }

    void showLogin(){
        LinearLayout lay = new LinearLayout(this); lay.setOrientation(LinearLayout.VERTICAL);
        lay.setPadding(40,80,40,40); lay.setBackgroundColor(Color.parseColor(purple));
        lay.addView(txt("🛍️",70f,false,"#FFFFFF"));
        lay.addView(txt("م",45f,true,gold));
        lay.addView(txt("متجرك",30f,true,"#FFFFFF"));
        lay.addView(txt("تسوق كل شيء في اليمن",16f,false,"#FFFFFF"));
        lay.addView(txt("من أنت؟",20f,true,"#FFFFFF"));
        lay.addView(goldBtn("👑 دخول كـ مدير", ()->{role="مدير"; showHome();}));
        lay.addView(goldBtn("👩‍💼 دخول كـ موظف", ()->{role="موظف"; showHome();}));
        lay.addView(goldBtn("🛍️ دخول كـ زبون", ()->{role="زبون"; showHome();}));
        setContentView(lay);
    }

    void showHome(){
        ScrollView scroll = new ScrollView(this); scroll.setBackgroundColor(Color.parseColor("#F8F5FF"));
        LinearLayout lay = new LinearLayout(this); lay.setOrientation(LinearLayout.VERTICAL); lay.setPadding(30,30,30,30);
        scroll.addView(lay);
        lay.addView(txt("🛍️  متجرك  -  "+role,22f,true,purple));
        lay.addView(txt("أناقة تليق بك",22f,true,"#222222"));
        lay.addView(txt("تسوق بذكاء .. واطلب بسهولة",14f,false,"#666666"));
        if(role.equals("مدير")){
            LinearLayout dash = new LinearLayout(this); dash.setOrientation(LinearLayout.VERTICAL); dash.setPadding(25,25,25,25); dash.setBackground(bg("#FFFFFF"));
            dash.addView(txt("👑 لوحة المدير",18f,true,purple));
            dash.addView(txt("إجمالي المبيعات: "+totalSales+" ريال",16f,true,"#222222"));
            dash.addView(txt("عدد المنتجات: "+products.size()+"  |  عدد الطلبات: 12",15f,false,"#222222"));
            dash.addView(btn("➕ إضافة منتج جديد", ()->addProduct()));
            dash.addView(btn("👥 إدارة الموظفين", ()->showStaff()));
            lay.addView(dash); lay.addView(txt(" ",14f,false,"#222222"));
        }
        if(role.equals("موظف")) lay.addView(txt("👩‍💼 وضع الموظف: تقدر تبيع وتضيف طلبات، بدون حذف وبدون أرباح",14f,false,"#666666"));
        EditText search = new EditText(this); search.setHint("ابحث عن فستان، عطر..."); search.setTextColor(Color.BLACK); search.setHintTextColor(Color.GRAY); search.setBackground(bg("#FFFFFF"));
        lay.addView(search);
        String[] cats = {"الكل","فساتين","عبايات","إكسسوارات","عطور"};
        LinearLayout catLay = new LinearLayout(this); catLay.setOrientation(LinearLayout.HORIZONTAL);
        for(String c: cats){
            Button b = new Button(this); b.setText(c); b.setTextSize(13f);
            b.setTextColor(c.equals(currentCat)?Color.WHITE:Color.BLACK);
            b.setBackground(bg(c.equals(currentCat)?purple:"#FFFFFF"));
            b.setOnClickListener(v->{currentCat=c; showHome();});
            catLay.addView(b);
        }
        lay.addView(catLay);
        lay.addView(txt("★ المنتجات",18f,true,"#222222"));
        for(String[] p: products){
            if(!currentCat.equals("الكل") && !p[2].equals(currentCat)) continue;
            LinearLayout card = new LinearLayout(this); card.setOrientation(LinearLayout.VERTICAL); card.setPadding(25,25,25,25); card.setBackground(bg("#FFFFFF"));
            card.addView(txt(p[3],40f,false,"#222222"));
            card.addView(txt(p[0],18f,true,"#111111"));
            card.addView(txt("متجرك - موديل: "+p[4],13f,false,gold));
            card.addView(txt(p[5],14f,false,"#555555"));
            card.addView(txt(p[1]+" ريال",17f,true,purple));
            card.addView(btn("عرض التفاصيل", ()->showDetail(p)));
            card.addView(goldBtn("🛒 أضف إلى السلة", ()->{cart.add(p); Toast.makeText(this,"تمت الإضافة ✅",Toast.LENGTH_SHORT).show();}));
            card.addView(txt("م  متجرك",12f,false,gold));
            lay.addView(card); lay.addView(txt(" ",14f,false,"#222222"));
        }
        lay.addView(btn("🛒 سلة المشتريات ("+cart.size()+")", ()->showCart()));
        lay.addView(btn("🔄 تغيير الدور", ()->showLogin()));
        setContentView(scroll);
    }

    void showDetail(String[] p){
        ScrollView scroll = new ScrollView(this);
        LinearLayout lay = new LinearLayout(this); lay.setOrientation(LinearLayout.VERTICAL); lay.setPadding(30,30,30,30);
        scroll.addView(lay);
        lay.addView(btn("← رجوع", ()->showHome()));
        lay.addView(txt(p[3],80f,false,"#222222"));
        lay.addView(txt(p[0],24f,true,"#111111"));
        lay.addView(txt("متجرك - موديل: "+p[4],14f,true,gold));
        lay.addView(txt("⭐ 4.8  (2.5k تقييم)",14f,false,"#222222"));
        lay.addView(txt(p[5],16f,false,"#333333"));
        lay.addView(txt(p[1]+" ريال",22f,true,purple));
        lay.addView(txt("المقاس:  S  M  L  XL",16f,true,"#222222"));
        lay.addView(txt("اللون:  ⚫ 🔴 🟣 ⚪",16f,true,"#222222"));
        if(role.equals("مدير")) lay.addView(btn("🗑️ حذف المنتج", ()->{products.remove(p); showHome();}));
        lay.addView(goldBtn("🛒 أضف إلى السلة", ()->{cart.add(p); showCart();}));
        setContentView(scroll);
    }

    void showCart(){
        ScrollView scroll = new ScrollView(this);
        LinearLayout lay = new LinearLayout(this); lay.setOrientation(LinearLayout.VERTICAL); lay.setPadding(30,30,30,30);
        scroll.addView(lay);
        lay.addView(btn("← رجوع", ()->showHome()));
        lay.addView(txt("سلة المشتريات",22f,true,"#111111"));
        if(cart.isEmpty()) lay.addView(txt("السلة فارغة 😔",16f,false,"#222222"));
        int total=0;
        for(String[] p: cart){ total+=Integer.parseInt(p[1]); lay.addView(txt(p[3]+" "+p[0]+" - "+p[4]+" - "+p[1]+" ريال",16f,false,"#222222")); }
        lay.addView(txt("رسوم التوصيل: 2000 ريال",15f,false,"#222222"));
        lay.addView(txt("المجموع الكلي: "+(total+2000)+" ريال",18f,true,purple));
        int finalTotal = total+2000;
        if(!cart.isEmpty()) lay.addView(goldBtn("🔒 إتمام الطلب", ()->showCheckout(finalTotal)));
        setContentView(scroll);
    }

    void showCheckout(int total){
        ScrollView scroll = new ScrollView(this);
        LinearLayout lay = new LinearLayout(this); lay.setOrientation(LinearLayout.VERTICAL); lay.setPadding(30,30,30,30);
        scroll.addView(lay);
        lay.addView(txt("إتمام الطلب",22f,true,"#111111"));
        lay.addView(txt("معلومات التوصيل",16f,true,purple));
        EditText nameEt = new EditText(this); nameEt.setHint("الاسم الكامل"); nameEt.setTextColor(Color.BLACK);
        EditText phoneEt = new EditText(this); phoneEt.setHint("رقم الهاتف"); phoneEt.setTextColor(Color.BLACK);
        EditText addrEt = new EditText(this); addrEt.setHint("عنوان التوصيل - صنعاء"); addrEt.setTextColor(Color.BLACK);
        lay.addView(nameEt); lay.addView(phoneEt); lay.addView(addrEt);
        lay.addView(txt("طريقة الدفع",16f,true,purple));
        RadioGroup g = new RadioGroup(this);
        RadioButton r1 = new RadioButton(this); r1.setText("💵 كاش عند الاستلام"); r1.setTextColor(Color.BLACK);
        RadioButton r2 = new RadioButton(this); r2.setText("💳 تحويل / حوالة"); r2.setTextColor(Color.BLACK);
        RadioButton r3 = new RadioButton(this); r3.setText("🚚 دفع عند التوصيل"); r3.setTextColor(Color.BLACK);
        g.addView(r1); g.addView(r2); g.addView(r3); r1.setChecked(true); lay.addView(g);
        lay.addView(txt("المجموع: "+total+" ريال",18f,true,"#111111"));
        lay.addView(goldBtn("✅ تأكيد الطلب عبر واتساب", ()->{
            String pay = "كاش عند الاستلام";
            if(g.getCheckedRadioButtonId()==r2.getId()) pay="تحويل / حوالة";
            if(g.getCheckedRadioButtonId()==r3.getId()) pay="دفع عند التوصيل";
            StringBuilder msg = new StringBuilder("طلب جديد من متجرك:\n");
            for(String[] p: cart) msg.append("- ").append(p[0]).append(" ").append(p[4]).append(" ").append(p[1]).append("\n");
            msg.append("المجموع: ").append(total).append("\nطريقة الدفع: ").append(pay).append("\nالاسم: ").append(nameEt.getText()).append("\nالهاتف: ").append(phoneEt.getText()).append("\nالعنوان: ").append(addrEt.getText());
            totalSales+=total; cart.clear();
            startActivity(new Intent(Intent.ACTION_VIEW, Uri.parse("https://wa.me/"+WHATSAPP+"?text="+Uri.encode(msg.toString()))));
        }));
        lay.addView(btn("← رجوع", ()->showCart()));
        setContentView(scroll);
    }

    void addProduct(){
        LinearLayout lay = new LinearLayout(this); lay.setOrientation(LinearLayout.VERTICAL); lay.setPadding(30,30,30,30);
        lay.addView(txt("➕ إضافة منتج جديد - مدير فقط",20f,true,"#111111"));
        EditText n = new EditText(this); n.setHint("اسم المنتج");
        EditText pr = new EditText(this); pr.setHint("السعر");
        EditText cd = new EditText(this); cd.setHint("رقم الموديل MJ-xxx");
        lay.addView(n); lay.addView(pr); lay.addView(cd);
        lay.addView(goldBtn("حفظ", ()->{ products.add(new String[]{n.getText().toString(), pr.getText().toString().isEmpty()?"0":pr.getText().toString(), "فساتين","👗", cd.getText().toString(), "منتج جديد"}); showHome(); }));
        lay.addView(btn("← رجوع", ()->showHome()));
        setContentView(lay);
    }

    void showStaff(){
        LinearLayout lay = new LinearLayout(this); lay.setOrientation(LinearLayout.VERTICAL); lay.setPadding(30,30,30,30);
        lay.addView(txt("👥 الموظفين",22f,true,"#111111"));
        lay.addView(txt("1 - أحمد - موظف مبيعات - صنعاء",16f,false,"#222222"));
        lay.addView(txt("2 - مريم - موظفة - صنعاء",16f,false,"#222222"));
        lay.addView(txt("➕ لإضافة موظف جديد، أرسل لي اسمه ورقمه",14f,false,"#666666"));
        lay.addView(btn("← رجوع", ()->showHome()));
        setContentView(lay);
    }
            }
