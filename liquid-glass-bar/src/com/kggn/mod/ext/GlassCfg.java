package com.kggn.mod.ext;

public final class GlassCfg {
    static float[] vals;
    static int ver;

    static float[] defs() {
        return new float[]{12.5f, 25.0f, 5.0f, 0.5f, 0.4f, 0.06f, 1.0f, 0.0f};
    }

    static float dkBlur() {
        return Math.round(((((Math.min(Math.max(get(7), -1.0f), 1.0f) + 1.0f) * 0.5f) * 3.7f) + 0.3f) * 10.0f) / 10.0f;
    }

    static int fillA(int i) {
        return 0xFFFFFF & i;
    }

    public static float get(int i) {
        return i == 2 ? Math.max(Math.round(((((Math.min(Math.max(load()[7], -1.0f), 1.0f) + 1.0f) * 0.5f) * 1.98f) + 0.22f) * 10.0f) / 10.0f, 0.01f) : load()[i];
    }

    static int hlA(int i) {
        return i;
    }

    static float[] load() {
        float[] fArr = vals;
        if (fArr != null) {
            return fArr;
        }
        float[] defs = defs();
        android.content.Context context = AutoClaim.appCtx;
        if (context == null) {
            return defs;
        }
        try {
            android.content.SharedPreferences prefs = AutoClaim.prefs(context);
            for (int i = 0; i < 8; i++) {
                defs[i] = prefs.getFloat("gl3_" + i, defs[i]);
            }
            vals = defs;
            ver++;
            return defs;
        } catch (Throwable unused) {
            return defs;
        }
    }

    static float[] maxs() {
        return new float[]{20.0f, 50.0f, 6.0f, 1.0f, 1.0f, 0.2f, 1.0f, 1.0f};
    }

    static float[] mins() {
        return new float[]{4.0f, 0.0f, 0.5f, 0.0f, 0.0f, 0.0f, 0.0f, -1.0f};
    }

    static void reset(android.content.Context context) {
        float[] defs = defs();
        for (int i = 0; i < 8; i++) {
            set(context, i, defs[i]);
        }
    }

    public static float rf() {
        return 1.22f;
    }

    public static void set(android.content.Context context, int i, float f) {
        float[] load = load();
        load[i] = f;
        if (vals == null) {
            vals = load;
        }
        ver++;
        AutoClaim.prefs(context).edit().putFloat("gl3_" + i, f).apply();
    }
}
