package com.kggn.mod.ext;

public final class GlassQ1Hook extends com.kggn.mod.xp.compat.XC_MethodHook {
    @Override
    protected void afterHookedMethod(com.kggn.mod.xp.compat.XC_MethodHook.MethodHookParam methodHookParam) {
        android.view.View view;
        try {
            Object obj = methodHookParam.thisObject;
            GlassPage.cur = obj;
            if (GlassPage.isFreeListen(obj) || (view = (android.view.View) com.kggn.mod.xp.compat.XposedHelpers.getObjectField(obj, "p")) == null) {
                return;
            }
            view.setVisibility(0);
            GlassInstall.bind(view);
        } catch (Throwable th) {
            com.kggn.mod.xp.compat.XposedBridge.log(th);
        }
    }
}
