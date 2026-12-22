package com.kggn.mod.ext;

public final class GlassSel {
    static android.graphics.Path P;
    static boolean cb;
    static long ct;
    static android.view.View fv;
    static android.graphics.Paint p;
    static android.graphics.RectF t;

    public static void barRim(android.graphics.Canvas canvas, android.view.View view, android.graphics.RectF rectF, float f, boolean z) {
        try {
            if (android.os.Build.VERSION.SDK_INT >= 31 && rectF.width() >= rectF.height() * 2.0f) {
                android.graphics.Paint paint = p;
                if (paint == null) {
                    paint = new android.graphics.Paint(1);
                    p = paint;
                }
                android.graphics.RectF rectF2 = t;
                if (rectF2 == null) {
                    rectF2 = new android.graphics.RectF();
                    t = rectF2;
                }
                rim(canvas, rectF, rectF2, paint, view.getResources().getDisplayMetrics().density, f, z, 0.65f);
            }
        } catch (Throwable unused) {
        }
    }

    public static boolean chan(android.view.View view) {
        android.view.View view2 = fv;
        if (view2 != null) {
            if (view2.isAttachedToWindow()) {
                return view2.isShown();
            }
            fv = null;
            cb = false;
        }
        long uptimeMillis = android.os.SystemClock.uptimeMillis();
        if (uptimeMillis - ct < 200) {
            return cb;
        }
        ct = uptimeMillis;
        boolean z = false;
        try {
            z = find(view.getRootView());
        } catch (Throwable unused) {
        }
        cb = z;
        return z;
    }

    public static int dk(android.view.View view) {
        int i;
        try {
            android.util.TypedValue typedValue = new android.util.TypedValue();
            if (!view.getContext().getTheme().resolveAttribute(android.R.attr.colorBackground, typedValue, true) || (i = typedValue.type) < 28 || i > 31) {
                return -1946157056;
            }
            int i2 = typedValue.data;
            if (((i2 >> 16) & 255) + ((i2 >> 8) & 255) + (i2 & 255) <= 384) {
                return (i2 & 16777215) | (-1946157056);
            }
            return -1946157056;
        } catch (Throwable unused) {
            return -1946157056;
        }
    }

    static boolean find(android.view.View view) {
        if (view instanceof android.widget.TextView) {
            android.widget.TextView textView = (android.widget.TextView) view;
            CharSequence text = textView.getText();
            if (text == null || !"回到首页".equals(text.toString())) {
                return false;
            }
            fv = textView;
            return textView.isShown();
        }
        if (!(view instanceof android.view.ViewGroup)) {
            return false;
        }
        android.view.ViewGroup viewGroup = (android.view.ViewGroup) view;
        int childCount = viewGroup.getChildCount();
        for (int i = 0; i < childCount; i++) {
            if (find(viewGroup.getChildAt(i))) {
                return true;
            }
        }
        return false;
    }

    static android.graphics.Shader grad(float f, float f2, float f3, float f4, int i, int i2, int i3) {
        return new android.graphics.LinearGradient(f, f2, f3, f4, new int[]{i, i2, i3}, new float[]{0.0f, 0.5f, 1.0f}, android.graphics.Shader.TileMode.CLAMP);
    }

    static void pass(android.graphics.Canvas canvas, android.graphics.RectF rectF, android.graphics.RectF rectF2, android.graphics.Paint paint, float f, float f2, float f3, android.graphics.Shader shader) {
        rectF2.set(rectF.left + f, rectF.top + f, rectF.right - f, rectF.bottom - f);
        paint.setShader(shader);
        paint.setStyle(android.graphics.Paint.Style.STROKE);
        paint.setStrokeWidth(f2);
        canvas.drawPath(sq(rectF2, f3 - f), paint);
    }

    static void rim(android.graphics.Canvas canvas, android.graphics.RectF rectF, android.graphics.RectF rectF2, android.graphics.Paint paint, float f, float f2, boolean z, float f3) {
        int i;
        int i2;
        int i3;
        float f4 = f * f3;
        float f5 = 0.75f * f4;
        paint.setColor(-1);
        if (z) {
            i = 50331647;
            i2 = 33554431;
            i3 = 50331647;
        } else {
            i = 67108863;
            i2 = 33554431;
            i3 = 50331647;
        }
        pass(canvas, rectF, rectF2, paint, (0.5f * f5) + (0.5f * f4), f5, f2, grad(rectF.left, rectF.top, rectF.right, rectF.bottom, i, i2, i3));
        pass(canvas, rectF, rectF2, paint, (1.5f * f5) + (0.5f * f4), f5, f2, grad(rectF.left, rectF.top, rectF.right, rectF.bottom, 16777215, 16777215, 16777215));
        pass(canvas, rectF, rectF2, paint, (2.5f * f5) + (0.5f * f4), f5, f2, grad(rectF.left, rectF.top, rectF.right, rectF.bottom, 16777215, 16777215, 16777215));
        pass(canvas, rectF, rectF2, paint, (3.5f * f5) + (0.5f * f4), f5, f2, grad(rectF.left, rectF.top, rectF.right, rectF.bottom, 16777215, 16777215, 16777215));
        pass(canvas, rectF, rectF2, paint, (4.0f * f5) + (0.75f * f4), 0.5f * f4, f2, grad(rectF.left, rectF.top, rectF.right, rectF.bottom, 0, 0, 0));
        paint.setShader(null);
    }

    public static android.graphics.Path sq(android.graphics.RectF rectF, float f) {
        float f2 = rectF.left;
        float f3 = rectF.top;
        float f4 = rectF.right;
        float f5 = rectF.bottom;
        float min = Math.min(Math.min(f, (f4 - f2) * 0.5f), (f5 - f3) * 0.5f);
        android.graphics.Path path = P;
        if (path == null) {
            path = new android.graphics.Path();
            P = path;
        }
        path.reset();
        if (f4 - f2 < (f5 - f3) * 1.7f) {
            path.addRoundRect(rectF, min, min, android.graphics.Path.Direction.CW);
            return path;
        }
        float f6 = f4 - min;
        path.moveTo(f6 + ((-0.6666667f) * min), f3);
        path.cubicTo(f6 + ((-0.09629836f) * min), f3, f6 + (0.18005188f * min), f3, f6 + (0.41344464f * min), f3 + (0.09667445f * min));
        path.cubicTo(f6 + (0.66399133f * min), f3 + (0.2004543f * min), f6 + (0.83537686f * min), f3 + (0.40335724f * min), f6 + (0.924201f * min), f3 + (0.6177977f * min));
        path.cubicTo(f6 + min, f3 + (0.80079263f * min), f6 + min, f3 + (0.95434475f * min), f6 + min, f3 + min);
        float f7 = f4 - min;
        path.lineTo(f7 + min, f5 - min);
        path.cubicTo(f7 + min, f5 - (0.95434475f * min), f7 + min, f5 - (0.80079263f * min), f7 + (0.924201f * min), f5 - (0.6177977f * min));
        path.cubicTo(f7 + (0.83537686f * min), f5 - (0.40335724f * min), f7 + (0.66399133f * min), f5 - (0.2004543f * min), f7 + (0.41344464f * min), f5 - (0.09667445f * min));
        path.cubicTo(f7 + (0.18005188f * min), f5, f7 + ((-0.09629836f) * min), f5, f7 + ((-0.6666667f) * min), f5);
        float f8 = f2 + min;
        path.lineTo(f8 - ((-0.6666667f) * min), f5);
        path.cubicTo(f8 - ((-0.09629836f) * min), f5, f8 - (0.18005188f * min), f5, f8 - (0.41344464f * min), f5 - (0.09667445f * min));
        path.cubicTo(f8 - (0.66399133f * min), f5 - (0.2004543f * min), f8 - (0.83537686f * min), f5 - (0.40335724f * min), f8 - (0.924201f * min), f5 - (0.6177977f * min));
        path.cubicTo(f8 - min, f5 - (0.80079263f * min), f8 - min, f5 - (0.95434475f * min), f8 - min, f5 - min);
        float f9 = f2 + min;
        path.lineTo(f9 - min, f3 + min);
        path.cubicTo(f9 - min, f3 + (0.95434475f * min), f9 - min, f3 + (0.80079263f * min), f9 - (0.924201f * min), f3 + (0.6177977f * min));
        path.cubicTo(f9 - (0.83537686f * min), f3 + (0.40335724f * min), f9 - (0.66399133f * min), f3 + (0.2004543f * min), f9 - (0.41344464f * min), f3 + (0.09667445f * min));
        path.cubicTo(f9 - (0.18005188f * min), f3, f9 - ((-0.09629836f) * min), f3, f9 - ((-0.6666667f) * min), f3);
        path.close();
        return path;
    }

    public static boolean vis(android.view.View view) {
        float f = 1.0f;
        while (view != null) {
            if (view.getVisibility() == 0) {
                f *= view.getAlpha();
                Object parent = view.getParent();
                if (!(parent instanceof android.view.View)) {
                    break;
                }
                view = (android.view.View) parent;
            } else {
                return false;
            }
        }
        return f >= 0.95f;
    }

    public static boolean vis2(android.view.View view) {
        return view != null && view.getVisibility() == 0;
    }
}
