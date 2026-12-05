package androidx.camera.core;

import androidx.camera.core.impl.SessionConfig$SessionError;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.Objects;

/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class c0 implements androidx.camera.core.impl.m1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f1313a;
    public final /* synthetic */ Object b;

    public /* synthetic */ c0(Object obj, int i2) {
        this.f1313a = i2;
        this.b = obj;
    }

    @Override // androidx.camera.core.impl.m1
    public final void a(androidx.camera.core.impl.o1 o1Var, SessionConfig$SessionError sessionConfig$SessionError) {
        int i2 = this.f1313a;
        Object obj = this.b;
        switch (i2) {
            case 0:
                i0 i0Var = (i0) obj;
                g0 g0Var = i0.u;
                if (i0Var.c() != null) {
                    in.swiggy.android.nux.fragments.b.v();
                    androidx.camera.core.impl.l1 l1Var = i0Var.t;
                    if (l1Var != null) {
                        l1Var.b();
                        i0Var.t = null;
                    }
                    o1 o1Var2 = i0Var.s;
                    if (o1Var2 != null) {
                        o1Var2.a();
                        i0Var.s = null;
                    }
                    i0Var.o.c();
                    i0Var.e();
                    androidx.camera.core.impl.m0 m0Var = (androidx.camera.core.impl.m0) i0Var.f1925f;
                    androidx.camera.core.impl.g gVar = i0Var.f1926g;
                    gVar.getClass();
                    androidx.camera.core.impl.k1 k1VarD = i0Var.D(m0Var, gVar);
                    i0Var.r = k1VarD;
                    Object[] objArr = {k1VarD.c()};
                    ArrayList arrayList = new ArrayList(1);
                    Object obj2 = objArr[0];
                    Objects.requireNonNull(obj2);
                    arrayList.add(obj2);
                    i0Var.C(Collections.unmodifiableList(arrayList));
                    i0Var.p();
                    break;
                }
                break;
            case 1:
                u0 u0Var = (u0) obj;
                p0 p0Var = u0.z;
                if (u0Var.c() != null) {
                    androidx.camera.core.imagecapture.r rVar = u0Var.w;
                    rVar.getClass();
                    in.swiggy.android.nux.fragments.b.v();
                    rVar.f1406f = true;
                    androidx.camera.core.imagecapture.p pVar = rVar.f1404d;
                    if (pVar != null) {
                        in.swiggy.android.nux.fragments.b.v();
                        if (!pVar.f1395d.b.isDone()) {
                            ImageCaptureException imageCaptureException = new ImageCaptureException("The request is aborted silently and retried.", null);
                            in.swiggy.android.nux.fragments.b.v();
                            pVar.f1398g = true;
                            androidx.camera.core.impl.utils.futures.b bVar = pVar.f1400i;
                            Objects.requireNonNull(bVar);
                            bVar.cancel(true);
                            pVar.f1396e.d(imageCaptureException);
                            pVar.f1397f.b(null);
                            pVar.b.d(pVar.f1393a);
                        }
                    }
                    u0Var.D(true);
                    String strE = u0Var.e();
                    androidx.camera.core.impl.n0 n0Var = (androidx.camera.core.impl.n0) u0Var.f1925f;
                    androidx.camera.core.impl.g gVar2 = u0Var.f1926g;
                    gVar2.getClass();
                    androidx.camera.core.impl.k1 k1VarE = u0Var.E(strE, n0Var, gVar2);
                    u0Var.u = k1VarE;
                    Object[] objArr2 = {k1VarE.c()};
                    ArrayList arrayList2 = new ArrayList(1);
                    Object obj3 = objArr2[0];
                    Objects.requireNonNull(obj3);
                    arrayList2.add(obj3);
                    u0Var.C(Collections.unmodifiableList(arrayList2));
                    u0Var.p();
                    androidx.camera.core.imagecapture.r rVar2 = u0Var.w;
                    rVar2.getClass();
                    in.swiggy.android.nux.fragments.b.v();
                    rVar2.f1406f = false;
                    rVar2.b();
                    break;
                }
                break;
            case 2:
                g1 g1Var = (g1) obj;
                e1 e1Var = g1.v;
                if (g1Var.c() != null) {
                    g1Var.F((androidx.camera.core.impl.b1) g1Var.f1925f, g1Var.f1926g);
                    g1Var.p();
                    break;
                }
                break;
            default:
                Iterator it = ((androidx.camera.core.impl.n1) obj).f1515l.iterator();
                while (it.hasNext()) {
                    ((androidx.camera.core.impl.m1) it.next()).a(o1Var, sessionConfig$SessionError);
                }
                break;
        }
    }
}
