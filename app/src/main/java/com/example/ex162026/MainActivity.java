

package com.example.ex162026;

/**
 * @author      Dana Hadar dh2184@bs.amalnet.k12.il
 * @version     1.0
 * @since       27/12/2026
 * MainActivity - A simple calculator operated using a ContextMenu.
 * A long press on the result field (tv) opens a menu with basic arithmetic operations.
 */
import android.os.Bundle;
import android.view.ContextMenu;
import android.view.MenuItem;
import android.view.View;
import android.widget.EditText;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowCompat;
import androidx.core.view.WindowInsetsCompat;
/**
 * MainActivity - A simple calculator operated using a ContextMenu.
 * A long press on the result field (tv) opens a menu with basic arithmetic operations.
 */

public class MainActivity extends AppCompatActivity implements View.OnCreateContextMenuListener {

    EditText et1;
    EditText et2;
    TextView tv;
    double num1, num2, res;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        WindowCompat.enableEdgeToEdge(getWindow());
        setContentView(R.layout.activity_main);

        et1 = findViewById(R.id.et1);
        et2 = findViewById(R.id.et2);
        tv = findViewById(R.id.tv);
        // הפעלת המאזין לתפריט ההקשר על שדה הפלט
        tv.setOnCreateContextMenuListener(this);

        }
    /**
     * Validates whether a string represents a valid decimal number (double).
     *
     * @param str The string to validate.
     * @return true if the string is a valid number, otherwise false.
     */
        public boolean isValidDouble(String str) {
            if (str.isEmpty() || str.equals("-") || str.equals(".") || str.equals("-.")) {
                return false;
            }

            int startIndex = 0;
            if (str.charAt(0) == '-') {
                startIndex = 1;
            }

            boolean hasDot = false;
            for (int i = startIndex; i < str.length(); i++) {
                char c = str.charAt(i);

                if (c == '.') {
                    if (hasDot) {
                        return false;
                    }
                    hasDot = true;
                } else if (c < '0' || c > '9') {
                    return false;
                }
            }
            return true;
        }

    /**
     * Creates the ContextMenu with a header title and the four arithmetic operations.
     *
     * @param menu     The context menu to which items are added.
     * @param v        The view for which the context menu is being built.
     * @param menuInfo Extra information about the menu item for which the context menu should be shown.
     */
    @Override
            public void onCreateContextMenu(ContextMenu menu, View v, ContextMenu.ContextMenuInfo menuInfo) {
                menu.setHeaderTitle("Math");
                menu.add("sum");
                menu.add("difference");
                menu.add("multiply");
                menu.add("division");
            }

    /**
     * Handles the selection of an operation from the context menu.
     *
     * @param item The menu item selected by the user.
     * @return true if the selection was handled successfully.
     */
            @Override
            public boolean onContextItemSelected(MenuItem item) {
                String str1 = et1.getText().toString();
                String str2 = et2.getText().toString();


                if (!isValidDouble(str1) || !isValidDouble(str2)) {
                    tv.setText("not valid");
                    return true;
                }

                num1 = Double.parseDouble(str1);
                num2 = Double.parseDouble(str2);

                String oper = item.getTitle().toString();

                if (oper.equals("sum")) {
                    res = num1 + num2;
                    tv.setText("" + res);
                    return true;
                }

                if (oper.equals("difference")) {
                    res = num1 - num2;
                    tv.setText("" + res);
                    return true;
                }

                if (oper.equals("multiply")) {
                    res = num1 * num2;
                    tv.setText("" + res);
                    return true;
                }

                if (oper.equals("division")) {
                    if (num2 == 0) {
                        tv.setText("cannot divide by 0!");
                    } else {
                        res = num1 / num2;
                        tv.setText("" + res);
                    }
                    return true;
                }

                return super.onContextItemSelected(item);
            }
}