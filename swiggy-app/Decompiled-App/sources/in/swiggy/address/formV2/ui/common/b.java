package in.swiggy.address.formV2.ui.common;

import androidx.appcompat.app.c0;
import androidx.appcompat.widget.a1;
import androidx.compose.foundation.i;
import androidx.compose.foundation.layout.a0;
import androidx.compose.foundation.layout.g2;
import androidx.compose.foundation.layout.i2;
import androidx.compose.foundation.layout.j2;
import androidx.compose.foundation.layout.k;
import androidx.compose.foundation.layout.n1;
import androidx.compose.foundation.layout.n2;
import androidx.compose.foundation.layout.z;
import androidx.compose.material.b3;
import androidx.compose.material.q1;
import androidx.compose.material.v1;
import androidx.compose.runtime.h1;
import androidx.compose.runtime.i0;
import androidx.compose.runtime.l;
import androidx.compose.runtime.m;
import androidx.compose.runtime.t;
import androidx.compose.runtime.w0;
import androidx.compose.runtime.y1;
import androidx.compose.runtime.z2;
import androidx.compose.ui.focus.r;
import androidx.compose.ui.layout.z0;
import androidx.compose.ui.n;
import androidx.compose.ui.q;
import androidx.compose.ui.text.input.y;
import com.facebook.appevents.j;
import com.google.mlkit.vision.barcode.common.Barcode;
import com.newrelic.agent.android.util.Streams;
import defpackage.w;
import in.swiggy.address.formV2.statemanagers.common.x;
import in.swiggy.android.composer.common.s;
import in.swiggy.android.dls.compose.inputfield.model.p;
import in.swiggy.android.dls.compose.superbutton.ButtonElevationConfig;
import in.swiggy.android.dls.compose.superbutton.o;
import in.swiggy.android.dls.compose.theme.d0;
import in.swiggy.android.dls.compose.theme.e0;
import in.swiggy.android.dls.textview.TextColor;
import in.swiggy.android.dls.textview.TextStyleV2;
import in.swiggy.android.dls.theme.ThemeType;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: classes5.dex */
public abstract class b {
    public static final void a(q qVar, in.swiggy.address.formV2.statemanagers.common.a aVar, p pVar, Function1 function1, Function1 function2, in.swiggy.android.discovery.b bVar, m mVar, int i2) {
        aVar.getClass();
        String str = aVar.f27961a;
        function1.getClass();
        function2.getClass();
        i0 i0Var = (i0) mVar;
        i0Var.l0(532025657);
        int i3 = (i0Var.g(qVar) ? 4 : 2) | i2 | (i0Var.g(aVar) ? 32 : 16) | (i0Var.g(pVar) ? 256 : 128);
        if ((i2 & 3072) == 0) {
            i3 |= i0Var.i(function1) ? 2048 : 1024;
        }
        if ((i2 & 24576) == 0) {
            i3 |= i0Var.i(function2) ? 16384 : 8192;
        }
        int i4 = i3 | (i0Var.g(bVar) ? 131072 : Streams.DEFAULT_BUFFER_SIZE);
        if (i0Var.Z(i4 & 1, (74899 & i4) != 74898)) {
            i0Var.e0();
            if ((i2 & 1) != 0 && !i0Var.F()) {
                i0Var.c0();
            }
            i0Var.t();
            Object objU = i0Var.U();
            w0 w0Var = l.f6605a;
            if (objU == w0Var) {
                objU = w.d(i0Var);
            }
            r rVar = (r) objU;
            Object objU2 = i0Var.U();
            if (objU2 == w0Var) {
                objU2 = t.p(Boolean.FALSE);
                i0Var.t0(objU2);
            }
            h1 h1Var = (h1) objU2;
            int i5 = i4 & 112;
            boolean z = (i5 == 32) | ((i4 & 7168) == 2048);
            Object objU3 = i0Var.U();
            if (z || objU3 == w0Var) {
                objU3 = new i(15, aVar, function1, h1Var);
                i0Var.t0(objU3);
            }
            Function1 function3 = (Function1) objU3;
            boolean z2 = (i4 & 57344) == 16384;
            Object objU4 = i0Var.U();
            if (z2 || objU4 == w0Var) {
                objU4 = new androidx.compose.foundation.text.t(function2, h1Var, 2);
                i0Var.t0(objU4);
            }
            Function1 function4 = (Function1) objU4;
            boolean zBooleanValue = ((Boolean) h1Var.getValue()).booleanValue();
            boolean z3 = aVar.f27964e;
            boolean zH = i0Var.h(zBooleanValue) | i0Var.g(str);
            Object objU5 = i0Var.U();
            if (zH || objU5 == w0Var) {
                boolean zBooleanValue2 = ((Boolean) h1Var.getValue()).booleanValue();
                com.facebook.appevents.ml.g gVar = aVar.f27967h;
                if (zBooleanValue2) {
                    objU5 = gVar instanceof x ? new in.swiggy.android.dls.compose.inputfield.model.f(((x) gVar).f27997a, true) : new in.swiggy.android.dls.compose.inputfield.model.f(null, false);
                } else {
                    if (gVar instanceof x) {
                        objU5 = new in.swiggy.android.dls.compose.inputfield.model.e(((x) gVar).f27997a, z3, true);
                    } else {
                        objU5 = str.length() > 0 ? new in.swiggy.android.dls.compose.inputfield.model.e(null, z3, false) : new in.swiggy.android.dls.compose.inputfield.model.g(aVar.f27962c, z3);
                    }
                    i0Var.t0(objU5);
                }
                i0Var.t0(objU5);
            }
            in.swiggy.android.dls.compose.inputfield.model.h hVar = (in.swiggy.android.dls.compose.inputfield.model.h) objU5;
            Object objU6 = i0Var.U();
            if (objU6 == w0Var) {
                int length = str.length();
                objU6 = t.p(new y(4, str, j.e(length, length)));
                i0Var.t0(objU6);
            }
            h1 h1Var2 = (h1) objU6;
            Boolean bool = (Boolean) h1Var.getValue();
            bool.getClass();
            boolean z4 = i5 == 32;
            Object objU7 = i0Var.U();
            if (z4 || objU7 == w0Var) {
                objU7 = new AddressFormContentTextFieldKt$AddressFormContentTextField$1$1(aVar, h1Var2, h1Var, null);
                i0Var.t0(objU7);
            }
            androidx.compose.runtime.j.g(i0Var, bool, (Function2) objU7);
            boolean z5 = i5 == 32;
            Object objU8 = i0Var.U();
            if (z5 || objU8 == w0Var) {
                objU8 = new AddressFormContentTextFieldKt$AddressFormContentTextField$2$1(h1Var2, aVar, null);
                i0Var.t0(objU8);
            }
            androidx.compose.runtime.j.g(i0Var, str, (Function2) objU8);
            String str2 = aVar.b;
            String str3 = aVar.f27961a;
            int i6 = aVar.f27965f;
            in.swiggy.android.widget.rxcards.viewmodels.rdg.h.b(new in.swiggy.android.dls.compose.inputfield.model.a(str2, str3, hVar, i6 > 0 ? new in.swiggy.android.dls.compose.inputfield.model.j(i6) : in.swiggy.android.dls.compose.inputfield.model.i.f44400a, bVar, pVar), androidx.compose.ui.focus.t.c(qVar, rVar), function3, function4, h1Var2, null, false, i0Var, 24576);
        } else {
            i0Var.c0();
        }
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new b3(qVar, aVar, pVar, function1, function2, bVar, i2, 4);
        }
    }

    /* JADX WARN: Code duplicated, block: B:31:0x0058  */
    /* JADX WARN: Code duplicated, block: B:33:0x005e  */
    /* JADX WARN: Code duplicated, block: B:34:0x0061  */
    /* JADX WARN: Code duplicated, block: B:38:0x006c  */
    /* JADX WARN: Code duplicated, block: B:39:0x006e  */
    /* JADX WARN: Code duplicated, block: B:42:0x0077  */
    /* JADX WARN: Code duplicated, block: B:44:0x007a  */
    /* JADX WARN: Code duplicated, block: B:45:0x007c  */
    /* JADX WARN: Code duplicated, block: B:48:0x00bc  */
    /* JADX WARN: Code duplicated, block: B:49:0x00c0  */
    /* JADX WARN: Code duplicated, block: B:51:0x00f5  */
    /* JADX WARN: Code duplicated, block: B:54:0x00ff  */
    /* JADX WARN: Code duplicated, block: B:56:? A[RETURN, SYNTHETIC] */
    public static final void b(q qVar, String str, String str2, androidx.compose.runtime.internal.f fVar, m mVar, int i2, int i3) {
        int i4;
        String str3;
        String str4;
        int i5;
        boolean z;
        String str5;
        y1 y1VarW;
        String str6;
        Function0 function0;
        int i6;
        str.getClass();
        i0 i0Var = (i0) mVar;
        i0Var.l0(-1654900672);
        if ((i2 & 6) == 0) {
            i4 = (i0Var.g(qVar) ? 4 : 2) | i2;
        } else {
            i4 = i2;
        }
        if ((i2 & 48) == 0) {
            str3 = str;
            i4 |= i0Var.g(str3) ? 32 : 16;
        } else {
            str3 = str;
        }
        int i7 = i3 & 4;
        if (i7 == 0) {
            if ((i2 & 384) == 0) {
                str4 = str2;
                i4 |= i0Var.g(str4) ? 256 : 128;
            }
            i5 = i4 | 3072;
            if ((i2 & 24576) == 0) {
                if (i0Var.i(fVar)) {
                    i6 = 16384;
                } else {
                    i6 = 8192;
                }
                i5 |= i6;
            }
            if ((i5 & 9363) != 9362) {
                z = true;
            } else {
                z = false;
            }
            if (i0Var.Z(i5 & 1, z)) {
                if (i7 != 0) {
                    str6 = null;
                } else {
                    str6 = str4;
                }
                i0Var.j0(1043118094);
                d0 d0Var = (d0) i0Var.k(e0.f44707a);
                i0Var.s(false);
                d0Var.getClass();
                q qVarM = k.m(16.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 2, qVar);
                a0 a0VarA = z.a(k.f3587c, androidx.compose.ui.b.f6890m, i0Var, 0);
                int iHashCode = Long.hashCode(i0Var.T);
                androidx.compose.runtime.internal.k kVarM = i0Var.m();
                q qVarD = androidx.compose.ui.j.d(i0Var, qVarM);
                androidx.compose.ui.node.g.N0.getClass();
                function0 = androidx.compose.ui.node.f.b;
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
                d(null, str3, str6, null, i0Var, i5 & 8176, 1);
                c(null, fVar, i0Var, (i5 >> 9) & 112);
                i0Var.s(true);
                str5 = str6;
            } else {
                i0Var.c0();
                str5 = str4;
            }
            y1VarW = i0Var.w();
            if (y1VarW != null) {
                y1VarW.f6839d = new q1(qVar, str, str5, fVar, i2, i3, 1);
            }
        }
        i4 |= 384;
        str4 = str2;
        i5 = i4 | 3072;
        if ((i2 & 24576) == 0) {
            if (i0Var.i(fVar)) {
                i6 = 16384;
            } else {
                i6 = 8192;
            }
            i5 |= i6;
        }
        if ((i5 & 9363) != 9362) {
            z = true;
        } else {
            z = false;
        }
        if (i0Var.Z(i5 & 1, z)) {
            if (i7 != 0) {
                str6 = null;
            } else {
                str6 = str4;
            }
            i0Var.j0(1043118094);
            d0 d0Var2 = (d0) i0Var.k(e0.f44707a);
            i0Var.s(false);
            d0Var2.getClass();
            q qVarM2 = k.m(16.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 2, qVar);
            a0 a0VarA2 = z.a(k.f3587c, androidx.compose.ui.b.f6890m, i0Var, 0);
            int iHashCode2 = Long.hashCode(i0Var.T);
            androidx.compose.runtime.internal.k kVarM2 = i0Var.m();
            q qVarD2 = androidx.compose.ui.j.d(i0Var, qVarM2);
            androidx.compose.ui.node.g.N0.getClass();
            function0 = androidx.compose.ui.node.f.b;
            i0Var.n0();
            if (i0Var.S) {
                i0Var.l(function0);
            } else {
                i0Var.w0();
            }
            androidx.compose.runtime.j.r(i0Var, a0VarA2, androidx.compose.ui.node.f.f7797g);
            androidx.compose.runtime.j.r(i0Var, kVarM2, androidx.compose.ui.node.f.f7796f);
            androidx.compose.runtime.j.r(i0Var, Integer.valueOf(iHashCode2), androidx.compose.ui.node.f.f7800j);
            androidx.compose.runtime.j.q(i0Var, androidx.compose.ui.node.f.f7801k);
            androidx.compose.runtime.j.r(i0Var, qVarD2, androidx.compose.ui.node.f.f7794d);
            d(null, str3, str6, null, i0Var, i5 & 8176, 1);
            c(null, fVar, i0Var, (i5 >> 9) & 112);
            i0Var.s(true);
            str5 = str6;
        } else {
            i0Var.c0();
            str5 = str4;
        }
        y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new q1(qVar, str, str5, fVar, i2, i3, 1);
        }
    }

    public static final void c(q qVar, androidx.compose.runtime.internal.f fVar, m mVar, int i2) {
        q qVar2;
        i0 i0Var = (i0) mVar;
        i0Var.l0(-101742382);
        int i3 = i2 | 6;
        if ((i2 & 48) == 0) {
            i3 |= i0Var.i(fVar) ? 32 : 16;
        }
        if (i0Var.Z(i3 & 1, (i3 & 19) != 18)) {
            i0Var.j0(468356887);
            in.swiggy.android.dls.compose.theme.w wVar = (in.swiggy.android.dls.compose.theme.w) i0Var.k(in.swiggy.android.dls.compose.theme.i0.b);
            i0Var.s(false);
            long jQ1 = wVar.Q1();
            i0Var.j0(1043118094);
            d0 d0Var = (d0) i0Var.k(e0.f44707a);
            i0Var.s(false);
            d0Var.getClass();
            androidx.compose.foundation.shape.f fVarB = androidx.compose.foundation.shape.g.b(16.0f);
            n nVar = n.b;
            q qVarE = n2.e(androidx.compose.foundation.p.d(nVar, jQ1, fVarB), 1.0f);
            int i4 = (i3 << 6) & 7168;
            z0 z0VarD = androidx.compose.foundation.layout.r.d(androidx.compose.ui.b.f6879a, false);
            int iHashCode = Long.hashCode(i0Var.T);
            androidx.compose.runtime.internal.k kVarM = i0Var.m();
            q qVarD = androidx.compose.ui.j.d(i0Var, qVarE);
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
            fVar.invoke(androidx.compose.foundation.layout.w.f3660a, i0Var, Integer.valueOf(((i4 >> 6) & 112) | 6));
            i0Var.s(true);
            qVar2 = nVar;
        } else {
            i0Var.c0();
            qVar2 = qVar;
        }
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new androidx.compose.foundation.text.contextmenu.internal.i(qVar2, fVar, i2, 3, (byte) 0);
        }
    }

    /* JADX WARN: Code duplicated, block: B:23:0x0047  */
    /* JADX WARN: Code duplicated, block: B:25:0x004d  */
    /* JADX WARN: Code duplicated, block: B:26:0x0050  */
    /* JADX WARN: Code duplicated, block: B:30:0x005b  */
    /* JADX WARN: Code duplicated, block: B:31:0x005d  */
    /* JADX WARN: Code duplicated, block: B:34:0x0066 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:35:0x0068  */
    /* JADX WARN: Code duplicated, block: B:36:0x006a  */
    /* JADX WARN: Code duplicated, block: B:39:0x00c7  */
    /* JADX WARN: Code duplicated, block: B:40:0x00cb  */
    /* JADX WARN: Code duplicated, block: B:45:0x0130  */
    /* JADX WARN: Code duplicated, block: B:50:0x016e  */
    /* JADX WARN: Code duplicated, block: B:52:0x0178  */
    /* JADX WARN: Code duplicated, block: B:55:0x0193  */
    /* JADX WARN: Code duplicated, block: B:58:0x01a0  */
    /* JADX WARN: Code duplicated, block: B:60:? A[RETURN, SYNTHETIC] */
    public static final void d(q qVar, String str, String str2, Function2 function2, m mVar, int i2, int i3) {
        String str3;
        String str4;
        boolean z;
        i0 i0Var;
        q qVar2;
        String str5;
        y1 y1VarW;
        String str6;
        Function0 function0;
        int i4;
        str.getClass();
        i0 i0Var2 = (i0) mVar;
        i0Var2.l0(1469741490);
        int i5 = i2 | 6;
        if ((i2 & 48) == 0) {
            str3 = str;
            i5 |= i0Var2.g(str3) ? 32 : 16;
        } else {
            str3 = str;
        }
        int i6 = i3 & 4;
        if (i6 == 0) {
            if ((i2 & 384) == 0) {
                str4 = str2;
                i5 |= i0Var2.g(str4) ? 256 : 128;
            }
            if ((i2 & 3072) == 0) {
                if (i0Var2.i(function2)) {
                    i4 = Barcode.FORMAT_PDF417;
                } else {
                    i4 = 1024;
                }
                i5 |= i4;
            }
            if ((i5 & 1171) != 1170) {
                z = true;
            } else {
                z = false;
            }
            if (i0Var2.Z(i5 & 1, z)) {
                if (i6 != 0) {
                    str6 = null;
                } else {
                    str6 = str4;
                }
                n nVar = n.b;
                q qVarE = n2.e(nVar, 1.0f);
                i0Var2.j0(1043118094);
                z2 z2Var = e0.f44707a;
                d0 d0Var = (d0) com.google.android.gms.internal.mlkit_genai_prompt.a.e(i0Var2, false, (d0) i0Var2.k(z2Var), 1043118094, z2Var);
                i0Var2.s(false);
                d0Var.getClass();
                q qVarO = k.o(qVarE, 2.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 8.0f, 6);
                i2 i2VarA = g2.a(new androidx.compose.foundation.layout.h(1.0f, true, new c0(false)), androidx.compose.ui.b.f6888k, i0Var2, 54);
                int iHashCode = Long.hashCode(i0Var2.T);
                androidx.compose.runtime.internal.k kVarM = i0Var2.m();
                q qVarD = androidx.compose.ui.j.d(i0Var2, qVarO);
                androidx.compose.ui.node.g.N0.getClass();
                function0 = androidx.compose.ui.node.f.b;
                i0Var2.n0();
                if (i0Var2.S) {
                    i0Var2.l(function0);
                } else {
                    i0Var2.w0();
                }
                androidx.compose.runtime.j.r(i0Var2, i2VarA, androidx.compose.ui.node.f.f7797g);
                androidx.compose.runtime.j.r(i0Var2, kVarM, androidx.compose.ui.node.f.f7796f);
                androidx.compose.runtime.j.r(i0Var2, Integer.valueOf(iHashCode), androidx.compose.ui.node.f.f7800j);
                androidx.compose.runtime.j.q(i0Var2, androidx.compose.ui.node.f.f7801k);
                com.facebook.internal.x.g(str3, TextStyleV2.BODY1_NEUTRAL_BOLD, TextColor.TEXT_COLOR_HIGHEST_EMPHASIS, com.swiggy.gandalf.widgets.v2.h.h(i0Var2, qVarD, androidx.compose.ui.node.f.f7794d, 1.0f, false), 0, null, 0, false, null, false, null, null, null, i0Var2, ((i5 >> 3) & 14) | 432, 0, 8176);
                if (str6 != null || StringsKt.T(str6)) {
                    str4 = str6;
                    i0Var = i0Var2;
                    i0Var.j0(895875372);
                } else {
                    i0Var2.j0(897987867);
                    str4 = str6;
                    com.facebook.internal.x.g(str4, TextStyleV2.BODY1_NEUTRAL_REGULAR, TextColor.TEXT_COLOR_MED_EMPHASIS, null, 0, null, 0, false, null, false, null, null, null, i0Var2, ((i5 >> 6) & 14) | 432, 0, 8184);
                    i0Var = i0Var2;
                }
                i0Var.s(false);
                if (function2 == null) {
                    i0Var.j0(898205827);
                } else {
                    i0Var.j0(583163710);
                    function2.invoke(i0Var, Integer.valueOf((i5 >> 9) & 14));
                }
                i0Var.s(false);
                i0Var.s(true);
                qVar2 = nVar;
            } else {
                i0Var = i0Var2;
                i0Var.c0();
                qVar2 = qVar;
            }
            i0 i0Var3 = i0Var;
            str5 = str4;
            y1VarW = i0Var3.w();
            if (y1VarW != null) {
                y1VarW.f6839d = new q1(qVar2, str, str5, function2, i2, i3, 2);
            }
        }
        i5 |= 384;
        str4 = str2;
        if ((i2 & 3072) == 0) {
            if (i0Var2.i(function2)) {
                i4 = Barcode.FORMAT_PDF417;
            } else {
                i4 = 1024;
            }
            i5 |= i4;
        }
        if ((i5 & 1171) != 1170) {
            z = true;
        } else {
            z = false;
        }
        if (i0Var2.Z(i5 & 1, z)) {
            if (i6 != 0) {
                str6 = null;
            } else {
                str6 = str4;
            }
            n nVar2 = n.b;
            q qVarE2 = n2.e(nVar2, 1.0f);
            i0Var2.j0(1043118094);
            z2 z2Var2 = e0.f44707a;
            d0 d0Var2 = (d0) com.google.android.gms.internal.mlkit_genai_prompt.a.e(i0Var2, false, (d0) i0Var2.k(z2Var2), 1043118094, z2Var2);
            i0Var2.s(false);
            d0Var2.getClass();
            q qVarO2 = k.o(qVarE2, 2.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 8.0f, 6);
            i2 i2VarA2 = g2.a(new androidx.compose.foundation.layout.h(1.0f, true, new c0(false)), androidx.compose.ui.b.f6888k, i0Var2, 54);
            int iHashCode2 = Long.hashCode(i0Var2.T);
            androidx.compose.runtime.internal.k kVarM2 = i0Var2.m();
            q qVarD2 = androidx.compose.ui.j.d(i0Var2, qVarO2);
            androidx.compose.ui.node.g.N0.getClass();
            function0 = androidx.compose.ui.node.f.b;
            i0Var2.n0();
            if (i0Var2.S) {
                i0Var2.l(function0);
            } else {
                i0Var2.w0();
            }
            androidx.compose.runtime.j.r(i0Var2, i2VarA2, androidx.compose.ui.node.f.f7797g);
            androidx.compose.runtime.j.r(i0Var2, kVarM2, androidx.compose.ui.node.f.f7796f);
            androidx.compose.runtime.j.r(i0Var2, Integer.valueOf(iHashCode2), androidx.compose.ui.node.f.f7800j);
            androidx.compose.runtime.j.q(i0Var2, androidx.compose.ui.node.f.f7801k);
            com.facebook.internal.x.g(str3, TextStyleV2.BODY1_NEUTRAL_BOLD, TextColor.TEXT_COLOR_HIGHEST_EMPHASIS, com.swiggy.gandalf.widgets.v2.h.h(i0Var2, qVarD2, androidx.compose.ui.node.f.f7794d, 1.0f, false), 0, null, 0, false, null, false, null, null, null, i0Var2, ((i5 >> 3) & 14) | 432, 0, 8176);
            if (str6 != null) {
                str4 = str6;
                i0Var = i0Var2;
                i0Var.j0(895875372);
            } else {
                str4 = str6;
                i0Var = i0Var2;
                i0Var.j0(895875372);
            }
            i0Var.s(false);
            if (function2 == null) {
                i0Var.j0(898205827);
            } else {
                i0Var.j0(583163710);
                function2.invoke(i0Var, Integer.valueOf((i5 >> 9) & 14));
            }
            i0Var.s(false);
            i0Var.s(true);
            qVar2 = nVar2;
        } else {
            i0Var = i0Var2;
            i0Var.c0();
            qVar2 = qVar;
        }
        i0 i0Var4 = i0Var;
        str5 = str4;
        y1VarW = i0Var4.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new q1(qVar2, str, str5, function2, i2, i3, 2);
        }
    }

    public static final void e(Function0 function0, Function0 function1, m mVar, int i2) {
        function0.getClass();
        function1.getClass();
        i0 i0Var = (i0) mVar;
        i0Var.l0(-1449466644);
        int i3 = (i0Var.i(function0) ? 4 : 2) | i2 | (i0Var.i(function1) ? 32 : 16);
        if (i0Var.Z(i3 & 1, (i3 & 19) != 18)) {
            boolean z = (i3 & 112) == 32;
            Object objU = i0Var.U();
            if (z || objU == l.f6605a) {
                objU = new v1(4, function1);
                i0Var.t0(objU);
            }
            androidx.compose.ui.window.c.a((Function0) objU, null, androidx.compose.runtime.internal.g.d(1791868867, new h(function0, function1, 0), i0Var), i0Var, 384, 2);
        } else {
            i0Var.c0();
        }
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new h(function0, function1, i2, 1);
        }
    }

    public static final void f(Function0 function0, Function0 function1, m mVar, int i2) {
        long jA;
        i0 i0Var = (i0) mVar;
        i0Var.l0(-1707596489);
        int i3 = i2 | (i0Var.i(function0) ? 4 : 2) | (i0Var.i(function1) ? 32 : 16);
        if (i0Var.Z(i3 & 1, (i3 & 19) != 18)) {
            if (in.swiggy.android.foodcartcommons.services.c.F((ThemeType) i0Var.k(s.f37745a))) {
                i0Var.j0(-1414155913);
                i0Var.j0(468356887);
                jA = com.airbnb.lottie.compose.a.a(i0Var, false, (in.swiggy.android.dls.compose.theme.w) i0Var.k(in.swiggy.android.dls.compose.theme.i0.b), false);
            } else {
                i0Var.j0(-1414099152);
                i0Var.s(false);
                jA = androidx.compose.ui.graphics.a0.f7009e;
            }
            androidx.compose.foundation.shape.f fVarB = androidx.compose.foundation.shape.g.b(20.0f);
            n nVar = n.b;
            q qVarO = k.o(k.m(16.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 2, androidx.compose.foundation.p.d(nVar, jA, fVarB)), in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 20.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 16.0f, 5);
            z0 z0VarD = androidx.compose.foundation.layout.r.d(androidx.compose.ui.b.f6879a, false);
            int iHashCode = Long.hashCode(i0Var.T);
            androidx.compose.runtime.internal.k kVarM = i0Var.m();
            q qVarD = androidx.compose.ui.j.d(i0Var, qVarO);
            androidx.compose.ui.node.g.N0.getClass();
            Function0 function2 = androidx.compose.ui.node.f.b;
            i0Var.n0();
            if (i0Var.S) {
                i0Var.l(function2);
            } else {
                i0Var.w0();
            }
            Function2 function3 = androidx.compose.ui.node.f.f7797g;
            androidx.compose.runtime.j.r(i0Var, z0VarD, function3);
            Function2 function4 = androidx.compose.ui.node.f.f7796f;
            androidx.compose.runtime.j.r(i0Var, kVarM, function4);
            Integer numValueOf = Integer.valueOf(iHashCode);
            Function2 function5 = androidx.compose.ui.node.f.f7800j;
            androidx.compose.runtime.j.r(i0Var, numValueOf, function5);
            Function1 function6 = androidx.compose.ui.node.f.f7801k;
            androidx.compose.runtime.j.q(i0Var, function6);
            Function2 function7 = androidx.compose.ui.node.f.f7794d;
            androidx.compose.runtime.j.r(i0Var, qVarD, function7);
            a0 a0VarA = z.a(k.f3587c, androidx.compose.ui.b.f6890m, i0Var, 0);
            int iHashCode2 = Long.hashCode(i0Var.T);
            androidx.compose.runtime.internal.k kVarM2 = i0Var.m();
            q qVarD2 = androidx.compose.ui.j.d(i0Var, nVar);
            i0Var.n0();
            if (i0Var.S) {
                i0Var.l(function2);
            } else {
                i0Var.w0();
            }
            androidx.compose.runtime.j.r(i0Var, a0VarA, function3);
            androidx.compose.runtime.j.r(i0Var, kVarM2, function4);
            androidx.activity.a.u(iHashCode2, i0Var, function5, i0Var, function6);
            androidx.compose.runtime.j.r(i0Var, qVarD2, function7);
            com.facebook.internal.x.g("Are you sure you want to delete voice directions?", TextStyleV2.SUBHEADING1_NEUTRAL_BLACK, TextColor.TEXT_COLOR_HIGHEST_EMPHASIS, n2.e(nVar, 1.0f), 2, null, 0, false, null, false, null, null, null, i0Var, 28086, 0, 8160);
            q qVarE = n2.e(nVar, 1.0f);
            i0Var.j0(1043118094);
            d0 d0Var = (d0) i0Var.k(e0.f44707a);
            i0Var.s(false);
            d0Var.getClass();
            com.facebook.internal.x.g("This voice direction will get permanently deleted. ", TextStyleV2.BODY1_NEUTRAL_REGULAR, TextColor.TEXT_COLOR_MED_EMPHASIS, k.o(qVarE, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 4.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 13), 2, null, 0, false, null, false, null, null, null, i0Var, 25014, 0, 8160);
            n1.a(i0Var, n2.o(nVar, 24.0f));
            q qVarE2 = n2.e(nVar, 1.0f);
            i2 i2VarA = g2.a(new androidx.compose.foundation.layout.h(16.0f, true, new c0(false)), androidx.compose.ui.b.f6887j, i0Var, 6);
            int iHashCode3 = Long.hashCode(i0Var.T);
            androidx.compose.runtime.internal.k kVarM3 = i0Var.m();
            q qVarD3 = androidx.compose.ui.j.d(i0Var, qVarE2);
            i0Var.n0();
            if (i0Var.S) {
                i0Var.l(function2);
            } else {
                i0Var.w0();
            }
            androidx.compose.runtime.j.r(i0Var, i2VarA, function3);
            androidx.compose.runtime.j.r(i0Var, kVarM3, function4);
            androidx.activity.a.u(iHashCode3, i0Var, function5, i0Var, function6);
            androidx.compose.runtime.j.r(i0Var, qVarD3, function7);
            o oVar = new o(null);
            ButtonElevationConfig buttonElevationConfig = ButtonElevationConfig.OFF;
            in.swiggy.android.dls.compose.superbutton.l lVar = in.swiggy.android.dls.compose.superbutton.l.b;
            in.swiggy.android.dls.compose.superbutton.b bVar = in.swiggy.android.dls.compose.superbutton.b.f44479c;
            in.swiggy.android.dls.compose.superbutton.e eVar = in.swiggy.android.dls.compose.superbutton.e.f44492a;
            in.swiggy.android.dls.compose.superbutton.w wVar = in.swiggy.android.dls.compose.superbutton.w.f44519a;
            in.swiggy.android.dls.compose.superbutton.r rVar = in.swiggy.android.dls.compose.superbutton.r.b;
            in.swiggy.android.instamart_widgets.di.b.i(new in.swiggy.android.dls.compose.superbutton.y(oVar, lVar, bVar, eVar, wVar, rVar, buttonElevationConfig, "No", (String) null, (in.swiggy.android.dls.compose.superbutton.i) null, function1, 1792), j2.a(nVar, 1.0f), null, null, null, null, i0Var, 0, 60);
            i0Var = i0Var;
            in.swiggy.android.instamart_widgets.di.b.i(new in.swiggy.android.dls.compose.superbutton.y(new o(null), in.swiggy.android.dls.compose.superbutton.k.b, bVar, eVar, wVar, rVar, buttonElevationConfig, "Yes", (String) null, (in.swiggy.android.dls.compose.superbutton.i) null, function0, 1792), j2.a(nVar, 1.0f), null, null, null, null, i0Var, 0, 60);
            a1.x(i0Var, true, true, true);
        } else {
            i0Var.c0();
        }
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new h(function0, function1, i2, 2);
        }
    }
}
