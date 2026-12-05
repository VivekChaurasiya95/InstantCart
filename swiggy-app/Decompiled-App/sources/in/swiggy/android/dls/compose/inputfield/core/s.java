package in.swiggy.android.dls.compose.inputfield.core;

import android.content.Context;
import androidx.compose.foundation.layout.IntrinsicSize;
import androidx.compose.foundation.layout.g2;
import androidx.compose.foundation.layout.i2;
import androidx.compose.foundation.layout.j2;
import androidx.compose.foundation.layout.k2;
import androidx.compose.foundation.layout.n1;
import androidx.compose.foundation.layout.n2;
import androidx.compose.foundation.layout.v2;
import androidx.compose.foundation.text.e0;
import androidx.compose.foundation.text.g1;
import androidx.compose.foundation.text.selection.y0;
import androidx.compose.foundation.text.z1;
import androidx.compose.runtime.h1;
import androidx.compose.runtime.i0;
import androidx.compose.runtime.w0;
import androidx.compose.runtime.y1;
import androidx.compose.runtime.y2;
import androidx.compose.ui.focus.t;
import androidx.compose.ui.graphics.a0;
import androidx.compose.ui.input.pointer.PointerInputEventHandler;
import androidx.compose.ui.input.pointer.f0;
import androidx.compose.ui.layout.z0;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import androidx.compose.ui.platform.i1;
import androidx.compose.ui.text.b1;
import androidx.compose.ui.text.h0;
import androidx.compose.ui.text.input.y;
import com.facebook.internal.x;
import com.google.mlkit.vision.barcode.common.Barcode;
import com.newrelic.agent.android.util.SafeJsonPrimitive;
import com.newrelic.agent.android.util.Streams;
import defpackage.w;
import in.swiggy.android.dls.button.TextButton;
import in.swiggy.android.dls.button.TextButtonSize;
import in.swiggy.android.dls.compose.addbutton.u;
import in.swiggy.android.dls.compose.inputfield.model.DlsKeyboardType;
import in.swiggy.android.dls.compose.inputfield.model.z;
import in.swiggy.android.dls.icon.IconColor;
import in.swiggy.android.dls.textview.TextColor;
import in.swiggy.android.dls.textview.TextStyle;
import in.swiggy.android.dls.textview.TextStyleV2;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.params.Ed448PrivateKeyParameters;

/* JADX INFO: loaded from: classes.dex */
public abstract class s {
    public static final void a(final in.swiggy.android.dls.compose.inputfield.model.r rVar, final h1 h1Var, final boolean z, final Function1 function1, androidx.compose.runtime.m mVar, final int i2) {
        int i3;
        h1Var.getClass();
        function1.getClass();
        i0 i0Var = (i0) mVar;
        i0Var.l0(-103512543);
        int i4 = i2 & 6;
        k2 k2Var = k2.f3597a;
        if (i4 == 0) {
            i3 = (i0Var.g(k2Var) ? 4 : 2) | i2;
        } else {
            i3 = i2;
        }
        if ((i2 & 48) == 0) {
            i3 |= i0Var.g(rVar) ? 32 : 16;
        }
        if ((i2 & 384) == 0) {
            i3 |= i0Var.g(h1Var) ? 256 : 128;
        }
        if ((i2 & 3072) == 0) {
            i3 |= i0Var.h(z) ? Barcode.FORMAT_PDF417 : 1024;
        }
        if ((i2 & 24576) == 0) {
            i3 |= i0Var.i(function1) ? 16384 : 8192;
        }
        if ((i3 & 9363) == 9362 && i0Var.I()) {
            i0Var.c0();
        } else {
            y2 y2VarB = androidx.compose.animation.core.e.b(((Boolean) h1Var.getValue()).booleanValue() ? in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO : 180.0f, null, null, null, i0Var, 0, 30);
            i0Var.j0(1849434622);
            Object objU = i0Var.U();
            w0 w0Var = androidx.compose.runtime.l.f6605a;
            if (objU == w0Var) {
                objU = w.d(i0Var);
            }
            androidx.compose.ui.focus.r rVar2 = (androidx.compose.ui.focus.r) objU;
            int i5 = 0;
            i0Var.s(false);
            androidx.compose.ui.focus.j jVar = (androidx.compose.ui.focus.j) i0Var.k(i1.f8067i);
            i0Var.j0(-1746271574);
            int i6 = i3 & 896;
            boolean zI = (i6 == 256) | i0Var.i(jVar);
            Object objU2 = i0Var.U();
            int i7 = 6;
            if (zI || objU2 == w0Var) {
                objU2 = new androidx.compose.foundation.relocation.f(i7, h1Var, jVar, rVar2);
                i0Var.t0(objU2);
            }
            Function0 function0 = (Function0) objU2;
            i0Var.s(false);
            String str = (String) rVar.f44423c.getValue();
            TextColor textColor = TextColor.TEXT_COLOR_HIGHEST_EMPHASIS;
            TextStyleV2 textStyleV2 = TextStyleV2.BODY1_NEUTRAL_MEDIUM;
            androidx.compose.ui.n nVar = androidx.compose.ui.n.b;
            androidx.compose.ui.q qVarO = androidx.compose.foundation.layout.k.o(nVar, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 4.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 11);
            androidx.compose.ui.f fVar = androidx.compose.ui.b.f6888k;
            int i8 = i3;
            x.g(str, textStyleV2, textColor, k2Var.b(qVarO, fVar), 0, null, 0, false, null, false, null, null, null, i0Var, 432, 0, 8176);
            y yVar = (y) rVar.f44424d.getValue();
            androidx.compose.foundation.text.h1 h1Var2 = new androidx.compose.foundation.text.h1(i5, 4, 6, 115);
            b1 b1VarB = b1.b(com.google.android.gms.dynamite.f.q0(i0Var).f44744m, o.c(z, i0Var), 0L, null, null, 0L, 0, 0L, null, null, 16777214);
            androidx.compose.ui.q qVarC = t.c(k2Var.b(nVar, fVar), rVar2);
            i0Var.j0(-1746271574);
            int i9 = i8 & 112;
            boolean z2 = (i6 == 256) | ((i8 & 57344) == 16384) | (i9 == 32);
            Object objU3 = i0Var.U();
            int i10 = 3;
            if (z2 || objU3 == w0Var) {
                objU3 = new e0(i10, h1Var, function1, rVar);
                i0Var.t0(objU3);
            }
            i0Var.s(false);
            androidx.compose.ui.q qVarI = n1.i(androidx.compose.ui.focus.c.b(qVarC, (Function1) objU3), IntrinsicSize.Min);
            i0Var.j0(5004770);
            boolean z3 = i9 == 32;
            Object objU4 = i0Var.U();
            if (z3 || objU4 == w0Var) {
                objU4 = new androidx.compose.foundation.w(rVar, 22);
                i0Var.t0(objU4);
            }
            i0Var.s(false);
            androidx.compose.foundation.text.k.a(yVar, (Function1) objU4, qVarI, false, b1VarB, h1Var2, null, true, 0, 0, null, null, null, null, null, i0Var, 102236160, 0, 65176);
            androidx.compose.ui.graphics.painter.c cVarA0 = com.google.android.play.core.appupdate.b.A0(in.swiggy.android.dls.i.dls_ic_chevron_up_12dp, i0Var, 0);
            androidx.compose.ui.q qVarO2 = androidx.compose.foundation.layout.k.o(k2Var.b(nVar, fVar), 4.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 14);
            i0Var.j0(5004770);
            boolean zG = i0Var.g(function0);
            Object objU5 = i0Var.U();
            if (zG || objU5 == w0Var) {
                objU5 = new y0(3, function0);
                i0Var.t0(objU5);
            }
            i0Var.s(false);
            androidx.compose.ui.q qVarB = androidx.compose.ui.semantics.r.b(qVarO2, false, (Function1) objU5);
            Unit unit = Unit.f87273a;
            i0Var.j0(5004770);
            boolean zG2 = i0Var.g(function0);
            Object objU6 = i0Var.U();
            if (zG2 || objU6 == w0Var) {
                objU6 = new z1(function0, 1);
                i0Var.t0(objU6);
            }
            i0Var.s(false);
            androidx.compose.foundation.p.a(cVarA0, null, androidx.compose.ui.draw.h.d(f0.a(qVarB, unit, (PointerInputEventHandler) objU6), ((Number) y2VarB.getValue()).floatValue()), null, null, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, null, i0Var, 48, 120);
            i0Var = i0Var;
            com.google.android.gms.internal.mlkit_genai_prompt.a.m(i0Var, i0Var);
            androidx.compose.ui.q qVarB2 = k2Var.b(androidx.compose.foundation.layout.k.o(nVar, 8.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 8.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 10), fVar);
            com.google.android.gms.dynamite.f.p0(i0Var).getClass();
            androidx.compose.ui.q qVarG = n2.g(n2.s(qVarB2, 2.0f), 20.0f);
            com.google.android.gms.dynamite.f.p0(i0Var).getClass();
            n1.a(i0Var, androidx.compose.foundation.p.d(qVarG, com.google.android.gms.dynamite.f.b0(i0Var).j0(), androidx.compose.foundation.shape.g.b(16.0f)));
        }
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new Function2() { // from class: in.swiggy.android.dls.compose.inputfield.core.c
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    s.a(rVar, h1Var, z, function1, (androidx.compose.runtime.m) obj, androidx.compose.runtime.j.t(i2 | 1));
                    return Unit.f87273a;
                }
            };
        }
    }

    public static final void b(in.swiggy.android.dls.compose.inputfield.model.l lVar, androidx.compose.runtime.m mVar, int i2) {
        int i3;
        i0 i0Var = (i0) mVar;
        i0Var.l0(1704199927);
        int i4 = i2 & 6;
        int i5 = 4;
        androidx.compose.ui.n nVar = androidx.compose.ui.n.b;
        if (i4 == 0) {
            i3 = (i0Var.g(nVar) ? 4 : 2) | i2;
        } else {
            i3 = i2;
        }
        if ((i2 & 48) == 0) {
            i3 |= i0Var.g(lVar) ? 32 : 16;
        }
        if ((i3 & 19) == 18 && i0Var.I()) {
            i0Var.c0();
        } else {
            String str = lVar.f44403a;
            if (str != null) {
                i0Var.j0(1849434622);
                Object objU = i0Var.U();
                if (objU == androidx.compose.runtime.l.f6605a) {
                    objU = new u(i5);
                    i0Var.t0(objU);
                }
                i0Var.s(false);
                androidx.compose.ui.q qVarE = n2.e(androidx.compose.ui.semantics.r.a(nVar, (Function1) objU), 1.0f);
                long j2 = lVar.f44404c;
                com.google.android.gms.internal.mlkit_genai_prompt.a.m(i0Var, i0Var);
                androidx.compose.ui.q qVarD = androidx.compose.foundation.p.d(qVarE, j2, androidx.compose.foundation.shape.g.c(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 16.0f, 16.0f));
                com.google.android.gms.dynamite.f.p0(i0Var).getClass();
                com.google.android.gms.dynamite.f.p0(i0Var).getClass();
                com.google.android.gms.dynamite.f.p0(i0Var).getClass();
                com.google.android.gms.dynamite.f.p0(i0Var).getClass();
                x.f(str, TextStyle.BODY3_MEDIUM, lVar.b, androidx.compose.foundation.layout.k.n(qVarD, 16.0f, 8.0f, 16.0f, 8.0f), lVar.f44405d, null, 2, false, null, false, i0Var, 1572912, 928);
            }
        }
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new androidx.compose.foundation.lazy.m(lVar, i2);
        }
    }

    /* JADX WARN: Code duplicated, block: B:100:0x0331  */
    /* JADX WARN: Code duplicated, block: B:103:0x038c  */
    /* JADX WARN: Code duplicated, block: B:105:0x038f  */
    /* JADX WARN: Code duplicated, block: B:106:0x0391  */
    /* JADX WARN: Code duplicated, block: B:108:0x0395  */
    /* JADX WARN: Code duplicated, block: B:111:0x03b5  */
    /* JADX WARN: Code duplicated, block: B:112:0x03ca  */
    /* JADX WARN: Code duplicated, block: B:114:0x03d3  */
    /* JADX WARN: Code duplicated, block: B:116:0x03e0  */
    /* JADX WARN: Code duplicated, block: B:118:0x03fd  */
    /* JADX WARN: Code duplicated, block: B:121:0x041f  */
    /* JADX WARN: Code duplicated, block: B:123:0x0423  */
    /* JADX WARN: Code duplicated, block: B:125:0x0430  */
    /* JADX WARN: Code duplicated, block: B:126:0x0444  */
    /* JADX WARN: Code duplicated, block: B:130:0x045d  */
    /* JADX WARN: Code duplicated, block: B:131:0x0460  */
    /* JADX WARN: Code duplicated, block: B:134:0x046a  */
    /* JADX WARN: Code duplicated, block: B:135:0x046d  */
    /* JADX WARN: Code duplicated, block: B:141:0x047f  */
    /* JADX WARN: Code duplicated, block: B:144:0x04e4  */
    /* JADX WARN: Code duplicated, block: B:145:0x04e8  */
    /* JADX WARN: Code duplicated, block: B:148:0x04f5  */
    /* JADX WARN: Code duplicated, block: B:149:0x04ff  */
    /* JADX WARN: Code duplicated, block: B:151:0x0508  */
    /* JADX WARN: Code duplicated, block: B:152:0x050a  */
    /* JADX WARN: Code duplicated, block: B:155:0x0513  */
    /* JADX WARN: Code duplicated, block: B:156:0x0515  */
    /* JADX WARN: Code duplicated, block: B:159:0x0524  */
    /* JADX WARN: Code duplicated, block: B:160:0x0526  */
    /* JADX WARN: Code duplicated, block: B:166:0x0536  */
    /* JADX WARN: Code duplicated, block: B:170:0x055e  */
    /* JADX WARN: Code duplicated, block: B:171:0x0563 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:172:0x0565  */
    /* JADX WARN: Code duplicated, block: B:174:0x056b  */
    /* JADX WARN: Code duplicated, block: B:175:0x059b  */
    /* JADX WARN: Code duplicated, block: B:177:0x059f  */
    /* JADX WARN: Code duplicated, block: B:180:0x05a7  */
    /* JADX WARN: Code duplicated, block: B:189:0x05d1  */
    /* JADX WARN: Code duplicated, block: B:190:0x05d3  */
    /* JADX WARN: Code duplicated, block: B:193:0x05dd  */
    /* JADX WARN: Code duplicated, block: B:194:0x05df  */
    /* JADX WARN: Code duplicated, block: B:197:0x05e7  */
    /* JADX WARN: Code duplicated, block: B:198:0x05e9  */
    /* JADX WARN: Code duplicated, block: B:201:0x05ed  */
    /* JADX WARN: Code duplicated, block: B:202:0x05ef  */
    /* JADX WARN: Code duplicated, block: B:205:0x05f8 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:206:0x05fa  */
    /* JADX WARN: Code duplicated, block: B:211:0x0675  */
    /* JADX WARN: Code duplicated, block: B:213:0x067d  */
    /* JADX WARN: Code duplicated, block: B:216:0x068d  */
    /* JADX WARN: Code duplicated, block: B:218:0x069b  */
    /* JADX WARN: Code duplicated, block: B:224:0x06b0  */
    /* JADX WARN: Code duplicated, block: B:230:0x06cc  */
    /* JADX WARN: Code duplicated, block: B:232:0x06d5  */
    /* JADX WARN: Code duplicated, block: B:234:0x06e9  */
    /* JADX WARN: Code duplicated, block: B:235:0x06eb  */
    /* JADX WARN: Code duplicated, block: B:239:0x06f5  */
    /* JADX WARN: Code duplicated, block: B:241:0x0713  */
    /* JADX WARN: Code duplicated, block: B:243:0x0716  */
    /* JADX WARN: Code duplicated, block: B:249:0x073f  */
    /* JADX WARN: Code duplicated, block: B:251:0x0748  */
    /* JADX WARN: Code duplicated, block: B:253:0x074c  */
    /* JADX WARN: Code duplicated, block: B:255:0x0755  */
    /* JADX WARN: Code duplicated, block: B:57:0x013b  */
    /* JADX WARN: Code duplicated, block: B:60:0x0154  */
    /* JADX WARN: Code duplicated, block: B:63:0x017b  */
    /* JADX WARN: Code duplicated, block: B:64:0x0188  */
    /* JADX WARN: Code duplicated, block: B:67:0x01a0  */
    /* JADX WARN: Code duplicated, block: B:68:0x01a4  */
    /* JADX WARN: Code duplicated, block: B:74:0x01af  */
    /* JADX WARN: Code duplicated, block: B:76:0x01b3  */
    /* JADX WARN: Code duplicated, block: B:77:0x01b7  */
    /* JADX WARN: Code duplicated, block: B:79:0x01ba  */
    /* JADX WARN: Code duplicated, block: B:80:0x01bd  */
    /* JADX WARN: Code duplicated, block: B:83:0x01cb  */
    /* JADX WARN: Code duplicated, block: B:84:0x01eb  */
    /* JADX WARN: Code duplicated, block: B:86:0x01ef  */
    /* JADX WARN: Code duplicated, block: B:87:0x029f  */
    /* JADX WARN: Code duplicated, block: B:89:0x02c1  */
    /* JADX WARN: Code duplicated, block: B:92:0x02f6  */
    /* JADX WARN: Code duplicated, block: B:95:0x031c  */
    /* JADX WARN: Code duplicated, block: B:96:0x031e  */
    public static final void c(final in.swiggy.android.dls.compose.inputfield.model.q qVar, boolean z, final Function1 function1, final Function1 function2, final androidx.compose.ui.focus.r rVar, y yVar, final Function1 function3, androidx.compose.runtime.m mVar, final int i2) {
        int i3;
        Function2 function4;
        Object objU;
        w0 w0Var;
        androidx.compose.foundation.interaction.l lVar;
        Object objU2;
        h1 h1Var;
        Object objU3;
        h1 h1Var2;
        z zVar;
        in.swiggy.android.dls.compose.inputfield.model.p pVar;
        in.swiggy.android.dls.compose.inputfield.model.x xVar;
        in.swiggy.android.dls.compose.inputfield.model.w wVar;
        com.facebook.appevents.cloudbridge.c cVar;
        Function2 function5;
        androidx.compose.ui.n nVar;
        boolean z2;
        int i4;
        char c2;
        int i5;
        z zVar2;
        h1 h1Var3;
        in.swiggy.android.dls.compose.inputfield.model.p pVar2;
        char c3;
        Function1 function6;
        Object objF;
        boolean z3;
        boolean zG;
        Object objU4;
        int i6;
        int i7;
        z zVar3;
        boolean z4;
        boolean z5;
        long jF0;
        long j2;
        int i8;
        boolean z6;
        int i9;
        boolean z7;
        boolean z8;
        Object objU5;
        int i10;
        androidx.compose.ui.n nVar2;
        Function2 function7;
        i0 i0Var;
        boolean z9;
        in.swiggy.android.dls.compose.inputfield.model.x xVar2;
        int i11;
        boolean z10;
        boolean z11;
        int i12;
        boolean z12;
        boolean z13;
        Object objU6;
        w0 w0Var2;
        y yVar2;
        boolean z14;
        Context context;
        Object tVar;
        final boolean z15;
        boolean z16;
        boolean z17;
        Object objU7;
        in.swiggy.android.dls.compose.inputfield.model.t tVar2;
        in.swiggy.android.dls.a aVar;
        in.swiggy.android.dls.icon.compose.b bVar;
        in.swiggy.android.dls.icon.compose.b bVar2;
        String str;
        boolean z18;
        boolean z19;
        boolean z20;
        boolean z21;
        boolean z22;
        Object jVar;
        String str2;
        int iHashCode;
        IconColor iconColor;
        boolean z23 = z;
        qVar.getClass();
        function1.getClass();
        function2.getClass();
        rVar.getClass();
        yVar.getClass();
        function3.getClass();
        i0 i0Var2 = (i0) mVar;
        i0Var2.l0(-1450884292);
        int i13 = i2 | (i0Var2.g(qVar) ? 4 : 2) | (i0Var2.h(z23) ? 32 : 16) | (i0Var2.i(function1) ? 256 : 128) | (i0Var2.i(function2) ? Barcode.FORMAT_PDF417 : 1024) | (i0Var2.g(rVar) ? 16384 : 8192) | (i0Var2.g(yVar) ? 131072 : Streams.DEFAULT_BUFFER_SIZE) | (i0Var2.i(function3) ? 1048576 : 524288) | (i0Var2.h(true) ? 8388608 : 4194304) | (i0Var2.g(null) ? 67108864 : 33554432);
        if ((i13 & 38347923) == 38347922 && i0Var2.I()) {
            i0Var2.c0();
            yVar2 = yVar;
            z15 = z23;
        } else {
            com.google.android.gms.dynamite.f.p0(i0Var2).getClass();
            androidx.compose.ui.n nVar3 = androidx.compose.ui.n.b;
            androidx.compose.ui.q qVarE = n2.e(androidx.compose.foundation.layout.k.m(16.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 2, nVar3), 1.0f);
            androidx.compose.ui.f fVar = androidx.compose.ui.b.f6888k;
            i2 i2VarA = g2.a(androidx.compose.foundation.layout.k.f3586a, fVar, i0Var2, 48);
            int iHashCode2 = Long.hashCode(i0Var2.T);
            androidx.compose.runtime.internal.k kVarM = i0Var2.m();
            androidx.compose.ui.q qVarD = androidx.compose.ui.j.d(i0Var2, qVarE);
            androidx.compose.ui.node.g.N0.getClass();
            Function0 function0 = androidx.compose.ui.node.f.b;
            i0Var2.n0();
            if (i0Var2.S) {
                i0Var2.l(function0);
            } else {
                i0Var2.w0();
            }
            Function2 function8 = androidx.compose.ui.node.f.f7797g;
            androidx.compose.runtime.j.r(i0Var2, i2VarA, function8);
            Function2 function9 = androidx.compose.ui.node.f.f7796f;
            androidx.compose.runtime.j.r(i0Var2, kVarM, function9);
            Function2 function10 = androidx.compose.ui.node.f.f7800j;
            if (i0Var2.S) {
                i3 = i13;
            } else {
                i3 = i13;
                if (!Intrinsics.e(i0Var2.U(), Integer.valueOf(iHashCode2))) {
                }
                function4 = androidx.compose.ui.node.f.f7794d;
                androidx.compose.runtime.j.r(i0Var2, qVarD, function4);
                androidx.compose.ui.focus.j jVar2 = (androidx.compose.ui.focus.j) i0Var2.k(i1.f8067i);
                i0Var2.j0(1849434622);
                objU = i0Var2.U();
                w0Var = androidx.compose.runtime.l.f6605a;
                if (objU == w0Var) {
                    objU = androidx.camera.camera2.internal.l.e(i0Var2);
                }
                lVar = (androidx.compose.foundation.interaction.l) objU;
                i0Var2.s(false);
                Object[] objArr = new Object[0];
                i0Var2.j0(1849434622);
                objU2 = i0Var2.U();
                if (objU2 == w0Var) {
                    objU2 = new in.swiggy.android.commons.utils.q(19);
                    i0Var2.t0(objU2);
                }
                i0Var2.s(false);
                h1Var = (h1) androidx.compose.runtime.saveable.k.d(objArr, (Function0) objU2, i0Var2, 48);
                Object[] objArr2 = new Object[0];
                i0Var2.j0(1849434622);
                objU3 = i0Var2.U();
                if (objU3 == w0Var) {
                    objU3 = new in.swiggy.android.commons.utils.q(20);
                    i0Var2.t0(objU3);
                }
                i0Var2.s(false);
                h1Var2 = (h1) androidx.compose.runtime.saveable.k.d(objArr2, (Function0) objU3, i0Var2, 48);
                zVar = qVar.f44421c;
                pVar = qVar.f44422d;
                if (zVar instanceof in.swiggy.android.dls.compose.inputfield.model.x) {
                    xVar = (in.swiggy.android.dls.compose.inputfield.model.x) zVar;
                } else {
                    xVar = null;
                }
                if (xVar != null || (cVar = xVar.f44438d) == null) {
                    if (zVar instanceof in.swiggy.android.dls.compose.inputfield.model.w) {
                        wVar = (in.swiggy.android.dls.compose.inputfield.model.w) zVar;
                    } else {
                        wVar = null;
                    }
                    if (wVar != null) {
                        cVar = wVar.f44435e;
                    } else {
                        cVar = null;
                    }
                }
                i0Var2.j0(1700792313);
                if (cVar == null) {
                    function6 = function2;
                    zVar2 = zVar;
                    pVar2 = pVar;
                    function5 = function10;
                    nVar = nVar3;
                    h1Var3 = h1Var2;
                    z2 = false;
                    c3 = 2048;
                    i4 = 1849434622;
                    c2 = SafeJsonPrimitive.NULL_CHAR;
                    i5 = 3;
                } else if (cVar instanceof in.swiggy.android.dls.compose.inputfield.model.s) {
                    i0Var2.j0(-1406250742);
                    function5 = function10;
                    i5 = 3;
                    z2 = false;
                    x.f("🇮🇳 +91", TextStyle.BODY1_MEDIUM, TextColor.TEXT_COLOR_HIGHEST_EMPHASIS, new v2(fVar), 0, new androidx.compose.ui.text.style.j(3), 0, false, null, false, i0Var2, 432, 976);
                    com.google.android.gms.internal.mlkit_genai_prompt.a.m(i0Var2, i0Var2);
                    nVar = nVar3;
                    androidx.compose.ui.q qVarThen = androidx.compose.foundation.layout.k.o(nVar3, 8.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 8.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 10).then(new v2(fVar));
                    com.google.android.gms.dynamite.f.p0(i0Var2).getClass();
                    androidx.compose.ui.q qVarG = n2.g(n2.s(qVarThen, 2.0f), 20.0f);
                    com.google.android.gms.dynamite.f.p0(i0Var2).getClass();
                    n1.a(i0Var2, androidx.compose.foundation.p.d(qVarG, com.google.android.gms.dynamite.f.b0(i0Var2).j0(), androidx.compose.foundation.shape.g.b(16.0f)));
                    i0Var2.s(false);
                    c2 = ' ';
                    zVar2 = zVar;
                    function6 = function2;
                    i0Var2 = i0Var2;
                    i4 = 1849434622;
                    h1Var3 = h1Var2;
                    pVar2 = pVar;
                    c3 = 2048;
                } else {
                    function5 = function10;
                    nVar = nVar3;
                    z2 = false;
                    i4 = 1849434622;
                    c2 = SafeJsonPrimitive.NULL_CHAR;
                    i5 = 3;
                    if (cVar instanceof in.swiggy.android.dls.compose.inputfield.model.r) {
                        throw w.y(-876648269, i0Var2, false);
                    }
                    i0Var2.j0(-876620749);
                    zVar2 = zVar;
                    h1Var3 = h1Var2;
                    pVar2 = pVar;
                    c3 = 2048;
                    a((in.swiggy.android.dls.compose.inputfield.model.r) cVar, h1Var3, z23, function2, i0Var2, ((i3 << 6) & 7168) | 6 | ((i3 << 3) & 57344));
                    function6 = function2;
                    i0Var2 = i0Var2;
                    z23 = z23;
                    i0Var2.s(false);
                }
                objF = androidx.compose.ui.unit.a.f(i4, i0Var2, z2);
                if (objF == w0Var) {
                    objF = new in.swiggy.android.analytics.newrelic.h(15);
                    i0Var2.t0(objF);
                }
                i0Var2.s(z2);
                androidx.compose.ui.q qVarC = t.c(in.swiggy.android.feature.logout.a.d(androidx.compose.ui.semantics.r.a(nVar, (Function1) objF), null), rVar);
                i0Var2.j0(-1746271574);
                if ((i3 & 7168) == c3) {
                    z3 = true;
                } else {
                    z3 = z2;
                }
                zG = z3 | i0Var2.g(h1Var) | i0Var2.g(h1Var3);
                objU4 = i0Var2.U();
                if (zG || objU4 == w0Var) {
                    objU4 = new e0(5, function6, h1Var3, h1Var);
                    i0Var2.t0(objU4);
                }
                i0Var2.s(z2);
                androidx.compose.ui.q qVarA = j2.a(n2.o(androidx.compose.ui.focus.c.b(qVarC, (Function1) objU4), 46.0f), 1.0f);
                b1 b1VarB = b1.b(com.google.android.gms.dynamite.f.r0(i0Var2).r, o.c(z23, i0Var2), 0L, null, null, 0L, 0, 0L, new h0(true), null, 16252926);
                androidx.compose.foundation.text.h1 h1Var4 = androidx.compose.foundation.text.h1.f4731e;
                in.swiggy.android.dls.compose.inputfield.model.p pVar3 = pVar2;
                DlsKeyboardType dlsKeyboardType = pVar3.f44416a;
                dlsKeyboardType.getClass();
                i6 = n.f44380a[dlsKeyboardType.ordinal()];
                if (i6 != 1) {
                    i7 = i5;
                } else {
                    if (i6 == 2) {
                        androidx.work.impl.model.p.j();
                        return;
                    }
                    i7 = 1;
                }
                androidx.compose.foundation.text.h1 h1VarA = androidx.compose.foundation.text.h1.a(pVar3.b, i7, pVar3.f44417c, Ed448PrivateKeyParameters.SIGNATURE_SIZE);
                g1 g1VarD = o.d(pVar3, jVar2);
                i0Var2.j0(-507942958);
                zVar3 = zVar2;
                z4 = zVar3 instanceof in.swiggy.android.dls.compose.inputfield.model.y;
                if (z4) {
                    i0Var2.j0(1493094397);
                    i0Var2.s(false);
                    j2 = a0.f7014j;
                    z5 = false;
                } else {
                    if (zVar3 instanceof in.swiggy.android.dls.compose.inputfield.model.x) {
                        i0Var2.j0(1493095891);
                        if (((in.swiggy.android.dls.compose.inputfield.model.x) zVar3).f44437c) {
                            i0Var2.j0(1493097306);
                            i0Var2.j0(468356887);
                            in.swiggy.android.dls.compose.theme.w wVar2 = (in.swiggy.android.dls.compose.theme.w) i0Var2.k(in.swiggy.android.dls.compose.theme.i0.b);
                            z5 = false;
                            i0Var2.s(false);
                            jF0 = wVar2.F0();
                        } else {
                            i0Var2.j0(1493098371);
                            i0Var2.j0(468356887);
                            in.swiggy.android.dls.compose.theme.w wVar3 = (in.swiggy.android.dls.compose.theme.w) i0Var2.k(in.swiggy.android.dls.compose.theme.i0.b);
                            z5 = false;
                            i0Var2.s(false);
                            jF0 = wVar3.T0();
                        }
                        i0Var2.s(z5);
                        i0Var2.s(z5);
                    } else {
                        if (zVar3 instanceof in.swiggy.android.dls.compose.inputfield.model.w) {
                            throw w.y(1493092658, i0Var2, false);
                        }
                        i0Var2.j0(-958539262);
                        if (((in.swiggy.android.dls.compose.inputfield.model.w) zVar3).f44434d) {
                            i0Var2.j0(468356887);
                            in.swiggy.android.dls.compose.theme.w wVar4 = (in.swiggy.android.dls.compose.theme.w) i0Var2.k(in.swiggy.android.dls.compose.theme.i0.b);
                            z5 = false;
                            i0Var2.s(false);
                            jF0 = wVar4.F0();
                        } else {
                            z5 = false;
                            jF0 = a0.f7014j;
                        }
                        i0Var2.s(z5);
                    }
                    j2 = jF0;
                }
                i0Var2.s(z5);
                androidx.compose.ui.graphics.b1 b1Var = new androidx.compose.ui.graphics.b1(j2);
                i0Var2.j0(-1633490746);
                i8 = i3 & 896;
                if (i8 == 256) {
                    z6 = true;
                } else {
                    z6 = false;
                }
                i9 = i3 & 3670016;
                if (i9 == 1048576) {
                    z7 = true;
                } else {
                    z7 = false;
                }
                z8 = z6 | z7;
                objU5 = i0Var2.U();
                if (z8 || objU5 == w0Var) {
                    objU5 = new androidx.compose.runtime.snapshots.k(function1, function3, 2);
                    i0Var2.t0(objU5);
                }
                i0Var2.s(false);
                int i14 = ((i3 >> 15) & 14) | 100663296 | ((i3 << 6) & 7168);
                i10 = i3;
                nVar2 = nVar;
                function7 = function5;
                i0Var = i0Var2;
                androidx.compose.foundation.text.k.a(yVar, (Function1) objU5, qVarA, z23, b1VarB, h1VarA, g1VarD, true, 0, 0, null, null, null, b1Var, b.f44338a, i0Var, i14, 196608, 15888);
                z9 = zVar3 instanceof in.swiggy.android.dls.compose.inputfield.model.x;
                if (z9) {
                    xVar2 = (in.swiggy.android.dls.compose.inputfield.model.x) zVar3;
                } else {
                    xVar2 = null;
                }
                i0Var.j0(1700883522);
                if (xVar2 == null) {
                    yVar2 = yVar;
                    w0Var2 = w0Var;
                    z14 = false;
                    i11 = 1048576;
                    i12 = 16384;
                } else {
                    Unit unit = Unit.f87273a;
                    i0Var.j0(-1224400529);
                    i11 = 1048576;
                    if (i9 == 1048576) {
                        z10 = true;
                    } else {
                        z10 = false;
                    }
                    if ((i10 & 458752) == 131072) {
                        z11 = true;
                    } else {
                        z11 = false;
                    }
                    boolean zG2 = z11 | z10 | i0Var.g(h1Var);
                    i12 = 16384;
                    if ((i10 & 57344) == 16384) {
                        z12 = true;
                    } else {
                        z12 = false;
                    }
                    z13 = zG2 | z12;
                    objU6 = i0Var.U();
                    w0Var2 = w0Var;
                    if (!z13 || objU6 == w0Var2) {
                        DlsCoreTextFieldKt$DlsCoreTextField$1$5$1$1 dlsCoreTextFieldKt$DlsCoreTextField$1$5$1$1 = new DlsCoreTextFieldKt$DlsCoreTextField$1$5$1$1(function3, yVar, rVar, h1Var, null);
                        yVar2 = yVar;
                        i0Var.t0(dlsCoreTextFieldKt$DlsCoreTextField$1$5$1$1);
                        objU6 = dlsCoreTextFieldKt$DlsCoreTextField$1$5$1$1;
                    } else {
                        yVar2 = yVar;
                    }
                    z14 = false;
                    i0Var.s(false);
                    androidx.compose.runtime.j.g(i0Var, unit, (Function2) objU6);
                }
                i0Var.s(z14);
                context = (Context) i0Var.k(AndroidCompositionLocals_androidKt.b);
                if (z4) {
                    tVar = ((in.swiggy.android.dls.compose.inputfield.model.y) zVar3).f44440c;
                } else if (z9) {
                    tVar = ((in.swiggy.android.dls.compose.inputfield.model.x) zVar3).b;
                    if (tVar == null) {
                        in.swiggy.android.dls.icon.compose.b bVar3 = o.f44381a;
                        IconColor iconColor2 = IconColor.TEXT_COLOR_HIGHEST_EMPHASIS;
                        String string = context.getResources().getString(in.swiggy.android.dls.p.clear_input_field);
                        string.getClass();
                        String string2 = context.getResources().getString(in.swiggy.android.dls.p.input_field_activate);
                        string2.getClass();
                        tVar = new in.swiggy.android.dls.compose.inputfield.model.t(bVar3, iconColor2, new in.swiggy.android.dls.a(string, string2), new in.swiggy.android.commons.utils.q(18));
                    }
                } else {
                    if (zVar3 instanceof in.swiggy.android.dls.compose.inputfield.model.w) {
                        androidx.work.impl.model.p.j();
                        return;
                    }
                    tVar = ((in.swiggy.android.dls.compose.inputfield.model.w) zVar3).f44433c;
                }
                if (tVar instanceof in.swiggy.android.dls.compose.inputfield.model.t) {
                    i0Var.j0(1188160793);
                    tVar2 = (in.swiggy.android.dls.compose.inputfield.model.t) tVar;
                    aVar = tVar2.f44428c;
                    bVar = tVar2.f44427a;
                    bVar2 = o.f44381a;
                    if ((bVar != bVar2 && yVar2.f8540a.b.length() > 0) || bVar != bVar2) {
                        str = aVar.b;
                        i0Var.j0(-1224400529);
                        if ((i10 & 112) == 32) {
                            z18 = true;
                        } else {
                            z18 = false;
                        }
                        boolean zG3 = i0Var.g(tVar) | z18;
                        if ((i10 & 57344) == i12) {
                            z19 = true;
                        } else {
                            z19 = false;
                        }
                        boolean z24 = zG3 | z19;
                        if (i8 == 256) {
                            z20 = true;
                        } else {
                            z20 = false;
                        }
                        boolean z25 = z24 | z20;
                        if (i9 == i11) {
                            z21 = true;
                        } else {
                            z21 = false;
                        }
                        z22 = z25 | z21;
                        Object objU8 = i0Var.U();
                        if (!z22 || objU8 == w0Var2) {
                            str2 = str;
                            jVar = new j(z, tVar2, rVar, function1, function3);
                            i0Var.t0(jVar);
                        } else {
                            str2 = str;
                            jVar = objU8;
                        }
                        i0Var.s(false);
                        androidx.compose.ui.q qVarI = androidx.compose.foundation.p.i(nVar2, lVar, null, z, str2, null, (Function0) jVar, 16);
                        z15 = z;
                        com.google.android.gms.dynamite.f.p0(i0Var).getClass();
                        androidx.compose.ui.q qVarO = androidx.compose.foundation.layout.k.o(qVarI, 8.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 14);
                        com.google.android.gms.dynamite.f.p0(i0Var).getClass();
                        androidx.compose.ui.q qVarS = n2.s(qVarO, 24.0f);
                        com.google.android.gms.dynamite.f.p0(i0Var).getClass();
                        androidx.compose.ui.q qVarG2 = n2.g(qVarS, 24.0f);
                        z0 z0VarD = androidx.compose.foundation.layout.r.d(androidx.compose.ui.b.f6883f, false);
                        iHashCode = Long.hashCode(i0Var.T);
                        androidx.compose.runtime.internal.k kVarM2 = i0Var.m();
                        androidx.compose.ui.q qVarD2 = androidx.compose.ui.j.d(i0Var, qVarG2);
                        i0Var.n0();
                        if (i0Var.S) {
                            i0Var.l(function0);
                        } else {
                            i0Var.w0();
                        }
                        androidx.compose.runtime.j.r(i0Var, z0VarD, function8);
                        androidx.compose.runtime.j.r(i0Var, kVarM2, function9);
                        if (i0Var.S || !Intrinsics.e(i0Var.U(), Integer.valueOf(iHashCode))) {
                            w.A(iHashCode, i0Var, iHashCode, function7);
                        }
                        androidx.compose.runtime.j.r(i0Var, qVarD2, function4);
                        String str3 = aVar.f43904a;
                        iconColor = tVar2.b;
                        if (!z15) {
                            iconColor = IconColor.TEXT_COLOR_DISABLED;
                        }
                        i0Var2 = i0Var;
                        in.swiggy.android.widget.grid.rxcards.view.di.b.a(bVar, str3, null, iconColor, false, i0Var2, 0, 20);
                        i0Var2.s(true);
                    } else {
                        z15 = z;
                        i0Var2 = i0Var;
                    }
                    i0Var2.s(false);
                } else {
                    z15 = z;
                    i0Var2 = i0Var;
                    if (tVar instanceof in.swiggy.android.dls.compose.inputfield.model.u) {
                        i0Var2.j0(1189342699);
                        i0Var2.j0(-1633490746);
                        boolean zG4 = i0Var2.g(tVar);
                        if ((i10 & 112) == 32) {
                            z16 = true;
                        } else {
                            z16 = false;
                        }
                        z17 = zG4 | z16;
                        objU7 = i0Var2.U();
                        if (z17 || objU7 == w0Var2) {
                            final in.swiggy.android.dls.compose.inputfield.model.u uVar = (in.swiggy.android.dls.compose.inputfield.model.u) tVar;
                            objU7 = new Function1() { // from class: in.swiggy.android.dls.compose.inputfield.core.q
                                @Override // kotlin.jvm.functions.Function1
                                public final Object invoke(Object obj) {
                                    Context context2 = (Context) obj;
                                    context2.getClass();
                                    TextButton textButton = new TextButton(context2, null);
                                    textButton.setTextColor(TextColor.SPECIAL_BUTTON_TEXT);
                                    in.swiggy.android.dls.compose.inputfield.model.u uVar2 = uVar;
                                    textButton.setText(uVar2.f44430a);
                                    textButton.setPadding(textButton.getResources().getDimensionPixelSize(in.swiggy.android.dls.h.spacing_x_small), 0, 0, 0);
                                    boolean z26 = z15;
                                    textButton.setEnabled(z26);
                                    textButton.setButtonSize(TextButtonSize.Small);
                                    textButton.setContentDescription(uVar2.f44431c.f43904a);
                                    textButton.setOnClickListener(new p(uVar2, z26));
                                    return textButton;
                                }
                            };
                            i0Var2.t0(objU7);
                        }
                        i0Var2.s(false);
                        androidx.compose.ui.viewinterop.g.a((Function1) objU7, null, null, i0Var2, 0, 6);
                        i0Var2 = i0Var2;
                        i0Var2.s(false);
                    } else {
                        if (tVar == null) {
                            throw w.y(1700893008, i0Var2, false);
                        }
                        i0Var2.j0(1190004239);
                        i0Var2.s(false);
                    }
                }
                i0Var2.s(true);
            }
            w.A(iHashCode2, i0Var2, iHashCode2, function10);
            function4 = androidx.compose.ui.node.f.f7794d;
            androidx.compose.runtime.j.r(i0Var2, qVarD, function4);
            androidx.compose.ui.focus.j jVar3 = (androidx.compose.ui.focus.j) i0Var2.k(i1.f8067i);
            i0Var2.j0(1849434622);
            objU = i0Var2.U();
            w0Var = androidx.compose.runtime.l.f6605a;
            if (objU == w0Var) {
                objU = androidx.camera.camera2.internal.l.e(i0Var2);
            }
            lVar = (androidx.compose.foundation.interaction.l) objU;
            i0Var2.s(false);
            Object[] objArr3 = new Object[0];
            i0Var2.j0(1849434622);
            objU2 = i0Var2.U();
            if (objU2 == w0Var) {
                objU2 = new in.swiggy.android.commons.utils.q(19);
                i0Var2.t0(objU2);
            }
            i0Var2.s(false);
            h1Var = (h1) androidx.compose.runtime.saveable.k.d(objArr3, (Function0) objU2, i0Var2, 48);
            Object[] objArr4 = new Object[0];
            i0Var2.j0(1849434622);
            objU3 = i0Var2.U();
            if (objU3 == w0Var) {
                objU3 = new in.swiggy.android.commons.utils.q(20);
                i0Var2.t0(objU3);
            }
            i0Var2.s(false);
            h1Var2 = (h1) androidx.compose.runtime.saveable.k.d(objArr4, (Function0) objU3, i0Var2, 48);
            zVar = qVar.f44421c;
            pVar = qVar.f44422d;
            if (zVar instanceof in.swiggy.android.dls.compose.inputfield.model.x) {
                xVar = (in.swiggy.android.dls.compose.inputfield.model.x) zVar;
            } else {
                xVar = null;
            }
            if (xVar != null) {
                if (zVar instanceof in.swiggy.android.dls.compose.inputfield.model.w) {
                    wVar = (in.swiggy.android.dls.compose.inputfield.model.w) zVar;
                } else {
                    wVar = null;
                }
                if (wVar != null) {
                    cVar = wVar.f44435e;
                } else {
                    cVar = null;
                }
            } else {
                if (zVar instanceof in.swiggy.android.dls.compose.inputfield.model.w) {
                    wVar = (in.swiggy.android.dls.compose.inputfield.model.w) zVar;
                } else {
                    wVar = null;
                }
                if (wVar != null) {
                    cVar = wVar.f44435e;
                } else {
                    cVar = null;
                }
            }
            i0Var2.j0(1700792313);
            if (cVar == null) {
                function6 = function2;
                zVar2 = zVar;
                pVar2 = pVar;
                function5 = function10;
                nVar = nVar3;
                h1Var3 = h1Var2;
                z2 = false;
                c3 = 2048;
                i4 = 1849434622;
                c2 = SafeJsonPrimitive.NULL_CHAR;
                i5 = 3;
            } else if (cVar instanceof in.swiggy.android.dls.compose.inputfield.model.s) {
                i0Var2.j0(-1406250742);
                function5 = function10;
                i5 = 3;
                z2 = false;
                x.f("🇮🇳 +91", TextStyle.BODY1_MEDIUM, TextColor.TEXT_COLOR_HIGHEST_EMPHASIS, new v2(fVar), 0, new androidx.compose.ui.text.style.j(3), 0, false, null, false, i0Var2, 432, 976);
                com.google.android.gms.internal.mlkit_genai_prompt.a.m(i0Var2, i0Var2);
                nVar = nVar3;
                androidx.compose.ui.q qVarThen2 = androidx.compose.foundation.layout.k.o(nVar3, 8.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 8.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 10).then(new v2(fVar));
                com.google.android.gms.dynamite.f.p0(i0Var2).getClass();
                androidx.compose.ui.q qVarG3 = n2.g(n2.s(qVarThen2, 2.0f), 20.0f);
                com.google.android.gms.dynamite.f.p0(i0Var2).getClass();
                n1.a(i0Var2, androidx.compose.foundation.p.d(qVarG3, com.google.android.gms.dynamite.f.b0(i0Var2).j0(), androidx.compose.foundation.shape.g.b(16.0f)));
                i0Var2.s(false);
                c2 = ' ';
                zVar2 = zVar;
                function6 = function2;
                i0Var2 = i0Var2;
                i4 = 1849434622;
                h1Var3 = h1Var2;
                pVar2 = pVar;
                c3 = 2048;
            } else {
                function5 = function10;
                nVar = nVar3;
                z2 = false;
                i4 = 1849434622;
                c2 = SafeJsonPrimitive.NULL_CHAR;
                i5 = 3;
                if (cVar instanceof in.swiggy.android.dls.compose.inputfield.model.r) {
                    throw w.y(-876648269, i0Var2, false);
                }
                i0Var2.j0(-876620749);
                zVar2 = zVar;
                h1Var3 = h1Var2;
                pVar2 = pVar;
                c3 = 2048;
                a((in.swiggy.android.dls.compose.inputfield.model.r) cVar, h1Var3, z23, function2, i0Var2, ((i3 << 6) & 7168) | 6 | ((i3 << 3) & 57344));
                function6 = function2;
                i0Var2 = i0Var2;
                z23 = z23;
                i0Var2.s(false);
            }
            objF = androidx.compose.ui.unit.a.f(i4, i0Var2, z2);
            if (objF == w0Var) {
                objF = new in.swiggy.android.analytics.newrelic.h(15);
                i0Var2.t0(objF);
            }
            i0Var2.s(z2);
            androidx.compose.ui.q qVarC2 = t.c(in.swiggy.android.feature.logout.a.d(androidx.compose.ui.semantics.r.a(nVar, (Function1) objF), null), rVar);
            i0Var2.j0(-1746271574);
            if ((i3 & 7168) == c3) {
                z3 = true;
            } else {
                z3 = z2;
            }
            zG = z3 | i0Var2.g(h1Var) | i0Var2.g(h1Var3);
            objU4 = i0Var2.U();
            if (zG) {
                objU4 = new e0(5, function6, h1Var3, h1Var);
                i0Var2.t0(objU4);
            } else {
                objU4 = new e0(5, function6, h1Var3, h1Var);
                i0Var2.t0(objU4);
            }
            i0Var2.s(z2);
            androidx.compose.ui.q qVarA2 = j2.a(n2.o(androidx.compose.ui.focus.c.b(qVarC2, (Function1) objU4), 46.0f), 1.0f);
            b1 b1VarB2 = b1.b(com.google.android.gms.dynamite.f.r0(i0Var2).r, o.c(z23, i0Var2), 0L, null, null, 0L, 0, 0L, new h0(true), null, 16252926);
            androidx.compose.foundation.text.h1 h1Var5 = androidx.compose.foundation.text.h1.f4731e;
            in.swiggy.android.dls.compose.inputfield.model.p pVar4 = pVar2;
            DlsKeyboardType dlsKeyboardType2 = pVar4.f44416a;
            dlsKeyboardType2.getClass();
            i6 = n.f44380a[dlsKeyboardType2.ordinal()];
            if (i6 != 1) {
                i7 = i5;
            } else {
                if (i6 == 2) {
                    androidx.work.impl.model.p.j();
                    return;
                }
                i7 = 1;
            }
            androidx.compose.foundation.text.h1 h1VarA2 = androidx.compose.foundation.text.h1.a(pVar4.b, i7, pVar4.f44417c, Ed448PrivateKeyParameters.SIGNATURE_SIZE);
            g1 g1VarD2 = o.d(pVar4, jVar3);
            i0Var2.j0(-507942958);
            zVar3 = zVar2;
            z4 = zVar3 instanceof in.swiggy.android.dls.compose.inputfield.model.y;
            if (z4) {
                i0Var2.j0(1493094397);
                i0Var2.s(false);
                j2 = a0.f7014j;
                z5 = false;
            } else {
                if (zVar3 instanceof in.swiggy.android.dls.compose.inputfield.model.x) {
                    i0Var2.j0(1493095891);
                    if (((in.swiggy.android.dls.compose.inputfield.model.x) zVar3).f44437c) {
                        i0Var2.j0(1493097306);
                        i0Var2.j0(468356887);
                        in.swiggy.android.dls.compose.theme.w wVar5 = (in.swiggy.android.dls.compose.theme.w) i0Var2.k(in.swiggy.android.dls.compose.theme.i0.b);
                        z5 = false;
                        i0Var2.s(false);
                        jF0 = wVar5.F0();
                    } else {
                        i0Var2.j0(1493098371);
                        i0Var2.j0(468356887);
                        in.swiggy.android.dls.compose.theme.w wVar6 = (in.swiggy.android.dls.compose.theme.w) i0Var2.k(in.swiggy.android.dls.compose.theme.i0.b);
                        z5 = false;
                        i0Var2.s(false);
                        jF0 = wVar6.T0();
                    }
                    i0Var2.s(z5);
                    i0Var2.s(z5);
                } else {
                    if (zVar3 instanceof in.swiggy.android.dls.compose.inputfield.model.w) {
                        throw w.y(1493092658, i0Var2, false);
                    }
                    i0Var2.j0(-958539262);
                    if (((in.swiggy.android.dls.compose.inputfield.model.w) zVar3).f44434d) {
                        i0Var2.j0(468356887);
                        in.swiggy.android.dls.compose.theme.w wVar7 = (in.swiggy.android.dls.compose.theme.w) i0Var2.k(in.swiggy.android.dls.compose.theme.i0.b);
                        z5 = false;
                        i0Var2.s(false);
                        jF0 = wVar7.F0();
                    } else {
                        z5 = false;
                        jF0 = a0.f7014j;
                    }
                    i0Var2.s(z5);
                }
                j2 = jF0;
            }
            i0Var2.s(z5);
            androidx.compose.ui.graphics.b1 b1Var2 = new androidx.compose.ui.graphics.b1(j2);
            i0Var2.j0(-1633490746);
            i8 = i3 & 896;
            if (i8 == 256) {
                z6 = true;
            } else {
                z6 = false;
            }
            i9 = i3 & 3670016;
            if (i9 == 1048576) {
                z7 = true;
            } else {
                z7 = false;
            }
            z8 = z6 | z7;
            objU5 = i0Var2.U();
            if (z8) {
                objU5 = new androidx.compose.runtime.snapshots.k(function1, function3, 2);
                i0Var2.t0(objU5);
            } else {
                objU5 = new androidx.compose.runtime.snapshots.k(function1, function3, 2);
                i0Var2.t0(objU5);
            }
            i0Var2.s(false);
            int i15 = ((i3 >> 15) & 14) | 100663296 | ((i3 << 6) & 7168);
            i10 = i3;
            nVar2 = nVar;
            function7 = function5;
            i0Var = i0Var2;
            androidx.compose.foundation.text.k.a(yVar, (Function1) objU5, qVarA2, z23, b1VarB2, h1VarA2, g1VarD2, true, 0, 0, null, null, null, b1Var2, b.f44338a, i0Var, i15, 196608, 15888);
            z9 = zVar3 instanceof in.swiggy.android.dls.compose.inputfield.model.x;
            if (z9) {
                xVar2 = (in.swiggy.android.dls.compose.inputfield.model.x) zVar3;
            } else {
                xVar2 = null;
            }
            i0Var.j0(1700883522);
            if (xVar2 == null) {
                yVar2 = yVar;
                w0Var2 = w0Var;
                z14 = false;
                i11 = 1048576;
                i12 = 16384;
            } else {
                Unit unit2 = Unit.f87273a;
                i0Var.j0(-1224400529);
                i11 = 1048576;
                if (i9 == 1048576) {
                    z10 = true;
                } else {
                    z10 = false;
                }
                if ((i10 & 458752) == 131072) {
                    z11 = true;
                } else {
                    z11 = false;
                }
                boolean zG5 = z11 | z10 | i0Var.g(h1Var);
                i12 = 16384;
                if ((i10 & 57344) == 16384) {
                    z12 = true;
                } else {
                    z12 = false;
                }
                z13 = zG5 | z12;
                objU6 = i0Var.U();
                w0Var2 = w0Var;
                if (z13) {
                    DlsCoreTextFieldKt$DlsCoreTextField$1$5$1$1 dlsCoreTextFieldKt$DlsCoreTextField$1$5$1$2 = new DlsCoreTextFieldKt$DlsCoreTextField$1$5$1$1(function3, yVar, rVar, h1Var, null);
                    yVar2 = yVar;
                    i0Var.t0(dlsCoreTextFieldKt$DlsCoreTextField$1$5$1$2);
                    objU6 = dlsCoreTextFieldKt$DlsCoreTextField$1$5$1$2;
                } else {
                    DlsCoreTextFieldKt$DlsCoreTextField$1$5$1$1 dlsCoreTextFieldKt$DlsCoreTextField$1$5$1$3 = new DlsCoreTextFieldKt$DlsCoreTextField$1$5$1$1(function3, yVar, rVar, h1Var, null);
                    yVar2 = yVar;
                    i0Var.t0(dlsCoreTextFieldKt$DlsCoreTextField$1$5$1$3);
                    objU6 = dlsCoreTextFieldKt$DlsCoreTextField$1$5$1$3;
                }
                z14 = false;
                i0Var.s(false);
                androidx.compose.runtime.j.g(i0Var, unit2, (Function2) objU6);
            }
            i0Var.s(z14);
            context = (Context) i0Var.k(AndroidCompositionLocals_androidKt.b);
            if (z4) {
                tVar = ((in.swiggy.android.dls.compose.inputfield.model.y) zVar3).f44440c;
            } else if (z9) {
                tVar = ((in.swiggy.android.dls.compose.inputfield.model.x) zVar3).b;
                if (tVar == null) {
                    in.swiggy.android.dls.icon.compose.b bVar4 = o.f44381a;
                    IconColor iconColor3 = IconColor.TEXT_COLOR_HIGHEST_EMPHASIS;
                    String string3 = context.getResources().getString(in.swiggy.android.dls.p.clear_input_field);
                    string3.getClass();
                    String string4 = context.getResources().getString(in.swiggy.android.dls.p.input_field_activate);
                    string4.getClass();
                    tVar = new in.swiggy.android.dls.compose.inputfield.model.t(bVar4, iconColor3, new in.swiggy.android.dls.a(string3, string4), new in.swiggy.android.commons.utils.q(18));
                }
            } else {
                if (zVar3 instanceof in.swiggy.android.dls.compose.inputfield.model.w) {
                    androidx.work.impl.model.p.j();
                    return;
                }
                tVar = ((in.swiggy.android.dls.compose.inputfield.model.w) zVar3).f44433c;
            }
            if (tVar instanceof in.swiggy.android.dls.compose.inputfield.model.t) {
                i0Var.j0(1188160793);
                tVar2 = (in.swiggy.android.dls.compose.inputfield.model.t) tVar;
                aVar = tVar2.f44428c;
                bVar = tVar2.f44427a;
                bVar2 = o.f44381a;
                if (bVar != bVar2) {
                    str = aVar.b;
                    i0Var.j0(-1224400529);
                    if ((i10 & 112) == 32) {
                        z18 = true;
                    } else {
                        z18 = false;
                    }
                    boolean zG6 = i0Var.g(tVar) | z18;
                    if ((i10 & 57344) == i12) {
                        z19 = true;
                    } else {
                        z19 = false;
                    }
                    boolean z26 = zG6 | z19;
                    if (i8 == 256) {
                        z20 = true;
                    } else {
                        z20 = false;
                    }
                    boolean z27 = z26 | z20;
                    if (i9 == i11) {
                        z21 = true;
                    } else {
                        z21 = false;
                    }
                    z22 = z27 | z21;
                    Object objU9 = i0Var.U();
                    if (z22) {
                        str2 = str;
                        jVar = new j(z, tVar2, rVar, function1, function3);
                        i0Var.t0(jVar);
                    } else {
                        str2 = str;
                        jVar = new j(z, tVar2, rVar, function1, function3);
                        i0Var.t0(jVar);
                    }
                    i0Var.s(false);
                    androidx.compose.ui.q qVarI2 = androidx.compose.foundation.p.i(nVar2, lVar, null, z, str2, null, (Function0) jVar, 16);
                    z15 = z;
                    com.google.android.gms.dynamite.f.p0(i0Var).getClass();
                    androidx.compose.ui.q qVarO2 = androidx.compose.foundation.layout.k.o(qVarI2, 8.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 14);
                    com.google.android.gms.dynamite.f.p0(i0Var).getClass();
                    androidx.compose.ui.q qVarS2 = n2.s(qVarO2, 24.0f);
                    com.google.android.gms.dynamite.f.p0(i0Var).getClass();
                    androidx.compose.ui.q qVarG4 = n2.g(qVarS2, 24.0f);
                    z0 z0VarD2 = androidx.compose.foundation.layout.r.d(androidx.compose.ui.b.f6883f, false);
                    iHashCode = Long.hashCode(i0Var.T);
                    androidx.compose.runtime.internal.k kVarM3 = i0Var.m();
                    androidx.compose.ui.q qVarD3 = androidx.compose.ui.j.d(i0Var, qVarG4);
                    i0Var.n0();
                    if (i0Var.S) {
                        i0Var.l(function0);
                    } else {
                        i0Var.w0();
                    }
                    androidx.compose.runtime.j.r(i0Var, z0VarD2, function8);
                    androidx.compose.runtime.j.r(i0Var, kVarM3, function9);
                    if (i0Var.S) {
                        w.A(iHashCode, i0Var, iHashCode, function7);
                    } else {
                        w.A(iHashCode, i0Var, iHashCode, function7);
                    }
                    androidx.compose.runtime.j.r(i0Var, qVarD3, function4);
                    String str4 = aVar.f43904a;
                    iconColor = tVar2.b;
                    if (!z15) {
                        iconColor = IconColor.TEXT_COLOR_DISABLED;
                    }
                    i0Var2 = i0Var;
                    in.swiggy.android.widget.grid.rxcards.view.di.b.a(bVar, str4, null, iconColor, false, i0Var2, 0, 20);
                    i0Var2.s(true);
                } else {
                    str = aVar.b;
                    i0Var.j0(-1224400529);
                    if ((i10 & 112) == 32) {
                        z18 = true;
                    } else {
                        z18 = false;
                    }
                    boolean zG7 = i0Var.g(tVar) | z18;
                    if ((i10 & 57344) == i12) {
                        z19 = true;
                    } else {
                        z19 = false;
                    }
                    boolean z28 = zG7 | z19;
                    if (i8 == 256) {
                        z20 = true;
                    } else {
                        z20 = false;
                    }
                    boolean z29 = z28 | z20;
                    if (i9 == i11) {
                        z21 = true;
                    } else {
                        z21 = false;
                    }
                    z22 = z29 | z21;
                    Object objU10 = i0Var.U();
                    if (z22) {
                        str2 = str;
                        jVar = new j(z, tVar2, rVar, function1, function3);
                        i0Var.t0(jVar);
                    } else {
                        str2 = str;
                        jVar = new j(z, tVar2, rVar, function1, function3);
                        i0Var.t0(jVar);
                    }
                    i0Var.s(false);
                    androidx.compose.ui.q qVarI3 = androidx.compose.foundation.p.i(nVar2, lVar, null, z, str2, null, (Function0) jVar, 16);
                    z15 = z;
                    com.google.android.gms.dynamite.f.p0(i0Var).getClass();
                    androidx.compose.ui.q qVarO3 = androidx.compose.foundation.layout.k.o(qVarI3, 8.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 14);
                    com.google.android.gms.dynamite.f.p0(i0Var).getClass();
                    androidx.compose.ui.q qVarS3 = n2.s(qVarO3, 24.0f);
                    com.google.android.gms.dynamite.f.p0(i0Var).getClass();
                    androidx.compose.ui.q qVarG5 = n2.g(qVarS3, 24.0f);
                    z0 z0VarD3 = androidx.compose.foundation.layout.r.d(androidx.compose.ui.b.f6883f, false);
                    iHashCode = Long.hashCode(i0Var.T);
                    androidx.compose.runtime.internal.k kVarM4 = i0Var.m();
                    androidx.compose.ui.q qVarD4 = androidx.compose.ui.j.d(i0Var, qVarG5);
                    i0Var.n0();
                    if (i0Var.S) {
                        i0Var.l(function0);
                    } else {
                        i0Var.w0();
                    }
                    androidx.compose.runtime.j.r(i0Var, z0VarD3, function8);
                    androidx.compose.runtime.j.r(i0Var, kVarM4, function9);
                    if (i0Var.S) {
                        w.A(iHashCode, i0Var, iHashCode, function7);
                    } else {
                        w.A(iHashCode, i0Var, iHashCode, function7);
                    }
                    androidx.compose.runtime.j.r(i0Var, qVarD4, function4);
                    String str5 = aVar.f43904a;
                    iconColor = tVar2.b;
                    if (!z15) {
                        iconColor = IconColor.TEXT_COLOR_DISABLED;
                    }
                    i0Var2 = i0Var;
                    in.swiggy.android.widget.grid.rxcards.view.di.b.a(bVar, str5, null, iconColor, false, i0Var2, 0, 20);
                    i0Var2.s(true);
                }
                i0Var2.s(false);
            } else {
                z15 = z;
                i0Var2 = i0Var;
                if (tVar instanceof in.swiggy.android.dls.compose.inputfield.model.u) {
                    i0Var2.j0(1189342699);
                    i0Var2.j0(-1633490746);
                    boolean zG8 = i0Var2.g(tVar);
                    if ((i10 & 112) == 32) {
                        z16 = true;
                    } else {
                        z16 = false;
                    }
                    z17 = zG8 | z16;
                    objU7 = i0Var2.U();
                    if (z17) {
                        final in.swiggy.android.dls.compose.inputfield.model.u uVar2 = (in.swiggy.android.dls.compose.inputfield.model.u) tVar;
                        objU7 = new Function1() { // from class: in.swiggy.android.dls.compose.inputfield.core.q
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj) {
                                Context context2 = (Context) obj;
                                context2.getClass();
                                TextButton textButton = new TextButton(context2, null);
                                textButton.setTextColor(TextColor.SPECIAL_BUTTON_TEXT);
                                in.swiggy.android.dls.compose.inputfield.model.u uVar3 = uVar2;
                                textButton.setText(uVar3.f44430a);
                                textButton.setPadding(textButton.getResources().getDimensionPixelSize(in.swiggy.android.dls.h.spacing_x_small), 0, 0, 0);
                                boolean z210 = z15;
                                textButton.setEnabled(z210);
                                textButton.setButtonSize(TextButtonSize.Small);
                                textButton.setContentDescription(uVar3.f44431c.f43904a);
                                textButton.setOnClickListener(new p(uVar3, z210));
                                return textButton;
                            }
                        };
                        i0Var2.t0(objU7);
                    } else {
                        final in.swiggy.android.dls.compose.inputfield.model.u uVar3 = (in.swiggy.android.dls.compose.inputfield.model.u) tVar;
                        objU7 = new Function1() { // from class: in.swiggy.android.dls.compose.inputfield.core.q
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj) {
                                Context context2 = (Context) obj;
                                context2.getClass();
                                TextButton textButton = new TextButton(context2, null);
                                textButton.setTextColor(TextColor.SPECIAL_BUTTON_TEXT);
                                in.swiggy.android.dls.compose.inputfield.model.u uVar4 = uVar3;
                                textButton.setText(uVar4.f44430a);
                                textButton.setPadding(textButton.getResources().getDimensionPixelSize(in.swiggy.android.dls.h.spacing_x_small), 0, 0, 0);
                                boolean z210 = z15;
                                textButton.setEnabled(z210);
                                textButton.setButtonSize(TextButtonSize.Small);
                                textButton.setContentDescription(uVar4.f44431c.f43904a);
                                textButton.setOnClickListener(new p(uVar4, z210));
                                return textButton;
                            }
                        };
                        i0Var2.t0(objU7);
                    }
                    i0Var2.s(false);
                    androidx.compose.ui.viewinterop.g.a((Function1) objU7, null, null, i0Var2, 0, 6);
                    i0Var2 = i0Var2;
                    i0Var2.s(false);
                } else {
                    if (tVar == null) {
                        throw w.y(1700893008, i0Var2, false);
                    }
                    i0Var2.j0(1190004239);
                    i0Var2.s(false);
                }
            }
            i0Var2.s(true);
        }
        y1 y1VarW = i0Var2.w();
        if (y1VarW != null) {
            final boolean z30 = z15;
            final y yVar3 = yVar2;
            y1VarW.f6839d = new Function2(z30, function1, function2, rVar, yVar3, function3, i2) { // from class: in.swiggy.android.dls.compose.inputfield.core.r
                public final /* synthetic */ boolean b;

                /* JADX INFO: renamed from: c, reason: collision with root package name */
                public final /* synthetic */ Function1 f44386c;

                /* JADX INFO: renamed from: d, reason: collision with root package name */
                public final /* synthetic */ Function1 f44387d;

                /* JADX INFO: renamed from: e, reason: collision with root package name */
                public final /* synthetic */ androidx.compose.ui.focus.r f44388e;

                /* JADX INFO: renamed from: f, reason: collision with root package name */
                public final /* synthetic */ y f44389f;

                /* JADX INFO: renamed from: g, reason: collision with root package name */
                public final /* synthetic */ Function1 f44390g;

                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iT = androidx.compose.runtime.j.t(1);
                    s.c(this.f44385a, this.b, this.f44386c, this.f44387d, this.f44388e, this.f44389f, this.f44390g, (androidx.compose.runtime.m) obj, iT);
                    return Unit.f87273a;
                }
            };
        }
    }

    public static final in.swiggy.android.dls.compose.inputfield.model.l d(String str, androidx.compose.runtime.m mVar, int i2) {
        i0 i0Var = (i0) mVar;
        i0Var.j0(-82770883);
        boolean z = (i2 & 2) == 0;
        TextColor textColor = TextColor.COLOR_NEGATIVE;
        i0Var.j0(468356887);
        in.swiggy.android.dls.compose.theme.w wVar = (in.swiggy.android.dls.compose.theme.w) i0Var.k(in.swiggy.android.dls.compose.theme.i0.b);
        i0Var.s(false);
        in.swiggy.android.dls.compose.inputfield.model.l lVar = new in.swiggy.android.dls.compose.inputfield.model.l(str, textColor, wVar.F1(), z ? 2 : 4);
        i0Var.s(false);
        return lVar;
    }

    public static final in.swiggy.android.dls.compose.inputfield.model.l e(String str, androidx.compose.runtime.m mVar, int i2) {
        i0 i0Var = (i0) mVar;
        i0Var.j0(1445131219);
        boolean z = (i2 & 2) == 0;
        TextColor textColor = TextColor.TEXT_COLOR_MED_EMPHASIS;
        i0Var.j0(468356887);
        in.swiggy.android.dls.compose.theme.w wVar = (in.swiggy.android.dls.compose.theme.w) i0Var.k(in.swiggy.android.dls.compose.theme.i0.b);
        i0Var.s(false);
        in.swiggy.android.dls.compose.inputfield.model.l lVar = new in.swiggy.android.dls.compose.inputfield.model.l(str, textColor, wVar.O1(), z ? 2 : 4);
        i0Var.s(false);
        return lVar;
    }

    public static final in.swiggy.android.dls.compose.inputfield.model.l f(String str, androidx.compose.runtime.m mVar, int i2) {
        i0 i0Var = (i0) mVar;
        i0Var.j0(1561078750);
        boolean z = (i2 & 2) == 0;
        TextColor textColor = TextColor.TEXT_COLOR_MED_EMPHASIS;
        i0Var.j0(468356887);
        in.swiggy.android.dls.compose.theme.w wVar = (in.swiggy.android.dls.compose.theme.w) i0Var.k(in.swiggy.android.dls.compose.theme.i0.b);
        i0Var.s(false);
        in.swiggy.android.dls.compose.inputfield.model.l lVar = new in.swiggy.android.dls.compose.inputfield.model.l(str, textColor, wVar.O1(), z ? 2 : 4);
        i0Var.s(false);
        return lVar;
    }

    public static final in.swiggy.android.dls.compose.inputfield.model.l g(String str, androidx.compose.runtime.m mVar, int i2) {
        i0 i0Var = (i0) mVar;
        i0Var.j0(-1242993510);
        boolean z = (i2 & 2) == 0;
        TextColor textColor = TextColor.TEXT_COLOR_MED_EMPHASIS;
        i0Var.j0(468356887);
        in.swiggy.android.dls.compose.theme.w wVar = (in.swiggy.android.dls.compose.theme.w) i0Var.k(in.swiggy.android.dls.compose.theme.i0.b);
        i0Var.s(false);
        in.swiggy.android.dls.compose.inputfield.model.l lVar = new in.swiggy.android.dls.compose.inputfield.model.l(str, textColor, wVar.O1(), z ? 2 : 4);
        i0Var.s(false);
        return lVar;
    }
}
