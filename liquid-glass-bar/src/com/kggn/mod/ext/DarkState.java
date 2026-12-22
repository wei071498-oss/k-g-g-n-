package com.kggn.mod.ext;

public final class DarkState {
    private static long hsT;
    private static int hsV;
    private static java.lang.reflect.Method tD;
    private static Object tE;
    private static java.lang.reflect.Method tI;
    private static boolean tTried;
    static volatile java.lang.ref.WeakReference<android.app.Activity> top;

    private DarkState() {
    }

    static int hostText() {
        if (android.os.SystemClock.uptimeMillis() - hsT < 300) {
            return hsV;
        }
        int value = hostText0();
        hsV = value;
        hsT = android.os.SystemClock.uptimeMillis();
        return value;
    }

    static int hostText0() {
        try {
            if (!tTried) {
                android.content.Context context = AutoClaim.appCtx;
                if (context == null) {
                    return 0;
                }
                tTried = true;
                ClassLoader classLoader = context.getClassLoader();
                Class<?> cls = Class.forName("com.kugou.common.skinpro.entity.SkinColorType", false, classLoader);
                tE = cls.getField("PRIMARY_TEXT_3").get(null);
                tD = Class.forName("com.kugou.common.skinpro.manager.c", false, classLoader).getMethod("D");
                tI = tD.invoke(null).getClass().getMethod("i", cls);
            }
            java.lang.reflect.Method method = tD;
            if (method != null && tI != null) {
                Object invoke = tI.invoke(method.invoke(null), tE);
                if (invoke instanceof Integer) {
                    return ((Integer) invoke).intValue();
                }
            }
            return 0;
        } catch (Throwable th) {
            return 0;
        }
    }

    public static boolean dark() {
        boolean skin = false;
        try {
            skin = ((Boolean) Class.forName("com.kggn.mod.ext.UpdateDark").getMethod("skin").invoke(null)).booleanValue();
        } catch (Throwable ignored) {
        }
        boolean activityDark = false;
        boolean systemDark = false;
        try {
            android.app.Activity activity = top != null ? top.get() : null;
            if (activity != null) {
                activityDark = (activity.getResources().getConfiguration().uiMode & 48) == 32;
            }
            systemDark = (android.content.res.Resources.getSystem().getConfiguration().uiMode & 48) == 32;
            if (activity == null) {
                activityDark = systemDark;
            }
        } catch (Throwable ignored) {
        }
        int text = hostText();
        if (text != 0) {
            return (((text >> 16) & 255) + ((text >> 8) & 255)) + (text & 255) > 382;
        }
        return skin || activityDark;
    }
}
