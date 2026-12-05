package androidx.compose.ui.layout;

import android.graphics.Rect;
import android.os.Build;
import android.view.View;
import androidx.compose.runtime.s2;
import androidx.compose.runtime.snapshots.SnapshotStateList;
import androidx.compose.runtime.w2;
import androidx.core.view.k2;
import com.newrelic.agent.android.util.SafeJsonPrimitive;
import java.util.Collections;
import java.util.List;
import java.util.WeakHashMap;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
public final class v extends androidx.core.view.j1 implements Runnable, androidx.core.view.x, View.OnAttachStateChangeListener {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f7722c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f7723d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public k2 f7724e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final androidx.collection.p0 f7725f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final androidx.compose.runtime.g1 f7726g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final androidx.collection.l0 f7727h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final SnapshotStateList f7728i;

    public v() {
        super(1, 0);
        androidx.collection.p0 p0Var = new androidx.collection.p0(9);
        g2.f7638a.getClass();
        p0Var.m(f2.b, new j2("caption bar"));
        p0Var.m(f2.f7630c, new j2("display cutout"));
        p0Var.m(f2.f7631d, new j2("ime"));
        p0Var.m(f2.f7632e, new j2("mandatory system gestures"));
        p0Var.m(f2.f7633f, new j2("navigation bars"));
        p0Var.m(f2.f7634g, new j2("status bars"));
        p0Var.m(f2.f7635h, new j2("system gestures"));
        p0Var.m(f2.f7636i, new j2("tappable element"));
        p0Var.m(f2.f7637j, new j2("waterfall"));
        this.f7725f = p0Var;
        this.f7726g = androidx.compose.runtime.j.p(0);
        this.f7727h = new androidx.collection.l0(4);
        this.f7728i = new SnapshotStateList();
    }

    @Override // androidx.core.view.j1
    public final void e(androidx.core.view.s1 s1Var) {
        boolean z = false;
        this.f7722c = false;
        int iD = s1Var.f9993a.d();
        this.f7723d &= ~iD;
        this.f7724e = null;
        g2 g2Var = (g2) i2.f7648a.b(iD);
        if (g2Var != null) {
            Object objG = this.f7725f.g(g2Var);
            objG.getClass();
            j2 j2Var = (j2) objG;
            j2Var.f7650c.j(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
            j2Var.f7652e.j(1.0f);
            j2Var.f7651d.j(0L);
            j2Var.f7650c.j(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
            ((w2) j2Var.b).setValue(Boolean.FALSE);
            j2Var.f7657j = -1L;
            j2Var.f7658k = -1L;
            s2 s2Var = (s2) this.f7726g;
            s2Var.j(s2Var.i() + 1);
            synchronized (androidx.compose.runtime.snapshots.m.f6749c) {
                androidx.collection.q0 q0Var = androidx.compose.runtime.snapshots.m.f6756j.f6699h;
                if (q0Var != null && q0Var.h()) {
                    z = true;
                }
            }
            if (z) {
                androidx.compose.runtime.snapshots.m.a();
            }
        }
    }

    @Override // androidx.core.view.j1
    public final void f(androidx.core.view.s1 s1Var) {
        this.f7722c = true;
    }

    @Override // androidx.core.view.j1
    public final k2 g(k2 k2Var, List list) {
        int size = list.size();
        for (int i2 = 0; i2 < size; i2++) {
            androidx.core.view.s1 s1Var = (androidx.core.view.s1) list.get(i2);
            g2 g2Var = (g2) i2.f7648a.b(s1Var.f9993a.d());
            if (g2Var != null) {
                Object objG = this.f7725f.g(g2Var);
                objG.getClass();
                j2 j2Var = (j2) objG;
                if (((Boolean) ((w2) j2Var.b).getValue()).booleanValue()) {
                    androidx.core.view.r1 r1Var = s1Var.f9993a;
                    j2Var.f7650c.j(r1Var.c());
                    j2Var.f7652e.j(r1Var.a());
                    j2Var.f7651d.j(r1Var.b());
                }
            }
        }
        k(k2Var);
        return k2Var;
    }

    @Override // androidx.core.view.x
    public final k2 h(View view, k2 k2Var) {
        if (this.f7722c) {
            this.f7724e = k2Var;
            if (Build.VERSION.SDK_INT == 30) {
                view.post(this);
                return k2Var;
            }
        } else if (this.f7723d == 0) {
            k(k2Var);
        }
        return k2Var;
    }

    @Override // androidx.core.view.j1
    public final androidx.compose.foundation.text.input.internal.n i(androidx.core.view.s1 s1Var, androidx.compose.foundation.text.input.internal.n nVar) {
        k2 k2Var = this.f7724e;
        boolean z = false;
        this.f7722c = false;
        this.f7724e = null;
        if (s1Var.f9993a.b() > 0 && k2Var != null) {
            int iD = s1Var.f9993a.d();
            this.f7723d |= iD;
            g2 g2Var = (g2) i2.f7648a.b(iD);
            if (g2Var != null) {
                Object objG = this.f7725f.g(g2Var);
                objG.getClass();
                j2 j2Var = (j2) objG;
                androidx.core.graphics.c cVarG = k2Var.f9964a.g(iD);
                long j2 = (((long) cVarG.f9751a) << 48) | (((long) cVarG.b) << 32) | (((long) cVarG.f9752c) << 16) | ((long) cVarG.f9753d);
                long j3 = j2Var.f7655h;
                if (!in.swiggy.android.network.interceptors.v.j(j2, j3)) {
                    j2Var.f7657j = j3;
                    j2Var.f7658k = j2;
                    ((w2) j2Var.b).setValue(Boolean.TRUE);
                    androidx.core.view.r1 r1Var = s1Var.f9993a;
                    j2Var.f7650c.j(r1Var.c());
                    j2Var.f7652e.j(r1Var.a());
                    j2Var.f7651d.j(r1Var.b());
                    s2 s2Var = (s2) this.f7726g;
                    s2Var.j(s2Var.i() + 1);
                    synchronized (androidx.compose.runtime.snapshots.m.f6749c) {
                        androidx.collection.q0 q0Var = androidx.compose.runtime.snapshots.m.f6756j.f6699h;
                        if (q0Var != null && q0Var.h()) {
                            z = true;
                        }
                    }
                    if (z) {
                        androidx.compose.runtime.snapshots.m.a();
                        return nVar;
                    }
                }
            }
        }
        return nVar;
    }

    public final void k(k2 k2Var) {
        char c2;
        char c3;
        boolean z;
        char c4;
        boolean z2;
        boolean z3;
        long j2;
        boolean z4;
        boolean z5;
        long[] jArr;
        int[] iArr;
        Object[] objArr;
        Object[] objArr2;
        int i2;
        androidx.collection.b0 b0Var = i2.f7648a;
        int[] iArr2 = b0Var.b;
        Object[] objArr3 = b0Var.f2179c;
        long[] jArr2 = b0Var.f2178a;
        int length = jArr2.length - 2;
        if (length >= 0) {
            int i3 = 0;
            z2 = false;
            z3 = false;
            c2 = 16;
            c3 = SafeJsonPrimitive.NULL_CHAR;
            while (true) {
                long j3 = jArr2[i3];
                z = true;
                if ((((~j3) << 7) & j3 & (-9187201950435737472L)) != -9187201950435737472L) {
                    int i4 = 8;
                    int i5 = 8 - ((~(i3 - length)) >>> 31);
                    int i6 = 0;
                    c4 = '0';
                    while (i6 < i5) {
                        if ((j3 & 255) < 128) {
                            int i7 = (i3 << 3) + i6;
                            int i8 = iArr2[i7];
                            g2 g2Var = (g2) objArr3[i7];
                            androidx.core.graphics.c cVarG = k2Var.f9964a.g(i8);
                            long j4 = (((long) cVarG.f9751a) << 48) | (((long) cVarG.b) << 32) | (((long) cVarG.f9752c) << 16) | ((long) cVarG.f9753d);
                            Object objG = this.f7725f.g(g2Var);
                            objG.getClass();
                            j2 j2Var = (j2) objG;
                            if (!in.swiggy.android.network.interceptors.v.j(j4, j2Var.f7655h)) {
                                j2Var.f7655h = j4;
                                z2 = true;
                                if (!in.swiggy.android.network.interceptors.v.j(j4, 0L)) {
                                    z3 = true;
                                }
                            }
                            if (i8 != 8) {
                                androidx.core.graphics.c cVarH = k2Var.f9964a.h(i8);
                                objArr2 = objArr3;
                                long j5 = (((long) cVarH.b) << 32) | (((long) cVarH.f9751a) << 48) | (((long) cVarH.f9752c) << 16) | ((long) cVarH.f9753d);
                                if (!in.swiggy.android.network.interceptors.v.j(j2Var.f7656i, j5)) {
                                    j2Var.f7656i = j5;
                                    z2 = true;
                                    if (!in.swiggy.android.network.interceptors.v.j(j5, 0L)) {
                                        z3 = true;
                                    }
                                }
                            } else {
                                objArr2 = objArr3;
                            }
                            ((w2) j2Var.f7649a).setValue(Boolean.valueOf(k2Var.f9964a.q(i8)));
                            i2 = 8;
                        } else {
                            objArr2 = objArr3;
                            i2 = i4;
                        }
                        j3 >>= i2;
                        i6++;
                        i4 = i2;
                        objArr3 = objArr2;
                        jArr2 = jArr2;
                        iArr2 = iArr2;
                    }
                    jArr = jArr2;
                    iArr = iArr2;
                    objArr = objArr3;
                    if (i5 != i4) {
                        break;
                    }
                } else {
                    jArr = jArr2;
                    iArr = iArr2;
                    objArr = objArr3;
                    c4 = '0';
                }
                if (i3 == length) {
                    break;
                }
                i3++;
                objArr3 = objArr;
                jArr2 = jArr;
                iArr2 = iArr;
            }
        } else {
            c2 = 16;
            c3 = SafeJsonPrimitive.NULL_CHAR;
            z = true;
            c4 = '0';
            z2 = false;
            z3 = false;
        }
        androidx.core.view.k kVarF = k2Var.f9964a.f();
        if (kVarF == null) {
            j2 = 0;
        } else {
            androidx.core.graphics.c cVarA = kVarF.a();
            j2 = (((long) cVarA.f9751a) << c4) | (((long) cVarA.b) << c3) | (((long) cVarA.f9752c) << c2) | ((long) cVarA.f9753d);
        }
        androidx.collection.p0 p0Var = this.f7725f;
        g2.f7638a.getClass();
        Object objG2 = p0Var.g(f2.f7637j);
        objG2.getClass();
        j2 j2Var2 = (j2) objG2;
        ((w2) j2Var2.f7649a).setValue(Boolean.valueOf(!in.swiggy.android.network.interceptors.v.j(j2, 0L)));
        if (!in.swiggy.android.network.interceptors.v.j(j2Var2.f7655h, j2)) {
            j2Var2.f7655h = j2;
            j2Var2.f7656i = j2;
            z2 = z;
            if (!in.swiggy.android.network.interceptors.v.j(j2, 0L)) {
                z3 = z2;
            }
        }
        if (kVarF == null) {
            androidx.collection.l0 l0Var = this.f7727h;
            if (l0Var.b > 0) {
                l0Var.d();
                this.f7728i.clear();
                z2 = z;
            }
        } else {
            List listD = Build.VERSION.SDK_INT >= 28 ? in.swiggy.android.utils.c0.d(kVarF.f9955a) : Collections.EMPTY_LIST;
            int size = listD.size();
            androidx.collection.l0 l0Var2 = this.f7727h;
            if (size < l0Var2.b) {
                l0Var2.l(listD.size(), this.f7727h.b);
                this.f7728i.a(listD.size(), this.f7728i.size());
                z2 = z;
            } else {
                int size2 = listD.size() - this.f7727h.b;
                int i9 = 0;
                while (i9 < size2) {
                    androidx.collection.l0 l0Var3 = this.f7727h;
                    l0Var3.a(androidx.compose.runtime.t.p(listD.get(l0Var3.b)));
                    this.f7728i.add(new u("display cutout rect " + this.f7727h.b));
                    i9++;
                    z2 = z;
                }
            }
            List list = listD;
            int size3 = list.size();
            for (int i10 = 0; i10 < size3; i10++) {
                Rect rect = (Rect) listD.get(i10);
                androidx.compose.runtime.h1 h1Var = (androidx.compose.runtime.h1) this.f7727h.f(i10);
                if (!Intrinsics.e(h1Var.getValue(), rect)) {
                    h1Var.setValue(rect);
                    z2 = z;
                }
            }
            if (!list.isEmpty()) {
                z3 = z;
            }
        }
        if ((z3 || ((s2) this.f7726g).i() != 0) && z2) {
            s2 s2Var = (s2) this.f7726g;
            s2Var.j(s2Var.i() + 1);
            synchronized (androidx.compose.runtime.snapshots.m.f6749c) {
                androidx.collection.q0 q0Var = androidx.compose.runtime.snapshots.m.f6756j.f6699h;
                z4 = (q0Var == null || q0Var.h() != (z5 = z)) ? false : z5;
            }
            if (z4) {
                androidx.compose.runtime.snapshots.m.a();
            }
        }
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewAttachedToWindow(View view) {
        Object parent = view.getParent();
        View view2 = parent instanceof View ? (View) parent : null;
        if (view2 != null) {
            view = view2;
        }
        WeakHashMap weakHashMap = androidx.core.view.x0.f10008a;
        androidx.core.view.o0.m(view, this);
        androidx.core.view.x0.q(view, this);
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewDetachedFromWindow(View view) {
        Object parent = view.getParent();
        View view2 = parent instanceof View ? (View) parent : null;
        if (view2 != null) {
            view = view2;
        }
        WeakHashMap weakHashMap = androidx.core.view.x0.f10008a;
        androidx.core.view.o0.m(view, null);
        androidx.core.view.x0.q(view, null);
    }

    @Override // java.lang.Runnable
    public final void run() {
        if (this.f7722c) {
            this.f7723d = 0;
            this.f7722c = false;
            k2 k2Var = this.f7724e;
            if (k2Var != null) {
                k(k2Var);
                this.f7724e = null;
            }
        }
    }
}
