package com.kggn.mod.ext;

public final class GlassLayoutHook extends com.kggn.mod.xp.compat.XC_MethodHook {
    @Override
    protected void beforeHookedMethod(com.kggn.mod.xp.compat.XC_MethodHook.MethodHookParam methodHookParam) {
        try {
            Object obj = methodHookParam.thisObject;
            GlassPage.cur = obj;
            if (GlassPage.isFreeListen(obj)) {
                return;
            }
            methodHookParam.args[0] = Boolean.TRUE;
        } catch (Throwable th) {
        }
    }
}
