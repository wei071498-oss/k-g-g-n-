package com.kggn.mod.ext;

public final class GlassAllHook extends com.kggn.mod.xp.compat.XC_MethodHook {
    public static void install(com.kggn.mod.xp.compat.callbacks.XC_LoadPackage.LoadPackageParam loadPackageParam) {
        if (Honor.is()) {
            return;
        }
        try {
            com.kggn.mod.xp.compat.XposedBridge.hookAllMethods(com.kggn.mod.xp.compat.XposedHelpers.findClass("ij.b", loadPackageParam.classLoader), "b", new GlassAllHook());
        } catch (Throwable th) {
        }
    }

    @Override
    protected void afterHookedMethod(com.kggn.mod.xp.compat.XC_MethodHook.MethodHookParam methodHookParam) {
        try {
            Object obj = methodHookParam.args[0];
            if (obj instanceof android.view.View) {
                GlassInstall.bind((android.view.View) obj);
            }
        } catch (Throwable th) {
        }
    }
}
