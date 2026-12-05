package androidx.camera.core.internal;

import android.graphics.Matrix;
import android.graphics.Rect;
import android.graphics.RectF;
import android.util.Log;
import android.util.Pair;
import android.util.Range;
import android.util.Size;
import androidx.appcompat.app.c0;
import androidx.camera.camera2.internal.f1;
import androidx.camera.camera2.internal.h2;
import androidx.camera.core.f0;
import androidx.camera.core.g1;
import androidx.camera.core.impl.UseCaseConfigFactory$CaptureType;
import androidx.camera.core.impl.a1;
import androidx.camera.core.impl.b1;
import androidx.camera.core.impl.e0;
import androidx.camera.core.impl.h1;
import androidx.camera.core.impl.i1;
import androidx.camera.core.impl.n;
import androidx.camera.core.impl.n0;
import androidx.camera.core.impl.o1;
import androidx.camera.core.impl.p;
import androidx.camera.core.impl.u;
import androidx.camera.core.impl.utils.q;
import androidx.camera.core.impl.v;
import androidx.camera.core.impl.v0;
import androidx.camera.core.impl.w1;
import androidx.camera.core.impl.y1;
import androidx.camera.core.t;
import androidx.camera.core.t1;
import androidx.camera.core.u0;
import androidx.camera.core.z0;
import defpackage.w;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Objects;

/* JADX INFO: loaded from: classes3.dex */
public final class f implements androidx.camera.core.l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final v f1661a;
    public final v b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final androidx.camera.camera2.internal.e f1662c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final y1 f1663d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final a f1664e;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final androidx.camera.camera2.internal.concurrent.a f1667h;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final p f1669j;
    public t1 n;
    public androidx.camera.core.streamsharing.d o;
    public final h1 p;
    public final i1 q;
    public final i1 r;
    public final z0 s;
    public final z0 t;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final ArrayList f1665f = new ArrayList();

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final ArrayList f1666g = new ArrayList();

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public List f1668i = Collections.EMPTY_LIST;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final Object f1670k = new Object();

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public boolean f1671l = true;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public e0 f1672m = null;

    public f(v vVar, v vVar2, i1 i1Var, i1 i1Var2, androidx.camera.camera2.internal.concurrent.a aVar, androidx.camera.camera2.internal.e eVar, f1 f1Var) {
        this.f1661a = vVar;
        this.b = vVar2;
        z0 z0Var = z0.b;
        this.s = z0Var;
        this.t = z0Var;
        this.f1667h = aVar;
        this.f1662c = eVar;
        this.f1663d = f1Var;
        p pVar = i1Var.f1482c;
        this.f1669j = pVar;
        pVar.q();
        this.p = new h1(vVar.e());
        this.q = i1Var;
        this.r = i1Var2;
        this.f1664e = t(i1Var, i1Var2);
    }

    public static ArrayList A(ArrayList arrayList, List list) {
        ArrayList arrayList2 = new ArrayList(list);
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            ((t1) it.next()).getClass();
            Iterator it2 = list.iterator();
            if (it2.hasNext()) {
                it2.next().getClass();
                defpackage.e.c();
                return null;
            }
        }
        return arrayList2;
    }

    public static Matrix p(Rect rect, Size size) {
        in.swiggy.android.feature.logout.a.j(rect.width() > 0 && rect.height() > 0, "Cannot compute viewport crop rects zero sized sensor rect.");
        RectF rectF = new RectF(rect);
        Matrix matrix = new Matrix();
        matrix.setRectToRect(new RectF(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, size.getWidth(), size.getHeight()), rectF, Matrix.ScaleToFit.CENTER);
        matrix.invert(matrix);
        return matrix;
    }

    public static a t(i1 i1Var, i1 i1Var2) {
        StringBuilder sb = new StringBuilder();
        sb.append(i1Var.f1493a.b());
        sb.append(i1Var2 == null ? "" : i1Var2.f1493a.b());
        return new a(sb.toString(), i1Var.f1482c.f1524a);
    }

    public static HashMap u(ArrayList arrayList, y1 y1Var, y1 y1Var2) {
        w1 w1VarF;
        HashMap map = new HashMap();
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            t1 t1Var = (t1) it.next();
            if (t1Var instanceof androidx.camera.core.streamsharing.d) {
                androidx.camera.core.streamsharing.d dVar = (androidx.camera.core.streamsharing.d) t1Var;
                w1 w1VarF2 = new f0(1).c().f(false, y1Var);
                if (w1VarF2 == null) {
                    w1VarF = null;
                } else {
                    v0 v0VarM = v0.m(w1VarF2);
                    v0VarM.f1421a.remove(l.K0);
                    w1VarF = ((t) dVar.k(v0VarM)).b();
                }
            } else {
                w1VarF = t1Var.f(false, y1Var);
            }
            w1 w1VarF3 = t1Var.f(true, y1Var2);
            e eVar = new e();
            eVar.f1660a = w1VarF;
            eVar.b = w1VarF3;
            map.put(t1Var, eVar);
        }
        return map;
    }

    public static boolean y(androidx.camera.core.impl.g gVar, o1 o1Var) {
        e0 e0Var = gVar.f1454d;
        a1 a1Var = o1Var.f1522g.b;
        if (e0Var.a().size() != o1Var.f1522g.b.a().size()) {
            return true;
        }
        for (androidx.camera.core.impl.c cVar : e0Var.a()) {
            if (!a1Var.f1421a.containsKey(cVar) || !Objects.equals(a1Var.e(cVar), e0Var.e(cVar))) {
                return true;
            }
        }
        return false;
    }

    public final void B(LinkedHashSet linkedHashSet, boolean z) {
        int i2;
        int i3;
        androidx.camera.core.impl.g gVar;
        e0 e0Var;
        boolean z2;
        synchronized (this.f1670k) {
            try {
                x();
                synchronized (this.f1670k) {
                    try {
                        i2 = 0;
                        if (!this.f1668i.isEmpty()) {
                            Iterator it = linkedHashSet.iterator();
                            while (true) {
                                if (!it.hasNext()) {
                                    z2 = false;
                                    break;
                                }
                                t1 t1Var = (t1) it.next();
                                if (t1Var instanceof u0) {
                                    w1 w1Var = t1Var.f1925f;
                                    androidx.camera.core.impl.c cVar = n0.f1504f;
                                    if (w1Var.c(cVar)) {
                                        Integer num = (Integer) w1Var.e(cVar);
                                        num.getClass();
                                        if (num.intValue() == 1) {
                                            z2 = true;
                                            break;
                                        }
                                    } else {
                                        continue;
                                    }
                                }
                            }
                            if (z2) {
                                throw new IllegalArgumentException("Ultra HDR image capture does not support for use with CameraEffect.");
                            }
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                }
                if (!z) {
                    x();
                }
                androidx.camera.core.streamsharing.d dVarR = r(linkedHashSet, z);
                t1 t1VarJ = j(linkedHashSet, dVarR);
                ArrayList arrayList = new ArrayList(linkedHashSet);
                if (t1VarJ != null) {
                    arrayList.add(t1VarJ);
                }
                if (dVarR != null) {
                    arrayList.add(dVarR);
                    arrayList.removeAll(dVarR.p.f1906a);
                }
                ArrayList<t1> arrayList2 = new ArrayList(arrayList);
                arrayList2.removeAll(this.f1666g);
                ArrayList<t1> arrayList3 = new ArrayList(arrayList);
                arrayList3.retainAll(this.f1666g);
                ArrayList<t1> arrayList4 = new ArrayList(this.f1666g);
                arrayList4.removeAll(arrayList);
                HashMap mapU = u(arrayList2, (y1) this.f1669j.i(n.d0, y1.f1643a), this.f1663d);
                Map mapQ = Collections.EMPTY_MAP;
                try {
                    synchronized (this.f1670k) {
                        try {
                            i3 = this.f1667h.b == 2 ? 1 : 0;
                        } catch (Throwable th2) {
                            throw th2;
                        }
                    }
                    HashMap mapQ2 = q(i3, this.f1661a.h(), arrayList2, arrayList3, mapU);
                    if (this.b != null) {
                        synchronized (this.f1670k) {
                            try {
                                if (this.f1667h.b == 2) {
                                    i2 = 1;
                                }
                            } catch (Throwable th3) {
                                throw th3;
                            }
                        }
                        v vVar = this.b;
                        Objects.requireNonNull(vVar);
                        mapQ = q(i2, vVar.h(), arrayList2, arrayList3, mapU);
                    }
                    C(mapQ2, arrayList);
                    ArrayList arrayListA = A(arrayList, this.f1668i);
                    ArrayList arrayList5 = new ArrayList(linkedHashSet);
                    arrayList5.removeAll(arrayList);
                    ArrayList arrayListA2 = A(arrayList5, arrayListA);
                    if (arrayListA2.size() > 0) {
                        in.swiggy.android.instamart_widgets.di.b.h0("CameraUseCaseAdapter", "Unused effects: " + arrayListA2);
                    }
                    Iterator it2 = arrayList4.iterator();
                    while (it2.hasNext()) {
                        ((t1) it2.next()).B(this.f1661a);
                    }
                    this.f1661a.l(arrayList4);
                    if (this.b != null) {
                        for (t1 t1Var2 : arrayList4) {
                            v vVar2 = this.b;
                            Objects.requireNonNull(vVar2);
                            t1Var2.B(vVar2);
                        }
                        v vVar3 = this.b;
                        Objects.requireNonNull(vVar3);
                        vVar3.l(arrayList4);
                    }
                    if (arrayList4.isEmpty()) {
                        for (t1 t1Var3 : arrayList3) {
                            if (mapQ2.containsKey(t1Var3) && (e0Var = (gVar = (androidx.camera.core.impl.g) mapQ2.get(t1Var3)).f1454d) != null && y(gVar, t1Var3.f1932m)) {
                                t1Var3.f1926g = t1Var3.w(e0Var);
                                if (this.f1671l) {
                                    this.f1661a.d(t1Var3);
                                    v vVar4 = this.b;
                                    if (vVar4 != null) {
                                        vVar4.d(t1Var3);
                                    }
                                }
                            }
                        }
                    }
                    for (t1 t1Var4 : arrayList2) {
                        e eVar = (e) mapU.get(t1Var4);
                        Objects.requireNonNull(eVar);
                        v vVar5 = this.b;
                        v vVar6 = this.f1661a;
                        if (vVar5 != null) {
                            t1Var4.a(vVar6, vVar5, eVar.f1660a, eVar.b);
                            androidx.camera.core.impl.g gVar2 = (androidx.camera.core.impl.g) mapQ2.get(t1Var4);
                            gVar2.getClass();
                            t1Var4.f1926g = t1Var4.x(gVar2, (androidx.camera.core.impl.g) mapQ.get(t1Var4));
                        } else {
                            t1Var4.a(vVar6, null, eVar.f1660a, eVar.b);
                            androidx.camera.core.impl.g gVar3 = (androidx.camera.core.impl.g) mapQ2.get(t1Var4);
                            gVar3.getClass();
                            t1Var4.f1926g = t1Var4.x(gVar3, null);
                        }
                    }
                    if (this.f1671l) {
                        this.f1661a.m(arrayList2);
                        v vVar7 = this.b;
                        if (vVar7 != null) {
                            vVar7.m(arrayList2);
                        }
                    }
                    Iterator it3 = arrayList2.iterator();
                    while (it3.hasNext()) {
                        ((t1) it3.next()).q();
                    }
                    this.f1665f.clear();
                    this.f1665f.addAll(linkedHashSet);
                    this.f1666g.clear();
                    this.f1666g.addAll(arrayList);
                    this.n = t1VarJ;
                    this.o = dVarR;
                } catch (IllegalArgumentException e2) {
                    if (!z) {
                        x();
                        if (this.f1667h.b != 2) {
                            B(linkedHashSet, true);
                            return;
                        }
                    }
                    throw e2;
                }
            } catch (Throwable th4) {
                throw th4;
            }
        }
    }

    public final void C(HashMap map, ArrayList arrayList) {
        synchronized (this.f1670k) {
            try {
                Iterator it = arrayList.iterator();
                while (it.hasNext()) {
                    t1 t1Var = (t1) it.next();
                    Rect rectB = this.f1661a.e().b();
                    androidx.camera.core.impl.g gVar = (androidx.camera.core.impl.g) map.get(t1Var);
                    gVar.getClass();
                    t1Var.z(p(rectB, gVar.f1452a));
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // androidx.camera.core.l
    public final androidx.camera.core.impl.t a() {
        return this.p;
    }

    @Override // androidx.camera.core.l
    public final u b() {
        return this.q;
    }

    public final void c(Collection collection) {
        synchronized (this.f1670k) {
            try {
                this.f1661a.i(this.f1669j);
                v vVar = this.b;
                if (vVar != null) {
                    vVar.i(this.f1669j);
                }
                LinkedHashSet linkedHashSet = new LinkedHashSet(this.f1665f);
                linkedHashSet.addAll(collection);
                try {
                    B(linkedHashSet, this.b != null);
                } catch (IllegalArgumentException e2) {
                    throw new CameraUseCaseAdapter$CameraException(e2);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void d() {
        synchronized (this.f1670k) {
            try {
                if (!this.f1671l) {
                    if (!this.f1666g.isEmpty()) {
                        this.f1661a.i(this.f1669j);
                        v vVar = this.b;
                        if (vVar != null) {
                            vVar.i(this.f1669j);
                        }
                    }
                    this.f1661a.m(this.f1666g);
                    v vVar2 = this.b;
                    if (vVar2 != null) {
                        vVar2.m(this.f1666g);
                    }
                    synchronized (this.f1670k) {
                        try {
                            if (this.f1672m != null) {
                                this.f1661a.e().f(this.f1672m);
                            }
                        } catch (Throwable th) {
                            throw th;
                        }
                    }
                    Iterator it = this.f1666g.iterator();
                    while (it.hasNext()) {
                        ((t1) it.next()).q();
                    }
                    this.f1671l = true;
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:53:0x00c2  */
    public final t1 j(LinkedHashSet linkedHashSet, androidx.camera.core.streamsharing.d dVar) {
        boolean z;
        boolean z2;
        t1 t1VarC;
        synchronized (this.f1670k) {
            try {
                ArrayList<t1> arrayList = new ArrayList(linkedHashSet);
                if (dVar != null) {
                    arrayList.add(dVar);
                    arrayList.removeAll(dVar.p.f1906a);
                }
                synchronized (this.f1670k) {
                    z = false;
                    z2 = ((Integer) this.f1669j.i(n.e0, 0)).intValue() == 1;
                }
                if (z2) {
                    boolean z3 = false;
                    boolean z4 = false;
                    for (t1 t1Var : arrayList) {
                        if ((t1Var instanceof g1) || (t1Var instanceof androidx.camera.core.streamsharing.d)) {
                            z4 = true;
                        } else if (t1Var instanceof u0) {
                            z3 = true;
                        }
                    }
                    if (!z3 || z4) {
                        boolean z5 = false;
                        for (t1 t1Var2 : arrayList) {
                            if ((t1Var2 instanceof g1) || (t1Var2 instanceof androidx.camera.core.streamsharing.d)) {
                                z = true;
                            } else if (t1Var2 instanceof u0) {
                                z5 = true;
                            }
                        }
                        if (!z || z5) {
                            t1VarC = null;
                        } else {
                            t1 t1Var3 = this.n;
                            if (t1Var3 instanceof u0) {
                                t1VarC = t1Var3;
                            } else {
                                t tVar = new t(1);
                                tVar.b.r(l.J0, "ImageCapture-Extra");
                                t1VarC = tVar.c();
                            }
                        }
                    } else {
                        t1 t1Var4 = this.n;
                        if (t1Var4 instanceof g1) {
                            t1VarC = t1Var4;
                        } else {
                            f0 f0Var = new f0(1);
                            f0Var.b.r(l.J0, "Preview-Extra");
                            g1 g1VarC = f0Var.c();
                            g1VarC.E(new c0(22));
                            t1VarC = g1VarC;
                        }
                    }
                } else {
                    t1VarC = null;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return t1VarC;
    }

    public final HashMap q(int i2, u uVar, ArrayList arrayList, ArrayList arrayList2, HashMap map) {
        androidx.camera.camera2.internal.e eVar;
        HashMap map2;
        Rect rectB;
        Iterator it;
        boolean z;
        ArrayList arrayList3 = new ArrayList();
        String strB = uVar.b();
        HashMap map3 = new HashMap();
        HashMap map4 = new HashMap();
        Iterator it2 = arrayList2.iterator();
        while (true) {
            boolean zHasNext = it2.hasNext();
            eVar = this.f1662c;
            map2 = null;
            if (!zHasNext) {
                break;
            }
            t1 t1Var = (t1) it2.next();
            int iL = t1Var.f1925f.l();
            Size sizeB = t1Var.b();
            h2 h2Var = (h2) ((HashMap) eVar.f1055a).get(strB);
            androidx.camera.core.impl.h hVarC = h2Var != null ? androidx.camera.core.impl.h.c(i2, iL, sizeB, h2Var.i(iL)) : null;
            int iL2 = t1Var.f1925f.l();
            Size sizeB2 = t1Var.b();
            androidx.camera.core.impl.g gVar = t1Var.f1926g;
            gVar.getClass();
            androidx.camera.core.impl.a aVar = new androidx.camera.core.impl.a(hVarC, iL2, sizeB2, gVar.b, androidx.camera.core.streamsharing.d.H(t1Var), t1Var.f1926g.f1454d, (Range) t1Var.f1925f.i(w1.B0, null));
            arrayList3.add(aVar);
            map4.put(aVar, t1Var);
            map3.put(t1Var, t1Var.f1926g);
        }
        if (!arrayList.isEmpty()) {
            HashMap map5 = new HashMap();
            HashMap map6 = new HashMap();
            try {
                rectB = this.f1661a.e().b();
                while (true) {
                    if (!it.hasNext()) {
                        z = false;
                        break;
                    }
                    t1 t1Var2 = (t1) it.next();
                    if (t1Var2 != null) {
                        if (t1Var2.f1925f.c(w1.F0)) {
                            if (t1Var2.f1925f.x() == UseCaseConfigFactory$CaptureType.VIDEO_CAPTURE) {
                                z = true;
                                break;
                            }
                        } else {
                            Log.e("CameraUseCaseAdapter", t1Var2 + " UseCase does not have capture type.");
                        }
                    }
                }
            } catch (NullPointerException unused) {
                rectB = null;
            }
            j jVar = new j(uVar, rectB != null ? q.e(rectB) : null);
            Iterator it3 = arrayList.iterator();
            boolean z2 = false;
            while (it3.hasNext()) {
                t1 t1Var3 = (t1) it3.next();
                HashMap map7 = map2;
                e eVar2 = (e) map.get(t1Var3);
                w1 w1VarM = t1Var3.m(uVar, eVar2.f1660a, eVar2.b);
                map5.put(w1VarM, t1Var3);
                map6.put(w1VarM, jVar.b(w1VarM));
                w1 w1Var = t1Var3.f1925f;
                if (w1Var instanceof b1) {
                    z2 = ((b1) w1Var).s() == 2;
                }
                map2 = map7;
            }
            HashMap map8 = map2;
            it = arrayList.iterator();
            eVar.getClass();
            in.swiggy.android.feature.logout.a.j(!map6.isEmpty(), "No new use cases to be bound.");
            h2 h2Var2 = (h2) ((HashMap) eVar.f1055a).get(strB);
            if (h2Var2 == null) {
                com.google.gson.internal.c.t(w.k("No such camera id in supported combination list: ", strB));
                return map8;
            }
            Pair pairG = h2Var2.g(i2, arrayList3, map6, z2, z);
            for (Map.Entry entry : map5.entrySet()) {
                map3.put((t1) entry.getValue(), (androidx.camera.core.impl.g) ((Map) pairG.first).get(entry.getKey()));
            }
            for (Map.Entry entry2 : ((Map) pairG.second).entrySet()) {
                if (map4.containsKey(entry2.getKey())) {
                    map3.put((t1) map4.get(entry2.getKey()), (androidx.camera.core.impl.g) entry2.getValue());
                }
            }
        }
        return map3;
    }

    public final androidx.camera.core.streamsharing.d r(LinkedHashSet linkedHashSet, boolean z) {
        boolean z2;
        synchronized (this.f1670k) {
            try {
                HashSet<t1> hashSetV = v(linkedHashSet, z);
                if (hashSetV.size() < 2) {
                    x();
                    return null;
                }
                androidx.camera.core.streamsharing.d dVar = this.o;
                if (dVar != null && dVar.p.f1906a.equals(hashSetV)) {
                    androidx.camera.core.streamsharing.d dVar2 = this.o;
                    Objects.requireNonNull(dVar2);
                    return dVar2;
                }
                int[] iArr = {1, 2, 4};
                HashSet hashSet = new HashSet();
                for (t1 t1Var : hashSetV) {
                    for (int i2 = 0; i2 < 3; i2++) {
                        int i3 = iArr[i2];
                        Iterator it = t1Var.j().iterator();
                        while (true) {
                            if (!it.hasNext()) {
                                z2 = false;
                                break;
                            }
                            int iIntValue = ((Integer) it.next()).intValue();
                            if ((i3 & iIntValue) == iIntValue) {
                                z2 = true;
                                break;
                            }
                        }
                        if (z2) {
                            if (hashSet.contains(Integer.valueOf(i3))) {
                                return null;
                            }
                            hashSet.add(Integer.valueOf(i3));
                        }
                    }
                }
                return new androidx.camera.core.streamsharing.d(this.f1661a, this.b, this.s, this.t, hashSetV, this.f1663d);
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void s() {
        synchronized (this.f1670k) {
            try {
                if (this.f1671l) {
                    this.f1661a.l(new ArrayList(this.f1666g));
                    v vVar = this.b;
                    if (vVar != null) {
                        vVar.l(new ArrayList(this.f1666g));
                    }
                    synchronized (this.f1670k) {
                        androidx.camera.core.impl.t tVarE = this.f1661a.e();
                        this.f1672m = tVarE.e();
                        tVarE.l();
                    }
                    this.f1671l = false;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final HashSet v(LinkedHashSet linkedHashSet, boolean z) {
        int i2;
        HashSet hashSet = new HashSet();
        synchronized (this.f1670k) {
            Iterator it = this.f1668i.iterator();
            if (it.hasNext()) {
                if (it.next() == null) {
                    throw null;
                }
                throw new ClassCastException();
            }
            i2 = z ? 3 : 0;
        }
        Iterator it2 = linkedHashSet.iterator();
        while (it2.hasNext()) {
            t1 t1Var = (t1) it2.next();
            in.swiggy.android.feature.logout.a.j(!(t1Var instanceof androidx.camera.core.streamsharing.d), "Only support one level of sharing for now.");
            Iterator it3 = t1Var.j().iterator();
            while (it3.hasNext()) {
                int iIntValue = ((Integer) it3.next()).intValue();
                if ((i2 & iIntValue) == iIntValue) {
                    hashSet.add(t1Var);
                    break;
                }
            }
        }
        return hashSet;
    }

    public final List w() {
        ArrayList arrayList;
        synchronized (this.f1670k) {
            arrayList = new ArrayList(this.f1665f);
        }
        return arrayList;
    }

    public final void x() {
        synchronized (this.f1670k) {
            this.f1669j.q();
        }
    }

    public final void z(ArrayList arrayList) {
        synchronized (this.f1670k) {
            LinkedHashSet linkedHashSet = new LinkedHashSet(this.f1665f);
            linkedHashSet.removeAll(arrayList);
            B(linkedHashSet, this.b != null);
        }
    }
}
