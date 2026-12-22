package com.kggn.mod.ext;

public final class GlassPage {
    public static Object cur;

    private GlassPage() {
    }

    public static boolean isFreeListen(Object obj) {
        if (obj == null) {
            return false;
        }
        try {
            android.view.View view = (android.view.View) com.kggn.mod.xp.compat.XposedHelpers.getObjectField(obj, "f");
            if (view != null) {
                return view.getVisibility() == 0;
            }
            return false;
        } catch (Throwable th) {
            return false;
        }
    }
}
