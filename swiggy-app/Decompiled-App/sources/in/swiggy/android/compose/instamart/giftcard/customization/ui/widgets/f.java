package in.swiggy.android.compose.instamart.giftcard.customization.ui.widgets;

import android.view.View;
import androidx.compose.foundation.contextmenu.i;
import androidx.compose.foundation.layout.a0;
import androidx.compose.foundation.layout.g2;
import androidx.compose.foundation.layout.i2;
import androidx.compose.foundation.layout.j2;
import androidx.compose.foundation.layout.k;
import androidx.compose.foundation.layout.k2;
import androidx.compose.foundation.layout.n1;
import androidx.compose.foundation.layout.n2;
import androidx.compose.foundation.layout.z;
import androidx.compose.foundation.p;
import androidx.compose.foundation.shape.g;
import androidx.compose.foundation.text.g1;
import androidx.compose.foundation.text.h1;
import androidx.compose.runtime.i0;
import androidx.compose.runtime.l;
import androidx.compose.runtime.m;
import androidx.compose.runtime.t;
import androidx.compose.runtime.w0;
import androidx.compose.runtime.y1;
import androidx.compose.ui.focus.j;
import androidx.compose.ui.focus.r;
import androidx.compose.ui.n;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import androidx.compose.ui.platform.i1;
import androidx.compose.ui.q;
import androidx.compose.ui.text.b1;
import androidx.compose.ui.text.h0;
import androidx.compose.ui.text.input.y;
import com.facebook.internal.x;
import com.google.mlkit.vision.barcode.common.Barcode;
import defpackage.w;
import in.swiggy.android.dls.cardcontainer.CardThemeColor;
import in.swiggy.android.dls.cardcontainer.h;
import in.swiggy.android.dls.compose.theme.j0;
import in.swiggy.android.dls.compose.theme.k0;
import in.swiggy.android.dls.textview.TextColor;
import in.swiggy.android.dls.textview.TextStyleV2;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* JADX INFO: loaded from: classes5.dex */
public abstract class f {
    public static final void a(String str, m mVar, int i2) {
        int i3;
        str.getClass();
        i0 i0Var = (i0) mVar;
        i0Var.l0(1016569089);
        if ((i2 & 6) == 0) {
            i3 = i2 | (i0Var.g(str) ? 4 : 2);
        } else {
            i3 = i2;
        }
        if (i0Var.Z(i3 & 1, (i3 & 3) != 2)) {
            q qVarE = n2.e(n.b, 1.0f);
            long jF1 = com.google.android.gms.dynamite.f.b0(i0Var).F1();
            com.google.android.gms.internal.mlkit_genai_prompt.a.m(i0Var, i0Var);
            q qVarD = p.d(qVarE, jF1, g.d(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 16.0f, 16.0f, 3));
            com.google.android.gms.dynamite.f.p0(i0Var).getClass();
            com.google.android.gms.dynamite.f.p0(i0Var).getClass();
            com.google.android.gms.dynamite.f.p0(i0Var).getClass();
            com.google.android.gms.dynamite.f.p0(i0Var).getClass();
            x.g(str, TextStyleV2.BODY3_NEUTRAL_MEDIUM, TextColor.COLOR_NEGATIVE, k.n(qVarD, 16.0f, 8.0f, 16.0f, 8.0f), 2, null, 2, false, null, false, null, null, null, i0Var, (i3 & 14) | 1597872, 0, 8096);
        } else {
            i0Var.c0();
        }
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new b(str, i2, 0);
        }
    }

    /* JADX WARN: Code duplicated, block: B:102:0x0142  */
    /* JADX WARN: Code duplicated, block: B:105:0x0151  */
    /* JADX WARN: Code duplicated, block: B:108:0x0160  */
    /* JADX WARN: Code duplicated, block: B:111:0x0173  */
    /* JADX WARN: Code duplicated, block: B:112:0x018d  */
    /* JADX WARN: Code duplicated, block: B:115:0x0198  */
    /* JADX WARN: Code duplicated, block: B:116:0x019a  */
    /* JADX WARN: Code duplicated, block: B:119:0x01a1 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:120:0x01a3  */
    /* JADX WARN: Code duplicated, block: B:123:0x01b9  */
    /* JADX WARN: Code duplicated, block: B:124:0x01bb  */
    /* JADX WARN: Code duplicated, block: B:127:0x01cc A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:128:0x01ce  */
    /* JADX WARN: Code duplicated, block: B:131:0x021b  */
    /* JADX WARN: Code duplicated, block: B:133:0x0230  */
    /* JADX WARN: Code duplicated, block: B:136:0x0297  */
    /* JADX WARN: Code duplicated, block: B:137:0x029b  */
    /* JADX WARN: Code duplicated, block: B:140:0x02bf  */
    /* JADX WARN: Code duplicated, block: B:142:0x02c9  */
    /* JADX WARN: Code duplicated, block: B:144:0x02d5  */
    /* JADX WARN: Code duplicated, block: B:145:0x02dd  */
    /* JADX WARN: Code duplicated, block: B:148:0x02fc  */
    /* JADX WARN: Code duplicated, block: B:149:0x02fe  */
    /* JADX WARN: Code duplicated, block: B:152:0x030f A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:153:0x0311  */
    /* JADX WARN: Code duplicated, block: B:156:0x0329  */
    /* JADX WARN: Code duplicated, block: B:157:0x032b  */
    /* JADX WARN: Code duplicated, block: B:160:0x0332 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:163:0x0337  */
    /* JADX WARN: Code duplicated, block: B:166:0x037b  */
    /* JADX WARN: Code duplicated, block: B:168:0x038a  */
    /* JADX WARN: Code duplicated, block: B:170:0x039c  */
    /* JADX WARN: Code duplicated, block: B:173:0x03ad  */
    /* JADX WARN: Code duplicated, block: B:175:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:53:0x00a4  */
    /* JADX WARN: Code duplicated, block: B:55:0x00aa  */
    /* JADX WARN: Code duplicated, block: B:56:0x00ad  */
    /* JADX WARN: Code duplicated, block: B:60:0x00bb  */
    /* JADX WARN: Code duplicated, block: B:62:0x00c2  */
    /* JADX WARN: Code duplicated, block: B:64:0x00c8  */
    /* JADX WARN: Code duplicated, block: B:66:0x00ce  */
    /* JADX WARN: Code duplicated, block: B:67:0x00d1  */
    /* JADX WARN: Code duplicated, block: B:71:0x00da  */
    /* JADX WARN: Code duplicated, block: B:73:0x00df  */
    /* JADX WARN: Code duplicated, block: B:75:0x00e3  */
    /* JADX WARN: Code duplicated, block: B:77:0x00eb  */
    /* JADX WARN: Code duplicated, block: B:78:0x00ee  */
    /* JADX WARN: Code duplicated, block: B:82:0x00fc  */
    /* JADX WARN: Code duplicated, block: B:86:0x0105  */
    /* JADX WARN: Code duplicated, block: B:89:0x010e A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:90:0x0110  */
    /* JADX WARN: Code duplicated, block: B:91:0x0114  */
    /* JADX WARN: Code duplicated, block: B:93:0x0117  */
    /* JADX WARN: Code duplicated, block: B:95:0x011a  */
    /* JADX WARN: Code duplicated, block: B:96:0x011c  */
    /* JADX WARN: Code duplicated, block: B:99:0x0126  */
    public static final void b(String str, final Function1 function1, q qVar, final String str2, String str3, boolean z, h1 h1Var, final Function0 function0, boolean z2, kotlin.jvm.functions.c cVar, kotlin.jvm.functions.c cVar2, m mVar, int i2, int i3, int i4) {
        int i5;
        h1 h1Var2;
        int i6;
        int i7;
        int i8;
        int i9;
        kotlin.jvm.functions.c cVar3;
        int i10;
        int i11;
        int i12;
        int i13;
        boolean z3;
        i0 i0Var;
        boolean z4;
        kotlin.jvm.functions.c cVar4;
        kotlin.jvm.functions.c cVar5;
        boolean z5;
        y1 y1VarW;
        final h1 h1Var3;
        final kotlin.jvm.functions.c cVar6;
        Object objU;
        w0 w0Var;
        final r rVar;
        View view;
        Object objU2;
        Object objU3;
        androidx.compose.animation.core.b bVar;
        Object objU4;
        final androidx.compose.runtime.h1 h1Var4;
        Object objU5;
        int i14;
        final androidx.compose.runtime.h1 h1Var5;
        boolean z6;
        Object objU6;
        int i15;
        boolean z7;
        boolean zI;
        Object objU7;
        int i16;
        boolean z8;
        long jI;
        float fJ;
        long jF1;
        Function0 function2;
        in.swiggy.android.dls.cardcontainer.p kVar;
        boolean z9;
        boolean zD;
        Object objU8;
        boolean z10;
        Object objU9;
        boolean z11;
        int i17;
        final String str4 = str3;
        str.getClass();
        function1.getClass();
        i0 i0Var2 = (i0) mVar;
        i0Var2.l0(-2073486816);
        if ((i2 & 6) == 0) {
            i5 = (i0Var2.g(str) ? 4 : 2) | i2;
        } else {
            i5 = i2;
        }
        if ((i2 & 48) == 0) {
            i5 |= i0Var2.i(function1) ? 32 : 16;
        }
        if ((i2 & 384) == 0) {
            i5 |= i0Var2.g(qVar) ? 256 : 128;
        }
        if ((i2 & 3072) == 0) {
            i5 |= i0Var2.g(str2) ? Barcode.FORMAT_PDF417 : 1024;
        }
        if ((i2 & 24576) == 0) {
            i5 |= i0Var2.g(str4) ? 16384 : 8192;
        }
        int i18 = 196608 | i5;
        int i19 = i4 & 64;
        if (i19 == 0) {
            if ((1572864 & i2) == 0) {
                h1Var2 = h1Var;
                i18 |= i0Var2.g(h1Var2) ? 1048576 : 524288;
            }
            i6 = i18 | 12582912;
            if ((i2 & 100663296) == 0) {
                if (i0Var2.i(function0)) {
                    i17 = 67108864;
                } else {
                    i17 = 33554432;
                }
                i6 |= i17;
            }
            i7 = i6 | 805306368;
            i8 = i3 | 6;
            i9 = i4 & Barcode.FORMAT_PDF417;
            if (i9 != 0) {
                i8 = i3 | 54;
                cVar3 = cVar;
            } else {
                cVar3 = cVar;
                if ((i3 & 48) == 0) {
                    if (i0Var2.i(cVar3)) {
                        i10 = 32;
                    } else {
                        i10 = 16;
                    }
                    i8 |= i10;
                }
            }
            i11 = i8;
            i12 = i4 & 4096;
            if (i12 != 0) {
                if ((i3 & 384) == 0) {
                    if (i0Var2.i(cVar2)) {
                        i13 = 256;
                    } else {
                        i13 = 128;
                    }
                    i11 |= i13;
                }
                if ((i7 & 306783379) == 306783378 || (i11 & 147) != 146) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                if (i0Var2.Z(i7 & 1, z3)) {
                    if (i19 != 0) {
                        h1Var3 = h1.f4731e;
                    } else {
                        h1Var3 = h1Var2;
                    }
                    if (i9 != 0) {
                        cVar3 = null;
                    }
                    if (i12 != 0) {
                        cVar6 = null;
                    } else {
                        cVar6 = cVar2;
                    }
                    objU = i0Var2.U();
                    w0Var = l.f6605a;
                    if (objU == w0Var) {
                        objU = w.d(i0Var2);
                    }
                    rVar = (r) objU;
                    final j jVar = (j) i0Var2.k(i1.f8067i);
                    view = (View) i0Var2.k(AndroidCompositionLocals_androidKt.f7936f);
                    objU2 = i0Var2.U();
                    if (objU2 == w0Var) {
                        objU2 = androidx.camera.camera2.internal.l.e(i0Var2);
                    }
                    androidx.compose.foundation.interaction.l lVar = (androidx.compose.foundation.interaction.l) objU2;
                    objU3 = i0Var2.U();
                    if (objU3 == w0Var) {
                        objU3 = androidx.compose.animation.core.c.a(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
                        i0Var2.t0(objU3);
                    }
                    bVar = (androidx.compose.animation.core.b) objU3;
                    objU4 = i0Var2.U();
                    if (objU4 == w0Var) {
                        objU4 = t.p(Boolean.FALSE);
                        i0Var2.t0(objU4);
                    }
                    h1Var4 = (androidx.compose.runtime.h1) objU4;
                    objU5 = i0Var2.U();
                    if (objU5 == w0Var) {
                        int length = str.length();
                        i14 = 4;
                        objU5 = t.p(new y(4, str, com.facebook.appevents.j.e(length, length)));
                        i0Var2.t0(objU5);
                    } else {
                        i14 = 4;
                    }
                    h1Var5 = (androidx.compose.runtime.h1) objU5;
                    if ((i7 & 14) == i14) {
                        z6 = true;
                    } else {
                        z6 = false;
                    }
                    objU6 = i0Var2.U();
                    if (z6 || objU6 == w0Var) {
                        objU6 = new SwiggyInputFieldKt$SwiggyInputField$1$1(h1Var5, str, null);
                        i0Var2.t0(objU6);
                    }
                    androidx.compose.runtime.j.g(i0Var2, str, (Function2) objU6);
                    i15 = 57344 & i7;
                    if (i15 == 16384) {
                        z7 = true;
                    } else {
                        z7 = false;
                    }
                    zI = z7 | i0Var2.i(view) | i0Var2.i(bVar);
                    objU7 = i0Var2.U();
                    if (zI || objU7 == w0Var) {
                        objU7 = new SwiggyInputFieldKt$SwiggyInputField$2$1(str4, view, bVar, null);
                        i0Var2.t0(objU7);
                    }
                    i16 = (i7 >> 12) & 14;
                    androidx.compose.runtime.j.g(i0Var2, str4, (Function2) objU7);
                    b1 b1Var = com.google.android.gms.dynamite.f.r0(i0Var2).r;
                    i0Var2.j0(244039187);
                    long jB = com.google.android.gms.dynamite.f.b0(i0Var2).B();
                    i0Var2.s(false);
                    final b1 b1VarB = b1.b(b1Var, jB, 0L, null, null, 0L, 0, 0L, new h0(true), null, 16252926);
                    if (str4 != null) {
                        i0Var2.j0(244046376);
                        jI = com.google.android.gms.dynamite.f.b0(i0Var2).F0();
                        z8 = false;
                    } else {
                        z8 = false;
                        i0Var2.j0(244047431);
                        jI = com.google.android.gms.dynamite.f.b0(i0Var2).I();
                    }
                    i0Var2.s(z8);
                    final long j2 = jI;
                    j0 j0Var = (j0) i0Var2.k(k0.f44780a);
                    fJ = kotlin.jvm.internal.m.j(i0Var2, j0Var.f44774d);
                    jF1 = com.google.android.gms.dynamite.f.b0(i0Var2).F1();
                    q qVarH = n1.h(((Number) bVar.d()).floatValue(), in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 2, qVar);
                    a0 a0VarA = z.a(k.f3587c, androidx.compose.ui.b.f6890m, i0Var2, 0);
                    int iHashCode = Long.hashCode(i0Var2.T);
                    androidx.compose.runtime.internal.k kVarM = i0Var2.m();
                    q qVarD = androidx.compose.ui.j.d(i0Var2, qVarH);
                    androidx.compose.ui.node.g.N0.getClass();
                    function2 = androidx.compose.ui.node.f.b;
                    i0Var2.n0();
                    if (i0Var2.S) {
                        i0Var2.l(function2);
                    } else {
                        i0Var2.w0();
                    }
                    androidx.compose.runtime.j.r(i0Var2, a0VarA, androidx.compose.ui.node.f.f7797g);
                    androidx.compose.runtime.j.r(i0Var2, kVarM, androidx.compose.ui.node.f.f7796f);
                    androidx.compose.runtime.j.r(i0Var2, Integer.valueOf(iHashCode), androidx.compose.ui.node.f.f7800j);
                    androidx.compose.runtime.j.q(i0Var2, androidx.compose.ui.node.f.f7801k);
                    androidx.compose.runtime.j.r(i0Var2, qVarD, androidx.compose.ui.node.f.f7794d);
                    if (str4 != null) {
                        kVar = new in.swiggy.android.dls.cardcontainer.k(CardThemeColor.COLOR_NEGATIVE);
                    } else if (((Boolean) h1Var4.getValue()).booleanValue()) {
                        kVar = new in.swiggy.android.dls.cardcontainer.k(CardThemeColor.SPECIAL_BUTTON_TEXT);
                    } else {
                        kVar = in.swiggy.android.dls.cardcontainer.n.b;
                    }
                    in.swiggy.android.dls.cardcontainer.a aVar = new in.swiggy.android.dls.cardcontainer.a(kVar, new in.swiggy.android.dls.cardcontainer.d(j0Var.f44774d), h.f44054a, null, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, false, 56);
                    if (i15 == 16384) {
                        z9 = true;
                    } else {
                        z9 = false;
                    }
                    zD = z9 | i0Var2.d(fJ) | i0Var2.f(jF1);
                    objU8 = i0Var2.U();
                    if (zD || objU8 == w0Var) {
                        objU8 = new c(jF1, str4, fJ);
                        i0Var2.t0(objU8);
                    }
                    q qVarA = androidx.compose.ui.draw.h.a(n.b, (Function1) objU8);
                    if ((i7 & 458752) == 131072) {
                        z10 = true;
                    } else {
                        z10 = false;
                    }
                    objU9 = i0Var2.U();
                    if (z10 || objU9 == w0Var) {
                        objU9 = new in.swiggy.android.compose.instamart.giftcard.customization.ui.d(rVar, 1);
                        i0Var2.t0(objU9);
                    }
                    q qVarI = p.i(qVarA, lVar, null, false, null, null, (Function0) objU9, 28);
                    i0Var = i0Var2;
                    final kotlin.jvm.functions.c cVar7 = cVar3;
                    Function2 function3 = new Function2() { // from class: in.swiggy.android.compose.instamart.giftcard.customization.ui.widgets.d
                        /* JADX WARN: Type inference fix 'apply assigned field type' failed
                        java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
                        	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
                        	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
                        	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
                        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
                        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
                        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
                        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
                         */
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            m mVar2 = (m) obj;
                            int iIntValue = ((Integer) obj2).intValue();
                            i0 i0Var3 = (i0) mVar2;
                            if (i0Var3.Z(iIntValue & 1, (iIntValue & 3) != 2)) {
                                n nVar = n.b;
                                q qVarJ = com.swiggy.gandalf.widgets.v2.h.j(i0Var3, n2.g(nVar, 46.0f), 16.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 2);
                                i2 i2VarA = g2.a(k.f3586a, androidx.compose.ui.b.f6888k, i0Var3, 48);
                                int iHashCode2 = Long.hashCode(i0Var3.T);
                                androidx.compose.runtime.internal.k kVarM2 = i0Var3.m();
                                q qVarD2 = androidx.compose.ui.j.d(i0Var3, qVarJ);
                                androidx.compose.ui.node.g.N0.getClass();
                                Function0 function4 = androidx.compose.ui.node.f.b;
                                i0Var3.n0();
                                if (i0Var3.S) {
                                    i0Var3.l(function4);
                                } else {
                                    i0Var3.w0();
                                }
                                androidx.compose.runtime.j.r(i0Var3, i2VarA, androidx.compose.ui.node.f.f7797g);
                                androidx.compose.runtime.j.r(i0Var3, kVarM2, androidx.compose.ui.node.f.f7796f);
                                androidx.compose.runtime.j.r(i0Var3, Integer.valueOf(iHashCode2), androidx.compose.ui.node.f.f7800j);
                                androidx.compose.runtime.j.q(i0Var3, androidx.compose.ui.node.f.f7801k);
                                androidx.compose.runtime.j.r(i0Var3, qVarD2, androidx.compose.ui.node.f.f7794d);
                                kotlin.jvm.functions.c cVar8 = cVar7;
                                k2 k2Var = k2.f3597a;
                                if (cVar8 == null) {
                                    i0Var3.j0(127607275);
                                } else {
                                    i0Var3.j0(-1796998954);
                                    cVar8.invoke(k2Var, i0Var3, 6);
                                }
                                i0Var3.s(false);
                                if (cVar8 != null) {
                                    i0Var3.j0(127691038);
                                    com.google.android.gms.dynamite.f.p0(i0Var3).getClass();
                                    com.google.android.gms.dynamite.f.p0(i0Var3).getClass();
                                    q qVarO = k.o(nVar, 8.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 8.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 10);
                                    com.google.android.gms.dynamite.f.p0(i0Var3).getClass();
                                    q qVarG = n2.g(n2.s(qVarO, 2.0f), 20.0f);
                                    com.google.android.gms.dynamite.f.p0(i0Var3).getClass();
                                    n1.a(i0Var3, p.d(qVarG, com.google.android.gms.dynamite.f.b0(i0Var3).j0(), g.b(16.0f)));
                                } else {
                                    i0Var3.j0(120963480);
                                }
                                i0Var3.s(false);
                                androidx.compose.runtime.h1 h1Var6 = h1Var5;
                                y yVar = (y) h1Var6.getValue();
                                q qVarC = androidx.compose.ui.focus.t.c(j2.a(nVar, 1.0f), rVar);
                                Function0 function5 = function0;
                                boolean zG = i0Var3.g(function5);
                                Object objU10 = i0Var3.U();
                                w0 w0Var2 = l.f6605a;
                                if (zG || objU10 == w0Var2) {
                                    objU10 = new e(function5, h1Var4, 0);
                                    i0Var3.t0(objU10);
                                }
                                q qVarB = androidx.compose.ui.focus.c.b(qVarC, (Function1) objU10);
                                String str5 = str4;
                                boolean zG2 = i0Var3.g(str5);
                                Object objU11 = i0Var3.U();
                                if (zG2 || objU11 == w0Var2) {
                                    objU11 = new androidx.compose.material.i1(str5, 14);
                                    i0Var3.t0(objU11);
                                }
                                q qVarB2 = androidx.compose.ui.semantics.r.b(qVarB, false, (Function1) objU11);
                                j jVar2 = jVar;
                                boolean zI2 = i0Var3.i(jVar2) | i0Var3.g(null);
                                Object objU12 = i0Var3.U();
                                if (zI2 || objU12 == w0Var2) {
                                    objU12 = new a(jVar2, 3);
                                    i0Var3.t0(objU12);
                                }
                                Function1 function6 = (Function1) objU12;
                                boolean zI3 = i0Var3.i(jVar2) | i0Var3.g(null);
                                Object objU13 = i0Var3.U();
                                if (zI3 || objU13 == w0Var2) {
                                    objU13 = new a(jVar2, 4);
                                    i0Var3.t0(objU13);
                                }
                                Function1 function7 = (Function1) objU13;
                                boolean zI4 = i0Var3.i(jVar2) | i0Var3.g(null);
                                Object objU14 = i0Var3.U();
                                if (zI4 || objU14 == w0Var2) {
                                    objU14 = new a(jVar2, 0);
                                    i0Var3.t0(objU14);
                                }
                                Function1 function8 = (Function1) objU14;
                                boolean zI5 = i0Var3.i(jVar2) | i0Var3.g(null);
                                Object objU15 = i0Var3.U();
                                if (zI5 || objU15 == w0Var2) {
                                    objU15 = new a(jVar2, 1);
                                    i0Var3.t0(objU15);
                                }
                                Function1 function9 = (Function1) objU15;
                                boolean zI6 = i0Var3.i(jVar2) | i0Var3.g(null);
                                Object objU16 = i0Var3.U();
                                if (zI6 || objU16 == w0Var2) {
                                    objU16 = new a(jVar2, 2);
                                    i0Var3.t0(objU16);
                                }
                                g1 g1Var = new g1(function6, function7, function8, function9, (Function1) objU16, 8);
                                androidx.compose.ui.graphics.b1 b1Var2 = new androidx.compose.ui.graphics.b1(j2);
                                Function1 function10 = function1;
                                boolean zG3 = i0Var3.g(function10);
                                Object objU17 = i0Var3.U();
                                if (zG3 || objU17 == w0Var2) {
                                    objU17 = new androidx.compose.foundation.text.t(function10, h1Var6, 5);
                                    i0Var3.t0(objU17);
                                }
                                androidx.compose.foundation.text.k.a(yVar, (Function1) objU17, qVarB2, true, b1VarB, h1Var3, g1Var, true, 0, 0, null, null, null, b1Var2, androidx.compose.runtime.internal.g.d(708971815, new i(12, str2, h1Var6), i0Var3), i0Var3, 100663296, 196608, 15888);
                                kotlin.jvm.functions.c cVar9 = cVar6;
                                if (cVar9 == null) {
                                    i0Var3.j0(131221131);
                                } else {
                                    i0Var3.j0(-1796882378);
                                    cVar9.invoke(k2Var, i0Var3, 6);
                                }
                                i0Var3.s(false);
                                i0Var3.s(true);
                            } else {
                                i0Var3.c0();
                            }
                            return Unit.f87273a;
                        }
                    };
                    str4 = str4;
                    com.facebook.appevents.c.a(aVar, qVarI, androidx.compose.runtime.internal.g.d(-1534318586, function3, i0Var), i0Var, 384);
                    if (str4 != null) {
                        i0Var.j0(-174416117);
                        a(str4, i0Var, i16);
                        z11 = false;
                    } else {
                        z11 = false;
                        i0Var.j0(-184738280);
                    }
                    i0Var.s(z11);
                    i0Var.s(true);
                    z4 = true;
                    z5 = true;
                    h1Var2 = h1Var3;
                    cVar4 = cVar6;
                    cVar5 = cVar3;
                } else {
                    i0Var = i0Var2;
                    i0Var.c0();
                    z4 = z;
                    cVar4 = cVar2;
                    cVar5 = cVar3;
                    z5 = z2;
                }
                y1VarW = i0Var.w();
                if (y1VarW != null) {
                    y1VarW.f6839d = new in.swiggy.android.widget.discovery.facets.compose.c(str, function1, qVar, str2, str4, z4, h1Var2, function0, z5, cVar5, cVar4, i2, i3, i4);
                }
            }
            i11 |= 384;
            if ((i7 & 306783379) == 306783378) {
                z3 = true;
            } else {
                z3 = true;
            }
            if (i0Var2.Z(i7 & 1, z3)) {
                if (i19 != 0) {
                    h1Var3 = h1.f4731e;
                } else {
                    h1Var3 = h1Var2;
                }
                if (i9 != 0) {
                    cVar3 = null;
                }
                if (i12 != 0) {
                    cVar6 = null;
                } else {
                    cVar6 = cVar2;
                }
                objU = i0Var2.U();
                w0Var = l.f6605a;
                if (objU == w0Var) {
                    objU = w.d(i0Var2);
                }
                rVar = (r) objU;
                final j jVar2 = (j) i0Var2.k(i1.f8067i);
                view = (View) i0Var2.k(AndroidCompositionLocals_androidKt.f7936f);
                objU2 = i0Var2.U();
                if (objU2 == w0Var) {
                    objU2 = androidx.camera.camera2.internal.l.e(i0Var2);
                }
                androidx.compose.foundation.interaction.l lVar2 = (androidx.compose.foundation.interaction.l) objU2;
                objU3 = i0Var2.U();
                if (objU3 == w0Var) {
                    objU3 = androidx.compose.animation.core.c.a(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
                    i0Var2.t0(objU3);
                }
                bVar = (androidx.compose.animation.core.b) objU3;
                objU4 = i0Var2.U();
                if (objU4 == w0Var) {
                    objU4 = t.p(Boolean.FALSE);
                    i0Var2.t0(objU4);
                }
                h1Var4 = (androidx.compose.runtime.h1) objU4;
                objU5 = i0Var2.U();
                if (objU5 == w0Var) {
                    int length2 = str.length();
                    i14 = 4;
                    objU5 = t.p(new y(4, str, com.facebook.appevents.j.e(length2, length2)));
                    i0Var2.t0(objU5);
                } else {
                    i14 = 4;
                }
                h1Var5 = (androidx.compose.runtime.h1) objU5;
                if ((i7 & 14) == i14) {
                    z6 = true;
                } else {
                    z6 = false;
                }
                objU6 = i0Var2.U();
                if (z6) {
                    objU6 = new SwiggyInputFieldKt$SwiggyInputField$1$1(h1Var5, str, null);
                    i0Var2.t0(objU6);
                } else {
                    objU6 = new SwiggyInputFieldKt$SwiggyInputField$1$1(h1Var5, str, null);
                    i0Var2.t0(objU6);
                }
                androidx.compose.runtime.j.g(i0Var2, str, (Function2) objU6);
                i15 = 57344 & i7;
                if (i15 == 16384) {
                    z7 = true;
                } else {
                    z7 = false;
                }
                zI = z7 | i0Var2.i(view) | i0Var2.i(bVar);
                objU7 = i0Var2.U();
                if (zI) {
                    objU7 = new SwiggyInputFieldKt$SwiggyInputField$2$1(str4, view, bVar, null);
                    i0Var2.t0(objU7);
                } else {
                    objU7 = new SwiggyInputFieldKt$SwiggyInputField$2$1(str4, view, bVar, null);
                    i0Var2.t0(objU7);
                }
                i16 = (i7 >> 12) & 14;
                androidx.compose.runtime.j.g(i0Var2, str4, (Function2) objU7);
                b1 b1Var2 = com.google.android.gms.dynamite.f.r0(i0Var2).r;
                i0Var2.j0(244039187);
                long jB2 = com.google.android.gms.dynamite.f.b0(i0Var2).B();
                i0Var2.s(false);
                final b1 b1VarB2 = b1.b(b1Var2, jB2, 0L, null, null, 0L, 0, 0L, new h0(true), null, 16252926);
                if (str4 != null) {
                    i0Var2.j0(244046376);
                    jI = com.google.android.gms.dynamite.f.b0(i0Var2).F0();
                    z8 = false;
                } else {
                    z8 = false;
                    i0Var2.j0(244047431);
                    jI = com.google.android.gms.dynamite.f.b0(i0Var2).I();
                }
                i0Var2.s(z8);
                final long j3 = jI;
                j0 j0Var2 = (j0) i0Var2.k(k0.f44780a);
                fJ = kotlin.jvm.internal.m.j(i0Var2, j0Var2.f44774d);
                jF1 = com.google.android.gms.dynamite.f.b0(i0Var2).F1();
                q qVarH2 = n1.h(((Number) bVar.d()).floatValue(), in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 2, qVar);
                a0 a0VarA2 = z.a(k.f3587c, androidx.compose.ui.b.f6890m, i0Var2, 0);
                int iHashCode2 = Long.hashCode(i0Var2.T);
                androidx.compose.runtime.internal.k kVarM2 = i0Var2.m();
                q qVarD2 = androidx.compose.ui.j.d(i0Var2, qVarH2);
                androidx.compose.ui.node.g.N0.getClass();
                function2 = androidx.compose.ui.node.f.b;
                i0Var2.n0();
                if (i0Var2.S) {
                    i0Var2.l(function2);
                } else {
                    i0Var2.w0();
                }
                androidx.compose.runtime.j.r(i0Var2, a0VarA2, androidx.compose.ui.node.f.f7797g);
                androidx.compose.runtime.j.r(i0Var2, kVarM2, androidx.compose.ui.node.f.f7796f);
                androidx.compose.runtime.j.r(i0Var2, Integer.valueOf(iHashCode2), androidx.compose.ui.node.f.f7800j);
                androidx.compose.runtime.j.q(i0Var2, androidx.compose.ui.node.f.f7801k);
                androidx.compose.runtime.j.r(i0Var2, qVarD2, androidx.compose.ui.node.f.f7794d);
                if (str4 != null) {
                    kVar = new in.swiggy.android.dls.cardcontainer.k(CardThemeColor.COLOR_NEGATIVE);
                } else if (((Boolean) h1Var4.getValue()).booleanValue()) {
                    kVar = new in.swiggy.android.dls.cardcontainer.k(CardThemeColor.SPECIAL_BUTTON_TEXT);
                } else {
                    kVar = in.swiggy.android.dls.cardcontainer.n.b;
                }
                in.swiggy.android.dls.cardcontainer.a aVar2 = new in.swiggy.android.dls.cardcontainer.a(kVar, new in.swiggy.android.dls.cardcontainer.d(j0Var2.f44774d), h.f44054a, null, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, false, 56);
                if (i15 == 16384) {
                    z9 = true;
                } else {
                    z9 = false;
                }
                zD = z9 | i0Var2.d(fJ) | i0Var2.f(jF1);
                objU8 = i0Var2.U();
                if (zD) {
                    objU8 = new c(jF1, str4, fJ);
                    i0Var2.t0(objU8);
                } else {
                    objU8 = new c(jF1, str4, fJ);
                    i0Var2.t0(objU8);
                }
                q qVarA2 = androidx.compose.ui.draw.h.a(n.b, (Function1) objU8);
                if ((i7 & 458752) == 131072) {
                    z10 = true;
                } else {
                    z10 = false;
                }
                objU9 = i0Var2.U();
                if (z10) {
                    objU9 = new in.swiggy.android.compose.instamart.giftcard.customization.ui.d(rVar, 1);
                    i0Var2.t0(objU9);
                } else {
                    objU9 = new in.swiggy.android.compose.instamart.giftcard.customization.ui.d(rVar, 1);
                    i0Var2.t0(objU9);
                }
                q qVarI2 = p.i(qVarA2, lVar2, null, false, null, null, (Function0) objU9, 28);
                i0Var = i0Var2;
                final kotlin.jvm.functions.c cVar8 = cVar3;
                Function2 function4 = new Function2() { // from class: in.swiggy.android.compose.instamart.giftcard.customization.ui.widgets.d
                    /* JADX WARN: Type inference fix 'apply assigned field type' failed
                    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
                    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
                    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
                    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
                    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
                    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
                    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
                    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
                     */
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        m mVar2 = (m) obj;
                        int iIntValue = ((Integer) obj2).intValue();
                        i0 i0Var3 = (i0) mVar2;
                        if (i0Var3.Z(iIntValue & 1, (iIntValue & 3) != 2)) {
                            n nVar = n.b;
                            q qVarJ = com.swiggy.gandalf.widgets.v2.h.j(i0Var3, n2.g(nVar, 46.0f), 16.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 2);
                            i2 i2VarA = g2.a(k.f3586a, androidx.compose.ui.b.f6888k, i0Var3, 48);
                            int iHashCode3 = Long.hashCode(i0Var3.T);
                            androidx.compose.runtime.internal.k kVarM3 = i0Var3.m();
                            q qVarD3 = androidx.compose.ui.j.d(i0Var3, qVarJ);
                            androidx.compose.ui.node.g.N0.getClass();
                            Function0 function5 = androidx.compose.ui.node.f.b;
                            i0Var3.n0();
                            if (i0Var3.S) {
                                i0Var3.l(function5);
                            } else {
                                i0Var3.w0();
                            }
                            androidx.compose.runtime.j.r(i0Var3, i2VarA, androidx.compose.ui.node.f.f7797g);
                            androidx.compose.runtime.j.r(i0Var3, kVarM3, androidx.compose.ui.node.f.f7796f);
                            androidx.compose.runtime.j.r(i0Var3, Integer.valueOf(iHashCode3), androidx.compose.ui.node.f.f7800j);
                            androidx.compose.runtime.j.q(i0Var3, androidx.compose.ui.node.f.f7801k);
                            androidx.compose.runtime.j.r(i0Var3, qVarD3, androidx.compose.ui.node.f.f7794d);
                            kotlin.jvm.functions.c cVar9 = cVar8;
                            k2 k2Var = k2.f3597a;
                            if (cVar9 == null) {
                                i0Var3.j0(127607275);
                            } else {
                                i0Var3.j0(-1796998954);
                                cVar9.invoke(k2Var, i0Var3, 6);
                            }
                            i0Var3.s(false);
                            if (cVar9 != null) {
                                i0Var3.j0(127691038);
                                com.google.android.gms.dynamite.f.p0(i0Var3).getClass();
                                com.google.android.gms.dynamite.f.p0(i0Var3).getClass();
                                q qVarO = k.o(nVar, 8.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 8.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 10);
                                com.google.android.gms.dynamite.f.p0(i0Var3).getClass();
                                q qVarG = n2.g(n2.s(qVarO, 2.0f), 20.0f);
                                com.google.android.gms.dynamite.f.p0(i0Var3).getClass();
                                n1.a(i0Var3, p.d(qVarG, com.google.android.gms.dynamite.f.b0(i0Var3).j0(), g.b(16.0f)));
                            } else {
                                i0Var3.j0(120963480);
                            }
                            i0Var3.s(false);
                            androidx.compose.runtime.h1 h1Var6 = h1Var5;
                            y yVar = (y) h1Var6.getValue();
                            q qVarC = androidx.compose.ui.focus.t.c(j2.a(nVar, 1.0f), rVar);
                            Function0 function6 = function0;
                            boolean zG = i0Var3.g(function6);
                            Object objU10 = i0Var3.U();
                            w0 w0Var2 = l.f6605a;
                            if (zG || objU10 == w0Var2) {
                                objU10 = new e(function6, h1Var4, 0);
                                i0Var3.t0(objU10);
                            }
                            q qVarB = androidx.compose.ui.focus.c.b(qVarC, (Function1) objU10);
                            String str5 = str4;
                            boolean zG2 = i0Var3.g(str5);
                            Object objU11 = i0Var3.U();
                            if (zG2 || objU11 == w0Var2) {
                                objU11 = new androidx.compose.material.i1(str5, 14);
                                i0Var3.t0(objU11);
                            }
                            q qVarB2 = androidx.compose.ui.semantics.r.b(qVarB, false, (Function1) objU11);
                            j jVar3 = jVar2;
                            boolean zI2 = i0Var3.i(jVar3) | i0Var3.g(null);
                            Object objU12 = i0Var3.U();
                            if (zI2 || objU12 == w0Var2) {
                                objU12 = new a(jVar3, 3);
                                i0Var3.t0(objU12);
                            }
                            Function1 function7 = (Function1) objU12;
                            boolean zI3 = i0Var3.i(jVar3) | i0Var3.g(null);
                            Object objU13 = i0Var3.U();
                            if (zI3 || objU13 == w0Var2) {
                                objU13 = new a(jVar3, 4);
                                i0Var3.t0(objU13);
                            }
                            Function1 function8 = (Function1) objU13;
                            boolean zI4 = i0Var3.i(jVar3) | i0Var3.g(null);
                            Object objU14 = i0Var3.U();
                            if (zI4 || objU14 == w0Var2) {
                                objU14 = new a(jVar3, 0);
                                i0Var3.t0(objU14);
                            }
                            Function1 function9 = (Function1) objU14;
                            boolean zI5 = i0Var3.i(jVar3) | i0Var3.g(null);
                            Object objU15 = i0Var3.U();
                            if (zI5 || objU15 == w0Var2) {
                                objU15 = new a(jVar3, 1);
                                i0Var3.t0(objU15);
                            }
                            Function1 function10 = (Function1) objU15;
                            boolean zI6 = i0Var3.i(jVar3) | i0Var3.g(null);
                            Object objU16 = i0Var3.U();
                            if (zI6 || objU16 == w0Var2) {
                                objU16 = new a(jVar3, 2);
                                i0Var3.t0(objU16);
                            }
                            g1 g1Var = new g1(function7, function8, function9, function10, (Function1) objU16, 8);
                            androidx.compose.ui.graphics.b1 b1Var3 = new androidx.compose.ui.graphics.b1(j3);
                            Function1 function11 = function1;
                            boolean zG3 = i0Var3.g(function11);
                            Object objU17 = i0Var3.U();
                            if (zG3 || objU17 == w0Var2) {
                                objU17 = new androidx.compose.foundation.text.t(function11, h1Var6, 5);
                                i0Var3.t0(objU17);
                            }
                            androidx.compose.foundation.text.k.a(yVar, (Function1) objU17, qVarB2, true, b1VarB2, h1Var3, g1Var, true, 0, 0, null, null, null, b1Var3, androidx.compose.runtime.internal.g.d(708971815, new i(12, str2, h1Var6), i0Var3), i0Var3, 100663296, 196608, 15888);
                            kotlin.jvm.functions.c cVar10 = cVar6;
                            if (cVar10 == null) {
                                i0Var3.j0(131221131);
                            } else {
                                i0Var3.j0(-1796882378);
                                cVar10.invoke(k2Var, i0Var3, 6);
                            }
                            i0Var3.s(false);
                            i0Var3.s(true);
                        } else {
                            i0Var3.c0();
                        }
                        return Unit.f87273a;
                    }
                };
                str4 = str4;
                com.facebook.appevents.c.a(aVar2, qVarI2, androidx.compose.runtime.internal.g.d(-1534318586, function4, i0Var), i0Var, 384);
                if (str4 != null) {
                    i0Var.j0(-174416117);
                    a(str4, i0Var, i16);
                    z11 = false;
                } else {
                    z11 = false;
                    i0Var.j0(-184738280);
                }
                i0Var.s(z11);
                i0Var.s(true);
                z4 = true;
                z5 = true;
                h1Var2 = h1Var3;
                cVar4 = cVar6;
                cVar5 = cVar3;
            } else {
                i0Var = i0Var2;
                i0Var.c0();
                z4 = z;
                cVar4 = cVar2;
                cVar5 = cVar3;
                z5 = z2;
            }
            y1VarW = i0Var.w();
            if (y1VarW != null) {
                y1VarW.f6839d = new in.swiggy.android.widget.discovery.facets.compose.c(str, function1, qVar, str2, str4, z4, h1Var2, function0, z5, cVar5, cVar4, i2, i3, i4);
            }
        }
        i18 = 1769472 | i5;
        h1Var2 = h1Var;
        i6 = i18 | 12582912;
        if ((i2 & 100663296) == 0) {
            if (i0Var2.i(function0)) {
                i17 = 67108864;
            } else {
                i17 = 33554432;
            }
            i6 |= i17;
        }
        i7 = i6 | 805306368;
        i8 = i3 | 6;
        i9 = i4 & Barcode.FORMAT_PDF417;
        if (i9 != 0) {
            i8 = i3 | 54;
            cVar3 = cVar;
        } else {
            cVar3 = cVar;
            if ((i3 & 48) == 0) {
                if (i0Var2.i(cVar3)) {
                    i10 = 32;
                } else {
                    i10 = 16;
                }
                i8 |= i10;
            }
        }
        i11 = i8;
        i12 = i4 & 4096;
        if (i12 != 0) {
            if ((i3 & 384) == 0) {
                if (i0Var2.i(cVar2)) {
                    i13 = 256;
                } else {
                    i13 = 128;
                }
                i11 |= i13;
            }
            if ((i7 & 306783379) == 306783378) {
                z3 = true;
            } else {
                z3 = true;
            }
            if (i0Var2.Z(i7 & 1, z3)) {
                if (i19 != 0) {
                    h1Var3 = h1.f4731e;
                } else {
                    h1Var3 = h1Var2;
                }
                if (i9 != 0) {
                    cVar3 = null;
                }
                if (i12 != 0) {
                    cVar6 = null;
                } else {
                    cVar6 = cVar2;
                }
                objU = i0Var2.U();
                w0Var = l.f6605a;
                if (objU == w0Var) {
                    objU = w.d(i0Var2);
                }
                rVar = (r) objU;
                final j jVar3 = (j) i0Var2.k(i1.f8067i);
                view = (View) i0Var2.k(AndroidCompositionLocals_androidKt.f7936f);
                objU2 = i0Var2.U();
                if (objU2 == w0Var) {
                    objU2 = androidx.camera.camera2.internal.l.e(i0Var2);
                }
                androidx.compose.foundation.interaction.l lVar3 = (androidx.compose.foundation.interaction.l) objU2;
                objU3 = i0Var2.U();
                if (objU3 == w0Var) {
                    objU3 = androidx.compose.animation.core.c.a(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
                    i0Var2.t0(objU3);
                }
                bVar = (androidx.compose.animation.core.b) objU3;
                objU4 = i0Var2.U();
                if (objU4 == w0Var) {
                    objU4 = t.p(Boolean.FALSE);
                    i0Var2.t0(objU4);
                }
                h1Var4 = (androidx.compose.runtime.h1) objU4;
                objU5 = i0Var2.U();
                if (objU5 == w0Var) {
                    int length3 = str.length();
                    i14 = 4;
                    objU5 = t.p(new y(4, str, com.facebook.appevents.j.e(length3, length3)));
                    i0Var2.t0(objU5);
                } else {
                    i14 = 4;
                }
                h1Var5 = (androidx.compose.runtime.h1) objU5;
                if ((i7 & 14) == i14) {
                    z6 = true;
                } else {
                    z6 = false;
                }
                objU6 = i0Var2.U();
                if (z6) {
                    objU6 = new SwiggyInputFieldKt$SwiggyInputField$1$1(h1Var5, str, null);
                    i0Var2.t0(objU6);
                } else {
                    objU6 = new SwiggyInputFieldKt$SwiggyInputField$1$1(h1Var5, str, null);
                    i0Var2.t0(objU6);
                }
                androidx.compose.runtime.j.g(i0Var2, str, (Function2) objU6);
                i15 = 57344 & i7;
                if (i15 == 16384) {
                    z7 = true;
                } else {
                    z7 = false;
                }
                zI = z7 | i0Var2.i(view) | i0Var2.i(bVar);
                objU7 = i0Var2.U();
                if (zI) {
                    objU7 = new SwiggyInputFieldKt$SwiggyInputField$2$1(str4, view, bVar, null);
                    i0Var2.t0(objU7);
                } else {
                    objU7 = new SwiggyInputFieldKt$SwiggyInputField$2$1(str4, view, bVar, null);
                    i0Var2.t0(objU7);
                }
                i16 = (i7 >> 12) & 14;
                androidx.compose.runtime.j.g(i0Var2, str4, (Function2) objU7);
                b1 b1Var3 = com.google.android.gms.dynamite.f.r0(i0Var2).r;
                i0Var2.j0(244039187);
                long jB3 = com.google.android.gms.dynamite.f.b0(i0Var2).B();
                i0Var2.s(false);
                final b1 b1VarB3 = b1.b(b1Var3, jB3, 0L, null, null, 0L, 0, 0L, new h0(true), null, 16252926);
                if (str4 != null) {
                    i0Var2.j0(244046376);
                    jI = com.google.android.gms.dynamite.f.b0(i0Var2).F0();
                    z8 = false;
                } else {
                    z8 = false;
                    i0Var2.j0(244047431);
                    jI = com.google.android.gms.dynamite.f.b0(i0Var2).I();
                }
                i0Var2.s(z8);
                final long j4 = jI;
                j0 j0Var3 = (j0) i0Var2.k(k0.f44780a);
                fJ = kotlin.jvm.internal.m.j(i0Var2, j0Var3.f44774d);
                jF1 = com.google.android.gms.dynamite.f.b0(i0Var2).F1();
                q qVarH3 = n1.h(((Number) bVar.d()).floatValue(), in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 2, qVar);
                a0 a0VarA3 = z.a(k.f3587c, androidx.compose.ui.b.f6890m, i0Var2, 0);
                int iHashCode3 = Long.hashCode(i0Var2.T);
                androidx.compose.runtime.internal.k kVarM3 = i0Var2.m();
                q qVarD3 = androidx.compose.ui.j.d(i0Var2, qVarH3);
                androidx.compose.ui.node.g.N0.getClass();
                function2 = androidx.compose.ui.node.f.b;
                i0Var2.n0();
                if (i0Var2.S) {
                    i0Var2.l(function2);
                } else {
                    i0Var2.w0();
                }
                androidx.compose.runtime.j.r(i0Var2, a0VarA3, androidx.compose.ui.node.f.f7797g);
                androidx.compose.runtime.j.r(i0Var2, kVarM3, androidx.compose.ui.node.f.f7796f);
                androidx.compose.runtime.j.r(i0Var2, Integer.valueOf(iHashCode3), androidx.compose.ui.node.f.f7800j);
                androidx.compose.runtime.j.q(i0Var2, androidx.compose.ui.node.f.f7801k);
                androidx.compose.runtime.j.r(i0Var2, qVarD3, androidx.compose.ui.node.f.f7794d);
                if (str4 != null) {
                    kVar = new in.swiggy.android.dls.cardcontainer.k(CardThemeColor.COLOR_NEGATIVE);
                } else if (((Boolean) h1Var4.getValue()).booleanValue()) {
                    kVar = new in.swiggy.android.dls.cardcontainer.k(CardThemeColor.SPECIAL_BUTTON_TEXT);
                } else {
                    kVar = in.swiggy.android.dls.cardcontainer.n.b;
                }
                in.swiggy.android.dls.cardcontainer.a aVar3 = new in.swiggy.android.dls.cardcontainer.a(kVar, new in.swiggy.android.dls.cardcontainer.d(j0Var3.f44774d), h.f44054a, null, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, false, 56);
                if (i15 == 16384) {
                    z9 = true;
                } else {
                    z9 = false;
                }
                zD = z9 | i0Var2.d(fJ) | i0Var2.f(jF1);
                objU8 = i0Var2.U();
                if (zD) {
                    objU8 = new c(jF1, str4, fJ);
                    i0Var2.t0(objU8);
                } else {
                    objU8 = new c(jF1, str4, fJ);
                    i0Var2.t0(objU8);
                }
                q qVarA3 = androidx.compose.ui.draw.h.a(n.b, (Function1) objU8);
                if ((i7 & 458752) == 131072) {
                    z10 = true;
                } else {
                    z10 = false;
                }
                objU9 = i0Var2.U();
                if (z10) {
                    objU9 = new in.swiggy.android.compose.instamart.giftcard.customization.ui.d(rVar, 1);
                    i0Var2.t0(objU9);
                } else {
                    objU9 = new in.swiggy.android.compose.instamart.giftcard.customization.ui.d(rVar, 1);
                    i0Var2.t0(objU9);
                }
                q qVarI3 = p.i(qVarA3, lVar3, null, false, null, null, (Function0) objU9, 28);
                i0Var = i0Var2;
                final kotlin.jvm.functions.c cVar9 = cVar3;
                Function2 function5 = new Function2() { // from class: in.swiggy.android.compose.instamart.giftcard.customization.ui.widgets.d
                    /* JADX WARN: Type inference fix 'apply assigned field type' failed
                    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
                    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
                    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
                    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
                    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
                    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
                    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
                    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
                     */
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        m mVar2 = (m) obj;
                        int iIntValue = ((Integer) obj2).intValue();
                        i0 i0Var3 = (i0) mVar2;
                        if (i0Var3.Z(iIntValue & 1, (iIntValue & 3) != 2)) {
                            n nVar = n.b;
                            q qVarJ = com.swiggy.gandalf.widgets.v2.h.j(i0Var3, n2.g(nVar, 46.0f), 16.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 2);
                            i2 i2VarA = g2.a(k.f3586a, androidx.compose.ui.b.f6888k, i0Var3, 48);
                            int iHashCode4 = Long.hashCode(i0Var3.T);
                            androidx.compose.runtime.internal.k kVarM4 = i0Var3.m();
                            q qVarD4 = androidx.compose.ui.j.d(i0Var3, qVarJ);
                            androidx.compose.ui.node.g.N0.getClass();
                            Function0 function6 = androidx.compose.ui.node.f.b;
                            i0Var3.n0();
                            if (i0Var3.S) {
                                i0Var3.l(function6);
                            } else {
                                i0Var3.w0();
                            }
                            androidx.compose.runtime.j.r(i0Var3, i2VarA, androidx.compose.ui.node.f.f7797g);
                            androidx.compose.runtime.j.r(i0Var3, kVarM4, androidx.compose.ui.node.f.f7796f);
                            androidx.compose.runtime.j.r(i0Var3, Integer.valueOf(iHashCode4), androidx.compose.ui.node.f.f7800j);
                            androidx.compose.runtime.j.q(i0Var3, androidx.compose.ui.node.f.f7801k);
                            androidx.compose.runtime.j.r(i0Var3, qVarD4, androidx.compose.ui.node.f.f7794d);
                            kotlin.jvm.functions.c cVar10 = cVar9;
                            k2 k2Var = k2.f3597a;
                            if (cVar10 == null) {
                                i0Var3.j0(127607275);
                            } else {
                                i0Var3.j0(-1796998954);
                                cVar10.invoke(k2Var, i0Var3, 6);
                            }
                            i0Var3.s(false);
                            if (cVar10 != null) {
                                i0Var3.j0(127691038);
                                com.google.android.gms.dynamite.f.p0(i0Var3).getClass();
                                com.google.android.gms.dynamite.f.p0(i0Var3).getClass();
                                q qVarO = k.o(nVar, 8.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 8.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 10);
                                com.google.android.gms.dynamite.f.p0(i0Var3).getClass();
                                q qVarG = n2.g(n2.s(qVarO, 2.0f), 20.0f);
                                com.google.android.gms.dynamite.f.p0(i0Var3).getClass();
                                n1.a(i0Var3, p.d(qVarG, com.google.android.gms.dynamite.f.b0(i0Var3).j0(), g.b(16.0f)));
                            } else {
                                i0Var3.j0(120963480);
                            }
                            i0Var3.s(false);
                            androidx.compose.runtime.h1 h1Var6 = h1Var5;
                            y yVar = (y) h1Var6.getValue();
                            q qVarC = androidx.compose.ui.focus.t.c(j2.a(nVar, 1.0f), rVar);
                            Function0 function7 = function0;
                            boolean zG = i0Var3.g(function7);
                            Object objU10 = i0Var3.U();
                            w0 w0Var2 = l.f6605a;
                            if (zG || objU10 == w0Var2) {
                                objU10 = new e(function7, h1Var4, 0);
                                i0Var3.t0(objU10);
                            }
                            q qVarB = androidx.compose.ui.focus.c.b(qVarC, (Function1) objU10);
                            String str5 = str4;
                            boolean zG2 = i0Var3.g(str5);
                            Object objU11 = i0Var3.U();
                            if (zG2 || objU11 == w0Var2) {
                                objU11 = new androidx.compose.material.i1(str5, 14);
                                i0Var3.t0(objU11);
                            }
                            q qVarB2 = androidx.compose.ui.semantics.r.b(qVarB, false, (Function1) objU11);
                            j jVar4 = jVar3;
                            boolean zI2 = i0Var3.i(jVar4) | i0Var3.g(null);
                            Object objU12 = i0Var3.U();
                            if (zI2 || objU12 == w0Var2) {
                                objU12 = new a(jVar4, 3);
                                i0Var3.t0(objU12);
                            }
                            Function1 function8 = (Function1) objU12;
                            boolean zI3 = i0Var3.i(jVar4) | i0Var3.g(null);
                            Object objU13 = i0Var3.U();
                            if (zI3 || objU13 == w0Var2) {
                                objU13 = new a(jVar4, 4);
                                i0Var3.t0(objU13);
                            }
                            Function1 function9 = (Function1) objU13;
                            boolean zI4 = i0Var3.i(jVar4) | i0Var3.g(null);
                            Object objU14 = i0Var3.U();
                            if (zI4 || objU14 == w0Var2) {
                                objU14 = new a(jVar4, 0);
                                i0Var3.t0(objU14);
                            }
                            Function1 function10 = (Function1) objU14;
                            boolean zI5 = i0Var3.i(jVar4) | i0Var3.g(null);
                            Object objU15 = i0Var3.U();
                            if (zI5 || objU15 == w0Var2) {
                                objU15 = new a(jVar4, 1);
                                i0Var3.t0(objU15);
                            }
                            Function1 function11 = (Function1) objU15;
                            boolean zI6 = i0Var3.i(jVar4) | i0Var3.g(null);
                            Object objU16 = i0Var3.U();
                            if (zI6 || objU16 == w0Var2) {
                                objU16 = new a(jVar4, 2);
                                i0Var3.t0(objU16);
                            }
                            g1 g1Var = new g1(function8, function9, function10, function11, (Function1) objU16, 8);
                            androidx.compose.ui.graphics.b1 b1Var4 = new androidx.compose.ui.graphics.b1(j4);
                            Function1 function12 = function1;
                            boolean zG3 = i0Var3.g(function12);
                            Object objU17 = i0Var3.U();
                            if (zG3 || objU17 == w0Var2) {
                                objU17 = new androidx.compose.foundation.text.t(function12, h1Var6, 5);
                                i0Var3.t0(objU17);
                            }
                            androidx.compose.foundation.text.k.a(yVar, (Function1) objU17, qVarB2, true, b1VarB3, h1Var3, g1Var, true, 0, 0, null, null, null, b1Var4, androidx.compose.runtime.internal.g.d(708971815, new i(12, str2, h1Var6), i0Var3), i0Var3, 100663296, 196608, 15888);
                            kotlin.jvm.functions.c cVar11 = cVar6;
                            if (cVar11 == null) {
                                i0Var3.j0(131221131);
                            } else {
                                i0Var3.j0(-1796882378);
                                cVar11.invoke(k2Var, i0Var3, 6);
                            }
                            i0Var3.s(false);
                            i0Var3.s(true);
                        } else {
                            i0Var3.c0();
                        }
                        return Unit.f87273a;
                    }
                };
                str4 = str4;
                com.facebook.appevents.c.a(aVar3, qVarI3, androidx.compose.runtime.internal.g.d(-1534318586, function5, i0Var), i0Var, 384);
                if (str4 != null) {
                    i0Var.j0(-174416117);
                    a(str4, i0Var, i16);
                    z11 = false;
                } else {
                    z11 = false;
                    i0Var.j0(-184738280);
                }
                i0Var.s(z11);
                i0Var.s(true);
                z4 = true;
                z5 = true;
                h1Var2 = h1Var3;
                cVar4 = cVar6;
                cVar5 = cVar3;
            } else {
                i0Var = i0Var2;
                i0Var.c0();
                z4 = z;
                cVar4 = cVar2;
                cVar5 = cVar3;
                z5 = z2;
            }
            y1VarW = i0Var.w();
            if (y1VarW != null) {
                y1VarW.f6839d = new in.swiggy.android.widget.discovery.facets.compose.c(str, function1, qVar, str2, str4, z4, h1Var2, function0, z5, cVar5, cVar4, i2, i3, i4);
            }
        }
        i11 |= 384;
        if ((i7 & 306783379) == 306783378) {
            z3 = true;
        } else {
            z3 = true;
        }
        if (i0Var2.Z(i7 & 1, z3)) {
            if (i19 != 0) {
                h1Var3 = h1.f4731e;
            } else {
                h1Var3 = h1Var2;
            }
            if (i9 != 0) {
                cVar3 = null;
            }
            if (i12 != 0) {
                cVar6 = null;
            } else {
                cVar6 = cVar2;
            }
            objU = i0Var2.U();
            w0Var = l.f6605a;
            if (objU == w0Var) {
                objU = w.d(i0Var2);
            }
            rVar = (r) objU;
            final j jVar4 = (j) i0Var2.k(i1.f8067i);
            view = (View) i0Var2.k(AndroidCompositionLocals_androidKt.f7936f);
            objU2 = i0Var2.U();
            if (objU2 == w0Var) {
                objU2 = androidx.camera.camera2.internal.l.e(i0Var2);
            }
            androidx.compose.foundation.interaction.l lVar4 = (androidx.compose.foundation.interaction.l) objU2;
            objU3 = i0Var2.U();
            if (objU3 == w0Var) {
                objU3 = androidx.compose.animation.core.c.a(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
                i0Var2.t0(objU3);
            }
            bVar = (androidx.compose.animation.core.b) objU3;
            objU4 = i0Var2.U();
            if (objU4 == w0Var) {
                objU4 = t.p(Boolean.FALSE);
                i0Var2.t0(objU4);
            }
            h1Var4 = (androidx.compose.runtime.h1) objU4;
            objU5 = i0Var2.U();
            if (objU5 == w0Var) {
                int length4 = str.length();
                i14 = 4;
                objU5 = t.p(new y(4, str, com.facebook.appevents.j.e(length4, length4)));
                i0Var2.t0(objU5);
            } else {
                i14 = 4;
            }
            h1Var5 = (androidx.compose.runtime.h1) objU5;
            if ((i7 & 14) == i14) {
                z6 = true;
            } else {
                z6 = false;
            }
            objU6 = i0Var2.U();
            if (z6) {
                objU6 = new SwiggyInputFieldKt$SwiggyInputField$1$1(h1Var5, str, null);
                i0Var2.t0(objU6);
            } else {
                objU6 = new SwiggyInputFieldKt$SwiggyInputField$1$1(h1Var5, str, null);
                i0Var2.t0(objU6);
            }
            androidx.compose.runtime.j.g(i0Var2, str, (Function2) objU6);
            i15 = 57344 & i7;
            if (i15 == 16384) {
                z7 = true;
            } else {
                z7 = false;
            }
            zI = z7 | i0Var2.i(view) | i0Var2.i(bVar);
            objU7 = i0Var2.U();
            if (zI) {
                objU7 = new SwiggyInputFieldKt$SwiggyInputField$2$1(str4, view, bVar, null);
                i0Var2.t0(objU7);
            } else {
                objU7 = new SwiggyInputFieldKt$SwiggyInputField$2$1(str4, view, bVar, null);
                i0Var2.t0(objU7);
            }
            i16 = (i7 >> 12) & 14;
            androidx.compose.runtime.j.g(i0Var2, str4, (Function2) objU7);
            b1 b1Var4 = com.google.android.gms.dynamite.f.r0(i0Var2).r;
            i0Var2.j0(244039187);
            long jB4 = com.google.android.gms.dynamite.f.b0(i0Var2).B();
            i0Var2.s(false);
            final b1 b1VarB4 = b1.b(b1Var4, jB4, 0L, null, null, 0L, 0, 0L, new h0(true), null, 16252926);
            if (str4 != null) {
                i0Var2.j0(244046376);
                jI = com.google.android.gms.dynamite.f.b0(i0Var2).F0();
                z8 = false;
            } else {
                z8 = false;
                i0Var2.j0(244047431);
                jI = com.google.android.gms.dynamite.f.b0(i0Var2).I();
            }
            i0Var2.s(z8);
            final long j5 = jI;
            j0 j0Var4 = (j0) i0Var2.k(k0.f44780a);
            fJ = kotlin.jvm.internal.m.j(i0Var2, j0Var4.f44774d);
            jF1 = com.google.android.gms.dynamite.f.b0(i0Var2).F1();
            q qVarH4 = n1.h(((Number) bVar.d()).floatValue(), in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 2, qVar);
            a0 a0VarA4 = z.a(k.f3587c, androidx.compose.ui.b.f6890m, i0Var2, 0);
            int iHashCode4 = Long.hashCode(i0Var2.T);
            androidx.compose.runtime.internal.k kVarM4 = i0Var2.m();
            q qVarD4 = androidx.compose.ui.j.d(i0Var2, qVarH4);
            androidx.compose.ui.node.g.N0.getClass();
            function2 = androidx.compose.ui.node.f.b;
            i0Var2.n0();
            if (i0Var2.S) {
                i0Var2.l(function2);
            } else {
                i0Var2.w0();
            }
            androidx.compose.runtime.j.r(i0Var2, a0VarA4, androidx.compose.ui.node.f.f7797g);
            androidx.compose.runtime.j.r(i0Var2, kVarM4, androidx.compose.ui.node.f.f7796f);
            androidx.compose.runtime.j.r(i0Var2, Integer.valueOf(iHashCode4), androidx.compose.ui.node.f.f7800j);
            androidx.compose.runtime.j.q(i0Var2, androidx.compose.ui.node.f.f7801k);
            androidx.compose.runtime.j.r(i0Var2, qVarD4, androidx.compose.ui.node.f.f7794d);
            if (str4 != null) {
                kVar = new in.swiggy.android.dls.cardcontainer.k(CardThemeColor.COLOR_NEGATIVE);
            } else if (((Boolean) h1Var4.getValue()).booleanValue()) {
                kVar = new in.swiggy.android.dls.cardcontainer.k(CardThemeColor.SPECIAL_BUTTON_TEXT);
            } else {
                kVar = in.swiggy.android.dls.cardcontainer.n.b;
            }
            in.swiggy.android.dls.cardcontainer.a aVar4 = new in.swiggy.android.dls.cardcontainer.a(kVar, new in.swiggy.android.dls.cardcontainer.d(j0Var4.f44774d), h.f44054a, null, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, false, 56);
            if (i15 == 16384) {
                z9 = true;
            } else {
                z9 = false;
            }
            zD = z9 | i0Var2.d(fJ) | i0Var2.f(jF1);
            objU8 = i0Var2.U();
            if (zD) {
                objU8 = new c(jF1, str4, fJ);
                i0Var2.t0(objU8);
            } else {
                objU8 = new c(jF1, str4, fJ);
                i0Var2.t0(objU8);
            }
            q qVarA4 = androidx.compose.ui.draw.h.a(n.b, (Function1) objU8);
            if ((i7 & 458752) == 131072) {
                z10 = true;
            } else {
                z10 = false;
            }
            objU9 = i0Var2.U();
            if (z10) {
                objU9 = new in.swiggy.android.compose.instamart.giftcard.customization.ui.d(rVar, 1);
                i0Var2.t0(objU9);
            } else {
                objU9 = new in.swiggy.android.compose.instamart.giftcard.customization.ui.d(rVar, 1);
                i0Var2.t0(objU9);
            }
            q qVarI4 = p.i(qVarA4, lVar4, null, false, null, null, (Function0) objU9, 28);
            i0Var = i0Var2;
            final kotlin.jvm.functions.c cVar10 = cVar3;
            Function2 function6 = new Function2() { // from class: in.swiggy.android.compose.instamart.giftcard.customization.ui.widgets.d
                /* JADX WARN: Type inference fix 'apply assigned field type' failed
                java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
                	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
                	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
                	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
                	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
                	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
                	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
                	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
                 */
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    m mVar2 = (m) obj;
                    int iIntValue = ((Integer) obj2).intValue();
                    i0 i0Var3 = (i0) mVar2;
                    if (i0Var3.Z(iIntValue & 1, (iIntValue & 3) != 2)) {
                        n nVar = n.b;
                        q qVarJ = com.swiggy.gandalf.widgets.v2.h.j(i0Var3, n2.g(nVar, 46.0f), 16.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 2);
                        i2 i2VarA = g2.a(k.f3586a, androidx.compose.ui.b.f6888k, i0Var3, 48);
                        int iHashCode5 = Long.hashCode(i0Var3.T);
                        androidx.compose.runtime.internal.k kVarM5 = i0Var3.m();
                        q qVarD5 = androidx.compose.ui.j.d(i0Var3, qVarJ);
                        androidx.compose.ui.node.g.N0.getClass();
                        Function0 function7 = androidx.compose.ui.node.f.b;
                        i0Var3.n0();
                        if (i0Var3.S) {
                            i0Var3.l(function7);
                        } else {
                            i0Var3.w0();
                        }
                        androidx.compose.runtime.j.r(i0Var3, i2VarA, androidx.compose.ui.node.f.f7797g);
                        androidx.compose.runtime.j.r(i0Var3, kVarM5, androidx.compose.ui.node.f.f7796f);
                        androidx.compose.runtime.j.r(i0Var3, Integer.valueOf(iHashCode5), androidx.compose.ui.node.f.f7800j);
                        androidx.compose.runtime.j.q(i0Var3, androidx.compose.ui.node.f.f7801k);
                        androidx.compose.runtime.j.r(i0Var3, qVarD5, androidx.compose.ui.node.f.f7794d);
                        kotlin.jvm.functions.c cVar11 = cVar10;
                        k2 k2Var = k2.f3597a;
                        if (cVar11 == null) {
                            i0Var3.j0(127607275);
                        } else {
                            i0Var3.j0(-1796998954);
                            cVar11.invoke(k2Var, i0Var3, 6);
                        }
                        i0Var3.s(false);
                        if (cVar11 != null) {
                            i0Var3.j0(127691038);
                            com.google.android.gms.dynamite.f.p0(i0Var3).getClass();
                            com.google.android.gms.dynamite.f.p0(i0Var3).getClass();
                            q qVarO = k.o(nVar, 8.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 8.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 10);
                            com.google.android.gms.dynamite.f.p0(i0Var3).getClass();
                            q qVarG = n2.g(n2.s(qVarO, 2.0f), 20.0f);
                            com.google.android.gms.dynamite.f.p0(i0Var3).getClass();
                            n1.a(i0Var3, p.d(qVarG, com.google.android.gms.dynamite.f.b0(i0Var3).j0(), g.b(16.0f)));
                        } else {
                            i0Var3.j0(120963480);
                        }
                        i0Var3.s(false);
                        androidx.compose.runtime.h1 h1Var6 = h1Var5;
                        y yVar = (y) h1Var6.getValue();
                        q qVarC = androidx.compose.ui.focus.t.c(j2.a(nVar, 1.0f), rVar);
                        Function0 function8 = function0;
                        boolean zG = i0Var3.g(function8);
                        Object objU10 = i0Var3.U();
                        w0 w0Var2 = l.f6605a;
                        if (zG || objU10 == w0Var2) {
                            objU10 = new e(function8, h1Var4, 0);
                            i0Var3.t0(objU10);
                        }
                        q qVarB = androidx.compose.ui.focus.c.b(qVarC, (Function1) objU10);
                        String str5 = str4;
                        boolean zG2 = i0Var3.g(str5);
                        Object objU11 = i0Var3.U();
                        if (zG2 || objU11 == w0Var2) {
                            objU11 = new androidx.compose.material.i1(str5, 14);
                            i0Var3.t0(objU11);
                        }
                        q qVarB2 = androidx.compose.ui.semantics.r.b(qVarB, false, (Function1) objU11);
                        j jVar5 = jVar4;
                        boolean zI2 = i0Var3.i(jVar5) | i0Var3.g(null);
                        Object objU12 = i0Var3.U();
                        if (zI2 || objU12 == w0Var2) {
                            objU12 = new a(jVar5, 3);
                            i0Var3.t0(objU12);
                        }
                        Function1 function9 = (Function1) objU12;
                        boolean zI3 = i0Var3.i(jVar5) | i0Var3.g(null);
                        Object objU13 = i0Var3.U();
                        if (zI3 || objU13 == w0Var2) {
                            objU13 = new a(jVar5, 4);
                            i0Var3.t0(objU13);
                        }
                        Function1 function10 = (Function1) objU13;
                        boolean zI4 = i0Var3.i(jVar5) | i0Var3.g(null);
                        Object objU14 = i0Var3.U();
                        if (zI4 || objU14 == w0Var2) {
                            objU14 = new a(jVar5, 0);
                            i0Var3.t0(objU14);
                        }
                        Function1 function11 = (Function1) objU14;
                        boolean zI5 = i0Var3.i(jVar5) | i0Var3.g(null);
                        Object objU15 = i0Var3.U();
                        if (zI5 || objU15 == w0Var2) {
                            objU15 = new a(jVar5, 1);
                            i0Var3.t0(objU15);
                        }
                        Function1 function12 = (Function1) objU15;
                        boolean zI6 = i0Var3.i(jVar5) | i0Var3.g(null);
                        Object objU16 = i0Var3.U();
                        if (zI6 || objU16 == w0Var2) {
                            objU16 = new a(jVar5, 2);
                            i0Var3.t0(objU16);
                        }
                        g1 g1Var = new g1(function9, function10, function11, function12, (Function1) objU16, 8);
                        androidx.compose.ui.graphics.b1 b1Var5 = new androidx.compose.ui.graphics.b1(j5);
                        Function1 function13 = function1;
                        boolean zG3 = i0Var3.g(function13);
                        Object objU17 = i0Var3.U();
                        if (zG3 || objU17 == w0Var2) {
                            objU17 = new androidx.compose.foundation.text.t(function13, h1Var6, 5);
                            i0Var3.t0(objU17);
                        }
                        androidx.compose.foundation.text.k.a(yVar, (Function1) objU17, qVarB2, true, b1VarB4, h1Var3, g1Var, true, 0, 0, null, null, null, b1Var5, androidx.compose.runtime.internal.g.d(708971815, new i(12, str2, h1Var6), i0Var3), i0Var3, 100663296, 196608, 15888);
                        kotlin.jvm.functions.c cVar12 = cVar6;
                        if (cVar12 == null) {
                            i0Var3.j0(131221131);
                        } else {
                            i0Var3.j0(-1796882378);
                            cVar12.invoke(k2Var, i0Var3, 6);
                        }
                        i0Var3.s(false);
                        i0Var3.s(true);
                    } else {
                        i0Var3.c0();
                    }
                    return Unit.f87273a;
                }
            };
            str4 = str4;
            com.facebook.appevents.c.a(aVar4, qVarI4, androidx.compose.runtime.internal.g.d(-1534318586, function6, i0Var), i0Var, 384);
            if (str4 != null) {
                i0Var.j0(-174416117);
                a(str4, i0Var, i16);
                z11 = false;
            } else {
                z11 = false;
                i0Var.j0(-184738280);
            }
            i0Var.s(z11);
            i0Var.s(true);
            z4 = true;
            z5 = true;
            h1Var2 = h1Var3;
            cVar4 = cVar6;
            cVar5 = cVar3;
        } else {
            i0Var = i0Var2;
            i0Var.c0();
            z4 = z;
            cVar4 = cVar2;
            cVar5 = cVar3;
            z5 = z2;
        }
        y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new in.swiggy.android.widget.discovery.facets.compose.c(str, function1, qVar, str2, str4, z4, h1Var2, function0, z5, cVar5, cVar4, i2, i3, i4);
        }
    }
}
