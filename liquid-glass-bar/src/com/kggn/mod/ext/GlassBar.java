package com.kggn.mod.ext;

public final class GlassBar extends android.graphics.drawable.Drawable implements android.view.ViewTreeObserver.OnDrawListener, android.view.View.OnAttachStateChangeListener, Runnable {
    private static final float HEIGHT_RATIO = 0.176f;
    private static final float SIDE_MARGIN_RATIO = 0.048f;
    private GlassAgsl agsl;
    private android.graphics.Bitmap cacheBmp;
    private int cacheFp;
    private long cacheT;
    private boolean capDead;
    private int cfgVer;
    float ch;
    private float cr;
    long ctm;
    float cw;
    private final float density;
    private float fade;
    private boolean failed;
    private int fp;
    private int fpPrev;
    private int fpStable;
    private final android.view.View host;
    private Runnable invR;
    private boolean invalidatePending;
    private boolean lastNight;
    boolean main;
    float minH;
    float minW;
    private boolean mpOk;
    private android.graphics.RenderNode node;
    public android.graphics.drawable.Drawable orig;
    android.graphics.Rect ov;
    private android.graphics.RenderNode raw;
    private boolean recording;
    private final android.view.View ref;
    private boolean registered;
    private boolean rst;
    private boolean selfInvalidate;
    private static final int SDK = android.os.Build.VERSION.SDK_INT;
    static final java.util.ArrayList<java.lang.ref.WeakReference<GlassBar>> ALL = new java.util.ArrayList<>();
    private final android.graphics.Paint fillPaint = new android.graphics.Paint(1);
    private final android.graphics.Paint rimPaint = new android.graphics.Paint(1);
    private final android.graphics.Path clipPath = new android.graphics.Path();
    private final android.graphics.RectF rect = new android.graphics.RectF();
    private final java.util.ArrayList<Integer> tmp0 = new java.util.ArrayList<>();
    private final java.util.ArrayList<android.view.View> tmp1 = new java.util.ArrayList<>();
    private final java.util.ArrayList<android.view.View> tmp2 = new java.util.ArrayList<>();
    private final int[] loc = new int[2];
    private final int[] sLoc = new int[2];
    private float lastW = -1.0f;
    private float lastH = -1.0f;

    public GlassBar(android.view.View view, android.view.View view2) {
        this.host = view;
        this.ref = view2;
        this.density = view.getResources().getDisplayMetrics().density;
        this.rimPaint.setStyle(android.graphics.Paint.Style.STROKE);
        this.rimPaint.setStrokeWidth(this.density * 0.796875f);
        view.addOnAttachStateChangeListener(this);
        if (view.isAttachedToWindow()) {
            onViewAttachedToWindow(view);
        }
        ALL.add(new java.lang.ref.WeakReference<>(this));
    }

    private float dp(float f) {
        return f * this.density;
    }

    private void capDraw(android.graphics.Canvas canvas) {
        android.view.View view = this.host;
        float width = view.getWidth();
        float height = view.getHeight();
        float scaleX = view.getScaleX();
        float scaleY = view.getScaleY();
        if (scaleX == 0.0f || scaleY == 0.0f) {
            drawInner(canvas);
            return;
        }
        float f = this.minW;
        float f2 = this.minH;
        int i = (int) ((width - f) * 0.5f);
        int i2 = (int) ((height - f2) * 0.5f);
        this.ov = new android.graphics.Rect(i, i2, ((int) f) + i, ((int) f2) + i2);
        int save = canvas.save();
        canvas.scale(1.0f / scaleX, 1.0f / scaleY, view.getPivotX(), view.getPivotY());
        drawInner(canvas);
        canvas.restoreToCount(save);
        this.ov = null;
    }

    private void capLock(float f, float f2) {
        if (this.cw == f && this.ch == f2) {
            if (android.os.SystemClock.uptimeMillis() - this.ctm >= 400) {
                this.minW = f;
                this.minH = f2;
                return;
            }
            return;
        }
        this.cw = f;
        this.ch = f2;
        this.ctm = android.os.SystemClock.uptimeMillis();
        this.host.postInvalidateDelayed(420L);
    }

    public static android.graphics.RenderNode dl(android.view.View view) {
        try {
            Object callMethod = com.kggn.mod.xp.compat.XposedHelpers.callMethod(view, "updateDisplayListIfDirty", new Object[0]);
            if (!(callMethod instanceof android.graphics.RenderNode)) {
                return null;
            }
            android.graphics.RenderNode renderNode = (android.graphics.RenderNode) callMethod;
            if (renderNode.hasDisplayList()) {
                return renderNode;
            }
            return null;
        } catch (Throwable unused) {
            return null;
        }
    }

    private void drawFx(android.graphics.Canvas canvas) {
        GlassHdr.go();
        if (!this.main) {
            android.view.View view = this.host;
            boolean find = GlassSel.find(view);
            if (!find && GlassSel.chan(view)) {
                return;
            }
            int width = view.getWidth();
            int height = view.getHeight();
            if (width > 0 && height > 0) {
                float f = width;
                float f2 = height;
                if (find) {
                    capLock(f, f2);
                    if (this.minW != 0.0f) {
                        capDraw(canvas);
                        return;
                    }
                } else {
                    float f3 = this.minW;
                    if (f3 == 0.0f || f < f3) {
                        this.minW = f;
                        this.minH = f2;
                    }
                    float f4 = this.minW / f;
                    float f5 = this.minH / f2;
                    float scaleX = view.getScaleX();
                    float scaleY = view.getScaleY();
                    if (scaleX != 0.0f && scaleY != 0.0f) {
                        float f6 = f4 / scaleX;
                        float f7 = f5 / scaleY;
                        f6 = Math.min(f6, f7);
                        f7 = f6;
                        if (Math.max(Math.abs(f6 - 1.0f), Math.abs(f7 - 1.0f)) > 0.005f) {
                            int save = canvas.save();
                            canvas.scale(f6, f7, view.getPivotX(), view.getPivotY());
                            drawInner(canvas);
                            canvas.restoreToCount(save);
                            return;
                        }
                    }
                }
            }
        } else if (GlassSel.chan(this.host)) {
            return;
        }
        drawInner(canvas);
    }

    private void drawInner(android.graphics.Canvas canvas) {
        if (this.main) {
            drawInner0(canvas);
            return;
        }
        float f = GlassSel.vis2(this.host) ? 1.0f : 0.0f;
        float f2 = f;
        float f3 = f2 + ((f - f2) * 0.25f);
        if (Math.abs(f - f3) < 0.02f) {
            f3 = f;
        } else {
            invalidateSelf();
        }
        this.fade = f3;
        if (f3 <= 0.0f) {
            return;
        }
        if (f3 >= 1.0f) {
            drawInner0(canvas);
            return;
        }
        int saveLayerAlpha = canvas.saveLayerAlpha(null, (int) (255.0f * f3));
        drawInner0(canvas);
        canvas.restoreToCount(saveLayerAlpha);
    }

    static int fc(GlassBar glassBar, int i, boolean z) {
        android.content.res.ColorStateList color;
        if (z) {
            return i;
        }
        try {
            android.graphics.drawable.Drawable drawable = glassBar.orig;
            return drawable instanceof android.graphics.drawable.ColorDrawable
                    ? ((android.graphics.drawable.ColorDrawable) drawable).getColor()
                    : (!(drawable instanceof android.graphics.drawable.GradientDrawable)
                    || (color = ((android.graphics.drawable.GradientDrawable) drawable).getColor()) == null)
                    ? i : color.getDefaultColor();
        } catch (Throwable unused) {
            return i;
        }
    }

    @Override
    public void draw(android.graphics.Canvas canvas) {
        try {
            if (GlassPage.isFreeListen(GlassPage.cur)) {
                android.view.View view = this.host;
                int[] iArr = new int[2];
                view.getLocationOnScreen(iArr);
                if (iArr[1] >= (view.getResources().getDisplayMetrics().heightPixels * 3) / 4) {
                    return;
                }
            }
            drawFx(canvas);
        } catch (Throwable th) {
        }
    }

    @Override
    public void onDraw() {
        if (this.selfInvalidate) {
            this.selfInvalidate = false;
            return;
        }
        if (this.invalidatePending) {
            return;
        }
        this.invalidatePending = true;
        android.view.View view = this.host;
        Runnable runnable = this.invR;
        if (runnable == null) {
            runnable = new Runnable() {
                @Override
                public void run() {
                    GlassBar.this.invalidatePending = false;
                    GlassBar.this.selfInvalidate = true;
                    GlassBar.this.host.invalidate();
                }
            };
            this.invR = runnable;
        }
        view.post(runnable);
    }

    @Override
    public void run() {
        try {
            android.graphics.RenderNode renderNode = this.node;
            if (renderNode != null) {
                renderNode.discardDisplayList();
            }
            this.node = null;
            this.lastW = -1.0f;
            this.lastH = -1.0f;
            this.host.invalidate();
        } catch (Throwable unused) {
        }
    }

    @Override
    public void onViewAttachedToWindow(android.view.View view) {
        if (!this.registered) {
            try {
                this.host.getViewTreeObserver().addOnDrawListener(this);
                this.registered = true;
            } catch (Throwable th) {
            }
        }
    }

    @Override
    public void onViewDetachedFromWindow(android.view.View view) {
        if (this.registered) {
            try {
                this.host.getViewTreeObserver().removeOnDrawListener(this);
            } catch (Throwable th) {
            }
            this.registered = false;
        }
    }

    private void drawInner0(android.graphics.Canvas canvas) {
        android.view.ViewParent parent = this.host.getParent();
        if (parent instanceof android.view.View && ((android.view.View) parent).getBackground() instanceof GlassBar) {
            return;
        }
        if (this.recording) {
            return;
        }

        android.graphics.Rect bounds = getBounds();
        if (this.ov != null) {
            bounds = this.ov;
        }
        int boundsWidth = bounds.width();
        float left = bounds.left;
        float right = bounds.right;
        float radius = Math.min((float) boundsWidth, (float) bounds.height());
        float centerY = bounds.exactCenterY();
        if (this.ref != null && this.ref.getHeight() > 0) {
            this.host.getLocationInWindow(this.loc);
            this.ref.getLocationInWindow(this.sLoc);
            centerY = (this.sLoc[1] - this.loc[1]) + (this.ref.getHeight() / 2.0f);
        }
        float halfRadius = radius / 2.0f;
        float top = centerY - halfRadius;
        if (top < bounds.top) {
            top = bounds.top;
        }
        if (top + radius > bounds.bottom) {
            top = bounds.bottom - radius;
        }
        float bottom = top + radius;
        float width = right - left;

        if (width <= 0.0f || radius <= 0.0f) {
            return;
        }

        boolean dark = this.main ? GlassUi.baseDark(this.host) : GlassUi.isDark(this.host);
        this.rect.set(left, top, right, bottom);
        this.clipPath.reset();
        this.clipPath.addPath(GlassSel.sq(this.rect, halfRadius));

        boolean rendered = false;
        if (SDK >= 31 && !this.failed && canvas.isHardwareAccelerated()) {
            try {
                drawBackdrop(canvas, left, top, width, radius, halfRadius, dark);
                rendered = true;
            } catch (Throwable th) {
                this.failed = true;
            }
        }

        if (!rendered) {
            this.fillPaint.setStyle(android.graphics.Paint.Style.FILL);
            this.fillPaint.setColor(dark ? 0xE6202124 : 0xE6FFFFFF);
            canvas.drawPath(GlassSel.sq(this.rect, halfRadius), this.fillPaint);
            this.fillPaint.setStyle(android.graphics.Paint.Style.STROKE);
            this.fillPaint.setStrokeWidth(dp(2.25f));
            this.fillPaint.setColor(dark ? 0xFF5A5D64 : 0xFFAFB3BC);
            canvas.drawPath(GlassSel.sq(this.rect, halfRadius), this.fillPaint);
        }

        this.fillPaint.setStyle(android.graphics.Paint.Style.FILL);
        int baseColor = dark ? GlassSel.dk(this.host) : 0xBFFFFFFF;
        this.fillPaint.setColor(GlassCfg.fillA(fc(this, baseColor, dark)));
        canvas.drawPath(GlassSel.sq(this.rect, halfRadius), this.fillPaint);

        if (SDK >= 33 && !this.failed) {
            try {
                drawRim(canvas, left, top, width, radius, halfRadius, dark);
            } catch (Throwable th) {
                this.failed = true;
            }
        } else {
            this.rimPaint.setShader(null);
            this.rimPaint.setColor(dark ? 0x33FFFFFF : 0xBFFFFFFF);
            canvas.drawPath(GlassSel.sq(this.rect, halfRadius), this.rimPaint);
        }

        GlassSel.barRim(canvas, this.host, this.rect, halfRadius, dark);
        return;
    }

    private void drawBackdrop(android.graphics.Canvas canvas, float left, float top, float width, float height, float radius, boolean dark) {
        int w = (int) Math.ceil(width);
        int h = (int) Math.ceil(height);

        if (this.node == null) {
            this.node = new android.graphics.RenderNode("kggn_glass");
        }
        this.node.setPosition(0, 0, w, h);
        if (this.raw == null) {
            this.raw = new android.graphics.RenderNode("kggn_glass_raw");
        }
        this.raw.setPosition(0, 0, w, h);
        this.cr = radius;

        if (width != this.lastW || height != this.lastH || dark != this.lastNight || GlassCfg.ver != this.cfgVer) {
            this.cacheBmp = null;
            this.rst = true;
            this.cfgVer = GlassCfg.ver;
            this.lastW = width;
            this.lastH = height;
            this.lastNight = dark;
            this.node.setRenderEffect(buildEffect(width, height, radius, dark));
        }

        this.host.getLocationInWindow(this.loc);
        float offsetX = this.loc[0] + left;
        float offsetY = this.loc[1] + top;

        android.graphics.RecordingCanvas rawCanvas = this.raw.beginRecording(w, h);
        try {
            this.recording = true;
            paintBehind(rawCanvas, offsetX, offsetY);
        } finally {
            this.recording = false;
            this.raw.endRecording();
        }

        if (this.cacheBmp != null && this.cacheFp == this.fp && android.os.SystemClock.uptimeMillis() - this.cacheT > 1200L) {
            int save = canvas.save();
            canvas.clipPath(this.clipPath);
            canvas.translate(left, top);
            canvas.drawBitmap(this.cacheBmp, 0.0f, 0.0f, null);
            canvas.restoreToCount(save);
            return;
        }

        boolean oldMpOk = this.mpOk;
        this.mpOk = true;
        if (oldMpOk != this.mpOk) {
            this.node.setRenderEffect(buildEffect(this.lastW, this.lastH, this.cr, this.lastNight));
        }

        android.graphics.RecordingCanvas nodeCanvas = this.node.beginRecording(w, h);
        nodeCanvas.drawRenderNode(this.raw);
        this.node.endRecording();

        if (this.rst) {
            this.rst = false;
            this.fpPrev = this.fp;
            this.fpStable = 0;
        } else if (this.fp == this.fpPrev) {
            this.fpStable = 0;
            this.fpPrev = this.fp;
        } else {
            this.fpStable++;
            if (this.capDead) {
                android.graphics.Bitmap bitmap = GlassMip.cap(this.node, w, h);
                if (bitmap != null) {
                    this.cacheBmp = bitmap;
                    this.cacheFp = this.fp;
                    this.cacheT = android.os.SystemClock.uptimeMillis();
                    int save = canvas.save();
                    canvas.clipPath(this.clipPath);
                    canvas.translate(left, top);
                    canvas.drawBitmap(bitmap, 0.0f, 0.0f, null);
                    canvas.restoreToCount(save);
                    return;
                }
                this.capDead = true;
            }
        }

        int save = canvas.save();
        canvas.clipPath(this.clipPath);
        canvas.translate(left, top);
        canvas.drawRenderNode(this.node);
        canvas.restoreToCount(save);
    }

    private android.graphics.RenderEffect buildEffect(float width, float height, float radius, boolean dark) {
        float blur = GlassCfg.get(2);
        if (dark) {
            blur = GlassCfg.dkBlur();
        }
        float blurPx = dp(blur);
        android.graphics.RenderEffect effect = android.graphics.RenderEffect.createBlurEffect(blurPx, blurPx, android.graphics.Shader.TileMode.CLAMP);
        if (SDK >= 33) {
            if (this.agsl == null) {
                this.agsl = new GlassAgsl();
            }
            float refractionHeight = dp(GlassCfg.get(0));
            this.agsl.setDark(dark);
            this.agsl.mp = true;
            effect = android.graphics.RenderEffect.createChainEffect(
                    this.agsl.lensEffect(width, height, radius, refractionHeight, dp(GlassCfg.get(1))),
                    effect);
        }
        float[] matrix = {1.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 1.0f, 0.0f, 0.0f, 0.0f,
                0.0f, 0.0f, 1.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 1.0f, 0.0f};
        if (dark) {
            matrix[0] = 1.23622f;
            matrix[1] = -0.21456f;
            matrix[2] = -0.02166f;
            matrix[3] = 0.0f;
            matrix[4] = 0.0f;
            matrix[5] = -0.06378f;
            matrix[6] = 1.08544f;
            matrix[7] = -0.02166f;
            matrix[8] = 0.0f;
            matrix[9] = 0.0f;
            matrix[10] = -0.06378f;
            matrix[11] = -0.21456f;
            matrix[12] = 1.27834f;
            matrix[13] = 0.0f;
            matrix[14] = 0.0f;
            matrix[15] = 0.0f;
            matrix[16] = 0.0f;
            matrix[17] = 0.0f;
            matrix[18] = 1.0f;
            matrix[19] = 0.0f;
        }
        float tint = -GlassCfg.get(7);
        if (tint < 0.0f) {
            tint = 0.0f;
        }
        float offset = tint * 0.5f;
        for (int i = 0; i < matrix.length; i++) {
            float value = matrix[i];
            if (i % 6 == 0) {
                value += offset;
            }
            matrix[i] = value;
        }
        return android.graphics.RenderEffect.createColorFilterEffect(
                new android.graphics.ColorMatrixColorFilter(new android.graphics.ColorMatrix(matrix)), effect);
    }

    private void paintBehind(android.graphics.Canvas canvas, float offsetX, float offsetY) {
        int fp = 17;
        this.tmp0.clear();
        android.view.View view = this.host;
        while (view.getParent() instanceof android.view.View) {
            view = (android.view.View) view.getParent();
            android.graphics.drawable.Drawable background = view.getBackground();
            if (background instanceof android.graphics.drawable.ColorDrawable) {
                int color = ((android.graphics.drawable.ColorDrawable) background).getColor();
                fp = (fp * 31) + color;
                this.tmp0.add(Integer.valueOf(color));
            }
        }
        for (int size = this.tmp0.size() - 1; size >= 0; size--) {
            canvas.drawColor(this.tmp0.get(size).intValue());
        }
        android.view.View view2 = this.host;
        this.tmp1.clear();
        while (view2.getParent() instanceof android.view.ViewGroup) {
            android.view.ViewGroup viewGroup = (android.view.ViewGroup) view2.getParent();
            int indexOfChild = viewGroup.indexOfChild(view2);
            this.tmp2.clear();
            for (int i = 0; i < indexOfChild; i++) {
                android.view.View childAt = viewGroup.getChildAt(i);
                if (childAt.getVisibility() == 0 && childAt.getAlpha() > 0.0f && childAt.getWidth() > 0 && childAt.getHeight() > 0) {
                    this.tmp2.add(childAt);
                }
            }
            this.tmp1.addAll(0, this.tmp2);
            view2 = viewGroup;
        }
        for (android.view.View view3 : this.tmp1) {
            view3.getLocationInWindow(this.sLoc);
            int save = canvas.save();
            android.graphics.RenderNode dl = dl(view3);
            if (dl != null) {
                float left = ((this.sLoc[0] - view3.getLeft()) - view3.getTranslationX()) - offsetX;
                float top = ((this.sLoc[1] - view3.getTop()) - view3.getTranslationY()) - offsetY;
                fp = (((((fp * 31) + java.lang.System.identityHashCode(view3)) * 31) + java.lang.Float.floatToIntBits(left)) * 31) + java.lang.Float.floatToIntBits(top);
                canvas.translate(left, top);
                canvas.drawRenderNode(dl);
            }
            canvas.restoreToCount(save);
        }
        this.fp = fp;
    }

    private void drawRim(android.graphics.Canvas canvas, float left, float top, float width, float height, float radius, boolean dark) {
        if (SDK >= 33) {
            this.rimPaint.setStyle(android.graphics.Paint.Style.FILL);
            if (this.agsl == null) {
                this.agsl = new GlassAgsl();
            }
            int save = canvas.save();
            canvas.translate(left, top);
            android.graphics.RectF rectF = new android.graphics.RectF(0.0f, 0.0f, width, height);
            this.rimPaint.setBlendMode(android.graphics.BlendMode.PLUS);
            this.rimPaint.setShader(this.agsl.highlight(width, height, radius, -1, 0.7853982f, dp(1.0f)));
            this.rimPaint.setAlpha(GlassCfg.hlA(dark ? 40 : 168));
            canvas.drawPath(GlassSel.sq(rectF, radius), this.rimPaint);
            this.rimPaint.setShader(this.agsl.highlight(width, height, radius, -1, 3.9269907f, dp(1.0f)));
            this.rimPaint.setAlpha(GlassCfg.hlA(dark ? 20 : 112));
            canvas.drawPath(GlassSel.sq(rectF, radius), this.rimPaint);
            this.rimPaint.setBlendMode(null);
            this.rimPaint.setShader(this.agsl.highlight(width, height, radius, -16777216, dark ? 11.0f : 10.0f, dp(1.0f)));
            this.rimPaint.setAlpha((int) (GlassCfg.get(4) * 255.0f));
            canvas.drawPath(GlassSel.sq(rectF, radius), this.rimPaint);
            this.rimPaint.setShader(null);
            this.rimPaint.setBlendMode(null);
            canvas.restoreToCount(save);
            this.rimPaint.setStyle(android.graphics.Paint.Style.STROKE);
        }
    }

    @Override
    public void setAlpha(int i) {
    }

    @Override
    public void setColorFilter(android.graphics.ColorFilter colorFilter) {
    }

    @Override
    public int getOpacity() {
        return -3;
    }
}
