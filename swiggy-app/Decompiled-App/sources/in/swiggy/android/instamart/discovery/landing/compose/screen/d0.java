package in.swiggy.android.instamart.discovery.landing.compose.screen;

import androidx.compose.foundation.layout.n2;
import androidx.compose.runtime.y2;
import androidx.compose.runtime.z2;
import com.google.mlkit.vision.barcode.common.Barcode;
import in.swiggy.android.compose.screen.host.v6;
import java.util.List;
import kotlin.collections.builders.MapBuilder;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: classes6.dex */
public abstract class d0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final androidx.compose.runtime.internal.f f53652a;
    public static final androidx.compose.runtime.internal.f b;

    static {
        new androidx.compose.runtime.internal.f(new in.swiggy.android.dosplitbill.presentation.ui.c(12), false, -1409063337);
        f53652a = new androidx.compose.runtime.internal.f(new androidx.compose.foundation.contextmenu.b(28), false, -1114922443);
        b = new androidx.compose.runtime.internal.f(new androidx.compose.foundation.contextmenu.b(29), false, -462151825);
    }

    public static final void a(boolean z, y2 y2Var, long j2, androidx.compose.runtime.m mVar, int i2) {
        y2 y2Var2;
        long j3;
        float fJ;
        float fJ2;
        long jL1;
        List listJ;
        androidx.compose.runtime.i0 i0Var = (androidx.compose.runtime.i0) mVar;
        i0Var.l0(1704112828);
        int i3 = (i2 & 6) == 0 ? (i0Var.h(z) ? 4 : 2) | i2 : i2;
        if ((i2 & 48) == 0) {
            y2Var2 = y2Var;
            i3 |= i0Var.g(y2Var2) ? 32 : 16;
        } else {
            y2Var2 = y2Var;
        }
        if ((i2 & 384) == 0) {
            j3 = j2;
            i3 |= i0Var.f(j3) ? 256 : 128;
        } else {
            j3 = j2;
        }
        if (i0Var.Z(i3 & 1, (i3 & 147) != 146)) {
            if (z) {
                i0Var.j0(711988808);
                fJ = kotlin.jvm.internal.m.j(i0Var, in.swiggy.android.commonsui.ui.g.dimen_32dp);
                i0Var.s(false);
            } else {
                i0Var.j0(712056264);
                fJ = kotlin.jvm.internal.m.j(i0Var, in.swiggy.android.commonsui.ui.g.dimen_36dp);
                i0Var.s(false);
            }
            if (z) {
                i0Var.j0(712164361);
                fJ2 = kotlin.jvm.internal.m.j(i0Var, in.swiggy.android.commonsui.ui.g.dimen_8dp);
                i0Var.s(false);
            } else {
                i0Var.j0(712230856);
                fJ2 = kotlin.jvm.internal.m.j(i0Var, in.swiggy.android.commonsui.ui.g.dimen_18dp);
                i0Var.s(false);
            }
            float f2 = fJ2;
            if (z) {
                i0Var.j0(712335760);
                i0Var.j0(468356887);
                in.swiggy.android.dls.compose.theme.w wVar = (in.swiggy.android.dls.compose.theme.w) i0Var.k(in.swiggy.android.dls.compose.theme.i0.b);
                i0Var.s(false);
                jL1 = wVar.r0();
                i0Var.s(false);
            } else {
                i0Var.j0(712395249);
                i0Var.j0(468356887);
                in.swiggy.android.dls.compose.theme.w wVar2 = (in.swiggy.android.dls.compose.theme.w) i0Var.k(in.swiggy.android.dls.compose.theme.i0.b);
                i0Var.s(false);
                jL1 = wVar2.l1();
                i0Var.s(false);
            }
            long j4 = jL1;
            if (z) {
                i0Var.j0(712499378);
                listJ = kotlin.collections.a0.j(new androidx.compose.ui.unit.g(kotlin.jvm.internal.m.j(i0Var, in.swiggy.android.commonsui.ui.g.dimen_40dp)), new androidx.compose.ui.unit.g(kotlin.jvm.internal.m.j(i0Var, in.swiggy.android.commonsui.ui.g.dimen_120dp)), new androidx.compose.ui.unit.g(kotlin.jvm.internal.m.j(i0Var, in.swiggy.android.commonsui.ui.g.dimen_120dp)), new androidx.compose.ui.unit.g(kotlin.jvm.internal.m.j(i0Var, in.swiggy.android.commonsui.ui.g.dimen_120dp)));
                i0Var.s(false);
            } else {
                i0Var.j0(712777231);
                listJ = kotlin.collections.a0.j(new androidx.compose.ui.unit.g(kotlin.jvm.internal.m.j(i0Var, in.swiggy.android.commonsui.ui.g.dimen_40dp)), new androidx.compose.ui.unit.g(kotlin.jvm.internal.m.j(i0Var, in.swiggy.android.commonsui.ui.g.dimen_120dp)), new androidx.compose.ui.unit.g(kotlin.jvm.internal.m.j(i0Var, in.swiggy.android.commonsui.ui.g.dimen_180dp)));
                i0Var.s(false);
            }
            List list = listJ;
            androidx.compose.ui.n nVar = androidx.compose.ui.n.b;
            int i4 = i3 << 6;
            int i5 = (i4 & 7168) | 432 | (i4 & 57344);
            float f3 = fJ;
            androidx.compose.ui.q qVarV = in.swiggy.android.commons.utils.c.v(in.swiggy.android.widget.compose.kit.e.j(androidx.compose.foundation.layout.k.o(n2.e(nVar, 1.0f), kotlin.jvm.internal.m.j(i0Var, in.swiggy.android.commonsui.ui.g.dimen_12dp), kotlin.jvm.internal.m.j(i0Var, in.swiggy.android.dls.h.spacing_small), in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 12), "view1"), 1.0f, 0.5f, y2Var2, j3, null, i0Var, i5, 16);
            i0Var = i0Var;
            androidx.compose.foundation.layout.i2 i2VarA = androidx.compose.foundation.layout.g2.a(androidx.compose.foundation.layout.k.f3586a, androidx.compose.ui.b.f6887j, i0Var, 0);
            int iHashCode = Long.hashCode(i0Var.T);
            androidx.compose.runtime.internal.k kVarM = i0Var.m();
            androidx.compose.ui.q qVarD = androidx.compose.ui.j.d(i0Var, qVarV);
            androidx.compose.ui.node.g.N0.getClass();
            Function0 function0 = androidx.compose.ui.node.f.b;
            i0Var.n0();
            if (i0Var.S) {
                i0Var.l(function0);
            } else {
                i0Var.w0();
            }
            androidx.compose.runtime.j.r(i0Var, i2VarA, androidx.compose.ui.node.f.f7797g);
            androidx.compose.runtime.j.r(i0Var, kVarM, androidx.compose.ui.node.f.f7796f);
            androidx.compose.runtime.j.r(i0Var, Integer.valueOf(iHashCode), androidx.compose.ui.node.f.f7800j);
            androidx.compose.runtime.j.q(i0Var, androidx.compose.ui.node.f.f7801k);
            androidx.compose.runtime.j.r(i0Var, qVarD, androidx.compose.ui.node.f.f7794d);
            i0Var.j0(-1381510654);
            int i6 = 0;
            for (Object obj : list) {
                int i7 = i6 + 1;
                if (i6 < 0) {
                    kotlin.collections.a0.p();
                    throw null;
                }
                float f4 = ((androidx.compose.ui.unit.g) obj).f8729a;
                if (i6 > 0) {
                    i0Var.j0(1808702309);
                    androidx.compose.foundation.layout.n1.a(i0Var, n2.s(nVar, kotlin.jvm.internal.m.j(i0Var, in.swiggy.android.dls.h.spacing_x_small)));
                } else {
                    i0Var.j0(1796030997);
                }
                i0Var.s(false);
                in.swiggy.android.commons.utils.c.m(f2, 0, j4, i0Var, n2.p(nVar, f4, f3));
                i6 = i7;
            }
            i0Var.s(false);
            i0Var.s(true);
        } else {
            i0Var.c0();
        }
        androidx.compose.runtime.y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new androidx.compose.material.z1(z, y2Var, j2, i2);
        }
    }

    public static final void b(androidx.compose.runtime.m mVar, int i2) {
        androidx.compose.runtime.i0 i0Var = (androidx.compose.runtime.i0) mVar;
        i0Var.l0(99481982);
        if (i0Var.Z(i2 & 1, i2 != 0)) {
            float fJ = kotlin.jvm.internal.m.j(i0Var, in.swiggy.android.commonsui.ui.g.dimen_36dp);
            float fJ2 = kotlin.jvm.internal.m.j(i0Var, in.swiggy.android.commonsui.ui.g.dimen_24dp);
            androidx.compose.ui.n nVar = androidx.compose.ui.n.b;
            androidx.compose.ui.q qVarG = n2.g(n2.e(nVar, 1.0f), fJ);
            androidx.compose.ui.layout.z0 z0VarD = androidx.compose.foundation.layout.r.d(androidx.compose.ui.b.f6879a, false);
            int iHashCode = Long.hashCode(i0Var.T);
            androidx.compose.runtime.internal.k kVarM = i0Var.m();
            androidx.compose.ui.q qVarD = androidx.compose.ui.j.d(i0Var, qVarG);
            androidx.compose.ui.node.g.N0.getClass();
            Function0 function0 = androidx.compose.ui.node.f.b;
            i0Var.n0();
            if (i0Var.S) {
                i0Var.l(function0);
            } else {
                i0Var.w0();
            }
            androidx.compose.runtime.j.r(i0Var, z0VarD, androidx.compose.ui.node.f.f7797g);
            androidx.compose.runtime.j.r(i0Var, kVarM, androidx.compose.ui.node.f.f7796f);
            androidx.compose.runtime.j.r(i0Var, Integer.valueOf(iHashCode), androidx.compose.ui.node.f.f7800j);
            androidx.compose.runtime.j.q(i0Var, androidx.compose.ui.node.f.f7801k);
            androidx.compose.runtime.j.r(i0Var, qVarD, androidx.compose.ui.node.f.f7794d);
            androidx.compose.ui.g gVar = androidx.compose.ui.b.f6881d;
            androidx.compose.foundation.layout.w wVar = androidx.compose.foundation.layout.w.f3660a;
            androidx.compose.ui.q qVarJ = in.swiggy.android.widget.compose.kit.e.j(n2.p(androidx.compose.foundation.layout.k.o(wVar.a(nVar, gVar), kotlin.jvm.internal.m.j(i0Var, in.swiggy.android.dls.h.spacing_medium), in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 14), kotlin.jvm.internal.m.j(i0Var, in.swiggy.android.commonsui.ui.g.dimen_250dp), fJ), "view1");
            float fJ3 = kotlin.jvm.internal.m.j(i0Var, in.swiggy.android.commonsui.ui.g.dimen_18dp);
            i0Var.j0(468356887);
            z2 z2Var = in.swiggy.android.dls.compose.theme.i0.b;
            in.swiggy.android.dls.compose.theme.w wVar2 = (in.swiggy.android.dls.compose.theme.w) i0Var.k(z2Var);
            i0Var.s(false);
            in.swiggy.android.commons.utils.c.m(fJ3, 0, wVar2.l1(), i0Var, qVarJ);
            androidx.compose.ui.q qVarJ2 = in.swiggy.android.widget.compose.kit.e.j(n2.o(androidx.compose.foundation.layout.k.o(wVar.a(nVar, androidx.compose.ui.b.f6883f), in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, kotlin.jvm.internal.m.j(i0Var, in.swiggy.android.dls.h.spacing_medium), in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 11), fJ2), "view3");
            i0Var.j0(468356887);
            in.swiggy.android.dls.compose.theme.w wVar3 = (in.swiggy.android.dls.compose.theme.w) i0Var.k(z2Var);
            i0Var.s(false);
            in.swiggy.android.commons.utils.c.m(fJ2, 0, wVar3.r0(), i0Var, qVarJ2);
            i0Var.s(true);
            androidx.compose.foundation.layout.n1.a(i0Var, n2.g(nVar, kotlin.jvm.internal.m.j(i0Var, in.swiggy.android.commonsui.ui.g.dimen_16dp) - ((fJ - fJ2) / 2.0f)));
            androidx.compose.foundation.layout.r.a(in.swiggy.android.widget.compose.kit.e.j(n2.g(n2.e(nVar, 1.0f), kotlin.jvm.internal.m.j(i0Var, in.swiggy.android.commonsui.ui.g.dimen_1dp)), "view4"), i0Var, 0);
        } else {
            i0Var.c0();
        }
        androidx.compose.runtime.y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new in.swiggy.android.dosplitbill.presentation.ui.c(i2, 10);
        }
    }

    public static final void c(androidx.compose.ui.q qVar, androidx.compose.runtime.m mVar, int i2) {
        androidx.compose.runtime.i0 i0Var = (androidx.compose.runtime.i0) mVar;
        i0Var.l0(-2037582019);
        int i3 = i2 | 48;
        int i4 = 0;
        if (i0Var.Z(i3 & 1, (i3 & 19) != 18)) {
            y2 y2VarU = in.swiggy.android.commons.utils.c.U(i0Var, 6);
            i0Var.j0(468356887);
            in.swiggy.android.dls.compose.theme.w wVar = (in.swiggy.android.dls.compose.theme.w) i0Var.k(in.swiggy.android.dls.compose.theme.i0.b);
            i0Var.s(false);
            long jQ1 = wVar.Q1();
            androidx.compose.ui.q qVarV = in.swiggy.android.commons.utils.c.v(in.swiggy.android.widget.compose.kit.e.j(androidx.compose.foundation.p.d(qVar, jQ1, androidx.compose.ui.graphics.i0.b), "shimmer_container"), 1.0f, 0.5f, y2VarU, jQ1, new androidx.compose.ui.unit.g(kotlin.jvm.internal.m.j(i0Var, in.swiggy.android.commonsui.ui.g.dimen_200dp)), i0Var, 432, 0);
            androidx.compose.foundation.layout.a0 a0VarA = androidx.compose.foundation.layout.z.a(androidx.compose.foundation.layout.k.f3587c, androidx.compose.ui.b.f6890m, i0Var, 0);
            int iHashCode = Long.hashCode(i0Var.T);
            androidx.compose.runtime.internal.k kVarM = i0Var.m();
            androidx.compose.ui.q qVarD = androidx.compose.ui.j.d(i0Var, qVarV);
            androidx.compose.ui.node.g.N0.getClass();
            Function0 function0 = androidx.compose.ui.node.f.b;
            i0Var.n0();
            if (i0Var.S) {
                i0Var.l(function0);
            } else {
                i0Var.w0();
            }
            androidx.compose.runtime.j.r(i0Var, a0VarA, androidx.compose.ui.node.f.f7797g);
            androidx.compose.runtime.j.r(i0Var, kVarM, androidx.compose.ui.node.f.f7796f);
            androidx.compose.runtime.j.r(i0Var, Integer.valueOf(iHashCode), androidx.compose.ui.node.f.f7800j);
            androidx.compose.runtime.j.q(i0Var, androidx.compose.ui.node.f.f7801k);
            androidx.compose.runtime.j.r(i0Var, qVarD, androidx.compose.ui.node.f.f7794d);
            f(54, 0, i0Var, n2.e(androidx.compose.ui.n.b, 1.0f), true);
            i0Var.s(true);
        } else {
            i0Var.c0();
        }
        androidx.compose.runtime.y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new b(qVar, i2, i4);
        }
    }

    public static final void d(boolean z, boolean z2, androidx.compose.ui.q qVar, androidx.compose.runtime.m mVar, int i2) {
        int i3;
        int i4;
        boolean z3 = z2;
        androidx.compose.runtime.i0 i0Var = (androidx.compose.runtime.i0) mVar;
        i0Var.l0(491116725);
        if ((i2 & 6) == 0) {
            i3 = (i0Var.h(z) ? 4 : 2) | i2;
        } else {
            i3 = i2;
        }
        if ((i2 & 48) == 0) {
            i3 |= i0Var.h(z3) ? 32 : 16;
        }
        if ((i2 & 384) == 0) {
            i3 |= i0Var.g(qVar) ? 256 : 128;
        }
        if ((i2 & 3072) == 0) {
            i3 |= i0Var.g(null) ? Barcode.FORMAT_PDF417 : 1024;
        }
        if (i0Var.Z(i3 & 1, (i3 & 1171) != 1170)) {
            y2 y2VarU = in.swiggy.android.commons.utils.c.U(i0Var, (i3 >> 9) & 14);
            i0Var.j0(468356887);
            in.swiggy.android.dls.compose.theme.w wVar = (in.swiggy.android.dls.compose.theme.w) i0Var.k(in.swiggy.android.dls.compose.theme.i0.b);
            i0Var.s(false);
            long jQ1 = wVar.Q1();
            androidx.compose.foundation.layout.k0 k0Var = n2.f3607c;
            androidx.compose.ui.q qVarV = in.swiggy.android.commons.utils.c.v(in.swiggy.android.widget.compose.kit.e.j(androidx.compose.ui.draw.n.b(androidx.compose.foundation.p.d(qVar.then(k0Var), jQ1, androidx.compose.ui.graphics.i0.b)), "shimmer_layout"), 1.0f, 0.5f, y2VarU, jQ1, new androidx.compose.ui.unit.g(kotlin.jvm.internal.m.j(i0Var, in.swiggy.android.commonsui.ui.g.dimen_200dp)), i0Var, 432, 0);
            androidx.compose.ui.layout.z0 z0VarD = androidx.compose.foundation.layout.r.d(androidx.compose.ui.b.f6879a, false);
            int iHashCode = Long.hashCode(i0Var.T);
            androidx.compose.runtime.internal.k kVarM = i0Var.m();
            androidx.compose.ui.q qVarD = androidx.compose.ui.j.d(i0Var, qVarV);
            androidx.compose.ui.node.g.N0.getClass();
            Function0 function0 = androidx.compose.ui.node.f.b;
            i0Var.n0();
            if (i0Var.S) {
                i0Var.l(function0);
            } else {
                i0Var.w0();
            }
            Function2 function2 = androidx.compose.ui.node.f.f7797g;
            androidx.compose.runtime.j.r(i0Var, z0VarD, function2);
            Function2 function3 = androidx.compose.ui.node.f.f7796f;
            androidx.compose.runtime.j.r(i0Var, kVarM, function3);
            Integer numValueOf = Integer.valueOf(iHashCode);
            Function2 function4 = androidx.compose.ui.node.f.f7800j;
            androidx.compose.runtime.j.r(i0Var, numValueOf, function4);
            Function1 function1 = androidx.compose.ui.node.f.f7801k;
            androidx.compose.runtime.j.q(i0Var, function1);
            Function2 function5 = androidx.compose.ui.node.f.f7794d;
            androidx.compose.runtime.j.r(i0Var, qVarD, function5);
            androidx.compose.ui.q qVarJ = in.swiggy.android.widget.compose.kit.e.j(androidx.compose.foundation.layout.k.o(k0Var, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, kotlin.jvm.internal.m.j(i0Var, in.swiggy.android.dls.h.spacing_medium), in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 13), "shimmer_container");
            int i5 = i3;
            androidx.compose.foundation.layout.a0 a0VarA = androidx.compose.foundation.layout.z.a(androidx.compose.foundation.layout.k.f3587c, androidx.compose.ui.b.f6890m, i0Var, 0);
            int iHashCode2 = Long.hashCode(i0Var.T);
            androidx.compose.runtime.internal.k kVarM2 = i0Var.m();
            androidx.compose.ui.q qVarD2 = androidx.compose.ui.j.d(i0Var, qVarJ);
            i0Var.n0();
            if (i0Var.S) {
                i0Var.l(function0);
            } else {
                i0Var.w0();
            }
            androidx.compose.runtime.j.r(i0Var, a0VarA, function2);
            androidx.compose.runtime.j.r(i0Var, kVarM2, function3);
            androidx.activity.a.u(iHashCode2, i0Var, function4, i0Var, function1);
            androidx.compose.runtime.j.r(i0Var, qVarD2, function5);
            if (z) {
                i0Var.j0(-315245306);
                i4 = 0;
                b(i0Var, 0);
                i0Var.s(false);
            } else {
                i4 = 0;
                i0Var.j0(-315171464);
                androidx.compose.foundation.layout.n1.a(i0Var, n2.g(androidx.compose.ui.n.b, kotlin.jvm.internal.m.j(i0Var, in.swiggy.android.commonsui.ui.g.dimen_6dp)));
                i0Var.s(false);
            }
            androidx.compose.foundation.layout.r1 r1Var = new androidx.compose.foundation.layout.r1(1.0f, true);
            androidx.compose.foundation.layout.i2 i2VarA = androidx.compose.foundation.layout.g2.a(androidx.compose.foundation.layout.k.f3586a, androidx.compose.ui.b.f6887j, i0Var, i4);
            int iHashCode3 = Long.hashCode(i0Var.T);
            androidx.compose.runtime.internal.k kVarM3 = i0Var.m();
            androidx.compose.ui.q qVarD3 = androidx.compose.ui.j.d(i0Var, r1Var);
            i0Var.n0();
            if (i0Var.S) {
                i0Var.l(function0);
            } else {
                i0Var.w0();
            }
            androidx.compose.runtime.j.r(i0Var, i2VarA, function2);
            androidx.compose.runtime.j.r(i0Var, kVarM3, function3);
            androidx.activity.a.u(iHashCode3, i0Var, function4, i0Var, function1);
            androidx.compose.runtime.j.r(i0Var, qVarD3, function5);
            e(i0Var, 0);
            i0Var = i0Var;
            z3 = z2;
            i(false, z3, y2VarU, new androidx.compose.foundation.layout.r1(1.0f, true), i0Var, (i5 & 112) | 6);
            androidx.appcompat.widget.a1.x(i0Var, true, true, true);
        } else {
            i0Var.c0();
        }
        androidx.compose.runtime.y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new in.swiggy.android.dls.compose.filterchip.h(z, z3, qVar, i2);
        }
    }

    public static final void e(androidx.compose.runtime.m mVar, int i2) {
        androidx.compose.runtime.i0 i0Var = (androidx.compose.runtime.i0) mVar;
        i0Var.l0(2080569165);
        if (i0Var.Z(i2 & 1, i2 != 0)) {
            androidx.compose.ui.n nVar = androidx.compose.ui.n.b;
            androidx.compose.ui.q qVarJ = in.swiggy.android.widget.compose.kit.e.j(n2.c(n2.s(nVar, 76.0f), 1.0f), "line");
            androidx.compose.foundation.layout.a0 a0VarA = androidx.compose.foundation.layout.z.a(androidx.compose.foundation.layout.k.f3587c, androidx.compose.ui.b.n, i0Var, 48);
            int iHashCode = Long.hashCode(i0Var.T);
            androidx.compose.runtime.internal.k kVarM = i0Var.m();
            androidx.compose.ui.q qVarD = androidx.compose.ui.j.d(i0Var, qVarJ);
            androidx.compose.ui.node.g.N0.getClass();
            Function0 function0 = androidx.compose.ui.node.f.b;
            i0Var.n0();
            if (i0Var.S) {
                i0Var.l(function0);
            } else {
                i0Var.w0();
            }
            androidx.compose.runtime.j.r(i0Var, a0VarA, androidx.compose.ui.node.f.f7797g);
            androidx.compose.runtime.j.r(i0Var, kVarM, androidx.compose.ui.node.f.f7796f);
            androidx.compose.runtime.j.r(i0Var, Integer.valueOf(iHashCode), androidx.compose.ui.node.f.f7800j);
            androidx.compose.runtime.j.q(i0Var, androidx.compose.ui.node.f.f7801k);
            androidx.compose.runtime.j.r(i0Var, qVarD, androidx.compose.ui.node.f.f7794d);
            float fJ = kotlin.jvm.internal.m.j(i0Var, in.swiggy.android.commonsui.ui.g.dimen_56dp);
            float fJ2 = kotlin.jvm.internal.m.j(i0Var, in.swiggy.android.commonsui.ui.g.dimen_8dp);
            androidx.compose.foundation.layout.n1.a(i0Var, n2.g(nVar, kotlin.jvm.internal.m.j(i0Var, in.swiggy.android.commonsui.ui.g.dimen_12dp)));
            i0Var.j0(2005499410);
            int i3 = 0;
            for (int i4 = 9; i3 < i4; i4 = 9) {
                int i5 = i3 + 1;
                androidx.compose.ui.q qVarJ2 = in.swiggy.android.widget.compose.kit.e.j(n2.o(nVar, fJ), "box" + i5);
                i0Var.j0(468356887);
                z2 z2Var = in.swiggy.android.dls.compose.theme.i0.b;
                in.swiggy.android.dls.compose.theme.w wVar = (in.swiggy.android.dls.compose.theme.w) i0Var.k(z2Var);
                i0Var.s(false);
                in.swiggy.android.commons.utils.c.m(fJ, 0, wVar.r0(), i0Var, qVarJ2);
                float f2 = fJ;
                if (i3 < 8) {
                    com.swiggy.assure.v1.x0.D(i0Var, -530445808, nVar, fJ2, i0Var);
                    androidx.compose.ui.q qVarJ3 = in.swiggy.android.widget.compose.kit.e.j(n2.p(nVar, kotlin.jvm.internal.m.j(i0Var, in.swiggy.android.commonsui.ui.g.dimen_36dp), fJ2), "box" + i5 + "t");
                    float fJ3 = kotlin.jvm.internal.m.j(i0Var, in.swiggy.android.commonsui.ui.g.dimen_18dp);
                    i0Var.j0(468356887);
                    in.swiggy.android.dls.compose.theme.w wVar2 = (in.swiggy.android.dls.compose.theme.w) i0Var.k(z2Var);
                    i0Var.s(false);
                    in.swiggy.android.commons.utils.c.m(fJ3, 0, wVar2.l1(), i0Var, qVarJ3);
                    androidx.compose.foundation.layout.n1.a(i0Var, n2.g(nVar, (kotlin.jvm.internal.m.j(i0Var, in.swiggy.android.commonsui.ui.g.dimen_40dp) - fJ2) - fJ2));
                } else {
                    i0Var.j0(-540497093);
                }
                i0Var.s(false);
                i3 = i5;
                fJ = f2;
            }
            i0Var.s(false);
            i0Var.s(true);
        } else {
            i0Var.c0();
        }
        androidx.compose.runtime.y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new in.swiggy.android.dosplitbill.presentation.ui.c(i2, 9);
        }
    }

    public static final void f(int i2, int i3, androidx.compose.runtime.m mVar, androidx.compose.ui.q qVar, boolean z) {
        int i4;
        boolean z2;
        androidx.compose.runtime.i0 i0Var = (androidx.compose.runtime.i0) mVar;
        i0Var.l0(-1679772743);
        if ((i2 & 6) == 0) {
            i4 = (i0Var.g(qVar) ? 4 : 2) | i2;
        } else {
            i4 = i2;
        }
        int i5 = i3 & 2;
        if (i5 != 0) {
            i4 |= 48;
        } else if ((i2 & 48) == 0) {
            i4 |= i0Var.h(z) ? 32 : 16;
        }
        if (i0Var.Z(i4 & 1, (i4 & 19) != 18)) {
            boolean z3 = i5 != 0 ? false : z;
            androidx.compose.foundation.layout.a0 a0VarA = androidx.compose.foundation.layout.z.a(androidx.compose.foundation.layout.k.f3587c, androidx.compose.ui.b.f6890m, i0Var, 0);
            int iHashCode = Long.hashCode(i0Var.T);
            androidx.compose.runtime.internal.k kVarM = i0Var.m();
            androidx.compose.ui.q qVarD = androidx.compose.ui.j.d(i0Var, qVar);
            androidx.compose.ui.node.g.N0.getClass();
            Function0 function0 = androidx.compose.ui.node.f.b;
            i0Var.n0();
            if (i0Var.S) {
                i0Var.l(function0);
            } else {
                i0Var.w0();
            }
            androidx.compose.runtime.j.r(i0Var, a0VarA, androidx.compose.ui.node.f.f7797g);
            androidx.compose.runtime.j.r(i0Var, kVarM, androidx.compose.ui.node.f.f7796f);
            androidx.compose.runtime.j.r(i0Var, Integer.valueOf(iHashCode), androidx.compose.ui.node.f.f7800j);
            androidx.compose.runtime.j.q(i0Var, androidx.compose.ui.node.f.f7801k);
            androidx.compose.runtime.j.r(i0Var, qVarD, androidx.compose.ui.node.f.f7794d);
            h("view_item1", "view_item2", i0Var, 54);
            float fJ = kotlin.jvm.internal.m.j(i0Var, in.swiggy.android.commonsui.ui.g.dimen_32dp);
            androidx.compose.ui.n nVar = androidx.compose.ui.n.b;
            androidx.compose.foundation.layout.n1.a(i0Var, n2.g(nVar, fJ));
            h("view_item3", "view_item4", i0Var, 54);
            if (z3) {
                i0Var.j0(-500256504);
                androidx.compose.foundation.layout.n1.a(i0Var, n2.g(nVar, kotlin.jvm.internal.m.j(i0Var, in.swiggy.android.commonsui.ui.g.dimen_32dp)));
                h("view_item5", "view_item6", i0Var, 54);
                androidx.compose.foundation.layout.n1.a(i0Var, n2.g(nVar, kotlin.jvm.internal.m.j(i0Var, in.swiggy.android.commonsui.ui.g.dimen_32dp)));
                h("view_item7", "view_item8", i0Var, 54);
            } else {
                i0Var.j0(-514991021);
            }
            i0Var.s(false);
            i0Var.s(true);
            z2 = z3;
        } else {
            i0Var.c0();
            z2 = z;
        }
        androidx.compose.runtime.y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new androidx.activity.compose.j(qVar, z2, i2, i3, 1);
        }
    }

    public static final void g(androidx.compose.ui.q qVar, androidx.compose.runtime.m mVar, int i2) {
        androidx.compose.runtime.i0 i0Var = (androidx.compose.runtime.i0) mVar;
        i0Var.l0(1825866462);
        int i3 = (i0Var.g(qVar) ? 4 : 2) | i2;
        int i4 = 1;
        if (i0Var.Z(i3 & 1, (i3 & 3) != 2)) {
            androidx.compose.ui.q qVarM = androidx.compose.foundation.layout.k.m(kotlin.jvm.internal.m.j(i0Var, in.swiggy.android.commonsui.ui.g.dimen_4dp), in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 2, qVar);
            androidx.compose.foundation.layout.a0 a0VarA = androidx.compose.foundation.layout.z.a(androidx.compose.foundation.layout.k.f3587c, androidx.compose.ui.b.f6890m, i0Var, 0);
            int iHashCode = Long.hashCode(i0Var.T);
            androidx.compose.runtime.internal.k kVarM = i0Var.m();
            androidx.compose.ui.q qVarD = androidx.compose.ui.j.d(i0Var, qVarM);
            androidx.compose.ui.node.g.N0.getClass();
            Function0 function0 = androidx.compose.ui.node.f.b;
            i0Var.n0();
            if (i0Var.S) {
                i0Var.l(function0);
            } else {
                i0Var.w0();
            }
            androidx.compose.runtime.j.r(i0Var, a0VarA, androidx.compose.ui.node.f.f7797g);
            androidx.compose.runtime.j.r(i0Var, kVarM, androidx.compose.ui.node.f.f7796f);
            androidx.compose.runtime.j.r(i0Var, Integer.valueOf(iHashCode), androidx.compose.ui.node.f.f7800j);
            androidx.compose.runtime.j.q(i0Var, androidx.compose.ui.node.f.f7801k);
            androidx.compose.runtime.j.r(i0Var, qVarD, androidx.compose.ui.node.f.f7794d);
            i0Var.j0(468356887);
            in.swiggy.android.dls.compose.theme.w wVar = (in.swiggy.android.dls.compose.theme.w) i0Var.k(in.swiggy.android.dls.compose.theme.i0.b);
            i0Var.s(false);
            long jR0 = wVar.r0();
            float fJ = kotlin.jvm.internal.m.j(i0Var, in.swiggy.android.commonsui.ui.g.dimen_12dp);
            androidx.compose.ui.n nVar = androidx.compose.ui.n.b;
            in.swiggy.android.commons.utils.c.m(fJ, 0, jR0, i0Var, in.swiggy.android.widget.compose.kit.e.j(n2.g(n2.e(nVar, 1.0f), kotlin.jvm.internal.m.j(i0Var, in.swiggy.android.commonsui.ui.g.dimen_192dp)), "view15"));
            androidx.compose.foundation.layout.n1.a(i0Var, n2.g(nVar, kotlin.jvm.internal.m.j(i0Var, in.swiggy.android.commonsui.ui.g.dimen_12dp)));
            in.swiggy.android.commons.utils.c.m(fJ, 0, jR0, i0Var, in.swiggy.android.widget.compose.kit.e.j(n2.p(nVar, kotlin.jvm.internal.m.j(i0Var, in.swiggy.android.commonsui.ui.g.dimen_54dp), kotlin.jvm.internal.m.j(i0Var, in.swiggy.android.commonsui.ui.g.dimen_9dp)), "view16"));
            androidx.compose.foundation.layout.n1.a(i0Var, n2.g(nVar, kotlin.jvm.internal.m.j(i0Var, in.swiggy.android.commonsui.ui.g.dimen_8dp)));
            in.swiggy.android.commons.utils.c.m(fJ, 0, jR0, i0Var, in.swiggy.android.widget.compose.kit.e.j(n2.g(n2.e(nVar, 1.0f), kotlin.jvm.internal.m.j(i0Var, in.swiggy.android.commonsui.ui.g.dimen_12dp)), "view19"));
            androidx.compose.foundation.layout.n1.a(i0Var, n2.g(nVar, kotlin.jvm.internal.m.j(i0Var, in.swiggy.android.commonsui.ui.g.dimen_8dp)));
            in.swiggy.android.commons.utils.c.m(fJ, 0, jR0, i0Var, in.swiggy.android.widget.compose.kit.e.j(n2.g(n2.e(nVar, 1.0f), kotlin.jvm.internal.m.j(i0Var, in.swiggy.android.commonsui.ui.g.dimen_12dp)), "view20"));
            androidx.compose.foundation.layout.n1.a(i0Var, n2.g(nVar, kotlin.jvm.internal.m.j(i0Var, in.swiggy.android.commonsui.ui.g.dimen_8dp)));
            in.swiggy.android.commons.utils.c.m(fJ, 0, jR0, i0Var, in.swiggy.android.widget.compose.kit.e.j(n2.g(n2.e(nVar, 1.0f), kotlin.jvm.internal.m.j(i0Var, in.swiggy.android.commonsui.ui.g.dimen_12dp)), "view21"));
            androidx.compose.foundation.layout.n1.a(i0Var, n2.g(nVar, kotlin.jvm.internal.m.j(i0Var, in.swiggy.android.commonsui.ui.g.dimen_10dp)));
            in.swiggy.android.commons.utils.c.m(fJ, 0, jR0, i0Var, in.swiggy.android.widget.compose.kit.e.j(n2.p(nVar, kotlin.jvm.internal.m.j(i0Var, in.swiggy.android.commonsui.ui.g.dimen_54dp), kotlin.jvm.internal.m.j(i0Var, in.swiggy.android.commonsui.ui.g.dimen_9dp)), "view22"));
            i0Var.s(true);
        } else {
            i0Var.c0();
        }
        androidx.compose.runtime.y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new b(qVar, i2, i4);
        }
    }

    public static final void h(String str, String str2, androidx.compose.runtime.m mVar, int i2) {
        androidx.compose.runtime.i0 i0Var = (androidx.compose.runtime.i0) mVar;
        i0Var.l0(-1856043518);
        int i3 = 0;
        if (i0Var.Z(i2 & 1, (i2 & 19) != 18)) {
            androidx.compose.ui.n nVar = androidx.compose.ui.n.b;
            androidx.compose.ui.q qVarE = n2.e(nVar, 1.0f);
            androidx.compose.foundation.layout.i2 i2VarA = androidx.compose.foundation.layout.g2.a(androidx.compose.foundation.layout.k.f3586a, androidx.compose.ui.b.f6887j, i0Var, 0);
            int iHashCode = Long.hashCode(i0Var.T);
            androidx.compose.runtime.internal.k kVarM = i0Var.m();
            androidx.compose.ui.q qVarD = androidx.compose.ui.j.d(i0Var, qVarE);
            androidx.compose.ui.node.g.N0.getClass();
            Function0 function0 = androidx.compose.ui.node.f.b;
            i0Var.n0();
            if (i0Var.S) {
                i0Var.l(function0);
            } else {
                i0Var.w0();
            }
            androidx.compose.runtime.j.r(i0Var, i2VarA, androidx.compose.ui.node.f.f7797g);
            androidx.compose.runtime.j.r(i0Var, kVarM, androidx.compose.ui.node.f.f7796f);
            androidx.compose.runtime.j.r(i0Var, Integer.valueOf(iHashCode), androidx.compose.ui.node.f.f7800j);
            androidx.compose.runtime.j.q(i0Var, androidx.compose.ui.node.f.f7801k);
            androidx.compose.runtime.j.r(i0Var, qVarD, androidx.compose.ui.node.f.f7794d);
            g(in.swiggy.android.widget.compose.kit.e.j(androidx.compose.foundation.layout.k.o(androidx.compose.foundation.layout.j2.a(nVar, 1.0f), kotlin.jvm.internal.m.j(i0Var, in.swiggy.android.commonsui.ui.g.dimen_8dp), in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 14), str), i0Var, 0);
            g(in.swiggy.android.widget.compose.kit.e.j(androidx.compose.foundation.layout.k.o(androidx.compose.foundation.layout.j2.a(nVar, 1.0f), in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, kotlin.jvm.internal.m.j(i0Var, in.swiggy.android.commonsui.ui.g.dimen_8dp), in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 11), str2), i0Var, 0);
            i0Var.s(true);
        } else {
            i0Var.c0();
        }
        androidx.compose.runtime.y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new c(str, str2, i2, i3);
        }
    }

    public static final void i(boolean z, boolean z2, y2 y2Var, androidx.compose.ui.q qVar, androidx.compose.runtime.m mVar, int i2) {
        int i3;
        float fJ;
        androidx.compose.runtime.i0 i0Var = (androidx.compose.runtime.i0) mVar;
        i0Var.l0(1910034096);
        if ((i2 & 6) == 0) {
            i3 = (i0Var.h(z) ? 4 : 2) | i2;
        } else {
            i3 = i2;
        }
        if ((i2 & 48) == 0) {
            i3 |= i0Var.h(z2) ? 32 : 16;
        }
        if ((i2 & 384) == 0) {
            i3 |= i0Var.g(y2Var) ? 256 : 128;
        }
        if ((i2 & 3072) == 0) {
            i3 |= i0Var.g(qVar) ? Barcode.FORMAT_PDF417 : 1024;
        }
        int i4 = i3;
        if (i0Var.Z(i4 & 1, (i4 & 1171) != 1170)) {
            i0Var.j0(468356887);
            in.swiggy.android.dls.compose.theme.w wVar = (in.swiggy.android.dls.compose.theme.w) i0Var.k(in.swiggy.android.dls.compose.theme.i0.b);
            i0Var.s(false);
            long jQ1 = wVar.Q1();
            androidx.compose.ui.q qVarJ = in.swiggy.android.widget.compose.kit.e.j(androidx.compose.ui.draw.n.b(androidx.compose.foundation.p.d(qVar.then(n2.f3607c), jQ1, androidx.compose.ui.graphics.i0.b)), "shimmer_container");
            androidx.compose.foundation.layout.a0 a0VarA = androidx.compose.foundation.layout.z.a(androidx.compose.foundation.layout.k.f3587c, androidx.compose.ui.b.f6890m, i0Var, 0);
            int iHashCode = Long.hashCode(i0Var.T);
            androidx.compose.runtime.internal.k kVarM = i0Var.m();
            androidx.compose.ui.q qVarD = androidx.compose.ui.j.d(i0Var, qVarJ);
            androidx.compose.ui.node.g.N0.getClass();
            Function0 function0 = androidx.compose.ui.node.f.b;
            i0Var.n0();
            if (i0Var.S) {
                i0Var.l(function0);
            } else {
                i0Var.w0();
            }
            androidx.compose.runtime.j.r(i0Var, a0VarA, androidx.compose.ui.node.f.f7797g);
            androidx.compose.runtime.j.r(i0Var, kVarM, androidx.compose.ui.node.f.f7796f);
            androidx.compose.runtime.j.r(i0Var, Integer.valueOf(iHashCode), androidx.compose.ui.node.f.f7800j);
            androidx.compose.runtime.j.q(i0Var, androidx.compose.ui.node.f.f7801k);
            androidx.compose.runtime.j.r(i0Var, qVarD, androidx.compose.ui.node.f.f7794d);
            if (z) {
                i0Var.j0(-1223930511);
                a(z2, y2Var, jQ1, i0Var, (i4 >> 3) & 126);
            } else {
                i0Var.j0(-1229709624);
            }
            i0Var.s(false);
            androidx.compose.ui.q qVarJ2 = androidx.compose.ui.n.b;
            if (z2) {
                i0Var.j0(-1229709624);
            } else {
                i0Var.j0(-1223680341);
                androidx.compose.foundation.layout.n1.a(i0Var, n2.g(qVarJ2, kotlin.jvm.internal.m.j(i0Var, in.swiggy.android.dls.h.spacing_6)));
                androidx.compose.foundation.layout.r.a(in.swiggy.android.widget.compose.kit.e.j(n2.g(n2.e(qVarJ2, 1.0f), kotlin.jvm.internal.m.j(i0Var, in.swiggy.android.commonsui.ui.g.dimen_1dp)), "view2"), i0Var, 0);
            }
            i0Var.s(false);
            androidx.compose.ui.q qVarE = n2.e(qVarJ2, 1.0f);
            if (z2) {
                i0Var.j0(-1223167446);
                fJ = kotlin.jvm.internal.m.j(i0Var, in.swiggy.android.commonsui.ui.g.dimen_20dp);
                i0Var.s(false);
            } else {
                i0Var.j0(-1223068277);
                fJ = kotlin.jvm.internal.m.j(i0Var, in.swiggy.android.commonsui.ui.g.dimen_8dp);
                i0Var.s(false);
            }
            androidx.compose.ui.q qVarO = androidx.compose.foundation.layout.k.o(qVarE, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, fJ, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 13);
            if (!z2) {
                qVarJ2 = in.swiggy.android.widget.compose.kit.e.j(qVarJ2, "items_shimmer");
            }
            f(0, 2, i0Var, in.swiggy.android.commons.utils.c.v(qVarO.then(qVarJ2), 1.0f, 0.5f, y2Var, jQ1, new androidx.compose.ui.unit.g(kotlin.jvm.internal.m.j(i0Var, in.swiggy.android.commonsui.ui.g.dimen_200dp)), i0Var, ((i4 << 3) & 7168) | 432, 0), false);
            i0Var.s(true);
        } else {
            i0Var.c0();
        }
        androidx.compose.runtime.y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new in.swiggy.address.searchLocation.ui.header.a(z, z2, y2Var, qVar, i2);
        }
    }

    public static final void j(boolean z, boolean z2, androidx.compose.ui.q qVar, androidx.compose.runtime.m mVar, int i2) {
        androidx.compose.runtime.i0 i0Var = (androidx.compose.runtime.i0) mVar;
        i0Var.l0(-2125820131);
        int i3 = (i0Var.h(z) ? 4 : 2) | i2 | (i0Var.h(z2) ? 32 : 16) | 3072;
        if (i0Var.Z(i3 & 1, (i3 & 1171) != 1170)) {
            i(z, z2, in.swiggy.android.commons.utils.c.U(i0Var, 6), qVar, i0Var, (i3 & 126) | 3072);
        } else {
            i0Var.c0();
        }
        androidx.compose.runtime.y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new v6(i2, 2, qVar, z, z2);
        }
    }

    /* JADX WARN: Code duplicated, block: B:9:0x0023  */
    public static final MapBuilder k(String str, String str2, String str3) {
        str.getClass();
        MapBuilder mapBuilder = new MapBuilder();
        mapBuilder.put("bl", "IM");
        mapBuilder.put("collection_id", str);
        String str4 = "-";
        if (str2 == null) {
            str2 = "-";
        } else {
            if (StringsKt.T(str2)) {
                str2 = null;
            }
            if (str2 == null) {
                str2 = "-";
            }
        }
        mapBuilder.put("storeId", str2);
        if (str3 != null) {
            if (StringsKt.T(str3)) {
                str3 = null;
            }
            if (str3 != null) {
                str4 = str3;
            }
        }
        mapBuilder.put("requestId", str4);
        return mapBuilder.b();
    }
}
