package com.kggn.mod.ext;

public final class GlassInstall {
    private static int g1;
    private static int g2;
    private static int g3;

    private GlassInstall() {
    }

    public static void bind(android.view.View view) {
        if (hb(view) || android.os.Build.VERSION.SDK_INT < 31 || Honor.is() || view == null) {
            return;
        }
        try {
            android.graphics.drawable.Drawable background = view.getBackground();
            if (background instanceof GlassBar) {
                return;
            }
            GlassBar glassBar = new GlassBar(view, null);
            glassBar.orig = background;
            view.setBackground(glassBar);
            view.setOutlineProvider(new G2Outline());
            view.setClipToOutline(true);
        } catch (Throwable th) {
        }
    }

    public static void clear(android.view.View view) {
        if (hb(view) || view == null) {
            return;
        }
        try {
            for (java.lang.reflect.Method method : view.getClass().getMethods()) {
                if ("setVisualEffect".equals(method.getName()) && method.getParameterTypes().length == 1) {
                    method.invoke(view, (Object) null);
                    return;
                }
            }
        } catch (Throwable th) {
        }
    }

    public static void clip(android.view.View view) {
        if (view == null || android.os.Build.VERSION.SDK_INT < 31 || Honor.is()) {
            return;
        }
        try {
            view.setOutlineProvider(new G2Outline());
            view.setClipToOutline(true);
        } catch (Throwable unused) {
        }
    }

    public static boolean hb(android.view.View view) {
        try {
            int id = view.getId();
            if (id == -1) {
                return false;
            }
            int i = g1;
            if (i == 0) {
                i = hid(view, "kg_listen_free_button_glass_layout");
                g1 = i;
            }
            if (i != 0 && id == i) {
                return true;
            }
            int i2 = g2;
            if (i2 == 0) {
                i2 = hid(view, "kg_music_hunter_button_glass_layout");
                g2 = i2;
            }
            if (i2 != 0 && id == i2) {
                return true;
            }
            int i3 = g3;
            if (i3 == 0) {
                i3 = hid(view, "kg_music_search_button_glass_layout");
                g3 = i3;
            }
            if (i3 == 0 || id != i3) {
                return view.getResources().getResourceEntryName(id).contains("_button_glass_layout");
            }
            return true;
        } catch (Throwable unused) {
            return false;
        }
    }

    public static int hid(android.view.View view, String str) {
        try {
            return com.kggn.mod.xp.compat.XposedHelpers.getStaticIntField(com.kggn.mod.xp.compat.XposedHelpers.findClass("nl.i", view.getContext().getClassLoader()), str);
        } catch (Throwable th) {
            return 0;
        }
    }

    public static void strip(android.view.View view) {
        if (hb(view)) {
            return;
        }
        try {
            if (view instanceof android.view.ViewGroup) {
                android.view.ViewGroup viewGroup = (android.view.ViewGroup) view;
                int width = viewGroup.getWidth();
                int height = viewGroup.getHeight();
                int childCount = viewGroup.getChildCount();
                for (int i = 0; i < childCount; i++) {
                    android.view.View childAt = viewGroup.getChildAt(i);
                    android.graphics.drawable.Drawable background = childAt.getBackground();
                    if (background != null && !(background instanceof GlassBar) && childAt.getWidth() * 10 >= width * 9 && childAt.getHeight() * 10 >= height * 9) {
                        childAt.setBackground(null);
                    }
                }
            }
        } catch (Throwable th) {
        }
    }
}
