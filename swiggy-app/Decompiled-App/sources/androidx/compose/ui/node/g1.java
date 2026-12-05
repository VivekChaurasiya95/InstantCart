package androidx.compose.ui.node;

import android.os.Build;
import androidx.compose.ui.platform.e3;
import androidx.compose.ui.unit.LayoutDirection;
import com.google.mlkit.vision.barcode.common.Barcode;
import com.newrelic.agent.android.util.SafeJsonPrimitive;
import java.lang.ref.Reference;
import java.lang.ref.ReferenceQueue;
import java.lang.ref.WeakReference;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref$ObjectRef;

/* JADX INFO: loaded from: classes.dex */
public abstract class g1 extends n0 implements androidx.compose.ui.layout.y0, androidx.compose.ui.layout.c0, p1 {
    public static final Function1 Q = null;
    public static final Function1 R = null;
    public static final androidx.compose.ui.graphics.w0 S = new androidx.compose.ui.graphics.w0();
    public static final u T = new u();
    public static final float[] U = androidx.compose.ui.graphics.n0.a();
    public static final d1 V = new d1();
    public static final e1 W = new e1();
    public androidx.compose.ui.layout.a1 A;
    public androidx.collection.h0 B;
    public float D;
    public androidx.compose.ui.geometry.a E;
    public u F;
    public boolean H;
    public boolean I;
    public androidx.compose.ui.graphics.layer.b J;
    public androidx.compose.ui.graphics.y K;
    public Function2 L;
    public boolean N;
    public n1 O;
    public androidx.compose.ui.graphics.layer.b P;
    public final f0 p;
    public boolean q;
    public boolean r;
    public g1 s;
    public g1 t;
    public boolean u;
    public boolean v;
    public Function1 w;
    public androidx.compose.ui.unit.d x;
    public LayoutDirection y;
    public float z = 0.8f;
    public long C = 0;
    public androidx.compose.ui.graphics.z0 G = androidx.compose.ui.graphics.i0.b;
    public final Function0 M = new NodeCoordinator$invalidateParentLayer$1(this);

    public g1(f0 f0Var) {
        this.p = f0Var;
        this.x = f0Var.z;
        this.y = f0Var.A;
    }

    public static g1 C1(androidx.compose.ui.layout.c0 c0Var) {
        g1 g1VarZ0;
        androidx.compose.ui.layout.v0 v0Var = c0Var instanceof androidx.compose.ui.layout.v0 ? (androidx.compose.ui.layout.v0) c0Var : null;
        if (v0Var != null && (g1VarZ0 = v0Var.f7729a.Z0()) != null) {
            return g1VarZ0;
        }
        c0Var.getClass();
        return (g1) c0Var;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r10v5 */
    /* JADX WARN: Type inference failed for: r8v0 */
    /* JADX WARN: Type inference failed for: r8v1, types: [androidx.compose.ui.p] */
    /* JADX WARN: Type inference failed for: r8v12 */
    /* JADX WARN: Type inference failed for: r8v13 */
    /* JADX WARN: Type inference failed for: r8v3 */
    /* JADX WARN: Type inference failed for: r8v4, types: [androidx.compose.ui.p] */
    /* JADX WARN: Type inference failed for: r8v5, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r8v6 */
    /* JADX WARN: Type inference failed for: r8v7 */
    /* JADX WARN: Type inference failed for: r8v8 */
    /* JADX WARN: Type inference failed for: r8v9 */
    /* JADX WARN: Type inference failed for: r9v13 */
    /* JADX WARN: Type inference failed for: r9v14 */
    /* JADX WARN: Type inference failed for: r9v15 */
    /* JADX WARN: Type inference failed for: r9v16 */
    /* JADX WARN: Type inference failed for: r9v2 */
    /* JADX WARN: Type inference failed for: r9v3 */
    /* JADX WARN: Type inference failed for: r9v4 */
    /* JADX WARN: Type inference failed for: r9v5, types: [androidx.compose.runtime.collection.c] */
    /* JADX WARN: Type inference failed for: r9v6 */
    /* JADX WARN: Type inference failed for: r9v7 */
    /* JADX WARN: Type inference failed for: r9v8, types: [androidx.compose.runtime.collection.c] */
    public final void A1(androidx.compose.ui.layout.a1 a1Var) {
        g1 g1Var;
        androidx.compose.ui.layout.a1 a1Var2 = this.A;
        if (a1Var != a1Var2) {
            this.A = a1Var;
            f0 f0Var = this.p;
            int i2 = 0;
            if (a1Var2 == null || a1Var.getWidth() != a1Var2.getWidth() || a1Var.getHeight() != a1Var2.getHeight()) {
                int width = a1Var.getWidth();
                int height = a1Var.getHeight();
                n1 n1Var = this.O;
                if (n1Var != null) {
                    ((androidx.compose.ui.platform.o1) n1Var).e((((long) width) << 32) | (((long) height) & 4294967295L));
                } else if (f0Var.I() && (g1Var = this.t) != null) {
                    g1Var.o1();
                }
                D0((((long) height) & 4294967295L) | (((long) width) << 32));
                if (this.w != null) {
                    H1(false);
                }
                boolean zG = h1.g(4);
                androidx.compose.ui.p pVarH1 = h1();
                if (zG || (pVarH1 = pVarH1.f7914e) != null) {
                    for (androidx.compose.ui.p pVarJ1 = j1(zG); pVarJ1 != null && (pVarJ1.f7913d & 4) != 0; pVarJ1 = pVarJ1.f7915f) {
                        if ((pVarJ1.f7912c & 4) != 0) {
                            ?? C = pVarJ1;
                            ?? cVar = 0;
                            while (C != 0) {
                                if (C instanceof o) {
                                    ((o) C).m0();
                                } else if ((C.f7912c & 4) != 0 && (C instanceof j)) {
                                    androidx.compose.ui.p pVar = ((j) C).p;
                                    int i3 = 0;
                                    C = C;
                                    cVar = cVar;
                                    while (pVar != null) {
                                        if ((pVar.f7912c & 4) != 0) {
                                            i3++;
                                            cVar = cVar;
                                            if (i3 == 1) {
                                                C = pVar;
                                            } else {
                                                if (cVar == 0) {
                                                    cVar = new androidx.compose.runtime.collection.c(new androidx.compose.ui.p[16]);
                                                }
                                                if (C != 0) {
                                                    cVar.b(C);
                                                    C = 0;
                                                }
                                                cVar.b(pVar);
                                            }
                                        }
                                        pVar = pVar.f7915f;
                                        C = C;
                                        cVar = cVar;
                                    }
                                    if (i3 == 1) {
                                    }
                                }
                                C = k.c(cVar);
                            }
                        }
                        if (pVarJ1 == pVarH1) {
                            break;
                        }
                    }
                }
                o1 o1Var = f0Var.o;
                if (o1Var != null) {
                    ((androidx.compose.ui.platform.u) o1Var).y(f0Var);
                }
                f0Var.N(this);
            }
            androidx.collection.h0 h0Var = this.B;
            if ((h0Var == null || h0Var.f2143e == 0) && a1Var.a().isEmpty()) {
                return;
            }
            androidx.collection.h0 h0Var2 = this.B;
            Map mapA = a1Var.a();
            if (h0Var2 != null && h0Var2.f2143e == mapA.size()) {
                Object[] objArr = h0Var2.b;
                int[] iArr = h0Var2.f2141c;
                long[] jArr = h0Var2.f2140a;
                int length = jArr.length - 2;
                if (length < 0) {
                    return;
                }
                int i4 = 0;
                loop0: while (true) {
                    long j2 = jArr[i4];
                    if ((((~j2) << 7) & j2 & (-9187201950435737472L)) != -9187201950435737472L) {
                        int i5 = 8 - ((~(i4 - length)) >>> 31);
                        for (int i6 = i2; i6 < i5; i6++) {
                            if ((255 & j2) < 128) {
                                int i7 = (i4 << 3) + i6;
                                Object obj = objArr[i7];
                                int i8 = iArr[i7];
                                Integer num = (Integer) mapA.get((androidx.compose.ui.layout.a) obj);
                                if (num == null || num.intValue() != i8) {
                                    break loop0;
                                }
                            }
                            j2 >>= 8;
                        }
                        if (i5 != 8) {
                            return;
                        }
                    }
                    if (i4 == length) {
                        return;
                    }
                    i4++;
                    i2 = 0;
                }
            }
            f0Var.H.p.y.g();
            androidx.collection.h0 h0Var3 = this.B;
            if (h0Var3 == null) {
                androidx.collection.h0 h0Var4 = androidx.collection.t0.f2197a;
                h0Var3 = new androidx.collection.h0();
                this.B = h0Var3;
            }
            h0Var3.a();
            for (Map.Entry entry : a1Var.a().entrySet()) {
                h0Var3.h(((Number) entry.getValue()).intValue(), entry.getKey());
            }
        }
    }

    public final void B1(final androidx.compose.ui.p pVar, final f1 f1Var, final long j2, final r rVar, final int i2, final boolean z, final float f2) {
        int i3;
        if (pVar == null) {
            n1(f1Var, j2, rVar, i2, z);
            return;
        }
        if (!f1Var.f(pVar)) {
            B1(k.b(pVar, f1Var.a()), f1Var, j2, rVar, i2, z, f2);
            return;
        }
        if (!f1Var.c(pVar)) {
            v1(k.b(pVar, f1Var.a()), f1Var, j2, rVar, i2, z, f2, false);
            return;
        }
        Function0<Unit> function0 = new Function0<Unit>() { // from class: androidx.compose.ui.node.NodeCoordinator$speculativeHit$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                this.b.v1(k.b(pVar, f1Var.a()), f1Var, j2, rVar, i2, z, f2, false);
                return Unit.f87273a;
            }
        };
        androidx.collection.d0 d0Var = rVar.b;
        androidx.collection.l0 l0Var = rVar.f7871a;
        int i4 = rVar.f7872c;
        int i5 = l0Var.b;
        if (i4 != i5 - 1) {
            long jA = rVar.a();
            int i6 = rVar.f7872c;
            int i7 = l0Var.b;
            int i8 = i7 - 1;
            rVar.f7872c = i8;
            rVar.b(i7, l0Var.b);
            rVar.f7872c++;
            l0Var.a(pVar);
            d0Var.a(org.slf4j.helpers.g.b(f2, z, false));
            function0.invoke();
            rVar.f7872c = i8;
            long jA2 = rVar.a();
            if (rVar.f7872c + 1 >= l0Var.b - 1 || in.swiggy.android.widgetlist.menufooter.di.a.j(jA, jA2) <= 0) {
                rVar.b(rVar.f7872c + 1, l0Var.b);
            } else {
                int i9 = i6 + 1;
                boolean zA = in.swiggy.android.widgetlist.menufooter.di.a.A(jA2);
                int i10 = rVar.f7872c;
                rVar.b(i9, zA ? i10 + 2 : i10 + 1);
            }
            rVar.f7872c = i6;
            return;
        }
        int i11 = i4 + 1;
        rVar.b(i11, i5);
        rVar.f7872c++;
        l0Var.a(pVar);
        d0Var.a(org.slf4j.helpers.g.b(f2, z, false));
        function0.invoke();
        rVar.f7872c = i4;
        if (i11 == l0Var.b - 1 || in.swiggy.android.widgetlist.menufooter.di.a.A(rVar.a())) {
            int i12 = rVar.f7872c;
            int i13 = i12 + 1;
            l0Var.k(i13);
            if (i13 < 0 || i13 >= (i3 = d0Var.b)) {
                in.swiggy.android.swiggylynx.utils.f.S("Index must be between 0 and size");
                throw null;
            }
            long[] jArr = d0Var.f2114a;
            long j3 = jArr[i13];
            if (i13 != i3 - 1) {
                kotlin.collections.u.d(i13, i12 + 2, i3, jArr, jArr);
            }
            d0Var.b--;
        }
    }

    @Override // androidx.compose.ui.layout.c0
    public final long C(long j2) {
        long jE0 = e0(j2);
        androidx.compose.ui.platform.u uVar = (androidx.compose.ui.platform.u) i0.a(this.p);
        uVar.C();
        return androidx.compose.ui.graphics.n0.b(jE0, uVar.C0);
    }

    public final androidx.compose.ui.geometry.c D1() {
        if (h1().n) {
            androidx.compose.ui.layout.c0 c0VarO = com.facebook.internal.x.O(this);
            androidx.compose.ui.geometry.a aVar = this.E;
            if (aVar == null) {
                aVar = new androidx.compose.ui.geometry.a();
                this.E = aVar;
            }
            long jY0 = Y0(g1());
            int i2 = (int) (jY0 >> 32);
            aVar.f6988a = -Float.intBitsToFloat(i2);
            int i3 = (int) (jY0 & 4294967295L);
            aVar.b = -Float.intBitsToFloat(i3);
            aVar.f6989c = Float.intBitsToFloat(i2) + m0();
            aVar.f6990d = Float.intBitsToFloat(i3) + k0();
            while (this != c0VarO) {
                this.y1(aVar, false, true);
                if (!aVar.b()) {
                    this = this.t;
                    this.getClass();
                }
            }
            return new androidx.compose.ui.geometry.c(aVar.f6988a, aVar.b, aVar.f6989c, aVar.f6990d);
        }
        return androidx.compose.ui.geometry.c.f6992e;
    }

    public final void E1(g1 g1Var, float[] fArr) {
        float[] fArrA;
        if (Intrinsics.e(g1Var, this)) {
            return;
        }
        g1 g1Var2 = this.t;
        g1Var2.getClass();
        g1Var2.E1(g1Var, fArr);
        if (!androidx.compose.ui.unit.k.b(this.C, 0L)) {
            float[] fArr2 = U;
            androidx.compose.ui.graphics.n0.d(fArr2);
            long j2 = this.C;
            androidx.compose.ui.graphics.n0.f(fArr2, -((int) (j2 >> 32)), -((int) (j2 & 4294967295L)));
            androidx.compose.ui.graphics.n0.e(fArr, fArr2);
        }
        n1 n1Var = this.O;
        if (n1Var == null || (fArrA = ((androidx.compose.ui.platform.o1) n1Var).a()) == null) {
            return;
        }
        androidx.compose.ui.graphics.n0.e(fArr, fArrA);
    }

    @Override // androidx.compose.ui.layout.c0
    public final void F(float[] fArr) {
        o1 o1VarA = i0.a(this.p);
        g1 g1VarC1 = C1(com.facebook.internal.x.O(this));
        F1(g1VarC1, fArr);
        if (o1VarA instanceof androidx.compose.ui.input.pointer.e) {
            ((androidx.compose.ui.platform.u) ((androidx.compose.ui.input.pointer.e) o1VarA)).s(fArr);
            return;
        }
        long jQ = g1VarC1.Q(0L);
        if ((9223372034707292159L & jQ) != 9205357640488583168L) {
            androidx.compose.ui.graphics.n0.f(fArr, Float.intBitsToFloat((int) (jQ >> 32)), Float.intBitsToFloat((int) (jQ & 4294967295L)));
        }
    }

    public final void F1(g1 g1Var, float[] fArr) {
        while (!this.equals(g1Var)) {
            n1 n1Var = this.O;
            if (n1Var != null) {
                androidx.compose.ui.graphics.n0.e(fArr, ((androidx.compose.ui.platform.o1) n1Var).b());
            }
            long j2 = this.C;
            if (!androidx.compose.ui.unit.k.b(j2, 0L)) {
                float[] fArr2 = U;
                androidx.compose.ui.graphics.n0.d(fArr2);
                androidx.compose.ui.graphics.n0.f(fArr2, (int) (j2 >> 32), (int) (j2 & 4294967295L));
                androidx.compose.ui.graphics.n0.e(fArr, fArr2);
            }
            this = this.t;
            this.getClass();
        }
    }

    @Override // androidx.compose.ui.layout.c0
    public final androidx.compose.ui.geometry.c G(androidx.compose.ui.layout.c0 c0Var, boolean z) {
        if (!h1().n) {
            androidx.compose.ui.internal.a.c("LayoutCoordinate operations are only valid when isAttached is true");
        }
        if (!c0Var.f()) {
            androidx.compose.ui.internal.a.c("LayoutCoordinates " + c0Var + " is not attached!");
        }
        g1 g1VarC1 = C1(c0Var);
        g1VarC1.q1();
        g1 g1VarD1 = d1(g1VarC1);
        androidx.compose.ui.geometry.a aVar = this.E;
        if (aVar == null) {
            aVar = new androidx.compose.ui.geometry.a();
            this.E = aVar;
        }
        aVar.f6988a = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
        aVar.b = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
        aVar.f6989c = (int) (c0Var.g() >> 32);
        aVar.f6990d = (int) (c0Var.g() & 4294967295L);
        while (g1VarC1 != g1VarD1) {
            g1VarC1.y1(aVar, z, false);
            if (aVar.b()) {
                return androidx.compose.ui.geometry.c.f6992e;
            }
            g1VarC1 = g1VarC1.t;
            g1VarC1.getClass();
        }
        W0(g1VarD1, aVar, z);
        return new androidx.compose.ui.geometry.c(aVar.f6988a, aVar.b, aVar.f6989c, aVar.f6990d);
    }

    public final void G1(Function1 function1, boolean z) {
        o1 o1Var;
        androidx.compose.runtime.collection.c cVar;
        Reference referencePoll;
        if (function1 != null && this.P != null) {
            androidx.compose.ui.internal.a.a("layerBlock can't be provided when explicitLayer is provided");
        }
        f0 f0Var = this.p;
        boolean z2 = (!z && this.w == function1 && Intrinsics.e(this.x, f0Var.z) && this.y == f0Var.A) ? false : true;
        this.x = f0Var.z;
        this.y = f0Var.A;
        boolean zH = f0Var.H();
        Function0 function0 = this.M;
        if (zH && function1 != null) {
            this.w = function1;
            if (this.O != null) {
                if (z2) {
                    H1(true);
                    return;
                }
                return;
            }
            o1 o1VarA = i0.a(f0Var);
            Function2 function2 = this.L;
            if (function2 == null) {
                NodeCoordinator$drawBlock$1 nodeCoordinator$drawBlock$1 = new NodeCoordinator$drawBlock$1(this, new NodeCoordinator$drawBlock$drawBlockCallToDrawModifiers$1(this));
                this.L = nodeCoordinator$drawBlock$1;
                function2 = nodeCoordinator$drawBlock$1;
            }
            n1 n1VarI = ((androidx.compose.ui.platform.u) o1VarA).i(function2, function0, null);
            androidx.compose.ui.platform.o1 o1Var2 = (androidx.compose.ui.platform.o1) n1VarI;
            o1Var2.e(this.f7712c);
            o1Var2.d(this.C);
            this.O = n1VarI;
            H1(true);
            f0Var.K = true;
            ((NodeCoordinator$invalidateParentLayer$1) function0).invoke();
            return;
        }
        this.w = null;
        n1 n1Var = this.O;
        if (n1Var != null) {
            androidx.compose.ui.platform.o1 o1Var3 = (androidx.compose.ui.platform.o1) n1Var;
            if (!in.swiggy.android.feature.logout.a.K(o1Var3.b())) {
                f0Var.N(this);
            }
            o1Var3.f8105d = null;
            o1Var3.f8106e = null;
            o1Var3.f8108g = true;
            o1Var3.f(false);
            androidx.compose.ui.graphics.g0 g0Var = o1Var3.b;
            if (g0Var != null) {
                g0Var.b(o1Var3.f8103a);
                androidx.compose.ui.platform.u uVar = o1Var3.f8104c;
                androidx.work.impl.model.m mVar = uVar.f2;
                do {
                    ReferenceQueue referenceQueue = (ReferenceQueue) mVar.b;
                    cVar = (androidx.compose.runtime.collection.c) mVar.f12634a;
                    referencePoll = referenceQueue.poll();
                    if (referencePoll != null) {
                        cVar.j(referencePoll);
                    }
                } while (referencePoll != null);
                cVar.b(new WeakReference(o1Var3, (ReferenceQueue) mVar.b));
                uVar.E.j(o1Var3);
            }
            this.O = null;
            f0Var.K = true;
            ((NodeCoordinator$invalidateParentLayer$1) function0).invoke();
            if (h1().n && f0Var.I() && (o1Var = f0Var.o) != null) {
                ((androidx.compose.ui.platform.u) o1Var).y(f0Var);
            }
        }
        this.N = false;
    }

    public final void H1(boolean z) {
        char c2;
        androidx.compose.ui.platform.u uVar;
        boolean z2;
        o1 o1Var;
        Function0 function0;
        int i2;
        Function0 function1;
        if (this.P != null) {
            return;
        }
        n1 n1Var = this.O;
        final Function1 function2 = this.w;
        if (n1Var == null) {
            if (function2 == null) {
                return;
            }
            androidx.compose.ui.internal.a.c("null layer with a non-null layerBlock");
            return;
        }
        if (function2 == null) {
            throw androidx.camera.camera2.internal.l.A("updateLayerParameters requires a non-null layerBlock");
        }
        androidx.compose.ui.graphics.w0 w0Var = S;
        w0Var.a();
        f0 f0Var = this.p;
        w0Var.s = f0Var.z;
        w0Var.t = f0Var.A;
        w0Var.r = com.facebook.appevents.cloudbridge.c.g0(this.f7712c);
        i0.a(f0Var).getSnapshotObserver().f7864a.d(new Function0<Unit>() { // from class: androidx.compose.ui.node.NodeCoordinator$updateLayerParameters$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                androidx.compose.ui.graphics.w0 w0Var2 = g1.S;
                function2.invoke(w0Var2);
                g1 g1Var = this;
                boolean zE = Intrinsics.e(g1Var.G, w0Var2.o);
                boolean z3 = g1Var.H;
                boolean z4 = w0Var2.p;
                boolean z5 = z3 != z4;
                if (!zE || z5) {
                    g1Var.G = w0Var2.o;
                    g1Var.H = z4;
                    if (g1Var.I && (z5 || (z4 && !zE))) {
                        g1Var.p.F();
                    }
                }
                g1Var.I = true;
                w0Var2.x = w0Var2.o.a(w0Var2.r, w0Var2.t, w0Var2.s);
                return Unit.f87273a;
            }
        }, this, NodeCoordinator$Companion$onCommitAffectingLayerParams$1.b);
        u uVar2 = this.F;
        if (uVar2 == null) {
            uVar2 = new u();
            this.F = uVar2;
        }
        u uVar3 = T;
        uVar3.getClass();
        uVar3.f7885a = uVar2.f7885a;
        uVar3.b = uVar2.b;
        uVar3.f7886c = uVar2.f7886c;
        uVar3.f7887d = uVar2.f7887d;
        uVar3.f7888e = uVar2.f7888e;
        uVar3.f7889f = uVar2.f7889f;
        uVar3.f7890g = uVar2.f7890g;
        uVar3.f7891h = uVar2.f7891h;
        uVar3.f7892i = uVar2.f7892i;
        float f2 = w0Var.b;
        uVar2.f7885a = f2;
        uVar2.b = w0Var.f7432c;
        uVar2.f7886c = w0Var.f7434e;
        uVar2.f7887d = w0Var.f7435f;
        uVar2.f7888e = w0Var.f7439j;
        uVar2.f7889f = w0Var.f7440k;
        uVar2.f7890g = w0Var.f7441l;
        uVar2.f7891h = w0Var.f7442m;
        long j2 = w0Var.n;
        uVar2.f7892i = j2;
        androidx.compose.ui.platform.o1 o1Var2 = (androidx.compose.ui.platform.o1) n1Var;
        androidx.compose.ui.platform.u uVar4 = o1Var2.f8104c;
        int i3 = w0Var.f7431a | o1Var2.n;
        o1Var2.f8113l = w0Var.t;
        o1Var2.f8112k = w0Var.s;
        int i4 = i3 & 4096;
        if (i4 != 0) {
            o1Var2.o = j2;
        }
        if ((i3 & 1) != 0) {
            androidx.compose.ui.graphics.layer.d dVar = o1Var2.f8103a.f7132a;
            if (dVar.z() != f2) {
                dVar.p(f2);
            }
        }
        if ((i3 & 2) != 0) {
            androidx.compose.ui.graphics.layer.b bVar = o1Var2.f8103a;
            float f3 = w0Var.f7432c;
            androidx.compose.ui.graphics.layer.d dVar2 = bVar.f7132a;
            if (dVar2.N() != f3) {
                dVar2.D(f3);
            }
        }
        if ((i3 & 4) != 0) {
            o1Var2.f8103a.f(w0Var.f7433d);
        }
        if ((i3 & 8) != 0) {
            androidx.compose.ui.graphics.layer.b bVar2 = o1Var2.f8103a;
            float f4 = w0Var.f7434e;
            androidx.compose.ui.graphics.layer.d dVar3 = bVar2.f7132a;
            if (dVar3.I() != f4) {
                dVar3.L(f4);
            }
        }
        if ((i3 & 16) != 0) {
            androidx.compose.ui.graphics.layer.b bVar3 = o1Var2.f8103a;
            float f5 = w0Var.f7435f;
            androidx.compose.ui.graphics.layer.d dVar4 = bVar3.f7132a;
            if (dVar4.H() != f5) {
                dVar4.c(f5);
            }
        }
        if ((i3 & 32) != 0) {
            androidx.compose.ui.graphics.layer.b bVar4 = o1Var2.f8103a;
            float f6 = w0Var.f7436g;
            androidx.compose.ui.graphics.layer.d dVar5 = bVar4.f7132a;
            if (dVar5.M() != f6) {
                dVar5.A(f6);
                bVar4.f7137g = true;
                bVar4.a();
            }
            if (w0Var.f7436g > in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO && !o1Var2.t && (function1 = o1Var2.f8106e) != null) {
                function1.invoke();
            }
        }
        if ((i3 & 64) != 0) {
            androidx.compose.ui.graphics.layer.b bVar5 = o1Var2.f8103a;
            long j3 = w0Var.f7437h;
            androidx.compose.ui.graphics.layer.d dVar6 = bVar5.f7132a;
            if (!androidx.compose.ui.graphics.a0.d(j3, dVar6.m())) {
                dVar6.o(j3);
            }
        }
        if ((i3 & 128) != 0) {
            androidx.compose.ui.graphics.layer.b bVar6 = o1Var2.f8103a;
            long j4 = w0Var.f7438i;
            androidx.compose.ui.graphics.layer.d dVar7 = bVar6.f7132a;
            if (!androidx.compose.ui.graphics.a0.d(j4, dVar7.n())) {
                dVar7.s(j4);
            }
        }
        if ((i3 & 1024) != 0) {
            androidx.compose.ui.graphics.layer.b bVar7 = o1Var2.f8103a;
            float f7 = w0Var.f7441l;
            androidx.compose.ui.graphics.layer.d dVar8 = bVar7.f7132a;
            if (dVar8.l() != f7) {
                dVar8.B(f7);
            }
        }
        if ((i3 & 256) != 0) {
            androidx.compose.ui.graphics.layer.b bVar8 = o1Var2.f8103a;
            float f8 = w0Var.f7439j;
            androidx.compose.ui.graphics.layer.d dVar9 = bVar8.f7132a;
            if (dVar9.J() != f8) {
                dVar9.w(f8);
            }
        }
        if ((i3 & 512) != 0) {
            androidx.compose.ui.graphics.layer.b bVar9 = o1Var2.f8103a;
            float f9 = w0Var.f7440k;
            androidx.compose.ui.graphics.layer.d dVar10 = bVar9.f7132a;
            if (dVar10.j() != f9) {
                dVar10.y(f9);
            }
        }
        if ((i3 & Barcode.FORMAT_PDF417) != 0) {
            androidx.compose.ui.graphics.layer.b bVar10 = o1Var2.f8103a;
            float f10 = w0Var.f7442m;
            androidx.compose.ui.graphics.layer.d dVar11 = bVar10.f7132a;
            if (dVar11.q() != f10) {
                dVar11.u(f10);
            }
        }
        if (i4 != 0) {
            long j5 = o1Var2.o;
            c2 = SafeJsonPrimitive.NULL_CHAR;
            boolean zA = androidx.compose.ui.graphics.f1.a(j5, androidx.compose.ui.graphics.f1.b);
            androidx.compose.ui.graphics.layer.b bVar11 = o1Var2.f8103a;
            if (!zA) {
                long jFloatToRawIntBits = (((long) Float.floatToRawIntBits(Float.intBitsToFloat((int) (o1Var2.o & 4294967295L)) * ((int) (o1Var2.f8107f & 4294967295L)))) & 4294967295L) | (((long) Float.floatToRawIntBits(Float.intBitsToFloat((int) (o1Var2.o >> 32)) * ((int) (o1Var2.f8107f >> 32)))) << 32);
                if (!androidx.compose.ui.geometry.b.b(bVar11.v, jFloatToRawIntBits)) {
                    bVar11.v = jFloatToRawIntBits;
                    bVar11.f7132a.F(jFloatToRawIntBits);
                }
            } else if (!androidx.compose.ui.geometry.b.b(bVar11.v, 9205357640488583168L)) {
                bVar11.v = 9205357640488583168L;
                bVar11.f7132a.F(9205357640488583168L);
            }
        } else {
            c2 = SafeJsonPrimitive.NULL_CHAR;
        }
        if ((i3 & 16384) != 0) {
            androidx.compose.ui.graphics.layer.b bVar12 = o1Var2.f8103a;
            boolean z3 = w0Var.p;
            if (bVar12.w != z3) {
                bVar12.w = z3;
                bVar12.f7137g = true;
                bVar12.a();
            }
        }
        if ((131072 & i3) != 0) {
            androidx.compose.ui.graphics.layer.b bVar13 = o1Var2.f8103a;
            androidx.compose.ui.graphics.v vVar = w0Var.u;
            androidx.compose.ui.graphics.layer.d dVar12 = bVar13.f7132a;
            if (!Intrinsics.e(dVar12.b(), vVar)) {
                dVar12.v(vVar);
            }
        }
        if ((262144 & i3) != 0) {
            androidx.compose.ui.graphics.layer.b bVar14 = o1Var2.f8103a;
            androidx.compose.ui.graphics.b0 b0Var = w0Var.v;
            androidx.compose.ui.graphics.layer.d dVar13 = bVar14.f7132a;
            if (!Intrinsics.e(dVar13.h(), b0Var)) {
                dVar13.E(b0Var);
            }
        }
        if ((524288 & i3) != 0) {
            androidx.compose.ui.graphics.layer.b bVar15 = o1Var2.f8103a;
            int i5 = w0Var.w;
            androidx.compose.ui.graphics.layer.d dVar14 = bVar15.f7132a;
            if (dVar14.x() != i5) {
                dVar14.e(i5);
            }
        }
        if ((32768 & i3) != 0) {
            androidx.compose.ui.graphics.layer.b bVar16 = o1Var2.f8103a;
            int i6 = w0Var.q;
            if (i6 == 0) {
                i2 = 0;
            } else if (i6 == 1) {
                i2 = 1;
            } else {
                i2 = 2;
                if (i6 != 2) {
                    defpackage.e.f("Not supported composition strategy");
                    return;
                }
            }
            androidx.compose.ui.graphics.layer.d dVar15 = bVar16.f7132a;
            if (dVar15.g() != i2) {
                dVar15.K(i2);
            }
        }
        if ((i3 & 7963) != 0) {
            o1Var2.q = true;
            o1Var2.r = true;
        }
        if (Intrinsics.e(o1Var2.p, w0Var.x)) {
            uVar = uVar4;
            z2 = false;
        } else {
            androidx.compose.ui.graphics.i0 i0Var = w0Var.x;
            o1Var2.p = i0Var;
            if (i0Var == null) {
                uVar = uVar4;
            } else {
                androidx.compose.ui.graphics.layer.b bVar17 = o1Var2.f8103a;
                if (i0Var instanceof androidx.compose.ui.graphics.p0) {
                    androidx.compose.ui.geometry.c cVar = ((androidx.compose.ui.graphics.p0) i0Var).f7200c;
                    float f11 = cVar.f6993a;
                    float f12 = cVar.b;
                    uVar = uVar4;
                    bVar17.g(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, (((long) Float.floatToRawIntBits(f11)) << c2) | (((long) Float.floatToRawIntBits(f12)) & 4294967295L), (((long) Float.floatToRawIntBits(cVar.f6994c - f11)) << c2) | (((long) Float.floatToRawIntBits(cVar.f6995d - f12)) & 4294967295L));
                } else {
                    uVar = uVar4;
                    if (i0Var instanceof androidx.compose.ui.graphics.o0) {
                        androidx.compose.ui.graphics.l lVar = ((androidx.compose.ui.graphics.o0) i0Var).f7199c;
                        bVar17.f7141k = null;
                        bVar17.f7139i = 9205357640488583168L;
                        bVar17.f7138h = 0L;
                        bVar17.f7140j = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
                        bVar17.f7137g = true;
                        bVar17.n = false;
                        bVar17.f7142l = lVar;
                        bVar17.a();
                    } else {
                        if (!(i0Var instanceof androidx.compose.ui.graphics.q0)) {
                            androidx.work.impl.model.p.j();
                            return;
                        }
                        androidx.compose.ui.graphics.q0 q0Var = (androidx.compose.ui.graphics.q0) i0Var;
                        androidx.compose.ui.graphics.l lVar2 = q0Var.f7217d;
                        if (lVar2 != null) {
                            bVar17.f7141k = null;
                            bVar17.f7139i = 9205357640488583168L;
                            bVar17.f7138h = 0L;
                            bVar17.f7140j = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
                            bVar17.f7137g = true;
                            bVar17.n = false;
                            bVar17.f7142l = lVar2;
                            bVar17.a();
                        } else {
                            androidx.compose.ui.geometry.d dVar16 = q0Var.f7216c;
                            bVar17.g(Float.intBitsToFloat((int) (dVar16.f7002h >> c2)), (((long) Float.floatToRawIntBits(dVar16.f6996a)) << c2) | (((long) Float.floatToRawIntBits(dVar16.b)) & 4294967295L), (((long) Float.floatToRawIntBits(dVar16.b())) << c2) | (((long) Float.floatToRawIntBits(dVar16.a())) & 4294967295L));
                        }
                    }
                }
                if (Build.VERSION.SDK_INT < 33 && (((i0Var instanceof androidx.compose.ui.graphics.o0) || ((i0Var instanceof androidx.compose.ui.graphics.q0) && !com.bumptech.glide.d.f0(((androidx.compose.ui.graphics.q0) i0Var).f7216c))) && (function0 = o1Var2.f8106e) != null)) {
                    function0.invoke();
                }
            }
            z2 = true;
        }
        o1Var2.n = w0Var.f7431a;
        if (i3 != 0 || z2) {
            if (Build.VERSION.SDK_INT >= 26) {
                e3.a(uVar);
            } else {
                uVar.invalidate();
            }
            if (androidx.compose.ui.platform.u.o()) {
                uVar.M(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
            }
        }
        boolean z4 = this.v;
        this.v = w0Var.p;
        this.z = w0Var.f7433d;
        boolean z5 = uVar3.f7885a == uVar2.f7885a && uVar3.b == uVar2.b && uVar3.f7886c == uVar2.f7886c && uVar3.f7887d == uVar2.f7887d && uVar3.f7888e == uVar2.f7888e && uVar3.f7889f == uVar2.f7889f && uVar3.f7890g == uVar2.f7890g && uVar3.f7891h == uVar2.f7891h && androidx.compose.ui.graphics.f1.a(uVar3.f7892i, uVar2.f7892i);
        if (z && ((!z5 || z4 != this.v) && (o1Var = f0Var.o) != null)) {
            ((androidx.compose.ui.platform.u) o1Var).y(f0Var);
        }
        if (z5) {
            return;
        }
        f0Var.N(this);
        if (f0Var.Q > 0) {
            androidx.compose.ui.platform.u uVar5 = (androidx.compose.ui.platform.u) i0.a(f0Var);
            androidx.work.impl.model.e eVar = uVar5.W.f7880e;
            eVar.getClass();
            if (f0Var.Q > 0) {
                ((androidx.compose.runtime.collection.c) eVar.b).b(f0Var);
                f0Var.P = true;
            }
            uVar5.F(null);
        }
    }

    public final boolean I1(long j2) {
        if ((((9187343241974906880L ^ (j2 & 9187343241974906880L)) - 4294967297L) & (-9223372034707292160L)) != 0) {
            return false;
        }
        n1 n1Var = this.O;
        if (n1Var != null && this.v) {
            float fIntBitsToFloat = Float.intBitsToFloat((int) (j2 >> 32));
            float fIntBitsToFloat2 = Float.intBitsToFloat((int) (j2 & 4294967295L));
            androidx.compose.ui.graphics.layer.b bVar = ((androidx.compose.ui.platform.o1) n1Var).f8103a;
            if (!(bVar.w ? com.payu.crashlogger.e.I(bVar.d(), fIntBitsToFloat, fIntBitsToFloat2) : true)) {
                return false;
            }
        }
        return true;
    }

    @Override // androidx.compose.ui.node.n0
    public final n0 L0() {
        return this.s;
    }

    @Override // androidx.compose.ui.node.n0
    public final androidx.compose.ui.layout.c0 M0() {
        return this;
    }

    @Override // androidx.compose.ui.node.n0
    public final boolean N0() {
        return this.A != null;
    }

    @Override // androidx.compose.ui.node.n0
    public final f0 O0() {
        return this.p;
    }

    @Override // androidx.compose.ui.node.n0
    public final androidx.compose.ui.layout.a1 P0() {
        androidx.compose.ui.layout.a1 a1Var = this.A;
        if (a1Var != null) {
            return a1Var;
        }
        defpackage.e.f("Asking for measurement result of unmeasured layout modifier");
        return null;
    }

    @Override // androidx.compose.ui.layout.c0
    public final long Q(long j2) {
        if (!h1().n) {
            androidx.compose.ui.internal.a.c("LayoutCoordinate operations are only valid when isAttached is true");
        }
        return ((androidx.compose.ui.platform.u) i0.a(this.p)).t(e0(j2));
    }

    @Override // androidx.compose.ui.node.n0
    public final n0 Q0() {
        return this.t;
    }

    @Override // androidx.compose.ui.node.n0
    public final long R0() {
        return this.C;
    }

    @Override // androidx.compose.ui.node.n0
    public final void V0() {
        androidx.compose.ui.graphics.layer.b bVar = this.P;
        long j2 = this.C;
        if (bVar != null) {
            w0(j2, this.D, bVar);
        } else {
            z0(j2, this.D, this.w);
        }
    }

    public final void W0(g1 g1Var, androidx.compose.ui.geometry.a aVar, boolean z) {
        if (g1Var == this) {
            return;
        }
        g1 g1Var2 = this.t;
        if (g1Var2 != null) {
            g1Var2.W0(g1Var, aVar, z);
        }
        long j2 = this.C;
        float f2 = (int) (j2 >> 32);
        aVar.f6988a -= f2;
        aVar.f6989c -= f2;
        float f3 = (int) (j2 & 4294967295L);
        aVar.b -= f3;
        aVar.f6990d -= f3;
        n1 n1Var = this.O;
        if (n1Var != null) {
            androidx.compose.ui.platform.o1 o1Var = (androidx.compose.ui.platform.o1) n1Var;
            float[] fArrA = o1Var.a();
            if (!o1Var.s) {
                if (fArrA == null) {
                    aVar.f6988a = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
                    aVar.b = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
                    aVar.f6989c = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
                    aVar.f6990d = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
                } else {
                    androidx.compose.ui.graphics.n0.c(fArrA, aVar);
                }
            }
            if (this.v && z) {
                long j3 = this.f7712c;
                aVar.a(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, (int) (j3 >> 32), (int) (j3 & 4294967295L));
            }
        }
    }

    public final long X0(g1 g1Var, long j2, boolean z) {
        if (g1Var == this) {
            return j2;
        }
        g1 g1Var2 = this.t;
        return (g1Var2 == null || Intrinsics.e(g1Var, g1Var2)) ? e1(j2, z) : e1(g1Var2.X0(g1Var, j2, z), z);
    }

    @Override // androidx.compose.ui.layout.c0
    public final androidx.compose.ui.layout.c0 Y() {
        boolean z = h1().n;
        f0 f0Var = this.p;
        if (!z) {
            StringBuilder sb = new StringBuilder("LayoutCoordinate operations are only valid when isAttached is true");
            for (f0 f0VarV = f0Var; f0VarV != null; f0VarV = f0VarV.v()) {
                sb.append("\n|");
                sb.append(f0VarV);
                sb.append(" isAttached=");
                sb.append(f0VarV.H());
                sb.append(" modifier=");
                sb.append(f0VarV.L);
                sb.append(" tail=");
                sb.append(h1());
            }
            androidx.compose.ui.internal.a.c(sb.toString());
        }
        q1();
        return ((g1) f0Var.G.f7781e).t;
    }

    public final long Y0(long j2) {
        float fIntBitsToFloat = Float.intBitsToFloat((int) (j2 >> 32)) - m0();
        float fIntBitsToFloat2 = Float.intBitsToFloat((int) (j2 & 4294967295L)) - k0();
        return (((long) Float.floatToRawIntBits(Math.max(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, fIntBitsToFloat / 2.0f))) << 32) | (((long) Float.floatToRawIntBits(Math.max(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, fIntBitsToFloat2 / 2.0f))) & 4294967295L);
    }

    public final float Z0(long j2, long j3) {
        if (m0() >= Float.intBitsToFloat((int) (j3 >> 32)) && k0() >= Float.intBitsToFloat((int) (j3 & 4294967295L))) {
            return Float.POSITIVE_INFINITY;
        }
        long jY0 = Y0(j3);
        float fIntBitsToFloat = Float.intBitsToFloat((int) (jY0 >> 32));
        float fIntBitsToFloat2 = Float.intBitsToFloat((int) (jY0 & 4294967295L));
        float fIntBitsToFloat3 = Float.intBitsToFloat((int) (j2 >> 32));
        float fMax = Math.max(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, fIntBitsToFloat3 < in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO ? -fIntBitsToFloat3 : fIntBitsToFloat3 - m0());
        float fIntBitsToFloat4 = Float.intBitsToFloat((int) (j2 & 4294967295L));
        long jFloatToRawIntBits = (((long) Float.floatToRawIntBits(fMax)) << 32) | (((long) Float.floatToRawIntBits(Math.max(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, fIntBitsToFloat4 < in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO ? -fIntBitsToFloat4 : fIntBitsToFloat4 - k0()))) & 4294967295L);
        if (fIntBitsToFloat > in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO || fIntBitsToFloat2 > in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO) {
            int i2 = (int) (jFloatToRawIntBits >> 32);
            if (Float.intBitsToFloat(i2) <= fIntBitsToFloat) {
                int i3 = (int) (jFloatToRawIntBits & 4294967295L);
                if (Float.intBitsToFloat(i3) <= fIntBitsToFloat2) {
                    float fIntBitsToFloat5 = Float.intBitsToFloat(i2);
                    float fIntBitsToFloat6 = Float.intBitsToFloat(i3);
                    return (fIntBitsToFloat6 * fIntBitsToFloat6) + (fIntBitsToFloat5 * fIntBitsToFloat5);
                }
            }
        }
        return Float.POSITIVE_INFINITY;
    }

    public final void a1(androidx.compose.ui.graphics.y yVar, androidx.compose.ui.graphics.layer.b bVar) {
        n1 n1Var = this.O;
        if (n1Var == null) {
            long j2 = this.C;
            float f2 = (int) (j2 >> 32);
            float f3 = (int) (j2 & 4294967295L);
            yVar.g(f2, f3);
            b1(yVar, bVar);
            yVar.g(-f2, -f3);
            return;
        }
        androidx.compose.ui.platform.o1 o1Var = (androidx.compose.ui.platform.o1) n1Var;
        androidx.compose.ui.graphics.drawscope.b bVar2 = o1Var.f8114m;
        o1Var.g();
        o1Var.t = o1Var.f8103a.f7132a.M() > in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
        androidx.work.impl.model.z zVar = bVar2.b;
        zVar.O(yVar);
        zVar.f12685c = bVar;
        com.facebook.appevents.internal.e.o(bVar2, o1Var.f8103a);
    }

    @Override // androidx.compose.ui.node.p1
    public final boolean b0() {
        return (this.O == null || this.u || !this.p.H()) ? false : true;
    }

    public final void b1(androidx.compose.ui.graphics.y yVar, androidx.compose.ui.graphics.layer.b bVar) {
        g1 g1Var;
        androidx.compose.ui.graphics.y yVar2;
        androidx.compose.ui.graphics.layer.b bVar2;
        androidx.compose.ui.p pVarI1 = i1(4);
        if (pVarI1 == null) {
            w1(yVar, bVar);
            return;
        }
        f0 f0Var = this.p;
        f0Var.getClass();
        h0 sharedDrawScope = i0.a(f0Var).getSharedDrawScope();
        long jG0 = com.facebook.appevents.cloudbridge.c.g0(this.f7712c);
        sharedDrawScope.getClass();
        androidx.compose.runtime.collection.c cVar = null;
        while (pVarI1 != null) {
            if (pVarI1 instanceof o) {
                g1Var = this;
                yVar2 = yVar;
                bVar2 = bVar;
                sharedDrawScope.b(yVar2, jG0, g1Var, (o) pVarI1, bVar2);
            } else {
                g1Var = this;
                yVar2 = yVar;
                bVar2 = bVar;
                if ((pVarI1.f7912c & 4) != 0 && (pVarI1 instanceof j)) {
                    int i2 = 0;
                    for (androidx.compose.ui.p pVar = ((j) pVarI1).p; pVar != null; pVar = pVar.f7915f) {
                        if ((pVar.f7912c & 4) != 0) {
                            i2++;
                            if (i2 == 1) {
                                pVarI1 = pVar;
                            } else {
                                if (cVar == null) {
                                    cVar = new androidx.compose.runtime.collection.c(new androidx.compose.ui.p[16]);
                                }
                                if (pVarI1 != null) {
                                    cVar.b(pVarI1);
                                    pVarI1 = null;
                                }
                                cVar.b(pVar);
                            }
                        }
                    }
                    if (i2 == 1) {
                    }
                }
                yVar = yVar2;
                this = g1Var;
                bVar = bVar2;
            }
            pVarI1 = k.c(cVar);
            yVar = yVar2;
            this = g1Var;
            bVar = bVar2;
        }
    }

    @Override // androidx.compose.ui.layout.c0
    public final long c(androidx.compose.ui.layout.c0 c0Var, long j2, boolean z) {
        if (c0Var instanceof androidx.compose.ui.layout.v0) {
            androidx.compose.ui.layout.v0 v0Var = (androidx.compose.ui.layout.v0) c0Var;
            v0Var.f7729a.Z0().q1();
            return v0Var.c(this, j2 ^ (-9223372034707292160L), z) ^ (-9223372034707292160L);
        }
        g1 g1VarC1 = C1(c0Var);
        g1VarC1.q1();
        g1 g1VarD1 = d1(g1VarC1);
        while (g1VarC1 != g1VarD1) {
            n1 n1Var = g1VarC1.O;
            if (n1Var != null) {
                androidx.compose.ui.platform.o1 o1Var = (androidx.compose.ui.platform.o1) n1Var;
                float[] fArrB = o1Var.b();
                if (!o1Var.s) {
                    j2 = androidx.compose.ui.graphics.n0.b(j2, fArrB);
                }
            }
            if (z || !g1VarC1.f7848i) {
                j2 = com.facebook.appevents.c.M(j2, g1VarC1.C);
            }
            g1VarC1 = g1VarC1.t;
            g1VarC1.getClass();
        }
        return X0(g1VarD1, j2, z);
    }

    public abstract void c1();

    @Override // androidx.compose.ui.layout.c0
    public final long d(androidx.compose.ui.layout.c0 c0Var, long j2) {
        return c(c0Var, j2, true);
    }

    public final g1 d1(g1 g1Var) {
        f0 f0VarV = g1Var.p;
        f0 f0Var = this.p;
        if (f0VarV == f0Var) {
            androidx.compose.ui.p pVarH1 = g1Var.h1();
            androidx.compose.ui.p pVarH2 = h1();
            if (!pVarH2.f7911a.n) {
                androidx.compose.ui.internal.a.c("visitLocalAncestors called on an unattached node");
            }
            for (androidx.compose.ui.p pVar = pVarH2.f7911a.f7914e; pVar != null; pVar = pVar.f7914e) {
                if ((pVar.f7912c & 2) != 0 && pVar == pVarH1) {
                    return g1Var;
                }
            }
            return this;
        }
        while (f0VarV.q > f0Var.q) {
            f0VarV = f0VarV.v();
            f0VarV.getClass();
        }
        f0 f0VarV2 = f0Var;
        while (f0VarV2.q > f0VarV.q) {
            f0VarV2 = f0VarV2.v();
            f0VarV2.getClass();
        }
        while (f0VarV != f0VarV2) {
            f0VarV = f0VarV.v();
            f0VarV2 = f0VarV2.v();
            if (f0VarV == null || f0VarV2 == null) {
                com.google.gson.internal.c.t("layouts are not part of the same hierarchy");
                return null;
            }
        }
        if (f0VarV2 != f0Var) {
            if (f0VarV != g1Var.p) {
                return (t) f0VarV.G.f7780d;
            }
            return g1Var;
        }
        return this;
    }

    @Override // androidx.compose.ui.layout.c0
    public final long e0(long j2) {
        if (!h1().n) {
            androidx.compose.ui.internal.a.c("LayoutCoordinate operations are only valid when isAttached is true");
        }
        q1();
        while (this != null) {
            f0 f0Var = this.p;
            if (this == ((g1) f0Var.G.f7781e) && !f0Var.f7803c) {
                long jB = i0.a(f0Var).getRectManager().b(f0Var);
                if (!androidx.compose.ui.unit.k.b(jB, 9223372034707292159L)) {
                    return com.facebook.appevents.c.M(j2, jB);
                }
            }
            n1 n1Var = this.O;
            if (n1Var != null) {
                androidx.compose.ui.platform.o1 o1Var = (androidx.compose.ui.platform.o1) n1Var;
                float[] fArrB = o1Var.b();
                if (!o1Var.s) {
                    j2 = androidx.compose.ui.graphics.n0.b(j2, fArrB);
                }
            }
            j2 = com.facebook.appevents.c.M(j2, this.C);
            this = this.t;
        }
        return j2;
    }

    public final long e1(long j2, boolean z) {
        if (z || !this.f7848i) {
            long j3 = this.C;
            float fIntBitsToFloat = Float.intBitsToFloat((int) (j2 >> 32)) - ((int) (j3 >> 32));
            j2 = (((long) Float.floatToRawIntBits(Float.intBitsToFloat((int) (j2 & 4294967295L)) - ((int) (j3 & 4294967295L)))) & 4294967295L) | (Float.floatToRawIntBits(fIntBitsToFloat) << 32);
        }
        n1 n1Var = this.O;
        if (n1Var != null) {
            androidx.compose.ui.platform.o1 o1Var = (androidx.compose.ui.platform.o1) n1Var;
            float[] fArrA = o1Var.a();
            if (fArrA == null) {
                return 9187343241974906880L;
            }
            if (!o1Var.s) {
                return androidx.compose.ui.graphics.n0.b(j2, fArrA);
            }
        }
        return j2;
    }

    @Override // androidx.compose.ui.layout.c0
    public final boolean f() {
        return h1().n;
    }

    public abstract o0 f1();

    @Override // androidx.compose.ui.layout.c0
    public final long g() {
        return this.f7712c;
    }

    public final long g1() {
        return this.x.H0(this.p.B.d());
    }

    @Override // androidx.compose.ui.layout.w
    public final LayoutDirection getLayoutDirection() {
        return this.p.A;
    }

    public abstract androidx.compose.ui.p h1();

    @Override // androidx.compose.ui.layout.c0
    public final long i(long j2) {
        if (!h1().n) {
            androidx.compose.ui.internal.a.c("LayoutCoordinate operations are only valid when isAttached is true");
        }
        androidx.compose.ui.layout.c0 c0VarO = com.facebook.internal.x.O(this);
        androidx.compose.ui.platform.u uVar = (androidx.compose.ui.platform.u) i0.a(this.p);
        uVar.C();
        return c(c0VarO, androidx.compose.ui.geometry.b.f(androidx.compose.ui.graphics.n0.b(j2, uVar.c1), c0VarO.e0(0L)), true);
    }

    public final androidx.compose.ui.p i1(int i2) {
        boolean zG = h1.g(i2);
        androidx.compose.ui.p pVarH1 = h1();
        if (!zG && (pVarH1 = pVarH1.f7914e) == null) {
            return null;
        }
        for (androidx.compose.ui.p pVarJ1 = j1(zG); pVarJ1 != null && (pVarJ1.f7913d & i2) != 0; pVarJ1 = pVarJ1.f7915f) {
            if ((pVarJ1.f7912c & i2) != 0) {
                return pVarJ1;
            }
            if (pVarJ1 == pVarH1) {
                return null;
            }
        }
        return null;
    }

    public final androidx.compose.ui.p j1(boolean z) {
        androidx.compose.ui.p pVarH1;
        c1 c1Var = this.p.G;
        if (((g1) c1Var.f7781e) == this) {
            return (androidx.compose.ui.p) c1Var.f7783g;
        }
        g1 g1Var = this.t;
        if (!z) {
            if (g1Var != null) {
                return g1Var.h1();
            }
            return null;
        }
        if (g1Var == null || (pVarH1 = g1Var.h1()) == null) {
            return null;
        }
        return pVarH1.f7915f;
    }

    @Override // androidx.compose.ui.layout.c0
    public final void k(androidx.compose.ui.layout.c0 c0Var, float[] fArr) {
        g1 g1VarC1 = C1(c0Var);
        g1VarC1.q1();
        g1 g1VarD1 = d1(g1VarC1);
        androidx.compose.ui.graphics.n0.d(fArr);
        g1VarC1.F1(g1VarD1, fArr);
        E1(g1VarD1, fArr);
    }

    public final void k1(androidx.compose.ui.p pVar, f1 f1Var, long j2, r rVar, int i2, boolean z) {
        if (pVar == null) {
            n1(f1Var, j2, rVar, i2, z);
            return;
        }
        if (!f1Var.f(pVar)) {
            k1(k.b(pVar, f1Var.a()), f1Var, j2, rVar, i2, z);
            return;
        }
        int i3 = rVar.f7872c;
        androidx.collection.l0 l0Var = rVar.f7871a;
        rVar.b(i3 + 1, l0Var.b);
        rVar.f7872c++;
        l0Var.a(pVar);
        rVar.b.a(org.slf4j.helpers.g.b(-1.0f, z, false));
        k1(k.b(pVar, f1Var.a()), f1Var, j2, rVar, i2, z);
        rVar.f7872c = i3;
    }

    @Override // androidx.compose.ui.unit.d
    public final float l0() {
        return this.p.z.l0();
    }

    public final void l1(androidx.compose.ui.p pVar, f1 f1Var, long j2, r rVar, int i2, boolean z, float f2) {
        if (pVar == null) {
            n1(f1Var, j2, rVar, i2, z);
            return;
        }
        if (!f1Var.f(pVar)) {
            l1(k.b(pVar, f1Var.a()), f1Var, j2, rVar, i2, z, f2);
            return;
        }
        int i3 = rVar.f7872c;
        androidx.collection.l0 l0Var = rVar.f7871a;
        rVar.b(i3 + 1, l0Var.b);
        rVar.f7872c++;
        l0Var.a(pVar);
        rVar.b.a(org.slf4j.helpers.g.b(f2, z, false));
        v1(k.b(pVar, f1Var.a()), f1Var, j2, rVar, i2, z, f2, true);
        rVar.f7872c = i3;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v10 */
    /* JADX WARN: Type inference failed for: r4v11 */
    /* JADX WARN: Type inference failed for: r4v12 */
    /* JADX WARN: Type inference failed for: r4v13 */
    /* JADX WARN: Type inference failed for: r4v14 */
    /* JADX WARN: Type inference failed for: r4v2 */
    /* JADX WARN: Type inference failed for: r4v3, types: [androidx.compose.ui.p] */
    /* JADX WARN: Type inference failed for: r4v6 */
    /* JADX WARN: Type inference failed for: r4v7, types: [androidx.compose.ui.p] */
    /* JADX WARN: Type inference failed for: r4v8, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r4v9 */
    /* JADX WARN: Type inference failed for: r5v0 */
    /* JADX WARN: Type inference failed for: r5v1 */
    /* JADX WARN: Type inference failed for: r5v10 */
    /* JADX WARN: Type inference failed for: r5v11 */
    /* JADX WARN: Type inference failed for: r5v2 */
    /* JADX WARN: Type inference failed for: r5v3, types: [androidx.compose.runtime.collection.c] */
    /* JADX WARN: Type inference failed for: r5v4 */
    /* JADX WARN: Type inference failed for: r5v5 */
    /* JADX WARN: Type inference failed for: r5v6, types: [androidx.compose.runtime.collection.c] */
    /* JADX WARN: Type inference failed for: r5v8 */
    /* JADX WARN: Type inference failed for: r5v9 */
    /* JADX WARN: Type inference failed for: r6v5 */
    @Override // androidx.compose.ui.layout.t1, androidx.compose.ui.layout.y0
    public final Object m() {
        f0 f0Var = this.p;
        if (!f0Var.G.X(64)) {
            return null;
        }
        h1();
        Ref$ObjectRef ref$ObjectRef = new Ref$ObjectRef();
        for (androidx.compose.ui.p pVar = (y1) f0Var.G.f7782f; pVar != null; pVar = pVar.f7914e) {
            if ((pVar.f7912c & 64) != 0) {
                ?? C = pVar;
                ?? cVar = 0;
                while (C != 0) {
                    if (C instanceof r1) {
                        ref$ObjectRef.f87429a = ((r1) C).r0(f0Var.z, ref$ObjectRef.f87429a);
                    } else if ((C.f7912c & 64) != 0 && (C instanceof j)) {
                        androidx.compose.ui.p pVar2 = ((j) C).p;
                        int i2 = 0;
                        C = C;
                        cVar = cVar;
                        while (pVar2 != null) {
                            if ((pVar2.f7912c & 64) != 0) {
                                i2++;
                                cVar = cVar;
                                if (i2 == 1) {
                                    C = pVar2;
                                } else {
                                    if (cVar == 0) {
                                        cVar = new androidx.compose.runtime.collection.c(new androidx.compose.ui.p[16]);
                                    }
                                    if (C != 0) {
                                        cVar.b(C);
                                        C = 0;
                                    }
                                    cVar.b(pVar2);
                                }
                            }
                            pVar2 = pVar2.f7915f;
                            C = C;
                            cVar = cVar;
                        }
                        if (i2 == 1) {
                        }
                    }
                    C = k.c(cVar);
                }
            }
        }
        return ref$ObjectRef.f87429a;
    }

    public final void m1(f1 f1Var, long j2, r rVar, int i2, boolean z) {
        boolean z2;
        boolean z3;
        androidx.compose.ui.p pVarI1 = i1(f1Var.a());
        if (!I1(j2)) {
            if (androidx.compose.ui.input.pointer.a0.b(i2, 1)) {
                float fZ0 = Z0(j2, g1());
                if ((Float.floatToRawIntBits(fZ0) & Integer.MAX_VALUE) < 2139095040) {
                    if (rVar.f7872c != rVar.f7871a.b - 1) {
                        if (in.swiggy.android.widgetlist.menufooter.di.a.j(rVar.a(), org.slf4j.helpers.g.b(fZ0, false, false)) <= 0) {
                            return;
                        }
                    }
                    l1(pVarI1, f1Var, j2, rVar, i2, false, fZ0);
                    return;
                }
                return;
            }
            return;
        }
        if (pVarI1 == null) {
            n1(f1Var, j2, rVar, i2, z);
            return;
        }
        float fIntBitsToFloat = Float.intBitsToFloat((int) (j2 >> 32));
        float fIntBitsToFloat2 = Float.intBitsToFloat((int) (j2 & 4294967295L));
        if (fIntBitsToFloat >= in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO && fIntBitsToFloat2 >= in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO && fIntBitsToFloat < m0() && fIntBitsToFloat2 < k0()) {
            k1(pVarI1, f1Var, j2, rVar, i2, z);
            return;
        }
        float fZ1 = !androidx.compose.ui.input.pointer.a0.b(i2, 1) ? Float.POSITIVE_INFINITY : Z0(j2, g1());
        if ((Float.floatToRawIntBits(fZ1) & Integer.MAX_VALUE) < 2139095040) {
            if (rVar.f7872c != rVar.f7871a.b - 1) {
                z2 = z;
                if (in.swiggy.android.widgetlist.menufooter.di.a.j(rVar.a(), org.slf4j.helpers.g.b(fZ1, z2, false)) > 0) {
                }
                v1(pVarI1, f1Var, j2, rVar, i2, z2, fZ1, z3);
            }
            z2 = z;
            z3 = true;
            v1(pVarI1, f1Var, j2, rVar, i2, z2, fZ1, z3);
        }
        z2 = z;
        z3 = false;
        v1(pVarI1, f1Var, j2, rVar, i2, z2, fZ1, z3);
    }

    public void n1(f1 f1Var, long j2, r rVar, int i2, boolean z) {
        g1 g1Var = this.s;
        if (g1Var != null) {
            g1Var.m1(f1Var, g1Var.e1(j2, true), rVar, i2, z);
        }
    }

    public final void o1() {
        n1 n1Var = this.O;
        if (n1Var != null) {
            ((androidx.compose.ui.platform.o1) n1Var).c();
            return;
        }
        g1 g1Var = this.t;
        if (g1Var != null) {
            g1Var.o1();
        }
    }

    public final boolean p1() {
        if (this.O != null && this.z <= in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO) {
            return true;
        }
        g1 g1Var = this.t;
        if (g1Var != null) {
            return g1Var.p1();
        }
        return false;
    }

    public final void q1() {
        this.p.H.b();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r7v10 */
    /* JADX WARN: Type inference failed for: r7v11 */
    /* JADX WARN: Type inference failed for: r7v12 */
    /* JADX WARN: Type inference failed for: r7v13 */
    /* JADX WARN: Type inference failed for: r7v14 */
    /* JADX WARN: Type inference failed for: r7v15 */
    /* JADX WARN: Type inference failed for: r7v4 */
    /* JADX WARN: Type inference failed for: r7v5, types: [androidx.compose.ui.p] */
    /* JADX WARN: Type inference failed for: r7v7, types: [androidx.compose.ui.p] */
    /* JADX WARN: Type inference failed for: r7v8 */
    /* JADX WARN: Type inference failed for: r7v9, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r8v0 */
    /* JADX WARN: Type inference failed for: r8v1 */
    /* JADX WARN: Type inference failed for: r8v10 */
    /* JADX WARN: Type inference failed for: r8v11 */
    /* JADX WARN: Type inference failed for: r8v2, types: [androidx.compose.runtime.collection.c] */
    /* JADX WARN: Type inference failed for: r8v3 */
    /* JADX WARN: Type inference failed for: r8v4 */
    /* JADX WARN: Type inference failed for: r8v5 */
    /* JADX WARN: Type inference failed for: r8v6, types: [androidx.compose.runtime.collection.c] */
    /* JADX WARN: Type inference failed for: r8v8 */
    /* JADX WARN: Type inference failed for: r8v9 */
    /* JADX WARN: Type inference failed for: r9v5 */
    public final void r1() {
        androidx.compose.ui.p pVarH1;
        boolean zG = h1.g(128);
        androidx.compose.ui.p pVarJ1 = j1(zG);
        if (pVarJ1 == null || (pVarJ1.f7911a.f7913d & 128) == 0) {
            return;
        }
        androidx.compose.runtime.snapshots.f fVarD = androidx.compose.runtime.snapshots.q.d();
        Function1 function1E = fVarD != null ? fVarD.e() : null;
        androidx.compose.runtime.snapshots.f fVarG = androidx.compose.runtime.snapshots.q.g(fVarD);
        try {
            if (!zG) {
                pVarH1 = h1().f7914e;
                if (pVarH1 == null) {
                }
                androidx.compose.runtime.snapshots.q.j(fVarD, fVarG, function1E);
            }
            pVarH1 = h1();
            for (androidx.compose.ui.p pVarJ2 = j1(zG); pVarJ2 != null && (pVarJ2.f7913d & 128) != 0; pVarJ2 = pVarJ2.f7915f) {
                if ((pVarJ2.f7912c & 128) != 0) {
                    ?? C = pVarJ2;
                    ?? cVar = 0;
                    while (C != 0) {
                        if (C instanceof x0) {
                            ((x0) C).a(this.f7712c);
                        } else if ((C.f7912c & 128) != 0 && (C instanceof j)) {
                            androidx.compose.ui.p pVar = ((j) C).p;
                            int i2 = 0;
                            C = C;
                            cVar = cVar;
                            while (pVar != null) {
                                if ((pVar.f7912c & 128) != 0) {
                                    i2++;
                                    cVar = cVar;
                                    if (i2 == 1) {
                                        C = pVar;
                                    } else {
                                        if (cVar == 0) {
                                            cVar = new androidx.compose.runtime.collection.c(new androidx.compose.ui.p[16]);
                                        }
                                        if (C != 0) {
                                            cVar.b(C);
                                            C = 0;
                                        }
                                        cVar.b(pVar);
                                    }
                                }
                                pVar = pVar.f7915f;
                                C = C;
                                cVar = cVar;
                            }
                            if (i2 == 1) {
                            }
                        }
                        C = k.c(cVar);
                    }
                }
                if (pVarJ2 == pVarH1) {
                    break;
                }
            }
            androidx.compose.runtime.snapshots.q.j(fVarD, fVarG, function1E);
        } catch (Throwable th) {
            androidx.compose.runtime.snapshots.q.j(fVarD, fVarG, function1E);
            throw th;
        }
    }

    @Override // androidx.compose.ui.unit.d
    public final float s0() {
        return this.p.z.s0();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v0 */
    /* JADX WARN: Type inference failed for: r4v1, types: [androidx.compose.ui.p] */
    /* JADX WARN: Type inference failed for: r4v10 */
    /* JADX WARN: Type inference failed for: r4v11 */
    /* JADX WARN: Type inference failed for: r4v3 */
    /* JADX WARN: Type inference failed for: r4v4, types: [androidx.compose.ui.p] */
    /* JADX WARN: Type inference failed for: r4v5, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r4v6 */
    /* JADX WARN: Type inference failed for: r4v7 */
    /* JADX WARN: Type inference failed for: r4v8 */
    /* JADX WARN: Type inference failed for: r4v9 */
    /* JADX WARN: Type inference failed for: r5v0 */
    /* JADX WARN: Type inference failed for: r5v1 */
    /* JADX WARN: Type inference failed for: r5v10 */
    /* JADX WARN: Type inference failed for: r5v11 */
    /* JADX WARN: Type inference failed for: r5v2 */
    /* JADX WARN: Type inference failed for: r5v3, types: [androidx.compose.runtime.collection.c] */
    /* JADX WARN: Type inference failed for: r5v4 */
    /* JADX WARN: Type inference failed for: r5v5 */
    /* JADX WARN: Type inference failed for: r5v6, types: [androidx.compose.runtime.collection.c] */
    /* JADX WARN: Type inference failed for: r5v8 */
    /* JADX WARN: Type inference failed for: r5v9 */
    /* JADX WARN: Type inference failed for: r6v4 */
    public final void s1() {
        boolean zG = h1.g(4194304);
        androidx.compose.ui.p pVarH1 = h1();
        if (!zG && (pVarH1 = pVarH1.f7914e) == null) {
            return;
        }
        for (androidx.compose.ui.p pVarJ1 = j1(zG); pVarJ1 != null && (pVarJ1.f7913d & 4194304) != 0; pVarJ1 = pVarJ1.f7915f) {
            if ((pVarJ1.f7912c & 4194304) != 0) {
                ?? C = pVarJ1;
                ?? cVar = 0;
                while (C != 0) {
                    if (C instanceof v) {
                        ((v) C).t(this);
                    } else if ((C.f7912c & 4194304) != 0 && (C instanceof j)) {
                        androidx.compose.ui.p pVar = ((j) C).p;
                        int i2 = 0;
                        C = C;
                        cVar = cVar;
                        while (pVar != null) {
                            if ((pVar.f7912c & 4194304) != 0) {
                                i2++;
                                cVar = cVar;
                                if (i2 == 1) {
                                    C = pVar;
                                } else {
                                    if (cVar == 0) {
                                        cVar = new androidx.compose.runtime.collection.c(new androidx.compose.ui.p[16]);
                                    }
                                    if (C != 0) {
                                        cVar.b(C);
                                        C = 0;
                                    }
                                    cVar.b(pVar);
                                }
                            }
                            pVar = pVar.f7915f;
                            C = C;
                            cVar = cVar;
                        }
                        if (i2 == 1) {
                        }
                    }
                    C = k.c(cVar);
                }
            }
            if (pVarJ1 == pVarH1) {
                return;
            }
        }
    }

    public final void t1() {
        this.u = true;
        ((NodeCoordinator$invalidateParentLayer$1) this.M).invoke();
        z1();
        if (androidx.compose.ui.unit.k.b(this.C, 0L)) {
            return;
        }
        this.p.N(this);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v0 */
    /* JADX WARN: Type inference failed for: r3v1, types: [androidx.compose.ui.p] */
    /* JADX WARN: Type inference failed for: r3v10 */
    /* JADX WARN: Type inference failed for: r3v11 */
    /* JADX WARN: Type inference failed for: r3v12 */
    /* JADX WARN: Type inference failed for: r3v4 */
    /* JADX WARN: Type inference failed for: r3v5, types: [androidx.compose.ui.p] */
    /* JADX WARN: Type inference failed for: r3v6, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r3v7 */
    /* JADX WARN: Type inference failed for: r3v8 */
    /* JADX WARN: Type inference failed for: r3v9 */
    /* JADX WARN: Type inference failed for: r4v0 */
    /* JADX WARN: Type inference failed for: r4v1 */
    /* JADX WARN: Type inference failed for: r4v10 */
    /* JADX WARN: Type inference failed for: r4v11 */
    /* JADX WARN: Type inference failed for: r4v2 */
    /* JADX WARN: Type inference failed for: r4v3, types: [androidx.compose.runtime.collection.c] */
    /* JADX WARN: Type inference failed for: r4v4 */
    /* JADX WARN: Type inference failed for: r4v5 */
    /* JADX WARN: Type inference failed for: r4v6, types: [androidx.compose.runtime.collection.c] */
    /* JADX WARN: Type inference failed for: r4v8 */
    /* JADX WARN: Type inference failed for: r4v9 */
    /* JADX WARN: Type inference failed for: r5v4 */
    public final void u1() {
        boolean zG = h1.g(1048576);
        androidx.compose.ui.p pVarJ1 = j1(zG);
        if (pVarJ1 == null || (pVarJ1.f7911a.f7913d & 1048576) == 0) {
            return;
        }
        androidx.compose.ui.p pVarH1 = h1();
        if (!zG && (pVarH1 = pVarH1.f7914e) == null) {
            return;
        }
        for (androidx.compose.ui.p pVarJ2 = j1(zG); pVarJ2 != null && (pVarJ2.f7913d & 1048576) != 0; pVarJ2 = pVarJ2.f7915f) {
            if ((pVarJ2.f7912c & 1048576) != 0) {
                ?? C = pVarJ2;
                ?? cVar = 0;
                while (C != 0) {
                    if (C instanceof d2) {
                        ((androidx.compose.ui.layout.o1) ((d2) C)).c1();
                    } else if ((C.f7912c & 1048576) != 0 && (C instanceof j)) {
                        androidx.compose.ui.p pVar = ((j) C).p;
                        int i2 = 0;
                        C = C;
                        cVar = cVar;
                        while (pVar != null) {
                            if ((pVar.f7912c & 1048576) != 0) {
                                i2++;
                                cVar = cVar;
                                if (i2 == 1) {
                                    C = pVar;
                                } else {
                                    if (cVar == 0) {
                                        cVar = new androidx.compose.runtime.collection.c(new androidx.compose.ui.p[16]);
                                    }
                                    if (C != 0) {
                                        cVar.b(C);
                                        C = 0;
                                    }
                                    cVar.b(pVar);
                                }
                            }
                            pVar = pVar.f7915f;
                            C = C;
                            cVar = cVar;
                        }
                        if (i2 == 1) {
                        }
                    }
                    C = k.c(cVar);
                }
            }
            if (pVarJ2 == pVarH1) {
                return;
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:60:0x0187 A[PHI: r3
  0x0187: PHI (r3v19 ??) = (r3v1 ??), (r3v1 ??), (r3v21 ??) binds: [B:42:0x0153, B:44:0x0157, B:58:0x0181] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v0 */
    /* JADX WARN: Type inference failed for: r2v1, types: [androidx.compose.ui.p] */
    /* JADX WARN: Type inference failed for: r2v12, types: [androidx.compose.ui.p] */
    /* JADX WARN: Type inference failed for: r2v13 */
    /* JADX WARN: Type inference failed for: r2v14, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r2v15 */
    /* JADX WARN: Type inference failed for: r2v16 */
    /* JADX WARN: Type inference failed for: r2v17 */
    /* JADX WARN: Type inference failed for: r2v18 */
    /* JADX WARN: Type inference failed for: r2v19 */
    /* JADX WARN: Type inference failed for: r2v20 */
    /* JADX WARN: Type inference failed for: r2v21 */
    /* JADX WARN: Type inference failed for: r3v0 */
    /* JADX WARN: Type inference failed for: r3v1 */
    /* JADX WARN: Type inference failed for: r3v19, types: [androidx.compose.runtime.collection.c] */
    /* JADX WARN: Type inference failed for: r3v20 */
    /* JADX WARN: Type inference failed for: r3v21 */
    /* JADX WARN: Type inference failed for: r3v22 */
    /* JADX WARN: Type inference failed for: r3v23, types: [androidx.compose.runtime.collection.c] */
    /* JADX WARN: Type inference failed for: r3v25 */
    /* JADX WARN: Type inference failed for: r3v26 */
    /* JADX WARN: Type inference failed for: r3v27 */
    /* JADX WARN: Type inference failed for: r3v28 */
    /* JADX WARN: Type inference failed for: r3v29 */
    /* JADX WARN: Type inference failed for: r4v16 */
    public final void v1(final androidx.compose.ui.p pVar, final f1 f1Var, final long j2, final r rVar, int i2, final boolean z, final float f2, final boolean z2) {
        ?? C;
        if (pVar == null) {
            n1(f1Var, j2, rVar, i2, z);
            return;
        }
        if (!f1Var.f(pVar)) {
            v1(k.b(pVar, f1Var.a()), f1Var, j2, rVar, i2, z, f2, z2);
            return;
        }
        int i3 = i2;
        if (androidx.compose.ui.input.pointer.a0.b(i3, 3) || androidx.compose.ui.input.pointer.a0.b(i3, 4)) {
            ?? r2 = pVar;
            ?? cVar = 0;
            while (r2 != 0) {
                if (r2 instanceof t1) {
                    long jZ = ((t1) r2).Z();
                    int i4 = (int) (j2 >> 32);
                    float fIntBitsToFloat = Float.intBitsToFloat(i4);
                    f0 f0Var = this.p;
                    if (fIntBitsToFloat < (-a2.a(jZ, f0Var.A))) {
                        break;
                    }
                    if (Float.intBitsToFloat(i4) >= a2.b(jZ, f0Var.A) + m0()) {
                        break;
                    }
                    int i5 = (int) (4294967295L & j2);
                    if (Float.intBitsToFloat(i5) < (-a2.d(jZ))) {
                        break;
                    }
                    if (Float.intBitsToFloat(i5) >= a2.c(jZ) + k0()) {
                        break;
                    }
                    final int i6 = i3;
                    Function0<Unit> function0 = new Function0<Unit>() { // from class: androidx.compose.ui.node.NodeCoordinator$outOfBoundsHit$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(0);
                        }

                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            this.b.v1(k.b(pVar, f1Var.a()), f1Var, j2, rVar, i6, z, f2, z2);
                            return Unit.f87273a;
                        }
                    };
                    androidx.collection.d0 d0Var = rVar.b;
                    androidx.collection.l0 l0Var = rVar.f7871a;
                    int i7 = rVar.f7872c;
                    int i8 = l0Var.b;
                    if (i7 == i8 - 1) {
                        rVar.b(i7 + 1, i8);
                        rVar.f7872c++;
                        l0Var.a(pVar);
                        d0Var.a(org.slf4j.helpers.g.b(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, z, true));
                        function0.invoke();
                        rVar.f7872c = i7;
                        return;
                    }
                    long jA = rVar.a();
                    int i9 = rVar.f7872c;
                    if (!in.swiggy.android.widgetlist.menufooter.di.a.A(jA)) {
                        if (in.swiggy.android.widgetlist.menufooter.di.a.p(jA) > in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO) {
                            int i10 = rVar.f7872c;
                            rVar.b(i10 + 1, l0Var.b);
                            rVar.f7872c++;
                            l0Var.a(pVar);
                            d0Var.a(org.slf4j.helpers.g.b(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, z, true));
                            function0.invoke();
                            rVar.f7872c = i10;
                            return;
                        }
                        return;
                    }
                    int i11 = l0Var.b;
                    int i12 = i11 - 1;
                    rVar.f7872c = i12;
                    rVar.b(i11, l0Var.b);
                    rVar.f7872c++;
                    l0Var.a(pVar);
                    d0Var.a(org.slf4j.helpers.g.b(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, z, true));
                    function0.invoke();
                    rVar.f7872c = i12;
                    if (in.swiggy.android.widgetlist.menufooter.di.a.p(rVar.a()) < in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO) {
                        rVar.b(i9 + 1, rVar.f7872c + 1);
                    }
                    rVar.f7872c = i9;
                    return;
                }
                if ((r2.f7912c & 16) == 0 || !(r2 instanceof j)) {
                    C = k.c(cVar);
                } else {
                    androidx.compose.ui.p pVar2 = ((j) r2).p;
                    int i13 = 0;
                    C = r2;
                    cVar = cVar;
                    while (pVar2 != null) {
                        if ((pVar2.f7912c & 16) != 0) {
                            i13++;
                            cVar = cVar;
                            if (i13 == 1) {
                                C = pVar2;
                            } else {
                                if (cVar == 0) {
                                    cVar = new androidx.compose.runtime.collection.c(new androidx.compose.ui.p[16]);
                                }
                                if (C != 0) {
                                    cVar.b(C);
                                    C = 0;
                                }
                                cVar.b(pVar2);
                            }
                        }
                        pVar2 = pVar2.f7915f;
                        C = C;
                        cVar = cVar;
                    }
                    if (i13 != 1) {
                        C = k.c(cVar);
                    }
                }
                i3 = i2;
                r2 = C;
                cVar = cVar;
            }
        }
        if (z2) {
            l1(pVar, f1Var, j2, rVar, i2, z, f2);
        } else {
            B1(pVar, f1Var, j2, rVar, i2, z, f2);
        }
    }

    @Override // androidx.compose.ui.layout.t1
    public abstract void w0(long j2, float f2, androidx.compose.ui.graphics.layer.b bVar);

    public abstract void w1(androidx.compose.ui.graphics.y yVar, androidx.compose.ui.graphics.layer.b bVar);

    @Override // androidx.compose.ui.layout.c0
    public final long x(long j2) {
        if (!h1().n) {
            androidx.compose.ui.internal.a.c("LayoutCoordinate operations are only valid when isAttached is true");
        }
        return c(com.facebook.internal.x.O(this), ((androidx.compose.ui.platform.u) i0.a(this.p)).G(j2), true);
    }

    public final void x1(long j2, float f2, Function1 function1, androidx.compose.ui.graphics.layer.b bVar) {
        f0 f0Var = this.p;
        if (bVar != null) {
            if (function1 != null) {
                androidx.compose.ui.internal.a.a("both ways to create layers shouldn't be used together");
            }
            if (this.P != bVar) {
                this.P = null;
                G1(null, false);
                this.P = bVar;
            }
            if (this.O == null) {
                o1 o1VarA = i0.a(f0Var);
                Function2 function2 = this.L;
                if (function2 == null) {
                    NodeCoordinator$drawBlock$1 nodeCoordinator$drawBlock$1 = new NodeCoordinator$drawBlock$1(this, new NodeCoordinator$drawBlock$drawBlockCallToDrawModifiers$1(this));
                    this.L = nodeCoordinator$drawBlock$1;
                    function2 = nodeCoordinator$drawBlock$1;
                }
                Function0 function0 = this.M;
                n1 n1VarI = ((androidx.compose.ui.platform.u) o1VarA).i(function2, function0, bVar);
                androidx.compose.ui.platform.o1 o1Var = (androidx.compose.ui.platform.o1) n1VarI;
                o1Var.e(this.f7712c);
                o1Var.d(j2);
                this.O = n1VarI;
                f0Var.K = true;
                ((NodeCoordinator$invalidateParentLayer$1) function0).invoke();
            }
        } else {
            if (this.P != null) {
                this.P = null;
                G1(null, false);
            }
            G1(function1, false);
        }
        if (!androidx.compose.ui.unit.k.b(this.C, j2)) {
            ((androidx.compose.ui.platform.u) i0.a(f0Var)).M(-4.0f);
            this.C = j2;
            n1 n1Var = this.O;
            if (n1Var != null) {
                ((androidx.compose.ui.platform.o1) n1Var).d(j2);
            } else {
                g1 g1Var = this.t;
                if (g1Var != null) {
                    g1Var.o1();
                }
            }
            f0Var.N(this);
            n0.T0(this);
            o1 o1Var2 = f0Var.o;
            if (o1Var2 != null) {
                ((androidx.compose.ui.platform.u) o1Var2).y(f0Var);
            }
        }
        this.D = f2;
        if (this == ((g1) f0Var.G.f7781e)) {
            i0.a(f0Var).getRectManager().f(f0Var);
        }
        if (this.f7850k) {
            return;
        }
        K0(P0());
    }

    /* JADX WARN: Code duplicated, block: B:29:0x0082  */
    public final void y1(androidx.compose.ui.geometry.a aVar, boolean z, boolean z2) {
        long jFloatToRawIntBits;
        n1 n1Var = this.O;
        if (n1Var != null) {
            if (this.v) {
                if (z2) {
                    long jG1 = g1();
                    float f2 = aVar.f6988a;
                    float f3 = aVar.b;
                    if (aVar.f6989c >= in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO) {
                        long j2 = this.f7712c;
                        if (f2 > ((int) (j2 >> 32)) || aVar.f6990d < in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO || f3 > ((int) (j2 & 4294967295L))) {
                            jFloatToRawIntBits = 0;
                        } else {
                            float fIntBitsToFloat = Float.intBitsToFloat((int) (jG1 >> 32));
                            float fIntBitsToFloat2 = Float.intBitsToFloat((int) (jG1 & 4294967295L));
                            float f4 = (fIntBitsToFloat - (aVar.f6989c - aVar.f6988a)) / 2.0f;
                            if (f4 > in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO) {
                                f2 -= f4;
                            } else {
                                float f5 = (-fIntBitsToFloat) / 2.0f;
                                if (f2 < f5) {
                                    f2 = f5;
                                }
                            }
                            float f6 = (fIntBitsToFloat2 - (aVar.f6990d - aVar.b)) / 2.0f;
                            if (f6 > in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO) {
                                f3 -= f6;
                            } else {
                                float f7 = (-fIntBitsToFloat2) / 2.0f;
                                if (f3 < f7) {
                                    f3 = f7;
                                }
                            }
                            jFloatToRawIntBits = (((long) Float.floatToRawIntBits(f2)) << 32) | (((long) Float.floatToRawIntBits(f3)) & 4294967295L);
                        }
                    } else {
                        jFloatToRawIntBits = 0;
                    }
                    float fIntBitsToFloat3 = Float.intBitsToFloat((int) (jFloatToRawIntBits >> 32));
                    float fIntBitsToFloat4 = Float.intBitsToFloat((int) (jFloatToRawIntBits & 4294967295L));
                    long j3 = this.f7712c;
                    float f8 = (int) (j3 >> 32);
                    int i2 = (int) (jG1 >> 32);
                    float f9 = (int) (j3 & 4294967295L);
                    int i3 = (int) (jG1 & 4294967295L);
                    aVar.a(fIntBitsToFloat3, fIntBitsToFloat4, Math.min(Float.intBitsToFloat(i2) + f8, Math.max(f8, Float.intBitsToFloat(i2) + fIntBitsToFloat3)), Math.min(Float.intBitsToFloat(i3) + f9, Math.max(f9, Float.intBitsToFloat(i3) + fIntBitsToFloat4)));
                } else if (z) {
                    long j4 = this.f7712c;
                    aVar.a(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, (int) (j4 >> 32), (int) (j4 & 4294967295L));
                }
                if (aVar.b()) {
                    return;
                }
            }
            androidx.compose.ui.platform.o1 o1Var = (androidx.compose.ui.platform.o1) n1Var;
            float[] fArrB = o1Var.b();
            if (!o1Var.s) {
                if (fArrB == null) {
                    aVar.f6988a = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
                    aVar.b = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
                    aVar.f6989c = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
                    aVar.f6990d = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
                } else {
                    androidx.compose.ui.graphics.n0.c(fArrB, aVar);
                }
            }
        }
        long j5 = this.C;
        float f10 = (int) (j5 >> 32);
        aVar.f6988a += f10;
        aVar.f6989c += f10;
        float f11 = (int) (j5 & 4294967295L);
        aVar.b += f11;
        aVar.f6990d += f11;
    }

    public final void z1() {
        if (this.O != null) {
            if (this.P != null) {
                this.P = null;
            }
            G1(null, false);
            this.p.V(false);
        }
    }
}
