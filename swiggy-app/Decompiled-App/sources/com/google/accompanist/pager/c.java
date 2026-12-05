package com.google.accompanist.pager;

import androidx.camera.core.b0;
import androidx.compose.animation.core.u;
import androidx.compose.animation.core.x0;
import androidx.compose.animation.w1;
import androidx.compose.foundation.gestures.c0;
import androidx.compose.foundation.layout.a2;
import androidx.compose.foundation.layout.c2;
import androidx.compose.foundation.layout.h;
import androidx.compose.foundation.layout.k;
import androidx.compose.foundation.layout.n2;
import androidx.compose.foundation.layout.r;
import androidx.compose.foundation.lazy.d0;
import androidx.compose.foundation.lazy.s;
import androidx.compose.runtime.i0;
import androidx.compose.runtime.j;
import androidx.compose.runtime.l;
import androidx.compose.runtime.l2;
import androidx.compose.runtime.m;
import androidx.compose.runtime.w0;
import androidx.compose.runtime.w2;
import androidx.compose.runtime.y1;
import androidx.compose.ui.n;
import androidx.compose.ui.node.g;
import androidx.compose.ui.platform.i1;
import androidx.compose.ui.platform.r2;
import androidx.compose.ui.q;
import androidx.compose.ui.unit.LayoutDirection;
import com.google.mlkit.vision.barcode.common.Barcode;
import com.newrelic.agent.android.util.Streams;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* JADX INFO: loaded from: classes3.dex */
public abstract class c {
    public static final void a(final int i2, final q qVar, final e eVar, a2 a2Var, final androidx.compose.ui.f fVar, c0 c0Var, boolean z, final androidx.compose.runtime.internal.f fVar2, m mVar, final int i3) {
        c0 c0VarA;
        int i4;
        boolean z2;
        final a2 a2Var2;
        final c0 c0Var2;
        final boolean z3;
        i0 i0Var = (i0) mVar;
        i0Var.l0(-131850087);
        int i5 = i3 | (i0Var.e(i2) ? 4 : 2) | (i0Var.g(qVar) ? 32 : 16) | (i0Var.g(eVar) ? 256 : 128) | 910388224;
        if ((1533916891 & i5) == 306783378 && i0Var.I()) {
            i0Var.c0();
            a2Var2 = a2Var;
            c0Var2 = c0Var;
            z3 = z;
        } else {
            i0Var.e0();
            if ((i3 & 1) == 0 || i0Var.F()) {
                c2 c2VarA = k.a();
                float fG = k.g(c2VarA, LayoutDirection.Ltr);
                eVar.getClass();
                i0Var.k0(132228799);
                u uVarA = w1.a(i0Var);
                x0 x0Var = dev.chrisbanes.snapper.f.f27400a;
                i0Var.k0(-776119664);
                d0 d0Var = eVar.f16596a;
                dev.chrisbanes.snapper.d.a();
                c0VarA = dev.chrisbanes.snapper.a.a(d0Var, fG, uVarA, x0Var, PagerDefaults$singlePageSnapIndex$1.b, i0Var);
                i0Var.s(false);
                i0Var.s(false);
                i4 = i5 & (-29360129);
                z2 = true;
                a2Var2 = c2VarA;
            } else {
                i0Var.c0();
                i4 = i5 & (-29360129);
                a2Var2 = a2Var;
                c0VarA = c0Var;
                z2 = z;
            }
            i0Var.t();
            b(i2, qVar, eVar, c0VarA, a2Var2, z2, fVar, null, fVar2, i0Var, (i4 & 896) | (i4 & 14) | 196608 | (i4 & 112) | 918580224, 390);
            i0Var = i0Var;
            c0Var2 = c0VarA;
            z3 = z2;
        }
        y1 y1VarW = i0Var.w();
        if (y1VarW == null) {
            return;
        }
        y1VarW.f6839d = new Function2<m, Integer, Unit>(i2, qVar, eVar, a2Var2, fVar, c0Var2, z3, fVar2, i3) { // from class: com.google.accompanist.pager.Pager$HorizontalPager$1
            public final /* synthetic */ int b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            public final /* synthetic */ q f16556c;

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            public final /* synthetic */ e f16557d;

            /* JADX INFO: renamed from: e, reason: collision with root package name */
            public final /* synthetic */ a2 f16558e;

            /* JADX INFO: renamed from: f, reason: collision with root package name */
            public final /* synthetic */ androidx.compose.ui.f f16559f;

            /* JADX INFO: renamed from: g, reason: collision with root package name */
            public final /* synthetic */ c0 f16560g;

            /* JADX INFO: renamed from: h, reason: collision with root package name */
            public final /* synthetic */ boolean f16561h;

            /* JADX INFO: renamed from: i, reason: collision with root package name */
            public final /* synthetic */ androidx.compose.runtime.internal.f f16562i;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(2);
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                ((Number) obj2).intValue();
                androidx.compose.runtime.internal.f fVar3 = this.f16562i;
                c.a(this.b, this.f16556c, this.f16557d, this.f16558e, this.f16559f, this.f16560g, this.f16561h, fVar3, (m) obj, 1572865);
                return Unit.f87273a;
            }
        };
    }

    public static final void b(final int i2, final q qVar, final e eVar, final c0 c0Var, final a2 a2Var, final boolean z, final androidx.compose.ui.f fVar, androidx.compose.ui.e eVar2, final androidx.compose.runtime.internal.f fVar2, m mVar, final int i3, final int i4) {
        a2 a2Var2;
        androidx.compose.ui.e eVar3;
        e eVar4;
        i0 i0Var;
        qVar.getClass();
        eVar.getClass();
        c0Var.getClass();
        a2Var.getClass();
        i0 i0Var2 = (i0) mVar;
        i0Var2.l0(-1072219707);
        int i5 = (i3 & 14) == 0 ? (i0Var2.e(i2) ? 4 : 2) | i3 : i3;
        if ((i3 & 112) == 0) {
            i5 |= i0Var2.g(qVar) ? 32 : 16;
        }
        if ((i3 & 896) == 0) {
            i5 |= i0Var2.g(eVar) ? 256 : 128;
        }
        if ((i3 & 7168) == 0) {
            i5 |= i0Var2.h(false) ? Barcode.FORMAT_PDF417 : 1024;
        }
        if ((57344 & i3) == 0) {
            i5 |= i0Var2.d(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO) ? 16384 : 8192;
        }
        if ((i3 & 458752) == 0) {
            i5 |= i0Var2.h(false) ? 131072 : Streams.DEFAULT_BUFFER_SIZE;
        }
        if ((i3 & 3670016) == 0) {
            i5 |= i0Var2.g(c0Var) ? 1048576 : 524288;
        }
        if ((i3 & 29360128) == 0) {
            i5 |= i0Var2.g(null) ? 8388608 : 4194304;
        }
        if ((234881024 & i3) == 0) {
            a2Var2 = a2Var;
            i5 |= i0Var2.g(a2Var2) ? 67108864 : 33554432;
        } else {
            a2Var2 = a2Var;
        }
        if ((i3 & 1879048192) == 0) {
            i5 |= i0Var2.h(z) ? 536870912 : 268435456;
        }
        int i6 = ((i4 & 14) == 0 ? (i0Var2.g(fVar) ? 4 : 2) | i4 : i4) | 48;
        if ((i4 & 896) == 0) {
            i6 |= i0Var2.g(fVar2) ? 256 : 128;
        }
        if ((1533916891 & i5) == 306783378 && (i6 & 731) == 146 && i0Var2.I()) {
            i0Var2.c0();
            eVar3 = eVar2;
            i0Var = i0Var2;
        } else {
            androidx.compose.ui.e eVar5 = androidx.compose.ui.b.n;
            if (i2 < 0) {
                com.google.gson.internal.c.t("pageCount must be >= 0");
                return;
            }
            int i7 = i5 >> 18;
            i0Var2.k0(1157296644);
            boolean zG = i0Var2.g(c0Var);
            Object objU = i0Var2.U();
            int i8 = i5;
            w0 w0Var = l.f6605a;
            if (zG || objU == w0Var) {
                objU = new Function0<Integer>() { // from class: com.google.accompanist.pager.Pager$Pager$2$1
                    {
                        super(0);
                    }

                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        c0 c0Var2 = c0Var;
                        dev.chrisbanes.snapper.e eVar6 = c0Var2 instanceof dev.chrisbanes.snapper.e ? (dev.chrisbanes.snapper.e) c0Var2 : null;
                        if (eVar6 != null) {
                            return (Integer) ((w2) eVar6.f27399f).getValue();
                        }
                        return null;
                    }
                };
                i0Var2.t0(objU);
            }
            final int i9 = i6;
            i0Var2.s(false);
            ((w2) eVar.f16601g).setValue((Function0) objU);
            Integer numValueOf = Integer.valueOf(i2);
            Integer numValueOf2 = Integer.valueOf(i2);
            int i10 = i8 >> 6;
            i0Var2.k0(511388516);
            boolean zG2 = i0Var2.g(eVar) | i0Var2.g(numValueOf2);
            Object objU2 = i0Var2.U();
            if (zG2 || objU2 == w0Var) {
                objU2 = new Pager$Pager$3$1(eVar, i2, null);
                i0Var2.t0(objU2);
            }
            i0Var2.s(false);
            j.g(i0Var2, numValueOf, (Function2) objU2);
            i0Var2.k0(1157296644);
            boolean zG3 = i0Var2.g(eVar);
            Object objU3 = i0Var2.U();
            if (zG3 || objU3 == w0Var) {
                objU3 = new Pager$Pager$4$1(eVar, null);
                i0Var2.t0(objU3);
            }
            i0Var2.s(false);
            j.g(i0Var2, eVar, (Function2) objU3);
            i0Var2.k0(1157296644);
            boolean zG4 = i0Var2.g(eVar);
            Object objU4 = i0Var2.U();
            if (zG4 || objU4 == w0Var) {
                objU4 = new Pager$Pager$5$1(eVar, null);
                i0Var2.t0(objU4);
            }
            i0Var2.s(false);
            j.g(i0Var2, eVar, (Function2) objU4);
            androidx.compose.ui.unit.d dVar = (androidx.compose.ui.unit.d) i0Var2.k(i1.f8066h);
            LayoutDirection layoutDirection = (LayoutDirection) i0Var2.k(i1.n);
            Boolean bool = Boolean.FALSE;
            eVar3 = eVar5;
            Object[] objArr = {dVar, a2Var2, bool, layoutDirection, bool, eVar};
            Object[] objArr2 = {dVar, eVar, bool, bool, a2Var, layoutDirection};
            i0Var2.k0(-568225417);
            boolean zG5 = false;
            for (int i11 = 0; i11 < 6; i11++) {
                zG5 |= i0Var2.g(objArr2[i11]);
            }
            Object objU5 = i0Var2.U();
            if (zG5 || objU5 == w0Var) {
                Pager$Pager$6$1 pager$Pager$6$1 = new Pager$Pager$6$1(dVar, eVar, a2Var, layoutDirection, null);
                eVar4 = eVar;
                i0Var2.t0(pager$Pager$6$1);
                objU5 = pager$Pager$6$1;
            } else {
                eVar4 = eVar;
            }
            i0Var2.s(false);
            j.j(objArr, (Function2) objU5, i0Var2);
            i0Var2.k0(1157296644);
            boolean zG6 = i0Var2.g(eVar4);
            Object objU6 = i0Var2.U();
            if (zG6 || objU6 == w0Var) {
                objU6 = new d();
                i0Var2.t0(objU6);
            }
            i0Var2.s(false);
            final d dVar2 = (d) objU6;
            final a aVar = new a(true);
            i0Var2.k0(-510388576);
            d0 d0Var = eVar4.f16596a;
            h hVar = new h(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, true, new b0(eVar3, 5));
            Object[] objArr3 = {Integer.valueOf(i2), null, aVar, fVar2, dVar2};
            i0Var2.k0(-568225417);
            boolean zG7 = false;
            for (int i12 = 0; i12 < 5; i12++) {
                zG7 |= i0Var2.g(objArr3[i12]);
            }
            Object objU7 = i0Var2.U();
            if (zG7 || objU7 == w0Var) {
                Function1<androidx.compose.foundation.lazy.l, Unit> function1 = new Function1<androidx.compose.foundation.lazy.l, Unit>() { // from class: com.google.accompanist.pager.Pager$Pager$8$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(1);
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        androidx.compose.foundation.lazy.l lVar = (androidx.compose.foundation.lazy.l) obj;
                        lVar.getClass();
                        final d dVar3 = dVar2;
                        final int i13 = i9;
                        final a aVar2 = aVar;
                        final androidx.compose.runtime.internal.f fVar3 = fVar2;
                        androidx.compose.foundation.lazy.l.o(lVar, i2, null, new androidx.compose.runtime.internal.f(new kotlin.jvm.functions.d() { // from class: com.google.accompanist.pager.Pager$Pager$8$1.1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(4);
                            }

                            /* JADX WARN: Code duplicated, block: B:23:0x004e  */
                            /* JADX WARN: Code duplicated, block: B:25:0x009f  */
                            /* JADX WARN: Code duplicated, block: B:26:0x00a3  */
                            @Override // kotlin.jvm.functions.d
                            public final Object invoke(Object obj2, Object obj3, Object obj4, Object obj5) {
                                int i14;
                                i0 i0Var3;
                                Function0 function0;
                                androidx.compose.foundation.lazy.d dVar4 = (androidx.compose.foundation.lazy.d) obj2;
                                int iIntValue = ((Number) obj3).intValue();
                                m mVar2 = (m) obj4;
                                int iIntValue2 = ((Number) obj5).intValue();
                                dVar4.getClass();
                                if ((iIntValue2 & 14) == 0) {
                                    i14 = (((i0) mVar2).g(dVar4) ? 4 : 2) | iIntValue2;
                                } else {
                                    i14 = iIntValue2;
                                }
                                if ((iIntValue2 & 112) == 0) {
                                    i14 |= ((i0) mVar2).e(iIntValue) ? 32 : 16;
                                }
                                if ((i14 & 731) == 146) {
                                    i0 i0Var4 = (i0) mVar2;
                                    if (i0Var4.I()) {
                                        i0Var4.c0();
                                    } else {
                                        q qVarY = n2.y(androidx.compose.foundation.lazy.d.b(dVar4, androidx.compose.ui.input.nestedscroll.d.a(n.b, aVar2, null)), null, 3);
                                        i0Var3 = (i0) mVar2;
                                        i0Var3.k0(733328855);
                                        androidx.compose.foundation.layout.u uVarE = r.e(androidx.compose.ui.b.f6879a, false, i0Var3, 0);
                                        i0Var3.k0(-1323940314);
                                        androidx.compose.ui.unit.d dVar5 = (androidx.compose.ui.unit.d) i0Var3.k(i1.f8066h);
                                        LayoutDirection layoutDirection2 = (LayoutDirection) i0Var3.k(i1.n);
                                        r2 r2Var = (r2) i0Var3.k(i1.t);
                                        g.N0.getClass();
                                        function0 = androidx.compose.ui.node.f.b;
                                        androidx.compose.runtime.internal.f fVarD = androidx.compose.ui.layout.i0.d(qVarY);
                                        i0Var3.n0();
                                        if (i0Var3.S) {
                                            i0Var3.l(function0);
                                        } else {
                                            i0Var3.w0();
                                        }
                                        i0Var3.y = false;
                                        j.r(i0Var3, uVarE, androidx.compose.ui.node.f.f7797g);
                                        j.r(i0Var3, dVar5, androidx.compose.ui.node.f.f7795e);
                                        j.r(i0Var3, layoutDirection2, androidx.compose.ui.node.f.f7798h);
                                        j.r(i0Var3, r2Var, androidx.compose.ui.node.f.f7799i);
                                        i0Var3.r();
                                        fVarD.invoke(new l2(i0Var3), i0Var3, 0);
                                        i0Var3.k0(2058660585);
                                        i0Var3.k0(-2137368960);
                                        fVar3.invoke(dVar3, Integer.valueOf(iIntValue), i0Var3, Integer.valueOf((i14 & 112) | (i13 & 896)));
                                        i0Var3.s(false);
                                        i0Var3.s(false);
                                        i0Var3.s(true);
                                        i0Var3.s(false);
                                        i0Var3.s(false);
                                    }
                                } else {
                                    q qVarY2 = n2.y(androidx.compose.foundation.lazy.d.b(dVar4, androidx.compose.ui.input.nestedscroll.d.a(n.b, aVar2, null)), null, 3);
                                    i0Var3 = (i0) mVar2;
                                    i0Var3.k0(733328855);
                                    androidx.compose.foundation.layout.u uVarE2 = r.e(androidx.compose.ui.b.f6879a, false, i0Var3, 0);
                                    i0Var3.k0(-1323940314);
                                    androidx.compose.ui.unit.d dVar6 = (androidx.compose.ui.unit.d) i0Var3.k(i1.f8066h);
                                    LayoutDirection layoutDirection3 = (LayoutDirection) i0Var3.k(i1.n);
                                    r2 r2Var2 = (r2) i0Var3.k(i1.t);
                                    g.N0.getClass();
                                    function0 = androidx.compose.ui.node.f.b;
                                    androidx.compose.runtime.internal.f fVarD2 = androidx.compose.ui.layout.i0.d(qVarY2);
                                    i0Var3.n0();
                                    if (i0Var3.S) {
                                        i0Var3.l(function0);
                                    } else {
                                        i0Var3.w0();
                                    }
                                    i0Var3.y = false;
                                    j.r(i0Var3, uVarE2, androidx.compose.ui.node.f.f7797g);
                                    j.r(i0Var3, dVar6, androidx.compose.ui.node.f.f7795e);
                                    j.r(i0Var3, layoutDirection3, androidx.compose.ui.node.f.f7798h);
                                    j.r(i0Var3, r2Var2, androidx.compose.ui.node.f.f7799i);
                                    i0Var3.r();
                                    fVarD2.invoke(new l2(i0Var3), i0Var3, 0);
                                    i0Var3.k0(2058660585);
                                    i0Var3.k0(-2137368960);
                                    fVar3.invoke(dVar3, Integer.valueOf(iIntValue), i0Var3, Integer.valueOf((i14 & 112) | (i13 & 896)));
                                    i0Var3.s(false);
                                    i0Var3.s(false);
                                    i0Var3.s(true);
                                    i0Var3.s(false);
                                    i0Var3.s(false);
                                }
                                return Unit.f87273a;
                            }
                        }, true, -70560628), 4);
                        return Unit.f87273a;
                    }
                };
                i0Var2.t0(function1);
                objU7 = function1;
            }
            i0Var2.s(false);
            i0Var = i0Var2;
            s.d(qVar, d0Var, a2Var, hVar, fVar, c0Var, z, (Function1) objU7, i0Var, ((i8 >> 3) & 14) | (i7 & 896) | (i8 & 7168) | ((i9 << 15) & 458752) | (i8 & 3670016) | (i10 & 29360128));
            i0Var.s(false);
        }
        y1 y1VarW = i0Var.w();
        if (y1VarW == null) {
            return;
        }
        final androidx.compose.ui.e eVar6 = eVar3;
        y1VarW.f6839d = new Function2<m, Integer, Unit>() { // from class: com.google.accompanist.pager.Pager$Pager$9
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(2);
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                ((Number) obj2).intValue();
                c.b(i2, qVar, eVar, c0Var, a2Var, z, fVar, eVar6, fVar2, (m) obj, i3 | 1, i4);
                return Unit.f87273a;
            }
        };
    }
}
