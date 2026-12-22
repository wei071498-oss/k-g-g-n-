package com.kggn.mod.ext;

public final class LiquidGlassHook extends com.kggn.mod.xp.compat.XC_MethodHook {
    public static void install(com.kggn.mod.xp.compat.callbacks.XC_LoadPackage.LoadPackageParam loadPackageParam) {
        if (android.os.Build.VERSION.SDK_INT < 31) {
            return;
        }
        try {
            com.kggn.mod.xp.compat.XposedHelpers.findAndHookMethod("ij.b", loadPackageParam.classLoader, "e", android.content.Context.class, new LiquidGlassHook());
        } catch (Throwable th) {
            com.kggn.mod.xp.compat.XposedBridge.log("[LiquidGlassHook] hook ij.b.e failed: " + th);
        }
    }

    @Override
    protected void afterHookedMethod(com.kggn.mod.xp.compat.XC_MethodHook.MethodHookParam methodHookParam) {
        methodHookParam.setResult(Boolean.TRUE);
    }
}
