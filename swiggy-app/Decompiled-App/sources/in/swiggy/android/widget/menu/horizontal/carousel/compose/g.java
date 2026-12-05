package in.swiggy.android.widget.menu.horizontal.carousel.compose;

import androidx.appcompat.widget.a1;
import androidx.compose.foundation.layout.a0;
import androidx.compose.foundation.layout.c2;
import androidx.compose.foundation.layout.g2;
import androidx.compose.foundation.layout.i2;
import androidx.compose.foundation.layout.n1;
import androidx.compose.foundation.layout.n2;
import androidx.compose.foundation.layout.r;
import androidx.compose.foundation.layout.r1;
import androidx.compose.foundation.lazy.d0;
import androidx.compose.foundation.lazy.g0;
import androidx.compose.foundation.lazy.s;
import androidx.compose.foundation.p;
import androidx.compose.runtime.i0;
import androidx.compose.runtime.j;
import androidx.compose.runtime.l;
import androidx.compose.runtime.m;
import androidx.compose.runtime.saveable.k;
import androidx.compose.runtime.u2;
import androidx.compose.runtime.w0;
import androidx.compose.runtime.y1;
import androidx.compose.runtime.z2;
import androidx.compose.ui.graphics.u0;
import androidx.compose.ui.layout.o;
import androidx.compose.ui.layout.z0;
import androidx.compose.ui.n;
import androidx.compose.ui.platform.i1;
import androidx.compose.ui.q;
import com.facebook.internal.x;
import com.swiggy.assure.v1.x0;
import in.swiggy.android.dls.compose.theme.w;
import in.swiggy.android.dls.textview.TextColor;
import in.swiggy.android.dls.textview.TextStyleV2;
import in.swiggy.android.widget.compose.kit.m0;
import in.swiggy.android.widget.compose.kit.z;
import in.swiggy.android.widget.instamart.item.component.l0;
import java.util.ArrayList;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: classes8.dex */
public abstract class g {
    public static final void a(in.swiggy.android.widget.menu.horizontal.carousel.compose.kit.c cVar, q qVar, final Function1 function1, m mVar, int i2) {
        int i3;
        q qVar2;
        Object menuHorizontalCarouselRendererKt$MenuHorizontalCarousel$2$1;
        int i4;
        m0 m0Var;
        float f2;
        final in.swiggy.android.widget.menu.horizontal.carousel.compose.kit.c cVar2 = cVar;
        cVar2.getClass();
        i0 i0Var = (i0) mVar;
        i0Var.l0(2140560872);
        if ((i2 & 6) == 0) {
            i3 = (i0Var.g(cVar2) ? 4 : 2) | i2;
        } else {
            i3 = i2;
        }
        int i5 = i3 | 48;
        if ((i2 & 384) == 0) {
            i5 |= i0Var.i(function1) ? 256 : 128;
        }
        int i6 = i5;
        if (i0Var.Z(i6 & 1, (i6 & 147) != 146)) {
            d0 d0VarA = g0.a(0, 0, i0Var, 3);
            m0 m0Var2 = (m0) i0Var.k(z.f70004a);
            Object[] objArr = {cVar2.f75693c};
            Object objU = i0Var.U();
            w0 w0Var = l.f6605a;
            if (objU == w0Var) {
                objU = new l0(16);
                i0Var.t0(objU);
            }
            u2 u2Var = (u2) k.d(objArr, (Function0) objU, i0Var, 48);
            ArrayList arrayList = cVar2.f75696f;
            int i7 = i6 & 14;
            boolean zG = i0Var.g(m0Var2) | (i7 == 4) | i0Var.g(u2Var) | i0Var.g(d0VarA);
            Object objU2 = i0Var.U();
            if (zG || objU2 == w0Var) {
                i4 = i7;
                menuHorizontalCarouselRendererKt$MenuHorizontalCarousel$2$1 = new MenuHorizontalCarouselRendererKt$MenuHorizontalCarousel$2$1(m0Var2, cVar, d0VarA, u2Var, null);
                m0Var = m0Var2;
                cVar2 = cVar;
                i0Var.t0(menuHorizontalCarouselRendererKt$MenuHorizontalCarousel$2$1);
            } else {
                m0Var = m0Var2;
                menuHorizontalCarouselRendererKt$MenuHorizontalCarousel$2$1 = objU2;
                i4 = i7;
            }
            j.i(m0Var, arrayList, (Function2) menuHorizontalCarouselRendererKt$MenuHorizontalCarousel$2$1, i0Var);
            n nVar = n.b;
            q qVarE = n2.e(nVar, 1.0f);
            i0Var.j0(468356887);
            w wVar = (w) i0Var.k(in.swiggy.android.dls.compose.theme.i0.b);
            i0Var.s(false);
            q qVarD = p.d(qVarE, wVar.Q1(), androidx.compose.ui.graphics.i0.b);
            a0 a0VarA = androidx.compose.foundation.layout.z.a(androidx.compose.foundation.layout.k.f3587c, androidx.compose.ui.b.f6890m, i0Var, 0);
            int iHashCode = Long.hashCode(i0Var.T);
            androidx.compose.runtime.internal.k kVarM = i0Var.m();
            q qVarD2 = androidx.compose.ui.j.d(i0Var, qVarD);
            androidx.compose.ui.node.g.N0.getClass();
            Function0 function0 = androidx.compose.ui.node.f.b;
            i0Var.n0();
            if (i0Var.S) {
                i0Var.l(function0);
            } else {
                i0Var.w0();
            }
            j.r(i0Var, a0VarA, androidx.compose.ui.node.f.f7797g);
            j.r(i0Var, kVarM, androidx.compose.ui.node.f.f7796f);
            j.r(i0Var, Integer.valueOf(iHashCode), androidx.compose.ui.node.f.f7800j);
            j.q(i0Var, androidx.compose.ui.node.f.f7801k);
            j.r(i0Var, qVarD2, androidx.compose.ui.node.f.f7794d);
            int i8 = i4;
            boolean z = false;
            x.g(cVar2.f75694d, TextStyleV2.SUBHEADING1_NEUTRAL_BOLD, TextColor.TEXT_COLOR_HIGHEST_EMPHASIS, androidx.compose.foundation.layout.k.o(nVar, 16.0f, 16.0f, 16.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 8), 2, null, 2, false, null, false, null, null, null, i0Var, 1600944, 0, 8096);
            i0 i0Var2 = i0Var;
            String str = cVar2.f75695e;
            if (str == null || StringsKt.T(str)) {
                str = null;
            }
            if (str == null) {
                i0Var2.j0(-430765718);
                i0Var2.s(false);
                f2 = 16.0f;
            } else {
                x0.D(i0Var2, -430765717, nVar, 4.0f, i0Var2);
                f2 = 16.0f;
                x.g(str, TextStyleV2.BODY2_NEUTRAL_REGULAR, TextColor.TEXT_COLOR_LOW_EMPHASIS, androidx.compose.foundation.layout.k.m(16.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 2, nVar), 2, null, 2, false, null, false, null, null, null, i0Var2, 1600944, 0, 8096);
                i0Var2 = i0Var2;
                i0Var2.s(false);
            }
            n1.a(i0Var2, n2.g(nVar, f2));
            c2 c2VarC = androidx.compose.foundation.layout.k.c(8.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 8.0f, 8.0f, 2);
            boolean z2 = i8 == 4;
            if ((i6 & 896) == 256) {
                z = true;
            }
            boolean z3 = z | z2;
            Object objU3 = i0Var2.U();
            if (z3 || objU3 == w0Var) {
                objU3 = new Function1() { // from class: in.swiggy.android.widget.menu.horizontal.carousel.compose.a
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        androidx.compose.foundation.lazy.l lVar = (androidx.compose.foundation.lazy.l) obj;
                        lVar.getClass();
                        ArrayList arrayList2 = cVar2.f75696f;
                        MenuHorizontalCarouselRendererKt$MenuHorizontalCarousel$3$3$1$1 menuHorizontalCarouselRendererKt$MenuHorizontalCarousel$3$3$1$1 = MenuHorizontalCarouselRendererKt$MenuHorizontalCarousel$3$3$1$1.b;
                        lVar.n(arrayList2.size(), new e(arrayList2), new in.swiggy.address.ui.editaddressV2.j(arrayList2, 17), new androidx.compose.runtime.internal.f(new f(arrayList2, function1), true, 802480018));
                        return Unit.f87273a;
                    }
                };
                i0Var2.t0(objU3);
            }
            i0 i0Var3 = i0Var2;
            s.c(null, d0VarA, c2VarC, null, null, null, false, null, (Function1) objU3, i0Var3, 384, 505);
            i0Var = i0Var3;
            i0Var.s(true);
            qVar2 = nVar;
        } else {
            i0Var.c0();
            qVar2 = qVar;
        }
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new in.swiggy.android.widget.instamart.tooltip.compose.a((in.swiggy.android.widget.compose.kit.c2) cVar2, qVar2, (kotlin.f) function1, i2, 10);
        }
    }

    public static final void b(final in.swiggy.android.widget.menu.horizontal.carousel.compose.kit.b bVar, Function0 function0, m mVar, final int i2) {
        i0 i0Var;
        final Function0 function1 = function0;
        i0 i0Var2 = (i0) mVar;
        i0Var2.l0(210201287);
        int i3 = i2 | (i0Var2.g(bVar) ? 4 : 2) | (i0Var2.i(function1) ? 32 : 16);
        if (i0Var2.Z(i3 & 1, (i3 & 19) != 18)) {
            androidx.compose.foundation.shape.f fVarB = androidx.compose.foundation.shape.g.b(16.0f);
            androidx.compose.ui.unit.d dVar = (androidx.compose.ui.unit.d) i0Var2.k(i1.f8066h);
            int iS = dVar.S(290.0f);
            int iS2 = dVar.S(300.0f);
            n nVar = n.b;
            q qVarA = androidx.compose.ui.draw.n.a(androidx.compose.ui.draw.n.e(n2.p(androidx.compose.foundation.layout.k.m(8.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 2, nVar), 290.0f, 300.0f), 2.0f, fVarB, false, 0L, 0L, 28), fVarB);
            i0Var2.j0(468356887);
            z2 z2Var = in.swiggy.android.dls.compose.theme.i0.b;
            w wVar = (w) i0Var2.k(z2Var);
            i0Var2.s(false);
            long jR0 = wVar.r0();
            u0 u0Var = androidx.compose.ui.graphics.i0.b;
            q qVarD = p.d(qVarA, jR0, u0Var);
            z0 z0VarD = r.d(androidx.compose.ui.b.f6879a, false);
            int iHashCode = Long.hashCode(i0Var2.T);
            androidx.compose.runtime.internal.k kVarM = i0Var2.m();
            q qVarD2 = androidx.compose.ui.j.d(i0Var2, qVarD);
            androidx.compose.ui.node.g.N0.getClass();
            Function0 function2 = androidx.compose.ui.node.f.b;
            i0Var2.n0();
            if (i0Var2.S) {
                i0Var2.l(function2);
            } else {
                i0Var2.w0();
            }
            Function2 function3 = androidx.compose.ui.node.f.f7797g;
            j.r(i0Var2, z0VarD, function3);
            Function2 function4 = androidx.compose.ui.node.f.f7796f;
            j.r(i0Var2, kVarM, function4);
            Integer numValueOf = Integer.valueOf(iHashCode);
            Function2 function5 = androidx.compose.ui.node.f.f7800j;
            j.r(i0Var2, numValueOf, function5);
            Function1 function6 = androidx.compose.ui.node.f.f7801k;
            j.q(i0Var2, function6);
            Function2 function7 = androidx.compose.ui.node.f.f7794d;
            j.r(i0Var2, qVarD2, function7);
            String str = bVar.f75688c;
            boolean z = bVar.f75691f;
            coil.compose.l.a(in.swiggy.android.widget.compose.kit.r.a(iS, iS2, 248, null, str, false, false, false, false), bVar.b, n2.f3607c, null, null, o.f7679a, null, i0Var2, 1573248, 952);
            q qVarO = androidx.compose.foundation.layout.k.o(androidx.compose.foundation.layout.w.f3660a.a(n2.e(nVar, 1.0f), androidx.compose.ui.b.f6885h), 16.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 12.0f, 20.0f, 2);
            i2 i2VarA = g2.a(androidx.compose.foundation.layout.k.f3586a, androidx.compose.ui.b.f6888k, i0Var2, 48);
            int iHashCode2 = Long.hashCode(i0Var2.T);
            androidx.compose.runtime.internal.k kVarM2 = i0Var2.m();
            q qVarD3 = androidx.compose.ui.j.d(i0Var2, qVarO);
            i0Var2.n0();
            if (i0Var2.S) {
                i0Var2.l(function2);
            } else {
                i0Var2.w0();
            }
            j.r(i0Var2, i2VarA, function3);
            j.r(i0Var2, kVarM2, function4);
            androidx.activity.a.u(iHashCode2, i0Var2, function5, i0Var2, function6);
            r1 r1VarH = com.swiggy.gandalf.widgets.v2.h.h(i0Var2, qVarD3, function7, 1.0f, true);
            androidx.compose.ui.e eVar = androidx.compose.ui.b.f6890m;
            androidx.compose.foundation.layout.d dVar2 = androidx.compose.foundation.layout.k.f3587c;
            a0 a0VarA = androidx.compose.foundation.layout.z.a(dVar2, eVar, i0Var2, 0);
            int iHashCode3 = Long.hashCode(i0Var2.T);
            androidx.compose.runtime.internal.k kVarM3 = i0Var2.m();
            q qVarD4 = androidx.compose.ui.j.d(i0Var2, r1VarH);
            i0Var2.n0();
            if (i0Var2.S) {
                i0Var2.l(function2);
            } else {
                i0Var2.w0();
            }
            j.r(i0Var2, a0VarA, function3);
            j.r(i0Var2, kVarM3, function4);
            androidx.activity.a.u(iHashCode3, i0Var2, function5, i0Var2, function6);
            j.r(i0Var2, qVarD4, function7);
            x.g(bVar.f75689d, TextStyleV2.BODY2_NEUTRAL_BOLD, TextColor.TEXT_COLOR_HIGHEST_EMPHASIS_INVERSE, null, 1, null, 0, false, null, false, null, null, null, i0Var2, 25008, 0, 8168);
            i0 i0Var3 = i0Var2;
            String str2 = bVar.f75690e;
            if (str2 == null || StringsKt.T(str2)) {
                str2 = null;
            }
            if (str2 == null) {
                i0Var3.j0(-1994019237);
            } else {
                i0Var3.j0(-1994019236);
                x.g(str2, TextStyleV2.BODY3_NEUTRAL_REGULAR, TextColor.TEXT_COLOR_LOW_EMPHASIS_INVERSE, null, 1, null, 0, false, null, false, null, null, null, i0Var3, 25008, 0, 8168);
                i0Var3 = i0Var3;
            }
            i0Var3.s(false);
            i0Var3.s(true);
            a0 a0VarA2 = androidx.compose.foundation.layout.z.a(dVar2, androidx.compose.ui.b.n, i0Var3, 48);
            int iHashCode4 = Long.hashCode(i0Var3.T);
            androidx.compose.runtime.internal.k kVarM4 = i0Var3.m();
            q qVarD5 = androidx.compose.ui.j.d(i0Var3, nVar);
            i0Var3.n0();
            if (i0Var3.S) {
                i0Var3.l(function2);
            } else {
                i0Var3.w0();
            }
            j.r(i0Var3, a0VarA2, function3);
            j.r(i0Var3, kVarM4, function4);
            androidx.activity.a.u(iHashCode4, i0Var3, function5, i0Var3, function6);
            j.r(i0Var3, qVarD5, function7);
            q qVarI = com.swiggy.gandalf.widgets.v2.h.i(8.0f, n2.g(n2.s(nVar, 96.0f), 40.0f), i0Var3, 468356887);
            w wVar2 = (w) i0Var3.k(z2Var);
            i0Var3.s(false);
            q qVarD6 = p.d(qVarI, wVar2.Q1(), u0Var);
            i0Var3.j0(468356887);
            w wVar3 = (w) i0Var3.k(z2Var);
            i0Var3.s(false);
            function1 = function0;
            q qVarK = p.k(p.f(qVarD6, 1.0f, wVar3.X1(), androidx.compose.foundation.shape.g.b(8.0f)), bVar.f75691f, null, null, null, function1, 14);
            Object objU = i0Var3.U();
            if (objU == l.f6605a) {
                objU = new in.swiggy.android.widget.meals.compose.factory.f(28);
                i0Var3.t0(objU);
            }
            q qVarB = androidx.compose.ui.semantics.r.b(qVarK, false, (Function1) objU);
            z0 z0VarD2 = r.d(androidx.compose.ui.b.f6882e, false);
            int iHashCode5 = Long.hashCode(i0Var3.T);
            androidx.compose.runtime.internal.k kVarM5 = i0Var3.m();
            q qVarD7 = androidx.compose.ui.j.d(i0Var3, qVarB);
            i0Var3.n0();
            if (i0Var3.S) {
                i0Var3.l(function2);
            } else {
                i0Var3.w0();
            }
            j.r(i0Var3, z0VarD2, function3);
            j.r(i0Var3, kVarM5, function4);
            androidx.activity.a.u(iHashCode5, i0Var3, function5, i0Var3, function6);
            j.r(i0Var3, qVarD7, function7);
            i0 i0Var4 = i0Var3;
            x.g(z ? "ADD" : "UNAVAILABLE", TextStyleV2.BODY1_NEUTRAL_BOLD, z ? TextColor.COLOR_POSITIVE : TextColor.TEXT_COLOR_LOW_EMPHASIS, null, 1, null, 0, false, null, false, null, null, null, i0Var4, 24624, 0, 8168);
            i0Var = i0Var4;
            i0Var.s(true);
            if (bVar.f75692g && z) {
                x0.D(i0Var, 346245972, nVar, 2.0f, i0Var);
                x.g("Customisable", TextStyleV2.BODY3_NEUTRAL_REGULAR, TextColor.TEXT_COLOR_LOW_EMPHASIS_INVERSE, null, 1, null, 0, false, null, false, null, null, null, i0Var, 25014, 0, 8168);
                i0Var = i0Var;
            } else {
                i0Var.j0(337359140);
            }
            i0Var.s(false);
            a1.x(i0Var, true, true, true);
        } else {
            i0Var = i0Var2;
            i0Var.c0();
        }
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new Function2(function1, i2) { // from class: in.swiggy.android.widget.menu.horizontal.carousel.compose.b
                public final /* synthetic */ Function0 b;

                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iT = j.t(1);
                    g.b(this.f75676a, this.b, (m) obj, iT);
                    return Unit.f87273a;
                }
            };
        }
    }
}
