package androidx.appcompat.widget;

import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;

/* JADX INFO: loaded from: classes3.dex */
public final class g0 extends c0 {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final f0 f685e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public Drawable f686f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public ColorStateList f687g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public PorterDuff.Mode f688h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public boolean f689i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public boolean f690j;

    public g0(f0 f0Var) {
        super(f0Var);
        this.f687g = null;
        this.f688h = null;
        this.f689i = false;
        this.f690j = false;
        this.f685e = f0Var;
    }

    @Override // androidx.appcompat.widget.c0
    public final void c(AttributeSet attributeSet, int i2) {
        super.c(attributeSet, i2);
        f0 f0Var = this.f685e;
        androidx.work.impl.model.z zVarJ = androidx.work.impl.model.z.J(f0Var.getContext(), attributeSet, androidx.appcompat.j.AppCompatSeekBar, i2);
        TypedArray typedArray = (TypedArray) zVarJ.f12685c;
        androidx.core.view.x0.n(f0Var, f0Var.getContext(), androidx.appcompat.j.AppCompatSeekBar, attributeSet, (TypedArray) zVarJ.f12685c, i2);
        Drawable drawableU = zVarJ.u(androidx.appcompat.j.AppCompatSeekBar_android_thumb);
        if (drawableU != null) {
            f0Var.setThumb(drawableU);
        }
        Drawable drawableT = zVarJ.t(androidx.appcompat.j.AppCompatSeekBar_tickMark);
        Drawable drawable = this.f686f;
        if (drawable != null) {
            drawable.setCallback(null);
        }
        this.f686f = drawableT;
        if (drawableT != null) {
            drawableT.setCallback(f0Var);
            drawableT.setLayoutDirection(f0Var.getLayoutDirection());
            if (drawableT.isStateful()) {
                drawableT.setState(f0Var.getDrawableState());
            }
            g();
        }
        f0Var.invalidate();
        if (typedArray.hasValue(androidx.appcompat.j.AppCompatSeekBar_tickMarkTintMode)) {
            this.f688h = l1.c(typedArray.getInt(androidx.appcompat.j.AppCompatSeekBar_tickMarkTintMode, -1), this.f688h);
            this.f690j = true;
        }
        if (typedArray.hasValue(androidx.appcompat.j.AppCompatSeekBar_tickMarkTint)) {
            this.f687g = zVarJ.o(androidx.appcompat.j.AppCompatSeekBar_tickMarkTint);
            this.f689i = true;
        }
        zVarJ.K();
        g();
    }

    public final void g() {
        Drawable drawable = this.f686f;
        if (drawable != null) {
            if (this.f689i || this.f690j) {
                Drawable drawableMutate = drawable.mutate();
                this.f686f = drawableMutate;
                if (this.f689i) {
                    drawableMutate.setTintList(this.f687g);
                }
                if (this.f690j) {
                    this.f686f.setTintMode(this.f688h);
                }
                if (this.f686f.isStateful()) {
                    this.f686f.setState(this.f685e.getDrawableState());
                }
            }
        }
    }

    public final void h(Canvas canvas) {
        if (this.f686f != null) {
            f0 f0Var = this.f685e;
            int max = f0Var.getMax();
            if (max > 1) {
                int intrinsicWidth = this.f686f.getIntrinsicWidth();
                int intrinsicHeight = this.f686f.getIntrinsicHeight();
                int i2 = intrinsicWidth >= 0 ? intrinsicWidth / 2 : 1;
                int i3 = intrinsicHeight >= 0 ? intrinsicHeight / 2 : 1;
                this.f686f.setBounds(-i2, -i3, i2, i3);
                float width = ((f0Var.getWidth() - f0Var.getPaddingLeft()) - f0Var.getPaddingRight()) / max;
                int iSave = canvas.save();
                canvas.translate(f0Var.getPaddingLeft(), f0Var.getHeight() / 2);
                for (int i4 = 0; i4 <= max; i4++) {
                    this.f686f.draw(canvas);
                    canvas.translate(width, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
                }
                canvas.restoreToCount(iSave);
            }
        }
    }
}
