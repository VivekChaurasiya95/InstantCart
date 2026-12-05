package com.swiggy.android.dw.renderer.compose.view;

import android.graphics.DashPathEffect;
import androidx.compose.animation.f0;
import androidx.compose.animation.g0;
import androidx.compose.foundation.layout.i2;
import androidx.compose.foundation.layout.n2;
import androidx.compose.foundation.layout.r1;
import androidx.compose.foundation.layout.z2;
import androidx.compose.foundation.lazy.layout.c0;
import androidx.compose.foundation.lazy.layout.y0;
import androidx.compose.runtime.h1;
import androidx.compose.runtime.i0;
import androidx.compose.runtime.w0;
import androidx.compose.runtime.w2;
import androidx.compose.runtime.y1;
import androidx.compose.ui.input.pointer.PointerInputEventHandler;
import androidx.compose.ui.layout.j1;
import androidx.compose.ui.layout.z0;
import androidx.compose.ui.platform.i1;
import com.google.mlkit.common.MlKitException;
import com.google.mlkit.vision.barcode.common.Barcode;
import com.swiggy.android.dw.schema.model.v2.b0;
import com.swiggy.android.dw.schema.model.v2.g1;
import com.swiggy.android.dw.schema.model.v2.k0;
import com.swiggy.android.dw.schema.model.v2.k1;
import com.swiggy.android.dw.schema.properties.Icon;
import com.swiggy.android.dw.schema.properties.b3;
import com.swiggy.android.dw.schema.properties.f2;
import com.swiggy.android.dw.schema.properties.g2;
import com.swiggy.android.dw.schema.properties.g3;
import com.swiggy.android.dw.schema.properties.h3;
import com.swiggy.android.dw.schema.properties.k3;
import com.swiggy.android.dw.schema.properties.m7;
import com.swiggy.android.dw.schema.properties.s3;
import com.swiggy.android.dw.schema.properties.v3;
import com.swiggy.android.dw.schema.properties.x2;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: classes4.dex */
public abstract class y {
    public static final void a(com.swiggy.android.dw.schema.model.v2.o oVar, com.swiggy.android.dw.schema.model.v2.w wVar, androidx.compose.ui.q qVar, androidx.compose.runtime.m mVar, int i2) {
        oVar.getClass();
        qVar.getClass();
        i0 i0Var = (i0) mVar;
        i0Var.l0(-253567934);
        int i3 = (i0Var.i(oVar) ? 4 : 2) | i2 | (i0Var.i(wVar) ? 32 : 16) | (i0Var.g(qVar) ? 256 : 128);
        if (i0Var.Z(i3 & 1, (i3 & 147) != 146)) {
            com.swiggy.android.dw.renderer.compose.h hVar = (com.swiggy.android.dw.renderer.compose.h) i0Var.k(com.swiggy.android.dw.renderer.compose.c.f25494a);
            k1 k1Var = oVar.f26076c;
            Icon icon = oVar.f26077d;
            if (!k1Var.f26057h || icon == null) {
                i0Var.j0(804425728);
            } else {
                i0Var.j0(805409792);
                int i4 = (i3 >> 3) & 112;
                int i5 = i3 << 6;
                androidx.compose.ui.q qVarB = com.swiggy.android.dw.renderer.compose.behaviour.b.b(hVar, qVar, oVar, i0Var, (i5 & 7168) | i4 | (i5 & 896));
                i0Var.j0(805532521);
                androidx.compose.ui.graphics.painter.c cVarS = in.swiggy.android.restaurantlistingpage.repeatitems.e.s(icon, i0Var);
                i0Var.s(false);
                if (cVarS != null) {
                    i0Var.j0(805591700);
                    g2 g2Var = oVar.f26078e;
                    g2Var.getClass();
                    if (!(g2Var instanceof f2)) {
                        androidx.work.impl.model.p.j();
                        return;
                    } else {
                        androidx.compose.material3.f.a(cVarS, null, qVarB, in.swiggy.android.notificationkit.processors.b.B(((f2) g2Var).b), i0Var, 56);
                        i0Var.s(false);
                    }
                } else {
                    i0Var.j0(805825719);
                    androidx.compose.foundation.layout.r.a(qVarB, i0Var, 0);
                    i0Var.s(false);
                }
            }
            i0Var.s(false);
        } else {
            i0Var.c0();
        }
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new androidx.compose.foundation.j(i2, 7, qVar, oVar, wVar);
        }
    }

    public static final void b(b0 b0Var, com.swiggy.android.dw.schema.model.v2.w wVar, androidx.compose.ui.q qVar, androidx.compose.runtime.m mVar, int i2) {
        b0Var.getClass();
        i0 i0Var = (i0) mVar;
        i0Var.l0(-569087481);
        int i3 = (i0Var.i(b0Var) ? 4 : 2) | i2 | (i0Var.i(wVar) ? 32 : 16) | (i0Var.g(qVar) ? 256 : 128);
        if (i0Var.Z(i3 & 1, (i3 & 147) != 146)) {
            if (b0Var.f26004c.f26057h) {
                i0Var.j0(-1449041607);
                int i4 = (i3 >> 3) & 112;
                int i5 = i3 << 6;
                androidx.compose.ui.q qVarB = com.swiggy.android.dw.renderer.compose.behaviour.b.b((com.swiggy.android.dw.renderer.compose.h) i0Var.k(com.swiggy.android.dw.renderer.compose.c.f25494a), qVar, b0Var, i0Var, (i5 & 7168) | i4 | (i5 & 896));
                h3 h3Var = b0Var.f26007f;
                h3Var.getClass();
                if (!(h3Var instanceof g3)) {
                    androidx.work.impl.model.p.j();
                    return;
                }
                long jB = in.swiggy.android.notificationkit.processors.b.B(((g3) h3Var).b);
                boolean zI = i0Var.i(b0Var) | i0Var.f(jB);
                Object objU = i0Var.U();
                if (zI || objU == androidx.compose.runtime.l.f6605a) {
                    objU = new c0(b0Var, jB, 2);
                    i0Var.t0(objU);
                }
                androidx.compose.foundation.f2.c(qVarB, (Function1) objU, i0Var, 0);
            } else {
                i0Var.j0(-1450197349);
            }
            i0Var.s(false);
        } else {
            i0Var.c0();
        }
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new androidx.compose.foundation.j(i2, 8, qVar, b0Var, wVar);
        }
    }

    public static final void c(int i2, androidx.compose.runtime.m mVar, androidx.compose.ui.q qVar, Function0 function0, boolean z) {
        androidx.compose.ui.q qVar2;
        i0 i0Var = (i0) mVar;
        i0Var.l0(-788576953);
        int i3 = i2 | (i0Var.h(z) ? 4 : 2) | (i0Var.i(function0) ? 32 : 16) | 384;
        if (i0Var.Z(i3 & 1, (i3 & 147) != 146)) {
            androidx.compose.ui.graphics.painter.c cVarS = in.swiggy.android.restaurantlistingpage.repeatitems.e.s(z ? Icon.UNMUTE_16 : Icon.MUTE_16, i0Var);
            Object objU = i0Var.U();
            if (objU == androidx.compose.runtime.l.f6605a) {
                objU = androidx.camera.camera2.internal.l.e(i0Var);
            }
            androidx.compose.foundation.interaction.l lVar = (androidx.compose.foundation.interaction.l) objU;
            androidx.compose.foundation.shape.f fVar = androidx.compose.foundation.shape.g.f4514a;
            androidx.compose.ui.n nVar = androidx.compose.ui.n.b;
            androidx.compose.ui.q qVarL = androidx.compose.foundation.layout.k.l(androidx.compose.foundation.p.i(androidx.compose.foundation.p.d(androidx.compose.ui.draw.n.a(nVar, fVar), androidx.compose.ui.graphics.a0.c(0.5f, androidx.compose.ui.graphics.a0.b, 14), androidx.compose.ui.graphics.i0.b), lVar, null, false, null, null, function0, 28), 12.0f, 8.0f);
            z0 z0VarD = androidx.compose.foundation.layout.r.d(androidx.compose.ui.b.f6882e, false);
            int iHashCode = Long.hashCode(i0Var.T);
            androidx.compose.runtime.internal.k kVarM = i0Var.m();
            androidx.compose.ui.q qVarD = androidx.compose.ui.j.d(i0Var, qVarL);
            androidx.compose.ui.node.g.N0.getClass();
            Function0 function1 = androidx.compose.ui.node.f.b;
            i0Var.n0();
            if (i0Var.S) {
                i0Var.l(function1);
            } else {
                i0Var.w0();
            }
            androidx.compose.runtime.j.r(i0Var, z0VarD, androidx.compose.ui.node.f.f7797g);
            androidx.compose.runtime.j.r(i0Var, kVarM, androidx.compose.ui.node.f.f7796f);
            androidx.compose.runtime.j.r(i0Var, Integer.valueOf(iHashCode), androidx.compose.ui.node.f.f7800j);
            androidx.compose.runtime.j.q(i0Var, androidx.compose.ui.node.f.f7801k);
            androidx.compose.runtime.j.r(i0Var, qVarD, androidx.compose.ui.node.f.f7794d);
            String str = z ? "Unmute" : "Mute";
            androidx.compose.material3.f.a(cVarS, str, n2.o(nVar, 16.0f), androidx.compose.ui.graphics.a0.f7009e, i0Var, 3464);
            i0Var.s(true);
            qVar2 = nVar;
        } else {
            i0Var.c0();
            qVar2 = qVar;
        }
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new r(z, function0, qVar2, i2, 0);
        }
    }

    public static final void d(int i2, androidx.compose.runtime.m mVar, androidx.compose.ui.q qVar, Function0 function0, boolean z) {
        androidx.compose.ui.q qVar2;
        i0 i0Var = (i0) mVar;
        i0Var.l0(2068981154);
        int i3 = i2 | (i0Var.h(z) ? 4 : 2) | (i0Var.i(function0) ? 32 : 16) | 384;
        if (i0Var.Z(i3 & 1, (i3 & 147) != 146)) {
            androidx.compose.ui.graphics.painter.c cVarS = in.swiggy.android.restaurantlistingpage.repeatitems.e.s(z ? Icon.PAUSE_20 : Icon.PLAY_20, i0Var);
            Object objU = i0Var.U();
            if (objU == androidx.compose.runtime.l.f6605a) {
                objU = androidx.camera.camera2.internal.l.e(i0Var);
            }
            androidx.compose.ui.n nVar = androidx.compose.ui.n.b;
            androidx.compose.ui.q qVarI = androidx.compose.foundation.p.i(androidx.compose.foundation.p.d(androidx.compose.ui.draw.n.a(n2.o(nVar, 48.0f), androidx.compose.foundation.shape.g.f4514a), androidx.compose.ui.graphics.a0.c(0.5f, androidx.compose.ui.graphics.a0.b, 14), androidx.compose.ui.graphics.i0.b), (androidx.compose.foundation.interaction.l) objU, null, false, null, null, function0, 28);
            z0 z0VarD = androidx.compose.foundation.layout.r.d(androidx.compose.ui.b.f6882e, false);
            int iHashCode = Long.hashCode(i0Var.T);
            androidx.compose.runtime.internal.k kVarM = i0Var.m();
            androidx.compose.ui.q qVarD = androidx.compose.ui.j.d(i0Var, qVarI);
            androidx.compose.ui.node.g.N0.getClass();
            Function0 function1 = androidx.compose.ui.node.f.b;
            i0Var.n0();
            if (i0Var.S) {
                i0Var.l(function1);
            } else {
                i0Var.w0();
            }
            androidx.compose.runtime.j.r(i0Var, z0VarD, androidx.compose.ui.node.f.f7797g);
            androidx.compose.runtime.j.r(i0Var, kVarM, androidx.compose.ui.node.f.f7796f);
            androidx.compose.runtime.j.r(i0Var, Integer.valueOf(iHashCode), androidx.compose.ui.node.f.f7800j);
            androidx.compose.runtime.j.q(i0Var, androidx.compose.ui.node.f.f7801k);
            androidx.compose.runtime.j.r(i0Var, qVarD, androidx.compose.ui.node.f.f7794d);
            String str = z ? "Pause" : "Play";
            androidx.compose.material3.f.a(cVarS, str, n2.o(nVar, 20.0f), androidx.compose.ui.graphics.a0.f7009e, i0Var, 3464);
            i0Var.s(true);
            qVar2 = nVar;
        } else {
            i0Var.c0();
            qVar2 = qVar;
        }
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new r(z, function0, qVar2, i2, 1);
        }
    }

    public static final void e(k0 k0Var, com.swiggy.android.dw.schema.model.v2.w wVar, androidx.compose.ui.q qVar, androidx.compose.runtime.m mVar, int i2) {
        k0Var.getClass();
        qVar.getClass();
        i0 i0Var = (i0) mVar;
        i0Var.l0(801303933);
        int i3 = (i0Var.i(k0Var) ? 4 : 2) | i2 | (i0Var.i(wVar) ? 32 : 16) | (i0Var.g(qVar) ? 256 : 128);
        if (i0Var.Z(i3 & 1, (i3 & 147) != 146)) {
            com.swiggy.android.dw.renderer.compose.h hVar = (com.swiggy.android.dw.renderer.compose.h) i0Var.k(com.swiggy.android.dw.renderer.compose.c.f25494a);
            if (k0Var.f26049c.f26057h) {
                i0Var.j0(217455976);
                int i4 = i3 << 6;
                androidx.compose.ui.q qVarB = com.swiggy.android.dw.renderer.compose.behaviour.b.b(hVar, qVar, k0Var, i0Var, ((i3 >> 3) & 112) | (i4 & 896) | (i4 & 7168));
                z0 z0VarD = androidx.compose.foundation.layout.r.d(androidx.compose.ui.b.f6879a, false);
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
                androidx.compose.runtime.j.r(i0Var, z0VarD, androidx.compose.ui.node.f.f7797g);
                androidx.compose.runtime.j.r(i0Var, kVarM, androidx.compose.ui.node.f.f7796f);
                androidx.compose.runtime.j.r(i0Var, Integer.valueOf(iHashCode), androidx.compose.ui.node.f.f7800j);
                androidx.compose.runtime.j.q(i0Var, androidx.compose.ui.node.f.f7801k);
                androidx.compose.runtime.j.r(i0Var, qVarD, androidx.compose.ui.node.f.f7794d);
                hVar.a(k0Var, i0Var, i3 & 14);
                i0Var.s(true);
            } else {
                i0Var.j0(216775557);
            }
            i0Var.s(false);
        } else {
            i0Var.c0();
        }
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new androidx.compose.foundation.j(i2, 10, qVar, k0Var, wVar);
        }
    }

    public static final void f(com.swiggy.android.dw.renderer.compose.h hVar, g1 g1Var, int i2, int i3, androidx.compose.ui.q qVar, androidx.compose.runtime.m mVar, int i4) {
        androidx.compose.ui.q qVar2;
        String strB;
        i0 i0Var = (i0) mVar;
        i0Var.l0(-478869838);
        int i5 = i4 | (i0Var.i(hVar) ? 4 : 2) | (i0Var.i(g1Var) ? 32 : 16) | (i0Var.e(i2) ? 256 : 128) | (i0Var.e(i3) ? Barcode.FORMAT_PDF417 : 1024);
        if (i0Var.Z(i5 & 1, (i5 & 9363) != 9362)) {
            x2 x2Var = g1Var.f26028e;
            if (x2Var == null) {
                i0Var.j0(1870215947);
                i0Var.s(false);
                strB = null;
            } else {
                i0Var.j0(1870215948);
                strB = hVar.b(x2Var, i2, i3, i0Var, ((i5 >> 3) & 1008) | ((i5 << 9) & 7168));
                i0Var.s(false);
            }
            if (strB == null || StringsKt.T(strB)) {
                qVar2 = qVar;
                i0Var.j0(1863489072);
            } else {
                i0Var.j0(1870338739);
                String strO = androidx.camera.camera2.internal.l.o(g1Var.b, "_thumbnail");
                k1 k1Var = g1Var.f26026c;
                qVar2 = qVar;
                a.b(new com.swiggy.android.dw.schema.model.v2.r(strO, new k1(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, k1Var.f26052c, k1Var.f26053d, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, false, null, null, null, 0, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, null, null, null, null, null, null, null, 2097139), g1Var.f26028e, g1Var.f26029f, (b3) null, 48), null, qVar2, i0Var, 432);
            }
            i0Var.s(false);
        } else {
            qVar2 = qVar;
            i0Var.c0();
        }
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new y0(hVar, g1Var, i2, i3, qVar2, i4);
        }
    }

    public static final void g(g1 g1Var, final o oVar, androidx.compose.ui.q qVar, androidx.compose.runtime.m mVar, int i2) {
        int i3;
        androidx.compose.ui.q qVarI;
        i0 i0Var = (i0) mVar;
        i0Var.l0(555677810);
        if ((i2 & 6) == 0) {
            i3 = (i0Var.i(g1Var) ? 4 : 2) | i2;
        } else {
            i3 = i2;
        }
        if ((i2 & 48) == 0) {
            i3 |= i0Var.g(oVar) ? 32 : 16;
        }
        if ((i2 & 384) == 0) {
            i3 |= i0Var.g(qVar) ? 256 : 128;
        }
        if (i0Var.Z(i3 & 1, (i3 & 147) != 146)) {
            Object objU = i0Var.U();
            w0 w0Var = androidx.compose.runtime.l.f6605a;
            if (objU == w0Var) {
                objU = androidx.compose.runtime.t.p(Boolean.FALSE);
                i0Var.t0(objU);
            }
            h1 h1Var = (h1) objU;
            Object objU2 = i0Var.U();
            if (objU2 == w0Var) {
                objU2 = androidx.camera.camera2.internal.l.e(i0Var);
            }
            androidx.compose.foundation.interaction.l lVar = (androidx.compose.foundation.interaction.l) objU2;
            Boolean bool = (Boolean) h1Var.getValue();
            bool.booleanValue();
            Object objU3 = i0Var.U();
            if (objU3 == w0Var) {
                objU3 = new VideoViewKt$VideoControlsOverlay$1$1(h1Var, null);
                i0Var.t0(objU3);
            }
            androidx.compose.runtime.j.g(i0Var, bool, (Function2) objU3);
            m7 m7Var = g1Var.f26032i;
            boolean z = g1Var.n;
            m7 m7Var2 = g1Var.f26034k;
            m7 m7Var3 = g1Var.f26033j;
            boolean z2 = m7Var.b || m7Var3.b || m7Var2.b;
            androidx.compose.ui.n nVar = androidx.compose.ui.n.b;
            if (z || z2) {
                i0Var.j0(1394474016);
                Object objU4 = i0Var.U();
                if (objU4 == w0Var) {
                    objU4 = new androidx.compose.foundation.lazy.o(7, h1Var);
                    i0Var.t0(objU4);
                }
                qVarI = androidx.compose.foundation.p.i(nVar, lVar, null, false, null, null, (Function0) objU4, 28);
                i0Var.s(false);
            } else {
                i0Var.j0(1394742848);
                i0Var.s(false);
                qVarI = nVar;
            }
            androidx.compose.ui.q qVarThen = qVar.then(qVarI);
            z0 z0VarD = androidx.compose.foundation.layout.r.d(androidx.compose.ui.b.f6879a, false);
            int iHashCode = Long.hashCode(i0Var.T);
            androidx.compose.runtime.internal.k kVarM = i0Var.m();
            androidx.compose.ui.q qVarD = androidx.compose.ui.j.d(i0Var, qVarThen);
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
            final int i4 = 0;
            androidx.compose.animation.o.d(((Boolean) h1Var.getValue()).booleanValue() && z, n2.f3607c, androidx.compose.animation.c0.e(androidx.compose.animation.core.c.i(in.swiggy.android.tejas.r.ERROR_CODE_BAD_REQUEST, 0, null, 6), 2), androidx.compose.animation.c0.f(androidx.compose.animation.core.c.i(MlKitException.LOW_LIGHT_AUTO_EXPOSURE_COMPUTATION_FAILURE, 0, null, 6), 2), null, a.b, i0Var, 200112, 16);
            m7 m7Var4 = g1Var.f26032i;
            boolean z3 = (m7Var4.f26224a || (m7Var4.b && ((Boolean) h1Var.getValue()).booleanValue())) && !((Boolean) ((w2) oVar.f25646e).getValue()).booleanValue();
            f0 f0VarE = androidx.compose.animation.c0.e(androidx.compose.animation.core.c.i(in.swiggy.android.tejas.r.ERROR_CODE_BAD_REQUEST, 0, null, 6), 2);
            g0 g0VarF = androidx.compose.animation.c0.f(androidx.compose.animation.core.c.i(MlKitException.LOW_LIGHT_AUTO_EXPOSURE_COMPUTATION_FAILURE, 0, null, 6), 2);
            androidx.compose.ui.g gVar = androidx.compose.ui.b.f6882e;
            androidx.compose.foundation.layout.w wVar = androidx.compose.foundation.layout.w.f3660a;
            androidx.compose.animation.o.d(z3, wVar.a(nVar, gVar), f0VarE, g0VarF, null, androidx.compose.runtime.internal.g.d(588596605, new kotlin.jvm.functions.c() { // from class: com.swiggy.android.dw.renderer.compose.view.v
                @Override // kotlin.jvm.functions.c
                public final Object invoke(Object obj, Object obj2, Object obj3) {
                    int i5 = i4;
                    final int i6 = 0;
                    w0 w0Var2 = androidx.compose.runtime.l.f6605a;
                    final o oVar2 = oVar;
                    androidx.compose.animation.p pVar = (androidx.compose.animation.p) obj;
                    androidx.compose.runtime.m mVar2 = (androidx.compose.runtime.m) obj2;
                    ((Integer) obj3).getClass();
                    switch (i5) {
                        case 0:
                            pVar.getClass();
                            boolean zBooleanValue = ((Boolean) ((w2) oVar2.f25643a).getValue()).booleanValue();
                            i0 i0Var2 = (i0) mVar2;
                            boolean zG = i0Var2.g(oVar2);
                            Object objU5 = i0Var2.U();
                            if (zG || objU5 == w0Var2) {
                                objU5 = new Function0() { // from class: com.swiggy.android.dw.renderer.compose.view.q
                                    @Override // kotlin.jvm.functions.Function0
                                    public final Object invoke() {
                                        int i7 = i6;
                                        o oVar3 = oVar2;
                                        switch (i7) {
                                            case 0:
                                                oVar3.b(!((Boolean) ((w2) oVar3.f25643a).getValue()).booleanValue());
                                                break;
                                            default:
                                                h1 h1Var2 = oVar3.b;
                                                ((w2) h1Var2).setValue(Boolean.valueOf(!((Boolean) ((w2) h1Var2).getValue()).booleanValue()));
                                                oVar3.f25650i.j(((Boolean) ((w2) h1Var2).getValue()).booleanValue() ? in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO : 1.0f);
                                                break;
                                        }
                                        return Unit.f87273a;
                                    }
                                };
                                i0Var2.t0(objU5);
                            }
                            y.d(0, i0Var2, null, (Function0) objU5, zBooleanValue);
                            break;
                        case 1:
                            pVar.getClass();
                            boolean zBooleanValue2 = ((Boolean) ((w2) oVar2.b).getValue()).booleanValue();
                            i0 i0Var3 = (i0) mVar2;
                            boolean zG2 = i0Var3.g(oVar2);
                            Object objU6 = i0Var3.U();
                            if (zG2 || objU6 == w0Var2) {
                                final int i7 = 1;
                                objU6 = new Function0() { // from class: com.swiggy.android.dw.renderer.compose.view.q
                                    @Override // kotlin.jvm.functions.Function0
                                    public final Object invoke() {
                                        int i8 = i7;
                                        o oVar3 = oVar2;
                                        switch (i8) {
                                            case 0:
                                                oVar3.b(!((Boolean) ((w2) oVar3.f25643a).getValue()).booleanValue());
                                                break;
                                            default:
                                                h1 h1Var2 = oVar3.b;
                                                ((w2) h1Var2).setValue(Boolean.valueOf(!((Boolean) ((w2) h1Var2).getValue()).booleanValue()));
                                                oVar3.f25650i.j(((Boolean) ((w2) h1Var2).getValue()).booleanValue() ? in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO : 1.0f);
                                                break;
                                        }
                                        return Unit.f87273a;
                                    }
                                };
                                i0Var3.t0(objU6);
                            }
                            y.c(0, i0Var3, null, (Function0) objU6, zBooleanValue2);
                            break;
                        default:
                            pVar.getClass();
                            long jI = oVar2.f25644c.i();
                            long jI2 = oVar2.f25645d.i();
                            i0 i0Var4 = (i0) mVar2;
                            boolean zG3 = i0Var4.g(oVar2);
                            Object objU7 = i0Var4.U();
                            if (zG3 || objU7 == w0Var2) {
                                objU7 = new coil3.disk.a(oVar2, 5);
                                i0Var4.t0(objU7);
                            }
                            y.h(jI, jI2, (Function1) objU7, n2.e(androidx.compose.ui.n.b, 1.0f), i0Var4, 3072);
                            break;
                    }
                    return Unit.f87273a;
                }
            }, i0Var), i0Var, 200064, 16);
            final int i5 = 1;
            androidx.compose.animation.o.d(m7Var3.f26224a || (m7Var3.b && ((Boolean) h1Var.getValue()).booleanValue()), androidx.compose.foundation.layout.k.k(wVar.a(nVar, androidx.compose.ui.b.f6880c), 8.0f), androidx.compose.animation.c0.e(androidx.compose.animation.core.c.i(in.swiggy.android.tejas.r.ERROR_CODE_BAD_REQUEST, 0, null, 6), 2), androidx.compose.animation.c0.f(androidx.compose.animation.core.c.i(MlKitException.LOW_LIGHT_AUTO_EXPOSURE_COMPUTATION_FAILURE, 0, null, 6), 2), null, androidx.compose.runtime.internal.g.d(1350477916, new kotlin.jvm.functions.c() { // from class: com.swiggy.android.dw.renderer.compose.view.v
                @Override // kotlin.jvm.functions.c
                public final Object invoke(Object obj, Object obj2, Object obj3) {
                    int i6 = i5;
                    final int i7 = 0;
                    w0 w0Var2 = androidx.compose.runtime.l.f6605a;
                    final o oVar2 = oVar;
                    androidx.compose.animation.p pVar = (androidx.compose.animation.p) obj;
                    androidx.compose.runtime.m mVar2 = (androidx.compose.runtime.m) obj2;
                    ((Integer) obj3).getClass();
                    switch (i6) {
                        case 0:
                            pVar.getClass();
                            boolean zBooleanValue = ((Boolean) ((w2) oVar2.f25643a).getValue()).booleanValue();
                            i0 i0Var2 = (i0) mVar2;
                            boolean zG = i0Var2.g(oVar2);
                            Object objU5 = i0Var2.U();
                            if (zG || objU5 == w0Var2) {
                                objU5 = new Function0() { // from class: com.swiggy.android.dw.renderer.compose.view.q
                                    @Override // kotlin.jvm.functions.Function0
                                    public final Object invoke() {
                                        int i8 = i7;
                                        o oVar3 = oVar2;
                                        switch (i8) {
                                            case 0:
                                                oVar3.b(!((Boolean) ((w2) oVar3.f25643a).getValue()).booleanValue());
                                                break;
                                            default:
                                                h1 h1Var2 = oVar3.b;
                                                ((w2) h1Var2).setValue(Boolean.valueOf(!((Boolean) ((w2) h1Var2).getValue()).booleanValue()));
                                                oVar3.f25650i.j(((Boolean) ((w2) h1Var2).getValue()).booleanValue() ? in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO : 1.0f);
                                                break;
                                        }
                                        return Unit.f87273a;
                                    }
                                };
                                i0Var2.t0(objU5);
                            }
                            y.d(0, i0Var2, null, (Function0) objU5, zBooleanValue);
                            break;
                        case 1:
                            pVar.getClass();
                            boolean zBooleanValue2 = ((Boolean) ((w2) oVar2.b).getValue()).booleanValue();
                            i0 i0Var3 = (i0) mVar2;
                            boolean zG2 = i0Var3.g(oVar2);
                            Object objU6 = i0Var3.U();
                            if (zG2 || objU6 == w0Var2) {
                                final int i8 = 1;
                                objU6 = new Function0() { // from class: com.swiggy.android.dw.renderer.compose.view.q
                                    @Override // kotlin.jvm.functions.Function0
                                    public final Object invoke() {
                                        int i9 = i8;
                                        o oVar3 = oVar2;
                                        switch (i9) {
                                            case 0:
                                                oVar3.b(!((Boolean) ((w2) oVar3.f25643a).getValue()).booleanValue());
                                                break;
                                            default:
                                                h1 h1Var2 = oVar3.b;
                                                ((w2) h1Var2).setValue(Boolean.valueOf(!((Boolean) ((w2) h1Var2).getValue()).booleanValue()));
                                                oVar3.f25650i.j(((Boolean) ((w2) h1Var2).getValue()).booleanValue() ? in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO : 1.0f);
                                                break;
                                        }
                                        return Unit.f87273a;
                                    }
                                };
                                i0Var3.t0(objU6);
                            }
                            y.c(0, i0Var3, null, (Function0) objU6, zBooleanValue2);
                            break;
                        default:
                            pVar.getClass();
                            long jI = oVar2.f25644c.i();
                            long jI2 = oVar2.f25645d.i();
                            i0 i0Var4 = (i0) mVar2;
                            boolean zG3 = i0Var4.g(oVar2);
                            Object objU7 = i0Var4.U();
                            if (zG3 || objU7 == w0Var2) {
                                objU7 = new coil3.disk.a(oVar2, 5);
                                i0Var4.t0(objU7);
                            }
                            y.h(jI, jI2, (Function1) objU7, n2.e(androidx.compose.ui.n.b, 1.0f), i0Var4, 3072);
                            break;
                    }
                    return Unit.f87273a;
                }
            }, i0Var), i0Var, 200064, 16);
            final int i6 = 2;
            androidx.compose.animation.o.d(m7Var2.f26224a || (m7Var2.b && ((Boolean) h1Var.getValue()).booleanValue()), androidx.compose.foundation.layout.k.k(wVar.a(nVar, androidx.compose.ui.b.f6885h), 8.0f), androidx.compose.animation.c0.e(androidx.compose.animation.core.c.i(in.swiggy.android.tejas.r.ERROR_CODE_BAD_REQUEST, 0, null, 6), 2), androidx.compose.animation.c0.f(androidx.compose.animation.core.c.i(MlKitException.LOW_LIGHT_AUTO_EXPOSURE_COMPUTATION_FAILURE, 0, null, 6), 2), null, androidx.compose.runtime.internal.g.d(2112359227, new kotlin.jvm.functions.c() { // from class: com.swiggy.android.dw.renderer.compose.view.v
                @Override // kotlin.jvm.functions.c
                public final Object invoke(Object obj, Object obj2, Object obj3) {
                    int i7 = i6;
                    final int i8 = 0;
                    w0 w0Var2 = androidx.compose.runtime.l.f6605a;
                    final o oVar2 = oVar;
                    androidx.compose.animation.p pVar = (androidx.compose.animation.p) obj;
                    androidx.compose.runtime.m mVar2 = (androidx.compose.runtime.m) obj2;
                    ((Integer) obj3).getClass();
                    switch (i7) {
                        case 0:
                            pVar.getClass();
                            boolean zBooleanValue = ((Boolean) ((w2) oVar2.f25643a).getValue()).booleanValue();
                            i0 i0Var2 = (i0) mVar2;
                            boolean zG = i0Var2.g(oVar2);
                            Object objU5 = i0Var2.U();
                            if (zG || objU5 == w0Var2) {
                                objU5 = new Function0() { // from class: com.swiggy.android.dw.renderer.compose.view.q
                                    @Override // kotlin.jvm.functions.Function0
                                    public final Object invoke() {
                                        int i9 = i8;
                                        o oVar3 = oVar2;
                                        switch (i9) {
                                            case 0:
                                                oVar3.b(!((Boolean) ((w2) oVar3.f25643a).getValue()).booleanValue());
                                                break;
                                            default:
                                                h1 h1Var2 = oVar3.b;
                                                ((w2) h1Var2).setValue(Boolean.valueOf(!((Boolean) ((w2) h1Var2).getValue()).booleanValue()));
                                                oVar3.f25650i.j(((Boolean) ((w2) h1Var2).getValue()).booleanValue() ? in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO : 1.0f);
                                                break;
                                        }
                                        return Unit.f87273a;
                                    }
                                };
                                i0Var2.t0(objU5);
                            }
                            y.d(0, i0Var2, null, (Function0) objU5, zBooleanValue);
                            break;
                        case 1:
                            pVar.getClass();
                            boolean zBooleanValue2 = ((Boolean) ((w2) oVar2.b).getValue()).booleanValue();
                            i0 i0Var3 = (i0) mVar2;
                            boolean zG2 = i0Var3.g(oVar2);
                            Object objU6 = i0Var3.U();
                            if (zG2 || objU6 == w0Var2) {
                                final int i9 = 1;
                                objU6 = new Function0() { // from class: com.swiggy.android.dw.renderer.compose.view.q
                                    @Override // kotlin.jvm.functions.Function0
                                    public final Object invoke() {
                                        int i10 = i9;
                                        o oVar3 = oVar2;
                                        switch (i10) {
                                            case 0:
                                                oVar3.b(!((Boolean) ((w2) oVar3.f25643a).getValue()).booleanValue());
                                                break;
                                            default:
                                                h1 h1Var2 = oVar3.b;
                                                ((w2) h1Var2).setValue(Boolean.valueOf(!((Boolean) ((w2) h1Var2).getValue()).booleanValue()));
                                                oVar3.f25650i.j(((Boolean) ((w2) h1Var2).getValue()).booleanValue() ? in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO : 1.0f);
                                                break;
                                        }
                                        return Unit.f87273a;
                                    }
                                };
                                i0Var3.t0(objU6);
                            }
                            y.c(0, i0Var3, null, (Function0) objU6, zBooleanValue2);
                            break;
                        default:
                            pVar.getClass();
                            long jI = oVar2.f25644c.i();
                            long jI2 = oVar2.f25645d.i();
                            i0 i0Var4 = (i0) mVar2;
                            boolean zG3 = i0Var4.g(oVar2);
                            Object objU7 = i0Var4.U();
                            if (zG3 || objU7 == w0Var2) {
                                objU7 = new coil3.disk.a(oVar2, 5);
                                i0Var4.t0(objU7);
                            }
                            y.h(jI, jI2, (Function1) objU7, n2.e(androidx.compose.ui.n.b, 1.0f), i0Var4, 3072);
                            break;
                    }
                    return Unit.f87273a;
                }
            }, i0Var), i0Var, 200064, 16);
            i0Var.s(true);
        } else {
            i0Var.c0();
        }
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new androidx.compose.animation.graphics.vector.c(g1Var, oVar, qVar, i2, 15);
        }
    }

    public static final void h(final long j2, final long j3, final Function1 function1, final androidx.compose.ui.q qVar, androidx.compose.runtime.m mVar, final int i2) {
        int i3;
        boolean z;
        String strM;
        i0 i0Var = (i0) mVar;
        i0Var.l0(14325135);
        int i4 = i2 | (i0Var.f(j2) ? 4 : 2) | (i0Var.f(j3) ? 32 : 16) | (i0Var.i(function1) ? 256 : 128);
        if (i0Var.Z(i4 & 1, (i4 & 1171) != 1170)) {
            float fC = j3 > 0 ? kotlin.ranges.r.c(j2 / j3, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 1.0f) : 0.0f;
            androidx.compose.ui.unit.d dVar = (androidx.compose.ui.unit.d) i0Var.k(i1.f8066h);
            float fV0 = dVar.v0(10.0f);
            androidx.compose.ui.q qVarM = androidx.compose.foundation.layout.k.m(8.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 2, androidx.compose.foundation.p.d(androidx.compose.ui.draw.n.a(n2.g(n2.e(qVar, 1.0f), 32.0f), androidx.compose.foundation.shape.g.b(16.0f)), androidx.compose.ui.graphics.a0.c(0.6f, androidx.compose.ui.graphics.a0.b, 14), androidx.compose.ui.graphics.i0.b));
            i2 i2VarA = androidx.compose.foundation.layout.g2.a(androidx.compose.foundation.layout.k.f3586a, androidx.compose.ui.b.f6888k, i0Var, 48);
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
            androidx.compose.runtime.j.r(i0Var, i2VarA, androidx.compose.ui.node.f.f7797g);
            androidx.compose.runtime.j.r(i0Var, kVarM, androidx.compose.ui.node.f.f7796f);
            androidx.compose.runtime.j.r(i0Var, Integer.valueOf(iHashCode), androidx.compose.ui.node.f.f7800j);
            androidx.compose.runtime.j.q(i0Var, androidx.compose.ui.node.f.f7801k);
            androidx.compose.runtime.j.r(i0Var, qVarD, androidx.compose.ui.node.f.f7794d);
            androidx.compose.ui.q qVarG = n2.g(new r1(1.0f, true), 10.0f);
            Long lValueOf = Long.valueOf(j3);
            int i5 = i4 & 112;
            int i6 = i4 & 896;
            boolean z2 = (i5 == 32) | (i6 == 256);
            Object objU = i0Var.U();
            w0 w0Var = androidx.compose.runtime.l.f6605a;
            if (z2 || objU == w0Var) {
                i3 = 0;
                objU = new x(j3, function1, i3);
                i0Var.t0(objU);
            } else {
                i3 = 0;
            }
            androidx.compose.ui.q qVarA = androidx.compose.ui.input.pointer.f0.a(qVarG, lValueOf, (PointerInputEventHandler) objU);
            Long lValueOf2 = Long.valueOf(j3);
            int i7 = i5 == 32 ? 1 : i3;
            if (i6 == 256) {
                i3 = 1;
            }
            int i8 = i7 | i3;
            Object objU2 = i0Var.U();
            if (i8 != 0 || objU2 == w0Var) {
                z = true;
                objU2 = new x(j3, function1, 1 == true ? 1 : 0);
                i0Var.t0(objU2);
            } else {
                z = true;
            }
            z2.a(androidx.compose.ui.input.pointer.f0.a(qVarA, lValueOf2, (PointerInputEventHandler) objU2), androidx.compose.ui.b.f6881d, false, androidx.compose.runtime.internal.g.d(-639848427, new s(dVar, fC, fV0), i0Var), i0Var, 3120, 4);
            long j4 = j3 - j2;
            if (j4 < r15) {
                j4 = 0;
            }
            long j5 = (j4 + 500) / 1000;
            long j6 = j5 % 60;
            long j7 = (j5 / 60) % 60;
            long j8 = j5 / 3600;
            if (j8 > r15) {
                strM = j8 + ":" + StringsKt.W(2, String.valueOf(j7)) + ":" + StringsKt.W(2, String.valueOf(j6));
            } else {
                strM = defpackage.w.m(StringsKt.W(2, String.valueOf(j7)), ":", StringsKt.W(2, String.valueOf(j6)));
            }
            androidx.compose.material3.l.a(strM, androidx.compose.foundation.layout.k.o(androidx.compose.ui.n.b, 8.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 14), androidx.compose.ui.graphics.i0.c(3221225471L), com.google.android.gms.dynamite.f.o0(12), 0L, null, 0L, 0, false, 0, 0, null, i0Var, 25008, 0, 262120);
            i0Var = i0Var;
            i0Var.s(z);
        } else {
            i0Var.c0();
        }
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new Function2(j2, j3, function1, qVar, i2) { // from class: com.swiggy.android.dw.renderer.compose.view.t

                /* JADX INFO: renamed from: a, reason: collision with root package name */
                public final /* synthetic */ long f25662a;
                public final /* synthetic */ long b;

                /* JADX INFO: renamed from: c, reason: collision with root package name */
                public final /* synthetic */ Function1 f25663c;

                /* JADX INFO: renamed from: d, reason: collision with root package name */
                public final /* synthetic */ androidx.compose.ui.q f25664d;

                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iT = androidx.compose.runtime.j.t(3073);
                    y.h(this.f25662a, this.b, this.f25663c, this.f25664d, (androidx.compose.runtime.m) obj, iT);
                    return Unit.f87273a;
                }
            };
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r5v15 */
    /* JADX WARN: Type inference failed for: r5v16, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r5v19 */
    public static final void i(final com.swiggy.android.dw.renderer.compose.h hVar, g1 g1Var, final com.swiggy.android.dw.schema.model.v2.w wVar, final androidx.compose.ui.q qVar, androidx.compose.runtime.m mVar, final int i2) {
        y1 y1VarW;
        Function2 function2;
        ?? r5;
        final g1 g1Var2 = g1Var;
        hVar.getClass();
        g1Var2.getClass();
        i0 i0Var = (i0) mVar;
        i0Var.l0(1701697020);
        int i3 = i2 | (i0Var.i(hVar) ? 4 : 2) | (i0Var.i(g1Var2) ? 32 : 16) | (i0Var.i(wVar) ? 256 : 128) | (i0Var.g(qVar) ? Barcode.FORMAT_PDF417 : 1024);
        if (i0Var.Z(i3 & 1, (i3 & 1171) != 1170)) {
            if (g1Var2.f26026c.f26057h) {
                Object objU = i0Var.U();
                Object obj = androidx.compose.runtime.l.f6605a;
                if (objU == obj) {
                    objU = androidx.compose.runtime.t.p(0);
                    i0Var.t0(objU);
                }
                h1 h1Var = (h1) objU;
                Object objU2 = i0Var.U();
                if (objU2 == obj) {
                    objU2 = androidx.compose.runtime.t.p(0);
                    i0Var.t0(objU2);
                }
                h1 h1Var2 = (h1) objU2;
                int i4 = i3 & 14;
                int i5 = i3 << 3;
                androidx.compose.ui.q qVarB = com.swiggy.android.dw.renderer.compose.behaviour.b.b(hVar, qVar, g1Var2, i0Var, ((i3 >> 6) & 112) | i4 | (i5 & 896) | (i5 & 7168));
                Object objU3 = i0Var.U();
                if (objU3 == obj) {
                    objU3 = new e(h1Var, h1Var2, 2);
                    i0Var.t0(objU3);
                }
                androidx.compose.ui.q qVarB2 = j1.b(qVarB, (Function1) objU3);
                Object objU4 = i0Var.U();
                if (objU4 == obj) {
                    objU4 = new o();
                    i0Var.t0(objU4);
                }
                o oVar = (o) objU4;
                boolean zI = i0Var.i(g1Var2);
                Object objU5 = i0Var.U();
                if (zI || objU5 == obj) {
                    objU5 = new VideoViewKt$VideoView$2$1(oVar, g1Var2, null);
                    i0Var.t0(objU5);
                }
                int i6 = (i3 >> 3) & 14;
                androidx.compose.runtime.j.g(i0Var, g1Var2, (Function2) objU5);
                z0 z0VarD = androidx.compose.foundation.layout.r.d(androidx.compose.ui.b.f6879a, false);
                int iHashCode = Long.hashCode(i0Var.T);
                androidx.compose.runtime.internal.k kVarM = i0Var.m();
                androidx.compose.ui.q qVarD = androidx.compose.ui.j.d(i0Var, qVarB2);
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
                int iIntValue = ((Number) h1Var2.getValue()).intValue();
                int iIntValue2 = ((Number) h1Var.getValue()).intValue();
                androidx.compose.foundation.layout.k0 k0Var = n2.f3607c;
                a.f(hVar, g1Var2, oVar, iIntValue, iIntValue2, k0Var, i0Var, i4 | 196992 | (i3 & 112));
                g1Var2 = g1Var2;
                androidx.compose.animation.o.d(((Boolean) ((w2) oVar.f25649h).getValue()).booleanValue() && g1Var2.f26028e != null, null, androidx.compose.animation.c0.e(androidx.compose.animation.core.c.i(600, 0, null, 6), 2), androidx.compose.animation.c0.f(androidx.compose.animation.core.c.i(600, 0, null, 6), 2), null, androidx.compose.runtime.internal.g.d(-1088994342, new androidx.compose.foundation.contextmenu.e(hVar, g1Var2, h1Var2, h1Var, 1), i0Var), i0Var, 200064, 18);
                if (((Boolean) ((w2) oVar.f25648g).getValue()).booleanValue()) {
                    i0Var.j0(34516342);
                    g(g1Var2, oVar, k0Var, i0Var, i6 | 432);
                    r5 = 0;
                } else {
                    r5 = 0;
                    i0Var.j0(28983648);
                }
                i0Var.s(r5);
                androidx.compose.animation.o.d(((Boolean) ((w2) oVar.f25646e).getValue()).booleanValue(), androidx.compose.foundation.layout.w.f3660a.a(androidx.compose.ui.n.b, androidx.compose.ui.b.f6882e), androidx.compose.animation.c0.e(androidx.compose.animation.core.c.i(in.swiggy.android.tejas.r.ERROR_CODE_BAD_REQUEST, r5, null, 6), 2), androidx.compose.animation.c0.f(androidx.compose.animation.core.c.i(in.swiggy.android.tejas.r.ERROR_CODE_BAD_REQUEST, r5, null, 6), 2), null, a.f25601a, i0Var, 200064, 16);
                i0Var.s(true);
            } else {
                y1VarW = i0Var.w();
                if (y1VarW == null) {
                    return;
                }
                final int i7 = 0;
                function2 = new Function2(hVar, g1Var2, wVar, qVar, i2, i7) { // from class: com.swiggy.android.dw.renderer.compose.view.p

                    /* JADX INFO: renamed from: a, reason: collision with root package name */
                    public final /* synthetic */ int f25651a;
                    public final /* synthetic */ com.swiggy.android.dw.renderer.compose.h b;

                    /* JADX INFO: renamed from: c, reason: collision with root package name */
                    public final /* synthetic */ g1 f25652c;

                    /* JADX INFO: renamed from: d, reason: collision with root package name */
                    public final /* synthetic */ com.swiggy.android.dw.schema.model.v2.w f25653d;

                    /* JADX INFO: renamed from: e, reason: collision with root package name */
                    public final /* synthetic */ androidx.compose.ui.q f25654e;

                    {
                        this.f25651a = i7;
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj2, Object obj3) {
                        switch (this.f25651a) {
                            case 0:
                                ((Integer) obj3).getClass();
                                int iT = androidx.compose.runtime.j.t(1);
                                y.i(this.b, this.f25652c, this.f25653d, this.f25654e, (androidx.compose.runtime.m) obj2, iT);
                                break;
                            default:
                                ((Integer) obj3).getClass();
                                int iT2 = androidx.compose.runtime.j.t(1);
                                y.i(this.b, this.f25652c, this.f25653d, this.f25654e, (androidx.compose.runtime.m) obj2, iT2);
                                break;
                        }
                        return Unit.f87273a;
                    }
                };
            }
            y1VarW.f6839d = function2;
        }
        i0Var.c0();
        y1VarW = i0Var.w();
        if (y1VarW != null) {
            final int i8 = 1;
            function2 = new Function2(hVar, g1Var2, wVar, qVar, i2, i8) { // from class: com.swiggy.android.dw.renderer.compose.view.p

                /* JADX INFO: renamed from: a, reason: collision with root package name */
                public final /* synthetic */ int f25651a;
                public final /* synthetic */ com.swiggy.android.dw.renderer.compose.h b;

                /* JADX INFO: renamed from: c, reason: collision with root package name */
                public final /* synthetic */ g1 f25652c;

                /* JADX INFO: renamed from: d, reason: collision with root package name */
                public final /* synthetic */ com.swiggy.android.dw.schema.model.v2.w f25653d;

                /* JADX INFO: renamed from: e, reason: collision with root package name */
                public final /* synthetic */ androidx.compose.ui.q f25654e;

                {
                    this.f25651a = i8;
                }

                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj2, Object obj3) {
                    switch (this.f25651a) {
                        case 0:
                            ((Integer) obj3).getClass();
                            int iT = androidx.compose.runtime.j.t(1);
                            y.i(this.b, this.f25652c, this.f25653d, this.f25654e, (androidx.compose.runtime.m) obj2, iT);
                            break;
                        default:
                            ((Integer) obj3).getClass();
                            int iT2 = androidx.compose.runtime.j.t(1);
                            y.i(this.b, this.f25652c, this.f25653d, this.f25654e, (androidx.compose.runtime.m) obj2, iT2);
                            break;
                    }
                    return Unit.f87273a;
                }
            };
            y1VarW.f6839d = function2;
        }
    }

    public static final void j(androidx.compose.ui.graphics.drawscope.d dVar, b0 b0Var, long j2, androidx.compose.ui.graphics.m mVar) {
        com.swiggy.android.dw.renderer.commons.b bVar;
        int i2 = b0Var.f26006e;
        k3.Companion.getClass();
        boolean z = i2 == 1;
        float fIntBitsToFloat = Float.intBitsToFloat((int) (dVar.h() >> 32));
        float fIntBitsToFloat2 = Float.intBitsToFloat((int) (dVar.h() & 4294967295L));
        if (!z) {
            fIntBitsToFloat = fIntBitsToFloat2;
        }
        float f2 = fIntBitsToFloat - in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
        float fIntBitsToFloat3 = Float.intBitsToFloat((int) (dVar.h() >> 32));
        float fIntBitsToFloat4 = Float.intBitsToFloat((int) (dVar.h() & 4294967295L));
        if (z) {
            float f3 = fIntBitsToFloat3 / 2.0f;
            bVar = new com.swiggy.android.dw.renderer.commons.b(new com.swiggy.android.dw.renderer.commons.c(f3, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO), new com.swiggy.android.dw.renderer.commons.c(f3, fIntBitsToFloat4 - in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO));
        } else {
            float f4 = fIntBitsToFloat4 / 2.0f;
            bVar = new com.swiggy.android.dw.renderer.commons.b(new com.swiggy.android.dw.renderer.commons.c(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, f4), new com.swiggy.android.dw.renderer.commons.c(fIntBitsToFloat3 - in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, f4));
        }
        com.swiggy.android.dw.renderer.commons.c cVar = bVar.f25465a;
        long jFloatToRawIntBits = (((long) Float.floatToRawIntBits(cVar.f25466a)) << 32) | (((long) Float.floatToRawIntBits(cVar.b)) & 4294967295L);
        com.swiggy.android.dw.renderer.commons.c cVar2 = bVar.b;
        dVar.w(j2, jFloatToRawIntBits, (((long) Float.floatToRawIntBits(cVar2.f25466a)) << 32) | (((long) Float.floatToRawIntBits(cVar2.b)) & 4294967295L), (496 & 8) != 0 ? 0.0f : f2, (496 & 16) != 0 ? 0 : 0, (496 & 32) != 0 ? null : mVar);
    }

    public static final void k(androidx.compose.ui.graphics.drawscope.d dVar, b0 b0Var, s3 s3Var, long j2) {
        s3Var.getClass();
        j(dVar, b0Var, j2, new androidx.compose.ui.graphics.m(new DashPathEffect(new float[]{dVar.v0(s3Var.f26254c), dVar.v0(s3Var.b)}, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO)));
    }

    public static final void l(androidx.compose.ui.graphics.drawscope.d dVar, b0 b0Var, v3 v3Var, long j2, float f2) {
        int i2 = b0Var.f26006e;
        k3.Companion.getClass();
        androidx.compose.ui.graphics.drawscope.d dVar2 = dVar;
        for (com.swiggy.android.dw.renderer.commons.a aVar : in.swiggy.android.instamart_widgets.di.a.h(v3Var, i2 == 1, Float.intBitsToFloat((int) (dVar.h() >> 32)), Float.intBitsToFloat((int) (dVar.h() & 4294967295L)), new f(dVar2, 1), f2, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO)) {
            androidx.compose.ui.graphics.drawscope.d.I(dVar2, j2, aVar.f25464c, (((long) Float.floatToRawIntBits(aVar.f25463a)) << 32) | (((long) Float.floatToRawIntBits(aVar.b)) & 4294967295L), null, 120);
            dVar2 = dVar;
        }
    }
}
