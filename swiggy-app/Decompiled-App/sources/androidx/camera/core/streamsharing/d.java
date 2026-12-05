package androidx.camera.core.streamsharing;

import android.graphics.Matrix;
import android.graphics.Rect;
import android.graphics.RectF;
import android.hardware.camera2.CameraCaptureSession;
import android.hardware.camera2.CameraDevice;
import android.util.Log;
import android.util.Pair;
import android.util.Rational;
import android.util.Size;
import androidx.activity.o;
import androidx.camera.camera2.internal.d1;
import androidx.camera.core.ProcessingException;
import androidx.camera.core.b0;
import androidx.camera.core.imagecapture.k;
import androidx.camera.core.impl.a1;
import androidx.camera.core.impl.c0;
import androidx.camera.core.impl.e0;
import androidx.camera.core.impl.j;
import androidx.camera.core.impl.k1;
import androidx.camera.core.impl.l1;
import androidx.camera.core.impl.o0;
import androidx.camera.core.impl.o1;
import androidx.camera.core.impl.p0;
import androidx.camera.core.impl.u;
import androidx.camera.core.impl.utils.q;
import androidx.camera.core.impl.v;
import androidx.camera.core.impl.v0;
import androidx.camera.core.impl.v1;
import androidx.camera.core.impl.w1;
import androidx.camera.core.impl.y1;
import androidx.camera.core.processing.SurfaceProcessorNode$Out;
import androidx.camera.core.processing.concurrent.DualSurfaceProcessorNode$Out;
import androidx.camera.core.processing.m;
import androidx.camera.core.processing.p;
import androidx.camera.core.t;
import androidx.camera.core.t1;
import androidx.camera.core.w;
import androidx.camera.core.z0;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Set;

/* JADX INFO: loaded from: classes3.dex */
public final class d extends t1 {
    public l1 A;
    public final e o;
    public final g p;
    public final z0 q;
    public final z0 r;
    public org.jose4j.jwa.e s;
    public k t;
    public m u;
    public m v;
    public m w;
    public m x;
    public k1 y;
    public k1 z;

    public d(v vVar, v vVar2, z0 z0Var, z0 z0Var2, HashSet hashSet, y1 y1Var) {
        super(I(hashSet));
        this.o = I(hashSet);
        this.q = z0Var;
        this.r = z0Var2;
        this.p = new g(vVar, vVar2, hashSet, y1Var, new b0(this, 4));
    }

    public static ArrayList H(t1 t1Var) {
        ArrayList arrayList = new ArrayList();
        if (!(t1Var instanceof d)) {
            arrayList.add(t1Var.f1925f.x());
            return arrayList;
        }
        Iterator it = ((d) t1Var).p.f1906a.iterator();
        while (it.hasNext()) {
            arrayList.add(((t1) it.next()).f1925f.x());
        }
        return arrayList;
    }

    public static e I(HashSet hashSet) {
        v0 v0VarJ = v0.j();
        new t(v0VarJ, 2);
        v0VarJ.r(o0.i0, 34);
        ArrayList arrayList = new ArrayList();
        Iterator it = hashSet.iterator();
        while (it.hasNext()) {
            t1 t1Var = (t1) it.next();
            if (t1Var.f1925f.c(w1.F0)) {
                arrayList.add(t1Var.f1925f.x());
            } else {
                Log.e("StreamSharing", "A child does not have capture type.");
            }
        }
        v0VarJ.r(e.b, arrayList);
        v0VarJ.r(p0.n0, 2);
        return new e(a1.b(v0VarJ));
    }

    public final void D() {
        l1 l1Var = this.A;
        if (l1Var != null) {
            l1Var.b();
            this.A = null;
        }
        m mVar = this.u;
        if (mVar != null) {
            mVar.b();
            this.u = null;
        }
        m mVar2 = this.v;
        if (mVar2 != null) {
            mVar2.b();
            this.v = null;
        }
        m mVar3 = this.w;
        if (mVar3 != null) {
            mVar3.b();
            this.w = null;
        }
        m mVar4 = this.x;
        if (mVar4 != null) {
            mVar4.b();
            this.x = null;
        }
        org.jose4j.jwa.e eVar = this.s;
        if (eVar != null) {
            ((androidx.camera.core.processing.d) eVar.b).release();
            in.swiggy.android.nux.fragments.b.d0(new o(eVar, 13));
            this.s = null;
        }
        k kVar = this.t;
        if (kVar != null) {
            ((androidx.camera.core.processing.o) kVar.f1365c).release();
            in.swiggy.android.nux.fragments.b.d0(new o(kVar, 15));
            this.t = null;
        }
    }

    public final List E(String str, String str2, w1 w1Var, androidx.camera.core.impl.g gVar, androidx.camera.core.impl.g gVar2) {
        boolean z;
        in.swiggy.android.nux.fragments.b.v();
        g gVar3 = this.p;
        if (gVar2 == null) {
            F(str, str2, w1Var, gVar, null);
            v vVarC = c();
            Objects.requireNonNull(vVarC);
            this.s = new org.jose4j.jwa.e(vVarC, new androidx.camera.core.processing.d(gVar.b));
            boolean z2 = this.f1928i != null;
            m mVar = this.w;
            int iO = ((p0) this.f1925f).o();
            gVar3.getClass();
            HashMap map = new HashMap();
            for (t1 t1Var : gVar3.f1906a) {
                b bVar = gVar3.f1915k;
                v vVar = gVar3.f1910f;
                g gVar4 = gVar3;
                boolean z3 = z2;
                map.put(t1Var, gVar4.q(t1Var, bVar, vVar, mVar, iO, z3));
                z2 = z3;
                gVar3 = gVar4;
            }
            g gVar5 = gVar3;
            org.jose4j.jwa.e eVar = this.s;
            m mVar2 = this.w;
            ArrayList arrayList = new ArrayList(map.values());
            if (mVar2 == null) {
                com.google.gson.internal.c.s("Null surfaceEdge");
                return null;
            }
            eVar.getClass();
            in.swiggy.android.nux.fragments.b.v();
            eVar.f90187d = new SurfaceProcessorNode$Out();
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                androidx.camera.core.processing.util.b bVar2 = (androidx.camera.core.processing.util.b) it.next();
                SurfaceProcessorNode$Out surfaceProcessorNode$Out = (SurfaceProcessorNode$Out) eVar.f90187d;
                Rect rect = bVar2.f1829d;
                int i2 = bVar2.f1831f;
                boolean z4 = bVar2.f1832g;
                Matrix matrix = new Matrix(mVar2.b);
                RectF rectF = new RectF(rect);
                Size size = bVar2.f1830e;
                RectF rectF2 = q.f1633a;
                Iterator it2 = it;
                HashMap map2 = map;
                matrix.postConcat(q.a(rectF, new RectF(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, size.getWidth(), size.getHeight()), i2, z4));
                in.swiggy.android.feature.logout.a.i(q.d(q.f(q.e(rect), i2), false, size));
                Rect rect2 = new Rect(0, 0, size.getWidth(), size.getHeight());
                k kVarA = mVar2.f1806g.a();
                kVarA.f1365c = size;
                surfaceProcessorNode$Out.put(bVar2, new m(bVar2.b, bVar2.f1828c, kVarA.j(), matrix, false, rect2, mVar2.f1808i - i2, -1, mVar2.f1804e != z4));
                it = it2;
                map = map2;
            }
            HashMap map3 = map;
            try {
                ((androidx.camera.core.processing.d) eVar.b).a(mVar2.c((v) eVar.f90186c, true));
            } catch (ProcessingException e2) {
                in.swiggy.android.instamart_widgets.di.b.v("SurfaceProcessorNode", "Failed to send SurfaceRequest to SurfaceProcessor.", e2);
            }
            for (Map.Entry<androidx.camera.core.processing.util.b, m> entry : ((SurfaceProcessorNode$Out) eVar.f90187d).entrySet()) {
                eVar.l(mVar2, entry);
                m value = entry.getValue();
                androidx.camera.camera2.internal.compat.g gVar6 = new androidx.camera.camera2.internal.compat.g(5, eVar, mVar2, entry);
                value.getClass();
                in.swiggy.android.nux.fragments.b.v();
                value.a();
                value.f1812m.add(gVar6);
            }
            mVar2.o.add(new p((SurfaceProcessorNode$Out) eVar.f90187d, 0));
            SurfaceProcessorNode$Out surfaceProcessorNode$Out2 = (SurfaceProcessorNode$Out) eVar.f90187d;
            HashMap map4 = new HashMap();
            for (Map.Entry entry2 : map3.entrySet()) {
                map4.put((t1) entry2.getKey(), surfaceProcessorNode$Out2.get(entry2.getValue()));
            }
            gVar5.v(map4);
            Object[] objArr = {this.y.c()};
            ArrayList arrayList2 = new ArrayList(1);
            Object obj = objArr[0];
            Objects.requireNonNull(obj);
            arrayList2.add(obj);
            return Collections.unmodifiableList(arrayList2);
        }
        F(str, str2, w1Var, gVar, gVar2);
        Matrix matrix2 = this.f1929j;
        v vVarI = i();
        Objects.requireNonNull(vVarI);
        boolean zN = vVarI.n();
        Size size2 = gVar2.f1452a;
        Rect rect3 = this.f1928i;
        if (rect3 != null) {
            z = false;
        } else {
            z = false;
            rect3 = new Rect(0, 0, size2.getWidth(), size2.getHeight());
        }
        v vVarI2 = i();
        Objects.requireNonNull(vVarI2);
        int iH = h(vVarI2, z);
        v vVarI3 = i();
        Objects.requireNonNull(vVarI3);
        g gVar7 = gVar3;
        m mVar3 = new m(3, 34, gVar2, matrix2, zN, rect3, iH, -1, l(vVarI3));
        this.v = mVar3;
        Objects.requireNonNull(i());
        this.x = mVar3;
        k1 k1VarG = G(this.v, w1Var, gVar2);
        this.z = k1VarG;
        l1 l1Var = this.A;
        if (l1Var != null) {
            l1Var.b();
        }
        l1 l1Var2 = new l1(new c(this, str, str2, w1Var, gVar, gVar2));
        this.A = l1Var2;
        k1VarG.f1488f = l1Var2;
        this.t = new k(c(), i(), new androidx.camera.core.processing.concurrent.e(gVar.b, this.q, this.r));
        boolean z5 = this.f1928i != null;
        m mVar4 = this.w;
        m mVar5 = this.x;
        int iO2 = ((p0) this.f1925f).o();
        gVar7.getClass();
        HashMap map5 = new HashMap();
        for (t1 t1Var2 : gVar7.f1906a) {
            g gVar8 = gVar7;
            androidx.camera.core.processing.util.b bVarQ = gVar8.q(t1Var2, gVar7.f1915k, gVar7.f1910f, mVar4, iO2, z5);
            m mVar6 = mVar4;
            b bVar3 = gVar8.f1916l;
            v vVar2 = gVar8.f1911g;
            Objects.requireNonNull(vVar2);
            m mVar7 = mVar5;
            map5.put(t1Var2, new androidx.camera.core.processing.concurrent.a(bVarQ, gVar8.q(t1Var2, bVar3, vVar2, mVar7, iO2, z5)));
            gVar7 = gVar8;
            mVar5 = mVar7;
            mVar4 = mVar6;
        }
        g gVar9 = gVar7;
        k kVar = this.t;
        androidx.camera.core.processing.concurrent.b bVar4 = new androidx.camera.core.processing.concurrent.b(this.w, this.x, new ArrayList(map5.values()));
        kVar.getClass();
        androidx.camera.core.processing.o oVar = (androidx.camera.core.processing.o) kVar.f1365c;
        in.swiggy.android.nux.fragments.b.v();
        kVar.f1368f = bVar4;
        kVar.b = new DualSurfaceProcessorNode$Out();
        androidx.camera.core.processing.concurrent.b bVar5 = (androidx.camera.core.processing.concurrent.b) kVar.f1368f;
        m mVar8 = bVar5.f1749a;
        m mVar9 = bVar5.b;
        Iterator it3 = bVar5.f1750c.iterator();
        while (it3.hasNext()) {
            androidx.camera.core.processing.concurrent.a aVar = (androidx.camera.core.processing.concurrent.a) it3.next();
            DualSurfaceProcessorNode$Out dualSurfaceProcessorNode$Out = (DualSurfaceProcessorNode$Out) kVar.b;
            androidx.camera.core.processing.util.b bVar6 = aVar.f1748a;
            Rect rect4 = bVar6.f1829d;
            int i3 = bVar6.f1831f;
            boolean z6 = bVar6.f1832g;
            Matrix matrix3 = new Matrix();
            Size sizeF = q.f(q.e(rect4), i3);
            Iterator it4 = it3;
            Size size3 = bVar6.f1830e;
            HashMap map6 = map5;
            in.swiggy.android.feature.logout.a.i(q.d(sizeF, false, size3));
            Rect rect5 = new Rect(0, 0, size3.getWidth(), size3.getHeight());
            k kVarA2 = mVar8.f1806g.a();
            kVarA2.f1365c = size3;
            dualSurfaceProcessorNode$Out.put(aVar, new m(bVar6.b, bVar6.f1828c, kVarA2.j(), matrix3, false, rect5, mVar8.f1808i - i3, -1, mVar8.f1804e != z6));
            it3 = it4;
            map5 = map6;
        }
        HashMap map7 = map5;
        try {
            oVar.a(mVar8.c((v) kVar.f1366d, true));
        } catch (ProcessingException e3) {
            in.swiggy.android.instamart_widgets.di.b.v("DualSurfaceProcessorNode", "Failed to send SurfaceRequest to SurfaceProcessor.", e3);
        }
        try {
            oVar.a(mVar9.c((v) kVar.f1367e, false));
        } catch (ProcessingException e4) {
            in.swiggy.android.instamart_widgets.di.b.v("DualSurfaceProcessorNode", "Failed to send SurfaceRequest to SurfaceProcessor.", e4);
        }
        v vVar3 = (v) kVar.f1366d;
        v vVar4 = (v) kVar.f1367e;
        for (Map.Entry<androidx.camera.core.processing.concurrent.a, m> entry3 : ((DualSurfaceProcessorNode$Out) kVar.b).entrySet()) {
            m mVar10 = mVar8;
            m mVar11 = mVar9;
            kVar.m(vVar3, vVar4, mVar10, mVar11, entry3);
            m value2 = entry3.getValue();
            v vVar5 = vVar4;
            v vVar6 = vVar3;
            k kVar2 = kVar;
            androidx.camera.core.processing.concurrent.f fVar = new androidx.camera.core.processing.concurrent.f(kVar2, vVar6, vVar5, mVar10, mVar11, entry3, 0);
            kVar = kVar2;
            vVar3 = vVar6;
            vVar4 = vVar5;
            value2.getClass();
            in.swiggy.android.nux.fragments.b.v();
            value2.a();
            value2.f1812m.add(fVar);
            mVar8 = mVar10;
            mVar9 = mVar11;
        }
        DualSurfaceProcessorNode$Out dualSurfaceProcessorNode$Out2 = (DualSurfaceProcessorNode$Out) kVar.b;
        HashMap map8 = new HashMap();
        for (Map.Entry entry4 : map7.entrySet()) {
            map8.put((t1) entry4.getKey(), dualSurfaceProcessorNode$Out2.get(entry4.getValue()));
        }
        gVar9.v(map8);
        Object[] objArr2 = {this.y.c(), this.z.c()};
        ArrayList arrayList3 = new ArrayList(2);
        for (int i4 = 0; i4 < 2; i4++) {
            Object obj2 = objArr2[i4];
            Objects.requireNonNull(obj2);
            arrayList3.add(obj2);
        }
        return Collections.unmodifiableList(arrayList3);
    }

    public final void F(String str, String str2, w1 w1Var, androidx.camera.core.impl.g gVar, androidx.camera.core.impl.g gVar2) {
        Matrix matrix = this.f1929j;
        v vVarC = c();
        Objects.requireNonNull(vVarC);
        boolean zN = vVarC.n();
        Size size = gVar.f1452a;
        Rect rect = this.f1928i;
        if (rect == null) {
            rect = new Rect(0, 0, size.getWidth(), size.getHeight());
        }
        v vVarC2 = c();
        Objects.requireNonNull(vVarC2);
        int iH = h(vVarC2, false);
        v vVarC3 = c();
        Objects.requireNonNull(vVarC3);
        m mVar = new m(3, 34, gVar, matrix, zN, rect, iH, -1, l(vVarC3));
        this.u = mVar;
        Objects.requireNonNull(c());
        this.w = mVar;
        k1 k1VarG = G(this.u, w1Var, gVar);
        this.y = k1VarG;
        l1 l1Var = this.A;
        if (l1Var != null) {
            l1Var.b();
        }
        l1 l1Var2 = new l1(new c(this, str, str2, w1Var, gVar, gVar2));
        this.A = l1Var2;
        k1VarG.f1488f = l1Var2;
    }

    public final k1 G(m mVar, w1 w1Var, androidx.camera.core.impl.g gVar) {
        k1 k1VarD = k1.d(w1Var, gVar.f1452a);
        d1 d1Var = k1VarD.b;
        g gVar2 = this.p;
        Iterator it = gVar2.f1906a.iterator();
        int i2 = -1;
        while (it.hasNext()) {
            int i3 = ((o1) ((t1) it.next()).f1925f.e(w1.v0)).f1522g.f1431c;
            List list = o1.f1516i;
            if (list.indexOf(Integer.valueOf(i2)) < list.indexOf(Integer.valueOf(i3))) {
                i2 = i3;
            }
        }
        if (i2 != -1) {
            d1Var.f1047a = i2;
        }
        Size size = gVar.f1452a;
        Iterator it2 = gVar2.f1906a.iterator();
        while (it2.hasNext()) {
            o1 o1VarC = k1.d(((t1) it2.next()).f1925f, size).c();
            c0 c0Var = o1VarC.f1522g;
            d1Var.a(c0Var.f1433e);
            List<j> list2 = o1VarC.f1520e;
            ArrayList arrayList = k1VarD.f1487e;
            for (j jVar : list2) {
                d1Var.b(jVar);
                if (!arrayList.contains(jVar)) {
                    arrayList.add(jVar);
                }
            }
            for (CameraCaptureSession.StateCallback stateCallback : o1VarC.f1519d) {
                ArrayList arrayList2 = k1VarD.f1486d;
                if (!arrayList2.contains(stateCallback)) {
                    arrayList2.add(stateCallback);
                }
            }
            for (CameraDevice.StateCallback stateCallback2 : o1VarC.f1518c) {
                ArrayList arrayList3 = k1VarD.f1485c;
                if (!arrayList3.contains(stateCallback2)) {
                    arrayList3.add(stateCallback2);
                }
            }
            d1Var.c(c0Var.b);
        }
        mVar.getClass();
        in.swiggy.android.nux.fragments.b.v();
        mVar.a();
        in.swiggy.android.feature.logout.a.o(!mVar.f1809j, "Consumer can only be linked once.");
        mVar.f1809j = true;
        k1VarD.b(mVar.f1811l, gVar.b, -1);
        d1Var.b(gVar2.f1912h);
        e0 e0Var = gVar.f1454d;
        if (e0Var != null) {
            d1Var.c(e0Var);
        }
        return k1VarD;
    }

    @Override // androidx.camera.core.t1
    public final w1 f(boolean z, y1 y1Var) {
        e eVar = this.o;
        e0 e0VarA = y1Var.a(eVar.x(), 1);
        if (z) {
            e0VarA = e0.y(e0VarA, eVar.f1902a);
        }
        if (e0VarA == null) {
            return null;
        }
        return ((t) k(e0VarA)).b();
    }

    @Override // androidx.camera.core.t1
    public final Set j() {
        HashSet hashSet = new HashSet();
        hashSet.add(3);
        return hashSet;
    }

    @Override // androidx.camera.core.t1
    public final v1 k(e0 e0Var) {
        return new t(v0.m(e0Var), 2);
    }

    @Override // androidx.camera.core.t1
    public final void r() {
        g gVar = this.p;
        for (t1 t1Var : gVar.f1906a) {
            f fVar = (f) gVar.f1907c.get(t1Var);
            Objects.requireNonNull(fVar);
            t1Var.a(fVar, null, null, t1Var.f(true, gVar.f1909e));
        }
    }

    /* JADX WARN: Code duplicated, block: B:53:0x018e  */
    @Override // androidx.camera.core.t1
    public final w1 t(u uVar, v1 v1Var) {
        Object objE;
        w wVar;
        v0 v0VarA = v1Var.a();
        g gVar = this.p;
        HashSet hashSet = gVar.f1913i;
        b bVar = gVar.f1915k;
        List listE = bVar.f1895f.e(34);
        HashSet<w1> hashSet2 = bVar.f1893d;
        for (w1 w1Var : hashSet2) {
            if (!((Boolean) w1Var.i(w1.E0, Boolean.FALSE)).booleanValue() && (w1Var instanceof p0)) {
            }
        }
        androidx.camera.core.impl.c cVar = p0.s0;
        v0VarA.getClass();
        try {
            objE = v0VarA.e(cVar);
        } catch (IllegalArgumentException unused) {
            objE = null;
        }
        List list = (List) objE;
        if (list != null) {
            Iterator it = list.iterator();
            while (true) {
                if (!it.hasNext()) {
                    listE = new ArrayList();
                    break;
                }
                Pair pair = (Pair) it.next();
                if (((Integer) pair.first).equals(34)) {
                    listE = Arrays.asList((Size[]) pair.second);
                    break;
                }
            }
        }
        Rational rational = bVar.f1892c;
        ArrayList arrayList = new ArrayList();
        HashSet hashSet3 = new HashSet();
        Iterator it2 = hashSet2.iterator();
        while (it2.hasNext()) {
            hashSet3.addAll(bVar.b((w1) it2.next()));
        }
        Iterator it3 = hashSet3.iterator();
        while (it3.hasNext()) {
            if (!androidx.camera.core.impl.utils.b.a(rational, (Size) it3.next())) {
                arrayList.addAll(bVar.f(bVar.b, listE, false));
                break;
            }
        }
        arrayList.addAll(bVar.f(rational, listE, false));
        arrayList.addAll(bVar.e(listE, false));
        if (arrayList.isEmpty()) {
            in.swiggy.android.instamart_widgets.di.b.h0("ResolutionsMerger", "Failed to find a parent resolution that does not result in double-cropping, this might due to camera not supporting 4:3 and 16:9resolutions or a strict ResolutionSelector settings. Starting resolution selection process with resolutions that might have a smaller FOV.");
            arrayList.addAll(bVar.e(listE, true));
        }
        in.swiggy.android.instamart_widgets.di.b.s("ResolutionsMerger", "Parent resolutions: " + arrayList);
        v0VarA.r(p0.u0, arrayList);
        androidx.camera.core.impl.c cVar2 = w1.z0;
        Iterator it4 = hashSet.iterator();
        int iMax = 0;
        while (it4.hasNext()) {
            iMax = Math.max(iMax, ((Integer) ((w1) it4.next()).i(w1.z0, 0)).intValue());
        }
        v0VarA.r(cVar2, Integer.valueOf(iMax));
        ArrayList arrayList2 = new ArrayList();
        Iterator it5 = hashSet.iterator();
        while (it5.hasNext()) {
            w wVar2 = (w) ((w1) it5.next()).i(o0.j0, w.f1944c);
            wVar2.getClass();
            arrayList2.add(wVar2);
        }
        if (arrayList2.isEmpty()) {
            wVar = null;
            break;
        }
        w wVar3 = (w) arrayList2.get(0);
        Integer numValueOf = Integer.valueOf(wVar3.f1951a);
        Integer numValueOf2 = Integer.valueOf(wVar3.b);
        int i2 = 1;
        while (true) {
            if (i2 >= arrayList2.size()) {
                wVar = new w(numValueOf.intValue(), numValueOf2.intValue());
                break;
            }
            w wVar4 = (w) arrayList2.get(i2);
            Integer numValueOf3 = Integer.valueOf(wVar4.f1951a);
            if (numValueOf.equals(0)) {
                numValueOf = numValueOf3;
            } else if (!numValueOf3.equals(0)) {
                if (numValueOf.equals(2) && !numValueOf3.equals(1)) {
                    numValueOf = numValueOf3;
                } else if ((!numValueOf3.equals(2) || numValueOf.equals(1)) && !numValueOf.equals(numValueOf3)) {
                    numValueOf = null;
                }
            }
            Integer numValueOf4 = Integer.valueOf(wVar4.b);
            if (numValueOf2.equals(0)) {
                numValueOf2 = numValueOf4;
            } else if (!numValueOf4.equals(0) && !numValueOf2.equals(numValueOf4)) {
                numValueOf2 = null;
            }
            if (numValueOf == null || numValueOf2 == null) {
                wVar = null;
                break;
            }
            i2++;
        }
        if (wVar == null) {
            com.google.gson.internal.c.t("Failed to merge child dynamic ranges, can not find a dynamic range that satisfies all children.");
            return null;
        }
        v0VarA.r(o0.j0, wVar);
        for (t1 t1Var : gVar.f1906a) {
            w1 w1Var2 = t1Var.f1925f;
            androidx.camera.core.impl.c cVar3 = w1.H0;
            if (((Integer) w1Var2.i(cVar3, 0)).intValue() != 0) {
                Integer num = (Integer) t1Var.f1925f.i(cVar3, 0);
                num.intValue();
                v0VarA.r(cVar3, num);
            }
            if (t1Var.f1925f.s() != 0) {
                v0VarA.r(w1.G0, Integer.valueOf(t1Var.f1925f.s()));
            }
        }
        return v1Var.b();
    }

    @Override // androidx.camera.core.t1
    public final void u() {
        for (t1 t1Var : this.p.f1906a) {
            t1Var.u();
            t1Var.s();
        }
    }

    @Override // androidx.camera.core.t1
    public final void v() {
        Iterator it = this.p.f1906a.iterator();
        while (it.hasNext()) {
            ((t1) it.next()).v();
        }
    }

    @Override // androidx.camera.core.t1
    public final androidx.camera.core.impl.g w(e0 e0Var) {
        this.y.a(e0Var);
        Object[] objArr = {this.y.c()};
        ArrayList arrayList = new ArrayList(1);
        Object obj = objArr[0];
        Objects.requireNonNull(obj);
        arrayList.add(obj);
        C(Collections.unmodifiableList(arrayList));
        k kVarA = this.f1926g.a();
        kVarA.b = e0Var;
        return kVarA.j();
    }

    @Override // androidx.camera.core.t1
    public final androidx.camera.core.impl.g x(androidx.camera.core.impl.g gVar, androidx.camera.core.impl.g gVar2) {
        C(E(e(), i() == null ? null : i().h().b(), this.f1925f, gVar, gVar2));
        n();
        return gVar;
    }

    @Override // androidx.camera.core.t1
    public final void y() {
        D();
        g gVar = this.p;
        for (t1 t1Var : gVar.f1906a) {
            f fVar = (f) gVar.f1907c.get(t1Var);
            Objects.requireNonNull(fVar);
            t1Var.B(fVar);
        }
    }
}
