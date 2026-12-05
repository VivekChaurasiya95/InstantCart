package androidx.camera.core.processing;

import android.graphics.Matrix;
import android.graphics.Rect;
import android.util.Size;
import androidx.camera.core.impl.DeferrableSurface$SurfaceClosedException;
import androidx.camera.core.impl.v;
import androidx.camera.core.k1;
import androidx.camera.core.o1;
import androidx.camera.core.q1;
import androidx.camera.core.r1;
import androidx.camera.core.w;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Objects;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes3.dex */
public final class m {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f1801a;
    public final Matrix b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final boolean f1802c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Rect f1803d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final boolean f1804e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final int f1805f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final androidx.camera.core.impl.g f1806g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f1807h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f1808i;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public r1 f1810k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public l f1811l;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public boolean f1809j = false;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final HashSet f1812m = new HashSet();
    public boolean n = false;
    public final ArrayList o = new ArrayList();

    public m(int i2, int i3, androidx.camera.core.impl.g gVar, Matrix matrix, boolean z, Rect rect, int i4, int i5, boolean z2) {
        this.f1805f = i2;
        this.f1801a = i3;
        this.f1806g = gVar;
        this.b = matrix;
        this.f1802c = z;
        this.f1803d = rect;
        this.f1808i = i4;
        this.f1807h = i5;
        this.f1804e = z2;
        this.f1811l = new l(gVar.f1452a, i3);
    }

    public final void a() {
        in.swiggy.android.feature.logout.a.o(!this.n, "Edge is already closed.");
    }

    public final void b() {
        in.swiggy.android.nux.fragments.b.v();
        this.f1811l.a();
        this.n = true;
    }

    public final r1 c(v vVar, boolean z) {
        in.swiggy.android.nux.fragments.b.v();
        a();
        androidx.camera.core.impl.g gVar = this.f1806g;
        Size size = gVar.f1452a;
        w wVar = gVar.b;
        int i2 = 0;
        r1 r1Var = new r1(size, vVar, z, wVar, new g(this, i2));
        try {
            o1 o1Var = r1Var.f1869k;
            l lVar = this.f1811l;
            Objects.requireNonNull(lVar);
            if (lVar.g(o1Var, new h(lVar, i2))) {
                androidx.camera.core.impl.utils.futures.k.d(lVar.f1465e).addListener(new i(o1Var, 0), in.swiggy.android.dodineoutwidgets.di.a.m());
            }
            this.f1810k = r1Var;
            e();
            return r1Var;
        } catch (DeferrableSurface$SurfaceClosedException e2) {
            throw new AssertionError("Surface is somehow already closed", e2);
        } catch (RuntimeException e3) {
            r1Var.c();
            throw e3;
        }
    }

    public final void d() {
        boolean z;
        in.swiggy.android.nux.fragments.b.v();
        a();
        l lVar = this.f1811l;
        lVar.getClass();
        in.swiggy.android.nux.fragments.b.v();
        if (lVar.q == null) {
            synchronized (lVar.f1462a) {
                z = lVar.f1463c;
            }
            if (!z) {
                return;
            }
        }
        this.f1809j = false;
        this.f1811l.a();
        this.f1811l = new l(this.f1806g.f1452a, this.f1801a);
        Iterator it = this.f1812m.iterator();
        while (it.hasNext()) {
            ((Runnable) it.next()).run();
        }
    }

    public final void e() {
        q1 q1Var;
        Executor executor;
        in.swiggy.android.nux.fragments.b.v();
        androidx.camera.core.k kVar = new androidx.camera.core.k(this.f1803d, this.f1808i, this.f1807h, this.f1802c, this.b, this.f1804e);
        r1 r1Var = this.f1810k;
        if (r1Var != null) {
            synchronized (r1Var.f1860a) {
                r1Var.f1870l = kVar;
                q1Var = r1Var.f1871m;
                executor = r1Var.n;
            }
            if (q1Var != null && executor != null) {
                executor.execute(new k1(q1Var, kVar, 0));
            }
        }
        Iterator it = this.o.iterator();
        while (it.hasNext()) {
            ((androidx.core.util.a) it.next()).accept(kVar);
        }
    }
}
