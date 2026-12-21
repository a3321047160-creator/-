package com.example.patchtest;

import android.app.Activity;
import android.os.Bundle;
import android.os.Build;
import android.widget.LinearLayout;
import android.widget.TextView;
import java.lang.reflect.Method;

public class MainActivity extends Activity {

    @Override
    public void onCreate(Bundle state) {
        super.onCreate(state);

        LinearLayout layout = new LinearLayout(this);
        layout.setOrientation(LinearLayout.VERTICAL);
        layout.setPadding(32, 48, 32, 32);

        TextView title = new TextView(this);
        title.setTextSize(22);
        title.setText("安全补丁日期测试");

        TextView result = new TextView(this);
        result.setTextSize(16);

        String property;

        try {
            Class<?> c = Class.forName(
                "android.os.SystemProperties"
            );

            Method m = c.getDeclaredMethod(
                "get", String.class
            );

            m.setAccessible(true);

            property = (String) m.invoke(
                null,
                "ro.build.version.security_patch"
            );

        } catch (Throwable t) {
            property = "读取失败：" + t;
        }

        TextView diagnostic = new TextView(this);
        diagnostic.setTextSize(16);

        String fieldValue;

        try {
            Class<?> versionClass = Class.forName(
                "android.os.Build$VERSION"
            );

            Object value = versionClass.getField(
                "SECURITY_PATCH"
            ).get(null);

            fieldValue = String.valueOf(value);

        } catch (Throwable t) {
            fieldValue = "字段诊断失败：" + t;
        }

        result.setText(
            "① Build.VERSION.SECURITY_PATCH：\n"
            + Build.VERSION.SECURITY_PATCH
            + "\n\n② SystemProperties：\n"
            + property
            + "\n\n③ 反射读取 SECURITY_PATCH：\n"
            + fieldValue
        );

        layout.addView(title);
        layout.addView(result);
        layout.addView(diagnostic);

        setContentView(layout);
    }
}
