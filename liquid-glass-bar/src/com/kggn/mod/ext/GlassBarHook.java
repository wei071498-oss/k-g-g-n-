package com.kggn.mod.ext;

public final class GlassBarHook extends com.kggn.mod.xp.compat.XC_MethodHook {
    private static final java.util.Set<Object> BG_OWNERS = java.util.Collections.synchronizedSet(java.util.Collections.newSetFromMap(new java.util.WeakHashMap()));
    private static final String NAV = "com.kugou.android.app.additionalui.youngnavbar.g0";
    private final int mode;

    private GlassBarHook(int i) {
        this.mode = i;
    }

    static void install(com.kggn.mod.xp.compat.callbacks.XC_LoadPackage.LoadPackageParam loadPackageParam) {
        if (android.os.Build.VERSION.SDK_INT >= 31 && !Honor.is()) {
            ClassLoader classLoader = loadPackageParam.classLoader;
            try {
                com.kggn.mod.xp.compat.XposedHelpers.findAndHookMethod(NAV, classLoader, "m0", android.view.View.class, new GlassBarHook(0));
            } catch (Throwable th) {
                com.kggn.mod.xp.compat.XposedBridge.log("[GlassBar] hook m0 failed: " + th);
            }
            try {
                com.kggn.mod.xp.compat.XposedHelpers.findAndHookMethod("android.view.View", classLoader, "setBackgroundColor", Integer.TYPE, new GlassBarHook(1));
            } catch (Throwable th2) {
                com.kggn.mod.xp.compat.XposedBridge.log("[GlassBar] hook setBackgroundColor failed: " + th2);
            }
        }
    }

    @Override
    protected void beforeHookedMethod(com.kggn.mod.xp.compat.XC_MethodHook.MethodHookParam methodHookParam) throws Throwable {
        if (this.mode == 1 && BG_OWNERS.contains(methodHookParam.thisObject)) {
            methodHookParam.setResult(null);
        }
    }

    @Override
    protected void afterHookedMethod(com.kggn.mod.xp.compat.XC_MethodHook.MethodHookParam methodHookParam) throws Throwable {
        if (this.mode != 0) {
            return;
        }
        try {
            Object objectField = com.kggn.mod.xp.compat.XposedHelpers.getObjectField(methodHookParam.thisObject, "p");
            Object objectField2 = com.kggn.mod.xp.compat.XposedHelpers.getObjectField(methodHookParam.thisObject, "Q");
            if ((objectField instanceof android.view.View) && !BG_OWNERS.contains(objectField)) {
                BG_OWNERS.add(objectField);
                Object objectField3 = com.kggn.mod.xp.compat.XposedHelpers.getObjectField(methodHookParam.thisObject, "d");
                android.view.View view = (android.view.View) objectField;
                android.view.View view3 = objectField3 instanceof android.view.View ? (android.view.View) objectField3 : null;
                GlassBar glassBar = new GlassBar(view, view3);
                glassBar.main = true;
                view.setBackground(glassBar);
                GlassInstall.clip(view);
                GlassInstall.clip(view3);
                BarScan.start(view);
                if (objectField2 instanceof android.view.View) {
                    NoFreeAnim.TARGETS.add(objectField2);
                    ((android.view.View) objectField2).setVisibility(8);
                }
            }
        } catch (Throwable th) {
            com.kggn.mod.xp.compat.XposedBridge.log("[GlassBar] apply failed: " + th);
        }
    }
}
