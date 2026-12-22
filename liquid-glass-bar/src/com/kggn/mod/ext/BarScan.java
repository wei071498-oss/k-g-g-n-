package com.kggn.mod.ext;

public final class BarScan implements Runnable {
    final android.view.View v;

    BarScan(android.view.View view) {
        this.v = view;
    }

    public static void start(android.view.View view) {
        if (view == null) {
            return;
        }
        try {
            BarScan barScan = new BarScan(view);
            view.post(barScan);
            view.postDelayed(barScan, 1000L);
            view.postDelayed(barScan, 3000L);
        } catch (Throwable unused) {
        }
    }

    static void walk(android.view.View view, android.view.View view2) {
        if (view == view2) {
            return;
        }
        if (view.getClass().getName().endsWith("HnVisualEffectLayout")) {
            android.view.View rootView = view.getRootView();
            int height = rootView.getHeight();
            int width = rootView.getWidth();
            int[] iArr = new int[2];
            view.getLocationOnScreen(iArr);
            if (iArr[1] >= (height * 2) / 3 && view.getWidth() * 3 >= width * 2) {
                GlassInstall.strip(view);
                GlassInstall.clip(view);
                view.setBackground(null);
            }
        }
        if (view instanceof android.view.ViewGroup) {
            android.view.ViewGroup viewGroup = (android.view.ViewGroup) view;
            int childCount = viewGroup.getChildCount();
            for (int i = 0; i < childCount; i++) {
                walk(viewGroup.getChildAt(i), view2);
            }
        }
    }

    @Override
    public void run() {
        try {
            walk(this.v.getRootView(), this.v);
        } catch (Throwable unused) {
        }
    }
}
