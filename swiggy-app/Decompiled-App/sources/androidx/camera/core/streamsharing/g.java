package androidx.camera.core.streamsharing;

import android.graphics.Matrix;
import android.graphics.Rect;
import android.graphics.RectF;
import android.util.Pair;
import android.util.Rational;
import android.util.Size;
import androidx.camera.core.a1;
import androidx.camera.core.b0;
import androidx.camera.core.g1;
import androidx.camera.core.impl.DeferrableSurface$SurfaceClosedException;
import androidx.camera.core.impl.SessionConfig$SessionError;
import androidx.camera.core.impl.h0;
import androidx.camera.core.impl.m1;
import androidx.camera.core.impl.o1;
import androidx.camera.core.impl.p0;
import androidx.camera.core.impl.utils.q;
import androidx.camera.core.impl.v;
import androidx.camera.core.impl.w1;
import androidx.camera.core.impl.y1;
import androidx.camera.core.processing.l;
import androidx.camera.core.processing.m;
import androidx.camera.core.s1;
import androidx.camera.core.t1;
import androidx.camera.core.u0;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.UUID;

/* JADX INFO: loaded from: classes3.dex */
public final class g implements s1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final HashSet f1906a;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final y1 f1909e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final v f1910f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final v f1911g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final HashSet f1913i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final HashMap f1914j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final b f1915k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final b f1916l;
    public final HashMap b = new HashMap();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final HashMap f1907c = new HashMap();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final HashMap f1908d = new HashMap();

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final a1 f1912h = new a1(this, 2);

    public g(v vVar, v vVar2, HashSet hashSet, y1 y1Var, b0 b0Var) {
        this.f1910f = vVar;
        this.f1911g = vVar2;
        this.f1909e = y1Var;
        this.f1906a = hashSet;
        HashMap map = new HashMap();
        Iterator it = hashSet.iterator();
        while (it.hasNext()) {
            t1 t1Var = (t1) it.next();
            map.put(t1Var, t1Var.m(vVar.h(), null, t1Var.f(true, y1Var)));
        }
        this.f1914j = map;
        HashSet hashSet2 = new HashSet(map.values());
        this.f1913i = hashSet2;
        this.f1915k = new b(vVar, hashSet2);
        if (this.f1911g != null) {
            this.f1916l = new b(this.f1911g, hashSet2);
        }
        Iterator it2 = hashSet.iterator();
        while (it2.hasNext()) {
            t1 t1Var2 = (t1) it2.next();
            this.f1908d.put(t1Var2, Boolean.FALSE);
            this.f1907c.put(t1Var2, new f(vVar, this, b0Var));
        }
    }

    public static void r(m mVar, h0 h0Var, o1 o1Var) {
        mVar.d();
        try {
            in.swiggy.android.nux.fragments.b.v();
            mVar.a();
            l lVar = mVar.f1811l;
            Objects.requireNonNull(lVar);
            lVar.g(h0Var, new androidx.camera.core.processing.h(lVar, 0));
        } catch (DeferrableSurface$SurfaceClosedException unused) {
            m1 m1Var = o1Var.f1521f;
            if (m1Var != null) {
                m1Var.a(o1Var, SessionConfig$SessionError.SESSION_ERROR_SURFACE_NEEDS_RESET);
            }
        }
    }

    public static h0 s(t1 t1Var) {
        List listB = t1Var instanceof u0 ? t1Var.f1932m.b() : Collections.unmodifiableList(t1Var.f1932m.f1522g.f1430a);
        in.swiggy.android.feature.logout.a.o(listB.size() <= 1, null);
        if (listB.size() == 1) {
            return (h0) listB.get(0);
        }
        return null;
    }

    @Override // androidx.camera.core.s1
    public final void c(t1 t1Var) {
        in.swiggy.android.nux.fragments.b.v();
        if (u(t1Var)) {
            return;
        }
        this.f1908d.put(t1Var, Boolean.TRUE);
        h0 h0VarS = s(t1Var);
        if (h0VarS != null) {
            r(t(t1Var), h0VarS, t1Var.f1932m);
        }
    }

    @Override // androidx.camera.core.s1
    public final void d(t1 t1Var) {
        in.swiggy.android.nux.fragments.b.v();
        if (u(t1Var)) {
            m mVarT = t(t1Var);
            h0 h0VarS = s(t1Var);
            if (h0VarS != null) {
                r(mVarT, h0VarS, t1Var.f1932m);
                return;
            }
            in.swiggy.android.nux.fragments.b.v();
            mVarT.a();
            mVarT.f1811l.a();
        }
    }

    @Override // androidx.camera.core.s1
    public final void j(t1 t1Var) {
        h0 h0VarS;
        in.swiggy.android.nux.fragments.b.v();
        m mVarT = t(t1Var);
        if (u(t1Var) && (h0VarS = s(t1Var)) != null) {
            r(mVarT, h0VarS, t1Var.f1932m);
        }
    }

    @Override // androidx.camera.core.s1
    public final void p(t1 t1Var) {
        in.swiggy.android.nux.fragments.b.v();
        if (u(t1Var)) {
            this.f1908d.put(t1Var, Boolean.FALSE);
            m mVarT = t(t1Var);
            in.swiggy.android.nux.fragments.b.v();
            mVarT.a();
            mVarT.f1811l.a();
        }
    }

    public final androidx.camera.core.processing.util.b q(t1 t1Var, b bVar, v vVar, m mVar, int i2, boolean z) {
        Size sizeE;
        int i3;
        int i4 = vVar.h().i(i2);
        Matrix matrix = mVar.b;
        RectF rectF = q.f1633a;
        float[] fArr = {in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 1.0f, 1.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO};
        matrix.mapVectors(fArr);
        float f2 = fArr[0];
        float f3 = fArr[1];
        float f4 = fArr[2];
        float f5 = fArr[3];
        float f6 = (f3 * f5) + (f2 * f4);
        float f7 = (f2 * f5) - (f3 * f4);
        float f8 = (f5 * f5) + (f4 * f4);
        boolean z2 = false;
        double dSqrt = Math.sqrt((f3 * f3) + (f2 * f2)) * Math.sqrt(f8);
        boolean z3 = ((float) Math.toDegrees(Math.atan2(((double) f7) / dSqrt, ((double) f6) / dSqrt))) > in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
        w1 w1Var = (w1) this.f1914j.get(t1Var);
        Objects.requireNonNull(w1Var);
        Rect rectA = mVar.f1803d;
        float[] fArr2 = new float[9];
        mVar.b.getValues(fArr2);
        int iG = q.g((int) Math.round(Math.atan2(fArr2[3], fArr2[0]) * 57.29577951308232d));
        bVar.getClass();
        if (q.c(iG)) {
            rectA = new Rect(rectA.top, rectA.left, rectA.bottom, rectA.right);
            z2 = true;
        }
        if (z) {
            sizeE = q.e(rectA);
            Iterator it = bVar.b(w1Var).iterator();
            while (it.hasNext()) {
                Size sizeE2 = q.e(b.a((Size) it.next(), sizeE));
                if (!b.c(sizeE2, sizeE)) {
                    sizeE = sizeE2;
                    break;
                }
            }
        } else {
            Size sizeE3 = q.e(rectA);
            List listB = bVar.b(w1Var);
            Iterator it2 = listB.iterator();
            while (true) {
                if (!it2.hasNext()) {
                    Iterator it3 = listB.iterator();
                    while (true) {
                        if (!it3.hasNext()) {
                            sizeE = sizeE3;
                            break;
                        }
                        Size size = (Size) it3.next();
                        if (!b.c(size, sizeE3)) {
                            sizeE = size;
                            break;
                        }
                    }
                } else {
                    Size size2 = (Size) it2.next();
                    Rational rationalG = androidx.camera.core.impl.utils.b.f1547a;
                    if (!androidx.camera.core.impl.utils.b.a(rationalG, sizeE3)) {
                        rationalG = androidx.camera.core.impl.utils.b.f1548c;
                        if (!androidx.camera.core.impl.utils.b.a(rationalG, sizeE3)) {
                            rationalG = b.g(sizeE3);
                        }
                    }
                    if (!bVar.d(rationalG, size2) && !b.c(size2, sizeE3)) {
                        sizeE = size2;
                        break;
                    }
                }
            }
            rectA = b.a(sizeE3, sizeE);
        }
        Pair pair = new Pair(rectA, sizeE);
        Rect rect = (Rect) pair.first;
        Size size3 = (Size) pair.second;
        if (z2) {
            Size size4 = new Size(size3.getHeight(), size3.getWidth());
            rect = new Rect(rect.top, rect.left, rect.bottom, rect.right);
            size3 = size4;
        }
        Pair pair2 = new Pair(rect, size3);
        Rect rect2 = (Rect) pair2.first;
        Size size5 = (Size) pair2.second;
        int i5 = this.f1910f.h().i(((p0) t1Var.f1925f).o());
        f fVar = (f) this.f1907c.get(t1Var);
        Objects.requireNonNull(fVar);
        fVar.f1904c.f1919c = i5;
        int iG2 = q.g((mVar.f1808i + i5) - i4);
        if (t1Var instanceof g1) {
            i3 = 1;
        } else {
            i3 = t1Var instanceof u0 ? 4 : 2;
        }
        return new androidx.camera.core.processing.util.b(UUID.randomUUID(), i3, t1Var instanceof u0 ? 256 : 34, rect2, q.f(size5, iG2), iG2, t1Var.l(vVar) ^ z3);
    }

    public final m t(t1 t1Var) {
        m mVar = (m) this.b.get(t1Var);
        Objects.requireNonNull(mVar);
        return mVar;
    }

    public final boolean u(t1 t1Var) {
        Boolean bool = (Boolean) this.f1908d.get(t1Var);
        Objects.requireNonNull(bool);
        return bool.booleanValue();
    }

    public final void v(HashMap map) {
        HashMap map2 = this.b;
        map2.clear();
        map2.putAll(map);
        for (Map.Entry entry : map2.entrySet()) {
            t1 t1Var = (t1) entry.getKey();
            m mVar = (m) entry.getValue();
            t1Var.A(mVar.f1803d);
            t1Var.z(mVar.b);
            t1Var.f1926g = t1Var.x(mVar.f1806g, null);
            t1Var.q();
        }
    }
}
