package com.kggn.mod.ext;

public final class GlassHooks {
    private GlassHooks() {
    }

    private static void hook(ClassLoader classLoader, String str, String str2, Object[] objArr) {
        try {
            com.kggn.mod.xp.compat.XposedHelpers.findAndHookMethod(str, classLoader, str2, objArr);
        } catch (Throwable th) {
            com.kggn.mod.xp.compat.XposedBridge.log(th);
        }
    }

    public static void install(com.kggn.mod.xp.compat.callbacks.XC_LoadPackage.LoadPackageParam loadPackageParam) {
        ClassLoader classLoader = loadPackageParam.classLoader;
        StartupFix.install(loadPackageParam);
        hook(classLoader, "com.kugou.android.app.additionalui.youngnavbar.g0", "t1", new Object[]{new GlassQ1Hook()});
        hook(classLoader, "com.kugou.android.app.additionalui.youngnavbar.g0", "m0", new Object[]{android.view.View.class, new GlassQ1Hook()});
        hook(classLoader, "com.kugou.android.app.additionalui.youngnavbar.g0", "y1", new Object[]{Float.TYPE, Integer.TYPE, Boolean.TYPE, new TabTextHook()});
        TopBlurHook.install(loadPackageParam);
        WelfareHide.install(loadPackageParam);
        GlassAllHook.install(loadPackageParam);
        AutoEnter.install(loadPackageParam);
        PlayClaim.install(classLoader);
        if ("com.kugou.android.lite".equals(loadPackageParam.processName)) {
            DailyClaim.install();
        }
        BackHome.install();
        ThemeWatch.install(classLoader);
    }
}
