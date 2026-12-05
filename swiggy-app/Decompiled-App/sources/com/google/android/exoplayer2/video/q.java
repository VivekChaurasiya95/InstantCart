package com.google.android.exoplayer2.video;

import android.content.Context;
import android.hardware.display.DisplayManager;
import android.view.Surface;
import android.view.WindowManager;
import com.google.android.exoplayer2.util.x;

/* JADX INFO: loaded from: classes3.dex */
public final class q {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final e f19825a;
    public final n b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final p f19826c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public boolean f19827d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public Surface f19828e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public float f19829f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public float f19830g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public float f19831h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public float f19832i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public int f19833j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public long f19834k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public long f19835l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public long f19836m;
    public long n;
    public long o;
    public long p;
    public long q;

    /* JADX WARN: Code duplicated, block: B:14:0x0050  */
    public q(Context context) {
        n oVar;
        DisplayManager displayManager;
        e eVar = new e();
        eVar.f19803a = new d();
        eVar.b = new d();
        eVar.f19805d = -9223372036854775807L;
        this.f19825a = eVar;
        if (context != null) {
            Context applicationContext = context.getApplicationContext();
            oVar = (x.f19759a < 17 || (displayManager = (DisplayManager) applicationContext.getSystemService("display")) == null) ? null : new o(displayManager);
            if (oVar == null) {
                WindowManager windowManager = (WindowManager) applicationContext.getSystemService("window");
                if (windowManager != null) {
                    oVar = new com.google.android.exoplayer2.text.cea.i(windowManager, 2);
                } else {
                    oVar = null;
                }
            }
        } else {
            oVar = null;
        }
        this.b = oVar;
        this.f19826c = oVar != null ? p.f19821e : null;
        this.f19834k = -9223372036854775807L;
        this.f19835l = -9223372036854775807L;
        this.f19829f = -1.0f;
        this.f19832i = 1.0f;
        this.f19833j = 0;
    }

    public final void a() {
        Surface surface;
        if (x.f19759a < 30 || (surface = this.f19828e) == null || this.f19833j == Integer.MIN_VALUE || this.f19831h == in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO) {
            return;
        }
        this.f19831h = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
        m.a(surface, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
    }

    /* JADX WARN: Code duplicated, block: B:34:0x0071  */
    public final void b() {
        float f2;
        float f3;
        if (x.f19759a < 30 || this.f19828e == null) {
            return;
        }
        e eVar = this.f19825a;
        if (!eVar.f19803a.a()) {
            f2 = this.f19829f;
        } else if (eVar.f19803a.a()) {
            d dVar = eVar.f19803a;
            long j2 = dVar.f19799e;
            f2 = (float) (1.0E9d / (j2 != 0 ? dVar.f19800f / j2 : 0L));
        } else {
            f2 = -1.0f;
        }
        float f4 = this.f19830g;
        if (f2 == f4) {
            return;
        }
        if (f2 != -1.0f && f4 != -1.0f) {
            if (eVar.f19803a.a()) {
                if ((eVar.f19803a.a() ? eVar.f19803a.f19800f : -9223372036854775807L) >= 5000000000L) {
                    f3 = 0.02f;
                } else {
                    f3 = 1.0f;
                }
            } else {
                f3 = 1.0f;
            }
            if (Math.abs(f2 - this.f19830g) < f3) {
                return;
            }
        } else if (f2 == -1.0f && eVar.f19806e < 30) {
            return;
        }
        this.f19830g = f2;
        c(false);
    }

    /* JADX WARN: Code duplicated, block: B:14:0x0021  */
    public final void c(boolean z) {
        Surface surface;
        float f2;
        if (x.f19759a < 30 || (surface = this.f19828e) == null || this.f19833j == Integer.MIN_VALUE) {
            return;
        }
        if (this.f19827d) {
            float f3 = this.f19830g;
            if (f3 != -1.0f) {
                f2 = f3 * this.f19832i;
            } else {
                f2 = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
            }
        } else {
            f2 = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
        }
        if (z || this.f19831h != f2) {
            this.f19831h = f2;
            m.a(surface, f2);
        }
    }
}
