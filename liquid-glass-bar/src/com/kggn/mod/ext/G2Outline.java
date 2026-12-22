package com.kggn.mod.ext;

public final class G2Outline extends android.view.ViewOutlineProvider {
    @Override
    public void getOutline(android.view.View view, android.graphics.Outline outline) {
        try {
            float width = view.getWidth();
            float height = view.getHeight();
            outline.setConvexPath(GlassSel.sq(new android.graphics.RectF(0.0f, 0.0f, width, height), Math.min(width, height) * 0.5f));
        } catch (Throwable unused) {
        }
    }
}
