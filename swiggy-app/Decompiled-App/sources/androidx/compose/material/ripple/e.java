package androidx.compose.material.ripple;

import android.R;
import android.content.res.ColorStateList;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.view.View;
import android.view.animation.AnimationUtils;
import androidx.activity.o;
import androidx.compose.foundation.interaction.n;
import androidx.compose.ui.graphics.a0;
import androidx.compose.ui.graphics.i0;

/* JADX INFO: loaded from: classes3.dex */
public final class e extends View {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final int[] f5952f = {R.attr.state_pressed, R.attr.state_enabled};

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final int[] f5953g = new int[0];

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public h f5954a;
    public Boolean b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Long f5955c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public o f5956d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public androidx.activity.e f5957e;

    private final void setRippleState(boolean z) {
        long jCurrentAnimationTimeMillis = AnimationUtils.currentAnimationTimeMillis();
        Runnable runnable = this.f5956d;
        if (runnable != null) {
            removeCallbacks(runnable);
            runnable.run();
        }
        Long l2 = this.f5955c;
        long jLongValue = jCurrentAnimationTimeMillis - (l2 != null ? l2.longValue() : 0L);
        if (z || jLongValue >= 5) {
            int[] iArr = z ? f5952f : f5953g;
            h hVar = this.f5954a;
            if (hVar != null) {
                hVar.setState(iArr);
            }
        } else {
            o oVar = new o(this, 19);
            this.f5956d = oVar;
            postDelayed(oVar, 50L);
        }
        this.f5955c = Long.valueOf(jCurrentAnimationTimeMillis);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void setRippleState$lambda$2(e eVar) {
        h hVar = eVar.f5954a;
        if (hVar != null) {
            hVar.setState(f5953g);
        }
        eVar.f5956d = null;
    }

    public final void b(n nVar, boolean z, long j2, int i2, long j3, float f2, androidx.activity.e eVar) {
        if (this.f5954a == null || !Boolean.valueOf(z).equals(this.b)) {
            h hVar = new h(z);
            setBackground(hVar);
            this.f5954a = hVar;
            this.b = Boolean.valueOf(z);
        }
        h hVar2 = this.f5954a;
        hVar2.getClass();
        this.f5957e = eVar;
        e(j2, i2, j3, f2);
        if (z) {
            hVar2.setHotspot(androidx.compose.ui.geometry.b.d(nVar.f3510a), androidx.compose.ui.geometry.b.e(nVar.f3510a));
        } else {
            hVar2.setHotspot(hVar2.getBounds().centerX(), hVar2.getBounds().centerY());
        }
        setRippleState(true);
    }

    public final void c() {
        this.f5957e = null;
        o oVar = this.f5956d;
        if (oVar != null) {
            removeCallbacks(oVar);
            o oVar2 = this.f5956d;
            oVar2.getClass();
            oVar2.run();
        } else {
            h hVar = this.f5954a;
            if (hVar != null) {
                hVar.setState(f5953g);
            }
        }
        h hVar2 = this.f5954a;
        if (hVar2 == null) {
            return;
        }
        hVar2.setVisible(false, false);
        unscheduleDrawable(hVar2);
    }

    public final void d() {
        setRippleState(false);
    }

    @Override // android.view.View
    public final void draw(Canvas canvas) {
        if (isAttachedToWindow()) {
            super.draw(canvas);
        } else {
            c();
        }
    }

    public final void e(long j2, int i2, long j3, float f2) {
        h hVar = this.f5954a;
        if (hVar == null) {
            return;
        }
        Integer num = hVar.f5961c;
        if (num == null || num.intValue() != i2) {
            hVar.f5961c = Integer.valueOf(i2);
            hVar.setRadius(i2);
        }
        if (Build.VERSION.SDK_INT < 28) {
            f2 *= 2.0f;
        }
        if (f2 > 1.0f) {
            f2 = 1.0f;
        }
        long jC = a0.c(f2, j3, 14);
        a0 a0Var = hVar.b;
        if (!(a0Var == null ? false : a0.d(a0Var.f7017a, jC))) {
            hVar.b = new a0(jC);
            hVar.setColor(ColorStateList.valueOf(i0.o(jC)));
        }
        Rect rect = new Rect(0, 0, kotlin.math.c.b(androidx.compose.ui.geometry.e.d(j2)), kotlin.math.c.b(androidx.compose.ui.geometry.e.b(j2)));
        setLeft(rect.left);
        setTop(rect.top);
        setRight(rect.right);
        setBottom(rect.bottom);
        hVar.setBounds(rect);
    }

    @Override // android.view.View, android.graphics.drawable.Drawable.Callback
    public final void invalidateDrawable(Drawable drawable) throws Throwable {
        androidx.activity.e eVar = this.f5957e;
        if (eVar != null) {
            eVar.invoke();
        }
    }

    @Override // android.view.View
    public final void onLayout(boolean z, int i2, int i3, int i4, int i5) {
    }

    @Override // android.view.View
    public final void onMeasure(int i2, int i3) {
        setMeasuredDimension(0, 0);
    }

    @Override // android.view.View
    public final void refreshDrawableState() {
    }
}
