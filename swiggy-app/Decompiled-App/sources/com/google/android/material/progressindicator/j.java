package com.google.android.material.progressindicator;

import android.content.ContentResolver;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.provider.Settings;
import kotlin.jvm.internal.u;

/* JADX INFO: loaded from: classes4.dex */
public final class j extends l {
    public static final i q = new i(0);

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final e f22244l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final androidx.dynamicanimation.animation.i f22245m;
    public final androidx.dynamicanimation.animation.h n;
    public float o;
    public boolean p;

    public j(Context context, h hVar, e eVar) {
        super(context, hVar);
        this.p = false;
        this.f22244l = eVar;
        eVar.b = this;
        androidx.dynamicanimation.animation.i iVar = new androidx.dynamicanimation.animation.i();
        this.f22245m = iVar;
        iVar.a(1.0f);
        iVar.c(50.0f);
        androidx.dynamicanimation.animation.h hVar2 = new androidx.dynamicanimation.animation.h(this, q);
        this.n = hVar2;
        hVar2.f10512l = iVar;
        if (this.f22254h != 1.0f) {
            this.f22254h = 1.0f;
            invalidateSelf();
        }
    }

    @Override // com.google.android.material.progressindicator.l
    public final boolean d(boolean z, boolean z2, boolean z3) {
        boolean zD = super.d(z, z2, z3);
        a aVar = this.f22249c;
        ContentResolver contentResolver = this.f22248a.getContentResolver();
        aVar.getClass();
        float f2 = Settings.Global.getFloat(contentResolver, "animator_duration_scale", 1.0f);
        if (f2 == in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO) {
            this.p = true;
            return zD;
        }
        this.p = false;
        this.f22245m.c(50.0f / f2);
        return zD;
    }

    @Override // android.graphics.drawable.Drawable
    public final void draw(Canvas canvas) {
        Rect rect = new Rect();
        if (!getBounds().isEmpty() && isVisible() && canvas.getClipBounds(rect)) {
            canvas.save();
            float fB = b();
            e eVar = this.f22244l;
            eVar.a(canvas, fB);
            Paint paint = this.f22255i;
            eVar.d(canvas, paint);
            int iU = u.u(this.b.f22237c[0], this.f22256j);
            this.f22244l.c(canvas, paint, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, this.o, iU);
            canvas.restore();
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final int getIntrinsicHeight() {
        return this.f22244l.e();
    }

    @Override // android.graphics.drawable.Drawable
    public final int getIntrinsicWidth() {
        return this.f22244l.e();
    }

    @Override // android.graphics.drawable.Drawable
    public final void jumpToCurrentState() {
        this.n.c();
        this.o = getLevel() / 10000.0f;
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public final boolean onLevelChange(int i2) {
        boolean z = this.p;
        androidx.dynamicanimation.animation.h hVar = this.n;
        if (!z) {
            hVar.g(this.o * 10000.0f);
            hVar.b(i2);
            return true;
        }
        hVar.c();
        this.o = i2 / 10000.0f;
        invalidateSelf();
        return true;
    }
}
