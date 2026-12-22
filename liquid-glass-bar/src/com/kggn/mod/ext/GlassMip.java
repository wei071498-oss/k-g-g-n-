package com.kggn.mod.ext;

final class GlassMip {
    static android.graphics.Bitmap b1 = null;
    static int chk = 0;
    static java.lang.reflect.Method cm = null;
    static boolean dead = true;
    static android.graphics.RenderNode[] nodes;
    static android.graphics.BitmapShader ph;
    static android.graphics.Paint pt;
    static boolean ready;
    static android.graphics.BitmapShader[] sh;
    static int slow;

    static void bind(android.graphics.RuntimeShader runtimeShader, boolean z) {
        int i = 0;
        if (z) {
            try {
                if (ready) {
                    i = 1;
                }
            } catch (Throwable th) {
                return;
            }
        }
        runtimeShader.setFloatUniform("mipOn", i);
        android.graphics.BitmapShader placeholder = ph();
        android.graphics.BitmapShader s1 = i != 0 ? sh[1] : placeholder;
        android.graphics.BitmapShader s2 = i != 0 ? sh[2] : placeholder;
        android.graphics.BitmapShader s3 = i != 0 ? sh[3] : placeholder;
        android.graphics.BitmapShader s4 = i != 0 ? sh[4] : placeholder;
        android.graphics.BitmapShader s5 = i != 0 ? sh[5] : placeholder;
        android.graphics.BitmapShader s6 = i != 0 ? sh[6] : placeholder;
        android.graphics.BitmapShader s7 = i != 0 ? sh[7] : placeholder;
        runtimeShader.setInputShader("lv1", s1);
        runtimeShader.setInputShader("lv2", s2);
        runtimeShader.setInputShader("lv3", s3);
        runtimeShader.setInputShader("lv4", s4);
        runtimeShader.setInputShader("lv5", s5);
        runtimeShader.setInputShader("lv6", s6);
        runtimeShader.setInputShader("lv7", s7);
    }

    static android.graphics.Bitmap cap(android.graphics.RenderNode renderNode, int i, int i2) {
        Object invoke;
        if (i <= 0 || i2 <= 0) {
            return null;
        }
        try {
            java.lang.reflect.Method method = cm;
            if (method == null) {
                Class<?> cls = Integer.TYPE;
                method = android.graphics.HardwareRenderer.class.getDeclaredMethod("createHardwareBitmap", android.graphics.RenderNode.class, cls, cls);
                method.setAccessible(true);
                cm = method;
            }
            if (method == null || (invoke = method.invoke(null, renderNode, Integer.valueOf(i), Integer.valueOf(i2))) == null) {
                return null;
            }
            android.graphics.Bitmap bitmap = (android.graphics.Bitmap) invoke;
            bitmap.setDensity(0);
            return bitmap;
        } catch (Throwable th) {
            return null;
        }
    }

    static android.graphics.BitmapShader ph() {
        android.graphics.BitmapShader bitmapShader = ph;
        if (bitmapShader != null) {
            return bitmapShader;
        }
        android.graphics.Bitmap createBitmap = android.graphics.Bitmap.createBitmap(1, 1, android.graphics.Bitmap.Config.ARGB_8888);
        android.graphics.Shader.TileMode tileMode = android.graphics.Shader.TileMode.CLAMP;
        android.graphics.BitmapShader bitmapShader2 = new android.graphics.BitmapShader(createBitmap, tileMode, tileMode);
        ph = bitmapShader2;
        return bitmapShader2;
    }
}
