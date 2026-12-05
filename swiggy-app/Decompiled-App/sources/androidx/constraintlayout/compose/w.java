package androidx.constraintlayout.compose;

import androidx.appcompat.widget.a1;
import androidx.compose.foundation.f2;
import androidx.compose.runtime.i0;
import androidx.compose.runtime.y1;
import androidx.compose.ui.graphics.a0;
import androidx.compose.ui.layout.b1;
import androidx.compose.ui.layout.f0;
import androidx.compose.ui.layout.s1;
import androidx.compose.ui.layout.t1;
import androidx.compose.ui.layout.y0;
import androidx.compose.ui.unit.LayoutDirection;
import androidx.constraintlayout.core.widgets.ConstraintAnchor$Type;
import androidx.constraintlayout.core.widgets.ConstraintWidget$DimensionBehaviour;
import com.newrelic.agent.android.sessionReplay.compose.ComposeSessionReplayConstants;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
public final class w implements androidx.constraintlayout.core.widgets.analyzer.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final androidx.constraintlayout.core.widgets.f f8941a;
    public final LinkedHashMap b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final LinkedHashMap f8942c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final LinkedHashMap f8943d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public b1 f8944e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final Lazy f8945f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final int[] f8946g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final int[] f8947h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public float f8948i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public int f8949j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public int f8950k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final ArrayList f8951l;

    public w() {
        androidx.constraintlayout.core.widgets.f fVar = new androidx.constraintlayout.core.widgets.f(0, 0);
        fVar.u0 = new ArrayList();
        fVar.v0 = new com.facebook.applinks.c(fVar);
        androidx.constraintlayout.core.widgets.analyzer.f fVar2 = new androidx.constraintlayout.core.widgets.analyzer.f(fVar);
        fVar.w0 = fVar2;
        fVar.y0 = null;
        fVar.z0 = false;
        fVar.A0 = new androidx.constraintlayout.core.c();
        fVar.D0 = 0;
        fVar.E0 = 0;
        fVar.F0 = new androidx.constraintlayout.core.widgets.b[4];
        fVar.G0 = new androidx.constraintlayout.core.widgets.b[4];
        fVar.H0 = 257;
        fVar.I0 = false;
        fVar.J0 = false;
        fVar.K0 = null;
        fVar.L0 = null;
        fVar.M0 = null;
        fVar.N0 = null;
        fVar.O0 = new HashSet();
        fVar.P0 = new androidx.constraintlayout.core.widgets.analyzer.b();
        fVar.y0 = this;
        fVar2.f9115f = this;
        this.f8941a = fVar;
        this.b = new LinkedHashMap();
        this.f8942c = new LinkedHashMap();
        this.f8943d = new LinkedHashMap();
        this.f8945f = LazyKt.lazy(LazyThreadSafetyMode.NONE, (Function0) new Function0<x>() { // from class: androidx.constraintlayout.compose.Measurer$state$2
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                b1 b1Var = this.b.f8944e;
                if (b1Var != null) {
                    return new x(b1Var);
                }
                Intrinsics.l("density");
                throw null;
            }
        });
        this.f8946g = new int[2];
        this.f8947h = new int[2];
        this.f8948i = Float.NaN;
        this.f8951l = new ArrayList();
    }

    public static void f(ConstraintWidget$DimensionBehaviour constraintWidget$DimensionBehaviour, int i2, int i3, int i4, boolean z, boolean z2, int i5, int[] iArr) {
        int i6 = v.f8940a[constraintWidget$DimensionBehaviour.ordinal()];
        if (i6 == 1) {
            iArr[0] = i2;
            iArr[1] = i2;
            return;
        }
        if (i6 == 2) {
            iArr[0] = 0;
            iArr[1] = i5;
            return;
        }
        if (i6 == 3) {
            boolean z3 = z2 || ((i4 == 1 || i4 == 2) && (i4 == 2 || i3 != 1 || z));
            iArr[0] = z3 ? i2 : 0;
            if (!z3) {
                i2 = i5;
            }
            iArr[1] = i2;
            return;
        }
        if (i6 == 4) {
            iArr[0] = i5;
            iArr[1] = i5;
        } else {
            throw new IllegalStateException((constraintWidget$DimensionBehaviour + " is not supported").toString());
        }
    }

    @Override // androidx.constraintlayout.core.widgets.analyzer.c
    public final void a() {
    }

    /* JADX WARN: Code duplicated, block: B:40:0x00d1  */
    /* JADX WARN: Code duplicated, block: B:42:0x00ed  */
    /* JADX WARN: Code duplicated, block: B:44:0x00f2  */
    /* JADX WARN: Code duplicated, block: B:47:0x00fc  */
    /* JADX WARN: Code duplicated, block: B:48:0x00ff  */
    /* JADX WARN: Code duplicated, block: B:51:0x0118  */
    /* JADX WARN: Code duplicated, block: B:53:0x011d  */
    /* JADX WARN: Code duplicated, block: B:56:0x0127  */
    /* JADX WARN: Code duplicated, block: B:57:0x012a  */
    /* JADX WARN: Code duplicated, block: B:60:0x0139  */
    /* JADX WARN: Code duplicated, block: B:61:0x0148  */
    /* JADX WARN: Code duplicated, block: B:64:0x014d  */
    /* JADX WARN: Code duplicated, block: B:66:0x015d  */
    /* JADX WARN: Code duplicated, block: B:98:0x01e2  */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // androidx.constraintlayout.core.widgets.analyzer.c
    public final void b(androidx.constraintlayout.core.widgets.e eVar, androidx.constraintlayout.core.widgets.analyzer.b bVar) {
        Integer num;
        Integer num2;
        y0 y0Var;
        t1 t1VarR;
        int i2;
        Integer numValueOf;
        Integer num3;
        char c2;
        int i3;
        Integer numValueOf2;
        Integer num4;
        int iIntValue;
        int i4;
        Integer numValueOf3;
        Integer num5;
        char c3;
        int i5;
        Integer numValueOf4;
        Integer num6;
        int iIntValue2;
        boolean z;
        int iG0;
        char c4;
        Object obj;
        eVar.getClass();
        bVar.getClass();
        Object obj2 = eVar.h0;
        if (obj2 instanceof y0) {
            LinkedHashMap linkedHashMap = this.f8942c;
            Integer[] numArr = (Integer[]) linkedHashMap.get(obj2);
            ConstraintWidget$DimensionBehaviour constraintWidget$DimensionBehaviour = bVar.f9100a;
            constraintWidget$DimensionBehaviour.getClass();
            int i6 = bVar.f9101c;
            int i7 = eVar.s;
            int i8 = bVar.f9108j;
            boolean z2 = true;
            if (((numArr == null || (num = numArr[1]) == null) ? 0 : num.intValue()) != eVar.m()) {
                z2 = false;
            }
            f(constraintWidget$DimensionBehaviour, i6, i7, i8, z2, eVar.C(), androidx.compose.ui.unit.b.i(e().f8957g), this.f8946g);
            ConstraintWidget$DimensionBehaviour constraintWidget$DimensionBehaviour2 = bVar.b;
            constraintWidget$DimensionBehaviour2.getClass();
            f(constraintWidget$DimensionBehaviour2, bVar.f9102d, eVar.t, bVar.f9108j, ((numArr != null && (num2 = numArr[0]) != null) ? num2.intValue() : 0) == eVar.s(), eVar.D(), androidx.compose.ui.unit.b.h(e().f8957g), this.f8947h);
            int[] iArr = this.f8946g;
            int i9 = iArr[0];
            int i10 = iArr[1];
            int[] iArr2 = this.f8947h;
            long jA = androidx.compose.ui.unit.c.a(i9, i10, iArr2[0], iArr2[1]);
            int i11 = bVar.f9108j;
            LinkedHashMap linkedHashMap2 = this.b;
            if (i11 == 1 || i11 == 2) {
                y0Var = (y0) obj2;
                t1VarR = y0Var.R(jA);
                linkedHashMap2.put(obj2, t1VarR);
                eVar.f9178g = false;
                Integer numValueOf5 = Integer.valueOf(t1VarR.f7711a);
                i2 = eVar.v;
                numValueOf = Integer.valueOf(i2);
                if (i2 > 0) {
                    num3 = numValueOf;
                } else {
                    num3 = null;
                }
                c2 = 1;
                i3 = eVar.w;
                numValueOf2 = Integer.valueOf(i3);
                if (i3 > 0) {
                    num4 = numValueOf2;
                } else {
                    num4 = null;
                }
                iIntValue = ((Number) kotlin.ranges.r.g(numValueOf5, num3, num4)).intValue();
                Integer numValueOf6 = Integer.valueOf(t1VarR.b);
                i4 = eVar.y;
                numValueOf3 = Integer.valueOf(i4);
                if (i4 > 0) {
                    num5 = numValueOf3;
                } else {
                    num5 = null;
                }
                c3 = 2;
                i5 = eVar.z;
                numValueOf4 = Integer.valueOf(i5);
                if (i5 > 0) {
                    num6 = numValueOf4;
                } else {
                    num6 = null;
                }
                iIntValue2 = ((Number) kotlin.ranges.r.g(numValueOf6, num5, num6)).intValue();
                if (iIntValue != t1VarR.f7711a) {
                    jA = androidx.compose.ui.unit.c.a(iIntValue, iIntValue, androidx.compose.ui.unit.b.j(jA), androidx.compose.ui.unit.b.h(jA));
                    z = true;
                } else {
                    z = false;
                }
                if (iIntValue2 != t1VarR.b) {
                    jA = androidx.compose.ui.unit.c.a(androidx.compose.ui.unit.b.k(jA), androidx.compose.ui.unit.b.i(jA), iIntValue2, iIntValue2);
                    z = true;
                }
                if (z) {
                    linkedHashMap2.put(obj2, y0Var.R(jA));
                    eVar.f9178g = false;
                }
            } else {
                ConstraintWidget$DimensionBehaviour constraintWidget$DimensionBehaviour3 = bVar.f9100a;
                ConstraintWidget$DimensionBehaviour constraintWidget$DimensionBehaviour4 = ConstraintWidget$DimensionBehaviour.MATCH_CONSTRAINT;
                if (constraintWidget$DimensionBehaviour3 == constraintWidget$DimensionBehaviour4 && eVar.s == 0 && bVar.b == constraintWidget$DimensionBehaviour4 && eVar.t == 0) {
                    c2 = 1;
                    c3 = 2;
                } else {
                    y0Var = (y0) obj2;
                    t1VarR = y0Var.R(jA);
                    linkedHashMap2.put(obj2, t1VarR);
                    eVar.f9178g = false;
                    Integer numValueOf7 = Integer.valueOf(t1VarR.f7711a);
                    i2 = eVar.v;
                    numValueOf = Integer.valueOf(i2);
                    if (i2 > 0) {
                        num3 = numValueOf;
                    } else {
                        num3 = null;
                    }
                    c2 = 1;
                    i3 = eVar.w;
                    numValueOf2 = Integer.valueOf(i3);
                    if (i3 > 0) {
                        num4 = numValueOf2;
                    } else {
                        num4 = null;
                    }
                    iIntValue = ((Number) kotlin.ranges.r.g(numValueOf7, num3, num4)).intValue();
                    Integer numValueOf8 = Integer.valueOf(t1VarR.b);
                    i4 = eVar.y;
                    numValueOf3 = Integer.valueOf(i4);
                    if (i4 > 0) {
                        num5 = numValueOf3;
                    } else {
                        num5 = null;
                    }
                    c3 = 2;
                    i5 = eVar.z;
                    numValueOf4 = Integer.valueOf(i5);
                    if (i5 > 0) {
                        num6 = numValueOf4;
                    } else {
                        num6 = null;
                    }
                    iIntValue2 = ((Number) kotlin.ranges.r.g(numValueOf8, num5, num6)).intValue();
                    if (iIntValue != t1VarR.f7711a) {
                        jA = androidx.compose.ui.unit.c.a(iIntValue, iIntValue, androidx.compose.ui.unit.b.j(jA), androidx.compose.ui.unit.b.h(jA));
                        z = true;
                    } else {
                        z = false;
                    }
                    if (iIntValue2 != t1VarR.b) {
                        jA = androidx.compose.ui.unit.c.a(androidx.compose.ui.unit.b.k(jA), androidx.compose.ui.unit.b.i(jA), iIntValue2, iIntValue2);
                        z = true;
                    }
                    if (z) {
                        linkedHashMap2.put(obj2, y0Var.R(jA));
                        eVar.f9178g = false;
                    }
                }
            }
            t1 t1Var = (t1) linkedHashMap2.get(obj2);
            Integer numValueOf9 = t1Var == null ? null : Integer.valueOf(t1Var.f7711a);
            bVar.f9103e = numValueOf9 == null ? eVar.s() : numValueOf9.intValue();
            Integer numValueOf10 = t1Var == null ? null : Integer.valueOf(t1Var.b);
            bVar.f9104f = numValueOf10 == null ? eVar.m() : numValueOf10.intValue();
            if (t1Var != null) {
                x xVarE = e();
                LinkedHashSet linkedHashSet = xVarE.f8961k;
                if (xVarE.f8960j) {
                    linkedHashSet.clear();
                    Iterator it = xVarE.f8959i.iterator();
                    while (it.hasNext()) {
                        androidx.constraintlayout.core.state.d dVar = (androidx.constraintlayout.core.state.d) xVarE.f8952a.get(it.next());
                        androidx.constraintlayout.core.widgets.e eVarB = dVar == null ? null : dVar.b();
                        if (eVarB != null) {
                            linkedHashSet.add(eVarB);
                        }
                    }
                    xVarE.f8960j = false;
                }
                if (linkedHashSet.contains(eVar)) {
                    iG0 = t1Var.g0(androidx.compose.ui.layout.b.f7615a);
                } else {
                    iG0 = Integer.MIN_VALUE;
                }
            } else {
                iG0 = Integer.MIN_VALUE;
            }
            bVar.f9106h = iG0 != Integer.MIN_VALUE ? c2 : 0;
            bVar.f9105g = iG0;
            Object obj3 = linkedHashMap.get(obj2);
            if (obj3 == null) {
                Integer[] numArr2 = new Integer[3];
                c4 = 0;
                numArr2[0] = 0;
                numArr2[c2] = 0;
                numArr2[c3] = Integer.MIN_VALUE;
                linkedHashMap.put(obj2, numArr2);
                obj = numArr2;
            } else {
                c4 = 0;
                obj = obj3;
            }
            Integer[] numArr3 = (Integer[]) obj;
            numArr3[c4] = Integer.valueOf(bVar.f9103e);
            numArr3[c2] = Integer.valueOf(bVar.f9104f);
            numArr3[c3] = Integer.valueOf(bVar.f9105g);
            bVar.f9107i = (bVar.f9103e == bVar.f9101c && bVar.f9104f == bVar.f9102d) ? c4 : c2;
        }
    }

    public final void c(androidx.compose.runtime.m mVar, final int i2) {
        i0 i0Var = (i0) mVar;
        i0Var.l0(-186577107);
        Iterator it = this.f8951l.iterator();
        if (it.hasNext()) {
            it.next().getClass();
            defpackage.e.c();
        } else {
            y1 y1VarW = i0Var.w();
            if (y1VarW == null) {
                return;
            }
            y1VarW.f6839d = new Function2<androidx.compose.runtime.m, Integer, Unit>(i2) { // from class: androidx.constraintlayout.compose.Measurer$createDesignElements$3
                {
                    super(2);
                }

                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    ((Number) obj2).intValue();
                    this.b.c((androidx.compose.runtime.m) obj, 9);
                    return Unit.f87273a;
                }
            };
        }
    }

    public final void d(final float f2, androidx.compose.runtime.m mVar, final int i2) {
        i0 i0Var = (i0) mVar;
        i0Var.l0(-756996700);
        f2.c(androidx.compose.foundation.layout.w.f3660a.b(androidx.compose.ui.n.b), new Function1<androidx.compose.ui.graphics.drawscope.d, Unit>() { // from class: androidx.constraintlayout.compose.Measurer$drawDebugBounds$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                androidx.compose.ui.graphics.drawscope.d dVar = (androidx.compose.ui.graphics.drawscope.d) obj;
                dVar.getClass();
                w wVar = this.b;
                float f3 = wVar.f8949j;
                float f4 = f2;
                float f5 = f3 * f4;
                float f6 = wVar.f8950k * f4;
                float fD = (androidx.compose.ui.geometry.e.d(dVar.h()) - f5) / 2.0f;
                float fB = (androidx.compose.ui.geometry.e.b(dVar.h()) - f6) / 2.0f;
                long j2 = a0.f7009e;
                float f7 = fD + f5;
                dVar.w(j2, androidx.transition.h.m(fD, fB), androidx.transition.h.m(f7, fB), (496 & 8) != 0 ? 0.0f : in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, (496 & 16) != 0 ? 0 : 0, (496 & 32) != 0 ? null : null);
                float f8 = fB + f6;
                dVar.w(j2, androidx.transition.h.m(f7, fB), androidx.transition.h.m(f7, f8), (496 & 8) != 0 ? 0.0f : in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, (496 & 16) != 0 ? 0 : 0, (496 & 32) != 0 ? null : null);
                dVar.w(j2, androidx.transition.h.m(f7, f8), androidx.transition.h.m(fD, f8), (496 & 8) != 0 ? 0.0f : in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, (496 & 16) != 0 ? 0 : 0, (496 & 32) != 0 ? null : null);
                dVar.w(j2, androidx.transition.h.m(fD, f8), androidx.transition.h.m(fD, fB), (496 & 8) != 0 ? 0.0f : in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, (496 & 16) != 0 ? 0 : 0, (496 & 32) != 0 ? null : null);
                float f9 = fD + 1.0f;
                float f10 = fB + 1.0f;
                long j3 = a0.b;
                float f11 = f9 + f5;
                dVar.w(j3, androidx.transition.h.m(f9, f10), androidx.transition.h.m(f11, f10), (496 & 8) != 0 ? 0.0f : in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, (496 & 16) != 0 ? 0 : 0, (496 & 32) != 0 ? null : null);
                float f12 = f6 + f10;
                dVar.w(j3, androidx.transition.h.m(f11, f10), androidx.transition.h.m(f11, f12), (496 & 8) != 0 ? 0.0f : in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, (496 & 16) != 0 ? 0 : 0, (496 & 32) != 0 ? null : null);
                dVar.w(j3, androidx.transition.h.m(f11, f12), androidx.transition.h.m(f9, f12), (496 & 8) != 0 ? 0.0f : in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, (496 & 16) != 0 ? 0 : 0, (496 & 32) != 0 ? null : null);
                dVar.w(j3, androidx.transition.h.m(f9, f12), androidx.transition.h.m(f9, f10), (496 & 8) != 0 ? 0.0f : in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, (496 & 16) != 0 ? 0 : 0, (496 & 32) != 0 ? null : null);
                return Unit.f87273a;
            }
        }, i0Var, 0);
        y1 y1VarW = i0Var.w();
        if (y1VarW == null) {
            return;
        }
        y1VarW.f6839d = new Function2<androidx.compose.runtime.m, Integer, Unit>(f2, i2) { // from class: androidx.constraintlayout.compose.Measurer$drawDebugBounds$2

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            public final /* synthetic */ float f8903c;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(2);
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                ((Number) obj2).intValue();
                float f3 = this.f8903c;
                this.b.d(f3, (androidx.compose.runtime.m) obj, 519);
                return Unit.f87273a;
            }
        };
    }

    public final x e() {
        return (x) this.f8945f.getF87262a();
    }

    public final void g(s1 s1Var, List list) {
        androidx.constraintlayout.core.widgets.e eVar;
        s1Var.getClass();
        LinkedHashMap linkedHashMap = this.f8943d;
        boolean zIsEmpty = linkedHashMap.isEmpty();
        androidx.constraintlayout.core.widgets.f fVar = this.f8941a;
        if (zIsEmpty) {
            for (androidx.constraintlayout.core.widgets.e eVar2 : fVar.u0) {
                Object obj = eVar2.h0;
                if (obj instanceof y0) {
                    androidx.constraintlayout.core.state.e eVar3 = eVar2.f9181j;
                    androidx.constraintlayout.core.widgets.e eVar4 = eVar3.f9093a;
                    if (eVar4 != null) {
                        eVar3.b = eVar4.t();
                        eVar3.f9094c = eVar4.u();
                        eVar3.f9095d = eVar4.t() + eVar4.W;
                        eVar3.f9096e = eVar4.u() + eVar4.X;
                        eVar3.c(eVar4.f9181j);
                    }
                    linkedHashMap.put(obj, new androidx.constraintlayout.core.state.e(eVar3));
                }
            }
        }
        int size = list.size() - 1;
        if (size >= 0) {
            int i2 = 0;
            while (true) {
                int i3 = i2 + 1;
                y0 y0Var = (y0) list.get(i2);
                if (((androidx.constraintlayout.core.state.e) linkedHashMap.get(y0Var)) == null) {
                    return;
                }
                boolean zIsNaN = Float.isNaN(Float.NaN);
                LinkedHashMap linkedHashMap2 = this.b;
                if (zIsNaN && Float.isNaN(Float.NaN) && Float.isNaN(Float.NaN) && Float.isNaN(Float.NaN) && Float.isNaN(Float.NaN) && Float.isNaN(Float.NaN) && Float.isNaN(Float.NaN) && Float.isNaN(Float.NaN) && Float.isNaN(Float.NaN)) {
                    androidx.constraintlayout.core.state.e eVar5 = (androidx.constraintlayout.core.state.e) linkedHashMap.get(y0Var);
                    eVar5.getClass();
                    int i4 = eVar5.b;
                    androidx.constraintlayout.core.state.e eVar6 = (androidx.constraintlayout.core.state.e) linkedHashMap.get(y0Var);
                    eVar6.getClass();
                    int i5 = eVar6.f9094c;
                    t1 t1Var = (t1) linkedHashMap2.get(y0Var);
                    if (t1Var != null) {
                        s1.i(s1Var, t1Var, (((long) i4) << 32) | (((long) i5) & 4294967295L));
                    }
                } else {
                    Measurer$performLayout$1$layerBlock$1 measurer$performLayout$1$layerBlock$1 = new Measurer$performLayout$1$layerBlock$1(1);
                    androidx.constraintlayout.core.state.e eVar7 = (androidx.constraintlayout.core.state.e) linkedHashMap.get(y0Var);
                    eVar7.getClass();
                    int i6 = eVar7.b;
                    androidx.constraintlayout.core.state.e eVar8 = (androidx.constraintlayout.core.state.e) linkedHashMap.get(y0Var);
                    eVar8.getClass();
                    int i7 = eVar8.f9094c;
                    float f2 = Float.isNaN(Float.NaN) ? 0.0f : Float.NaN;
                    t1 t1Var2 = (t1) linkedHashMap2.get(y0Var);
                    if (t1Var2 != null) {
                        s1Var.x(t1Var2, i6, i7, f2, measurer$performLayout$1$layerBlock$1);
                    }
                }
                if (i3 > size) {
                    break;
                } else {
                    i2 = i3;
                }
            }
        }
        if (LayoutInfoFlags.BOUNDS == null) {
            StringBuilder sbY = androidx.camera.camera2.internal.l.y("{   root: {interpolated: { left:  0,  top:  0,");
            sbY.append("  right:   " + fVar.s() + " ,");
            sbY.append("  bottom:  " + fVar.m() + " ,");
            sbY.append(" } }");
            for (androidx.constraintlayout.core.widgets.e eVar9 : fVar.u0) {
                Object obj2 = eVar9.h0;
                if (obj2 instanceof y0) {
                    if (eVar9.f9182k == null) {
                        y0 y0Var2 = (y0) obj2;
                        Object objE = f0.e(y0Var2);
                        if (objE == null) {
                            y0Var2.m();
                            objE = null;
                        }
                        eVar9.f9182k = objE == null ? null : objE.toString();
                    }
                    androidx.constraintlayout.core.state.e eVar10 = (androidx.constraintlayout.core.state.e) linkedHashMap.get(obj2);
                    androidx.constraintlayout.core.state.e eVar11 = (eVar10 == null || (eVar = eVar10.f9093a) == null) ? null : eVar.f9181j;
                    if (eVar11 != null) {
                        sbY.append(" " + ((Object) eVar9.f9182k) + ": {");
                        sbY.append(" interpolated : ");
                        HashMap map = eVar11.f9097f;
                        sbY.append("{\n");
                        androidx.constraintlayout.core.state.e.b(sbY, eVar11.b, "left");
                        androidx.constraintlayout.core.state.e.b(sbY, eVar11.f9094c, ComposeSessionReplayConstants.CSS.TOP);
                        androidx.constraintlayout.core.state.e.b(sbY, eVar11.f9095d, ComposeSessionReplayConstants.CSS.RIGHT);
                        androidx.constraintlayout.core.state.e.b(sbY, eVar11.f9096e, "bottom");
                        androidx.constraintlayout.core.state.e.a(Float.NaN, "pivotX", sbY);
                        androidx.constraintlayout.core.state.e.a(Float.NaN, "pivotY", sbY);
                        androidx.constraintlayout.core.state.e.a(Float.NaN, "rotationX", sbY);
                        androidx.constraintlayout.core.state.e.a(Float.NaN, "rotationY", sbY);
                        androidx.constraintlayout.core.state.e.a(Float.NaN, "rotationZ", sbY);
                        androidx.constraintlayout.core.state.e.a(Float.NaN, "translationX", sbY);
                        androidx.constraintlayout.core.state.e.a(Float.NaN, "translationY", sbY);
                        androidx.constraintlayout.core.state.e.a(Float.NaN, "translationZ", sbY);
                        androidx.constraintlayout.core.state.e.a(Float.NaN, "scaleX", sbY);
                        androidx.constraintlayout.core.state.e.a(Float.NaN, "scaleY", sbY);
                        androidx.constraintlayout.core.state.e.a(Float.NaN, "alpha", sbY);
                        androidx.constraintlayout.core.state.e.b(sbY, 0, "visibility");
                        androidx.constraintlayout.core.state.e.a(Float.NaN, "interpolatedPos", sbY);
                        androidx.constraintlayout.core.widgets.e eVar12 = eVar11.f9093a;
                        if (eVar12 != null) {
                            for (ConstraintAnchor$Type constraintAnchor$Type : ConstraintAnchor$Type.values()) {
                                androidx.constraintlayout.core.widgets.c cVarK = eVar12.k(constraintAnchor$Type);
                                if (cVarK != null && cVarK.f9168f != null) {
                                    sbY.append("Anchor");
                                    sbY.append(constraintAnchor$Type.name());
                                    sbY.append(": ['");
                                    String str = cVarK.f9168f.f9166d.f9182k;
                                    if (str == null) {
                                        str = "#PARENT";
                                    }
                                    sbY.append(str);
                                    sbY.append("', '");
                                    sbY.append(cVarK.f9168f.f9167e.name());
                                    sbY.append("', '");
                                    sbY.append(cVarK.f9169g);
                                    sbY.append("'],\n");
                                }
                            }
                        }
                        androidx.constraintlayout.core.state.e.a(Float.NaN, "phone_orientation", sbY);
                        androidx.constraintlayout.core.state.e.a(Float.NaN, "phone_orientation", sbY);
                        if (map.size() != 0) {
                            sbY.append("custom : {\n");
                            for (String str2 : map.keySet()) {
                                androidx.constraintlayout.core.motion.a aVar = (androidx.constraintlayout.core.motion.a) map.get(str2);
                                sbY.append(str2);
                                sbY.append(ComposeSessionReplayConstants.Formats.COLON_SPACE);
                                switch (aVar.b) {
                                    case 900:
                                        sbY.append(aVar.f9004c);
                                        sbY.append(",\n");
                                        break;
                                    case 901:
                                        sbY.append(aVar.f9005d);
                                        sbY.append(",\n");
                                        break;
                                    case 902:
                                        sbY.append("'");
                                        sbY.append(androidx.constraintlayout.core.motion.a.a(aVar.f9004c));
                                        sbY.append("',\n");
                                        break;
                                    case 903:
                                        a1.B(sbY, "'", null, "',\n");
                                        break;
                                }
                            }
                            sbY.append("}\n");
                        }
                        sbY.append("}\n");
                        sbY.append("}, ");
                    }
                } else if (eVar9 instanceof androidx.constraintlayout.core.widgets.j) {
                    sbY.append(" " + ((Object) eVar9.f9182k) + ": {");
                    androidx.constraintlayout.core.widgets.j jVar = (androidx.constraintlayout.core.widgets.j) eVar9;
                    if (jVar.y0 == 0) {
                        sbY.append(" type: 'hGuideline', ");
                    } else {
                        sbY.append(" type: 'vGuideline', ");
                    }
                    sbY.append(" interpolated: ");
                    sbY.append(" { left: " + jVar.t() + ", top: " + jVar.u() + ", right: " + (jVar.s() + jVar.t()) + ", bottom: " + (jVar.m() + jVar.u()) + " }");
                    sbY.append("}, ");
                }
            }
            sbY.append(" }");
        }
    }

    public final long h(long j2, LayoutDirection layoutDirection, o oVar, List list, b1 b1Var) {
        androidx.constraintlayout.core.state.c cVar;
        androidx.constraintlayout.core.state.c cVar2;
        androidx.constraintlayout.core.widgets.e eVarB;
        layoutDirection.getClass();
        oVar.getClass();
        list.getClass();
        b1Var.getClass();
        this.f8944e = b1Var;
        x xVarE = e();
        boolean zG = androidx.compose.ui.unit.b.g(j2);
        String str = androidx.constraintlayout.core.state.c.f9085g;
        String str2 = androidx.constraintlayout.core.state.c.f9084f;
        if (zG) {
            int i2 = androidx.compose.ui.unit.b.i(j2);
            cVar = new androidx.constraintlayout.core.state.c(str2);
            cVar.f9091d = null;
            cVar.f9090c = i2;
        } else {
            cVar = new androidx.constraintlayout.core.state.c(str);
            int iK = androidx.compose.ui.unit.b.k(j2);
            if (iK >= 0) {
                cVar.f9089a = iK;
            }
        }
        xVarE.f8954d.I = cVar;
        x xVarE2 = e();
        if (androidx.compose.ui.unit.b.f(j2)) {
            int iH = androidx.compose.ui.unit.b.h(j2);
            cVar2 = new androidx.constraintlayout.core.state.c(str2);
            cVar2.f9091d = null;
            cVar2.f9090c = iH;
        } else {
            androidx.constraintlayout.core.state.c cVar3 = new androidx.constraintlayout.core.state.c(str);
            int iJ = androidx.compose.ui.unit.b.j(j2);
            if (iJ >= 0) {
                cVar3.f9089a = iJ;
            }
            cVar2 = cVar3;
        }
        xVarE2.f8954d.J = cVar2;
        e().f8957g = j2;
        x xVarE3 = e();
        xVarE3.getClass();
        xVarE3.f8958h = layoutDirection;
        LinkedHashMap linkedHashMap = this.b;
        linkedHashMap.clear();
        this.f8942c.clear();
        this.f8943d.clear();
        boolean zA = oVar.a(list);
        androidx.constraintlayout.core.widgets.f fVar = this.f8941a;
        if (zA) {
            x xVarE4 = e();
            androidx.constraintlayout.core.state.b bVar = xVarE4.f8954d;
            HashMap map = xVarE4.f8952a;
            map.getClass();
            Iterator it = map.entrySet().iterator();
            while (it.hasNext()) {
                androidx.constraintlayout.core.state.d dVar = (androidx.constraintlayout.core.state.d) ((Map.Entry) it.next()).getValue();
                if (dVar != null && (eVarB = dVar.b()) != null) {
                    eVarB.E();
                }
            }
            map.clear();
            map.put(0, bVar);
            xVarE4.f8959i.clear();
            xVarE4.f8960j = true;
            Iterator it2 = map.keySet().iterator();
            while (it2.hasNext()) {
                ((androidx.constraintlayout.core.state.d) map.get(it2.next())).b().E();
            }
            map.clear();
            map.put(0, bVar);
            xVarE4.b.clear();
            xVarE4.f8953c.clear();
            xVarE4.f8955e.clear();
            oVar.c(e(), list);
            k.a(e(), list);
            x xVarE5 = e();
            HashMap map2 = xVarE5.f8952a;
            fVar.u0.clear();
            androidx.constraintlayout.core.state.b bVar2 = xVarE5.f8954d;
            bVar2.I.a(fVar, 0);
            bVar2.J.a(fVar, 1);
            HashMap map3 = xVarE5.b;
            Iterator it3 = map3.keySet().iterator();
            if (it3.hasNext()) {
                map3.get(it3.next()).getClass();
                defpackage.e.c();
                return 0L;
            }
            Iterator it4 = map2.keySet().iterator();
            while (it4.hasNext()) {
                androidx.constraintlayout.core.state.d dVar2 = (androidx.constraintlayout.core.state.d) map2.get(it4.next());
                if (dVar2 != bVar2) {
                    dVar2.getClass();
                }
            }
            Iterator it5 = map2.keySet().iterator();
            while (it5.hasNext()) {
                androidx.constraintlayout.core.state.d dVar3 = (androidx.constraintlayout.core.state.d) map2.get(it5.next());
                if (dVar3 != bVar2) {
                    androidx.constraintlayout.core.widgets.e eVarB2 = dVar3.b();
                    eVarB2.k0 = dVar3.getKey().toString();
                    eVarB2.V = null;
                    if (dVar3.c() instanceof androidx.constraintlayout.core.state.helpers.a) {
                        dVar3.apply();
                    }
                    fVar.V(eVarB2);
                } else {
                    dVar3.a(fVar);
                }
            }
            Iterator it6 = map3.keySet().iterator();
            if (it6.hasNext()) {
                map3.get(it6.next()).getClass();
                defpackage.e.c();
                return 0L;
            }
            Iterator it7 = map2.keySet().iterator();
            while (it7.hasNext()) {
                androidx.constraintlayout.core.state.d dVar4 = (androidx.constraintlayout.core.state.d) map2.get(it7.next());
                if (dVar4 != bVar2) {
                    dVar4.getClass();
                }
            }
            for (Object obj : map2.keySet()) {
                androidx.constraintlayout.core.state.d dVar5 = (androidx.constraintlayout.core.state.d) map2.get(obj);
                dVar5.apply();
                androidx.constraintlayout.core.widgets.e eVarB3 = dVar5.b();
                if (eVarB3 != null && obj != null) {
                    eVarB3.f9182k = obj.toString();
                }
            }
        } else {
            k.a(e(), list);
        }
        fVar.S(androidx.compose.ui.unit.b.i(j2));
        fVar.N(androidx.compose.ui.unit.b.h(j2));
        this.f8948i = Float.NaN;
        this.f8949j = fVar.s();
        this.f8950k = fVar.m();
        fVar.v0.o(fVar);
        fVar.H0 = 257;
        androidx.constraintlayout.core.c.q = fVar.c0(512);
        fVar.a0(fVar.H0, 0, 0, 0, 0, 0, 0);
        for (androidx.constraintlayout.core.widgets.e eVar : fVar.u0) {
            Object obj2 = eVar.h0;
            if (obj2 instanceof y0) {
                t1 t1Var = (t1) linkedHashMap.get(obj2);
                Integer numValueOf = t1Var == null ? null : Integer.valueOf(t1Var.f7711a);
                Integer numValueOf2 = t1Var == null ? null : Integer.valueOf(t1Var.b);
                int iS = eVar.s();
                if (numValueOf != null && iS == numValueOf.intValue()) {
                    int iM = eVar.m();
                    if (numValueOf2 != null && iM == numValueOf2.intValue()) {
                    }
                }
                y0 y0Var = (y0) obj2;
                int iS2 = eVar.s();
                int iM2 = eVar.m();
                if (!((iS2 >= 0) & (iM2 >= 0))) {
                    androidx.compose.ui.unit.j.a("width and height must be >= 0");
                }
                linkedHashMap.put(obj2, y0Var.R(androidx.compose.ui.unit.c.h(iS2, iS2, iM2, iM2)));
            }
        }
        return com.facebook.appevents.cloudbridge.c.b(fVar.s(), fVar.m());
    }
}
