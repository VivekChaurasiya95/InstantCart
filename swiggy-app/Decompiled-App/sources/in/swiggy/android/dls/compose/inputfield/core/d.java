package in.swiggy.android.dls.compose.inputfield.core;

import androidx.compose.foundation.layout.a0;
import androidx.compose.foundation.layout.n2;
import androidx.compose.foundation.layout.z;
import androidx.compose.foundation.text.g1;
import androidx.compose.runtime.h1;
import androidx.compose.runtime.i0;
import androidx.compose.runtime.t;
import androidx.compose.runtime.w0;
import androidx.compose.runtime.y1;
import androidx.compose.runtime.y2;
import androidx.compose.runtime.z2;
import androidx.compose.ui.platform.i1;
import androidx.compose.ui.text.b1;
import androidx.compose.ui.text.h0;
import androidx.compose.ui.text.input.y;
import com.facebook.internal.x;
import com.google.firebase.sessions.settings.RemoteSettings;
import com.google.mlkit.vision.barcode.common.Barcode;
import com.newrelic.agent.android.util.Streams;
import defpackage.v;
import defpackage.w;
import in.swiggy.android.dls.compose.addbutton.u;
import in.swiggy.android.dls.compose.inputfield.model.DlsKeyboardType;
import in.swiggy.android.dls.compose.theme.d0;
import in.swiggy.android.dls.compose.theme.e0;
import in.swiggy.android.dls.textview.TextColor;
import in.swiggy.android.dls.textview.TextStyle;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.params.Ed448PrivateKeyParameters;

/* JADX INFO: loaded from: classes6.dex */
public abstract class d {
    public static final void a(in.swiggy.android.dls.compose.inputfield.model.a aVar, boolean z, Function1 function1, Function1 function2, androidx.compose.ui.focus.r rVar, y yVar, Function1 function3, androidx.compose.runtime.m mVar, int i2) {
        float f2;
        boolean z2;
        androidx.compose.ui.unit.g gVar;
        androidx.compose.ui.q qVarO;
        int i3;
        boolean z3;
        long jF0;
        long j2;
        i0 i0Var;
        boolean z4;
        in.swiggy.android.dls.compose.inputfield.model.a aVar2 = aVar;
        aVar2.getClass();
        in.swiggy.android.dls.compose.inputfield.model.h hVar = aVar2.f44392c;
        in.swiggy.android.discovery.b bVar = aVar2.f44394e;
        in.swiggy.android.widget.rxcards.viewmodels.rig.h hVar2 = aVar2.f44393d;
        function1.getClass();
        function2.getClass();
        rVar.getClass();
        yVar.getClass();
        function3.getClass();
        i0 i0Var2 = (i0) mVar;
        i0Var2.l0(1235791758);
        int i4 = i2 | (i0Var2.g(aVar2) ? 4 : 2) | (i0Var2.h(z) ? 32 : 16) | (i0Var2.i(function1) ? 256 : 128) | (i0Var2.i(function2) ? Barcode.FORMAT_PDF417 : 1024) | (i0Var2.g(rVar) ? 16384 : 8192) | (i0Var2.g(yVar) ? 131072 : Streams.DEFAULT_BUFFER_SIZE) | (i0Var2.i(function3) ? 1048576 : 524288) | (i0Var2.h(true) ? 8388608 : 4194304) | (i0Var2.g(null) ? 67108864 : 33554432);
        if ((i4 & 38347923) == 38347922 && i0Var2.I()) {
            i0Var2.c0();
            i0Var = i0Var2;
        } else {
            com.google.android.gms.dynamite.f.p0(i0Var2).getClass();
            androidx.compose.ui.n nVar = androidx.compose.ui.n.b;
            androidx.compose.ui.q qVarE = n2.e(androidx.compose.foundation.layout.k.m(16.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 2, nVar), 1.0f);
            i0Var2.j0(1849434622);
            Object objU = i0Var2.U();
            w0 w0Var = androidx.compose.runtime.l.f6605a;
            if (objU == w0Var) {
                objU = new u(3);
                i0Var2.t0(objU);
            }
            i0Var2.s(false);
            androidx.compose.ui.q qVarA = androidx.compose.ui.semantics.r.a(qVarE, (Function1) objU);
            a0 a0VarA = z.a(androidx.compose.foundation.layout.k.f3587c, androidx.compose.ui.b.f6890m, i0Var2, 0);
            int iHashCode = Long.hashCode(i0Var2.T);
            androidx.compose.runtime.internal.k kVarM = i0Var2.m();
            androidx.compose.ui.q qVarD = androidx.compose.ui.j.d(i0Var2, qVarA);
            androidx.compose.ui.node.g.N0.getClass();
            Function0 function0 = androidx.compose.ui.node.f.b;
            i0Var2.n0();
            if (i0Var2.S) {
                i0Var2.l(function0);
            } else {
                i0Var2.w0();
            }
            androidx.compose.runtime.j.r(i0Var2, a0VarA, androidx.compose.ui.node.f.f7797g);
            androidx.compose.runtime.j.r(i0Var2, kVarM, androidx.compose.ui.node.f.f7796f);
            Function2 function4 = androidx.compose.ui.node.f.f7800j;
            if (i0Var2.S || !Intrinsics.e(i0Var2.U(), Integer.valueOf(iHashCode))) {
                w.A(iHashCode, i0Var2, iHashCode, function4);
            }
            androidx.compose.runtime.j.r(i0Var2, qVarD, androidx.compose.ui.node.f.f7794d);
            in.swiggy.android.dls.compose.inputfield.model.p pVar = aVar2.f44395f;
            i0Var2.j0(5004770);
            boolean zG = i0Var2.g(hVar2);
            Object objU2 = i0Var2.U();
            if (zG || objU2 == w0Var) {
                objU2 = t.h(new in.swiggy.android.dataencryption.c(aVar2, 18));
                i0Var2.t0(objU2);
            }
            y2 y2Var = (y2) objU2;
            i0Var2.s(false);
            androidx.compose.ui.focus.j jVar = (androidx.compose.ui.focus.j) i0Var2.k(i1.f8067i);
            Object[] objArr = new Object[0];
            i0Var2.j0(1849434622);
            Object objU3 = i0Var2.U();
            if (objU3 == w0Var) {
                objU3 = new in.swiggy.android.discovery.utils.cache.c(23);
                i0Var2.t0(objU3);
            }
            i0Var2.s(false);
            h1 h1Var = (h1) androidx.compose.runtime.saveable.k.d(objArr, (Function0) objU3, i0Var2, 48);
            boolean zBooleanValue = ((Boolean) y2Var.getValue()).booleanValue();
            i0Var2.j0(1354604428);
            Integer num = (bVar instanceof in.swiggy.android.dls.compose.inputfield.model.b ? (in.swiggy.android.dls.compose.inputfield.model.b) bVar : null) != null ? 3 : null;
            if (num == null) {
                jVar = jVar;
                z2 = false;
                gVar = null;
            } else {
                int iIntValue = num.intValue();
                if (iIntValue < 2) {
                    iIntValue = 2;
                } else if (iIntValue > 10) {
                    iIntValue = 10;
                }
                if (zBooleanValue) {
                    i0Var2.j0(1308826057);
                    float fC = androidx.compose.ui.unit.o.c(com.google.android.gms.dynamite.f.r0(i0Var2).r.b.f8385c) * iIntValue;
                    com.google.android.gms.dynamite.f.p0(i0Var2).getClass();
                    f2 = fC + 12.0f;
                    z2 = false;
                    i0Var2.s(false);
                } else {
                    i0Var2.j0(1308974919);
                    float fC2 = androidx.compose.ui.unit.o.c(com.google.android.gms.dynamite.f.r0(i0Var2).r.b.f8385c) * iIntValue;
                    com.google.android.gms.dynamite.f.p0(i0Var2).getClass();
                    com.google.android.gms.dynamite.f.p0(i0Var2).getClass();
                    f2 = fC2 + 24.0f + 4.0f;
                    z2 = false;
                    i0Var2.s(false);
                }
                gVar = new androidx.compose.ui.unit.g(f2);
            }
            i0Var2.s(z2);
            i0Var2.j0(-924414087);
            if (gVar == null) {
                qVarO = null;
            } else {
                float f3 = gVar.f8729a;
                androidx.compose.ui.q qVarC = androidx.compose.ui.focus.t.c(nVar, rVar);
                i0Var2.j0(-1633490746);
                boolean zG2 = ((i4 & 7168) == 2048) | i0Var2.g(h1Var);
                Object objU4 = i0Var2.U();
                if (zG2 || objU4 == w0Var) {
                    objU4 = new androidx.compose.foundation.text.t(function2, h1Var, 7);
                    i0Var2.t0(objU4);
                }
                i0Var2.s(false);
                androidx.compose.ui.q qVarG = n2.g(n2.e(androidx.compose.ui.focus.c.b(qVarC, (Function1) objU4), 1.0f), f3);
                c(i0Var2);
                qVarO = androidx.compose.foundation.layout.k.o(qVarG, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 16.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, b(((Boolean) y2Var.getValue()).booleanValue(), i0Var2), 5);
            }
            i0Var2.s(false);
            i0Var2.j0(-924416509);
            if (qVarO == null) {
                androidx.compose.ui.q qVarC2 = androidx.compose.ui.focus.t.c(androidx.compose.animation.o.j(nVar, null, 3), rVar);
                i0Var2.j0(-1633490746);
                boolean zG3 = ((i4 & 7168) == 2048) | i0Var2.g(h1Var);
                Object objU5 = i0Var2.U();
                if (zG3 || objU5 == w0Var) {
                    objU5 = new androidx.compose.foundation.text.t(function2, h1Var, 8);
                    i0Var2.t0(objU5);
                }
                i0Var2.s(false);
                androidx.compose.ui.q qVarE2 = n2.e(androidx.compose.ui.focus.c.b(qVarC2, (Function1) objU5), 1.0f);
                i0Var2.j0(559566411);
                float fC3 = androidx.compose.ui.unit.o.c(com.google.android.gms.dynamite.f.r0(i0Var2).r.b.f8385c) * 2.0f;
                com.google.android.gms.dynamite.f.p0(i0Var2).getClass();
                com.google.android.gms.dynamite.f.p0(i0Var2).getClass();
                i0Var2.s(false);
                androidx.compose.ui.q qVarB = n2.b(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, fC3 + 4.0f + 2.0f, 1, qVarE2);
                c(i0Var2);
                qVarO = androidx.compose.foundation.layout.k.o(qVarB, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 16.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, b(((Boolean) y2Var.getValue()).booleanValue(), i0Var2), 5);
            }
            i0Var2.s(false);
            int iIntValue2 = (bVar instanceof in.swiggy.android.dls.compose.inputfield.model.c ? (in.swiggy.android.dls.compose.inputfield.model.c) bVar : null) != null ? r7.intValue() : 10;
            androidx.compose.ui.q qVarD2 = in.swiggy.android.feature.logout.a.d(qVarO, null);
            b1 b1VarB = b1.b(com.google.android.gms.dynamite.f.r0(i0Var2).r, o.c(z, i0Var2), 0L, null, null, 0L, 0, 0L, new h0(true), null, 16252926);
            androidx.compose.foundation.text.h1 h1Var2 = androidx.compose.foundation.text.h1.f4731e;
            DlsKeyboardType dlsKeyboardType = pVar.f44416a;
            dlsKeyboardType.getClass();
            int i5 = n.f44380a[dlsKeyboardType.ordinal()];
            if (i5 == 1) {
                i3 = 3;
            } else {
                if (i5 != 2) {
                    androidx.work.impl.model.p.j();
                    return;
                }
                i3 = 1;
            }
            androidx.compose.foundation.text.h1 h1VarA = androidx.compose.foundation.text.h1.a(pVar.b, i3, pVar.f44417c, Ed448PrivateKeyParameters.SIGNATURE_SIZE);
            g1 g1VarD = o.d(pVar, jVar);
            i0Var2.j0(-835996526);
            if (hVar instanceof in.swiggy.android.dls.compose.inputfield.model.g) {
                i0Var2.j0(-233771459);
                i0Var2.s(false);
                j2 = androidx.compose.ui.graphics.a0.f7014j;
                z3 = false;
            } else {
                if (hVar instanceof in.swiggy.android.dls.compose.inputfield.model.f) {
                    i0Var2.j0(-233769674);
                    if (((in.swiggy.android.dls.compose.inputfield.model.f) hVar).b) {
                        i0Var2.j0(-233768166);
                        i0Var2.j0(468356887);
                        in.swiggy.android.dls.compose.theme.w wVar = (in.swiggy.android.dls.compose.theme.w) i0Var2.k(in.swiggy.android.dls.compose.theme.i0.b);
                        z3 = false;
                        i0Var2.s(false);
                        jF0 = wVar.F0();
                    } else {
                        i0Var2.j0(-233767101);
                        i0Var2.j0(468356887);
                        in.swiggy.android.dls.compose.theme.w wVar2 = (in.swiggy.android.dls.compose.theme.w) i0Var2.k(in.swiggy.android.dls.compose.theme.i0.b);
                        z3 = false;
                        i0Var2.s(false);
                        jF0 = wVar2.T0();
                    }
                    i0Var2.s(z3);
                    i0Var2.s(z3);
                } else {
                    if (!(hVar instanceof in.swiggy.android.dls.compose.inputfield.model.e)) {
                        throw w.y(-233773366, i0Var2, false);
                    }
                    i0Var2.j0(1343209023);
                    if (((in.swiggy.android.dls.compose.inputfield.model.e) hVar).f44397c) {
                        i0Var2.j0(468356887);
                        in.swiggy.android.dls.compose.theme.w wVar3 = (in.swiggy.android.dls.compose.theme.w) i0Var2.k(in.swiggy.android.dls.compose.theme.i0.b);
                        z3 = false;
                        i0Var2.s(false);
                        jF0 = wVar3.F0();
                    } else {
                        z3 = false;
                        jF0 = androidx.compose.ui.graphics.a0.f7014j;
                    }
                    i0Var2.s(z3);
                }
                j2 = jF0;
            }
            i0Var2.s(z3);
            androidx.compose.ui.graphics.b1 b1Var = new androidx.compose.ui.graphics.b1(j2);
            i0Var2.j0(-1633490746);
            int i6 = 3670016 & i4;
            boolean z5 = ((i4 & 896) == 256) | (i6 == 1048576);
            Object objU6 = i0Var2.U();
            if (z5 || objU6 == w0Var) {
                objU6 = new coil3.compose.internal.g(function1, function3, 1);
                i0Var2.t0(objU6);
            }
            i0Var2.s(false);
            androidx.compose.foundation.text.k.a(yVar, (Function1) objU6, qVarD2, z, b1VarB, h1VarA, g1VarD, false, iIntValue2, 0, null, null, null, b1Var, null, i0Var2, ((i4 >> 15) & 14) | ((i4 << 6) & 7168), 0, 48400);
            i0Var = i0Var2;
            in.swiggy.android.dls.compose.inputfield.model.f fVar = hVar instanceof in.swiggy.android.dls.compose.inputfield.model.f ? (in.swiggy.android.dls.compose.inputfield.model.f) hVar : null;
            i0Var.j0(-924342290);
            if (fVar == null) {
                z4 = false;
            } else {
                Unit unit = Unit.f87273a;
                i0Var.j0(-1224400529);
                boolean zG4 = ((i4 & 458752) == 131072) | (i6 == 1048576) | i0Var.g(h1Var) | ((i4 & 57344) == 16384);
                Object objU7 = i0Var.U();
                if (zG4 || objU7 == w0Var) {
                    objU7 = new DlsCoreContentFieldKt$DlsCoreContentField$2$2$1$1(function3, yVar, rVar, h1Var, null);
                    i0Var.t0(objU7);
                }
                z4 = false;
                i0Var.s(false);
                androidx.compose.runtime.j.g(i0Var, unit, (Function2) objU7);
            }
            i0Var.s(z4);
            in.swiggy.android.dls.compose.inputfield.model.j jVar2 = hVar2 instanceof in.swiggy.android.dls.compose.inputfield.model.j ? (in.swiggy.android.dls.compose.inputfield.model.j) hVar2 : null;
            Integer numValueOf = jVar2 != null ? Integer.valueOf(jVar2.f44401a) : null;
            i0Var.j0(-924332281);
            if (numValueOf == null) {
                aVar2 = aVar;
            } else {
                int iIntValue3 = numValueOf.intValue();
                aVar2 = aVar;
                String str = aVar2.b.length() + RemoteSettings.FORWARD_SLASH_STRING + iIntValue3;
                com.google.android.gms.internal.mlkit_genai_prompt.a.m(i0Var, i0Var);
                x.f(str, TextStyle.BODY3_REGULAR, TextColor.TEXT_COLOR_MED_EMPHASIS, n2.e(androidx.compose.foundation.layout.k.o(nVar, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 4.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 16.0f, 5), 1.0f), 0, new androidx.compose.ui.text.style.j(6), 0, false, null, false, i0Var, 432, 976);
            }
            i0Var.s(z4);
            i0Var.s(true);
        }
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new v(aVar2, z, function1, function2, rVar, yVar, function3, i2);
        }
    }

    public static final float b(boolean z, androidx.compose.runtime.m mVar) {
        float f2;
        i0 i0Var = (i0) mVar;
        i0Var.j0(-1325980349);
        if (z) {
            f2 = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
        } else {
            i0Var.j0(1043118094);
            z2 z2Var = e0.f44707a;
            d0 d0Var = (d0) com.google.android.gms.internal.mlkit_genai_prompt.a.e(i0Var, false, (d0) i0Var.k(z2Var), 1043118094, z2Var);
            i0Var.s(false);
            d0Var.getClass();
            f2 = 16.0f;
        }
        i0Var.s(false);
        return f2;
    }

    public static final void c(androidx.compose.runtime.m mVar) {
        i0 i0Var = (i0) mVar;
        i0Var.j0(1804320157);
        i0Var.j0(1043118094);
        com.swiggy.gandalf.widgets.v2.h.u(i0Var, false, (d0) i0Var.k(e0.f44707a), false);
    }
}
