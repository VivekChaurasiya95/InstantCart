package androidx.compose.ui.graphics;

import androidx.compose.ui.unit.LayoutDirection;
import com.google.mlkit.vision.barcode.common.Barcode;
import com.newrelic.agent.android.logging.MessageValidator;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
public final class w0 implements androidx.compose.ui.unit.d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f7431a;
    public float b = 1.0f;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public float f7432c = 1.0f;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public float f7433d = 1.0f;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public float f7434e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public float f7435f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public float f7436g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public long f7437h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public long f7438i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public float f7439j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public float f7440k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public float f7441l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public float f7442m;
    public long n;
    public z0 o;
    public boolean p;
    public int q;
    public long r;
    public androidx.compose.ui.unit.d s;
    public LayoutDirection t;
    public v u;
    public b0 v;
    public int w;
    public i0 x;

    public w0() {
        long j2 = j0.f7122a;
        this.f7437h = j2;
        this.f7438i = j2;
        this.f7442m = 8.0f;
        this.n = f1.b;
        this.o = i0.b;
        this.q = 0;
        this.r = 9205357640488583168L;
        this.s = com.bumptech.glide.d.a();
        this.t = LayoutDirection.Ltr;
        this.w = 3;
    }

    public final void C(long j2) {
        if (a0.d(this.f7438i, j2)) {
            return;
        }
        this.f7431a |= 128;
        this.f7438i = j2;
    }

    public final void D(long j2) {
        if (f1.a(this.n, j2)) {
            return;
        }
        this.f7431a |= 4096;
        this.n = j2;
    }

    public final void F(float f2) {
        if (this.f7434e == f2) {
            return;
        }
        this.f7431a |= 8;
        this.f7434e = f2;
    }

    public final void G(float f2) {
        if (this.f7435f == f2) {
            return;
        }
        this.f7431a |= 16;
        this.f7435f = f2;
    }

    public final void a() {
        o(1.0f);
        t(1.0f);
        b(1.0f);
        F(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
        G(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
        x(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
        long j2 = j0.f7122a;
        c(j2);
        C(j2);
        i(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
        k(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
        m(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
        if (this.f7442m != 8.0f) {
            this.f7431a |= Barcode.FORMAT_PDF417;
            this.f7442m = 8.0f;
        }
        D(f1.b);
        y(i0.b);
        d(false);
        g(null);
        e(null);
        if (this.w != 3) {
            this.f7431a |= 524288;
            this.w = 3;
        }
        f(0);
        this.r = 9205357640488583168L;
        this.x = null;
        this.f7431a = 0;
    }

    public final void b(float f2) {
        if (this.f7433d == f2) {
            return;
        }
        this.f7431a |= 4;
        this.f7433d = f2;
    }

    public final void c(long j2) {
        if (a0.d(this.f7437h, j2)) {
            return;
        }
        this.f7431a |= 64;
        this.f7437h = j2;
    }

    public final void d(boolean z) {
        if (this.p != z) {
            this.f7431a |= 16384;
            this.p = z;
        }
    }

    public final void e(b0 b0Var) {
        if (Intrinsics.e(this.v, b0Var)) {
            return;
        }
        this.f7431a |= 262144;
        this.v = b0Var;
    }

    public final void f(int i2) {
        if (this.q == i2) {
            return;
        }
        this.f7431a |= MessageValidator.MAX_MESSAGE_LEN;
        this.q = i2;
    }

    public final void g(v vVar) {
        if (Intrinsics.e(this.u, vVar)) {
            return;
        }
        this.f7431a |= 131072;
        this.u = vVar;
    }

    public final void i(float f2) {
        if (this.f7439j == f2) {
            return;
        }
        this.f7431a |= 256;
        this.f7439j = f2;
    }

    public final void k(float f2) {
        if (this.f7440k == f2) {
            return;
        }
        this.f7431a |= 512;
        this.f7440k = f2;
    }

    @Override // androidx.compose.ui.unit.d
    public final float l0() {
        return this.s.l0();
    }

    public final void m(float f2) {
        if (this.f7441l == f2) {
            return;
        }
        this.f7431a |= 1024;
        this.f7441l = f2;
    }

    public final void o(float f2) {
        if (this.b == f2) {
            return;
        }
        this.f7431a |= 1;
        this.b = f2;
    }

    @Override // androidx.compose.ui.unit.d
    public final float s0() {
        return this.s.s0();
    }

    public final void t(float f2) {
        if (this.f7432c == f2) {
            return;
        }
        this.f7431a |= 2;
        this.f7432c = f2;
    }

    public final void x(float f2) {
        if (this.f7436g == f2) {
            return;
        }
        this.f7431a |= 32;
        this.f7436g = f2;
    }

    public final void y(z0 z0Var) {
        if (Intrinsics.e(this.o, z0Var)) {
            return;
        }
        this.f7431a |= 8192;
        this.o = z0Var;
    }
}
