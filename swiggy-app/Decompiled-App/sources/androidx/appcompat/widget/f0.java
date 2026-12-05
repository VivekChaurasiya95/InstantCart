package androidx.appcompat.widget;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.widget.SeekBar;

/* JADX INFO: loaded from: classes3.dex */
public final class f0 extends SeekBar {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final g0 f671a;

    /* JADX WARN: Illegal instructions before constructor call */
    public f0(Context context, AttributeSet attributeSet) {
        int i2 = androidx.appcompat.a.seekBarStyle;
        super(context, attributeSet, i2);
        s2.a(getContext(), this);
        g0 g0Var = new g0(this);
        this.f671a = g0Var;
        g0Var.c(attributeSet, i2);
    }

    @Override // android.widget.AbsSeekBar, android.widget.ProgressBar, android.view.View
    public final void drawableStateChanged() {
        super.drawableStateChanged();
        g0 g0Var = this.f671a;
        f0 f0Var = g0Var.f685e;
        Drawable drawable = g0Var.f686f;
        if (drawable != null && drawable.isStateful() && drawable.setState(f0Var.getDrawableState())) {
            f0Var.invalidateDrawable(drawable);
        }
    }

    @Override // android.widget.AbsSeekBar, android.widget.ProgressBar, android.view.View
    public final void jumpDrawablesToCurrentState() {
        super.jumpDrawablesToCurrentState();
        Drawable drawable = this.f671a.f686f;
        if (drawable != null) {
            drawable.jumpToCurrentState();
        }
    }

    @Override // android.widget.AbsSeekBar, android.widget.ProgressBar, android.view.View
    public final synchronized void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        this.f671a.h(canvas);
    }
}
