package com.example.patchhook;

import de.robv.android.xposed.IXposedHookLoadPackage;
import de.robv.android.xposed.XC_MethodHook;
import de.robv.android.xposed.XposedHelpers;
import de.robv.android.xposed.XposedBridge;
import de.robv.android.xposed.callbacks.XC_LoadPackage;

public class PatchHook implements IXposedHookLoadPackage {

    private static final String TEST_PACKAGE =
        "com.example.patchtest";

    private static final String TEST_DATE =
        "2025-01-01";

    @Override
    public void handleLoadPackage(
        XC_LoadPackage.LoadPackageParam param
    ) throws Throwable {

        if (!TEST_PACKAGE.equals(param.packageName)) {
            return;
        }

        XposedBridge.log(
            "PatchHook: test app process started"
        );

        XposedHelpers.findAndHookMethod(
            "android.os.SystemProperties",
            null,
            "get",
            String.class,
            new XC_MethodHook() {

                @Override
                protected void afterHookedMethod(
                    MethodHookParam hookParam
                ) {
                    if (hookParam.args != null
                        && hookParam.args.length > 0
                        && "ro.build.version.security_patch"
                            .equals(hookParam.args[0])) {

                        XposedBridge.log(
                            "PatchHook: security patch property intercepted"
                        );

                        hookParam.setResult(TEST_DATE);
                    }
                }
            }
        );

        XposedBridge.log(
            "PatchHook: SystemProperties hook installed"
        );
    }
}
