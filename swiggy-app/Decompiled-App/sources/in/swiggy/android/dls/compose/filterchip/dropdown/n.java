package in.swiggy.android.dls.compose.filterchip.dropdown;

import android.view.View;
import android.view.animation.AccelerateInterpolator;
import android.view.animation.DecelerateInterpolator;
import androidx.compose.animation.core.n0;
import androidx.compose.animation.core.r1;
import androidx.compose.foundation.layout.g2;
import androidx.compose.foundation.layout.i2;
import androidx.compose.foundation.layout.n2;
import androidx.compose.foundation.layout.r;
import androidx.compose.foundation.p;
import androidx.compose.material.k1;
import androidx.compose.material.q1;
import androidx.compose.runtime.h1;
import androidx.compose.runtime.i0;
import androidx.compose.runtime.t;
import androidx.compose.runtime.w0;
import androidx.compose.runtime.w2;
import androidx.compose.runtime.y1;
import androidx.compose.ui.layout.z0;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import androidx.compose.ui.platform.i1;
import androidx.compose.ui.q;
import androidx.compose.ui.window.u;
import androidx.compose.ui.window.v;
import com.google.mlkit.vision.barcode.common.Barcode;
import com.newrelic.agent.android.util.Streams;
import in.swiggy.android.compose.screen.host.qa;
import in.swiggy.android.dls.compose.filterchip.FilterChipShape;
import in.swiggy.android.dls.compose.theme.d0;
import in.swiggy.android.dls.compose.theme.e0;
import in.swiggy.android.dls.compose.theme.w;
import in.swiggy.android.dls.filterchip.FilterUiSize;
import in.swiggy.android.dls.filterchip.inline.UIType;
import in.swiggy.android.dls.haptics.Haptic;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
public abstract class n {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final in.swiggy.android.compose.search.result.overlays.i f44247a = new in.swiggy.android.compose.search.result.overlays.i(new DecelerateInterpolator(), 1);
    public static final in.swiggy.android.compose.search.result.overlays.j b = new in.swiggy.android.compose.search.result.overlays.j(new AccelerateInterpolator(), 1);

    public static final void a(h hVar, FilterUiSize filterUiSize, q qVar, Haptic haptic, androidx.compose.runtime.m mVar, int i2, int i3) {
        int i4;
        q qVar2;
        Haptic haptic2;
        filterUiSize.getClass();
        i0 i0Var = (i0) mVar;
        i0Var.l0(1596709923);
        if ((i2 & 6) == 0) {
            i4 = ((i2 & 8) == 0 ? i0Var.g(hVar) : i0Var.i(hVar) ? 4 : 2) | i2;
        } else {
            i4 = i2;
        }
        if ((i2 & 48) == 0) {
            i4 |= i0Var.e(filterUiSize.ordinal()) ? 32 : 16;
        }
        int i5 = i3 & 4;
        if (i5 != 0) {
            i4 |= 384;
        } else if ((i2 & 384) == 0) {
            i4 |= i0Var.g(qVar) ? 256 : 128;
        }
        int i6 = i4 | 3072;
        if ((i6 & 1171) == 1170 && i0Var.I()) {
            i0Var.c0();
            qVar2 = qVar;
            haptic2 = haptic;
        } else {
            qVar2 = i5 != 0 ? androidx.compose.ui.n.b : qVar;
            haptic2 = Haptic.Weak;
            int i7 = (i6 & 14) | 384 | (i6 & 112);
            int i8 = i6 << 3;
            b(hVar, filterUiSize, FilterChipShape.Circle, qVar2, haptic2, i0Var, i7 | (i8 & 7168) | (i8 & 57344));
        }
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new q1(hVar, filterUiSize, qVar2, haptic2, i2, i3, 8);
        }
    }

    /* JADX WARN: Code duplicated, block: B:143:0x0427  */
    /* JADX WARN: Code duplicated, block: B:144:0x042a  */
    /* JADX WARN: Code duplicated, block: B:150:0x043b  */
    /* JADX WARN: Code duplicated, block: B:153:0x0463  */
    /* JADX WARN: Code duplicated, block: B:154:0x0466  */
    /* JADX WARN: Code duplicated, block: B:157:0x046e  */
    /* JADX WARN: Code duplicated, block: B:158:0x0471  */
    /* JADX WARN: Code duplicated, block: B:164:0x04c1  */
    /* JADX WARN: Code duplicated, block: B:167:0x04db  */
    /* JADX WARN: Code duplicated, block: B:168:0x04dd  */
    /* JADX WARN: Code duplicated, block: B:174:0x04f4  */
    /* JADX WARN: Code duplicated, block: B:177:0x0551  */
    /* JADX WARN: Code duplicated, block: B:178:0x0555  */
    /* JADX WARN: Code duplicated, block: B:183:0x0570  */
    /* JADX WARN: Code duplicated, block: B:188:0x0595  */
    /* JADX WARN: Code duplicated, block: B:190:0x05b5  */
    /* JADX WARN: Code duplicated, block: B:192:0x05ba  */
    /* JADX WARN: Code duplicated, block: B:193:0x05d6  */
    /* JADX WARN: Code duplicated, block: B:196:0x0645  */
    /* JADX WARN: Code duplicated, block: B:198:0x0651  */
    /* JADX WARN: Code duplicated, block: B:199:0x065b  */
    /* JADX WARN: Code duplicated, block: B:202:0x0664  */
    /* JADX WARN: Code duplicated, block: B:205:0x0677  */
    /* JADX WARN: Code duplicated, block: B:207:0x06a0  */
    public static final void b(h hVar, FilterUiSize filterUiSize, FilterChipShape filterChipShape, q qVar, Haptic haptic, androidx.compose.runtime.m mVar, int i2) {
        int i3;
        long jM1;
        int i4;
        long jZ;
        androidx.compose.ui.unit.d dVar;
        int i5;
        int i6;
        h hVar2;
        q qVarF;
        o oVar;
        int i7;
        boolean z;
        boolean z2;
        Object objU;
        h hVar3;
        int i8;
        int i9;
        q qVarZ;
        boolean z3;
        boolean zI;
        Object objU2;
        h hVar4;
        int iHashCode;
        long jF;
        boolean z4;
        Object objU3;
        Object objF;
        Object objF2;
        filterUiSize.getClass();
        filterChipShape.getClass();
        i0 i0Var = (i0) mVar;
        i0Var.l0(-411035532);
        if ((i2 & 6) == 0) {
            i3 = ((i2 & 8) == 0 ? i0Var.g(hVar) : i0Var.i(hVar) ? 4 : 2) | i2;
        } else {
            i3 = i2;
        }
        if ((i2 & 48) == 0) {
            i3 |= i0Var.e(filterUiSize.ordinal()) ? 32 : 16;
        }
        if ((i2 & 384) == 0) {
            i3 |= i0Var.e(filterChipShape.ordinal()) ? 256 : 128;
        }
        if ((i2 & 3072) == 0) {
            i3 |= i0Var.g(qVar) ? Barcode.FORMAT_PDF417 : 1024;
        }
        if ((i2 & 24576) == 0) {
            i3 |= i0Var.e(haptic == null ? -1 : haptic.ordinal()) ? 16384 : 8192;
        }
        if ((i3 & 9363) == 9362 && i0Var.I()) {
            i0Var.c0();
        } else {
            i0Var.j0(1849434622);
            Object objU4 = i0Var.U();
            w0 w0Var = androidx.compose.runtime.l.f6605a;
            if (objU4 == w0Var) {
                objU4 = t.p(Boolean.FALSE);
                i0Var.t0(objU4);
            }
            h1 h1Var = (h1) objU4;
            i0Var.s(false);
            View view = (View) i0Var.k(AndroidCompositionLocals_androidKt.f7936f);
            i0Var.j0(5004770);
            boolean z5 = (i3 & 14) == 4 || ((i3 & 8) != 0 && i0Var.g(hVar));
            Object objU5 = i0Var.U();
            if (z5 || objU5 == w0Var) {
                objU5 = t.p(hVar);
                i0Var.t0(objU5);
            }
            h1 h1Var2 = (h1) objU5;
            i0Var.s(false);
            h hVar5 = (h) h1Var2.getValue();
            in.swiggy.android.widget.horizontal.menu.item.v2.compose.factory.a aVar = new in.swiggy.android.widget.horizontal.menu.item.v2.compose.factory.a(hVar5, h1Var2);
            i0Var.j0(1849434622);
            Object objU6 = i0Var.U();
            if (objU6 == w0Var) {
                objU6 = androidx.camera.camera2.internal.l.e(i0Var);
            }
            androidx.compose.foundation.interaction.l lVar = (androidx.compose.foundation.interaction.l) objU6;
            i0Var.s(false);
            h1 h1VarB = androidx.compose.foundation.interaction.e.b(lVar, i0Var);
            androidx.compose.ui.unit.d dVar2 = (androidx.compose.ui.unit.d) i0Var.k(i1.f8066h);
            boolean z6 = filterUiSize == FilterUiSize.Compact;
            c cVar = hVar5.b;
            boolean z7 = cVar.f44222a;
            if (z6 && z7) {
                i0Var.j0(131896347);
                i0Var.j0(468356887);
                jM1 = com.airbnb.lottie.compose.a.D(i0Var, false, (w) i0Var.k(in.swiggy.android.dls.compose.theme.i0.b), false);
            } else if (z6) {
                i0Var.j0(131897762);
                i0Var.j0(468356887);
                w wVar = (w) i0Var.k(in.swiggy.android.dls.compose.theme.i0.b);
                i0Var.s(false);
                jM1 = wVar.m1();
                i0Var.s(false);
            } else if (!((Boolean) h1VarB.getValue()).booleanValue() && z7) {
                i0Var.j0(131900898);
                i0Var.j0(468356887);
                w wVar2 = (w) i0Var.k(in.swiggy.android.dls.compose.theme.i0.b);
                i0Var.s(false);
                jM1 = wVar2.x1();
                i0Var.s(false);
            } else if (((Boolean) h1VarB.getValue()).booleanValue() && !z7) {
                i0Var.j0(131904042);
                i0Var.j0(468356887);
                w wVar3 = (w) i0Var.k(in.swiggy.android.dls.compose.theme.i0.b);
                i0Var.s(false);
                jM1 = wVar3.j0();
                i0Var.s(false);
            } else if (((Boolean) h1VarB.getValue()).booleanValue() && z7) {
                i0Var.j0(131907234);
                i0Var.j0(468356887);
                w wVar4 = (w) i0Var.k(in.swiggy.android.dls.compose.theme.i0.b);
                i0Var.s(false);
                jM1 = wVar4.x1();
                i0Var.s(false);
            } else {
                i0Var.j0(131908706);
                i0Var.j0(468356887);
                w wVar5 = (w) i0Var.k(in.swiggy.android.dls.compose.theme.i0.b);
                i0Var.s(false);
                jM1 = wVar5.m1();
                i0Var.s(false);
            }
            float fN = in.swiggy.android.widget.clustercard.di.a.n(filterUiSize, filterChipShape, i0Var);
            int dimensionPixelSize = view.getResources().getDimensionPixelSize(in.swiggy.android.dls.h.spacing_xxx_small);
            int i10 = dimensionPixelSize / 2;
            int dimensionPixelSize2 = view.getResources().getDimensionPixelSize(z6 ? in.swiggy.android.dls.h.spacing_xx_small : in.swiggy.android.dls.h.spacing_xxx_small);
            if (z6 && z7) {
                i0Var.j0(131927518);
                i0Var.j0(468356887);
                w wVar6 = (w) i0Var.k(in.swiggy.android.dls.compose.theme.i0.b);
                i4 = dimensionPixelSize2;
                i0Var.s(false);
                jZ = wVar6.X();
                i0Var.s(false);
            } else {
                i4 = dimensionPixelSize2;
                if (z6) {
                    i0Var.j0(131929029);
                    i0Var.j0(468356887);
                    jZ = com.airbnb.lottie.compose.a.a(i0Var, false, (w) i0Var.k(in.swiggy.android.dls.compose.theme.i0.b), false);
                } else if (!((Boolean) h1VarB.getValue()).booleanValue() && z7) {
                    i0Var.j0(131932262);
                    i0Var.j0(468356887);
                    w wVar7 = (w) i0Var.k(in.swiggy.android.dls.compose.theme.i0.b);
                    i0Var.s(false);
                    jZ = wVar7.p();
                    i0Var.s(false);
                } else if (((Boolean) h1VarB.getValue()).booleanValue() && !z7) {
                    i0Var.j0(131935530);
                    i0Var.j0(468356887);
                    w wVar8 = (w) i0Var.k(in.swiggy.android.dls.compose.theme.i0.b);
                    i0Var.s(false);
                    jZ = wVar8.j0();
                    i0Var.s(false);
                } else if (((Boolean) h1VarB.getValue()).booleanValue() && z7) {
                    i0Var.j0(131938730);
                    i0Var.j0(468356887);
                    w wVar9 = (w) i0Var.k(in.swiggy.android.dls.compose.theme.i0.b);
                    i0Var.s(false);
                    jZ = wVar9.j0();
                    i0Var.s(false);
                } else {
                    i0Var.j0(131940456);
                    i0Var.j0(468356887);
                    w wVar10 = (w) i0Var.k(in.swiggy.android.dls.compose.theme.i0.b);
                    i0Var.s(false);
                    jZ = wVar10.Z();
                    i0Var.s(false);
                }
            }
            i0Var.j0(131942365);
            androidx.compose.ui.n nVar = androidx.compose.ui.n.b;
            if (z6) {
                dVar = dVar2;
                i5 = i10;
                i6 = 1849434622;
                hVar2 = hVar5;
                qVarF = com.google.common.util.concurrent.c.y(UIType.DEFAULT, cVar.f44222a, jZ, jM1, i0Var, 6);
                i0Var = i0Var;
            } else {
                dVar = dVar2;
                i5 = i10;
                i6 = 1849434622;
                hVar2 = hVar5;
                qVarF = p.f(p.d(nVar, jZ, androidx.compose.foundation.shape.g.b(fN)), 1.0f, jM1, androidx.compose.foundation.shape.g.b(fN));
            }
            Object objF3 = androidx.compose.ui.unit.a.f(i6, i0Var, false);
            if (objF3 == w0Var) {
                objF3 = t.p(r3);
                i0Var.t0(objF3);
            }
            h1 h1Var3 = (h1) objF3;
            i0Var.s(false);
            i0Var.j0(-1633490746);
            boolean zE = i0Var.e(dimensionPixelSize) | i0Var.e(i5);
            Object objU7 = i0Var.U();
            if (zE || objU7 == w0Var) {
                objU7 = new o(dimensionPixelSize, i5);
                i0Var.t0(objU7);
            }
            o oVar2 = (o) objU7;
            i0Var.s(false);
            z0 z0VarD = r.d(androidx.compose.ui.b.f6879a, false);
            int iHashCode2 = Long.hashCode(i0Var.T);
            androidx.compose.runtime.internal.k kVarM = i0Var.m();
            q qVarD = androidx.compose.ui.j.d(i0Var, qVar);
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
            Function2 function4 = androidx.compose.ui.node.f.f7800j;
            if (i0Var.S) {
                oVar = oVar2;
            } else {
                oVar = oVar2;
                if (!Intrinsics.e(i0Var.U(), Integer.valueOf(iHashCode2))) {
                }
                Function2 function5 = androidx.compose.ui.node.f.f7794d;
                androidx.compose.runtime.j.r(i0Var, qVarD, function5);
                q qVarD2 = in.swiggy.android.feature.logout.a.d(nVar, "dropdown_chip_view_container");
                i0Var.j0(-1224400529);
                boolean zI2 = i0Var.i(hVar2) | i0Var.i(view);
                i7 = i3 & 57344;
                if (i7 == 16384) {
                    z = true;
                } else {
                    z = false;
                }
                z2 = zI2 | z;
                objU = i0Var.U();
                if (!z2 || objU == w0Var) {
                    h hVar6 = hVar2;
                    objU = new androidx.activity.compose.c((Object) hVar6, h1Var, (Object) h1Var3, (Object) view, (Object) haptic, 6);
                    hVar3 = hVar6;
                    h1Var = h1Var;
                    h1Var3 = h1Var3;
                    i0Var.t0(objU);
                } else {
                    hVar3 = hVar2;
                }
                i0Var.s(false);
                q qVarA = androidx.compose.ui.semantics.r.a(qVarD2, (Function1) objU);
                if (z6) {
                    i8 = in.swiggy.android.dls.h.filter_chip_new_height;
                } else {
                    i8 = in.swiggy.android.dls.h.filter_chip_height;
                }
                float fJ = kotlin.jvm.internal.m.j(i0Var, i8);
                if (z6) {
                    i9 = in.swiggy.android.dls.h.filter_chip_new_height;
                } else {
                    i9 = in.swiggy.android.dls.h.filter_chip_height;
                }
                q qVarJ = androidx.compose.animation.o.j(n2.r(qVarA, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, fJ, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, kotlin.jvm.internal.m.j(i0Var, i9), 5), androidx.compose.animation.core.c.i(200, 0, null, 6), 2);
                if (((Boolean) h1Var.getValue()).booleanValue() || ((Number) h1Var3.getValue()).intValue() == 0) {
                    qVarZ = n2.z(nVar, null, 3);
                } else {
                    qVarZ = n2.s(nVar, dVar.n0(((Number) h1Var3.getValue()).intValue() - i4));
                }
                q qVarThen = qVarJ.then(qVarZ).then(qVarF);
                i0Var.j0(-1224400529);
                boolean zI3 = i0Var.i(r20);
                if (i7 == 16384) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                zI = zI3 | z3 | i0Var.i(hVar3);
                objU2 = i0Var.U();
                if (!zI || objU2 == w0Var) {
                    h hVar7 = hVar3;
                    objU2 = new j(h1Var, h1Var3, view, haptic, hVar7, 0);
                    hVar4 = hVar7;
                    i0Var.t0(objU2);
                } else {
                    hVar4 = hVar3;
                }
                i0Var.s(false);
                q qVarM = androidx.compose.foundation.layout.k.m(kotlin.jvm.internal.m.j(i0Var, in.swiggy.android.dls.h.filter_chip_horizontal_padding), in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 2, p.i(qVarThen, lVar, null, true, null, null, (Function0) objU2, 24));
                i2 i2VarA = g2.a(androidx.compose.foundation.layout.k.f3586a, androidx.compose.ui.b.f6888k, i0Var, 48);
                iHashCode = Long.hashCode(i0Var.T);
                androidx.compose.runtime.internal.k kVarM2 = i0Var.m();
                q qVarD3 = androidx.compose.ui.j.d(i0Var, qVarM);
                i0Var.n0();
                if (i0Var.S) {
                    i0Var.l(function0);
                } else {
                    i0Var.w0();
                }
                androidx.compose.runtime.j.r(i0Var, i2VarA, function2);
                androidx.compose.runtime.j.r(i0Var, kVarM2, function3);
                if (i0Var.S || !Intrinsics.e(i0Var.U(), Integer.valueOf(iHashCode))) {
                    defpackage.w.A(iHashCode, i0Var, iHashCode, function4);
                }
                androidx.compose.runtime.j.r(i0Var, qVarD3, function5);
                cVar.b.invoke(i0Var, 0);
                i0Var.j0(-1823691655);
                androidx.compose.ui.graphics.painter.c cVarA0 = com.google.android.play.core.appupdate.b.A0(in.swiggy.android.dls.i.dls_ic_chevron_down_12dp, i0Var, 0);
                if (z7) {
                    i0Var.j0(-1823681328);
                    i0Var.j0(468356887);
                    w wVar11 = (w) i0Var.k(in.swiggy.android.dls.compose.theme.i0.b);
                    i0Var.s(false);
                    jF = wVar11.J();
                    i0Var.s(false);
                } else if (z6) {
                    i0Var.j0(-1823679314);
                    i0Var.j0(468356887);
                    w wVar12 = (w) i0Var.k(in.swiggy.android.dls.compose.theme.i0.b);
                    i0Var.s(false);
                    jF = wVar12.j();
                    i0Var.s(false);
                } else {
                    i0Var.j0(-1823677523);
                    i0Var.j0(468356887);
                    w wVar13 = (w) i0Var.k(in.swiggy.android.dls.compose.theme.i0.b);
                    i0Var.s(false);
                    jF = wVar13.f();
                    i0Var.s(false);
                }
                long j2 = jF;
                i0Var.j0(1043118094);
                d0 d0Var = (d0) i0Var.k(e0.f44707a);
                i0Var.s(false);
                d0Var.getClass();
                k1.b(cVarA0, null, in.swiggy.android.feature.logout.a.d(n2.p(androidx.compose.foundation.layout.k.o(nVar, 8.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 14), 12.0f, 13.0f), "dropdown_chip_chevron"), j2, i0Var, 48, 0);
                i0Var.s(false);
                i0Var.s(true);
                i0Var.j0(634849441);
                if (((Boolean) h1Var.getValue()).booleanValue()) {
                    i0Var.j0(5004770);
                    objU3 = i0Var.U();
                    if (objU3 == w0Var) {
                        z4 = false;
                        objU3 = new k(0, h1Var3);
                        i0Var.t0(objU3);
                    } else {
                        z4 = false;
                    }
                    Function1 function1 = (Function1) objU3;
                    objF = androidx.compose.ui.unit.a.f(5004770, i0Var, z4);
                    if (objF == w0Var) {
                        objF = new androidx.compose.foundation.lazy.o(24, h1Var3);
                        i0Var.t0(objF);
                    }
                    Function0 function6 = (Function0) objF;
                    objF2 = androidx.compose.ui.unit.a.f(5004770, i0Var, z4);
                    if (objF2 == w0Var) {
                        objF2 = new androidx.compose.foundation.lazy.o(25, h1Var);
                        i0Var.t0(objF2);
                    }
                    i0Var.s(z4);
                    i0 i0Var2 = i0Var;
                    c(hVar4, aVar, z6, filterChipShape, oVar, function1, function6, (Function0) objF2, i0Var2, ((i3 << 3) & 7168) | 14352384);
                    i0Var = i0Var2;
                } else {
                    z4 = false;
                }
                i0Var.s(z4);
                i0Var.s(true);
            }
            defpackage.w.A(iHashCode2, i0Var, iHashCode2, function4);
            Function2 function7 = androidx.compose.ui.node.f.f7794d;
            androidx.compose.runtime.j.r(i0Var, qVarD, function7);
            q qVarD4 = in.swiggy.android.feature.logout.a.d(nVar, "dropdown_chip_view_container");
            i0Var.j0(-1224400529);
            boolean zI4 = i0Var.i(hVar2) | i0Var.i(view);
            i7 = i3 & 57344;
            if (i7 == 16384) {
                z = true;
            } else {
                z = false;
            }
            z2 = zI4 | z;
            objU = i0Var.U();
            if (z2) {
                h hVar8 = hVar2;
                objU = new androidx.activity.compose.c((Object) hVar8, h1Var, (Object) h1Var3, (Object) view, (Object) haptic, 6);
                hVar3 = hVar8;
                h1Var = h1Var;
                h1Var3 = h1Var3;
                i0Var.t0(objU);
            } else {
                h hVar9 = hVar2;
                objU = new androidx.activity.compose.c((Object) hVar9, h1Var, (Object) h1Var3, (Object) view, (Object) haptic, 6);
                hVar3 = hVar9;
                h1Var = h1Var;
                h1Var3 = h1Var3;
                i0Var.t0(objU);
            }
            i0Var.s(false);
            q qVarA2 = androidx.compose.ui.semantics.r.a(qVarD4, (Function1) objU);
            if (z6) {
                i8 = in.swiggy.android.dls.h.filter_chip_new_height;
            } else {
                i8 = in.swiggy.android.dls.h.filter_chip_height;
            }
            float fJ2 = kotlin.jvm.internal.m.j(i0Var, i8);
            if (z6) {
                i9 = in.swiggy.android.dls.h.filter_chip_new_height;
            } else {
                i9 = in.swiggy.android.dls.h.filter_chip_height;
            }
            q qVarJ2 = androidx.compose.animation.o.j(n2.r(qVarA2, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, fJ2, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, kotlin.jvm.internal.m.j(i0Var, i9), 5), androidx.compose.animation.core.c.i(200, 0, null, 6), 2);
            if (((Boolean) h1Var.getValue()).booleanValue()) {
                qVarZ = n2.z(nVar, null, 3);
            } else {
                qVarZ = n2.z(nVar, null, 3);
            }
            q qVarThen2 = qVarJ2.then(qVarZ).then(qVarF);
            i0Var.j0(-1224400529);
            boolean zI5 = i0Var.i(r20);
            if (i7 == 16384) {
                z3 = true;
            } else {
                z3 = false;
            }
            zI = zI5 | z3 | i0Var.i(hVar3);
            objU2 = i0Var.U();
            if (zI) {
                h hVar10 = hVar3;
                objU2 = new j(h1Var, h1Var3, view, haptic, hVar10, 0);
                hVar4 = hVar10;
                i0Var.t0(objU2);
            } else {
                h hVar11 = hVar3;
                objU2 = new j(h1Var, h1Var3, view, haptic, hVar11, 0);
                hVar4 = hVar11;
                i0Var.t0(objU2);
            }
            i0Var.s(false);
            q qVarM2 = androidx.compose.foundation.layout.k.m(kotlin.jvm.internal.m.j(i0Var, in.swiggy.android.dls.h.filter_chip_horizontal_padding), in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 2, p.i(qVarThen2, lVar, null, true, null, null, (Function0) objU2, 24));
            i2 i2VarA2 = g2.a(androidx.compose.foundation.layout.k.f3586a, androidx.compose.ui.b.f6888k, i0Var, 48);
            iHashCode = Long.hashCode(i0Var.T);
            androidx.compose.runtime.internal.k kVarM3 = i0Var.m();
            q qVarD5 = androidx.compose.ui.j.d(i0Var, qVarM2);
            i0Var.n0();
            if (i0Var.S) {
                i0Var.l(function0);
            } else {
                i0Var.w0();
            }
            androidx.compose.runtime.j.r(i0Var, i2VarA2, function2);
            androidx.compose.runtime.j.r(i0Var, kVarM3, function3);
            if (i0Var.S) {
                defpackage.w.A(iHashCode, i0Var, iHashCode, function4);
            } else {
                defpackage.w.A(iHashCode, i0Var, iHashCode, function4);
            }
            androidx.compose.runtime.j.r(i0Var, qVarD5, function7);
            cVar.b.invoke(i0Var, 0);
            i0Var.j0(-1823691655);
            androidx.compose.ui.graphics.painter.c cVarA1 = com.google.android.play.core.appupdate.b.A0(in.swiggy.android.dls.i.dls_ic_chevron_down_12dp, i0Var, 0);
            if (z7) {
                i0Var.j0(-1823681328);
                i0Var.j0(468356887);
                w wVar14 = (w) i0Var.k(in.swiggy.android.dls.compose.theme.i0.b);
                i0Var.s(false);
                jF = wVar14.J();
                i0Var.s(false);
            } else if (z6) {
                i0Var.j0(-1823679314);
                i0Var.j0(468356887);
                w wVar15 = (w) i0Var.k(in.swiggy.android.dls.compose.theme.i0.b);
                i0Var.s(false);
                jF = wVar15.j();
                i0Var.s(false);
            } else {
                i0Var.j0(-1823677523);
                i0Var.j0(468356887);
                w wVar16 = (w) i0Var.k(in.swiggy.android.dls.compose.theme.i0.b);
                i0Var.s(false);
                jF = wVar16.f();
                i0Var.s(false);
            }
            long j3 = jF;
            i0Var.j0(1043118094);
            d0 d0Var2 = (d0) i0Var.k(e0.f44707a);
            i0Var.s(false);
            d0Var2.getClass();
            k1.b(cVarA1, null, in.swiggy.android.feature.logout.a.d(n2.p(androidx.compose.foundation.layout.k.o(nVar, 8.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 14), 12.0f, 13.0f), "dropdown_chip_chevron"), j3, i0Var, 48, 0);
            i0Var.s(false);
            i0Var.s(true);
            i0Var.j0(634849441);
            if (((Boolean) h1Var.getValue()).booleanValue()) {
                i0Var.j0(5004770);
                objU3 = i0Var.U();
                if (objU3 == w0Var) {
                    z4 = false;
                    objU3 = new k(0, h1Var3);
                    i0Var.t0(objU3);
                } else {
                    z4 = false;
                }
                Function1 function8 = (Function1) objU3;
                objF = androidx.compose.ui.unit.a.f(5004770, i0Var, z4);
                if (objF == w0Var) {
                    objF = new androidx.compose.foundation.lazy.o(24, h1Var3);
                    i0Var.t0(objF);
                }
                Function0 function9 = (Function0) objF;
                objF2 = androidx.compose.ui.unit.a.f(5004770, i0Var, z4);
                if (objF2 == w0Var) {
                    objF2 = new androidx.compose.foundation.lazy.o(25, h1Var);
                    i0Var.t0(objF2);
                }
                i0Var.s(z4);
                i0 i0Var3 = i0Var;
                c(hVar4, aVar, z6, filterChipShape, oVar, function8, function9, (Function0) objF2, i0Var3, ((i3 << 3) & 7168) | 14352384);
                i0Var = i0Var3;
            } else {
                z4 = false;
            }
            i0Var.s(z4);
            i0Var.s(true);
        }
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new r1(hVar, filterUiSize, filterChipShape, qVar, haptic, i2, 7);
        }
    }

    public static final void c(h hVar, in.swiggy.android.widget.horizontal.menu.item.v2.compose.factory.a aVar, boolean z, FilterChipShape filterChipShape, u uVar, Function1 function1, Function0 function0, Function0 function2, androidx.compose.runtime.m mVar, int i2) {
        int i3;
        Function0 function3;
        n0 n0Var;
        i0 i0Var;
        i0 i0Var2 = (i0) mVar;
        i0Var2.l0(1949083825);
        if ((i2 & 6) == 0) {
            i3 = ((i2 & 8) == 0 ? i0Var2.g(hVar) : i0Var2.i(hVar) ? 4 : 2) | i2;
        } else {
            i3 = i2;
        }
        if ((i2 & 48) == 0) {
            i3 |= (i2 & 64) == 0 ? i0Var2.g(aVar) : i0Var2.i(aVar) ? 32 : 16;
        }
        if ((i2 & 384) == 0) {
            i3 |= i0Var2.h(z) ? 256 : 128;
        }
        if ((i2 & 3072) == 0) {
            i3 |= i0Var2.e(filterChipShape.ordinal()) ? Barcode.FORMAT_PDF417 : 1024;
        }
        if ((i2 & 24576) == 0) {
            i3 |= i0Var2.g(uVar) ? 16384 : 8192;
        }
        if ((196608 & i2) == 0) {
            i3 |= i0Var2.i(function1) ? 131072 : Streams.DEFAULT_BUFFER_SIZE;
        }
        if ((1572864 & i2) == 0) {
            function3 = function0;
            i3 |= i0Var2.i(function3) ? 1048576 : 524288;
        } else {
            function3 = function0;
        }
        if ((12582912 & i2) == 0) {
            i3 |= i0Var2.i(function2) ? 8388608 : 4194304;
        }
        int i4 = i3;
        if ((4793491 & i4) == 4793490 && i0Var2.I()) {
            i0Var2.c0();
            i0Var = i0Var2;
        } else {
            i0Var2.j0(1849434622);
            Object objU = i0Var2.U();
            w0 w0Var = androidx.compose.runtime.l.f6605a;
            Object obj = objU;
            if (objU == w0Var) {
                n0 n0Var2 = new n0(Boolean.valueOf(!z));
                n0Var2.x(Boolean.TRUE);
                i0Var2.t0(n0Var2);
                obj = n0Var2;
            }
            n0 n0Var3 = (n0) obj;
            i0Var2.s(false);
            Boolean boolValueOf = Boolean.valueOf(n0Var3.w());
            Object value = ((w2) n0Var3.f2599c).getValue();
            i0Var2.j0(-1633490746);
            int i5 = i4 & 29360128;
            boolean zI = i0Var2.i(n0Var3) | (i5 == 8388608);
            Object objU2 = i0Var2.U();
            if (zI || objU2 == w0Var) {
                objU2 = new DropdownChipKt$DropdownPopupHost$1$1(n0Var3, function2, null);
                i0Var2.t0(objU2);
            }
            i0Var2.s(false);
            androidx.compose.runtime.j.i(boolValueOf, value, (Function2) objU2, i0Var2);
            i0Var2.j0(-1224400529);
            boolean zI2 = i0Var2.i(n0Var3) | ((i4 & 896) == 256) | ((3670016 & i4) == 1048576) | (i5 == 8388608);
            Object objU3 = i0Var2.U();
            if (zI2 || objU3 == w0Var) {
                qa qaVar = new qa(z, n0Var3, function3, function2, 3);
                n0Var = n0Var3;
                i0Var2.t0(qaVar);
                objU3 = qaVar;
            } else {
                n0Var = n0Var3;
            }
            Function0 function4 = (Function0) objU3;
            i0Var2.s(false);
            i0 i0Var3 = i0Var2;
            androidx.compose.ui.window.f.a(uVar, function4, new v(6), androidx.compose.runtime.internal.g.d(-1517742385, new m(n0Var, z, function1, hVar, aVar, filterChipShape, function4), i0Var2), i0Var3, ((i4 >> 12) & 14) | 3456, 0);
            i0Var = i0Var3;
        }
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new androidx.compose.foundation.lazy.b(hVar, aVar, z, filterChipShape, uVar, function1, function0, function2, i2);
        }
    }
}
