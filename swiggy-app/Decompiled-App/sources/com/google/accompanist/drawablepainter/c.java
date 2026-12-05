package com.google.accompanist.drawablepainter;

import android.graphics.Canvas;
import android.graphics.drawable.Animatable;
import android.graphics.drawable.AnimatedImageDrawable;
import android.graphics.drawable.Drawable;
import android.os.Build;
import androidx.compose.runtime.f2;
import androidx.compose.runtime.h1;
import androidx.compose.runtime.t;
import androidx.compose.runtime.w2;
import androidx.compose.ui.geometry.e;
import androidx.compose.ui.graphics.b0;
import androidx.compose.ui.graphics.y;
import androidx.compose.ui.unit.LayoutDirection;
import androidx.work.impl.model.p;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.ranges.r;

/* JADX INFO: loaded from: classes3.dex */
public final class c extends androidx.compose.ui.graphics.painter.c implements f2 {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final Drawable f16526f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final h1 f16527g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final h1 f16528h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final Lazy f16529i;

    public c(Drawable drawable) {
        drawable.getClass();
        this.f16526f = drawable;
        int i2 = 0;
        this.f16527g = t.p(0);
        Lazy lazy = d.f16530a;
        this.f16528h = t.p(new e((drawable.getIntrinsicWidth() < 0 || drawable.getIntrinsicHeight() < 0) ? 9205357640488583168L : com.bumptech.glide.e.d(drawable.getIntrinsicWidth(), drawable.getIntrinsicHeight())));
        this.f16529i = LazyKt.lazy(new a(this, i2));
        if (drawable.getIntrinsicWidth() < 0 || drawable.getIntrinsicHeight() < 0) {
            return;
        }
        drawable.setBounds(0, 0, drawable.getIntrinsicWidth(), drawable.getIntrinsicHeight());
    }

    @Override // androidx.compose.ui.graphics.painter.c
    public final boolean a(float f2) {
        this.f16526f.setAlpha(r.d(kotlin.math.c.b(f2 * 255.0f), 0, 255));
        return true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // androidx.compose.runtime.f2
    public final void b() {
        Drawable.Callback callback = (Drawable.Callback) this.f16529i.getF87262a();
        Drawable drawable = this.f16526f;
        drawable.setCallback(callback);
        drawable.setVisible(true, true);
        if (drawable instanceof Animatable) {
            ((Animatable) drawable).start();
        }
    }

    @Override // androidx.compose.ui.graphics.painter.c
    public final boolean c(b0 b0Var) {
        this.f16526f.setColorFilter(b0Var != null ? b0Var.f7022a : null);
        return true;
    }

    @Override // androidx.compose.ui.graphics.painter.c
    public final void d(LayoutDirection layoutDirection) {
        layoutDirection.getClass();
        int i2 = b.f16525a[layoutDirection.ordinal()];
        int i3 = 1;
        if (i2 == 1) {
            i3 = 0;
        } else if (i2 != 2) {
            p.j();
            return;
        }
        this.f16526f.setLayoutDirection(i3);
    }

    @Override // androidx.compose.runtime.f2
    public final void f() {
        g();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // androidx.compose.runtime.f2
    public final void g() {
        Drawable drawable = this.f16526f;
        if (drawable instanceof Animatable) {
            ((Animatable) drawable).stop();
        }
        drawable.setVisible(false, false);
        drawable.setCallback(null);
    }

    @Override // androidx.compose.ui.graphics.painter.c
    public final long i() {
        return ((e) ((w2) this.f16528h).getValue()).f7003a;
    }

    @Override // androidx.compose.ui.graphics.painter.c
    public final void j(androidx.compose.ui.graphics.drawscope.d dVar) {
        dVar.getClass();
        y yVarK = dVar.x0().k();
        ((Number) ((w2) this.f16527g).getValue()).intValue();
        try {
            yVarK.save();
            int i2 = Build.VERSION.SDK_INT;
            Drawable drawable = this.f16526f;
            if (i2 < 28 || i2 >= 31 || !(drawable instanceof AnimatedImageDrawable)) {
                drawable.setBounds(0, 0, kotlin.math.c.b(e.d(dVar.h())), kotlin.math.c.b(e.b(dVar.h())));
            } else {
                yVarK.c(e.d(dVar.h()) / e.d(i()), e.b(dVar.h()) / e.b(i()));
            }
            Canvas canvas = androidx.compose.ui.graphics.d.f7078a;
            drawable.draw(((androidx.compose.ui.graphics.c) yVarK).f7024a);
        } finally {
            yVarK.a();
        }
    }
}
