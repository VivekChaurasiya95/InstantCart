package in.swiggy.android.widget.presearchquery.compose;

import androidx.compose.animation.core.RepeatMode;
import androidx.compose.animation.core.h0;
import androidx.compose.animation.core.u1;
import androidx.compose.foundation.f2;
import androidx.compose.foundation.layout.g2;
import androidx.compose.foundation.layout.i2;
import androidx.compose.foundation.layout.n2;
import androidx.compose.runtime.i0;
import androidx.compose.runtime.w0;
import androidx.compose.runtime.y1;
import androidx.compose.runtime.y2;
import androidx.compose.ui.layout.j1;
import in.swiggy.android.widget.compose.kit.c2;
import in.swiggy.android.widget.compose.kit.k0;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* JADX INFO: loaded from: classes8.dex */
public final class g implements in.swiggy.android.widget.compose.kit.e0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f76212a;

    public /* synthetic */ g(int i2) {
        this.f76212a = i2;
    }

    @Override // in.swiggy.android.widget.compose.kit.e0
    public final void a(final c2 c2Var, final k0 k0Var, final in.swiggy.android.widget.compose.kit.y yVar, androidx.compose.runtime.m mVar, final int i2) {
        y1 y1VarW;
        Function2 function2;
        y1 y1VarW2;
        Function2 function3;
        int i3 = this.f76212a;
        w0 w0Var = androidx.compose.runtime.l.f6605a;
        switch (i3) {
            case 0:
                com.swiggy.gandalf.widgets.v2.h.w(c2Var, k0Var, yVar);
                i0 i0Var = (i0) mVar;
                i0Var.l0(-22373224);
                int i4 = (i2 & 6) == 0 ? i2 | (i0Var.g(c2Var) ? 4 : 2) : i2;
                if (i0Var.Z(i4 & 1, (i4 & 3) != 2)) {
                    if (c2Var instanceof h) {
                        i0Var.j0(-804418998);
                        i0Var.s(false);
                        h0 h0VarB = u1.b(u1.h("ideas-for-you-shimmer", i0Var, 0), -1.0f, 1.0f, androidx.compose.animation.core.c.d(4, 0L, androidx.compose.animation.core.c.i(1000, 0, new androidx.compose.animation.core.s(0.42f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 0.58f, 1.0f), 2), RepeatMode.Restart), "ideas-for-you-shimmer-progress", i0Var, 29064, 0);
                        h hVar = (h) c2Var;
                        boolean zG = i0Var.g(hVar.f76213c);
                        Object objU = i0Var.U();
                        if (zG || objU == w0Var) {
                            objU = new f0();
                            i0Var.t0(objU);
                        }
                        f0 f0Var = (f0) objU;
                        androidx.compose.foundation.shape.f fVarB = androidx.compose.foundation.shape.g.b(8.0f);
                        androidx.compose.foundation.shape.f fVarD = androidx.compose.foundation.shape.g.d(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 24.0f, 24.0f, 3);
                        androidx.compose.ui.n nVar = androidx.compose.ui.n.b;
                        androidx.compose.ui.q qVarO = androidx.compose.foundation.layout.k.o(androidx.compose.ui.draw.n.a(androidx.compose.foundation.p.d(n2.e(nVar, 1.0f), androidx.compose.ui.graphics.a0.f7009e, fVarD), fVarD), in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 16.0f, 7);
                        boolean zI = i0Var.i(f0Var);
                        Object objU2 = i0Var.U();
                        if (zI || objU2 == w0Var) {
                            objU2 = new PreSearchIdeasShimmerRenderer$Render$3$1(1, f0Var, f0.class, "onSectionPositioned", "onSectionPositioned(Landroidx/compose/ui/layout/LayoutCoordinates;)V", 0);
                            i0Var.t0(objU2);
                        }
                        androidx.compose.ui.q qVarB = j1.b(qVarO, (Function1) ((kotlin.reflect.f) objU2));
                        androidx.compose.ui.e eVar = androidx.compose.ui.b.f6890m;
                        androidx.compose.foundation.layout.d dVar = androidx.compose.foundation.layout.k.f3587c;
                        androidx.compose.foundation.layout.a0 a0VarA = androidx.compose.foundation.layout.z.a(dVar, eVar, i0Var, 0);
                        int iHashCode = Long.hashCode(i0Var.T);
                        androidx.compose.runtime.internal.k kVarM = i0Var.m();
                        androidx.compose.ui.q qVarD = androidx.compose.ui.j.d(i0Var, qVarB);
                        androidx.compose.ui.node.g.N0.getClass();
                        Function0 function0 = androidx.compose.ui.node.f.b;
                        i0Var.n0();
                        if (i0Var.S) {
                            i0Var.l(function0);
                        } else {
                            i0Var.w0();
                        }
                        Function2 function4 = androidx.compose.ui.node.f.f7797g;
                        androidx.compose.runtime.j.r(i0Var, a0VarA, function4);
                        Function2 function5 = androidx.compose.ui.node.f.f7796f;
                        androidx.compose.runtime.j.r(i0Var, kVarM, function5);
                        Integer numValueOf = Integer.valueOf(iHashCode);
                        Function2 function6 = androidx.compose.ui.node.f.f7800j;
                        androidx.compose.runtime.j.r(i0Var, numValueOf, function6);
                        Function1 function1 = androidx.compose.ui.node.f.f7801k;
                        androidx.compose.runtime.j.q(i0Var, function1);
                        Function2 function7 = androidx.compose.ui.node.f.f7794d;
                        androidx.compose.runtime.j.r(i0Var, qVarD, function7);
                        androidx.compose.ui.q qVarO2 = androidx.compose.foundation.layout.k.o(n2.e(nVar, 1.0f), 16.0f, 20.0f, 16.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 8);
                        androidx.compose.ui.f fVar = androidx.compose.ui.b.f6888k;
                        androidx.compose.foundation.layout.f fVar2 = androidx.compose.foundation.layout.k.f3586a;
                        i2 i2VarA = g2.a(fVar2, fVar, i0Var, 48);
                        int iHashCode2 = Long.hashCode(i0Var.T);
                        androidx.compose.runtime.internal.k kVarM2 = i0Var.m();
                        androidx.compose.ui.q qVarD2 = androidx.compose.ui.j.d(i0Var, qVarO2);
                        i0Var.n0();
                        if (i0Var.S) {
                            i0Var.l(function0);
                        } else {
                            i0Var.w0();
                        }
                        androidx.compose.runtime.j.r(i0Var, i2VarA, function4);
                        androidx.compose.runtime.j.r(i0Var, kVarM2, function5);
                        androidx.activity.a.u(iHashCode2, i0Var, function6, i0Var, function1);
                        androidx.compose.runtime.j.r(i0Var, qVarD2, function7);
                        boolean zG2 = i0Var.g(h0VarB);
                        Object objU3 = i0Var.U();
                        if (zG2 || objU3 == w0Var) {
                            objU3 = new in.swiggy.address.requestAddress.ui.d(h0VarB, 7);
                            i0Var.t0(objU3);
                        }
                        in.swiggy.android.widget.griddishfirst.view.di.a.h((Function0) objU3, f0Var, androidx.compose.ui.draw.n.a(n2.o(nVar, 16.0f), androidx.compose.foundation.shape.g.b(100.0f)), i0Var, 0);
                        boolean zG3 = i0Var.g(h0VarB);
                        Object objU4 = i0Var.U();
                        if (zG3 || objU4 == w0Var) {
                            objU4 = new in.swiggy.address.requestAddress.ui.d(h0VarB, 8);
                            i0Var.t0(objU4);
                        }
                        in.swiggy.android.widget.griddishfirst.view.di.a.h((Function0) objU4, f0Var, androidx.compose.ui.draw.n.a(n2.g(n2.s(androidx.compose.foundation.layout.k.o(nVar, 4.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 14), hVar.f76214d), 18.0f), androidx.compose.foundation.shape.g.b(12.0f)), i0Var, 0);
                        i0Var.s(true);
                        androidx.compose.ui.q qVarG = f2.g(n2.e(nVar, 1.0f), f2.f(i0Var), false);
                        androidx.compose.ui.f fVar3 = androidx.compose.ui.b.f6887j;
                        i2 i2VarA2 = g2.a(fVar2, fVar3, i0Var, 0);
                        int iHashCode3 = Long.hashCode(i0Var.T);
                        androidx.compose.runtime.internal.k kVarM3 = i0Var.m();
                        androidx.compose.ui.q qVarD3 = androidx.compose.ui.j.d(i0Var, qVarG);
                        i0Var.n0();
                        if (i0Var.S) {
                            i0Var.l(function0);
                        } else {
                            i0Var.w0();
                        }
                        androidx.compose.runtime.j.r(i0Var, i2VarA2, function4);
                        androidx.compose.runtime.j.r(i0Var, kVarM3, function5);
                        androidx.activity.a.u(iHashCode3, i0Var, function6, i0Var, function1);
                        androidx.compose.runtime.j.r(i0Var, qVarD3, function7);
                        androidx.compose.ui.q qVarO3 = androidx.compose.foundation.layout.k.o(nVar, 16.0f, 12.0f, 16.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 8);
                        androidx.compose.foundation.layout.a0 a0VarA2 = androidx.compose.foundation.layout.z.a(dVar, eVar, i0Var, 0);
                        int iHashCode4 = Long.hashCode(i0Var.T);
                        androidx.compose.runtime.internal.k kVarM4 = i0Var.m();
                        androidx.compose.ui.q qVarD4 = androidx.compose.ui.j.d(i0Var, qVarO3);
                        i0Var.n0();
                        if (i0Var.S) {
                            i0Var.l(function0);
                        } else {
                            i0Var.w0();
                        }
                        androidx.compose.runtime.j.r(i0Var, a0VarA2, function4);
                        androidx.compose.runtime.j.r(i0Var, kVarM4, function5);
                        androidx.activity.a.u(iHashCode4, i0Var, function6, i0Var, function1);
                        androidx.compose.runtime.j.r(i0Var, qVarD4, function7);
                        i2 i2VarA3 = g2.a(new androidx.compose.foundation.layout.h(10.0f, true, new androidx.appcompat.app.c0(false)), fVar3, i0Var, 6);
                        int iHashCode5 = Long.hashCode(i0Var.T);
                        androidx.compose.runtime.internal.k kVarM5 = i0Var.m();
                        androidx.compose.ui.q qVarD5 = androidx.compose.ui.j.d(i0Var, nVar);
                        i0Var.n0();
                        if (i0Var.S) {
                            i0Var.l(function0);
                        } else {
                            i0Var.w0();
                        }
                        androidx.compose.runtime.j.r(i0Var, i2VarA3, function4);
                        androidx.compose.runtime.j.r(i0Var, kVarM5, function5);
                        androidx.activity.a.u(iHashCode5, i0Var, function6, i0Var, function1);
                        androidx.compose.runtime.j.r(i0Var, qVarD5, function7);
                        boolean zG4 = i0Var.g(h0VarB);
                        Object objU5 = i0Var.U();
                        if (zG4 || objU5 == w0Var) {
                            objU5 = new in.swiggy.address.requestAddress.ui.d(h0VarB, 9);
                            i0Var.t0(objU5);
                        }
                        in.swiggy.android.widget.griddishfirst.view.di.a.h((Function0) objU5, f0Var, androidx.compose.ui.draw.n.a(n2.g(n2.s(nVar, hVar.f76215e), 32.0f), fVarB), i0Var, 0);
                        boolean zG5 = i0Var.g(h0VarB);
                        Object objU6 = i0Var.U();
                        if (zG5 || objU6 == w0Var) {
                            objU6 = new in.swiggy.address.requestAddress.ui.d(h0VarB, 10);
                            i0Var.t0(objU6);
                        }
                        in.swiggy.android.widget.griddishfirst.view.di.a.h((Function0) objU6, f0Var, androidx.compose.ui.draw.n.a(n2.g(n2.s(nVar, hVar.f76216f), 32.0f), fVarB), i0Var, 0);
                        i0Var.s(true);
                        androidx.compose.ui.q qVarO4 = androidx.compose.foundation.layout.k.o(nVar, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 12.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 13);
                        i2 i2VarA4 = g2.a(new androidx.compose.foundation.layout.h(10.0f, true, new androidx.appcompat.app.c0(false)), fVar3, i0Var, 6);
                        int iHashCode6 = Long.hashCode(i0Var.T);
                        androidx.compose.runtime.internal.k kVarM6 = i0Var.m();
                        androidx.compose.ui.q qVarD6 = androidx.compose.ui.j.d(i0Var, qVarO4);
                        i0Var.n0();
                        if (i0Var.S) {
                            i0Var.l(function0);
                        } else {
                            i0Var.w0();
                        }
                        androidx.compose.runtime.j.r(i0Var, i2VarA4, function4);
                        androidx.compose.runtime.j.r(i0Var, kVarM6, function5);
                        androidx.activity.a.u(iHashCode6, i0Var, function6, i0Var, function1);
                        androidx.compose.runtime.j.r(i0Var, qVarD6, function7);
                        boolean zG6 = i0Var.g(h0VarB);
                        Object objU7 = i0Var.U();
                        if (zG6 || objU7 == w0Var) {
                            objU7 = new in.swiggy.address.requestAddress.ui.d(h0VarB, 11);
                            i0Var.t0(objU7);
                        }
                        in.swiggy.android.widget.griddishfirst.view.di.a.h((Function0) objU7, f0Var, androidx.compose.ui.draw.n.a(n2.g(n2.s(nVar, hVar.f76217g), 32.0f), fVarB), i0Var, 0);
                        boolean zG7 = i0Var.g(h0VarB);
                        Object objU8 = i0Var.U();
                        if (zG7 || objU8 == w0Var) {
                            objU8 = new in.swiggy.address.requestAddress.ui.d(h0VarB, 12);
                            i0Var.t0(objU8);
                        }
                        in.swiggy.android.widget.griddishfirst.view.di.a.h((Function0) objU8, f0Var, androidx.compose.ui.draw.n.a(n2.g(n2.s(nVar, hVar.f76218h), 32.0f), fVarB), i0Var, 0);
                        i0Var.s(true);
                        i0Var.s(true);
                        i0Var.s(true);
                        i0Var.s(true);
                    } else {
                        y1VarW = i0Var.w();
                        if (y1VarW != null) {
                            final int i5 = 0;
                            function2 = new Function2(this) { // from class: in.swiggy.android.widget.presearchquery.compose.f
                                public final /* synthetic */ g b;

                                {
                                    this.b = this;
                                }

                                @Override // kotlin.jvm.functions.Function2
                                public final Object invoke(Object obj, Object obj2) {
                                    int i6 = i5;
                                    int i7 = i2;
                                    switch (i6) {
                                        case 0:
                                            ((Integer) obj2).getClass();
                                            this.b.a(c2Var, k0Var, yVar, (androidx.compose.runtime.m) obj, androidx.compose.runtime.j.t(i7 | 1));
                                            break;
                                        default:
                                            ((Integer) obj2).getClass();
                                            this.b.a(c2Var, k0Var, yVar, (androidx.compose.runtime.m) obj, androidx.compose.runtime.j.t(i7 | 1));
                                            break;
                                    }
                                    return Unit.f87273a;
                                }
                            };
                        }
                    }
                    y1VarW.f6839d = function2;
                } else {
                    i0Var.c0();
                }
                y1VarW = i0Var.w();
                if (y1VarW != null) {
                    final int i6 = 1;
                    function2 = new Function2(this) { // from class: in.swiggy.android.widget.presearchquery.compose.f
                        public final /* synthetic */ g b;

                        {
                            this.b = this;
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            int i7 = i6;
                            int i8 = i2;
                            switch (i7) {
                                case 0:
                                    ((Integer) obj2).getClass();
                                    this.b.a(c2Var, k0Var, yVar, (androidx.compose.runtime.m) obj, androidx.compose.runtime.j.t(i8 | 1));
                                    break;
                                default:
                                    ((Integer) obj2).getClass();
                                    this.b.a(c2Var, k0Var, yVar, (androidx.compose.runtime.m) obj, androidx.compose.runtime.j.t(i8 | 1));
                                    break;
                            }
                            return Unit.f87273a;
                        }
                    };
                    y1VarW.f6839d = function2;
                }
                break;
            default:
                com.swiggy.gandalf.widgets.v2.h.w(c2Var, k0Var, yVar);
                i0 i0Var2 = (i0) mVar;
                i0Var2.l0(-373430692);
                int i7 = (i2 & 6) == 0 ? (i0Var2.g(c2Var) ? 4 : 2) | i2 : i2;
                if ((i2 & 384) == 0) {
                    i7 |= i0Var2.g(yVar) ? 256 : 128;
                }
                if (i0Var2.Z(i7 & 1, (i7 & 131) != 130)) {
                    d0 d0Var = c2Var instanceof d0 ? (d0) c2Var : null;
                    if (d0Var == null) {
                        y1VarW2 = i0Var2.w();
                        if (y1VarW2 != null) {
                            final int i8 = 0;
                            function3 = new Function2(this) { // from class: in.swiggy.android.widget.presearchquery.compose.c0
                                public final /* synthetic */ g b;

                                {
                                    this.b = this;
                                }

                                @Override // kotlin.jvm.functions.Function2
                                public final Object invoke(Object obj, Object obj2) {
                                    int i9 = i8;
                                    int i10 = i2;
                                    switch (i9) {
                                        case 0:
                                            ((Integer) obj2).getClass();
                                            this.b.a(c2Var, k0Var, yVar, (androidx.compose.runtime.m) obj, androidx.compose.runtime.j.t(i10 | 1));
                                            break;
                                        default:
                                            ((Integer) obj2).getClass();
                                            this.b.a(c2Var, k0Var, yVar, (androidx.compose.runtime.m) obj, androidx.compose.runtime.j.t(i10 | 1));
                                            break;
                                    }
                                    return Unit.f87273a;
                                }
                            };
                        }
                    } else {
                        Boolean bool = (Boolean) ((y2) i0Var2.k(in.swiggy.android.widget.compose.kit.d0.f69864a)).getValue();
                        boolean zBooleanValue = bool.booleanValue();
                        Long lValueOf = Long.valueOf(d0Var.u);
                        int i9 = i7 & 896;
                        boolean zH = i0Var2.h(zBooleanValue) | (i9 == 256);
                        Object objU9 = i0Var2.U();
                        if (zH || objU9 == w0Var) {
                            objU9 = new PreSearchQueryWidgetRenderer$Render$1$1(zBooleanValue, yVar, null);
                            i0Var2.t0(objU9);
                        }
                        androidx.compose.runtime.j.i(lValueOf, bool, (Function2) objU9, i0Var2);
                        boolean z = i9 == 256;
                        Object objU10 = i0Var2.U();
                        if (z || objU10 == w0Var) {
                            objU10 = new in.swiggy.android.widget.discovery.facets.compose.a(yVar, 5);
                            i0Var2.t0(objU10);
                        }
                        b0.h(d0Var, null, (Function2) objU10, i0Var2, 0);
                    }
                    y1VarW2.f6839d = function3;
                } else {
                    i0Var2.c0();
                }
                y1VarW2 = i0Var2.w();
                if (y1VarW2 != null) {
                    final int i10 = 1;
                    function3 = new Function2(this) { // from class: in.swiggy.android.widget.presearchquery.compose.c0
                        public final /* synthetic */ g b;

                        {
                            this.b = this;
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            int i11 = i10;
                            int i12 = i2;
                            switch (i11) {
                                case 0:
                                    ((Integer) obj2).getClass();
                                    this.b.a(c2Var, k0Var, yVar, (androidx.compose.runtime.m) obj, androidx.compose.runtime.j.t(i12 | 1));
                                    break;
                                default:
                                    ((Integer) obj2).getClass();
                                    this.b.a(c2Var, k0Var, yVar, (androidx.compose.runtime.m) obj, androidx.compose.runtime.j.t(i12 | 1));
                                    break;
                            }
                            return Unit.f87273a;
                        }
                    };
                    y1VarW2.f6839d = function3;
                }
                break;
        }
    }
}
