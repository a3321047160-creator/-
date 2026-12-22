package com.example.patchtest;

import android.app.Activity;
import android.os.Bundle;
import android.os.Build;
import android.widget.LinearLayout;
import android.widget.TextView;
import java.lang.reflect.Method;

public class MainActivity extends Activity {

    private static final String TEST_DATE =
        "2025-01-01";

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

    private String getSimulatedDate() {
        return TEST_DATE;
    }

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

        String originalDate =
            Build.VERSION.SECURITY_PATCH;

        String propertyDate =
            readSystemProperty();

        String simulatedDate =
            getSimulatedDate();

        boolean consistent =
            simulatedDate.equals(TEST_DATE);

        result.setText(
            "① 系统原始字段：\n"
            + originalDate
            + "\n\n② SystemProperties Hook：\n"
            + propertyDate
            + "\n\n③ 测试应用模拟接口：\n"
            + simulatedDate
            + "\n\n④ 模拟接口检查：\n"
            + (consistent ? "通过" : "失败")
        );

        layout.addView(title);
        layout.addView(result);

        setContentView(layout);
    }
}
