
package com.metjari.app;

import android.app.Activity;
import android.os.Bundle;
import android.graphics.Color;
import android.view.Gravity;
import android.view.View;
import android.widget.*;
import android.graphics.Typeface;

public class MainActivity extends Activity {

    int cartCount = 0;
    TextView cart;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        LinearLayout main = new LinearLayout(this);
        main.setOrientation(LinearLayout.VERTICAL);
        main.setPadding(20, 25, 20, 20);
        main.setBackgroundColor(Color.WHITE);
        main.setLayoutDirection(View.LAYOUT_DIRECTION_RTL);

        TextView title = new TextView(this);
        title.setText("متجاري");
        title.setTextSize(30);
        title.setTypeface(null, Typeface.BOLD);
        title.setTextColor(Color.rgb(20, 110, 65));
        main.addView(title);

        TextView subtitle = new TextView(this);
        subtitle.setText("كل ما تحتاجه في مكان واحد");
        subtitle.setTextSize(17);
        subtitle.setTextColor(Color.DKGRAY);
        main.addView(subtitle);

        cart = new TextView(this);
        cart.setText("🛒 سلة المشتريات: 0");
        cart.setTextSize(18);
        cart.setPadding(0, 25, 0, 25);
        main.addView(cart);

        addProduct(main, "منتج تجريبي 1", "5000 ريال");
        addProduct(main, "منتج تجريبي 2", "7500 ريال");
        addProduct(main, "منتج تجريبي 3", "10000 ريال");

        setContentView(main);
    }

    void addProduct(LinearLayout main,
                    String name, String price) {

        LinearLayout item = new LinearLayout(this);
        item.setOrientation(LinearLayout.VERTICAL);
        item.setPadding(15, 15, 15, 15);

        TextView product = new TextView(this);
        product.setText(name + "\nالسعر: " + price);
        product.setTextSize(19);
        product.setTextColor(Color.BLACK);
        item.addView(product);

        Button button = new Button(this);
        button.setText("أضف إلى السلة");

        button.setOnClickListener(v -> {
            cartCount++;
            cart.setText("🛒 سلة المشتريات: " + cartCount);
            Toast.makeText(this,
                "تمت إضافة المنتج",
                Toast.LENGTH_SHORT).show();
        });

        item.addView(button);
        main.addView(item);
    }
}
