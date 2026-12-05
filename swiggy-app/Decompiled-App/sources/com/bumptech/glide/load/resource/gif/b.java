package com.bumptech.glide.load.resource.gif;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.drawable.Animatable;
import android.graphics.drawable.Drawable;
import android.view.Gravity;

/* JADX INFO: loaded from: classes.dex */
public final class b extends Drawable implements Animatable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final androidx.vectordrawable.graphics.drawable.e f15461a;
    public boolean b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f15462c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public boolean f15463d;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f15465f;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public boolean f15467h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public Paint f15468i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public Rect f15469j;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f15464e = true;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final int f15466g = -1;

    public b(androidx.vectordrawable.graphics.drawable.e eVar) {
        this.f15461a = eVar;
    }

    public final void a() {
        com.bumptech.glide.e.f(!this.f15463d, "You cannot start a recycled Drawable. Ensure thatyou clear any references to the Drawable when clearing the corresponding request.");
        androidx.vectordrawable.graphics.drawable.e eVar = this.f15461a;
        if (((e) eVar.b).d() == 1) {
            invalidateSelf();
        } else {
            if (this.b) {
                return;
            }
            this.b = true;
            ((e) eVar.b).j(this);
            invalidateSelf();
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final void draw(Canvas canvas) {
        if (this.f15463d) {
            return;
        }
        if (this.f15467h) {
            int intrinsicWidth = getIntrinsicWidth();
            int intrinsicHeight = getIntrinsicHeight();
            Rect bounds = getBounds();
            if (this.f15469j == null) {
                this.f15469j = new Rect();
            }
            Gravity.apply(119, intrinsicWidth, intrinsicHeight, bounds, this.f15469j);
            this.f15467h = false;
        }
        Bitmap bitmapB = ((e) this.f15461a.b).b();
        if (this.f15469j == null) {
            this.f15469j = new Rect();
        }
        Rect rect = this.f15469j;
        if (this.f15468i == null) {
            this.f15468i = new Paint(2);
        }
        canvas.drawBitmap(bitmapB, (Rect) null, rect, this.f15468i);
    }

    @Override // android.graphics.drawable.Drawable
    public final Drawable.ConstantState getConstantState() {
        return this.f15461a;
    }

    @Override // android.graphics.drawable.Drawable
    public final int getIntrinsicHeight() {
        return ((e) this.f15461a.b).e();
    }

    @Override // android.graphics.drawable.Drawable
    public final int getIntrinsicWidth() {
        return ((e) this.f15461a.b).f();
    }

    @Override // android.graphics.drawable.Drawable
    public final int getOpacity() {
        return -2;
    }

    @Override // android.graphics.drawable.Animatable
    public final boolean isRunning() {
        return this.b;
    }

    @Override // android.graphics.drawable.Drawable
    public final void onBoundsChange(Rect rect) {
        super.onBoundsChange(rect);
        this.f15467h = true;
    }

    @Override // android.graphics.drawable.Drawable
    public final void setAlpha(int i2) {
        if (this.f15468i == null) {
            this.f15468i = new Paint(2);
        }
        this.f15468i.setAlpha(i2);
    }

    @Override // android.graphics.drawable.Drawable
    public final void setColorFilter(ColorFilter colorFilter) {
        if (this.f15468i == null) {
            this.f15468i = new Paint(2);
        }
        this.f15468i.setColorFilter(colorFilter);
    }

    @Override // android.graphics.drawable.Drawable
    public final boolean setVisible(boolean z, boolean z2) {
        com.bumptech.glide.e.f(!this.f15463d, "Cannot change the visibility of a recycled resource. Ensure that you unset the Drawable from your View before changing the View's visibility.");
        this.f15464e = z;
        if (!z) {
            this.b = false;
            ((e) this.f15461a.b).k(this);
        } else if (this.f15462c) {
            a();
        }
        return super.setVisible(z, z2);
    }

    @Override // android.graphics.drawable.Animatable
    public final void start() {
        this.f15462c = true;
        this.f15465f = 0;
        if (this.f15464e) {
            a();
        }
    }

    @Override // android.graphics.drawable.Animatable
    public final void stop() {
        this.f15462c = false;
        this.b = false;
        ((e) this.f15461a.b).k(this);
    }
}
