package com.kggn.mod.ext;

final class GlassUi {
    private static java.lang.reflect.Method skinDark;
    private static boolean skinTried;

    static int find(android.view.View view, int i) {
        android.view.View view2;
        int find;
        if (view instanceof android.widget.ImageView) {
            android.widget.ImageView imageView = (android.widget.ImageView) view;
            int imgColor = imgColor(imageView);
            view2 = imageView;
            if (imgColor != 0) {
                return lum(imgColor);
            }
        } else {
            boolean z = view instanceof android.widget.TextView;
            view2 = view;
            if (z) {
                return lum(((android.widget.TextView) view).getCurrentTextColor());
            }
        }
        if ((view2 instanceof android.view.ViewGroup) && i < 4) {
            android.view.ViewGroup viewGroup = (android.view.ViewGroup) view2;
            int childCount = viewGroup.getChildCount();
            for (int i2 = 0; i2 < childCount; i2++) {
                android.view.View childAt = viewGroup.getChildAt(i2);
                if (childAt.getVisibility() == 0 && (find = find(childAt, i + 1)) >= 0) {
                    return find;
                }
            }
        }
        return -1;
    }

    static int imgColor(android.widget.ImageView imageView) {
        android.content.res.ColorStateList imageTintList = imageView.getImageTintList();
        if (imageTintList != null) {
            return imageTintList.getDefaultColor();
        }
        try {
            android.graphics.ColorFilter colorFilter = imageView.getColorFilter();
            if (colorFilter == null) {
                return 0;
            }
            java.lang.reflect.Method declaredMethod = colorFilter.getClass().getDeclaredMethod("getColor");
            declaredMethod.setAccessible(true);
            return ((Integer) declaredMethod.invoke(colorFilter)).intValue();
        } catch (Throwable unused) {
            return 0;
        }
    }

    static int lum(int i) {
        return (((i >> 16) & 255) + ((i >> 8) & 255)) + (i & 255) > 382 ? 1 : 0;
    }

    static int tone(android.view.View view) {
        Object tag = view.getTag(2131754993);
        long slot = android.os.SystemClock.uptimeMillis() / 200;
        if (tag instanceof Long) {
            long value = (Long) tag;
            if ((value >> 2) == slot) {
                return ((int) (value & 3)) - 1;
            }
        }
        int find = find(view, 0);
        view.setTag(2131754993, Long.valueOf((slot << 2) | (find + 1)));
        return find;
    }

    private GlassUi() {
    }

    static boolean baseDark(android.view.View view) {
        int hostText = DarkState.hostText();
        if (hostText != 0) {
            return (((hostText >> 16) & 255) + ((hostText >> 8) & 255)) + (hostText & 255) > 382;
        }
        if (!skinTried) {
            skinTried = true;
            try {
                java.lang.reflect.Method method = Class.forName("d10.d", false, view.getContext().getClassLoader()).getMethod("E");
                method.setAccessible(true);
                skinDark = method;
            } catch (Throwable th) {
                skinDark = null;
            }
        }
        if (skinDark != null) {
            try {
                return ((Boolean) skinDark.invoke(null)).booleanValue();
            } catch (Throwable th2) {
                skinDark = null;
            }
        }
        return (view.getResources().getConfiguration().uiMode & 48) == 32;
    }

    static boolean isDark(android.view.View view) {
        int tone = tone(view);
        if (tone >= 0) {
            return tone == 1;
        }
        return baseDark(view);
    }
}
