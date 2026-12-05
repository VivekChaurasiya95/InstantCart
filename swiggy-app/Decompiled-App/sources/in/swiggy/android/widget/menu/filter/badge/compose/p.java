package in.swiggy.android.widget.menu.filter.badge.compose;

import androidx.compose.animation.core.l1;
import androidx.compose.animation.core.n1;
import androidx.compose.animation.core.q1;
import androidx.compose.animation.core.u1;
import androidx.compose.animation.core.v1;
import androidx.compose.animation.core.w1;
import androidx.compose.animation.core.x1;
import androidx.compose.foundation.layout.g2;
import androidx.compose.foundation.layout.i2;
import androidx.compose.foundation.layout.n2;
import androidx.compose.foundation.layout.r1;
import androidx.compose.material.b2;
import androidx.compose.runtime.d0;
import androidx.compose.runtime.i0;
import androidx.compose.runtime.w0;
import androidx.compose.runtime.w2;
import androidx.compose.runtime.y1;
import androidx.compose.runtime.y2;
import androidx.compose.runtime.z2;
import androidx.compose.ui.graphics.a0;
import androidx.compose.ui.graphics.u0;
import androidx.compose.ui.layout.c0;
import androidx.compose.ui.layout.j1;
import androidx.compose.ui.layout.z0;
import com.facebook.internal.x;
import com.google.mlkit.vision.barcode.common.Barcode;
import com.newrelic.agent.android.util.Streams;
import in.swiggy.android.compose.screen.host.q4;
import in.swiggy.android.composer.feature.referral.ui.f0;
import in.swiggy.android.dls.compose.tooltip.ArrowDirection;
import in.swiggy.android.dls.compose.tooltip.ArrowPosition;
import in.swiggy.android.dls.filterchip.FilterUiSize;
import in.swiggy.android.dls.icon.IconColor;
import in.swiggy.android.dls.textview.TextColor;
import in.swiggy.android.dls.textview.TextStyleV2;
import in.swiggy.android.tejas.commons.oldapi.models.menu.MenuItem;
import in.swiggy.android.widget.grid.dish.first.compose.j0;
import in.swiggy.android.widget.grid.dish.first.compose.t0;
import in.swiggy.android.widget.menu.filter.badge.compose.kit.MenuFilterChipKind;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes8.dex */
public abstract class p {
    /* JADX WARN: Code duplicated, block: B:44:0x00e1  */
    /* JADX WARN: Code duplicated, block: B:45:0x00e3  */
    /* JADX WARN: Code duplicated, block: B:49:0x00f1  */
    /* JADX WARN: Code duplicated, block: B:52:0x012e  */
    /* JADX WARN: Code duplicated, block: B:53:0x0132  */
    public static final void a(in.swiggy.android.widget.menu.filter.badge.compose.kit.l lVar, Function0 function0, float f2, long j2, androidx.compose.runtime.m mVar, int i2) {
        w0 w0Var;
        int i3;
        boolean z;
        boolean zG;
        Object objU;
        Function0 function1;
        i0 i0Var = (i0) mVar;
        i0Var.l0(1016983276);
        int i4 = i2 | (i0Var.g(lVar) ? 4 : 2) | (i0Var.i(function0) ? 32 : 16) | (i0Var.d(f2) ? 256 : 128) | (i0Var.f(j2) ? Barcode.FORMAT_PDF417 : 1024);
        if (i0Var.Z(i4 & 1, (i4 & 1171) != 1170)) {
            androidx.compose.foundation.shape.f fVarB = androidx.compose.foundation.shape.g.b(8.0f);
            Object objU2 = i0Var.U();
            w0 w0Var2 = androidx.compose.runtime.l.f6605a;
            if (objU2 == w0Var2) {
                objU2 = androidx.camera.camera2.internal.l.e(i0Var);
            }
            androidx.compose.foundation.interaction.l lVar2 = (androidx.compose.foundation.interaction.l) objU2;
            String strA = in.swiggy.android.widget.instamart.grid.di.a.A(i0Var, lVar.f75271d ? w.menu_filter_selected_state : w.menu_filter_not_selected_state);
            androidx.compose.ui.q qVarG = n2.g(androidx.compose.ui.n.b, 32.0f);
            i0Var.j0(468356887);
            z2 z2Var = in.swiggy.android.dls.compose.theme.i0.b;
            in.swiggy.android.dls.compose.theme.w wVar = (in.swiggy.android.dls.compose.theme.w) i0Var.k(z2Var);
            i0Var.s(false);
            androidx.compose.ui.q qVarD = androidx.compose.foundation.p.d(qVarG, wVar.Q1(), fVarB);
            i0Var.j0(468356887);
            in.swiggy.android.dls.compose.theme.w wVar2 = (in.swiggy.android.dls.compose.theme.w) i0Var.k(z2Var);
            i0Var.s(false);
            androidx.compose.ui.q qVarF = androidx.compose.foundation.p.f(qVarD, 1.0f, wVar2.m1(), fVarB);
            boolean z2 = lVar.f75271d;
            androidx.compose.ui.semantics.k kVar = new androidx.compose.ui.semantics.k(2);
            boolean z3 = (i4 & 112) == 32;
            Object objU3 = i0Var.U();
            if (z3) {
                w0Var = w0Var2;
            } else {
                w0Var = w0Var2;
                if (objU3 == w0Var) {
                }
                androidx.compose.ui.q qVarA = androidx.compose.foundation.selection.g.a(qVarF, z2, lVar2, kVar, (Function1) objU3);
                i3 = i4 & 14;
                if (i3 == 4) {
                    z = true;
                } else {
                    z = false;
                }
                zG = z | i0Var.g(strA);
                objU = i0Var.U();
                if (zG || objU == w0Var) {
                    objU = new d(lVar, strA, 0);
                    i0Var.t0(objU);
                }
                androidx.compose.ui.q qVarM = androidx.compose.foundation.layout.k.m(12.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 2, androidx.compose.ui.semantics.r.b(qVarA, true, (Function1) objU));
                i2 i2VarA = g2.a(androidx.compose.foundation.layout.k.f3586a, androidx.compose.ui.b.f6888k, i0Var, 48);
                int iHashCode = Long.hashCode(i0Var.T);
                androidx.compose.runtime.internal.k kVarM = i0Var.m();
                androidx.compose.ui.q qVarD2 = androidx.compose.ui.j.d(i0Var, qVarM);
                androidx.compose.ui.node.g.N0.getClass();
                function1 = androidx.compose.ui.node.f.b;
                i0Var.n0();
                if (i0Var.S) {
                    i0Var.l(function1);
                } else {
                    i0Var.w0();
                }
                androidx.compose.runtime.j.r(i0Var, i2VarA, androidx.compose.ui.node.f.f7797g);
                androidx.compose.runtime.j.r(i0Var, kVarM, androidx.compose.ui.node.f.f7796f);
                androidx.compose.runtime.j.r(i0Var, Integer.valueOf(iHashCode), androidx.compose.ui.node.f.f7800j);
                androidx.compose.runtime.j.q(i0Var, androidx.compose.ui.node.f.f7801k);
                androidx.compose.runtime.j.r(i0Var, qVarD2, androidx.compose.ui.node.f.f7794d);
                int i5 = i4 >> 3;
                c(lVar, f2, j2, i0Var, (i5 & 896) | (i5 & 112) | i3);
                i0Var.s(true);
            }
            objU3 = new b2(25, function0);
            i0Var.t0(objU3);
            androidx.compose.ui.q qVarA2 = androidx.compose.foundation.selection.g.a(qVarF, z2, lVar2, kVar, (Function1) objU3);
            i3 = i4 & 14;
            if (i3 == 4) {
                z = true;
            } else {
                z = false;
            }
            zG = z | i0Var.g(strA);
            objU = i0Var.U();
            if (zG) {
                objU = new d(lVar, strA, 0);
                i0Var.t0(objU);
            } else {
                objU = new d(lVar, strA, 0);
                i0Var.t0(objU);
            }
            androidx.compose.ui.q qVarM2 = androidx.compose.foundation.layout.k.m(12.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 2, androidx.compose.ui.semantics.r.b(qVarA2, true, (Function1) objU));
            i2 i2VarA2 = g2.a(androidx.compose.foundation.layout.k.f3586a, androidx.compose.ui.b.f6888k, i0Var, 48);
            int iHashCode2 = Long.hashCode(i0Var.T);
            androidx.compose.runtime.internal.k kVarM2 = i0Var.m();
            androidx.compose.ui.q qVarD3 = androidx.compose.ui.j.d(i0Var, qVarM2);
            androidx.compose.ui.node.g.N0.getClass();
            function1 = androidx.compose.ui.node.f.b;
            i0Var.n0();
            if (i0Var.S) {
                i0Var.l(function1);
            } else {
                i0Var.w0();
            }
            androidx.compose.runtime.j.r(i0Var, i2VarA2, androidx.compose.ui.node.f.f7797g);
            androidx.compose.runtime.j.r(i0Var, kVarM2, androidx.compose.ui.node.f.f7796f);
            androidx.compose.runtime.j.r(i0Var, Integer.valueOf(iHashCode2), androidx.compose.ui.node.f.f7800j);
            androidx.compose.runtime.j.q(i0Var, androidx.compose.ui.node.f.f7801k);
            androidx.compose.runtime.j.r(i0Var, qVarD3, androidx.compose.ui.node.f.f7794d);
            int i6 = i4 >> 3;
            c(lVar, f2, j2, i0Var, (i6 & 896) | (i6 & 112) | i3);
            i0Var.s(true);
        } else {
            i0Var.c0();
        }
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new in.swiggy.android.header_widget.ui.j(lVar, function0, f2, j2, i2);
        }
    }

    public static final void b(in.swiggy.android.widget.menu.filter.badge.compose.kit.l lVar, Function1 function1, Function1 function2, androidx.compose.runtime.m mVar, int i2) {
        Object objH;
        long jK;
        Object objH2;
        long jK2;
        long jK3;
        Function1 function3 = function1;
        i0 i0Var = (i0) mVar;
        i0Var.l0(-214267284);
        int i3 = (i0Var.g(lVar) ? 4 : 2) | i2;
        if ((i2 & 48) == 0) {
            i3 |= i0Var.i(function3) ? 32 : 16;
        }
        if ((i2 & 384) == 0) {
            i3 |= i0Var.i(function2) ? 256 : 128;
        }
        int i4 = i3;
        if (i0Var.Z(i4 & 1, (i4 & 147) != 146)) {
            boolean z = lVar.f75274g == MenuFilterChipKind.VEG;
            q1 q1VarJ = u1.j(Boolean.valueOf(lVar.f75271d), "dietary_toggle_selection", i0Var, 48, 0);
            v1 v1Var = q1VarJ.f2630a;
            x1 x1Var = androidx.compose.animation.core.c.f2490k;
            boolean zG = q1VarJ.g();
            w0 w0Var = androidx.compose.runtime.l.f6605a;
            if (zG) {
                i0Var.j0(1666827533);
                i0Var.s(false);
                objH = v1Var.h();
            } else {
                i0Var.j0(1666573488);
                boolean zG2 = i0Var.g(q1VarJ);
                objH = i0Var.U();
                if (zG2 || objH == w0Var) {
                    androidx.compose.runtime.snapshots.f fVarD = androidx.compose.runtime.snapshots.q.d();
                    Function1 function1E = fVarD != null ? fVarD.e() : null;
                    androidx.compose.runtime.snapshots.f fVarG = androidx.compose.runtime.snapshots.q.g(fVarD);
                    try {
                        Object objH3 = v1Var.h();
                        androidx.compose.runtime.snapshots.q.j(fVarD, fVarG, function1E);
                        i0Var.t0(objH3);
                        objH = objH3;
                    } catch (Throwable th) {
                        androidx.compose.runtime.snapshots.q.j(fVarD, fVarG, function1E);
                        throw th;
                    }
                }
                i0Var.s(false);
            }
            boolean zBooleanValue = ((Boolean) objH).booleanValue();
            i0Var.j0(322677842);
            float f2 = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
            float f3 = zBooleanValue ? 24.0f : 0.0f;
            i0Var.s(false);
            androidx.compose.ui.unit.g gVar = new androidx.compose.ui.unit.g(f3);
            boolean zG3 = i0Var.g(q1VarJ);
            Object objU = i0Var.U();
            if (zG3 || objU == w0Var) {
                objU = androidx.compose.runtime.t.h(new androidx.compose.animation.w(q1VarJ, 24));
                i0Var.t0(objU);
            }
            boolean zBooleanValue2 = ((Boolean) ((y2) objU).getValue()).booleanValue();
            i0Var.j0(322677842);
            if (zBooleanValue2) {
                f2 = 24.0f;
            }
            i0Var.s(false);
            androidx.compose.ui.unit.g gVar2 = new androidx.compose.ui.unit.g(f2);
            boolean zG4 = i0Var.g(q1VarJ);
            Object objU2 = i0Var.U();
            if (zG4 || objU2 == w0Var) {
                objU2 = androidx.compose.runtime.t.h(new androidx.compose.animation.w(q1VarJ, 25));
                i0Var.t0(objU2);
            }
            ((l1) ((y2) objU2).getValue()).getClass();
            i0Var.j0(437478527);
            w1 w1VarI = androidx.compose.animation.core.c.i(200, 0, null, 6);
            i0Var.s(false);
            n1 n1VarG = u1.g(q1VarJ, gVar, gVar2, w1VarI, x1Var, i0Var, 196608);
            boolean zBooleanValue3 = ((Boolean) ((w2) q1VarJ.f2632d).getValue()).booleanValue();
            i0Var.j0(-1766373776);
            if (zBooleanValue3 && z) {
                i0Var.j0(-973114088);
                i0Var.j0(468356887);
                in.swiggy.android.dls.compose.theme.w wVar = (in.swiggy.android.dls.compose.theme.w) i0Var.k(in.swiggy.android.dls.compose.theme.i0.b);
                i0Var.s(false);
                jK = wVar.k();
                i0Var.s(false);
            } else if (zBooleanValue3) {
                i0Var.j0(-973112967);
                i0Var.s(false);
                jK = in.swiggy.android.dls.compose.theme.a.T;
            } else {
                i0Var.j0(-973112009);
                i0Var.s(false);
                jK = in.swiggy.android.dls.compose.theme.a.f0;
            }
            i0Var.s(false);
            androidx.compose.ui.graphics.colorspace.b bVarG = a0.g(jK);
            boolean zG5 = i0Var.g(bVarG);
            Object objU3 = i0Var.U();
            if (zG5 || objU3 == w0Var) {
                int i5 = a0.f7016l;
                objU3 = (x1) androidx.compose.animation.u.a().invoke(bVarG);
                i0Var.t0(objU3);
            }
            x1 x1Var2 = (x1) objU3;
            if (q1VarJ.g()) {
                i0Var.j0(1666827533);
                i0Var.s(false);
                objH2 = v1Var.h();
            } else {
                i0Var.j0(1666573488);
                boolean zG6 = i0Var.g(q1VarJ);
                objH2 = i0Var.U();
                if (zG6 || objH2 == w0Var) {
                    androidx.compose.runtime.snapshots.f fVarD2 = androidx.compose.runtime.snapshots.q.d();
                    Function1 function1E2 = fVarD2 != null ? fVarD2.e() : null;
                    androidx.compose.runtime.snapshots.f fVarG2 = androidx.compose.runtime.snapshots.q.g(fVarD2);
                    try {
                        Object objH4 = v1Var.h();
                        androidx.compose.runtime.snapshots.q.j(fVarD2, fVarG2, function1E2);
                        i0Var.t0(objH4);
                        objH2 = objH4;
                    } catch (Throwable th2) {
                        androidx.compose.runtime.snapshots.q.j(fVarD2, fVarG2, function1E2);
                        throw th2;
                    }
                }
                i0Var.s(false);
            }
            boolean zBooleanValue4 = ((Boolean) objH2).booleanValue();
            i0Var.j0(-1766373776);
            if (zBooleanValue4 && z) {
                i0Var.j0(-973114088);
                i0Var.j0(468356887);
                in.swiggy.android.dls.compose.theme.w wVar2 = (in.swiggy.android.dls.compose.theme.w) i0Var.k(in.swiggy.android.dls.compose.theme.i0.b);
                i0Var.s(false);
                jK2 = wVar2.k();
                i0Var.s(false);
            } else if (zBooleanValue4) {
                i0Var.j0(-973112967);
                i0Var.s(false);
                jK2 = in.swiggy.android.dls.compose.theme.a.T;
            } else {
                i0Var.j0(-973112009);
                i0Var.s(false);
                jK2 = in.swiggy.android.dls.compose.theme.a.f0;
            }
            long j2 = jK2;
            i0Var.s(false);
            a0 a0Var = new a0(j2);
            boolean zG7 = i0Var.g(q1VarJ);
            Object objU4 = i0Var.U();
            if (zG7 || objU4 == w0Var) {
                objU4 = androidx.compose.runtime.t.h(new androidx.compose.animation.w(q1VarJ, 22));
                i0Var.t0(objU4);
            }
            boolean zBooleanValue5 = ((Boolean) ((y2) objU4).getValue()).booleanValue();
            i0Var.j0(-1766373776);
            if (zBooleanValue5 && z) {
                i0Var.j0(-973114088);
                i0Var.j0(468356887);
                in.swiggy.android.dls.compose.theme.w wVar3 = (in.swiggy.android.dls.compose.theme.w) i0Var.k(in.swiggy.android.dls.compose.theme.i0.b);
                i0Var.s(false);
                jK3 = wVar3.k();
                i0Var.s(false);
            } else if (zBooleanValue5) {
                i0Var.j0(-973112967);
                i0Var.s(false);
                jK3 = in.swiggy.android.dls.compose.theme.a.T;
            } else {
                i0Var.j0(-973112009);
                i0Var.s(false);
                jK3 = in.swiggy.android.dls.compose.theme.a.f0;
            }
            i0Var.s(false);
            a0 a0Var2 = new a0(jK3);
            boolean zG8 = i0Var.g(q1VarJ);
            Object objU5 = i0Var.U();
            if (zG8 || objU5 == w0Var) {
                objU5 = androidx.compose.runtime.t.h(new androidx.compose.animation.w(q1VarJ, 23));
                i0Var.t0(objU5);
            }
            ((l1) ((y2) objU5).getValue()).getClass();
            i0Var.j0(1505160412);
            w1 w1VarI2 = androidx.compose.animation.core.c.i(200, 0, null, 6);
            i0Var.s(false);
            n1 n1VarG2 = u1.g(q1VarJ, a0Var, a0Var2, w1VarI2, x1Var2, i0Var, 196608);
            if (z && ((Boolean) v1Var.h()).booleanValue()) {
                i0Var.j0(-914206901);
                boolean z2 = (i4 & 112) == 32;
                Object objU6 = i0Var.U();
                if (z2 || objU6 == w0Var) {
                    function3 = function1;
                    objU6 = new a(0, function3);
                    i0Var.t0(objU6);
                } else {
                    function3 = function1;
                }
                k(lVar, (Function0) objU6, function2, ((androidx.compose.ui.unit.g) n1VarG.getValue()).f8729a, ((a0) n1VarG2.getValue()).f7017a, i0Var, i4 & 910);
                i0Var.s(false);
            } else {
                function3 = function1;
                i0Var.j0(-913937263);
                int i6 = i4 & 14;
                boolean z3 = ((i4 & 112) == 32) | (i6 == 4);
                Object objU7 = i0Var.U();
                if (z3 || objU7 == w0Var) {
                    objU7 = new b(0, function3, lVar);
                    i0Var.t0(objU7);
                }
                a(lVar, (Function0) objU7, ((androidx.compose.ui.unit.g) n1VarG.getValue()).f8729a, ((a0) n1VarG2.getValue()).f7017a, i0Var, i6);
                i0Var = i0Var;
                i0Var.s(false);
            }
        } else {
            i0Var.c0();
        }
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new in.swiggy.android.widget.instamart.tooltip.compose.a(lVar, function3, function2, i2, 8);
        }
    }

    public static final void c(in.swiggy.android.widget.menu.filter.badge.compose.kit.l lVar, float f2, long j2, androidx.compose.runtime.m mVar, int i2) {
        i0 i0Var = (i0) mVar;
        i0Var.l0(-1972942957);
        int i3 = (i0Var.g(lVar) ? 4 : 2) | i2;
        if ((i2 & 48) == 0) {
            i3 |= i0Var.d(f2) ? 32 : 16;
        }
        if ((i2 & 384) == 0) {
            i3 |= i0Var.f(j2) ? 256 : 128;
        }
        if (i0Var.Z(i3 & 1, (i3 & 147) != 146)) {
            boolean z = lVar.f75274g == MenuFilterChipKind.VEG;
            androidx.compose.ui.n nVar = androidx.compose.ui.n.b;
            androidx.compose.ui.q qVarP = n2.p(nVar, 48.0f, 24.0f);
            z0 z0VarD = androidx.compose.foundation.layout.r.d(androidx.compose.ui.b.f6882e, false);
            int iHashCode = Long.hashCode(i0Var.T);
            androidx.compose.runtime.internal.k kVarM = i0Var.m();
            androidx.compose.ui.q qVarD = androidx.compose.ui.j.d(i0Var, qVarP);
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
            int i4 = i3;
            androidx.compose.ui.q qVarP2 = n2.p(nVar, 40.0f, 16.0f);
            androidx.compose.ui.g gVar = androidx.compose.ui.b.f6881d;
            z0 z0VarD2 = androidx.compose.foundation.layout.r.d(gVar, false);
            int iHashCode2 = Long.hashCode(i0Var.T);
            androidx.compose.runtime.internal.k kVarM2 = i0Var.m();
            androidx.compose.ui.q qVarD2 = androidx.compose.ui.j.d(i0Var, qVarP2);
            i0Var.n0();
            boolean z2 = z;
            if (i0Var.S) {
                i0Var.l(function0);
            } else {
                i0Var.w0();
            }
            androidx.compose.runtime.j.r(i0Var, z0VarD2, function2);
            androidx.compose.runtime.j.r(i0Var, kVarM2, function3);
            androidx.activity.a.u(iHashCode2, i0Var, function4, i0Var, function1);
            androidx.compose.runtime.j.r(i0Var, qVarD2, function5);
            androidx.compose.ui.q qVarA = androidx.compose.ui.draw.n.a(n2.g(n2.e(nVar, 1.0f), 10.0f), androidx.compose.foundation.shape.g.b(8.0f));
            u0 u0Var = androidx.compose.ui.graphics.i0.b;
            androidx.compose.foundation.layout.r.a(androidx.compose.foundation.p.d(qVarA, j2, u0Var), i0Var, 0);
            androidx.compose.ui.graphics.painter.c cVarA0 = com.google.android.play.core.appupdate.b.A0(z2 ? in.swiggy.android.dls.i.dls_ic_veg_16dp : in.swiggy.android.dls.i.dls_ic_non_veg_16dp, i0Var, 0);
            androidx.compose.ui.q qVarA2 = androidx.compose.foundation.layout.w.f3660a.a(nVar, gVar);
            boolean z3 = (i4 & 112) == 32;
            Object objU = i0Var.U();
            if (z3 || objU == androidx.compose.runtime.l.f6605a) {
                objU = new com.swiggy.android.dw.renderer.compose.view.u(f2, 11);
                i0Var.t0(objU);
            }
            androidx.compose.ui.q qVarO = n2.o(androidx.compose.foundation.layout.n1.f(qVarA2, (Function1) objU), 16.0f);
            i0Var.j0(468356887);
            in.swiggy.android.dls.compose.theme.w wVar = (in.swiggy.android.dls.compose.theme.w) i0Var.k(in.swiggy.android.dls.compose.theme.i0.b);
            i0Var.s(false);
            androidx.compose.foundation.p.a(cVarA0, null, androidx.compose.foundation.p.d(qVarO, wVar.Q1(), u0Var), null, null, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, null, i0Var, 56, 120);
            i0Var.s(true);
            i0Var.s(true);
        } else {
            i0Var.c0();
        }
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new q4(lVar, f2, j2, i2, 3);
        }
    }

    /* JADX WARN: Failed to calculate best type for var: r10v1 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r10v1 ??, new type: androidx.compose.runtime.i0
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.calculateFromBounds(FixTypesVisitor.java:159)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.setBestType(FixTypesVisitor.java:136)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.deduceType(FixTypesVisitor.java:241)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryDeduceTypes(FixTypesVisitor.java:224)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
    Caused by: java.lang.NullPointerException
     */
    /* JADX WARN: Failed to calculate best type for var: r5v1 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r5v1 ??, new type: androidx.compose.runtime.i0
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.calculateFromBounds(FixTypesVisitor.java:159)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.setBestType(FixTypesVisitor.java:136)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.deduceType(FixTypesVisitor.java:241)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryDeduceTypes(FixTypesVisitor.java:224)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
    Caused by: java.lang.NullPointerException
     */
    /* JADX WARN: Failed to calculate best type for var: r5v16 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r5v16 ??, new type: androidx.compose.runtime.i0
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$2(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1511)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException
     */
    /* JADX WARN: Failed to calculate best type for var: r5v2 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r5v2 ??, new type: androidx.compose.runtime.i0
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.calculateFromBounds(FixTypesVisitor.java:159)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.setBestType(FixTypesVisitor.java:136)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.deduceType(FixTypesVisitor.java:241)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryDeduceTypes(FixTypesVisitor.java:224)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
    Caused by: java.lang.NullPointerException
     */
    /* JADX WARN: Failed to calculate best type for var: r6v19 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r6v19 ??, new type: java.lang.String
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$2(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1511)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException
     */
    /* JADX WARN: Failed to calculate best type for var: r6v20 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r6v20 ??, new type: java.lang.String
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$2(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1511)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException
     */
    /* JADX WARN: Failed to calculate best type for var: r6v22 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r6v22 ??, new type: java.lang.String
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$2(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1511)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException
     */
    /* JADX WARN: Failed to calculate best type for var: r6v23 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r6v23 ??, new type: java.lang.String
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$2(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1511)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException
     */
    /* JADX WARN: Failed to calculate best type for var: r6v25 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r6v25 ??, new type: java.lang.String
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$2(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1511)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException
     */
    /* JADX WARN: Failed to calculate best type for var: r6v26 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r6v26 ??, new type: java.lang.String
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$2(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1511)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException
     */
    /* JADX WARN: Failed to calculate best type for var: r6v28 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r6v28 ??, new type: java.lang.String
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$2(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1511)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException
     */
    /* JADX WARN: Failed to calculate best type for var: r6v29 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r6v29 ??, new type: java.lang.String
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$2(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1511)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException
     */
    /* JADX WARN: Failed to calculate best type for var: r7v0 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r7v0 ??, new type: java.lang.String
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.calculateFromBounds(FixTypesVisitor.java:159)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.setBestType(FixTypesVisitor.java:136)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.deduceType(FixTypesVisitor.java:241)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryDeduceTypes(FixTypesVisitor.java:224)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
    Caused by: java.lang.NullPointerException
     */
    /* JADX WARN: Failed to calculate best type for var: r7v0 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r7v0 ??, new type: java.lang.String
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$2(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1511)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException
     */
    /* JADX WARN: Failed to calculate best type for var: r7v3 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r7v3 ??, new type: java.lang.Object
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$2(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1511)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException
     */
    /* JADX WARN: Failed to calculate best type for var: r7v4 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r7v4 ??, new type: java.lang.Object
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$2(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1511)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException
     */
    /* JADX WARN: Failed to calculate best type for var: r9v10 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r9v10 ??, new type: java.lang.Integer
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$2(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1511)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException
     */
    /* JADX WARN: Failed to calculate best type for var: r9v11 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r9v11 ??, new type: java.lang.Integer
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$2(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1511)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException
     */
    /* JADX WARN: Failed to calculate best type for var: r9v12 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r9v12 ??, new type: java.lang.Integer
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$2(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1511)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException
     */
    /* JADX WARN: Failed to calculate best type for var: r9v13 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r9v13 ??, new type: java.lang.Integer
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$2(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1511)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException
     */
    /* JADX WARN: Failed to calculate best type for var: r9v5 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r9v5 ??, new type: android.graphics.drawable.BitmapDrawable
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$2(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1511)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException
     */
    /* JADX WARN: Failed to calculate best type for var: r9v6 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r9v6 ??, new type: java.lang.Object
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$2(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1511)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException
     */
    /* JADX WARN: Failed to calculate best type for var: r9v7 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r9v7 ??, new type: java.lang.Integer
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$2(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1511)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException
     */
    /* JADX WARN: Failed to calculate best type for var: r9v8 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r9v8 ??, new type: java.lang.Integer
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$2(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1511)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException
     */
    /* JADX WARN: Failed to calculate best type for var: r9v9 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r9v9 ??, new type: android.graphics.drawable.BitmapDrawable
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$2(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1511)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException
     */
    /*  JADX ERROR: Types fix failed
        jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r9v0 ??, new type: java.lang.Object
        	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
        	at jadx.core.dex.visitors.typeinference.TypeUpdate.applyWithWiderAllow(TypeUpdate.java:66)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryWiderObjects(FixTypesVisitor.java:795)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.deduceType(FixTypesVisitor.java:249)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryDeduceTypes(FixTypesVisitor.java:224)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
        Caused by: java.lang.NullPointerException
        */
    public static final void d(in.swiggy.android.widget.menu.filter.badge.compose.kit.l r21, in.swiggy.android.dls.imageloading.a r22, kotlin.jvm.functions.Function1 r23, androidx.compose.runtime.m r24, int r25) {
        /*
            Method dump skipped, instruction units count: 672
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: in.swiggy.android.widget.menu.filter.badge.compose.p.d(in.swiggy.android.widget.menu.filter.badge.compose.kit.l, in.swiggy.android.dls.imageloading.a, kotlin.jvm.functions.Function1, androidx.compose.runtime.m, int):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: ModVisitor
        jadx.core.utils.exceptions.JadxRuntimeException: Code variable not set in r28v0 java.lang.Object
        	at jadx.core.dex.instructions.args.SSAVar.getCodeVar(SSAVar.java:236)
        	at jadx.core.dex.visitors.ModVisitor.anonymousCallArgMod(ModVisitor.java:535)
        	at java.base/java.util.ArrayList.forEach(ArrayList.java:1511)
        	at jadx.core.dex.visitors.ModVisitor.processAnonymousConstructor(ModVisitor.java:528)
        	at jadx.core.dex.visitors.ModVisitor.replaceStep(ModVisitor.java:111)
        	at jadx.core.dex.visitors.ModVisitor.visit(ModVisitor.java:96)
        */
    public static final void e(in.swiggy.android.widget.menu.filter.badge.compose.kit.j r40, final boolean r41, kotlin.jvm.functions.Function0 r42, kotlin.jvm.functions.Function0 r43, kotlin.jvm.functions.Function2 r44, kotlin.jvm.functions.Function2 r45, final kotlin.jvm.functions.c r46, kotlin.jvm.functions.Function2 r47, kotlin.jvm.functions.Function1 r48, final kotlin.jvm.functions.Function1 r49, final in.swiggy.android.dls.imageloading.a r50, androidx.compose.ui.q r51, androidx.compose.runtime.m r52, int r53) {
        /*
            Method dump skipped, instruction units count: 1119
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: in.swiggy.android.widget.menu.filter.badge.compose.p.e(in.swiggy.android.widget.menu.filter.badge.compose.kit.j, boolean, kotlin.jvm.functions.Function0, kotlin.jvm.functions.Function0, kotlin.jvm.functions.Function2, kotlin.jvm.functions.Function2, kotlin.jvm.functions.c, kotlin.jvm.functions.Function2, kotlin.jvm.functions.Function1, kotlin.jvm.functions.Function1, in.swiggy.android.dls.imageloading.a, androidx.compose.ui.q, androidx.compose.runtime.m, int):void");
    }

    public static final void f(in.swiggy.android.widget.menu.filter.badge.compose.kit.l lVar, in.swiggy.android.dls.imageloading.a aVar, Function1 function1, Function1 function2, androidx.compose.runtime.m mVar, int i2) {
        i0 i0Var = (i0) mVar;
        i0Var.l0(478072543);
        int i3 = (i0Var.g(lVar) ? 4 : 2) | i2;
        if ((i2 & 48) == 0) {
            i3 |= (i2 & 64) == 0 ? i0Var.g(aVar) : i0Var.i(aVar) ? 32 : 16;
        }
        if ((i2 & 384) == 0) {
            i3 |= i0Var.i(function1) ? 256 : 128;
        }
        if ((i2 & 3072) == 0) {
            i3 |= i0Var.i(function2) ? Barcode.FORMAT_PDF417 : 1024;
        }
        if (i0Var.Z(i3 & 1, (i3 & 1171) != 1170)) {
            switch (o.f75302a[lVar.f75274g.ordinal()]) {
                case 1:
                case 2:
                    i0Var.j0(-133777924);
                    int i4 = i3 & 14;
                    int i5 = i3 >> 3;
                    b(lVar, function1, function2, i0Var, (i5 & 896) | i4 | (i5 & 112));
                    i0Var.s(false);
                    break;
                case 3:
                case 4:
                case 5:
                    i0Var.j0(-133768917);
                    d(lVar, aVar, function1, i0Var, i3 & 1022);
                    i0Var.s(false);
                    break;
                case 6:
                    i0Var.j0(-133762282);
                    j(lVar, i0Var, i3 & 14);
                    i0Var.s(false);
                    break;
                default:
                    throw defpackage.w.y(-133780070, i0Var, false);
            }
        } else {
            i0Var.c0();
        }
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new t0(i2, 21, lVar, aVar, function1, function2);
        }
    }

    public static final void g(in.swiggy.android.widget.menu.filter.badge.compose.kit.l lVar, in.swiggy.android.widget.menu.filter.badge.compose.kit.t tVar, in.swiggy.android.dls.imageloading.a aVar, final Function1 function1, Function0 function0, Function1 function2, Function1 function3, androidx.compose.runtime.m mVar, int i2) {
        i0 i0Var;
        i0 i0Var2 = (i0) mVar;
        i0Var2.l0(1884822320);
        int i3 = i2 | (i0Var2.g(lVar) ? 4 : 2) | (i0Var2.g(tVar) ? 32 : 16) | (i0Var2.g(aVar) ? 256 : 128) | (i0Var2.i(function1) ? 2048 : 1024) | (i0Var2.i(function0) ? 16384 : 8192) | (i0Var2.i(function2) ? 131072 : Streams.DEFAULT_BUFFER_SIZE) | (i0Var2.i(function3) ? 1048576 : 524288);
        final int i4 = 0;
        if (i0Var2.Z(i3 & 1, (599187 & i3) != 599186)) {
            final boolean zE = Intrinsics.e(tVar != null ? tVar.a() : null, lVar.f75269a);
            int i5 = i3 & 7168;
            boolean zH = i0Var2.h(zE) | (i5 == 2048);
            Object objU = i0Var2.U();
            w0 w0Var = androidx.compose.runtime.l.f6605a;
            if (zH || objU == w0Var) {
                objU = new Function1() { // from class: in.swiggy.android.widget.menu.filter.badge.compose.g
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        int i6 = i4;
                        Function1 function4 = function1;
                        boolean z = zE;
                        switch (i6) {
                            case 0:
                                c0 c0Var = (c0) obj;
                                c0Var.getClass();
                                if (z) {
                                    androidx.compose.ui.geometry.c cVarQ = x.q(c0Var, true);
                                    float f2 = cVarQ.b;
                                    float f3 = cVarQ.f6993a;
                                    function4.invoke(new in.swiggy.android.widget.menu.filter.badge.compose.kit.a(kotlin.math.c.b(f3), kotlin.math.c.b(f2), kotlin.math.c.b(cVarQ.f6994c - f3), kotlin.math.c.b(cVarQ.f6995d - f2)));
                                }
                                return Unit.f87273a;
                            default:
                                ((d0) obj).getClass();
                                return new in.swiggy.android.widget.compose.kit.d(z, function4, 1);
                        }
                    }
                };
                i0Var2.t0(objU);
            }
            androidx.compose.ui.n nVar = androidx.compose.ui.n.b;
            androidx.compose.ui.q qVarB = j1.b(nVar, (Function1) objU);
            Boolean boolValueOf = Boolean.valueOf(zE);
            String str = lVar.f75269a;
            boolean zH2 = i0Var2.h(zE) | (i5 == 2048);
            Object objU2 = i0Var2.U();
            if (zH2 || objU2 == w0Var) {
                final int i6 = 1;
                objU2 = new Function1() { // from class: in.swiggy.android.widget.menu.filter.badge.compose.g
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        int i7 = i6;
                        Function1 function4 = function1;
                        boolean z = zE;
                        switch (i7) {
                            case 0:
                                c0 c0Var = (c0) obj;
                                c0Var.getClass();
                                if (z) {
                                    androidx.compose.ui.geometry.c cVarQ = x.q(c0Var, true);
                                    float f2 = cVarQ.b;
                                    float f3 = cVarQ.f6993a;
                                    function4.invoke(new in.swiggy.android.widget.menu.filter.badge.compose.kit.a(kotlin.math.c.b(f3), kotlin.math.c.b(f2), kotlin.math.c.b(cVarQ.f6994c - f3), kotlin.math.c.b(cVarQ.f6995d - f2)));
                                }
                                return Unit.f87273a;
                            default:
                                ((d0) obj).getClass();
                                return new in.swiggy.android.widget.compose.kit.d(z, function4, 1);
                        }
                    }
                };
                i0Var2.t0(objU2);
            }
            androidx.compose.runtime.j.d(boolValueOf, str, (Function1) objU2, i0Var2);
            if (zE && (tVar instanceof in.swiggy.android.widget.menu.filter.badge.compose.kit.s)) {
                i0Var2.j0(-1659560135);
                androidx.compose.ui.q qVarS = n2.s(nVar, 240.0f);
                ArrowPosition arrowPosition = ArrowPosition.CENTER;
                ArrowDirection arrowDirection = ArrowDirection.NORTH;
                in.swiggy.android.widget.menu.filter.badge.compose.kit.s sVar = (in.swiggy.android.widget.menu.filter.badge.compose.kit.s) tVar;
                in.swiggy.android.dls.compose.tooltip.k kVar = new in.swiggy.android.dls.compose.tooltip.k(TextColor.TEXT_COLOR_HIGHEST_EMPHASIS_INVERSE, TextStyleV2.BODY3_NEUTRAL_MEDIUM, sVar.f75283c);
                i0Var2.j0(468356887);
                in.swiggy.android.dls.compose.theme.w wVar = (in.swiggy.android.dls.compose.theme.w) i0Var2.k(in.swiggy.android.dls.compose.theme.i0.b);
                i0Var2.s(false);
                long jD1 = wVar.d1();
                in.swiggy.android.dls.icon.compose.b bVar = com.google.android.play.core.splitinstall.l.f22822c;
                if (bVar == null) {
                    bVar = new in.swiggy.android.dls.icon.compose.b(in.swiggy.android.dls.i.dls_generic_clear_dark_16dp);
                    com.google.android.play.core.splitinstall.l.f22822c = bVar;
                }
                in.swiggy.android.dls.icon.compose.b bVar2 = bVar;
                IconColor iconColor = IconColor.TEXT_COLOR_HIGHEST_EMPHASIS_INVERSE;
                String strA = in.swiggy.android.widget.instamart.grid.di.a.A(i0Var2, w.menu_filter_tooltip_close_content_description);
                int i7 = i3 & 57344;
                boolean z = i7 == 16384;
                Object objU3 = i0Var2.U();
                if (z || objU3 == w0Var) {
                    objU3 = new b2(27, function0);
                    i0Var2.t0(objU3);
                }
                in.swiggy.android.dls.compose.tooltip.j jVar = new in.swiggy.android.dls.compose.tooltip.j(bVar2, iconColor, true, strA, (Function1) objU3);
                boolean z2 = i7 == 16384;
                Object objU4 = i0Var2.U();
                if (z2 || objU4 == w0Var) {
                    objU4 = new b2(24, function0);
                    i0Var2.t0(objU4);
                }
                in.swiggy.android.notificationkit.processors.b.a(null, null, qVarS, new in.swiggy.android.dls.compose.tooltip.i(arrowPosition, arrowDirection, true, null, kVar, jD1, 0L, 0L, jVar, (Function1) objU4), sVar.f75284d, null, androidx.compose.runtime.internal.g.d(574247187, new in.swiggy.android.composer.feature.appBlocking.ui.a(qVarB, lVar, aVar, function2, function3), i0Var2), i0Var2, 1573248, 35);
                i0Var = i0Var2;
                i0Var.s(false);
            } else {
                i0Var = i0Var2;
                i0Var.j0(-1657890940);
                z0 z0VarD = androidx.compose.foundation.layout.r.d(androidx.compose.ui.b.f6879a, false);
                int iHashCode = Long.hashCode(i0Var.T);
                androidx.compose.runtime.internal.k kVarM = i0Var.m();
                androidx.compose.ui.q qVarD = androidx.compose.ui.j.d(i0Var, qVarB);
                androidx.compose.ui.node.g.N0.getClass();
                Function0 function4 = androidx.compose.ui.node.f.b;
                i0Var.n0();
                if (i0Var.S) {
                    i0Var.l(function4);
                } else {
                    i0Var.w0();
                }
                androidx.compose.runtime.j.r(i0Var, z0VarD, androidx.compose.ui.node.f.f7797g);
                androidx.compose.runtime.j.r(i0Var, kVarM, androidx.compose.ui.node.f.f7796f);
                androidx.compose.runtime.j.r(i0Var, Integer.valueOf(iHashCode), androidx.compose.ui.node.f.f7800j);
                androidx.compose.runtime.j.q(i0Var, androidx.compose.ui.node.f.f7801k);
                androidx.compose.runtime.j.r(i0Var, qVarD, androidx.compose.ui.node.f.f7794d);
                int i8 = i3 >> 9;
                f(lVar, aVar, function2, function3, i0Var, (i3 & 14) | ((i3 >> 3) & 112) | (i8 & 896) | (i8 & 7168));
                i0Var.s(true);
                i0Var.s(false);
            }
        } else {
            i0Var = i0Var2;
            i0Var.c0();
        }
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new com.swiggy.android.dw.renderer.compose.view.j(lVar, tVar, aVar, function1, function0, function2, function3, i2, 10);
        }
    }

    public static final void h(String str, boolean z, Function0 function0, Function0 function1, androidx.compose.ui.q qVar, androidx.compose.runtime.m mVar, int i2) {
        Function0 function2;
        i0 i0Var;
        boolean z2;
        i0 i0Var2 = (i0) mVar;
        i0Var2.l0(1112124263);
        int i3 = i2 | (i0Var2.g(str) ? 4 : 2) | (i0Var2.h(z) ? 32 : 16) | (i0Var2.i(function0) ? 256 : 128) | (i0Var2.i(function1) ? Barcode.FORMAT_PDF417 : 1024);
        if (i0Var2.Z(i3 & 1, (i3 & 9363) != 9362)) {
            androidx.compose.ui.q qVarA = androidx.compose.ui.draw.n.a(n2.g(n2.e(qVar, 1.0f), 44.0f), androidx.compose.foundation.shape.g.b(12.0f));
            long j2 = in.swiggy.android.dls.compose.theme.a.r0;
            u0 u0Var = androidx.compose.ui.graphics.i0.b;
            androidx.compose.ui.q qVarD = androidx.compose.foundation.p.d(qVarA, j2, u0Var);
            int i4 = i3 & 14;
            boolean z3 = i4 == 4;
            Object objU = i0Var2.U();
            if (z3 || objU == androidx.compose.runtime.l.f6605a) {
                objU = new in.swiggy.android.header_widget.c(str, 25);
                i0Var2.t0(objU);
            }
            androidx.compose.ui.q qVarC = in.swiggy.android.widget.compose.kit.e.c(androidx.compose.ui.semantics.r.b(qVarD, false, (Function1) objU), function0);
            i2 i2VarA = g2.a(androidx.compose.foundation.layout.k.f3586a, androidx.compose.ui.b.f6888k, i0Var2, 48);
            int iHashCode = Long.hashCode(i0Var2.T);
            androidx.compose.runtime.internal.k kVarM = i0Var2.m();
            androidx.compose.ui.q qVarD2 = androidx.compose.ui.j.d(i0Var2, qVarC);
            androidx.compose.ui.node.g.N0.getClass();
            Function0 function3 = androidx.compose.ui.node.f.b;
            i0Var2.n0();
            if (i0Var2.S) {
                i0Var2.l(function3);
            } else {
                i0Var2.w0();
            }
            androidx.compose.runtime.j.r(i0Var2, i2VarA, androidx.compose.ui.node.f.f7797g);
            androidx.compose.runtime.j.r(i0Var2, kVarM, androidx.compose.ui.node.f.f7796f);
            androidx.compose.runtime.j.r(i0Var2, Integer.valueOf(iHashCode), androidx.compose.ui.node.f.f7800j);
            androidx.compose.runtime.j.q(i0Var2, androidx.compose.ui.node.f.f7801k);
            androidx.compose.runtime.j.r(i0Var2, qVarD2, androidx.compose.ui.node.f.f7794d);
            float f2 = z ? 84.0f : 44.0f;
            androidx.compose.ui.n nVar = androidx.compose.ui.n.b;
            androidx.compose.foundation.layout.n1.a(i0Var2, n2.s(nVar, f2));
            i0Var = i0Var2;
            x.g(str, TextStyleV2.BODY1_NEUTRAL_REGULAR, TextColor.TEXT_COLOR_MED_EMPHASIS, new r1(1.0f, true), 1, new androidx.compose.ui.text.style.j(3), 2, false, null, false, null, null, null, i0Var, i4 | 1597872, 0, 8064);
            in.swiggy.android.dls.icon.compose.b bVar = in.swiggy.android.listingkit.e.b;
            if (bVar == null) {
                bVar = new in.swiggy.android.dls.icon.compose.b(in.swiggy.android.dls.i.dls_generic_search_20dp);
                in.swiggy.android.listingkit.e.b = bVar;
            }
            in.swiggy.android.widget.grid.rxcards.view.di.b.a(bVar, null, androidx.compose.foundation.layout.k.m(12.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 2, nVar), IconColor.TEXT_COLOR_MED_EMPHASIS, false, i0Var, 3504, 16);
            if (z) {
                i0Var.j0(1615783029);
                androidx.compose.ui.q qVarG = n2.g(n2.s(nVar, 1.0f), 28.0f);
                i0Var.j0(468356887);
                in.swiggy.android.dls.compose.theme.w wVar = (in.swiggy.android.dls.compose.theme.w) i0Var.k(in.swiggy.android.dls.compose.theme.i0.b);
                z2 = false;
                i0Var.s(false);
                androidx.compose.foundation.layout.r.a(androidx.compose.foundation.p.d(qVarG, wVar.X1(), u0Var), i0Var, 0);
                in.swiggy.android.dls.icon.compose.b bVar2 = org.slf4j.helpers.g.f90834d;
                if (bVar2 == null) {
                    bVar2 = new in.swiggy.android.dls.icon.compose.b(in.swiggy.android.dls.i.dls_generic_mic_20dp);
                    org.slf4j.helpers.g.f90834d = bVar2;
                }
                function2 = function1;
                in.swiggy.android.widget.grid.rxcards.view.di.b.a(bVar2, in.swiggy.android.widget.instamart.grid.di.a.A(i0Var, w.menu_filter_voice_search_content_description), androidx.compose.foundation.layout.k.m(12.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 2, in.swiggy.android.widget.compose.kit.e.c(nVar, function2)), IconColor.COLOR_PRIMARY, false, i0Var, 3072, 16);
            } else {
                function2 = function1;
                z2 = false;
                i0Var.j0(1598901111);
            }
            i0Var.s(z2);
            i0Var.s(true);
        } else {
            function2 = function1;
            i0Var = i0Var2;
            i0Var.c0();
        }
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new f(str, z, function0, function2, qVar, i2, 0);
        }
    }

    public static final void i(String str, androidx.compose.runtime.m mVar, int i2) {
        i0 i0Var = (i0) mVar;
        i0Var.l0(1835202785);
        int i3 = i2 | (i0Var.g(str) ? 4 : 2);
        if (i0Var.Z(i3 & 1, (i3 & 3) != 2)) {
            androidx.compose.ui.n nVar = androidx.compose.ui.n.b;
            androidx.compose.ui.q qVarE = n2.e(nVar, 1.0f);
            i2 i2VarA = g2.a(androidx.compose.foundation.layout.k.f3589e, androidx.compose.ui.b.f6888k, i0Var, 54);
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
            androidx.compose.ui.graphics.painter.c cVarA0 = com.google.android.play.core.appupdate.b.A0(v.ic_menu_flourish_left, i0Var, 0);
            i0Var.j0(468356887);
            z2 z2Var = in.swiggy.android.dls.compose.theme.i0.b;
            in.swiggy.android.dls.compose.theme.w wVar = (in.swiggy.android.dls.compose.theme.w) i0Var.k(z2Var);
            i0Var.s(false);
            androidx.compose.foundation.p.a(cVarA0, null, null, null, null, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, new androidx.compose.ui.graphics.q(wVar.j(), 5), i0Var, 56, 60);
            androidx.compose.foundation.layout.n1.a(i0Var, n2.s(nVar, 8.0f));
            i0Var = i0Var;
            x.g(str, TextStyleV2.OVERLINE_NEUTRAL_BOLD_SPACED, TextColor.TEXT_COLOR_HIGHEST_EMPHASIS, null, 0, new androidx.compose.ui.text.style.j(3), 0, false, null, false, null, null, null, i0Var, (i3 & 14) | 432, 0, 8152);
            androidx.compose.foundation.layout.n1.a(i0Var, n2.s(nVar, 8.0f));
            androidx.compose.ui.graphics.painter.c cVarA1 = com.google.android.play.core.appupdate.b.A0(v.ic_menu_flourish_right, i0Var, 0);
            i0Var.j0(468356887);
            in.swiggy.android.dls.compose.theme.w wVar2 = (in.swiggy.android.dls.compose.theme.w) i0Var.k(z2Var);
            i0Var.s(false);
            androidx.compose.foundation.p.a(cVarA1, null, null, null, null, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, new androidx.compose.ui.graphics.q(wVar2.j(), 5), i0Var, 56, 60);
            i0Var.s(true);
        } else {
            i0Var.c0();
        }
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new in.swiggy.android.composer.feature.appUpdate.a(str, i2, 25);
        }
    }

    public static final void j(in.swiggy.android.widget.menu.filter.badge.compose.kit.l lVar, androidx.compose.runtime.m mVar, int i2) {
        i0 i0Var = (i0) mVar;
        i0Var.l0(-551298298);
        int i3 = (i0Var.g(lVar) ? 4 : 2) | i2;
        if (i0Var.Z(i3 & 1, (i3 & 3) != 2)) {
            androidx.compose.foundation.shape.f fVarC = androidx.compose.foundation.shape.g.c(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 8.0f, 8.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
            androidx.compose.ui.n nVar = androidx.compose.ui.n.b;
            androidx.compose.ui.q qVarB = androidx.compose.ui.draw.h.b(androidx.compose.ui.draw.n.a(n2.g(nVar, 32.0f), fVarC), new in.swiggy.android.widget.meals.compose.factory.f(6));
            boolean z = (i3 & 14) == 4;
            Object objU = i0Var.U();
            if (z || objU == androidx.compose.runtime.l.f6605a) {
                objU = new in.swiggy.android.widget.faq.compose.a(lVar, 23);
                i0Var.t0(objU);
            }
            androidx.compose.ui.q qVarO = androidx.compose.foundation.layout.k.o(androidx.compose.ui.semantics.r.b(qVarB, true, (Function1) objU), in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 12.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 11);
            i2 i2VarA = g2.a(androidx.compose.foundation.layout.k.f3586a, androidx.compose.ui.b.f6888k, i0Var, 48);
            int iHashCode = Long.hashCode(i0Var.T);
            androidx.compose.runtime.internal.k kVarM = i0Var.m();
            androidx.compose.ui.q qVarD = androidx.compose.ui.j.d(i0Var, qVarO);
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
            androidx.compose.foundation.p.a(com.google.android.play.core.appupdate.b.A0(in.swiggy.android.dls.i.dls_ic_pure_veg_16dp, i0Var, 0), null, n2.o(nVar, 16.0f), null, null, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, null, i0Var, 440, 120);
            androidx.compose.foundation.layout.n1.a(i0Var, n2.s(nVar, 7.0f));
            x.g(lVar.b, TextStyleV2.BODY2_NEUTRAL_MEDIUM, TextColor.COLOR_PHARMA_GREEN, null, 1, null, 2, false, null, false, null, null, null, i0Var, 1597872, 0, 8104);
            i0Var.s(true);
        } else {
            i0Var.c0();
        }
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new j0(lVar, i2, 8);
        }
    }

    public static final void k(final in.swiggy.android.widget.menu.filter.badge.compose.kit.l lVar, final Function0 function0, final Function1 function1, final float f2, final long j2, androidx.compose.runtime.m mVar, final int i2) {
        i0 i0Var;
        i0 i0Var2 = (i0) mVar;
        i0Var2.l0(1678945740);
        int i3 = (i0Var2.g(lVar) ? 4 : 2) | i2 | (i0Var2.i(function0) ? 32 : 16);
        if ((i2 & 384) == 0) {
            i3 |= i0Var2.i(function1) ? 256 : 128;
        }
        int i4 = i3 | (i0Var2.d(f2) ? Barcode.FORMAT_PDF417 : 1024) | (i0Var2.f(j2) ? 16384 : 8192);
        if (i0Var2.Z(i4 & 1, (i4 & 9363) != 9362)) {
            String strA = in.swiggy.android.widget.instamart.grid.di.a.A(i0Var2, w.menu_filter_pure_veg);
            String strA2 = in.swiggy.android.widget.instamart.grid.di.a.A(i0Var2, w.menu_filter_include_eggs);
            String strA3 = in.swiggy.android.widget.instamart.grid.di.a.A(i0Var2, w.menu_filter_selected_state);
            Object objU = i0Var2.U();
            if (objU == androidx.compose.runtime.l.f6605a) {
                objU = androidx.camera.camera2.internal.l.e(i0Var2);
            }
            androidx.compose.foundation.interaction.l lVar2 = (androidx.compose.foundation.interaction.l) objU;
            boolean zEqualsIgnoreCase = lVar.f75269a.equalsIgnoreCase(MenuItem.EGG);
            i0Var = i0Var2;
            in.swiggy.android.dls.compose.filterchip.dropdown.n.a(new in.swiggy.android.dls.compose.filterchip.dropdown.h(new in.swiggy.android.dls.compose.filterchip.dropdown.e(new in.swiggy.android.dls.compose.filterchip.dropdown.f(kotlin.collections.a0.j(new in.swiggy.android.dls.compose.filterchip.dropdown.g(strA, true), new in.swiggy.android.dls.compose.filterchip.dropdown.g(strA2, true)), Integer.valueOf(zEqualsIgnoreCase ? 1 : 0))), l(zEqualsIgnoreCase, lVar, lVar2, function0, strA3, f2, j2), new n(zEqualsIgnoreCase, lVar, lVar2, function0, strA3, f2, j2, function1)), FilterUiSize.Compact, null, null, i0Var, 56, 12);
        } else {
            i0Var = i0Var2;
            i0Var.c0();
        }
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new Function2() { // from class: in.swiggy.android.widget.menu.filter.badge.compose.c
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    p.k(lVar, function0, function1, f2, j2, (androidx.compose.runtime.m) obj, androidx.compose.runtime.j.t(i2 | 1));
                    return Unit.f87273a;
                }
            };
        }
    }

    public static final in.swiggy.android.dls.compose.filterchip.dropdown.c l(boolean z, in.swiggy.android.widget.menu.filter.badge.compose.kit.l lVar, androidx.compose.foundation.interaction.l lVar2, Function0 function0, String str, float f2, long j2) {
        androidx.compose.runtime.internal.f fVar = new androidx.compose.runtime.internal.f(new f0(lVar2, function0, lVar, str, f2, j2), true, 1410741064);
        String str2 = lVar.b;
        String str3 = lVar.f75270c;
        if (str3 == null) {
            str3 = "";
        }
        return new in.swiggy.android.dls.compose.filterchip.dropdown.c(z, fVar, new in.swiggy.android.dls.a(str2, str3));
    }
}
