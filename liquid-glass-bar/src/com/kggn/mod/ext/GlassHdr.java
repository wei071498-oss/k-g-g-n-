package com.kggn.mod.ext;

public final class GlassHdr {
    static boolean done;

    static void go() {
        if (done) {
            return;
        }
        done = true;
        java.lang.ref.WeakReference<android.app.Activity> weakReference = DarkState.top;
        if (weakReference != null) {
            try {
                android.app.Activity activity = weakReference.get();
                if (activity != null) {
                    activity.getWindow().setColorMode(0);
                }
            } catch (Throwable th) {
            }
        }
    }
}
