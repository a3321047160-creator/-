package com.example.patchtest;

import android.app.Activity;
import android.os.Bundle;
import android.os.Build;
import android.widget.LinearLayout;
import android.widget.TextView;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.lang.reflect.Modifier;

public class MainActivity extends Activity {

    private String readSystemProperty() {
        try {
            Class<?> c = Class.forName(
                "android.os.SystemProperties"
            );

            Method m = c.getDeclaredMethod(
                "get", String.class
            );

            m.setAccessible(true);

            return (String) m.invoke(
                null,
                "ro.build.version.security_patch"
            );

        } catch (Throwable t) {
            return "读取失败：" + t;
        }
    }

    private String inspectBuildField() {
        try {
            Class<?> c = Class.forName(
                "android.os.Build$VERSION"
            );

            Field f = c.getField("SECURITY_PATCH");

            int modifiers = f.getModifiers();

            return "字段值：" + f.get(null)
                + "\n类型：" + f.getType().getName()
                + "\nstatic：" + Modifier.isStatic(modifiers)
                + "\nfinal：" + Modifier.isFinal(modifiers)
                + "\npublic：" + Modifier.isPublic(modifiers);

        } catch (Throwable t) {
            return "字段检查失败：" + t;
        }
    }

    @Override
    public void onCreate(Bundle state) {
        super.onCreate(state);

        LinearLayout layout = new LinearLayout(this);
        layout.setOrientation(LinearLayout.VERTICAL);
        layout.setPadding(32, 48, 32, 32);

        TextView title = new TextView(this);
        title.setTextSize(22);
        title.setText("安全补丁日期诊断");

        TextView result = new TextView(this);
        result.setTextSize(16);

        String output =
            "① Build.VERSION.SECURITY_PATCH\n"
            + Build.VERSION.SECURITY_PATCH
            + "\n\n② SystemProperties.get()\n"
            + readSystemProperty()
            + "\n\n③ Build.VERSION 字段信息\n"
            + inspectBuildField();

        result.setText(output);

        layout.addView(title);
        layout.addView(result);

        setContentView(layout);
    }
}
