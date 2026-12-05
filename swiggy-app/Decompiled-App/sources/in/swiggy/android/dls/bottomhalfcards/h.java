package in.swiggy.android.dls.bottomhalfcards;

import android.content.Context;
import android.content.res.Resources;
import androidx.compose.animation.core.x0;
import androidx.compose.foundation.layout.a0;
import androidx.compose.foundation.layout.b1;
import androidx.compose.foundation.layout.k0;
import androidx.compose.foundation.layout.n1;
import androidx.compose.foundation.layout.n2;
import androidx.compose.foundation.layout.r;
import androidx.compose.foundation.layout.z;
import androidx.compose.foundation.p;
import androidx.compose.material.f0;
import androidx.compose.runtime.h1;
import androidx.compose.runtime.i0;
import androidx.compose.runtime.m;
import androidx.compose.runtime.t;
import androidx.compose.runtime.w0;
import androidx.compose.runtime.w2;
import androidx.compose.runtime.y1;
import androidx.compose.runtime.z2;
import androidx.compose.ui.graphics.u0;
import androidx.compose.ui.layout.z0;
import androidx.compose.ui.n;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import androidx.compose.ui.platform.i1;
import androidx.compose.ui.platform.k1;
import androidx.compose.ui.platform.v1;
import androidx.compose.ui.platform.v2;
import androidx.compose.ui.q;
import com.google.mlkit.vision.barcode.common.Barcode;
import com.newrelic.agent.android.util.Streams;
import defpackage.w;
import in.swiggy.android.CommonAppApplication;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
public abstract class h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final x0 f44013a = androidx.compose.animation.core.c.h(0.8f, 250.0f, null, 4);

    /* JADX WARN: Code duplicated, block: B:102:0x0152  */
    /* JADX WARN: Code duplicated, block: B:103:0x0155  */
    /* JADX WARN: Code duplicated, block: B:105:0x0159  */
    /* JADX WARN: Code duplicated, block: B:107:0x015f  */
    /* JADX WARN: Code duplicated, block: B:108:0x0171  */
    /* JADX WARN: Code duplicated, block: B:110:0x0177  */
    /* JADX WARN: Code duplicated, block: B:113:0x0188  */
    /* JADX WARN: Code duplicated, block: B:114:0x018b  */
    /* JADX WARN: Code duplicated, block: B:116:0x018f  */
    /* JADX WARN: Code duplicated, block: B:117:0x0191  */
    /* JADX WARN: Code duplicated, block: B:119:0x0194 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:121:0x0198  */
    /* JADX WARN: Code duplicated, block: B:124:0x01b9  */
    /* JADX WARN: Code duplicated, block: B:126:0x01bd  */
    /* JADX WARN: Code duplicated, block: B:128:0x01c5  */
    /* JADX WARN: Code duplicated, block: B:132:0x01fe  */
    /* JADX WARN: Code duplicated, block: B:133:0x0200  */
    /* JADX WARN: Code duplicated, block: B:136:0x020d A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:137:0x020f A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:138:0x0211  */
    /* JADX WARN: Code duplicated, block: B:139:0x0213 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:140:0x0215  */
    /* JADX WARN: Code duplicated, block: B:141:0x0220  */
    /* JADX WARN: Code duplicated, block: B:142:0x0222  */
    /* JADX WARN: Code duplicated, block: B:146:0x0228  */
    /* JADX WARN: Code duplicated, block: B:150:0x0241 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:152:0x024c  */
    /* JADX WARN: Code duplicated, block: B:155:0x0278  */
    /* JADX WARN: Code duplicated, block: B:158:0x029c A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:159:0x029e  */
    /* JADX WARN: Code duplicated, block: B:15:0x0031  */
    /* JADX WARN: Code duplicated, block: B:162:0x02be  */
    /* JADX WARN: Code duplicated, block: B:163:0x02c0  */
    /* JADX WARN: Code duplicated, block: B:166:0x02c8 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:167:0x02ca  */
    /* JADX WARN: Code duplicated, block: B:170:0x02ec  */
    /* JADX WARN: Code duplicated, block: B:172:0x02f0  */
    /* JADX WARN: Code duplicated, block: B:174:0x02f4  */
    /* JADX WARN: Code duplicated, block: B:175:0x02f6  */
    /* JADX WARN: Code duplicated, block: B:178:0x02ff A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:179:0x0301  */
    /* JADX WARN: Code duplicated, block: B:17:0x0036  */
    /* JADX WARN: Code duplicated, block: B:182:0x0353  */
    /* JADX WARN: Code duplicated, block: B:183:0x0357  */
    /* JADX WARN: Code duplicated, block: B:186:0x036a  */
    /* JADX WARN: Code duplicated, block: B:189:0x037b  */
    /* JADX WARN: Code duplicated, block: B:193:0x039c A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:196:0x03a8  */
    /* JADX WARN: Code duplicated, block: B:197:0x03aa  */
    /* JADX WARN: Code duplicated, block: B:19:0x003a  */
    /* JADX WARN: Code duplicated, block: B:200:0x03b1 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:201:0x03b3  */
    /* JADX WARN: Code duplicated, block: B:204:0x03d7 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:205:0x03d9  */
    /* JADX WARN: Code duplicated, block: B:209:0x0442 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:210:0x0444  */
    /* JADX WARN: Code duplicated, block: B:213:0x0467  */
    /* JADX WARN: Code duplicated, block: B:216:0x04cf  */
    /* JADX WARN: Code duplicated, block: B:217:0x04d3  */
    /* JADX WARN: Code duplicated, block: B:21:0x0042  */
    /* JADX WARN: Code duplicated, block: B:220:0x04e2  */
    /* JADX WARN: Code duplicated, block: B:222:0x04f0  */
    /* JADX WARN: Code duplicated, block: B:226:0x0526  */
    /* JADX WARN: Code duplicated, block: B:228:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:22:0x0045  */
    /* JADX WARN: Code duplicated, block: B:26:0x004c  */
    /* JADX WARN: Code duplicated, block: B:28:0x0051  */
    /* JADX WARN: Code duplicated, block: B:30:0x0055  */
    /* JADX WARN: Code duplicated, block: B:32:0x005d  */
    /* JADX WARN: Code duplicated, block: B:33:0x0060  */
    /* JADX WARN: Code duplicated, block: B:37:0x0067  */
    /* JADX WARN: Code duplicated, block: B:39:0x006c  */
    /* JADX WARN: Code duplicated, block: B:41:0x0070  */
    /* JADX WARN: Code duplicated, block: B:43:0x0078  */
    /* JADX WARN: Code duplicated, block: B:44:0x007b  */
    /* JADX WARN: Code duplicated, block: B:48:0x0086  */
    /* JADX WARN: Code duplicated, block: B:49:0x008b  */
    /* JADX WARN: Code duplicated, block: B:51:0x0091  */
    /* JADX WARN: Code duplicated, block: B:53:0x0097  */
    /* JADX WARN: Code duplicated, block: B:54:0x009a  */
    /* JADX WARN: Code duplicated, block: B:58:0x00aa  */
    /* JADX WARN: Code duplicated, block: B:59:0x00b1  */
    /* JADX WARN: Code duplicated, block: B:61:0x00b9  */
    /* JADX WARN: Code duplicated, block: B:63:0x00bf  */
    /* JADX WARN: Code duplicated, block: B:64:0x00c2  */
    /* JADX WARN: Code duplicated, block: B:68:0x00cc  */
    /* JADX WARN: Code duplicated, block: B:70:0x00d2  */
    /* JADX WARN: Code duplicated, block: B:71:0x00d5  */
    /* JADX WARN: Code duplicated, block: B:75:0x00e5  */
    /* JADX WARN: Code duplicated, block: B:79:0x00ff A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:80:0x0101  */
    /* JADX WARN: Code duplicated, block: B:82:0x0107  */
    /* JADX WARN: Code duplicated, block: B:84:0x0113  */
    /* JADX WARN: Code duplicated, block: B:86:0x0117  */
    /* JADX WARN: Code duplicated, block: B:88:0x011a  */
    /* JADX WARN: Code duplicated, block: B:91:0x011e  */
    /* JADX WARN: Code duplicated, block: B:92:0x0120  */
    /* JADX WARN: Code duplicated, block: B:95:0x0130  */
    /* JADX WARN: Code duplicated, block: B:98:0x013d  */
    /* JADX WARN: Code duplicated, block: B:99:0x013f  */
    public static final void a(q qVar, float f2, long j2, float f3, boolean z, Function0 function0, boolean z2, boolean z3, androidx.compose.runtime.internal.f fVar, m mVar, final int i2, final int i3) {
        float f4;
        int i4;
        long jC;
        int i5;
        int i6;
        float f5;
        int i7;
        int i8;
        boolean z4;
        int i9;
        int i10;
        Function0 function1;
        int i11;
        int i12;
        int i13;
        int i14;
        int i15;
        boolean z5;
        Object objU;
        w0 w0Var;
        boolean z6;
        Object applicationContext;
        l lVar;
        boolean zA;
        Object applicationContext2;
        l lVar2;
        boolean z7;
        boolean z8;
        v1 v1Var;
        int i16;
        int iS;
        boolean z9;
        boolean zH;
        Object objU2;
        int iIntValue;
        n nVar;
        q qVarE;
        float fN0;
        Object objU3;
        androidx.compose.animation.core.b bVar;
        boolean zH2;
        Object objU4;
        int i17;
        boolean z10;
        Object objU5;
        boolean z11;
        boolean z12;
        boolean z13;
        Object objU6;
        androidx.compose.ui.e eVar;
        int iHashCode;
        Function0 function2;
        Function2 function3;
        Function2 function4;
        Function2 function5;
        boolean zI;
        Object objU7;
        Object objU8;
        int iHashCode2;
        final boolean z14;
        final Function0 function6;
        final q qVar2;
        final float f6;
        final float f7;
        final long j3;
        final boolean z15;
        final boolean z16;
        boolean z17;
        Object objU9;
        boolean zI2;
        Object objU10;
        Function0 function7;
        k1 k1Var;
        dagger.a aVar;
        final androidx.compose.runtime.internal.f fVar2;
        y1 y1VarW;
        int i18;
        androidx.compose.runtime.internal.f fVar3 = fVar;
        i0 i0Var = (i0) mVar;
        i0Var.l0(-927571641);
        int i19 = i2 | 6;
        int i20 = i3 & 2;
        if (i20 == 0) {
            if ((i2 & 48) == 0) {
                f4 = f2;
                i19 |= i0Var.d(f4) ? 32 : 16;
            }
            i4 = i3 & 4;
            if (i4 != 0) {
                if ((i2 & 384) == 0) {
                    jC = j2;
                    if (i0Var.f(jC)) {
                        i5 = 256;
                    } else {
                        i5 = 128;
                    }
                    i19 |= i5;
                }
                i6 = i3 & 8;
                if (i6 != 0) {
                    if ((i2 & 3072) == 0) {
                        f5 = f3;
                        if (i0Var.d(f5)) {
                            i7 = Barcode.FORMAT_PDF417;
                        } else {
                            i7 = 1024;
                        }
                        i19 |= i7;
                    }
                    i8 = i3 & 16;
                    if (i8 != 0) {
                        if ((i2 & 24576) == 0) {
                            z4 = z;
                            if (i0Var.h(z4)) {
                                i9 = 16384;
                            } else {
                                i9 = 8192;
                            }
                            i19 |= i9;
                        }
                        i10 = i3 & 32;
                        if (i10 != 0) {
                            i19 |= 196608;
                            function1 = function0;
                        } else {
                            function1 = function0;
                            if ((i2 & 196608) == 0) {
                                if (i0Var.i(function1)) {
                                    i11 = 131072;
                                } else {
                                    i11 = Streams.DEFAULT_BUFFER_SIZE;
                                }
                                i19 |= i11;
                            }
                        }
                        i12 = i19 | 1572864;
                        i13 = i19;
                        i14 = i3 & 128;
                        if (i14 != 0) {
                            i12 = i13 | 14155776;
                        } else if ((i2 & 12582912) == 0) {
                            if (i0Var.h(z3)) {
                                i15 = 8388608;
                            } else {
                                i15 = 4194304;
                            }
                            i12 |= i15;
                        }
                        if ((i2 & 100663296) == 0) {
                            if (i0Var.i(fVar3)) {
                                i18 = 67108864;
                            } else {
                                i18 = 33554432;
                            }
                            i12 |= i18;
                        }
                        if ((i12 & 38347923) == 38347922 || !i0Var.I()) {
                            if (i20 != 0) {
                                f4 = 0.8f;
                            }
                            if (i4 != 0) {
                                jC = androidx.compose.ui.graphics.i0.c(3003121664L);
                            }
                            if (i6 != 0) {
                                f5 = 24.0f;
                            }
                            if (i8 != 0) {
                                z4 = true;
                            }
                            if (i10 != 0) {
                                function1 = null;
                            }
                            if (i14 != 0) {
                                z5 = false;
                            } else {
                                z5 = z3;
                            }
                            i0Var.j0(1849434622);
                            objU = i0Var.U();
                            w0Var = androidx.compose.runtime.l.f6605a;
                            if (objU == w0Var) {
                                objU = androidx.camera.camera2.internal.l.e(i0Var);
                            }
                            androidx.compose.foundation.interaction.l lVar3 = (androidx.compose.foundation.interaction.l) objU;
                            i0Var.s(false);
                            if (function1 != null) {
                                z6 = true;
                            } else {
                                z6 = false;
                            }
                            z2 z2Var = AndroidCompositionLocals_androidKt.b;
                            applicationContext = ((Context) i0Var.k(z2Var)).getApplicationContext();
                            if (applicationContext instanceof l) {
                                lVar = (l) applicationContext;
                            } else {
                                lVar = null;
                            }
                            if (lVar != null) {
                                aVar = ((CommonAppApplication) lVar).v;
                                if (aVar == null) {
                                    Intrinsics.l("remoteConfig");
                                    throw null;
                                }
                                zA = ((in.swiggy.android.config.c) ((in.swiggy.android.commoninterfaces.e) aVar.get())).a("enable_dls_halfcard_compose", false);
                            } else {
                                zA = false;
                            }
                            applicationContext2 = ((Context) i0Var.k(z2Var)).getApplicationContext();
                            if (applicationContext2 instanceof l) {
                                lVar2 = (l) applicationContext2;
                            } else {
                                lVar2 = null;
                            }
                            if (lVar2 != null) {
                                z7 = true;
                            } else {
                                z7 = false;
                            }
                            if (zA || !z4) {
                                z8 = false;
                            } else {
                                z8 = true;
                            }
                            float fJ = kotlin.jvm.internal.m.j(i0Var, in.swiggy.android.dls.h.half_card_max_width);
                            androidx.compose.ui.unit.d dVar = (androidx.compose.ui.unit.d) i0Var.k(i1.f8066h);
                            float f8 = f4;
                            v1Var = (v1) ((v2) i0Var.k(i1.u));
                            float f9 = f5;
                            if (v1Var.b == null) {
                                function7 = v1Var.f8150a;
                                if (function7 != null || (k1Var = (k1) function7.invoke()) == null) {
                                    k1Var = k1.f8076c;
                                }
                                v1Var.b = t.p(k1Var);
                                v1Var.f8150a = null;
                            }
                            h1 h1Var = v1Var.b;
                            h1Var.getClass();
                            i16 = (int) (((k1) ((w2) h1Var).getValue()).f8077a >> 32);
                            iS = dVar.S(fJ);
                            i0Var.j0(-1224400529);
                            boolean zE = i0Var.e(i16) | i0Var.e(iS);
                            if ((i12 & 29360128) == 8388608) {
                                z9 = true;
                            } else {
                                z9 = false;
                            }
                            zH = zE | z9 | i0Var.h(z7);
                            objU2 = i0Var.U();
                            if (zH || objU2 == w0Var) {
                                if (i16 <= 0) {
                                    iS = 0;
                                } else if (z5) {
                                    iS = kotlin.math.c.b(i16 * 0.6f);
                                } else if (z7 || 1 > iS || iS >= i16) {
                                    iS = i16;
                                }
                                objU2 = Integer.valueOf(iS);
                                i0Var.t0(objU2);
                            }
                            iIntValue = ((Number) objU2).intValue();
                            i0Var.s(false);
                            nVar = n.b;
                            if (1 <= iIntValue || iIntValue >= i16) {
                                qVarE = n2.e(nVar, 1.0f);
                            } else {
                                qVarE = n2.s(nVar, dVar.n0(iIntValue));
                            }
                            i0Var.j0(1956905490);
                            fN0 = dVar.n0(((Resources) i0Var.k(AndroidCompositionLocals_androidKt.f7933c)).getDisplayMetrics().heightPixels);
                            i0Var.s(false);
                            i0Var.j0(1849434622);
                            objU3 = i0Var.U();
                            if (objU3 == w0Var) {
                                objU3 = androidx.compose.animation.core.c.a(fN0);
                                i0Var.t0(objU3);
                            }
                            bVar = (androidx.compose.animation.core.b) objU3;
                            i0Var.s(false);
                            Unit unit = Unit.f87273a;
                            i0Var.j0(-1633490746);
                            zH2 = i0Var.h(z8) | i0Var.i(bVar);
                            objU4 = i0Var.U();
                            if (zH2 || objU4 == w0Var) {
                                objU4 = new DlsHalfCard$DlsHalfCard$1$1(bVar, null, z8);
                                i0Var.t0(objU4);
                            }
                            i0Var.s(false);
                            androidx.compose.runtime.j.g(i0Var, unit, (Function2) objU4);
                            i0Var.j0(5004770);
                            i17 = i12 & 458752;
                            if (i17 == 131072) {
                                z10 = true;
                            } else {
                                z10 = false;
                            }
                            objU5 = i0Var.U();
                            if (z10 || objU5 == w0Var) {
                                objU5 = new in.swiggy.android.composer.feature.voiceSearch.ui.f(5, function1);
                                i0Var.t0(objU5);
                            }
                            i0Var.s(false);
                            coil3.svg.internal.a.a(false, (Function0) objU5, i0Var, 0, 1);
                            k0 k0Var = n2.f3607c;
                            i0Var.j0(-1633490746);
                            if ((i12 & 3670016) == 1048576) {
                                z11 = true;
                            } else {
                                z11 = false;
                            }
                            if (i17 == 131072) {
                                z12 = true;
                            } else {
                                z12 = false;
                            }
                            z13 = z11 | z12;
                            objU6 = i0Var.U();
                            if (z13 || objU6 == w0Var) {
                                objU6 = new in.swiggy.android.composer.feature.voiceSearch.ui.f(6, function1);
                                i0Var.t0(objU6);
                            }
                            i0Var.s(false);
                            q qVarI = p.i(k0Var, lVar3, null, false, null, null, (Function0) objU6, 28);
                            u0 u0Var = androidx.compose.ui.graphics.i0.b;
                            q qVarD = p.d(qVarI, jC, u0Var);
                            eVar = androidx.compose.ui.b.n;
                            boolean z18 = z8;
                            long j4 = jC;
                            a0 a0VarA = z.a(androidx.compose.foundation.layout.k.f3588d, eVar, i0Var, 54);
                            iHashCode = Long.hashCode(i0Var.T);
                            androidx.compose.runtime.internal.k kVarM = i0Var.m();
                            q qVarD2 = androidx.compose.ui.j.d(i0Var, qVarD);
                            androidx.compose.ui.node.g.N0.getClass();
                            boolean z19 = z5;
                            function2 = androidx.compose.ui.node.f.b;
                            i0Var.n0();
                            boolean z20 = z4;
                            if (i0Var.S) {
                                i0Var.l(function2);
                            } else {
                                i0Var.w0();
                            }
                            Function2 function8 = androidx.compose.ui.node.f.f7797g;
                            androidx.compose.runtime.j.r(i0Var, a0VarA, function8);
                            function3 = androidx.compose.ui.node.f.f7796f;
                            androidx.compose.runtime.j.r(i0Var, kVarM, function3);
                            function4 = androidx.compose.ui.node.f.f7800j;
                            if (i0Var.S) {
                                function5 = function3;
                            } else {
                                function5 = function3;
                                if (!Intrinsics.e(i0Var.U(), Integer.valueOf(iHashCode))) {
                                }
                                Function2 function9 = androidx.compose.ui.node.f.f7794d;
                                androidx.compose.runtime.j.r(i0Var, qVarD2, function9);
                                n1.a(i0Var, n2.c(n2.e(nVar, 1.0f), 1.0f - f8));
                                i0Var.j0(901425148);
                                if (z6 && z18) {
                                    i0Var.j0(5004770);
                                    if (i17 == 131072) {
                                        z17 = true;
                                    } else {
                                        z17 = false;
                                    }
                                    objU9 = i0Var.U();
                                    if (z17 || objU9 == w0Var) {
                                        objU9 = new in.swiggy.android.composer.feature.voiceSearch.ui.f(7, function1);
                                        i0Var.t0(objU9);
                                    }
                                    Function0 function10 = (Function0) objU9;
                                    i0Var.s(false);
                                    b1 b1Var = new b1(eVar);
                                    i0Var.j0(5004770);
                                    zI2 = i0Var.i(bVar);
                                    objU10 = i0Var.U();
                                    if (zI2 || objU10 == w0Var) {
                                        objU10 = new in.swiggy.android.compose.search.result.overlays.g(bVar, 5);
                                        i0Var.t0(objU10);
                                    }
                                    i0Var.s(false);
                                    f0.h(function10, p.d(n2.o(androidx.compose.foundation.layout.k.o(n1.f(b1Var, (Function1) objU10), in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, kotlin.jvm.internal.m.j(i0Var, in.swiggy.android.dls.h.spacing_medium), 7), 44.0f), androidx.compose.ui.graphics.a0.f7014j, androidx.compose.foundation.shape.g.f4514a), false, b.f43994a, i0Var, 24576, 12);
                                }
                                i0Var.s(false);
                                i0Var.j0(5004770);
                                zI = i0Var.i(bVar);
                                objU7 = i0Var.U();
                                if (zI || objU7 == w0Var) {
                                    objU7 = new in.swiggy.android.compose.search.result.overlays.g(bVar, 6);
                                    i0Var.t0(objU7);
                                }
                                i0Var.s(false);
                                q qVarThen = n1.f(nVar, (Function1) objU7).then(qVarE);
                                i0Var.j0(1849434622);
                                objU8 = i0Var.U();
                                if (objU8 == w0Var) {
                                    objU8 = new in.swiggy.android.discovery.utils.cache.c(21);
                                    i0Var.t0(objU8);
                                }
                                i0Var.s(false);
                                q qVarK = androidx.compose.foundation.layout.z2.k(androidx.compose.foundation.layout.k.o(p.d(androidx.compose.ui.draw.n.a(p.i(qVarThen, lVar3, null, false, null, null, (Function0) objU8, 28), androidx.compose.foundation.shape.g.d(24.0f, 24.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 12)), androidx.compose.ui.graphics.a0.f7009e, u0Var), in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, f9, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 13));
                                z0 z0VarD = r.d(androidx.compose.ui.b.f6879a, false);
                                iHashCode2 = Long.hashCode(i0Var.T);
                                androidx.compose.runtime.internal.k kVarM2 = i0Var.m();
                                q qVarD3 = androidx.compose.ui.j.d(i0Var, qVarK);
                                i0Var.n0();
                                if (i0Var.S) {
                                    i0Var.l(function2);
                                } else {
                                    i0Var.w0();
                                }
                                androidx.compose.runtime.j.r(i0Var, z0VarD, function8);
                                androidx.compose.runtime.j.r(i0Var, kVarM2, function5);
                                if (i0Var.S || !Intrinsics.e(i0Var.U(), Integer.valueOf(iHashCode2))) {
                                    w.A(iHashCode2, i0Var, iHashCode2, function4);
                                }
                                androidx.compose.runtime.j.r(i0Var, qVarD3, function9);
                                androidx.compose.runtime.internal.f fVar4 = fVar;
                                fVar4.invoke(androidx.compose.foundation.layout.w.f3660a, Boolean.valueOf(z18), i0Var, Integer.valueOf(6 | ((i12 >> 18) & 896)));
                                z14 = true;
                                i0Var.s(true);
                                i0Var.s(true);
                                function6 = function1;
                                qVar2 = nVar;
                                f6 = f8;
                                f7 = f9;
                                j3 = j4;
                                z15 = z19;
                                z16 = z20;
                                fVar2 = fVar4;
                            }
                            w.A(iHashCode, i0Var, iHashCode, function4);
                            Function2 function11 = androidx.compose.ui.node.f.f7794d;
                            androidx.compose.runtime.j.r(i0Var, qVarD2, function11);
                            n1.a(i0Var, n2.c(n2.e(nVar, 1.0f), 1.0f - f8));
                            i0Var.j0(901425148);
                            if (z6) {
                                i0Var.j0(5004770);
                                if (i17 == 131072) {
                                    z17 = true;
                                } else {
                                    z17 = false;
                                }
                                objU9 = i0Var.U();
                                if (z17) {
                                    objU9 = new in.swiggy.android.composer.feature.voiceSearch.ui.f(7, function1);
                                    i0Var.t0(objU9);
                                } else {
                                    objU9 = new in.swiggy.android.composer.feature.voiceSearch.ui.f(7, function1);
                                    i0Var.t0(objU9);
                                }
                                Function0 function12 = (Function0) objU9;
                                i0Var.s(false);
                                b1 b1Var2 = new b1(eVar);
                                i0Var.j0(5004770);
                                zI2 = i0Var.i(bVar);
                                objU10 = i0Var.U();
                                if (zI2) {
                                    objU10 = new in.swiggy.android.compose.search.result.overlays.g(bVar, 5);
                                    i0Var.t0(objU10);
                                } else {
                                    objU10 = new in.swiggy.android.compose.search.result.overlays.g(bVar, 5);
                                    i0Var.t0(objU10);
                                }
                                i0Var.s(false);
                                f0.h(function12, p.d(n2.o(androidx.compose.foundation.layout.k.o(n1.f(b1Var2, (Function1) objU10), in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, kotlin.jvm.internal.m.j(i0Var, in.swiggy.android.dls.h.spacing_medium), 7), 44.0f), androidx.compose.ui.graphics.a0.f7014j, androidx.compose.foundation.shape.g.f4514a), false, b.f43994a, i0Var, 24576, 12);
                            }
                            i0Var.s(false);
                            i0Var.j0(5004770);
                            zI = i0Var.i(bVar);
                            objU7 = i0Var.U();
                            if (zI) {
                                objU7 = new in.swiggy.android.compose.search.result.overlays.g(bVar, 6);
                                i0Var.t0(objU7);
                            } else {
                                objU7 = new in.swiggy.android.compose.search.result.overlays.g(bVar, 6);
                                i0Var.t0(objU7);
                            }
                            i0Var.s(false);
                            q qVarThen2 = n1.f(nVar, (Function1) objU7).then(qVarE);
                            i0Var.j0(1849434622);
                            objU8 = i0Var.U();
                            if (objU8 == w0Var) {
                                objU8 = new in.swiggy.android.discovery.utils.cache.c(21);
                                i0Var.t0(objU8);
                            }
                            i0Var.s(false);
                            q qVarK2 = androidx.compose.foundation.layout.z2.k(androidx.compose.foundation.layout.k.o(p.d(androidx.compose.ui.draw.n.a(p.i(qVarThen2, lVar3, null, false, null, null, (Function0) objU8, 28), androidx.compose.foundation.shape.g.d(24.0f, 24.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 12)), androidx.compose.ui.graphics.a0.f7009e, u0Var), in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, f9, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 13));
                            z0 z0VarD2 = r.d(androidx.compose.ui.b.f6879a, false);
                            iHashCode2 = Long.hashCode(i0Var.T);
                            androidx.compose.runtime.internal.k kVarM3 = i0Var.m();
                            q qVarD4 = androidx.compose.ui.j.d(i0Var, qVarK2);
                            i0Var.n0();
                            if (i0Var.S) {
                                i0Var.l(function2);
                            } else {
                                i0Var.w0();
                            }
                            androidx.compose.runtime.j.r(i0Var, z0VarD2, function8);
                            androidx.compose.runtime.j.r(i0Var, kVarM3, function5);
                            if (i0Var.S) {
                                w.A(iHashCode2, i0Var, iHashCode2, function4);
                            } else {
                                w.A(iHashCode2, i0Var, iHashCode2, function4);
                            }
                            androidx.compose.runtime.j.r(i0Var, qVarD4, function11);
                            androidx.compose.runtime.internal.f fVar5 = fVar;
                            fVar5.invoke(androidx.compose.foundation.layout.w.f3660a, Boolean.valueOf(z18), i0Var, Integer.valueOf(6 | ((i12 >> 18) & 896)));
                            z14 = true;
                            i0Var.s(true);
                            i0Var.s(true);
                            function6 = function1;
                            qVar2 = nVar;
                            f6 = f8;
                            f7 = f9;
                            j3 = j4;
                            z15 = z19;
                            z16 = z20;
                            fVar2 = fVar5;
                        } else {
                            i0Var.c0();
                            qVar2 = qVar;
                            z14 = z2;
                            f6 = f4;
                            f7 = f5;
                            z15 = z3;
                            function6 = function1;
                            j3 = jC;
                            z16 = z4;
                            fVar2 = fVar3;
                        }
                        y1VarW = i0Var.w();
                        if (y1VarW != null) {
                            y1VarW.f6839d = new Function2() { // from class: in.swiggy.android.dls.bottomhalfcards.g
                                @Override // kotlin.jvm.functions.Function2
                                public final Object invoke(Object obj, Object obj2) {
                                    ((Integer) obj2).getClass();
                                    h.a(qVar2, f6, j3, f7, z16, function6, z14, z15, fVar2, (m) obj, androidx.compose.runtime.j.t(i2 | 1), i3);
                                    return Unit.f87273a;
                                }
                            };
                        }
                    }
                    i19 |= 24576;
                    z4 = z;
                    i10 = i3 & 32;
                    if (i10 != 0) {
                        i19 |= 196608;
                        function1 = function0;
                    } else {
                        function1 = function0;
                        if ((i2 & 196608) == 0) {
                            if (i0Var.i(function1)) {
                                i11 = 131072;
                            } else {
                                i11 = Streams.DEFAULT_BUFFER_SIZE;
                            }
                            i19 |= i11;
                        }
                    }
                    i12 = i19 | 1572864;
                    i13 = i19;
                    i14 = i3 & 128;
                    if (i14 != 0) {
                        i12 = i13 | 14155776;
                    } else if ((i2 & 12582912) == 0) {
                        if (i0Var.h(z3)) {
                            i15 = 8388608;
                        } else {
                            i15 = 4194304;
                        }
                        i12 |= i15;
                    }
                    if ((i2 & 100663296) == 0) {
                        if (i0Var.i(fVar3)) {
                            i18 = 67108864;
                        } else {
                            i18 = 33554432;
                        }
                        i12 |= i18;
                    }
                    if ((i12 & 38347923) == 38347922) {
                        if (i20 != 0) {
                            f4 = 0.8f;
                        }
                        if (i4 != 0) {
                            jC = androidx.compose.ui.graphics.i0.c(3003121664L);
                        }
                        if (i6 != 0) {
                            f5 = 24.0f;
                        }
                        if (i8 != 0) {
                            z4 = true;
                        }
                        if (i10 != 0) {
                            function1 = null;
                        }
                        if (i14 != 0) {
                            z5 = false;
                        } else {
                            z5 = z3;
                        }
                        i0Var.j0(1849434622);
                        objU = i0Var.U();
                        w0Var = androidx.compose.runtime.l.f6605a;
                        if (objU == w0Var) {
                            objU = androidx.camera.camera2.internal.l.e(i0Var);
                        }
                        androidx.compose.foundation.interaction.l lVar4 = (androidx.compose.foundation.interaction.l) objU;
                        i0Var.s(false);
                        if (function1 != null) {
                            z6 = true;
                        } else {
                            z6 = false;
                        }
                        z2 z2Var2 = AndroidCompositionLocals_androidKt.b;
                        applicationContext = ((Context) i0Var.k(z2Var2)).getApplicationContext();
                        if (applicationContext instanceof l) {
                            lVar = (l) applicationContext;
                        } else {
                            lVar = null;
                        }
                        if (lVar != null) {
                            aVar = ((CommonAppApplication) lVar).v;
                            if (aVar == null) {
                                Intrinsics.l("remoteConfig");
                                throw null;
                            }
                            zA = ((in.swiggy.android.config.c) ((in.swiggy.android.commoninterfaces.e) aVar.get())).a("enable_dls_halfcard_compose", false);
                        } else {
                            zA = false;
                        }
                        applicationContext2 = ((Context) i0Var.k(z2Var2)).getApplicationContext();
                        if (applicationContext2 instanceof l) {
                            lVar2 = (l) applicationContext2;
                        } else {
                            lVar2 = null;
                        }
                        if (lVar2 != null) {
                            z7 = true;
                        } else {
                            z7 = false;
                        }
                        if (zA) {
                            z8 = false;
                        } else {
                            z8 = false;
                        }
                        float fJ2 = kotlin.jvm.internal.m.j(i0Var, in.swiggy.android.dls.h.half_card_max_width);
                        androidx.compose.ui.unit.d dVar2 = (androidx.compose.ui.unit.d) i0Var.k(i1.f8066h);
                        float f10 = f4;
                        v1Var = (v1) ((v2) i0Var.k(i1.u));
                        float f11 = f5;
                        if (v1Var.b == null) {
                            function7 = v1Var.f8150a;
                            if (function7 != null) {
                                k1Var = k1.f8076c;
                            } else {
                                k1Var = k1.f8076c;
                            }
                            v1Var.b = t.p(k1Var);
                            v1Var.f8150a = null;
                        }
                        h1 h1Var2 = v1Var.b;
                        h1Var2.getClass();
                        i16 = (int) (((k1) ((w2) h1Var2).getValue()).f8077a >> 32);
                        iS = dVar2.S(fJ2);
                        i0Var.j0(-1224400529);
                        boolean zE2 = i0Var.e(i16) | i0Var.e(iS);
                        if ((i12 & 29360128) == 8388608) {
                            z9 = true;
                        } else {
                            z9 = false;
                        }
                        zH = zE2 | z9 | i0Var.h(z7);
                        objU2 = i0Var.U();
                        if (zH) {
                            if (i16 <= 0) {
                                iS = 0;
                            } else if (z5) {
                                iS = kotlin.math.c.b(i16 * 0.6f);
                            } else if (z7) {
                                iS = i16;
                            } else {
                                iS = i16;
                            }
                            objU2 = Integer.valueOf(iS);
                            i0Var.t0(objU2);
                        } else {
                            if (i16 <= 0) {
                                iS = 0;
                            } else if (z5) {
                                iS = kotlin.math.c.b(i16 * 0.6f);
                            } else if (z7) {
                                iS = i16;
                            } else {
                                iS = i16;
                            }
                            objU2 = Integer.valueOf(iS);
                            i0Var.t0(objU2);
                        }
                        iIntValue = ((Number) objU2).intValue();
                        i0Var.s(false);
                        nVar = n.b;
                        if (1 <= iIntValue) {
                            qVarE = n2.e(nVar, 1.0f);
                        } else {
                            qVarE = n2.e(nVar, 1.0f);
                        }
                        i0Var.j0(1956905490);
                        fN0 = dVar2.n0(((Resources) i0Var.k(AndroidCompositionLocals_androidKt.f7933c)).getDisplayMetrics().heightPixels);
                        i0Var.s(false);
                        i0Var.j0(1849434622);
                        objU3 = i0Var.U();
                        if (objU3 == w0Var) {
                            objU3 = androidx.compose.animation.core.c.a(fN0);
                            i0Var.t0(objU3);
                        }
                        bVar = (androidx.compose.animation.core.b) objU3;
                        i0Var.s(false);
                        Unit unit2 = Unit.f87273a;
                        i0Var.j0(-1633490746);
                        zH2 = i0Var.h(z8) | i0Var.i(bVar);
                        objU4 = i0Var.U();
                        if (zH2) {
                            objU4 = new DlsHalfCard$DlsHalfCard$1$1(bVar, null, z8);
                            i0Var.t0(objU4);
                        } else {
                            objU4 = new DlsHalfCard$DlsHalfCard$1$1(bVar, null, z8);
                            i0Var.t0(objU4);
                        }
                        i0Var.s(false);
                        androidx.compose.runtime.j.g(i0Var, unit2, (Function2) objU4);
                        i0Var.j0(5004770);
                        i17 = i12 & 458752;
                        if (i17 == 131072) {
                            z10 = true;
                        } else {
                            z10 = false;
                        }
                        objU5 = i0Var.U();
                        if (z10) {
                            objU5 = new in.swiggy.android.composer.feature.voiceSearch.ui.f(5, function1);
                            i0Var.t0(objU5);
                        } else {
                            objU5 = new in.swiggy.android.composer.feature.voiceSearch.ui.f(5, function1);
                            i0Var.t0(objU5);
                        }
                        i0Var.s(false);
                        coil3.svg.internal.a.a(false, (Function0) objU5, i0Var, 0, 1);
                        k0 k0Var2 = n2.f3607c;
                        i0Var.j0(-1633490746);
                        if ((i12 & 3670016) == 1048576) {
                            z11 = true;
                        } else {
                            z11 = false;
                        }
                        if (i17 == 131072) {
                            z12 = true;
                        } else {
                            z12 = false;
                        }
                        z13 = z11 | z12;
                        objU6 = i0Var.U();
                        if (z13) {
                            objU6 = new in.swiggy.android.composer.feature.voiceSearch.ui.f(6, function1);
                            i0Var.t0(objU6);
                        } else {
                            objU6 = new in.swiggy.android.composer.feature.voiceSearch.ui.f(6, function1);
                            i0Var.t0(objU6);
                        }
                        i0Var.s(false);
                        q qVarI2 = p.i(k0Var2, lVar4, null, false, null, null, (Function0) objU6, 28);
                        u0 u0Var2 = androidx.compose.ui.graphics.i0.b;
                        q qVarD5 = p.d(qVarI2, jC, u0Var2);
                        eVar = androidx.compose.ui.b.n;
                        boolean z110 = z8;
                        long j5 = jC;
                        a0 a0VarA2 = z.a(androidx.compose.foundation.layout.k.f3588d, eVar, i0Var, 54);
                        iHashCode = Long.hashCode(i0Var.T);
                        androidx.compose.runtime.internal.k kVarM4 = i0Var.m();
                        q qVarD6 = androidx.compose.ui.j.d(i0Var, qVarD5);
                        androidx.compose.ui.node.g.N0.getClass();
                        boolean z111 = z5;
                        function2 = androidx.compose.ui.node.f.b;
                        i0Var.n0();
                        boolean z21 = z4;
                        if (i0Var.S) {
                            i0Var.l(function2);
                        } else {
                            i0Var.w0();
                        }
                        Function2 function13 = androidx.compose.ui.node.f.f7797g;
                        androidx.compose.runtime.j.r(i0Var, a0VarA2, function13);
                        function3 = androidx.compose.ui.node.f.f7796f;
                        androidx.compose.runtime.j.r(i0Var, kVarM4, function3);
                        function4 = androidx.compose.ui.node.f.f7800j;
                        if (i0Var.S) {
                            function5 = function3;
                            if (!Intrinsics.e(i0Var.U(), Integer.valueOf(iHashCode))) {
                            }
                            Function2 function14 = androidx.compose.ui.node.f.f7794d;
                            androidx.compose.runtime.j.r(i0Var, qVarD6, function14);
                            n1.a(i0Var, n2.c(n2.e(nVar, 1.0f), 1.0f - f10));
                            i0Var.j0(901425148);
                            if (z6) {
                                i0Var.j0(5004770);
                                if (i17 == 131072) {
                                    z17 = true;
                                } else {
                                    z17 = false;
                                }
                                objU9 = i0Var.U();
                                if (z17) {
                                    objU9 = new in.swiggy.android.composer.feature.voiceSearch.ui.f(7, function1);
                                    i0Var.t0(objU9);
                                } else {
                                    objU9 = new in.swiggy.android.composer.feature.voiceSearch.ui.f(7, function1);
                                    i0Var.t0(objU9);
                                }
                                Function0 function15 = (Function0) objU9;
                                i0Var.s(false);
                                b1 b1Var3 = new b1(eVar);
                                i0Var.j0(5004770);
                                zI2 = i0Var.i(bVar);
                                objU10 = i0Var.U();
                                if (zI2) {
                                    objU10 = new in.swiggy.android.compose.search.result.overlays.g(bVar, 5);
                                    i0Var.t0(objU10);
                                } else {
                                    objU10 = new in.swiggy.android.compose.search.result.overlays.g(bVar, 5);
                                    i0Var.t0(objU10);
                                }
                                i0Var.s(false);
                                f0.h(function15, p.d(n2.o(androidx.compose.foundation.layout.k.o(n1.f(b1Var3, (Function1) objU10), in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, kotlin.jvm.internal.m.j(i0Var, in.swiggy.android.dls.h.spacing_medium), 7), 44.0f), androidx.compose.ui.graphics.a0.f7014j, androidx.compose.foundation.shape.g.f4514a), false, b.f43994a, i0Var, 24576, 12);
                            }
                            i0Var.s(false);
                            i0Var.j0(5004770);
                            zI = i0Var.i(bVar);
                            objU7 = i0Var.U();
                            if (zI) {
                                objU7 = new in.swiggy.android.compose.search.result.overlays.g(bVar, 6);
                                i0Var.t0(objU7);
                            } else {
                                objU7 = new in.swiggy.android.compose.search.result.overlays.g(bVar, 6);
                                i0Var.t0(objU7);
                            }
                            i0Var.s(false);
                            q qVarThen3 = n1.f(nVar, (Function1) objU7).then(qVarE);
                            i0Var.j0(1849434622);
                            objU8 = i0Var.U();
                            if (objU8 == w0Var) {
                                objU8 = new in.swiggy.android.discovery.utils.cache.c(21);
                                i0Var.t0(objU8);
                            }
                            i0Var.s(false);
                            q qVarK3 = androidx.compose.foundation.layout.z2.k(androidx.compose.foundation.layout.k.o(p.d(androidx.compose.ui.draw.n.a(p.i(qVarThen3, lVar4, null, false, null, null, (Function0) objU8, 28), androidx.compose.foundation.shape.g.d(24.0f, 24.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 12)), androidx.compose.ui.graphics.a0.f7009e, u0Var2), in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, f11, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 13));
                            z0 z0VarD3 = r.d(androidx.compose.ui.b.f6879a, false);
                            iHashCode2 = Long.hashCode(i0Var.T);
                            androidx.compose.runtime.internal.k kVarM5 = i0Var.m();
                            q qVarD7 = androidx.compose.ui.j.d(i0Var, qVarK3);
                            i0Var.n0();
                            if (i0Var.S) {
                                i0Var.l(function2);
                            } else {
                                i0Var.w0();
                            }
                            androidx.compose.runtime.j.r(i0Var, z0VarD3, function13);
                            androidx.compose.runtime.j.r(i0Var, kVarM5, function5);
                            if (i0Var.S) {
                                w.A(iHashCode2, i0Var, iHashCode2, function4);
                            } else {
                                w.A(iHashCode2, i0Var, iHashCode2, function4);
                            }
                            androidx.compose.runtime.j.r(i0Var, qVarD7, function14);
                            androidx.compose.runtime.internal.f fVar6 = fVar;
                            fVar6.invoke(androidx.compose.foundation.layout.w.f3660a, Boolean.valueOf(z110), i0Var, Integer.valueOf(6 | ((i12 >> 18) & 896)));
                            z14 = true;
                            i0Var.s(true);
                            i0Var.s(true);
                            function6 = function1;
                            qVar2 = nVar;
                            f6 = f10;
                            f7 = f11;
                            j3 = j5;
                            z15 = z111;
                            z16 = z21;
                            fVar2 = fVar6;
                        } else {
                            function5 = function3;
                        }
                        w.A(iHashCode, i0Var, iHashCode, function4);
                        Function2 function16 = androidx.compose.ui.node.f.f7794d;
                        androidx.compose.runtime.j.r(i0Var, qVarD6, function16);
                        n1.a(i0Var, n2.c(n2.e(nVar, 1.0f), 1.0f - f10));
                        i0Var.j0(901425148);
                        if (z6) {
                            i0Var.j0(5004770);
                            if (i17 == 131072) {
                                z17 = true;
                            } else {
                                z17 = false;
                            }
                            objU9 = i0Var.U();
                            if (z17) {
                                objU9 = new in.swiggy.android.composer.feature.voiceSearch.ui.f(7, function1);
                                i0Var.t0(objU9);
                            } else {
                                objU9 = new in.swiggy.android.composer.feature.voiceSearch.ui.f(7, function1);
                                i0Var.t0(objU9);
                            }
                            Function0 function17 = (Function0) objU9;
                            i0Var.s(false);
                            b1 b1Var4 = new b1(eVar);
                            i0Var.j0(5004770);
                            zI2 = i0Var.i(bVar);
                            objU10 = i0Var.U();
                            if (zI2) {
                                objU10 = new in.swiggy.android.compose.search.result.overlays.g(bVar, 5);
                                i0Var.t0(objU10);
                            } else {
                                objU10 = new in.swiggy.android.compose.search.result.overlays.g(bVar, 5);
                                i0Var.t0(objU10);
                            }
                            i0Var.s(false);
                            f0.h(function17, p.d(n2.o(androidx.compose.foundation.layout.k.o(n1.f(b1Var4, (Function1) objU10), in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, kotlin.jvm.internal.m.j(i0Var, in.swiggy.android.dls.h.spacing_medium), 7), 44.0f), androidx.compose.ui.graphics.a0.f7014j, androidx.compose.foundation.shape.g.f4514a), false, b.f43994a, i0Var, 24576, 12);
                        }
                        i0Var.s(false);
                        i0Var.j0(5004770);
                        zI = i0Var.i(bVar);
                        objU7 = i0Var.U();
                        if (zI) {
                            objU7 = new in.swiggy.android.compose.search.result.overlays.g(bVar, 6);
                            i0Var.t0(objU7);
                        } else {
                            objU7 = new in.swiggy.android.compose.search.result.overlays.g(bVar, 6);
                            i0Var.t0(objU7);
                        }
                        i0Var.s(false);
                        q qVarThen4 = n1.f(nVar, (Function1) objU7).then(qVarE);
                        i0Var.j0(1849434622);
                        objU8 = i0Var.U();
                        if (objU8 == w0Var) {
                            objU8 = new in.swiggy.android.discovery.utils.cache.c(21);
                            i0Var.t0(objU8);
                        }
                        i0Var.s(false);
                        q qVarK4 = androidx.compose.foundation.layout.z2.k(androidx.compose.foundation.layout.k.o(p.d(androidx.compose.ui.draw.n.a(p.i(qVarThen4, lVar4, null, false, null, null, (Function0) objU8, 28), androidx.compose.foundation.shape.g.d(24.0f, 24.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 12)), androidx.compose.ui.graphics.a0.f7009e, u0Var2), in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, f11, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 13));
                        z0 z0VarD4 = r.d(androidx.compose.ui.b.f6879a, false);
                        iHashCode2 = Long.hashCode(i0Var.T);
                        androidx.compose.runtime.internal.k kVarM6 = i0Var.m();
                        q qVarD8 = androidx.compose.ui.j.d(i0Var, qVarK4);
                        i0Var.n0();
                        if (i0Var.S) {
                            i0Var.l(function2);
                        } else {
                            i0Var.w0();
                        }
                        androidx.compose.runtime.j.r(i0Var, z0VarD4, function13);
                        androidx.compose.runtime.j.r(i0Var, kVarM6, function5);
                        if (i0Var.S) {
                            w.A(iHashCode2, i0Var, iHashCode2, function4);
                        } else {
                            w.A(iHashCode2, i0Var, iHashCode2, function4);
                        }
                        androidx.compose.runtime.j.r(i0Var, qVarD8, function16);
                        androidx.compose.runtime.internal.f fVar7 = fVar;
                        fVar7.invoke(androidx.compose.foundation.layout.w.f3660a, Boolean.valueOf(z110), i0Var, Integer.valueOf(6 | ((i12 >> 18) & 896)));
                        z14 = true;
                        i0Var.s(true);
                        i0Var.s(true);
                        function6 = function1;
                        qVar2 = nVar;
                        f6 = f10;
                        f7 = f11;
                        j3 = j5;
                        z15 = z111;
                        z16 = z21;
                        fVar2 = fVar7;
                    } else {
                        if (i20 != 0) {
                            f4 = 0.8f;
                        }
                        if (i4 != 0) {
                            jC = androidx.compose.ui.graphics.i0.c(3003121664L);
                        }
                        if (i6 != 0) {
                            f5 = 24.0f;
                        }
                        if (i8 != 0) {
                            z4 = true;
                        }
                        if (i10 != 0) {
                            function1 = null;
                        }
                        if (i14 != 0) {
                            z5 = false;
                        } else {
                            z5 = z3;
                        }
                        i0Var.j0(1849434622);
                        objU = i0Var.U();
                        w0Var = androidx.compose.runtime.l.f6605a;
                        if (objU == w0Var) {
                            objU = androidx.camera.camera2.internal.l.e(i0Var);
                        }
                        androidx.compose.foundation.interaction.l lVar5 = (androidx.compose.foundation.interaction.l) objU;
                        i0Var.s(false);
                        if (function1 != null) {
                            z6 = true;
                        } else {
                            z6 = false;
                        }
                        z2 z2Var3 = AndroidCompositionLocals_androidKt.b;
                        applicationContext = ((Context) i0Var.k(z2Var3)).getApplicationContext();
                        if (applicationContext instanceof l) {
                            lVar = (l) applicationContext;
                        } else {
                            lVar = null;
                        }
                        if (lVar != null) {
                            aVar = ((CommonAppApplication) lVar).v;
                            if (aVar == null) {
                                Intrinsics.l("remoteConfig");
                                throw null;
                            }
                            zA = ((in.swiggy.android.config.c) ((in.swiggy.android.commoninterfaces.e) aVar.get())).a("enable_dls_halfcard_compose", false);
                        } else {
                            zA = false;
                        }
                        applicationContext2 = ((Context) i0Var.k(z2Var3)).getApplicationContext();
                        if (applicationContext2 instanceof l) {
                            lVar2 = (l) applicationContext2;
                        } else {
                            lVar2 = null;
                        }
                        if (lVar2 != null) {
                            z7 = true;
                        } else {
                            z7 = false;
                        }
                        if (zA) {
                            z8 = false;
                        } else {
                            z8 = false;
                        }
                        float fJ3 = kotlin.jvm.internal.m.j(i0Var, in.swiggy.android.dls.h.half_card_max_width);
                        androidx.compose.ui.unit.d dVar3 = (androidx.compose.ui.unit.d) i0Var.k(i1.f8066h);
                        float f12 = f4;
                        v1Var = (v1) ((v2) i0Var.k(i1.u));
                        float f13 = f5;
                        if (v1Var.b == null) {
                            function7 = v1Var.f8150a;
                            if (function7 != null) {
                                k1Var = k1.f8076c;
                            } else {
                                k1Var = k1.f8076c;
                            }
                            v1Var.b = t.p(k1Var);
                            v1Var.f8150a = null;
                        }
                        h1 h1Var3 = v1Var.b;
                        h1Var3.getClass();
                        i16 = (int) (((k1) ((w2) h1Var3).getValue()).f8077a >> 32);
                        iS = dVar3.S(fJ3);
                        i0Var.j0(-1224400529);
                        boolean zE3 = i0Var.e(i16) | i0Var.e(iS);
                        if ((i12 & 29360128) == 8388608) {
                            z9 = true;
                        } else {
                            z9 = false;
                        }
                        zH = zE3 | z9 | i0Var.h(z7);
                        objU2 = i0Var.U();
                        if (zH) {
                            if (i16 <= 0) {
                                iS = 0;
                            } else if (z5) {
                                iS = kotlin.math.c.b(i16 * 0.6f);
                            } else if (z7) {
                                iS = i16;
                            } else {
                                iS = i16;
                            }
                            objU2 = Integer.valueOf(iS);
                            i0Var.t0(objU2);
                        } else {
                            if (i16 <= 0) {
                                iS = 0;
                            } else if (z5) {
                                iS = kotlin.math.c.b(i16 * 0.6f);
                            } else if (z7) {
                                iS = i16;
                            } else {
                                iS = i16;
                            }
                            objU2 = Integer.valueOf(iS);
                            i0Var.t0(objU2);
                        }
                        iIntValue = ((Number) objU2).intValue();
                        i0Var.s(false);
                        nVar = n.b;
                        if (1 <= iIntValue) {
                            qVarE = n2.e(nVar, 1.0f);
                        } else {
                            qVarE = n2.e(nVar, 1.0f);
                        }
                        i0Var.j0(1956905490);
                        fN0 = dVar3.n0(((Resources) i0Var.k(AndroidCompositionLocals_androidKt.f7933c)).getDisplayMetrics().heightPixels);
                        i0Var.s(false);
                        i0Var.j0(1849434622);
                        objU3 = i0Var.U();
                        if (objU3 == w0Var) {
                            objU3 = androidx.compose.animation.core.c.a(fN0);
                            i0Var.t0(objU3);
                        }
                        bVar = (androidx.compose.animation.core.b) objU3;
                        i0Var.s(false);
                        Unit unit3 = Unit.f87273a;
                        i0Var.j0(-1633490746);
                        zH2 = i0Var.h(z8) | i0Var.i(bVar);
                        objU4 = i0Var.U();
                        if (zH2) {
                            objU4 = new DlsHalfCard$DlsHalfCard$1$1(bVar, null, z8);
                            i0Var.t0(objU4);
                        } else {
                            objU4 = new DlsHalfCard$DlsHalfCard$1$1(bVar, null, z8);
                            i0Var.t0(objU4);
                        }
                        i0Var.s(false);
                        androidx.compose.runtime.j.g(i0Var, unit3, (Function2) objU4);
                        i0Var.j0(5004770);
                        i17 = i12 & 458752;
                        if (i17 == 131072) {
                            z10 = true;
                        } else {
                            z10 = false;
                        }
                        objU5 = i0Var.U();
                        if (z10) {
                            objU5 = new in.swiggy.android.composer.feature.voiceSearch.ui.f(5, function1);
                            i0Var.t0(objU5);
                        } else {
                            objU5 = new in.swiggy.android.composer.feature.voiceSearch.ui.f(5, function1);
                            i0Var.t0(objU5);
                        }
                        i0Var.s(false);
                        coil3.svg.internal.a.a(false, (Function0) objU5, i0Var, 0, 1);
                        k0 k0Var3 = n2.f3607c;
                        i0Var.j0(-1633490746);
                        if ((i12 & 3670016) == 1048576) {
                            z11 = true;
                        } else {
                            z11 = false;
                        }
                        if (i17 == 131072) {
                            z12 = true;
                        } else {
                            z12 = false;
                        }
                        z13 = z11 | z12;
                        objU6 = i0Var.U();
                        if (z13) {
                            objU6 = new in.swiggy.android.composer.feature.voiceSearch.ui.f(6, function1);
                            i0Var.t0(objU6);
                        } else {
                            objU6 = new in.swiggy.android.composer.feature.voiceSearch.ui.f(6, function1);
                            i0Var.t0(objU6);
                        }
                        i0Var.s(false);
                        q qVarI3 = p.i(k0Var3, lVar5, null, false, null, null, (Function0) objU6, 28);
                        u0 u0Var3 = androidx.compose.ui.graphics.i0.b;
                        q qVarD9 = p.d(qVarI3, jC, u0Var3);
                        eVar = androidx.compose.ui.b.n;
                        boolean z112 = z8;
                        long j6 = jC;
                        a0 a0VarA3 = z.a(androidx.compose.foundation.layout.k.f3588d, eVar, i0Var, 54);
                        iHashCode = Long.hashCode(i0Var.T);
                        androidx.compose.runtime.internal.k kVarM7 = i0Var.m();
                        q qVarD10 = androidx.compose.ui.j.d(i0Var, qVarD9);
                        androidx.compose.ui.node.g.N0.getClass();
                        boolean z113 = z5;
                        function2 = androidx.compose.ui.node.f.b;
                        i0Var.n0();
                        boolean z22 = z4;
                        if (i0Var.S) {
                            i0Var.l(function2);
                        } else {
                            i0Var.w0();
                        }
                        Function2 function18 = androidx.compose.ui.node.f.f7797g;
                        androidx.compose.runtime.j.r(i0Var, a0VarA3, function18);
                        function3 = androidx.compose.ui.node.f.f7796f;
                        androidx.compose.runtime.j.r(i0Var, kVarM7, function3);
                        function4 = androidx.compose.ui.node.f.f7800j;
                        if (i0Var.S) {
                            function5 = function3;
                            if (!Intrinsics.e(i0Var.U(), Integer.valueOf(iHashCode))) {
                            }
                            Function2 function19 = androidx.compose.ui.node.f.f7794d;
                            androidx.compose.runtime.j.r(i0Var, qVarD10, function19);
                            n1.a(i0Var, n2.c(n2.e(nVar, 1.0f), 1.0f - f12));
                            i0Var.j0(901425148);
                            if (z6) {
                                i0Var.j0(5004770);
                                if (i17 == 131072) {
                                    z17 = true;
                                } else {
                                    z17 = false;
                                }
                                objU9 = i0Var.U();
                                if (z17) {
                                    objU9 = new in.swiggy.android.composer.feature.voiceSearch.ui.f(7, function1);
                                    i0Var.t0(objU9);
                                } else {
                                    objU9 = new in.swiggy.android.composer.feature.voiceSearch.ui.f(7, function1);
                                    i0Var.t0(objU9);
                                }
                                Function0 function110 = (Function0) objU9;
                                i0Var.s(false);
                                b1 b1Var5 = new b1(eVar);
                                i0Var.j0(5004770);
                                zI2 = i0Var.i(bVar);
                                objU10 = i0Var.U();
                                if (zI2) {
                                    objU10 = new in.swiggy.android.compose.search.result.overlays.g(bVar, 5);
                                    i0Var.t0(objU10);
                                } else {
                                    objU10 = new in.swiggy.android.compose.search.result.overlays.g(bVar, 5);
                                    i0Var.t0(objU10);
                                }
                                i0Var.s(false);
                                f0.h(function110, p.d(n2.o(androidx.compose.foundation.layout.k.o(n1.f(b1Var5, (Function1) objU10), in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, kotlin.jvm.internal.m.j(i0Var, in.swiggy.android.dls.h.spacing_medium), 7), 44.0f), androidx.compose.ui.graphics.a0.f7014j, androidx.compose.foundation.shape.g.f4514a), false, b.f43994a, i0Var, 24576, 12);
                            }
                            i0Var.s(false);
                            i0Var.j0(5004770);
                            zI = i0Var.i(bVar);
                            objU7 = i0Var.U();
                            if (zI) {
                                objU7 = new in.swiggy.android.compose.search.result.overlays.g(bVar, 6);
                                i0Var.t0(objU7);
                            } else {
                                objU7 = new in.swiggy.android.compose.search.result.overlays.g(bVar, 6);
                                i0Var.t0(objU7);
                            }
                            i0Var.s(false);
                            q qVarThen5 = n1.f(nVar, (Function1) objU7).then(qVarE);
                            i0Var.j0(1849434622);
                            objU8 = i0Var.U();
                            if (objU8 == w0Var) {
                                objU8 = new in.swiggy.android.discovery.utils.cache.c(21);
                                i0Var.t0(objU8);
                            }
                            i0Var.s(false);
                            q qVarK5 = androidx.compose.foundation.layout.z2.k(androidx.compose.foundation.layout.k.o(p.d(androidx.compose.ui.draw.n.a(p.i(qVarThen5, lVar5, null, false, null, null, (Function0) objU8, 28), androidx.compose.foundation.shape.g.d(24.0f, 24.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 12)), androidx.compose.ui.graphics.a0.f7009e, u0Var3), in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, f13, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 13));
                            z0 z0VarD5 = r.d(androidx.compose.ui.b.f6879a, false);
                            iHashCode2 = Long.hashCode(i0Var.T);
                            androidx.compose.runtime.internal.k kVarM8 = i0Var.m();
                            q qVarD11 = androidx.compose.ui.j.d(i0Var, qVarK5);
                            i0Var.n0();
                            if (i0Var.S) {
                                i0Var.l(function2);
                            } else {
                                i0Var.w0();
                            }
                            androidx.compose.runtime.j.r(i0Var, z0VarD5, function18);
                            androidx.compose.runtime.j.r(i0Var, kVarM8, function5);
                            if (i0Var.S) {
                                w.A(iHashCode2, i0Var, iHashCode2, function4);
                            } else {
                                w.A(iHashCode2, i0Var, iHashCode2, function4);
                            }
                            androidx.compose.runtime.j.r(i0Var, qVarD11, function19);
                            androidx.compose.runtime.internal.f fVar8 = fVar;
                            fVar8.invoke(androidx.compose.foundation.layout.w.f3660a, Boolean.valueOf(z112), i0Var, Integer.valueOf(6 | ((i12 >> 18) & 896)));
                            z14 = true;
                            i0Var.s(true);
                            i0Var.s(true);
                            function6 = function1;
                            qVar2 = nVar;
                            f6 = f12;
                            f7 = f13;
                            j3 = j6;
                            z15 = z113;
                            z16 = z22;
                            fVar2 = fVar8;
                        } else {
                            function5 = function3;
                        }
                        w.A(iHashCode, i0Var, iHashCode, function4);
                        Function2 function111 = androidx.compose.ui.node.f.f7794d;
                        androidx.compose.runtime.j.r(i0Var, qVarD10, function111);
                        n1.a(i0Var, n2.c(n2.e(nVar, 1.0f), 1.0f - f12));
                        i0Var.j0(901425148);
                        if (z6) {
                            i0Var.j0(5004770);
                            if (i17 == 131072) {
                                z17 = true;
                            } else {
                                z17 = false;
                            }
                            objU9 = i0Var.U();
                            if (z17) {
                                objU9 = new in.swiggy.android.composer.feature.voiceSearch.ui.f(7, function1);
                                i0Var.t0(objU9);
                            } else {
                                objU9 = new in.swiggy.android.composer.feature.voiceSearch.ui.f(7, function1);
                                i0Var.t0(objU9);
                            }
                            Function0 function112 = (Function0) objU9;
                            i0Var.s(false);
                            b1 b1Var6 = new b1(eVar);
                            i0Var.j0(5004770);
                            zI2 = i0Var.i(bVar);
                            objU10 = i0Var.U();
                            if (zI2) {
                                objU10 = new in.swiggy.android.compose.search.result.overlays.g(bVar, 5);
                                i0Var.t0(objU10);
                            } else {
                                objU10 = new in.swiggy.android.compose.search.result.overlays.g(bVar, 5);
                                i0Var.t0(objU10);
                            }
                            i0Var.s(false);
                            f0.h(function112, p.d(n2.o(androidx.compose.foundation.layout.k.o(n1.f(b1Var6, (Function1) objU10), in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, kotlin.jvm.internal.m.j(i0Var, in.swiggy.android.dls.h.spacing_medium), 7), 44.0f), androidx.compose.ui.graphics.a0.f7014j, androidx.compose.foundation.shape.g.f4514a), false, b.f43994a, i0Var, 24576, 12);
                        }
                        i0Var.s(false);
                        i0Var.j0(5004770);
                        zI = i0Var.i(bVar);
                        objU7 = i0Var.U();
                        if (zI) {
                            objU7 = new in.swiggy.android.compose.search.result.overlays.g(bVar, 6);
                            i0Var.t0(objU7);
                        } else {
                            objU7 = new in.swiggy.android.compose.search.result.overlays.g(bVar, 6);
                            i0Var.t0(objU7);
                        }
                        i0Var.s(false);
                        q qVarThen6 = n1.f(nVar, (Function1) objU7).then(qVarE);
                        i0Var.j0(1849434622);
                        objU8 = i0Var.U();
                        if (objU8 == w0Var) {
                            objU8 = new in.swiggy.android.discovery.utils.cache.c(21);
                            i0Var.t0(objU8);
                        }
                        i0Var.s(false);
                        q qVarK6 = androidx.compose.foundation.layout.z2.k(androidx.compose.foundation.layout.k.o(p.d(androidx.compose.ui.draw.n.a(p.i(qVarThen6, lVar5, null, false, null, null, (Function0) objU8, 28), androidx.compose.foundation.shape.g.d(24.0f, 24.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 12)), androidx.compose.ui.graphics.a0.f7009e, u0Var3), in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, f13, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 13));
                        z0 z0VarD6 = r.d(androidx.compose.ui.b.f6879a, false);
                        iHashCode2 = Long.hashCode(i0Var.T);
                        androidx.compose.runtime.internal.k kVarM9 = i0Var.m();
                        q qVarD12 = androidx.compose.ui.j.d(i0Var, qVarK6);
                        i0Var.n0();
                        if (i0Var.S) {
                            i0Var.l(function2);
                        } else {
                            i0Var.w0();
                        }
                        androidx.compose.runtime.j.r(i0Var, z0VarD6, function18);
                        androidx.compose.runtime.j.r(i0Var, kVarM9, function5);
                        if (i0Var.S) {
                            w.A(iHashCode2, i0Var, iHashCode2, function4);
                        } else {
                            w.A(iHashCode2, i0Var, iHashCode2, function4);
                        }
                        androidx.compose.runtime.j.r(i0Var, qVarD12, function111);
                        androidx.compose.runtime.internal.f fVar9 = fVar;
                        fVar9.invoke(androidx.compose.foundation.layout.w.f3660a, Boolean.valueOf(z112), i0Var, Integer.valueOf(6 | ((i12 >> 18) & 896)));
                        z14 = true;
                        i0Var.s(true);
                        i0Var.s(true);
                        function6 = function1;
                        qVar2 = nVar;
                        f6 = f12;
                        f7 = f13;
                        j3 = j6;
                        z15 = z113;
                        z16 = z22;
                        fVar2 = fVar9;
                    }
                    y1VarW = i0Var.w();
                    if (y1VarW != null) {
                        y1VarW.f6839d = new Function2() { // from class: in.swiggy.android.dls.bottomhalfcards.g
                            @Override // kotlin.jvm.functions.Function2
                            public final Object invoke(Object obj, Object obj2) {
                                ((Integer) obj2).getClass();
                                h.a(qVar2, f6, j3, f7, z16, function6, z14, z15, fVar2, (m) obj, androidx.compose.runtime.j.t(i2 | 1), i3);
                                return Unit.f87273a;
                            }
                        };
                    }
                }
                i19 |= 3072;
                f5 = f3;
                i8 = i3 & 16;
                if (i8 != 0) {
                    if ((i2 & 24576) == 0) {
                        z4 = z;
                        if (i0Var.h(z4)) {
                            i9 = 16384;
                        } else {
                            i9 = 8192;
                        }
                        i19 |= i9;
                    }
                    i10 = i3 & 32;
                    if (i10 != 0) {
                        i19 |= 196608;
                        function1 = function0;
                    } else {
                        function1 = function0;
                        if ((i2 & 196608) == 0) {
                            if (i0Var.i(function1)) {
                                i11 = 131072;
                            } else {
                                i11 = Streams.DEFAULT_BUFFER_SIZE;
                            }
                            i19 |= i11;
                        }
                    }
                    i12 = i19 | 1572864;
                    i13 = i19;
                    i14 = i3 & 128;
                    if (i14 != 0) {
                        i12 = i13 | 14155776;
                    } else if ((i2 & 12582912) == 0) {
                        if (i0Var.h(z3)) {
                            i15 = 8388608;
                        } else {
                            i15 = 4194304;
                        }
                        i12 |= i15;
                    }
                    if ((i2 & 100663296) == 0) {
                        if (i0Var.i(fVar3)) {
                            i18 = 67108864;
                        } else {
                            i18 = 33554432;
                        }
                        i12 |= i18;
                    }
                    if ((i12 & 38347923) == 38347922) {
                        if (i20 != 0) {
                            f4 = 0.8f;
                        }
                        if (i4 != 0) {
                            jC = androidx.compose.ui.graphics.i0.c(3003121664L);
                        }
                        if (i6 != 0) {
                            f5 = 24.0f;
                        }
                        if (i8 != 0) {
                            z4 = true;
                        }
                        if (i10 != 0) {
                            function1 = null;
                        }
                        if (i14 != 0) {
                            z5 = false;
                        } else {
                            z5 = z3;
                        }
                        i0Var.j0(1849434622);
                        objU = i0Var.U();
                        w0Var = androidx.compose.runtime.l.f6605a;
                        if (objU == w0Var) {
                            objU = androidx.camera.camera2.internal.l.e(i0Var);
                        }
                        androidx.compose.foundation.interaction.l lVar6 = (androidx.compose.foundation.interaction.l) objU;
                        i0Var.s(false);
                        if (function1 != null) {
                            z6 = true;
                        } else {
                            z6 = false;
                        }
                        z2 z2Var4 = AndroidCompositionLocals_androidKt.b;
                        applicationContext = ((Context) i0Var.k(z2Var4)).getApplicationContext();
                        if (applicationContext instanceof l) {
                            lVar = (l) applicationContext;
                        } else {
                            lVar = null;
                        }
                        if (lVar != null) {
                            aVar = ((CommonAppApplication) lVar).v;
                            if (aVar == null) {
                                Intrinsics.l("remoteConfig");
                                throw null;
                            }
                            zA = ((in.swiggy.android.config.c) ((in.swiggy.android.commoninterfaces.e) aVar.get())).a("enable_dls_halfcard_compose", false);
                        } else {
                            zA = false;
                        }
                        applicationContext2 = ((Context) i0Var.k(z2Var4)).getApplicationContext();
                        if (applicationContext2 instanceof l) {
                            lVar2 = (l) applicationContext2;
                        } else {
                            lVar2 = null;
                        }
                        if (lVar2 != null) {
                            z7 = true;
                        } else {
                            z7 = false;
                        }
                        if (zA) {
                            z8 = false;
                        } else {
                            z8 = false;
                        }
                        float fJ4 = kotlin.jvm.internal.m.j(i0Var, in.swiggy.android.dls.h.half_card_max_width);
                        androidx.compose.ui.unit.d dVar4 = (androidx.compose.ui.unit.d) i0Var.k(i1.f8066h);
                        float f14 = f4;
                        v1Var = (v1) ((v2) i0Var.k(i1.u));
                        float f15 = f5;
                        if (v1Var.b == null) {
                            function7 = v1Var.f8150a;
                            if (function7 != null) {
                                k1Var = k1.f8076c;
                            } else {
                                k1Var = k1.f8076c;
                            }
                            v1Var.b = t.p(k1Var);
                            v1Var.f8150a = null;
                        }
                        h1 h1Var4 = v1Var.b;
                        h1Var4.getClass();
                        i16 = (int) (((k1) ((w2) h1Var4).getValue()).f8077a >> 32);
                        iS = dVar4.S(fJ4);
                        i0Var.j0(-1224400529);
                        boolean zE4 = i0Var.e(i16) | i0Var.e(iS);
                        if ((i12 & 29360128) == 8388608) {
                            z9 = true;
                        } else {
                            z9 = false;
                        }
                        zH = zE4 | z9 | i0Var.h(z7);
                        objU2 = i0Var.U();
                        if (zH) {
                            if (i16 <= 0) {
                                iS = 0;
                            } else if (z5) {
                                iS = kotlin.math.c.b(i16 * 0.6f);
                            } else if (z7) {
                                iS = i16;
                            } else {
                                iS = i16;
                            }
                            objU2 = Integer.valueOf(iS);
                            i0Var.t0(objU2);
                        } else {
                            if (i16 <= 0) {
                                iS = 0;
                            } else if (z5) {
                                iS = kotlin.math.c.b(i16 * 0.6f);
                            } else if (z7) {
                                iS = i16;
                            } else {
                                iS = i16;
                            }
                            objU2 = Integer.valueOf(iS);
                            i0Var.t0(objU2);
                        }
                        iIntValue = ((Number) objU2).intValue();
                        i0Var.s(false);
                        nVar = n.b;
                        if (1 <= iIntValue) {
                            qVarE = n2.e(nVar, 1.0f);
                        } else {
                            qVarE = n2.e(nVar, 1.0f);
                        }
                        i0Var.j0(1956905490);
                        fN0 = dVar4.n0(((Resources) i0Var.k(AndroidCompositionLocals_androidKt.f7933c)).getDisplayMetrics().heightPixels);
                        i0Var.s(false);
                        i0Var.j0(1849434622);
                        objU3 = i0Var.U();
                        if (objU3 == w0Var) {
                            objU3 = androidx.compose.animation.core.c.a(fN0);
                            i0Var.t0(objU3);
                        }
                        bVar = (androidx.compose.animation.core.b) objU3;
                        i0Var.s(false);
                        Unit unit4 = Unit.f87273a;
                        i0Var.j0(-1633490746);
                        zH2 = i0Var.h(z8) | i0Var.i(bVar);
                        objU4 = i0Var.U();
                        if (zH2) {
                            objU4 = new DlsHalfCard$DlsHalfCard$1$1(bVar, null, z8);
                            i0Var.t0(objU4);
                        } else {
                            objU4 = new DlsHalfCard$DlsHalfCard$1$1(bVar, null, z8);
                            i0Var.t0(objU4);
                        }
                        i0Var.s(false);
                        androidx.compose.runtime.j.g(i0Var, unit4, (Function2) objU4);
                        i0Var.j0(5004770);
                        i17 = i12 & 458752;
                        if (i17 == 131072) {
                            z10 = true;
                        } else {
                            z10 = false;
                        }
                        objU5 = i0Var.U();
                        if (z10) {
                            objU5 = new in.swiggy.android.composer.feature.voiceSearch.ui.f(5, function1);
                            i0Var.t0(objU5);
                        } else {
                            objU5 = new in.swiggy.android.composer.feature.voiceSearch.ui.f(5, function1);
                            i0Var.t0(objU5);
                        }
                        i0Var.s(false);
                        coil3.svg.internal.a.a(false, (Function0) objU5, i0Var, 0, 1);
                        k0 k0Var4 = n2.f3607c;
                        i0Var.j0(-1633490746);
                        if ((i12 & 3670016) == 1048576) {
                            z11 = true;
                        } else {
                            z11 = false;
                        }
                        if (i17 == 131072) {
                            z12 = true;
                        } else {
                            z12 = false;
                        }
                        z13 = z11 | z12;
                        objU6 = i0Var.U();
                        if (z13) {
                            objU6 = new in.swiggy.android.composer.feature.voiceSearch.ui.f(6, function1);
                            i0Var.t0(objU6);
                        } else {
                            objU6 = new in.swiggy.android.composer.feature.voiceSearch.ui.f(6, function1);
                            i0Var.t0(objU6);
                        }
                        i0Var.s(false);
                        q qVarI4 = p.i(k0Var4, lVar6, null, false, null, null, (Function0) objU6, 28);
                        u0 u0Var4 = androidx.compose.ui.graphics.i0.b;
                        q qVarD13 = p.d(qVarI4, jC, u0Var4);
                        eVar = androidx.compose.ui.b.n;
                        boolean z114 = z8;
                        long j7 = jC;
                        a0 a0VarA4 = z.a(androidx.compose.foundation.layout.k.f3588d, eVar, i0Var, 54);
                        iHashCode = Long.hashCode(i0Var.T);
                        androidx.compose.runtime.internal.k kVarM10 = i0Var.m();
                        q qVarD14 = androidx.compose.ui.j.d(i0Var, qVarD13);
                        androidx.compose.ui.node.g.N0.getClass();
                        boolean z115 = z5;
                        function2 = androidx.compose.ui.node.f.b;
                        i0Var.n0();
                        boolean z23 = z4;
                        if (i0Var.S) {
                            i0Var.l(function2);
                        } else {
                            i0Var.w0();
                        }
                        Function2 function113 = androidx.compose.ui.node.f.f7797g;
                        androidx.compose.runtime.j.r(i0Var, a0VarA4, function113);
                        function3 = androidx.compose.ui.node.f.f7796f;
                        androidx.compose.runtime.j.r(i0Var, kVarM10, function3);
                        function4 = androidx.compose.ui.node.f.f7800j;
                        if (i0Var.S) {
                            function5 = function3;
                            if (!Intrinsics.e(i0Var.U(), Integer.valueOf(iHashCode))) {
                            }
                            Function2 function114 = androidx.compose.ui.node.f.f7794d;
                            androidx.compose.runtime.j.r(i0Var, qVarD14, function114);
                            n1.a(i0Var, n2.c(n2.e(nVar, 1.0f), 1.0f - f14));
                            i0Var.j0(901425148);
                            if (z6) {
                                i0Var.j0(5004770);
                                if (i17 == 131072) {
                                    z17 = true;
                                } else {
                                    z17 = false;
                                }
                                objU9 = i0Var.U();
                                if (z17) {
                                    objU9 = new in.swiggy.android.composer.feature.voiceSearch.ui.f(7, function1);
                                    i0Var.t0(objU9);
                                } else {
                                    objU9 = new in.swiggy.android.composer.feature.voiceSearch.ui.f(7, function1);
                                    i0Var.t0(objU9);
                                }
                                Function0 function115 = (Function0) objU9;
                                i0Var.s(false);
                                b1 b1Var7 = new b1(eVar);
                                i0Var.j0(5004770);
                                zI2 = i0Var.i(bVar);
                                objU10 = i0Var.U();
                                if (zI2) {
                                    objU10 = new in.swiggy.android.compose.search.result.overlays.g(bVar, 5);
                                    i0Var.t0(objU10);
                                } else {
                                    objU10 = new in.swiggy.android.compose.search.result.overlays.g(bVar, 5);
                                    i0Var.t0(objU10);
                                }
                                i0Var.s(false);
                                f0.h(function115, p.d(n2.o(androidx.compose.foundation.layout.k.o(n1.f(b1Var7, (Function1) objU10), in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, kotlin.jvm.internal.m.j(i0Var, in.swiggy.android.dls.h.spacing_medium), 7), 44.0f), androidx.compose.ui.graphics.a0.f7014j, androidx.compose.foundation.shape.g.f4514a), false, b.f43994a, i0Var, 24576, 12);
                            }
                            i0Var.s(false);
                            i0Var.j0(5004770);
                            zI = i0Var.i(bVar);
                            objU7 = i0Var.U();
                            if (zI) {
                                objU7 = new in.swiggy.android.compose.search.result.overlays.g(bVar, 6);
                                i0Var.t0(objU7);
                            } else {
                                objU7 = new in.swiggy.android.compose.search.result.overlays.g(bVar, 6);
                                i0Var.t0(objU7);
                            }
                            i0Var.s(false);
                            q qVarThen7 = n1.f(nVar, (Function1) objU7).then(qVarE);
                            i0Var.j0(1849434622);
                            objU8 = i0Var.U();
                            if (objU8 == w0Var) {
                                objU8 = new in.swiggy.android.discovery.utils.cache.c(21);
                                i0Var.t0(objU8);
                            }
                            i0Var.s(false);
                            q qVarK7 = androidx.compose.foundation.layout.z2.k(androidx.compose.foundation.layout.k.o(p.d(androidx.compose.ui.draw.n.a(p.i(qVarThen7, lVar6, null, false, null, null, (Function0) objU8, 28), androidx.compose.foundation.shape.g.d(24.0f, 24.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 12)), androidx.compose.ui.graphics.a0.f7009e, u0Var4), in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, f15, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 13));
                            z0 z0VarD7 = r.d(androidx.compose.ui.b.f6879a, false);
                            iHashCode2 = Long.hashCode(i0Var.T);
                            androidx.compose.runtime.internal.k kVarM11 = i0Var.m();
                            q qVarD15 = androidx.compose.ui.j.d(i0Var, qVarK7);
                            i0Var.n0();
                            if (i0Var.S) {
                                i0Var.l(function2);
                            } else {
                                i0Var.w0();
                            }
                            androidx.compose.runtime.j.r(i0Var, z0VarD7, function113);
                            androidx.compose.runtime.j.r(i0Var, kVarM11, function5);
                            if (i0Var.S) {
                                w.A(iHashCode2, i0Var, iHashCode2, function4);
                            } else {
                                w.A(iHashCode2, i0Var, iHashCode2, function4);
                            }
                            androidx.compose.runtime.j.r(i0Var, qVarD15, function114);
                            androidx.compose.runtime.internal.f fVar10 = fVar;
                            fVar10.invoke(androidx.compose.foundation.layout.w.f3660a, Boolean.valueOf(z114), i0Var, Integer.valueOf(6 | ((i12 >> 18) & 896)));
                            z14 = true;
                            i0Var.s(true);
                            i0Var.s(true);
                            function6 = function1;
                            qVar2 = nVar;
                            f6 = f14;
                            f7 = f15;
                            j3 = j7;
                            z15 = z115;
                            z16 = z23;
                            fVar2 = fVar10;
                        } else {
                            function5 = function3;
                        }
                        w.A(iHashCode, i0Var, iHashCode, function4);
                        Function2 function116 = androidx.compose.ui.node.f.f7794d;
                        androidx.compose.runtime.j.r(i0Var, qVarD14, function116);
                        n1.a(i0Var, n2.c(n2.e(nVar, 1.0f), 1.0f - f14));
                        i0Var.j0(901425148);
                        if (z6) {
                            i0Var.j0(5004770);
                            if (i17 == 131072) {
                                z17 = true;
                            } else {
                                z17 = false;
                            }
                            objU9 = i0Var.U();
                            if (z17) {
                                objU9 = new in.swiggy.android.composer.feature.voiceSearch.ui.f(7, function1);
                                i0Var.t0(objU9);
                            } else {
                                objU9 = new in.swiggy.android.composer.feature.voiceSearch.ui.f(7, function1);
                                i0Var.t0(objU9);
                            }
                            Function0 function117 = (Function0) objU9;
                            i0Var.s(false);
                            b1 b1Var8 = new b1(eVar);
                            i0Var.j0(5004770);
                            zI2 = i0Var.i(bVar);
                            objU10 = i0Var.U();
                            if (zI2) {
                                objU10 = new in.swiggy.android.compose.search.result.overlays.g(bVar, 5);
                                i0Var.t0(objU10);
                            } else {
                                objU10 = new in.swiggy.android.compose.search.result.overlays.g(bVar, 5);
                                i0Var.t0(objU10);
                            }
                            i0Var.s(false);
                            f0.h(function117, p.d(n2.o(androidx.compose.foundation.layout.k.o(n1.f(b1Var8, (Function1) objU10), in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, kotlin.jvm.internal.m.j(i0Var, in.swiggy.android.dls.h.spacing_medium), 7), 44.0f), androidx.compose.ui.graphics.a0.f7014j, androidx.compose.foundation.shape.g.f4514a), false, b.f43994a, i0Var, 24576, 12);
                        }
                        i0Var.s(false);
                        i0Var.j0(5004770);
                        zI = i0Var.i(bVar);
                        objU7 = i0Var.U();
                        if (zI) {
                            objU7 = new in.swiggy.android.compose.search.result.overlays.g(bVar, 6);
                            i0Var.t0(objU7);
                        } else {
                            objU7 = new in.swiggy.android.compose.search.result.overlays.g(bVar, 6);
                            i0Var.t0(objU7);
                        }
                        i0Var.s(false);
                        q qVarThen8 = n1.f(nVar, (Function1) objU7).then(qVarE);
                        i0Var.j0(1849434622);
                        objU8 = i0Var.U();
                        if (objU8 == w0Var) {
                            objU8 = new in.swiggy.android.discovery.utils.cache.c(21);
                            i0Var.t0(objU8);
                        }
                        i0Var.s(false);
                        q qVarK8 = androidx.compose.foundation.layout.z2.k(androidx.compose.foundation.layout.k.o(p.d(androidx.compose.ui.draw.n.a(p.i(qVarThen8, lVar6, null, false, null, null, (Function0) objU8, 28), androidx.compose.foundation.shape.g.d(24.0f, 24.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 12)), androidx.compose.ui.graphics.a0.f7009e, u0Var4), in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, f15, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 13));
                        z0 z0VarD8 = r.d(androidx.compose.ui.b.f6879a, false);
                        iHashCode2 = Long.hashCode(i0Var.T);
                        androidx.compose.runtime.internal.k kVarM12 = i0Var.m();
                        q qVarD16 = androidx.compose.ui.j.d(i0Var, qVarK8);
                        i0Var.n0();
                        if (i0Var.S) {
                            i0Var.l(function2);
                        } else {
                            i0Var.w0();
                        }
                        androidx.compose.runtime.j.r(i0Var, z0VarD8, function113);
                        androidx.compose.runtime.j.r(i0Var, kVarM12, function5);
                        if (i0Var.S) {
                            w.A(iHashCode2, i0Var, iHashCode2, function4);
                        } else {
                            w.A(iHashCode2, i0Var, iHashCode2, function4);
                        }
                        androidx.compose.runtime.j.r(i0Var, qVarD16, function116);
                        androidx.compose.runtime.internal.f fVar11 = fVar;
                        fVar11.invoke(androidx.compose.foundation.layout.w.f3660a, Boolean.valueOf(z114), i0Var, Integer.valueOf(6 | ((i12 >> 18) & 896)));
                        z14 = true;
                        i0Var.s(true);
                        i0Var.s(true);
                        function6 = function1;
                        qVar2 = nVar;
                        f6 = f14;
                        f7 = f15;
                        j3 = j7;
                        z15 = z115;
                        z16 = z23;
                        fVar2 = fVar11;
                    } else {
                        if (i20 != 0) {
                            f4 = 0.8f;
                        }
                        if (i4 != 0) {
                            jC = androidx.compose.ui.graphics.i0.c(3003121664L);
                        }
                        if (i6 != 0) {
                            f5 = 24.0f;
                        }
                        if (i8 != 0) {
                            z4 = true;
                        }
                        if (i10 != 0) {
                            function1 = null;
                        }
                        if (i14 != 0) {
                            z5 = false;
                        } else {
                            z5 = z3;
                        }
                        i0Var.j0(1849434622);
                        objU = i0Var.U();
                        w0Var = androidx.compose.runtime.l.f6605a;
                        if (objU == w0Var) {
                            objU = androidx.camera.camera2.internal.l.e(i0Var);
                        }
                        androidx.compose.foundation.interaction.l lVar7 = (androidx.compose.foundation.interaction.l) objU;
                        i0Var.s(false);
                        if (function1 != null) {
                            z6 = true;
                        } else {
                            z6 = false;
                        }
                        z2 z2Var5 = AndroidCompositionLocals_androidKt.b;
                        applicationContext = ((Context) i0Var.k(z2Var5)).getApplicationContext();
                        if (applicationContext instanceof l) {
                            lVar = (l) applicationContext;
                        } else {
                            lVar = null;
                        }
                        if (lVar != null) {
                            aVar = ((CommonAppApplication) lVar).v;
                            if (aVar == null) {
                                Intrinsics.l("remoteConfig");
                                throw null;
                            }
                            zA = ((in.swiggy.android.config.c) ((in.swiggy.android.commoninterfaces.e) aVar.get())).a("enable_dls_halfcard_compose", false);
                        } else {
                            zA = false;
                        }
                        applicationContext2 = ((Context) i0Var.k(z2Var5)).getApplicationContext();
                        if (applicationContext2 instanceof l) {
                            lVar2 = (l) applicationContext2;
                        } else {
                            lVar2 = null;
                        }
                        if (lVar2 != null) {
                            z7 = true;
                        } else {
                            z7 = false;
                        }
                        if (zA) {
                            z8 = false;
                        } else {
                            z8 = false;
                        }
                        float fJ5 = kotlin.jvm.internal.m.j(i0Var, in.swiggy.android.dls.h.half_card_max_width);
                        androidx.compose.ui.unit.d dVar5 = (androidx.compose.ui.unit.d) i0Var.k(i1.f8066h);
                        float f16 = f4;
                        v1Var = (v1) ((v2) i0Var.k(i1.u));
                        float f17 = f5;
                        if (v1Var.b == null) {
                            function7 = v1Var.f8150a;
                            if (function7 != null) {
                                k1Var = k1.f8076c;
                            } else {
                                k1Var = k1.f8076c;
                            }
                            v1Var.b = t.p(k1Var);
                            v1Var.f8150a = null;
                        }
                        h1 h1Var5 = v1Var.b;
                        h1Var5.getClass();
                        i16 = (int) (((k1) ((w2) h1Var5).getValue()).f8077a >> 32);
                        iS = dVar5.S(fJ5);
                        i0Var.j0(-1224400529);
                        boolean zE5 = i0Var.e(i16) | i0Var.e(iS);
                        if ((i12 & 29360128) == 8388608) {
                            z9 = true;
                        } else {
                            z9 = false;
                        }
                        zH = zE5 | z9 | i0Var.h(z7);
                        objU2 = i0Var.U();
                        if (zH) {
                            if (i16 <= 0) {
                                iS = 0;
                            } else if (z5) {
                                iS = kotlin.math.c.b(i16 * 0.6f);
                            } else if (z7) {
                                iS = i16;
                            } else {
                                iS = i16;
                            }
                            objU2 = Integer.valueOf(iS);
                            i0Var.t0(objU2);
                        } else {
                            if (i16 <= 0) {
                                iS = 0;
                            } else if (z5) {
                                iS = kotlin.math.c.b(i16 * 0.6f);
                            } else if (z7) {
                                iS = i16;
                            } else {
                                iS = i16;
                            }
                            objU2 = Integer.valueOf(iS);
                            i0Var.t0(objU2);
                        }
                        iIntValue = ((Number) objU2).intValue();
                        i0Var.s(false);
                        nVar = n.b;
                        if (1 <= iIntValue) {
                            qVarE = n2.e(nVar, 1.0f);
                        } else {
                            qVarE = n2.e(nVar, 1.0f);
                        }
                        i0Var.j0(1956905490);
                        fN0 = dVar5.n0(((Resources) i0Var.k(AndroidCompositionLocals_androidKt.f7933c)).getDisplayMetrics().heightPixels);
                        i0Var.s(false);
                        i0Var.j0(1849434622);
                        objU3 = i0Var.U();
                        if (objU3 == w0Var) {
                            objU3 = androidx.compose.animation.core.c.a(fN0);
                            i0Var.t0(objU3);
                        }
                        bVar = (androidx.compose.animation.core.b) objU3;
                        i0Var.s(false);
                        Unit unit5 = Unit.f87273a;
                        i0Var.j0(-1633490746);
                        zH2 = i0Var.h(z8) | i0Var.i(bVar);
                        objU4 = i0Var.U();
                        if (zH2) {
                            objU4 = new DlsHalfCard$DlsHalfCard$1$1(bVar, null, z8);
                            i0Var.t0(objU4);
                        } else {
                            objU4 = new DlsHalfCard$DlsHalfCard$1$1(bVar, null, z8);
                            i0Var.t0(objU4);
                        }
                        i0Var.s(false);
                        androidx.compose.runtime.j.g(i0Var, unit5, (Function2) objU4);
                        i0Var.j0(5004770);
                        i17 = i12 & 458752;
                        if (i17 == 131072) {
                            z10 = true;
                        } else {
                            z10 = false;
                        }
                        objU5 = i0Var.U();
                        if (z10) {
                            objU5 = new in.swiggy.android.composer.feature.voiceSearch.ui.f(5, function1);
                            i0Var.t0(objU5);
                        } else {
                            objU5 = new in.swiggy.android.composer.feature.voiceSearch.ui.f(5, function1);
                            i0Var.t0(objU5);
                        }
                        i0Var.s(false);
                        coil3.svg.internal.a.a(false, (Function0) objU5, i0Var, 0, 1);
                        k0 k0Var5 = n2.f3607c;
                        i0Var.j0(-1633490746);
                        if ((i12 & 3670016) == 1048576) {
                            z11 = true;
                        } else {
                            z11 = false;
                        }
                        if (i17 == 131072) {
                            z12 = true;
                        } else {
                            z12 = false;
                        }
                        z13 = z11 | z12;
                        objU6 = i0Var.U();
                        if (z13) {
                            objU6 = new in.swiggy.android.composer.feature.voiceSearch.ui.f(6, function1);
                            i0Var.t0(objU6);
                        } else {
                            objU6 = new in.swiggy.android.composer.feature.voiceSearch.ui.f(6, function1);
                            i0Var.t0(objU6);
                        }
                        i0Var.s(false);
                        q qVarI5 = p.i(k0Var5, lVar7, null, false, null, null, (Function0) objU6, 28);
                        u0 u0Var5 = androidx.compose.ui.graphics.i0.b;
                        q qVarD17 = p.d(qVarI5, jC, u0Var5);
                        eVar = androidx.compose.ui.b.n;
                        boolean z116 = z8;
                        long j8 = jC;
                        a0 a0VarA5 = z.a(androidx.compose.foundation.layout.k.f3588d, eVar, i0Var, 54);
                        iHashCode = Long.hashCode(i0Var.T);
                        androidx.compose.runtime.internal.k kVarM13 = i0Var.m();
                        q qVarD18 = androidx.compose.ui.j.d(i0Var, qVarD17);
                        androidx.compose.ui.node.g.N0.getClass();
                        boolean z117 = z5;
                        function2 = androidx.compose.ui.node.f.b;
                        i0Var.n0();
                        boolean z24 = z4;
                        if (i0Var.S) {
                            i0Var.l(function2);
                        } else {
                            i0Var.w0();
                        }
                        Function2 function118 = androidx.compose.ui.node.f.f7797g;
                        androidx.compose.runtime.j.r(i0Var, a0VarA5, function118);
                        function3 = androidx.compose.ui.node.f.f7796f;
                        androidx.compose.runtime.j.r(i0Var, kVarM13, function3);
                        function4 = androidx.compose.ui.node.f.f7800j;
                        if (i0Var.S) {
                            function5 = function3;
                            if (!Intrinsics.e(i0Var.U(), Integer.valueOf(iHashCode))) {
                            }
                            Function2 function119 = androidx.compose.ui.node.f.f7794d;
                            androidx.compose.runtime.j.r(i0Var, qVarD18, function119);
                            n1.a(i0Var, n2.c(n2.e(nVar, 1.0f), 1.0f - f16));
                            i0Var.j0(901425148);
                            if (z6) {
                                i0Var.j0(5004770);
                                if (i17 == 131072) {
                                    z17 = true;
                                } else {
                                    z17 = false;
                                }
                                objU9 = i0Var.U();
                                if (z17) {
                                    objU9 = new in.swiggy.android.composer.feature.voiceSearch.ui.f(7, function1);
                                    i0Var.t0(objU9);
                                } else {
                                    objU9 = new in.swiggy.android.composer.feature.voiceSearch.ui.f(7, function1);
                                    i0Var.t0(objU9);
                                }
                                Function0 function1110 = (Function0) objU9;
                                i0Var.s(false);
                                b1 b1Var9 = new b1(eVar);
                                i0Var.j0(5004770);
                                zI2 = i0Var.i(bVar);
                                objU10 = i0Var.U();
                                if (zI2) {
                                    objU10 = new in.swiggy.android.compose.search.result.overlays.g(bVar, 5);
                                    i0Var.t0(objU10);
                                } else {
                                    objU10 = new in.swiggy.android.compose.search.result.overlays.g(bVar, 5);
                                    i0Var.t0(objU10);
                                }
                                i0Var.s(false);
                                f0.h(function1110, p.d(n2.o(androidx.compose.foundation.layout.k.o(n1.f(b1Var9, (Function1) objU10), in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, kotlin.jvm.internal.m.j(i0Var, in.swiggy.android.dls.h.spacing_medium), 7), 44.0f), androidx.compose.ui.graphics.a0.f7014j, androidx.compose.foundation.shape.g.f4514a), false, b.f43994a, i0Var, 24576, 12);
                            }
                            i0Var.s(false);
                            i0Var.j0(5004770);
                            zI = i0Var.i(bVar);
                            objU7 = i0Var.U();
                            if (zI) {
                                objU7 = new in.swiggy.android.compose.search.result.overlays.g(bVar, 6);
                                i0Var.t0(objU7);
                            } else {
                                objU7 = new in.swiggy.android.compose.search.result.overlays.g(bVar, 6);
                                i0Var.t0(objU7);
                            }
                            i0Var.s(false);
                            q qVarThen9 = n1.f(nVar, (Function1) objU7).then(qVarE);
                            i0Var.j0(1849434622);
                            objU8 = i0Var.U();
                            if (objU8 == w0Var) {
                                objU8 = new in.swiggy.android.discovery.utils.cache.c(21);
                                i0Var.t0(objU8);
                            }
                            i0Var.s(false);
                            q qVarK9 = androidx.compose.foundation.layout.z2.k(androidx.compose.foundation.layout.k.o(p.d(androidx.compose.ui.draw.n.a(p.i(qVarThen9, lVar7, null, false, null, null, (Function0) objU8, 28), androidx.compose.foundation.shape.g.d(24.0f, 24.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 12)), androidx.compose.ui.graphics.a0.f7009e, u0Var5), in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, f17, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 13));
                            z0 z0VarD9 = r.d(androidx.compose.ui.b.f6879a, false);
                            iHashCode2 = Long.hashCode(i0Var.T);
                            androidx.compose.runtime.internal.k kVarM14 = i0Var.m();
                            q qVarD19 = androidx.compose.ui.j.d(i0Var, qVarK9);
                            i0Var.n0();
                            if (i0Var.S) {
                                i0Var.l(function2);
                            } else {
                                i0Var.w0();
                            }
                            androidx.compose.runtime.j.r(i0Var, z0VarD9, function118);
                            androidx.compose.runtime.j.r(i0Var, kVarM14, function5);
                            if (i0Var.S) {
                                w.A(iHashCode2, i0Var, iHashCode2, function4);
                            } else {
                                w.A(iHashCode2, i0Var, iHashCode2, function4);
                            }
                            androidx.compose.runtime.j.r(i0Var, qVarD19, function119);
                            androidx.compose.runtime.internal.f fVar12 = fVar;
                            fVar12.invoke(androidx.compose.foundation.layout.w.f3660a, Boolean.valueOf(z116), i0Var, Integer.valueOf(6 | ((i12 >> 18) & 896)));
                            z14 = true;
                            i0Var.s(true);
                            i0Var.s(true);
                            function6 = function1;
                            qVar2 = nVar;
                            f6 = f16;
                            f7 = f17;
                            j3 = j8;
                            z15 = z117;
                            z16 = z24;
                            fVar2 = fVar12;
                        } else {
                            function5 = function3;
                        }
                        w.A(iHashCode, i0Var, iHashCode, function4);
                        Function2 function1111 = androidx.compose.ui.node.f.f7794d;
                        androidx.compose.runtime.j.r(i0Var, qVarD18, function1111);
                        n1.a(i0Var, n2.c(n2.e(nVar, 1.0f), 1.0f - f16));
                        i0Var.j0(901425148);
                        if (z6) {
                            i0Var.j0(5004770);
                            if (i17 == 131072) {
                                z17 = true;
                            } else {
                                z17 = false;
                            }
                            objU9 = i0Var.U();
                            if (z17) {
                                objU9 = new in.swiggy.android.composer.feature.voiceSearch.ui.f(7, function1);
                                i0Var.t0(objU9);
                            } else {
                                objU9 = new in.swiggy.android.composer.feature.voiceSearch.ui.f(7, function1);
                                i0Var.t0(objU9);
                            }
                            Function0 function1112 = (Function0) objU9;
                            i0Var.s(false);
                            b1 b1Var10 = new b1(eVar);
                            i0Var.j0(5004770);
                            zI2 = i0Var.i(bVar);
                            objU10 = i0Var.U();
                            if (zI2) {
                                objU10 = new in.swiggy.android.compose.search.result.overlays.g(bVar, 5);
                                i0Var.t0(objU10);
                            } else {
                                objU10 = new in.swiggy.android.compose.search.result.overlays.g(bVar, 5);
                                i0Var.t0(objU10);
                            }
                            i0Var.s(false);
                            f0.h(function1112, p.d(n2.o(androidx.compose.foundation.layout.k.o(n1.f(b1Var10, (Function1) objU10), in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, kotlin.jvm.internal.m.j(i0Var, in.swiggy.android.dls.h.spacing_medium), 7), 44.0f), androidx.compose.ui.graphics.a0.f7014j, androidx.compose.foundation.shape.g.f4514a), false, b.f43994a, i0Var, 24576, 12);
                        }
                        i0Var.s(false);
                        i0Var.j0(5004770);
                        zI = i0Var.i(bVar);
                        objU7 = i0Var.U();
                        if (zI) {
                            objU7 = new in.swiggy.android.compose.search.result.overlays.g(bVar, 6);
                            i0Var.t0(objU7);
                        } else {
                            objU7 = new in.swiggy.android.compose.search.result.overlays.g(bVar, 6);
                            i0Var.t0(objU7);
                        }
                        i0Var.s(false);
                        q qVarThen10 = n1.f(nVar, (Function1) objU7).then(qVarE);
                        i0Var.j0(1849434622);
                        objU8 = i0Var.U();
                        if (objU8 == w0Var) {
                            objU8 = new in.swiggy.android.discovery.utils.cache.c(21);
                            i0Var.t0(objU8);
                        }
                        i0Var.s(false);
                        q qVarK10 = androidx.compose.foundation.layout.z2.k(androidx.compose.foundation.layout.k.o(p.d(androidx.compose.ui.draw.n.a(p.i(qVarThen10, lVar7, null, false, null, null, (Function0) objU8, 28), androidx.compose.foundation.shape.g.d(24.0f, 24.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 12)), androidx.compose.ui.graphics.a0.f7009e, u0Var5), in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, f17, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 13));
                        z0 z0VarD10 = r.d(androidx.compose.ui.b.f6879a, false);
                        iHashCode2 = Long.hashCode(i0Var.T);
                        androidx.compose.runtime.internal.k kVarM15 = i0Var.m();
                        q qVarD110 = androidx.compose.ui.j.d(i0Var, qVarK10);
                        i0Var.n0();
                        if (i0Var.S) {
                            i0Var.l(function2);
                        } else {
                            i0Var.w0();
                        }
                        androidx.compose.runtime.j.r(i0Var, z0VarD10, function118);
                        androidx.compose.runtime.j.r(i0Var, kVarM15, function5);
                        if (i0Var.S) {
                            w.A(iHashCode2, i0Var, iHashCode2, function4);
                        } else {
                            w.A(iHashCode2, i0Var, iHashCode2, function4);
                        }
                        androidx.compose.runtime.j.r(i0Var, qVarD110, function1111);
                        androidx.compose.runtime.internal.f fVar13 = fVar;
                        fVar13.invoke(androidx.compose.foundation.layout.w.f3660a, Boolean.valueOf(z116), i0Var, Integer.valueOf(6 | ((i12 >> 18) & 896)));
                        z14 = true;
                        i0Var.s(true);
                        i0Var.s(true);
                        function6 = function1;
                        qVar2 = nVar;
                        f6 = f16;
                        f7 = f17;
                        j3 = j8;
                        z15 = z117;
                        z16 = z24;
                        fVar2 = fVar13;
                    }
                    y1VarW = i0Var.w();
                    if (y1VarW != null) {
                        y1VarW.f6839d = new Function2() { // from class: in.swiggy.android.dls.bottomhalfcards.g
                            @Override // kotlin.jvm.functions.Function2
                            public final Object invoke(Object obj, Object obj2) {
                                ((Integer) obj2).getClass();
                                h.a(qVar2, f6, j3, f7, z16, function6, z14, z15, fVar2, (m) obj, androidx.compose.runtime.j.t(i2 | 1), i3);
                                return Unit.f87273a;
                            }
                        };
                    }
                }
                i19 |= 24576;
                z4 = z;
                i10 = i3 & 32;
                if (i10 != 0) {
                    i19 |= 196608;
                    function1 = function0;
                } else {
                    function1 = function0;
                    if ((i2 & 196608) == 0) {
                        if (i0Var.i(function1)) {
                            i11 = 131072;
                        } else {
                            i11 = Streams.DEFAULT_BUFFER_SIZE;
                        }
                        i19 |= i11;
                    }
                }
                i12 = i19 | 1572864;
                i13 = i19;
                i14 = i3 & 128;
                if (i14 != 0) {
                    i12 = i13 | 14155776;
                } else if ((i2 & 12582912) == 0) {
                    if (i0Var.h(z3)) {
                        i15 = 8388608;
                    } else {
                        i15 = 4194304;
                    }
                    i12 |= i15;
                }
                if ((i2 & 100663296) == 0) {
                    if (i0Var.i(fVar3)) {
                        i18 = 67108864;
                    } else {
                        i18 = 33554432;
                    }
                    i12 |= i18;
                }
                if ((i12 & 38347923) == 38347922) {
                    if (i20 != 0) {
                        f4 = 0.8f;
                    }
                    if (i4 != 0) {
                        jC = androidx.compose.ui.graphics.i0.c(3003121664L);
                    }
                    if (i6 != 0) {
                        f5 = 24.0f;
                    }
                    if (i8 != 0) {
                        z4 = true;
                    }
                    if (i10 != 0) {
                        function1 = null;
                    }
                    if (i14 != 0) {
                        z5 = false;
                    } else {
                        z5 = z3;
                    }
                    i0Var.j0(1849434622);
                    objU = i0Var.U();
                    w0Var = androidx.compose.runtime.l.f6605a;
                    if (objU == w0Var) {
                        objU = androidx.camera.camera2.internal.l.e(i0Var);
                    }
                    androidx.compose.foundation.interaction.l lVar8 = (androidx.compose.foundation.interaction.l) objU;
                    i0Var.s(false);
                    if (function1 != null) {
                        z6 = true;
                    } else {
                        z6 = false;
                    }
                    z2 z2Var6 = AndroidCompositionLocals_androidKt.b;
                    applicationContext = ((Context) i0Var.k(z2Var6)).getApplicationContext();
                    if (applicationContext instanceof l) {
                        lVar = (l) applicationContext;
                    } else {
                        lVar = null;
                    }
                    if (lVar != null) {
                        aVar = ((CommonAppApplication) lVar).v;
                        if (aVar == null) {
                            Intrinsics.l("remoteConfig");
                            throw null;
                        }
                        zA = ((in.swiggy.android.config.c) ((in.swiggy.android.commoninterfaces.e) aVar.get())).a("enable_dls_halfcard_compose", false);
                    } else {
                        zA = false;
                    }
                    applicationContext2 = ((Context) i0Var.k(z2Var6)).getApplicationContext();
                    if (applicationContext2 instanceof l) {
                        lVar2 = (l) applicationContext2;
                    } else {
                        lVar2 = null;
                    }
                    if (lVar2 != null) {
                        z7 = true;
                    } else {
                        z7 = false;
                    }
                    if (zA) {
                        z8 = false;
                    } else {
                        z8 = false;
                    }
                    float fJ6 = kotlin.jvm.internal.m.j(i0Var, in.swiggy.android.dls.h.half_card_max_width);
                    androidx.compose.ui.unit.d dVar6 = (androidx.compose.ui.unit.d) i0Var.k(i1.f8066h);
                    float f18 = f4;
                    v1Var = (v1) ((v2) i0Var.k(i1.u));
                    float f19 = f5;
                    if (v1Var.b == null) {
                        function7 = v1Var.f8150a;
                        if (function7 != null) {
                            k1Var = k1.f8076c;
                        } else {
                            k1Var = k1.f8076c;
                        }
                        v1Var.b = t.p(k1Var);
                        v1Var.f8150a = null;
                    }
                    h1 h1Var6 = v1Var.b;
                    h1Var6.getClass();
                    i16 = (int) (((k1) ((w2) h1Var6).getValue()).f8077a >> 32);
                    iS = dVar6.S(fJ6);
                    i0Var.j0(-1224400529);
                    boolean zE6 = i0Var.e(i16) | i0Var.e(iS);
                    if ((i12 & 29360128) == 8388608) {
                        z9 = true;
                    } else {
                        z9 = false;
                    }
                    zH = zE6 | z9 | i0Var.h(z7);
                    objU2 = i0Var.U();
                    if (zH) {
                        if (i16 <= 0) {
                            iS = 0;
                        } else if (z5) {
                            iS = kotlin.math.c.b(i16 * 0.6f);
                        } else if (z7) {
                            iS = i16;
                        } else {
                            iS = i16;
                        }
                        objU2 = Integer.valueOf(iS);
                        i0Var.t0(objU2);
                    } else {
                        if (i16 <= 0) {
                            iS = 0;
                        } else if (z5) {
                            iS = kotlin.math.c.b(i16 * 0.6f);
                        } else if (z7) {
                            iS = i16;
                        } else {
                            iS = i16;
                        }
                        objU2 = Integer.valueOf(iS);
                        i0Var.t0(objU2);
                    }
                    iIntValue = ((Number) objU2).intValue();
                    i0Var.s(false);
                    nVar = n.b;
                    if (1 <= iIntValue) {
                        qVarE = n2.e(nVar, 1.0f);
                    } else {
                        qVarE = n2.e(nVar, 1.0f);
                    }
                    i0Var.j0(1956905490);
                    fN0 = dVar6.n0(((Resources) i0Var.k(AndroidCompositionLocals_androidKt.f7933c)).getDisplayMetrics().heightPixels);
                    i0Var.s(false);
                    i0Var.j0(1849434622);
                    objU3 = i0Var.U();
                    if (objU3 == w0Var) {
                        objU3 = androidx.compose.animation.core.c.a(fN0);
                        i0Var.t0(objU3);
                    }
                    bVar = (androidx.compose.animation.core.b) objU3;
                    i0Var.s(false);
                    Unit unit6 = Unit.f87273a;
                    i0Var.j0(-1633490746);
                    zH2 = i0Var.h(z8) | i0Var.i(bVar);
                    objU4 = i0Var.U();
                    if (zH2) {
                        objU4 = new DlsHalfCard$DlsHalfCard$1$1(bVar, null, z8);
                        i0Var.t0(objU4);
                    } else {
                        objU4 = new DlsHalfCard$DlsHalfCard$1$1(bVar, null, z8);
                        i0Var.t0(objU4);
                    }
                    i0Var.s(false);
                    androidx.compose.runtime.j.g(i0Var, unit6, (Function2) objU4);
                    i0Var.j0(5004770);
                    i17 = i12 & 458752;
                    if (i17 == 131072) {
                        z10 = true;
                    } else {
                        z10 = false;
                    }
                    objU5 = i0Var.U();
                    if (z10) {
                        objU5 = new in.swiggy.android.composer.feature.voiceSearch.ui.f(5, function1);
                        i0Var.t0(objU5);
                    } else {
                        objU5 = new in.swiggy.android.composer.feature.voiceSearch.ui.f(5, function1);
                        i0Var.t0(objU5);
                    }
                    i0Var.s(false);
                    coil3.svg.internal.a.a(false, (Function0) objU5, i0Var, 0, 1);
                    k0 k0Var6 = n2.f3607c;
                    i0Var.j0(-1633490746);
                    if ((i12 & 3670016) == 1048576) {
                        z11 = true;
                    } else {
                        z11 = false;
                    }
                    if (i17 == 131072) {
                        z12 = true;
                    } else {
                        z12 = false;
                    }
                    z13 = z11 | z12;
                    objU6 = i0Var.U();
                    if (z13) {
                        objU6 = new in.swiggy.android.composer.feature.voiceSearch.ui.f(6, function1);
                        i0Var.t0(objU6);
                    } else {
                        objU6 = new in.swiggy.android.composer.feature.voiceSearch.ui.f(6, function1);
                        i0Var.t0(objU6);
                    }
                    i0Var.s(false);
                    q qVarI6 = p.i(k0Var6, lVar8, null, false, null, null, (Function0) objU6, 28);
                    u0 u0Var6 = androidx.compose.ui.graphics.i0.b;
                    q qVarD111 = p.d(qVarI6, jC, u0Var6);
                    eVar = androidx.compose.ui.b.n;
                    boolean z118 = z8;
                    long j9 = jC;
                    a0 a0VarA6 = z.a(androidx.compose.foundation.layout.k.f3588d, eVar, i0Var, 54);
                    iHashCode = Long.hashCode(i0Var.T);
                    androidx.compose.runtime.internal.k kVarM16 = i0Var.m();
                    q qVarD112 = androidx.compose.ui.j.d(i0Var, qVarD111);
                    androidx.compose.ui.node.g.N0.getClass();
                    boolean z119 = z5;
                    function2 = androidx.compose.ui.node.f.b;
                    i0Var.n0();
                    boolean z25 = z4;
                    if (i0Var.S) {
                        i0Var.l(function2);
                    } else {
                        i0Var.w0();
                    }
                    Function2 function1113 = androidx.compose.ui.node.f.f7797g;
                    androidx.compose.runtime.j.r(i0Var, a0VarA6, function1113);
                    function3 = androidx.compose.ui.node.f.f7796f;
                    androidx.compose.runtime.j.r(i0Var, kVarM16, function3);
                    function4 = androidx.compose.ui.node.f.f7800j;
                    if (i0Var.S) {
                        function5 = function3;
                        if (!Intrinsics.e(i0Var.U(), Integer.valueOf(iHashCode))) {
                        }
                        Function2 function1114 = androidx.compose.ui.node.f.f7794d;
                        androidx.compose.runtime.j.r(i0Var, qVarD112, function1114);
                        n1.a(i0Var, n2.c(n2.e(nVar, 1.0f), 1.0f - f18));
                        i0Var.j0(901425148);
                        if (z6) {
                            i0Var.j0(5004770);
                            if (i17 == 131072) {
                                z17 = true;
                            } else {
                                z17 = false;
                            }
                            objU9 = i0Var.U();
                            if (z17) {
                                objU9 = new in.swiggy.android.composer.feature.voiceSearch.ui.f(7, function1);
                                i0Var.t0(objU9);
                            } else {
                                objU9 = new in.swiggy.android.composer.feature.voiceSearch.ui.f(7, function1);
                                i0Var.t0(objU9);
                            }
                            Function0 function1115 = (Function0) objU9;
                            i0Var.s(false);
                            b1 b1Var11 = new b1(eVar);
                            i0Var.j0(5004770);
                            zI2 = i0Var.i(bVar);
                            objU10 = i0Var.U();
                            if (zI2) {
                                objU10 = new in.swiggy.android.compose.search.result.overlays.g(bVar, 5);
                                i0Var.t0(objU10);
                            } else {
                                objU10 = new in.swiggy.android.compose.search.result.overlays.g(bVar, 5);
                                i0Var.t0(objU10);
                            }
                            i0Var.s(false);
                            f0.h(function1115, p.d(n2.o(androidx.compose.foundation.layout.k.o(n1.f(b1Var11, (Function1) objU10), in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, kotlin.jvm.internal.m.j(i0Var, in.swiggy.android.dls.h.spacing_medium), 7), 44.0f), androidx.compose.ui.graphics.a0.f7014j, androidx.compose.foundation.shape.g.f4514a), false, b.f43994a, i0Var, 24576, 12);
                        }
                        i0Var.s(false);
                        i0Var.j0(5004770);
                        zI = i0Var.i(bVar);
                        objU7 = i0Var.U();
                        if (zI) {
                            objU7 = new in.swiggy.android.compose.search.result.overlays.g(bVar, 6);
                            i0Var.t0(objU7);
                        } else {
                            objU7 = new in.swiggy.android.compose.search.result.overlays.g(bVar, 6);
                            i0Var.t0(objU7);
                        }
                        i0Var.s(false);
                        q qVarThen11 = n1.f(nVar, (Function1) objU7).then(qVarE);
                        i0Var.j0(1849434622);
                        objU8 = i0Var.U();
                        if (objU8 == w0Var) {
                            objU8 = new in.swiggy.android.discovery.utils.cache.c(21);
                            i0Var.t0(objU8);
                        }
                        i0Var.s(false);
                        q qVarK11 = androidx.compose.foundation.layout.z2.k(androidx.compose.foundation.layout.k.o(p.d(androidx.compose.ui.draw.n.a(p.i(qVarThen11, lVar8, null, false, null, null, (Function0) objU8, 28), androidx.compose.foundation.shape.g.d(24.0f, 24.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 12)), androidx.compose.ui.graphics.a0.f7009e, u0Var6), in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, f19, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 13));
                        z0 z0VarD11 = r.d(androidx.compose.ui.b.f6879a, false);
                        iHashCode2 = Long.hashCode(i0Var.T);
                        androidx.compose.runtime.internal.k kVarM17 = i0Var.m();
                        q qVarD113 = androidx.compose.ui.j.d(i0Var, qVarK11);
                        i0Var.n0();
                        if (i0Var.S) {
                            i0Var.l(function2);
                        } else {
                            i0Var.w0();
                        }
                        androidx.compose.runtime.j.r(i0Var, z0VarD11, function1113);
                        androidx.compose.runtime.j.r(i0Var, kVarM17, function5);
                        if (i0Var.S) {
                            w.A(iHashCode2, i0Var, iHashCode2, function4);
                        } else {
                            w.A(iHashCode2, i0Var, iHashCode2, function4);
                        }
                        androidx.compose.runtime.j.r(i0Var, qVarD113, function1114);
                        androidx.compose.runtime.internal.f fVar14 = fVar;
                        fVar14.invoke(androidx.compose.foundation.layout.w.f3660a, Boolean.valueOf(z118), i0Var, Integer.valueOf(6 | ((i12 >> 18) & 896)));
                        z14 = true;
                        i0Var.s(true);
                        i0Var.s(true);
                        function6 = function1;
                        qVar2 = nVar;
                        f6 = f18;
                        f7 = f19;
                        j3 = j9;
                        z15 = z119;
                        z16 = z25;
                        fVar2 = fVar14;
                    } else {
                        function5 = function3;
                    }
                    w.A(iHashCode, i0Var, iHashCode, function4);
                    Function2 function1116 = androidx.compose.ui.node.f.f7794d;
                    androidx.compose.runtime.j.r(i0Var, qVarD112, function1116);
                    n1.a(i0Var, n2.c(n2.e(nVar, 1.0f), 1.0f - f18));
                    i0Var.j0(901425148);
                    if (z6) {
                        i0Var.j0(5004770);
                        if (i17 == 131072) {
                            z17 = true;
                        } else {
                            z17 = false;
                        }
                        objU9 = i0Var.U();
                        if (z17) {
                            objU9 = new in.swiggy.android.composer.feature.voiceSearch.ui.f(7, function1);
                            i0Var.t0(objU9);
                        } else {
                            objU9 = new in.swiggy.android.composer.feature.voiceSearch.ui.f(7, function1);
                            i0Var.t0(objU9);
                        }
                        Function0 function1117 = (Function0) objU9;
                        i0Var.s(false);
                        b1 b1Var12 = new b1(eVar);
                        i0Var.j0(5004770);
                        zI2 = i0Var.i(bVar);
                        objU10 = i0Var.U();
                        if (zI2) {
                            objU10 = new in.swiggy.android.compose.search.result.overlays.g(bVar, 5);
                            i0Var.t0(objU10);
                        } else {
                            objU10 = new in.swiggy.android.compose.search.result.overlays.g(bVar, 5);
                            i0Var.t0(objU10);
                        }
                        i0Var.s(false);
                        f0.h(function1117, p.d(n2.o(androidx.compose.foundation.layout.k.o(n1.f(b1Var12, (Function1) objU10), in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, kotlin.jvm.internal.m.j(i0Var, in.swiggy.android.dls.h.spacing_medium), 7), 44.0f), androidx.compose.ui.graphics.a0.f7014j, androidx.compose.foundation.shape.g.f4514a), false, b.f43994a, i0Var, 24576, 12);
                    }
                    i0Var.s(false);
                    i0Var.j0(5004770);
                    zI = i0Var.i(bVar);
                    objU7 = i0Var.U();
                    if (zI) {
                        objU7 = new in.swiggy.android.compose.search.result.overlays.g(bVar, 6);
                        i0Var.t0(objU7);
                    } else {
                        objU7 = new in.swiggy.android.compose.search.result.overlays.g(bVar, 6);
                        i0Var.t0(objU7);
                    }
                    i0Var.s(false);
                    q qVarThen12 = n1.f(nVar, (Function1) objU7).then(qVarE);
                    i0Var.j0(1849434622);
                    objU8 = i0Var.U();
                    if (objU8 == w0Var) {
                        objU8 = new in.swiggy.android.discovery.utils.cache.c(21);
                        i0Var.t0(objU8);
                    }
                    i0Var.s(false);
                    q qVarK12 = androidx.compose.foundation.layout.z2.k(androidx.compose.foundation.layout.k.o(p.d(androidx.compose.ui.draw.n.a(p.i(qVarThen12, lVar8, null, false, null, null, (Function0) objU8, 28), androidx.compose.foundation.shape.g.d(24.0f, 24.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 12)), androidx.compose.ui.graphics.a0.f7009e, u0Var6), in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, f19, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 13));
                    z0 z0VarD12 = r.d(androidx.compose.ui.b.f6879a, false);
                    iHashCode2 = Long.hashCode(i0Var.T);
                    androidx.compose.runtime.internal.k kVarM18 = i0Var.m();
                    q qVarD114 = androidx.compose.ui.j.d(i0Var, qVarK12);
                    i0Var.n0();
                    if (i0Var.S) {
                        i0Var.l(function2);
                    } else {
                        i0Var.w0();
                    }
                    androidx.compose.runtime.j.r(i0Var, z0VarD12, function1113);
                    androidx.compose.runtime.j.r(i0Var, kVarM18, function5);
                    if (i0Var.S) {
                        w.A(iHashCode2, i0Var, iHashCode2, function4);
                    } else {
                        w.A(iHashCode2, i0Var, iHashCode2, function4);
                    }
                    androidx.compose.runtime.j.r(i0Var, qVarD114, function1116);
                    androidx.compose.runtime.internal.f fVar15 = fVar;
                    fVar15.invoke(androidx.compose.foundation.layout.w.f3660a, Boolean.valueOf(z118), i0Var, Integer.valueOf(6 | ((i12 >> 18) & 896)));
                    z14 = true;
                    i0Var.s(true);
                    i0Var.s(true);
                    function6 = function1;
                    qVar2 = nVar;
                    f6 = f18;
                    f7 = f19;
                    j3 = j9;
                    z15 = z119;
                    z16 = z25;
                    fVar2 = fVar15;
                } else {
                    if (i20 != 0) {
                        f4 = 0.8f;
                    }
                    if (i4 != 0) {
                        jC = androidx.compose.ui.graphics.i0.c(3003121664L);
                    }
                    if (i6 != 0) {
                        f5 = 24.0f;
                    }
                    if (i8 != 0) {
                        z4 = true;
                    }
                    if (i10 != 0) {
                        function1 = null;
                    }
                    if (i14 != 0) {
                        z5 = false;
                    } else {
                        z5 = z3;
                    }
                    i0Var.j0(1849434622);
                    objU = i0Var.U();
                    w0Var = androidx.compose.runtime.l.f6605a;
                    if (objU == w0Var) {
                        objU = androidx.camera.camera2.internal.l.e(i0Var);
                    }
                    androidx.compose.foundation.interaction.l lVar9 = (androidx.compose.foundation.interaction.l) objU;
                    i0Var.s(false);
                    if (function1 != null) {
                        z6 = true;
                    } else {
                        z6 = false;
                    }
                    z2 z2Var7 = AndroidCompositionLocals_androidKt.b;
                    applicationContext = ((Context) i0Var.k(z2Var7)).getApplicationContext();
                    if (applicationContext instanceof l) {
                        lVar = (l) applicationContext;
                    } else {
                        lVar = null;
                    }
                    if (lVar != null) {
                        aVar = ((CommonAppApplication) lVar).v;
                        if (aVar == null) {
                            Intrinsics.l("remoteConfig");
                            throw null;
                        }
                        zA = ((in.swiggy.android.config.c) ((in.swiggy.android.commoninterfaces.e) aVar.get())).a("enable_dls_halfcard_compose", false);
                    } else {
                        zA = false;
                    }
                    applicationContext2 = ((Context) i0Var.k(z2Var7)).getApplicationContext();
                    if (applicationContext2 instanceof l) {
                        lVar2 = (l) applicationContext2;
                    } else {
                        lVar2 = null;
                    }
                    if (lVar2 != null) {
                        z7 = true;
                    } else {
                        z7 = false;
                    }
                    if (zA) {
                        z8 = false;
                    } else {
                        z8 = false;
                    }
                    float fJ7 = kotlin.jvm.internal.m.j(i0Var, in.swiggy.android.dls.h.half_card_max_width);
                    androidx.compose.ui.unit.d dVar7 = (androidx.compose.ui.unit.d) i0Var.k(i1.f8066h);
                    float f110 = f4;
                    v1Var = (v1) ((v2) i0Var.k(i1.u));
                    float f111 = f5;
                    if (v1Var.b == null) {
                        function7 = v1Var.f8150a;
                        if (function7 != null) {
                            k1Var = k1.f8076c;
                        } else {
                            k1Var = k1.f8076c;
                        }
                        v1Var.b = t.p(k1Var);
                        v1Var.f8150a = null;
                    }
                    h1 h1Var7 = v1Var.b;
                    h1Var7.getClass();
                    i16 = (int) (((k1) ((w2) h1Var7).getValue()).f8077a >> 32);
                    iS = dVar7.S(fJ7);
                    i0Var.j0(-1224400529);
                    boolean zE7 = i0Var.e(i16) | i0Var.e(iS);
                    if ((i12 & 29360128) == 8388608) {
                        z9 = true;
                    } else {
                        z9 = false;
                    }
                    zH = zE7 | z9 | i0Var.h(z7);
                    objU2 = i0Var.U();
                    if (zH) {
                        if (i16 <= 0) {
                            iS = 0;
                        } else if (z5) {
                            iS = kotlin.math.c.b(i16 * 0.6f);
                        } else if (z7) {
                            iS = i16;
                        } else {
                            iS = i16;
                        }
                        objU2 = Integer.valueOf(iS);
                        i0Var.t0(objU2);
                    } else {
                        if (i16 <= 0) {
                            iS = 0;
                        } else if (z5) {
                            iS = kotlin.math.c.b(i16 * 0.6f);
                        } else if (z7) {
                            iS = i16;
                        } else {
                            iS = i16;
                        }
                        objU2 = Integer.valueOf(iS);
                        i0Var.t0(objU2);
                    }
                    iIntValue = ((Number) objU2).intValue();
                    i0Var.s(false);
                    nVar = n.b;
                    if (1 <= iIntValue) {
                        qVarE = n2.e(nVar, 1.0f);
                    } else {
                        qVarE = n2.e(nVar, 1.0f);
                    }
                    i0Var.j0(1956905490);
                    fN0 = dVar7.n0(((Resources) i0Var.k(AndroidCompositionLocals_androidKt.f7933c)).getDisplayMetrics().heightPixels);
                    i0Var.s(false);
                    i0Var.j0(1849434622);
                    objU3 = i0Var.U();
                    if (objU3 == w0Var) {
                        objU3 = androidx.compose.animation.core.c.a(fN0);
                        i0Var.t0(objU3);
                    }
                    bVar = (androidx.compose.animation.core.b) objU3;
                    i0Var.s(false);
                    Unit unit7 = Unit.f87273a;
                    i0Var.j0(-1633490746);
                    zH2 = i0Var.h(z8) | i0Var.i(bVar);
                    objU4 = i0Var.U();
                    if (zH2) {
                        objU4 = new DlsHalfCard$DlsHalfCard$1$1(bVar, null, z8);
                        i0Var.t0(objU4);
                    } else {
                        objU4 = new DlsHalfCard$DlsHalfCard$1$1(bVar, null, z8);
                        i0Var.t0(objU4);
                    }
                    i0Var.s(false);
                    androidx.compose.runtime.j.g(i0Var, unit7, (Function2) objU4);
                    i0Var.j0(5004770);
                    i17 = i12 & 458752;
                    if (i17 == 131072) {
                        z10 = true;
                    } else {
                        z10 = false;
                    }
                    objU5 = i0Var.U();
                    if (z10) {
                        objU5 = new in.swiggy.android.composer.feature.voiceSearch.ui.f(5, function1);
                        i0Var.t0(objU5);
                    } else {
                        objU5 = new in.swiggy.android.composer.feature.voiceSearch.ui.f(5, function1);
                        i0Var.t0(objU5);
                    }
                    i0Var.s(false);
                    coil3.svg.internal.a.a(false, (Function0) objU5, i0Var, 0, 1);
                    k0 k0Var7 = n2.f3607c;
                    i0Var.j0(-1633490746);
                    if ((i12 & 3670016) == 1048576) {
                        z11 = true;
                    } else {
                        z11 = false;
                    }
                    if (i17 == 131072) {
                        z12 = true;
                    } else {
                        z12 = false;
                    }
                    z13 = z11 | z12;
                    objU6 = i0Var.U();
                    if (z13) {
                        objU6 = new in.swiggy.android.composer.feature.voiceSearch.ui.f(6, function1);
                        i0Var.t0(objU6);
                    } else {
                        objU6 = new in.swiggy.android.composer.feature.voiceSearch.ui.f(6, function1);
                        i0Var.t0(objU6);
                    }
                    i0Var.s(false);
                    q qVarI7 = p.i(k0Var7, lVar9, null, false, null, null, (Function0) objU6, 28);
                    u0 u0Var7 = androidx.compose.ui.graphics.i0.b;
                    q qVarD115 = p.d(qVarI7, jC, u0Var7);
                    eVar = androidx.compose.ui.b.n;
                    boolean z1110 = z8;
                    long j10 = jC;
                    a0 a0VarA7 = z.a(androidx.compose.foundation.layout.k.f3588d, eVar, i0Var, 54);
                    iHashCode = Long.hashCode(i0Var.T);
                    androidx.compose.runtime.internal.k kVarM19 = i0Var.m();
                    q qVarD116 = androidx.compose.ui.j.d(i0Var, qVarD115);
                    androidx.compose.ui.node.g.N0.getClass();
                    boolean z1111 = z5;
                    function2 = androidx.compose.ui.node.f.b;
                    i0Var.n0();
                    boolean z26 = z4;
                    if (i0Var.S) {
                        i0Var.l(function2);
                    } else {
                        i0Var.w0();
                    }
                    Function2 function1118 = androidx.compose.ui.node.f.f7797g;
                    androidx.compose.runtime.j.r(i0Var, a0VarA7, function1118);
                    function3 = androidx.compose.ui.node.f.f7796f;
                    androidx.compose.runtime.j.r(i0Var, kVarM19, function3);
                    function4 = androidx.compose.ui.node.f.f7800j;
                    if (i0Var.S) {
                        function5 = function3;
                        if (!Intrinsics.e(i0Var.U(), Integer.valueOf(iHashCode))) {
                        }
                        Function2 function1119 = androidx.compose.ui.node.f.f7794d;
                        androidx.compose.runtime.j.r(i0Var, qVarD116, function1119);
                        n1.a(i0Var, n2.c(n2.e(nVar, 1.0f), 1.0f - f110));
                        i0Var.j0(901425148);
                        if (z6) {
                            i0Var.j0(5004770);
                            if (i17 == 131072) {
                                z17 = true;
                            } else {
                                z17 = false;
                            }
                            objU9 = i0Var.U();
                            if (z17) {
                                objU9 = new in.swiggy.android.composer.feature.voiceSearch.ui.f(7, function1);
                                i0Var.t0(objU9);
                            } else {
                                objU9 = new in.swiggy.android.composer.feature.voiceSearch.ui.f(7, function1);
                                i0Var.t0(objU9);
                            }
                            Function0 function11110 = (Function0) objU9;
                            i0Var.s(false);
                            b1 b1Var13 = new b1(eVar);
                            i0Var.j0(5004770);
                            zI2 = i0Var.i(bVar);
                            objU10 = i0Var.U();
                            if (zI2) {
                                objU10 = new in.swiggy.android.compose.search.result.overlays.g(bVar, 5);
                                i0Var.t0(objU10);
                            } else {
                                objU10 = new in.swiggy.android.compose.search.result.overlays.g(bVar, 5);
                                i0Var.t0(objU10);
                            }
                            i0Var.s(false);
                            f0.h(function11110, p.d(n2.o(androidx.compose.foundation.layout.k.o(n1.f(b1Var13, (Function1) objU10), in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, kotlin.jvm.internal.m.j(i0Var, in.swiggy.android.dls.h.spacing_medium), 7), 44.0f), androidx.compose.ui.graphics.a0.f7014j, androidx.compose.foundation.shape.g.f4514a), false, b.f43994a, i0Var, 24576, 12);
                        }
                        i0Var.s(false);
                        i0Var.j0(5004770);
                        zI = i0Var.i(bVar);
                        objU7 = i0Var.U();
                        if (zI) {
                            objU7 = new in.swiggy.android.compose.search.result.overlays.g(bVar, 6);
                            i0Var.t0(objU7);
                        } else {
                            objU7 = new in.swiggy.android.compose.search.result.overlays.g(bVar, 6);
                            i0Var.t0(objU7);
                        }
                        i0Var.s(false);
                        q qVarThen13 = n1.f(nVar, (Function1) objU7).then(qVarE);
                        i0Var.j0(1849434622);
                        objU8 = i0Var.U();
                        if (objU8 == w0Var) {
                            objU8 = new in.swiggy.android.discovery.utils.cache.c(21);
                            i0Var.t0(objU8);
                        }
                        i0Var.s(false);
                        q qVarK13 = androidx.compose.foundation.layout.z2.k(androidx.compose.foundation.layout.k.o(p.d(androidx.compose.ui.draw.n.a(p.i(qVarThen13, lVar9, null, false, null, null, (Function0) objU8, 28), androidx.compose.foundation.shape.g.d(24.0f, 24.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 12)), androidx.compose.ui.graphics.a0.f7009e, u0Var7), in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, f111, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 13));
                        z0 z0VarD13 = r.d(androidx.compose.ui.b.f6879a, false);
                        iHashCode2 = Long.hashCode(i0Var.T);
                        androidx.compose.runtime.internal.k kVarM110 = i0Var.m();
                        q qVarD117 = androidx.compose.ui.j.d(i0Var, qVarK13);
                        i0Var.n0();
                        if (i0Var.S) {
                            i0Var.l(function2);
                        } else {
                            i0Var.w0();
                        }
                        androidx.compose.runtime.j.r(i0Var, z0VarD13, function1118);
                        androidx.compose.runtime.j.r(i0Var, kVarM110, function5);
                        if (i0Var.S) {
                            w.A(iHashCode2, i0Var, iHashCode2, function4);
                        } else {
                            w.A(iHashCode2, i0Var, iHashCode2, function4);
                        }
                        androidx.compose.runtime.j.r(i0Var, qVarD117, function1119);
                        androidx.compose.runtime.internal.f fVar16 = fVar;
                        fVar16.invoke(androidx.compose.foundation.layout.w.f3660a, Boolean.valueOf(z1110), i0Var, Integer.valueOf(6 | ((i12 >> 18) & 896)));
                        z14 = true;
                        i0Var.s(true);
                        i0Var.s(true);
                        function6 = function1;
                        qVar2 = nVar;
                        f6 = f110;
                        f7 = f111;
                        j3 = j10;
                        z15 = z1111;
                        z16 = z26;
                        fVar2 = fVar16;
                    } else {
                        function5 = function3;
                    }
                    w.A(iHashCode, i0Var, iHashCode, function4);
                    Function2 function11111 = androidx.compose.ui.node.f.f7794d;
                    androidx.compose.runtime.j.r(i0Var, qVarD116, function11111);
                    n1.a(i0Var, n2.c(n2.e(nVar, 1.0f), 1.0f - f110));
                    i0Var.j0(901425148);
                    if (z6) {
                        i0Var.j0(5004770);
                        if (i17 == 131072) {
                            z17 = true;
                        } else {
                            z17 = false;
                        }
                        objU9 = i0Var.U();
                        if (z17) {
                            objU9 = new in.swiggy.android.composer.feature.voiceSearch.ui.f(7, function1);
                            i0Var.t0(objU9);
                        } else {
                            objU9 = new in.swiggy.android.composer.feature.voiceSearch.ui.f(7, function1);
                            i0Var.t0(objU9);
                        }
                        Function0 function11112 = (Function0) objU9;
                        i0Var.s(false);
                        b1 b1Var14 = new b1(eVar);
                        i0Var.j0(5004770);
                        zI2 = i0Var.i(bVar);
                        objU10 = i0Var.U();
                        if (zI2) {
                            objU10 = new in.swiggy.android.compose.search.result.overlays.g(bVar, 5);
                            i0Var.t0(objU10);
                        } else {
                            objU10 = new in.swiggy.android.compose.search.result.overlays.g(bVar, 5);
                            i0Var.t0(objU10);
                        }
                        i0Var.s(false);
                        f0.h(function11112, p.d(n2.o(androidx.compose.foundation.layout.k.o(n1.f(b1Var14, (Function1) objU10), in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, kotlin.jvm.internal.m.j(i0Var, in.swiggy.android.dls.h.spacing_medium), 7), 44.0f), androidx.compose.ui.graphics.a0.f7014j, androidx.compose.foundation.shape.g.f4514a), false, b.f43994a, i0Var, 24576, 12);
                    }
                    i0Var.s(false);
                    i0Var.j0(5004770);
                    zI = i0Var.i(bVar);
                    objU7 = i0Var.U();
                    if (zI) {
                        objU7 = new in.swiggy.android.compose.search.result.overlays.g(bVar, 6);
                        i0Var.t0(objU7);
                    } else {
                        objU7 = new in.swiggy.android.compose.search.result.overlays.g(bVar, 6);
                        i0Var.t0(objU7);
                    }
                    i0Var.s(false);
                    q qVarThen14 = n1.f(nVar, (Function1) objU7).then(qVarE);
                    i0Var.j0(1849434622);
                    objU8 = i0Var.U();
                    if (objU8 == w0Var) {
                        objU8 = new in.swiggy.android.discovery.utils.cache.c(21);
                        i0Var.t0(objU8);
                    }
                    i0Var.s(false);
                    q qVarK14 = androidx.compose.foundation.layout.z2.k(androidx.compose.foundation.layout.k.o(p.d(androidx.compose.ui.draw.n.a(p.i(qVarThen14, lVar9, null, false, null, null, (Function0) objU8, 28), androidx.compose.foundation.shape.g.d(24.0f, 24.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 12)), androidx.compose.ui.graphics.a0.f7009e, u0Var7), in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, f111, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 13));
                    z0 z0VarD14 = r.d(androidx.compose.ui.b.f6879a, false);
                    iHashCode2 = Long.hashCode(i0Var.T);
                    androidx.compose.runtime.internal.k kVarM111 = i0Var.m();
                    q qVarD118 = androidx.compose.ui.j.d(i0Var, qVarK14);
                    i0Var.n0();
                    if (i0Var.S) {
                        i0Var.l(function2);
                    } else {
                        i0Var.w0();
                    }
                    androidx.compose.runtime.j.r(i0Var, z0VarD14, function1118);
                    androidx.compose.runtime.j.r(i0Var, kVarM111, function5);
                    if (i0Var.S) {
                        w.A(iHashCode2, i0Var, iHashCode2, function4);
                    } else {
                        w.A(iHashCode2, i0Var, iHashCode2, function4);
                    }
                    androidx.compose.runtime.j.r(i0Var, qVarD118, function11111);
                    androidx.compose.runtime.internal.f fVar17 = fVar;
                    fVar17.invoke(androidx.compose.foundation.layout.w.f3660a, Boolean.valueOf(z1110), i0Var, Integer.valueOf(6 | ((i12 >> 18) & 896)));
                    z14 = true;
                    i0Var.s(true);
                    i0Var.s(true);
                    function6 = function1;
                    qVar2 = nVar;
                    f6 = f110;
                    f7 = f111;
                    j3 = j10;
                    z15 = z1111;
                    z16 = z26;
                    fVar2 = fVar17;
                }
                y1VarW = i0Var.w();
                if (y1VarW != null) {
                    y1VarW.f6839d = new Function2() { // from class: in.swiggy.android.dls.bottomhalfcards.g
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            ((Integer) obj2).getClass();
                            h.a(qVar2, f6, j3, f7, z16, function6, z14, z15, fVar2, (m) obj, androidx.compose.runtime.j.t(i2 | 1), i3);
                            return Unit.f87273a;
                        }
                    };
                }
            }
            i19 |= 384;
            jC = j2;
            i6 = i3 & 8;
            if (i6 != 0) {
                if ((i2 & 3072) == 0) {
                    f5 = f3;
                    if (i0Var.d(f5)) {
                        i7 = Barcode.FORMAT_PDF417;
                    } else {
                        i7 = 1024;
                    }
                    i19 |= i7;
                }
                i8 = i3 & 16;
                if (i8 != 0) {
                    if ((i2 & 24576) == 0) {
                        z4 = z;
                        if (i0Var.h(z4)) {
                            i9 = 16384;
                        } else {
                            i9 = 8192;
                        }
                        i19 |= i9;
                    }
                    i10 = i3 & 32;
                    if (i10 != 0) {
                        i19 |= 196608;
                        function1 = function0;
                    } else {
                        function1 = function0;
                        if ((i2 & 196608) == 0) {
                            if (i0Var.i(function1)) {
                                i11 = 131072;
                            } else {
                                i11 = Streams.DEFAULT_BUFFER_SIZE;
                            }
                            i19 |= i11;
                        }
                    }
                    i12 = i19 | 1572864;
                    i13 = i19;
                    i14 = i3 & 128;
                    if (i14 != 0) {
                        i12 = i13 | 14155776;
                    } else if ((i2 & 12582912) == 0) {
                        if (i0Var.h(z3)) {
                            i15 = 8388608;
                        } else {
                            i15 = 4194304;
                        }
                        i12 |= i15;
                    }
                    if ((i2 & 100663296) == 0) {
                        if (i0Var.i(fVar3)) {
                            i18 = 67108864;
                        } else {
                            i18 = 33554432;
                        }
                        i12 |= i18;
                    }
                    if ((i12 & 38347923) == 38347922) {
                        if (i20 != 0) {
                            f4 = 0.8f;
                        }
                        if (i4 != 0) {
                            jC = androidx.compose.ui.graphics.i0.c(3003121664L);
                        }
                        if (i6 != 0) {
                            f5 = 24.0f;
                        }
                        if (i8 != 0) {
                            z4 = true;
                        }
                        if (i10 != 0) {
                            function1 = null;
                        }
                        if (i14 != 0) {
                            z5 = false;
                        } else {
                            z5 = z3;
                        }
                        i0Var.j0(1849434622);
                        objU = i0Var.U();
                        w0Var = androidx.compose.runtime.l.f6605a;
                        if (objU == w0Var) {
                            objU = androidx.camera.camera2.internal.l.e(i0Var);
                        }
                        androidx.compose.foundation.interaction.l lVar10 = (androidx.compose.foundation.interaction.l) objU;
                        i0Var.s(false);
                        if (function1 != null) {
                            z6 = true;
                        } else {
                            z6 = false;
                        }
                        z2 z2Var8 = AndroidCompositionLocals_androidKt.b;
                        applicationContext = ((Context) i0Var.k(z2Var8)).getApplicationContext();
                        if (applicationContext instanceof l) {
                            lVar = (l) applicationContext;
                        } else {
                            lVar = null;
                        }
                        if (lVar != null) {
                            aVar = ((CommonAppApplication) lVar).v;
                            if (aVar == null) {
                                Intrinsics.l("remoteConfig");
                                throw null;
                            }
                            zA = ((in.swiggy.android.config.c) ((in.swiggy.android.commoninterfaces.e) aVar.get())).a("enable_dls_halfcard_compose", false);
                        } else {
                            zA = false;
                        }
                        applicationContext2 = ((Context) i0Var.k(z2Var8)).getApplicationContext();
                        if (applicationContext2 instanceof l) {
                            lVar2 = (l) applicationContext2;
                        } else {
                            lVar2 = null;
                        }
                        if (lVar2 != null) {
                            z7 = true;
                        } else {
                            z7 = false;
                        }
                        if (zA) {
                            z8 = false;
                        } else {
                            z8 = false;
                        }
                        float fJ8 = kotlin.jvm.internal.m.j(i0Var, in.swiggy.android.dls.h.half_card_max_width);
                        androidx.compose.ui.unit.d dVar8 = (androidx.compose.ui.unit.d) i0Var.k(i1.f8066h);
                        float f112 = f4;
                        v1Var = (v1) ((v2) i0Var.k(i1.u));
                        float f113 = f5;
                        if (v1Var.b == null) {
                            function7 = v1Var.f8150a;
                            if (function7 != null) {
                                k1Var = k1.f8076c;
                            } else {
                                k1Var = k1.f8076c;
                            }
                            v1Var.b = t.p(k1Var);
                            v1Var.f8150a = null;
                        }
                        h1 h1Var8 = v1Var.b;
                        h1Var8.getClass();
                        i16 = (int) (((k1) ((w2) h1Var8).getValue()).f8077a >> 32);
                        iS = dVar8.S(fJ8);
                        i0Var.j0(-1224400529);
                        boolean zE8 = i0Var.e(i16) | i0Var.e(iS);
                        if ((i12 & 29360128) == 8388608) {
                            z9 = true;
                        } else {
                            z9 = false;
                        }
                        zH = zE8 | z9 | i0Var.h(z7);
                        objU2 = i0Var.U();
                        if (zH) {
                            if (i16 <= 0) {
                                iS = 0;
                            } else if (z5) {
                                iS = kotlin.math.c.b(i16 * 0.6f);
                            } else if (z7) {
                                iS = i16;
                            } else {
                                iS = i16;
                            }
                            objU2 = Integer.valueOf(iS);
                            i0Var.t0(objU2);
                        } else {
                            if (i16 <= 0) {
                                iS = 0;
                            } else if (z5) {
                                iS = kotlin.math.c.b(i16 * 0.6f);
                            } else if (z7) {
                                iS = i16;
                            } else {
                                iS = i16;
                            }
                            objU2 = Integer.valueOf(iS);
                            i0Var.t0(objU2);
                        }
                        iIntValue = ((Number) objU2).intValue();
                        i0Var.s(false);
                        nVar = n.b;
                        if (1 <= iIntValue) {
                            qVarE = n2.e(nVar, 1.0f);
                        } else {
                            qVarE = n2.e(nVar, 1.0f);
                        }
                        i0Var.j0(1956905490);
                        fN0 = dVar8.n0(((Resources) i0Var.k(AndroidCompositionLocals_androidKt.f7933c)).getDisplayMetrics().heightPixels);
                        i0Var.s(false);
                        i0Var.j0(1849434622);
                        objU3 = i0Var.U();
                        if (objU3 == w0Var) {
                            objU3 = androidx.compose.animation.core.c.a(fN0);
                            i0Var.t0(objU3);
                        }
                        bVar = (androidx.compose.animation.core.b) objU3;
                        i0Var.s(false);
                        Unit unit8 = Unit.f87273a;
                        i0Var.j0(-1633490746);
                        zH2 = i0Var.h(z8) | i0Var.i(bVar);
                        objU4 = i0Var.U();
                        if (zH2) {
                            objU4 = new DlsHalfCard$DlsHalfCard$1$1(bVar, null, z8);
                            i0Var.t0(objU4);
                        } else {
                            objU4 = new DlsHalfCard$DlsHalfCard$1$1(bVar, null, z8);
                            i0Var.t0(objU4);
                        }
                        i0Var.s(false);
                        androidx.compose.runtime.j.g(i0Var, unit8, (Function2) objU4);
                        i0Var.j0(5004770);
                        i17 = i12 & 458752;
                        if (i17 == 131072) {
                            z10 = true;
                        } else {
                            z10 = false;
                        }
                        objU5 = i0Var.U();
                        if (z10) {
                            objU5 = new in.swiggy.android.composer.feature.voiceSearch.ui.f(5, function1);
                            i0Var.t0(objU5);
                        } else {
                            objU5 = new in.swiggy.android.composer.feature.voiceSearch.ui.f(5, function1);
                            i0Var.t0(objU5);
                        }
                        i0Var.s(false);
                        coil3.svg.internal.a.a(false, (Function0) objU5, i0Var, 0, 1);
                        k0 k0Var8 = n2.f3607c;
                        i0Var.j0(-1633490746);
                        if ((i12 & 3670016) == 1048576) {
                            z11 = true;
                        } else {
                            z11 = false;
                        }
                        if (i17 == 131072) {
                            z12 = true;
                        } else {
                            z12 = false;
                        }
                        z13 = z11 | z12;
                        objU6 = i0Var.U();
                        if (z13) {
                            objU6 = new in.swiggy.android.composer.feature.voiceSearch.ui.f(6, function1);
                            i0Var.t0(objU6);
                        } else {
                            objU6 = new in.swiggy.android.composer.feature.voiceSearch.ui.f(6, function1);
                            i0Var.t0(objU6);
                        }
                        i0Var.s(false);
                        q qVarI8 = p.i(k0Var8, lVar10, null, false, null, null, (Function0) objU6, 28);
                        u0 u0Var8 = androidx.compose.ui.graphics.i0.b;
                        q qVarD119 = p.d(qVarI8, jC, u0Var8);
                        eVar = androidx.compose.ui.b.n;
                        boolean z1112 = z8;
                        long j11 = jC;
                        a0 a0VarA8 = z.a(androidx.compose.foundation.layout.k.f3588d, eVar, i0Var, 54);
                        iHashCode = Long.hashCode(i0Var.T);
                        androidx.compose.runtime.internal.k kVarM112 = i0Var.m();
                        q qVarD1110 = androidx.compose.ui.j.d(i0Var, qVarD119);
                        androidx.compose.ui.node.g.N0.getClass();
                        boolean z1113 = z5;
                        function2 = androidx.compose.ui.node.f.b;
                        i0Var.n0();
                        boolean z27 = z4;
                        if (i0Var.S) {
                            i0Var.l(function2);
                        } else {
                            i0Var.w0();
                        }
                        Function2 function11113 = androidx.compose.ui.node.f.f7797g;
                        androidx.compose.runtime.j.r(i0Var, a0VarA8, function11113);
                        function3 = androidx.compose.ui.node.f.f7796f;
                        androidx.compose.runtime.j.r(i0Var, kVarM112, function3);
                        function4 = androidx.compose.ui.node.f.f7800j;
                        if (i0Var.S) {
                            function5 = function3;
                            if (!Intrinsics.e(i0Var.U(), Integer.valueOf(iHashCode))) {
                            }
                            Function2 function11114 = androidx.compose.ui.node.f.f7794d;
                            androidx.compose.runtime.j.r(i0Var, qVarD1110, function11114);
                            n1.a(i0Var, n2.c(n2.e(nVar, 1.0f), 1.0f - f112));
                            i0Var.j0(901425148);
                            if (z6) {
                                i0Var.j0(5004770);
                                if (i17 == 131072) {
                                    z17 = true;
                                } else {
                                    z17 = false;
                                }
                                objU9 = i0Var.U();
                                if (z17) {
                                    objU9 = new in.swiggy.android.composer.feature.voiceSearch.ui.f(7, function1);
                                    i0Var.t0(objU9);
                                } else {
                                    objU9 = new in.swiggy.android.composer.feature.voiceSearch.ui.f(7, function1);
                                    i0Var.t0(objU9);
                                }
                                Function0 function11115 = (Function0) objU9;
                                i0Var.s(false);
                                b1 b1Var15 = new b1(eVar);
                                i0Var.j0(5004770);
                                zI2 = i0Var.i(bVar);
                                objU10 = i0Var.U();
                                if (zI2) {
                                    objU10 = new in.swiggy.android.compose.search.result.overlays.g(bVar, 5);
                                    i0Var.t0(objU10);
                                } else {
                                    objU10 = new in.swiggy.android.compose.search.result.overlays.g(bVar, 5);
                                    i0Var.t0(objU10);
                                }
                                i0Var.s(false);
                                f0.h(function11115, p.d(n2.o(androidx.compose.foundation.layout.k.o(n1.f(b1Var15, (Function1) objU10), in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, kotlin.jvm.internal.m.j(i0Var, in.swiggy.android.dls.h.spacing_medium), 7), 44.0f), androidx.compose.ui.graphics.a0.f7014j, androidx.compose.foundation.shape.g.f4514a), false, b.f43994a, i0Var, 24576, 12);
                            }
                            i0Var.s(false);
                            i0Var.j0(5004770);
                            zI = i0Var.i(bVar);
                            objU7 = i0Var.U();
                            if (zI) {
                                objU7 = new in.swiggy.android.compose.search.result.overlays.g(bVar, 6);
                                i0Var.t0(objU7);
                            } else {
                                objU7 = new in.swiggy.android.compose.search.result.overlays.g(bVar, 6);
                                i0Var.t0(objU7);
                            }
                            i0Var.s(false);
                            q qVarThen15 = n1.f(nVar, (Function1) objU7).then(qVarE);
                            i0Var.j0(1849434622);
                            objU8 = i0Var.U();
                            if (objU8 == w0Var) {
                                objU8 = new in.swiggy.android.discovery.utils.cache.c(21);
                                i0Var.t0(objU8);
                            }
                            i0Var.s(false);
                            q qVarK15 = androidx.compose.foundation.layout.z2.k(androidx.compose.foundation.layout.k.o(p.d(androidx.compose.ui.draw.n.a(p.i(qVarThen15, lVar10, null, false, null, null, (Function0) objU8, 28), androidx.compose.foundation.shape.g.d(24.0f, 24.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 12)), androidx.compose.ui.graphics.a0.f7009e, u0Var8), in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, f113, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 13));
                            z0 z0VarD15 = r.d(androidx.compose.ui.b.f6879a, false);
                            iHashCode2 = Long.hashCode(i0Var.T);
                            androidx.compose.runtime.internal.k kVarM113 = i0Var.m();
                            q qVarD1111 = androidx.compose.ui.j.d(i0Var, qVarK15);
                            i0Var.n0();
                            if (i0Var.S) {
                                i0Var.l(function2);
                            } else {
                                i0Var.w0();
                            }
                            androidx.compose.runtime.j.r(i0Var, z0VarD15, function11113);
                            androidx.compose.runtime.j.r(i0Var, kVarM113, function5);
                            if (i0Var.S) {
                                w.A(iHashCode2, i0Var, iHashCode2, function4);
                            } else {
                                w.A(iHashCode2, i0Var, iHashCode2, function4);
                            }
                            androidx.compose.runtime.j.r(i0Var, qVarD1111, function11114);
                            androidx.compose.runtime.internal.f fVar18 = fVar;
                            fVar18.invoke(androidx.compose.foundation.layout.w.f3660a, Boolean.valueOf(z1112), i0Var, Integer.valueOf(6 | ((i12 >> 18) & 896)));
                            z14 = true;
                            i0Var.s(true);
                            i0Var.s(true);
                            function6 = function1;
                            qVar2 = nVar;
                            f6 = f112;
                            f7 = f113;
                            j3 = j11;
                            z15 = z1113;
                            z16 = z27;
                            fVar2 = fVar18;
                        } else {
                            function5 = function3;
                        }
                        w.A(iHashCode, i0Var, iHashCode, function4);
                        Function2 function11116 = androidx.compose.ui.node.f.f7794d;
                        androidx.compose.runtime.j.r(i0Var, qVarD1110, function11116);
                        n1.a(i0Var, n2.c(n2.e(nVar, 1.0f), 1.0f - f112));
                        i0Var.j0(901425148);
                        if (z6) {
                            i0Var.j0(5004770);
                            if (i17 == 131072) {
                                z17 = true;
                            } else {
                                z17 = false;
                            }
                            objU9 = i0Var.U();
                            if (z17) {
                                objU9 = new in.swiggy.android.composer.feature.voiceSearch.ui.f(7, function1);
                                i0Var.t0(objU9);
                            } else {
                                objU9 = new in.swiggy.android.composer.feature.voiceSearch.ui.f(7, function1);
                                i0Var.t0(objU9);
                            }
                            Function0 function11117 = (Function0) objU9;
                            i0Var.s(false);
                            b1 b1Var16 = new b1(eVar);
                            i0Var.j0(5004770);
                            zI2 = i0Var.i(bVar);
                            objU10 = i0Var.U();
                            if (zI2) {
                                objU10 = new in.swiggy.android.compose.search.result.overlays.g(bVar, 5);
                                i0Var.t0(objU10);
                            } else {
                                objU10 = new in.swiggy.android.compose.search.result.overlays.g(bVar, 5);
                                i0Var.t0(objU10);
                            }
                            i0Var.s(false);
                            f0.h(function11117, p.d(n2.o(androidx.compose.foundation.layout.k.o(n1.f(b1Var16, (Function1) objU10), in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, kotlin.jvm.internal.m.j(i0Var, in.swiggy.android.dls.h.spacing_medium), 7), 44.0f), androidx.compose.ui.graphics.a0.f7014j, androidx.compose.foundation.shape.g.f4514a), false, b.f43994a, i0Var, 24576, 12);
                        }
                        i0Var.s(false);
                        i0Var.j0(5004770);
                        zI = i0Var.i(bVar);
                        objU7 = i0Var.U();
                        if (zI) {
                            objU7 = new in.swiggy.android.compose.search.result.overlays.g(bVar, 6);
                            i0Var.t0(objU7);
                        } else {
                            objU7 = new in.swiggy.android.compose.search.result.overlays.g(bVar, 6);
                            i0Var.t0(objU7);
                        }
                        i0Var.s(false);
                        q qVarThen16 = n1.f(nVar, (Function1) objU7).then(qVarE);
                        i0Var.j0(1849434622);
                        objU8 = i0Var.U();
                        if (objU8 == w0Var) {
                            objU8 = new in.swiggy.android.discovery.utils.cache.c(21);
                            i0Var.t0(objU8);
                        }
                        i0Var.s(false);
                        q qVarK16 = androidx.compose.foundation.layout.z2.k(androidx.compose.foundation.layout.k.o(p.d(androidx.compose.ui.draw.n.a(p.i(qVarThen16, lVar10, null, false, null, null, (Function0) objU8, 28), androidx.compose.foundation.shape.g.d(24.0f, 24.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 12)), androidx.compose.ui.graphics.a0.f7009e, u0Var8), in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, f113, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 13));
                        z0 z0VarD16 = r.d(androidx.compose.ui.b.f6879a, false);
                        iHashCode2 = Long.hashCode(i0Var.T);
                        androidx.compose.runtime.internal.k kVarM114 = i0Var.m();
                        q qVarD1112 = androidx.compose.ui.j.d(i0Var, qVarK16);
                        i0Var.n0();
                        if (i0Var.S) {
                            i0Var.l(function2);
                        } else {
                            i0Var.w0();
                        }
                        androidx.compose.runtime.j.r(i0Var, z0VarD16, function11113);
                        androidx.compose.runtime.j.r(i0Var, kVarM114, function5);
                        if (i0Var.S) {
                            w.A(iHashCode2, i0Var, iHashCode2, function4);
                        } else {
                            w.A(iHashCode2, i0Var, iHashCode2, function4);
                        }
                        androidx.compose.runtime.j.r(i0Var, qVarD1112, function11116);
                        androidx.compose.runtime.internal.f fVar19 = fVar;
                        fVar19.invoke(androidx.compose.foundation.layout.w.f3660a, Boolean.valueOf(z1112), i0Var, Integer.valueOf(6 | ((i12 >> 18) & 896)));
                        z14 = true;
                        i0Var.s(true);
                        i0Var.s(true);
                        function6 = function1;
                        qVar2 = nVar;
                        f6 = f112;
                        f7 = f113;
                        j3 = j11;
                        z15 = z1113;
                        z16 = z27;
                        fVar2 = fVar19;
                    } else {
                        if (i20 != 0) {
                            f4 = 0.8f;
                        }
                        if (i4 != 0) {
                            jC = androidx.compose.ui.graphics.i0.c(3003121664L);
                        }
                        if (i6 != 0) {
                            f5 = 24.0f;
                        }
                        if (i8 != 0) {
                            z4 = true;
                        }
                        if (i10 != 0) {
                            function1 = null;
                        }
                        if (i14 != 0) {
                            z5 = false;
                        } else {
                            z5 = z3;
                        }
                        i0Var.j0(1849434622);
                        objU = i0Var.U();
                        w0Var = androidx.compose.runtime.l.f6605a;
                        if (objU == w0Var) {
                            objU = androidx.camera.camera2.internal.l.e(i0Var);
                        }
                        androidx.compose.foundation.interaction.l lVar11 = (androidx.compose.foundation.interaction.l) objU;
                        i0Var.s(false);
                        if (function1 != null) {
                            z6 = true;
                        } else {
                            z6 = false;
                        }
                        z2 z2Var9 = AndroidCompositionLocals_androidKt.b;
                        applicationContext = ((Context) i0Var.k(z2Var9)).getApplicationContext();
                        if (applicationContext instanceof l) {
                            lVar = (l) applicationContext;
                        } else {
                            lVar = null;
                        }
                        if (lVar != null) {
                            aVar = ((CommonAppApplication) lVar).v;
                            if (aVar == null) {
                                Intrinsics.l("remoteConfig");
                                throw null;
                            }
                            zA = ((in.swiggy.android.config.c) ((in.swiggy.android.commoninterfaces.e) aVar.get())).a("enable_dls_halfcard_compose", false);
                        } else {
                            zA = false;
                        }
                        applicationContext2 = ((Context) i0Var.k(z2Var9)).getApplicationContext();
                        if (applicationContext2 instanceof l) {
                            lVar2 = (l) applicationContext2;
                        } else {
                            lVar2 = null;
                        }
                        if (lVar2 != null) {
                            z7 = true;
                        } else {
                            z7 = false;
                        }
                        if (zA) {
                            z8 = false;
                        } else {
                            z8 = false;
                        }
                        float fJ9 = kotlin.jvm.internal.m.j(i0Var, in.swiggy.android.dls.h.half_card_max_width);
                        androidx.compose.ui.unit.d dVar9 = (androidx.compose.ui.unit.d) i0Var.k(i1.f8066h);
                        float f114 = f4;
                        v1Var = (v1) ((v2) i0Var.k(i1.u));
                        float f115 = f5;
                        if (v1Var.b == null) {
                            function7 = v1Var.f8150a;
                            if (function7 != null) {
                                k1Var = k1.f8076c;
                            } else {
                                k1Var = k1.f8076c;
                            }
                            v1Var.b = t.p(k1Var);
                            v1Var.f8150a = null;
                        }
                        h1 h1Var9 = v1Var.b;
                        h1Var9.getClass();
                        i16 = (int) (((k1) ((w2) h1Var9).getValue()).f8077a >> 32);
                        iS = dVar9.S(fJ9);
                        i0Var.j0(-1224400529);
                        boolean zE9 = i0Var.e(i16) | i0Var.e(iS);
                        if ((i12 & 29360128) == 8388608) {
                            z9 = true;
                        } else {
                            z9 = false;
                        }
                        zH = zE9 | z9 | i0Var.h(z7);
                        objU2 = i0Var.U();
                        if (zH) {
                            if (i16 <= 0) {
                                iS = 0;
                            } else if (z5) {
                                iS = kotlin.math.c.b(i16 * 0.6f);
                            } else if (z7) {
                                iS = i16;
                            } else {
                                iS = i16;
                            }
                            objU2 = Integer.valueOf(iS);
                            i0Var.t0(objU2);
                        } else {
                            if (i16 <= 0) {
                                iS = 0;
                            } else if (z5) {
                                iS = kotlin.math.c.b(i16 * 0.6f);
                            } else if (z7) {
                                iS = i16;
                            } else {
                                iS = i16;
                            }
                            objU2 = Integer.valueOf(iS);
                            i0Var.t0(objU2);
                        }
                        iIntValue = ((Number) objU2).intValue();
                        i0Var.s(false);
                        nVar = n.b;
                        if (1 <= iIntValue) {
                            qVarE = n2.e(nVar, 1.0f);
                        } else {
                            qVarE = n2.e(nVar, 1.0f);
                        }
                        i0Var.j0(1956905490);
                        fN0 = dVar9.n0(((Resources) i0Var.k(AndroidCompositionLocals_androidKt.f7933c)).getDisplayMetrics().heightPixels);
                        i0Var.s(false);
                        i0Var.j0(1849434622);
                        objU3 = i0Var.U();
                        if (objU3 == w0Var) {
                            objU3 = androidx.compose.animation.core.c.a(fN0);
                            i0Var.t0(objU3);
                        }
                        bVar = (androidx.compose.animation.core.b) objU3;
                        i0Var.s(false);
                        Unit unit9 = Unit.f87273a;
                        i0Var.j0(-1633490746);
                        zH2 = i0Var.h(z8) | i0Var.i(bVar);
                        objU4 = i0Var.U();
                        if (zH2) {
                            objU4 = new DlsHalfCard$DlsHalfCard$1$1(bVar, null, z8);
                            i0Var.t0(objU4);
                        } else {
                            objU4 = new DlsHalfCard$DlsHalfCard$1$1(bVar, null, z8);
                            i0Var.t0(objU4);
                        }
                        i0Var.s(false);
                        androidx.compose.runtime.j.g(i0Var, unit9, (Function2) objU4);
                        i0Var.j0(5004770);
                        i17 = i12 & 458752;
                        if (i17 == 131072) {
                            z10 = true;
                        } else {
                            z10 = false;
                        }
                        objU5 = i0Var.U();
                        if (z10) {
                            objU5 = new in.swiggy.android.composer.feature.voiceSearch.ui.f(5, function1);
                            i0Var.t0(objU5);
                        } else {
                            objU5 = new in.swiggy.android.composer.feature.voiceSearch.ui.f(5, function1);
                            i0Var.t0(objU5);
                        }
                        i0Var.s(false);
                        coil3.svg.internal.a.a(false, (Function0) objU5, i0Var, 0, 1);
                        k0 k0Var9 = n2.f3607c;
                        i0Var.j0(-1633490746);
                        if ((i12 & 3670016) == 1048576) {
                            z11 = true;
                        } else {
                            z11 = false;
                        }
                        if (i17 == 131072) {
                            z12 = true;
                        } else {
                            z12 = false;
                        }
                        z13 = z11 | z12;
                        objU6 = i0Var.U();
                        if (z13) {
                            objU6 = new in.swiggy.android.composer.feature.voiceSearch.ui.f(6, function1);
                            i0Var.t0(objU6);
                        } else {
                            objU6 = new in.swiggy.android.composer.feature.voiceSearch.ui.f(6, function1);
                            i0Var.t0(objU6);
                        }
                        i0Var.s(false);
                        q qVarI9 = p.i(k0Var9, lVar11, null, false, null, null, (Function0) objU6, 28);
                        u0 u0Var9 = androidx.compose.ui.graphics.i0.b;
                        q qVarD1113 = p.d(qVarI9, jC, u0Var9);
                        eVar = androidx.compose.ui.b.n;
                        boolean z1114 = z8;
                        long j12 = jC;
                        a0 a0VarA9 = z.a(androidx.compose.foundation.layout.k.f3588d, eVar, i0Var, 54);
                        iHashCode = Long.hashCode(i0Var.T);
                        androidx.compose.runtime.internal.k kVarM115 = i0Var.m();
                        q qVarD1114 = androidx.compose.ui.j.d(i0Var, qVarD1113);
                        androidx.compose.ui.node.g.N0.getClass();
                        boolean z1115 = z5;
                        function2 = androidx.compose.ui.node.f.b;
                        i0Var.n0();
                        boolean z28 = z4;
                        if (i0Var.S) {
                            i0Var.l(function2);
                        } else {
                            i0Var.w0();
                        }
                        Function2 function11118 = androidx.compose.ui.node.f.f7797g;
                        androidx.compose.runtime.j.r(i0Var, a0VarA9, function11118);
                        function3 = androidx.compose.ui.node.f.f7796f;
                        androidx.compose.runtime.j.r(i0Var, kVarM115, function3);
                        function4 = androidx.compose.ui.node.f.f7800j;
                        if (i0Var.S) {
                            function5 = function3;
                            if (!Intrinsics.e(i0Var.U(), Integer.valueOf(iHashCode))) {
                            }
                            Function2 function11119 = androidx.compose.ui.node.f.f7794d;
                            androidx.compose.runtime.j.r(i0Var, qVarD1114, function11119);
                            n1.a(i0Var, n2.c(n2.e(nVar, 1.0f), 1.0f - f114));
                            i0Var.j0(901425148);
                            if (z6) {
                                i0Var.j0(5004770);
                                if (i17 == 131072) {
                                    z17 = true;
                                } else {
                                    z17 = false;
                                }
                                objU9 = i0Var.U();
                                if (z17) {
                                    objU9 = new in.swiggy.android.composer.feature.voiceSearch.ui.f(7, function1);
                                    i0Var.t0(objU9);
                                } else {
                                    objU9 = new in.swiggy.android.composer.feature.voiceSearch.ui.f(7, function1);
                                    i0Var.t0(objU9);
                                }
                                Function0 function111110 = (Function0) objU9;
                                i0Var.s(false);
                                b1 b1Var17 = new b1(eVar);
                                i0Var.j0(5004770);
                                zI2 = i0Var.i(bVar);
                                objU10 = i0Var.U();
                                if (zI2) {
                                    objU10 = new in.swiggy.android.compose.search.result.overlays.g(bVar, 5);
                                    i0Var.t0(objU10);
                                } else {
                                    objU10 = new in.swiggy.android.compose.search.result.overlays.g(bVar, 5);
                                    i0Var.t0(objU10);
                                }
                                i0Var.s(false);
                                f0.h(function111110, p.d(n2.o(androidx.compose.foundation.layout.k.o(n1.f(b1Var17, (Function1) objU10), in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, kotlin.jvm.internal.m.j(i0Var, in.swiggy.android.dls.h.spacing_medium), 7), 44.0f), androidx.compose.ui.graphics.a0.f7014j, androidx.compose.foundation.shape.g.f4514a), false, b.f43994a, i0Var, 24576, 12);
                            }
                            i0Var.s(false);
                            i0Var.j0(5004770);
                            zI = i0Var.i(bVar);
                            objU7 = i0Var.U();
                            if (zI) {
                                objU7 = new in.swiggy.android.compose.search.result.overlays.g(bVar, 6);
                                i0Var.t0(objU7);
                            } else {
                                objU7 = new in.swiggy.android.compose.search.result.overlays.g(bVar, 6);
                                i0Var.t0(objU7);
                            }
                            i0Var.s(false);
                            q qVarThen17 = n1.f(nVar, (Function1) objU7).then(qVarE);
                            i0Var.j0(1849434622);
                            objU8 = i0Var.U();
                            if (objU8 == w0Var) {
                                objU8 = new in.swiggy.android.discovery.utils.cache.c(21);
                                i0Var.t0(objU8);
                            }
                            i0Var.s(false);
                            q qVarK17 = androidx.compose.foundation.layout.z2.k(androidx.compose.foundation.layout.k.o(p.d(androidx.compose.ui.draw.n.a(p.i(qVarThen17, lVar11, null, false, null, null, (Function0) objU8, 28), androidx.compose.foundation.shape.g.d(24.0f, 24.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 12)), androidx.compose.ui.graphics.a0.f7009e, u0Var9), in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, f115, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 13));
                            z0 z0VarD17 = r.d(androidx.compose.ui.b.f6879a, false);
                            iHashCode2 = Long.hashCode(i0Var.T);
                            androidx.compose.runtime.internal.k kVarM116 = i0Var.m();
                            q qVarD1115 = androidx.compose.ui.j.d(i0Var, qVarK17);
                            i0Var.n0();
                            if (i0Var.S) {
                                i0Var.l(function2);
                            } else {
                                i0Var.w0();
                            }
                            androidx.compose.runtime.j.r(i0Var, z0VarD17, function11118);
                            androidx.compose.runtime.j.r(i0Var, kVarM116, function5);
                            if (i0Var.S) {
                                w.A(iHashCode2, i0Var, iHashCode2, function4);
                            } else {
                                w.A(iHashCode2, i0Var, iHashCode2, function4);
                            }
                            androidx.compose.runtime.j.r(i0Var, qVarD1115, function11119);
                            androidx.compose.runtime.internal.f fVar110 = fVar;
                            fVar110.invoke(androidx.compose.foundation.layout.w.f3660a, Boolean.valueOf(z1114), i0Var, Integer.valueOf(6 | ((i12 >> 18) & 896)));
                            z14 = true;
                            i0Var.s(true);
                            i0Var.s(true);
                            function6 = function1;
                            qVar2 = nVar;
                            f6 = f114;
                            f7 = f115;
                            j3 = j12;
                            z15 = z1115;
                            z16 = z28;
                            fVar2 = fVar110;
                        } else {
                            function5 = function3;
                        }
                        w.A(iHashCode, i0Var, iHashCode, function4);
                        Function2 function111111 = androidx.compose.ui.node.f.f7794d;
                        androidx.compose.runtime.j.r(i0Var, qVarD1114, function111111);
                        n1.a(i0Var, n2.c(n2.e(nVar, 1.0f), 1.0f - f114));
                        i0Var.j0(901425148);
                        if (z6) {
                            i0Var.j0(5004770);
                            if (i17 == 131072) {
                                z17 = true;
                            } else {
                                z17 = false;
                            }
                            objU9 = i0Var.U();
                            if (z17) {
                                objU9 = new in.swiggy.android.composer.feature.voiceSearch.ui.f(7, function1);
                                i0Var.t0(objU9);
                            } else {
                                objU9 = new in.swiggy.android.composer.feature.voiceSearch.ui.f(7, function1);
                                i0Var.t0(objU9);
                            }
                            Function0 function111112 = (Function0) objU9;
                            i0Var.s(false);
                            b1 b1Var18 = new b1(eVar);
                            i0Var.j0(5004770);
                            zI2 = i0Var.i(bVar);
                            objU10 = i0Var.U();
                            if (zI2) {
                                objU10 = new in.swiggy.android.compose.search.result.overlays.g(bVar, 5);
                                i0Var.t0(objU10);
                            } else {
                                objU10 = new in.swiggy.android.compose.search.result.overlays.g(bVar, 5);
                                i0Var.t0(objU10);
                            }
                            i0Var.s(false);
                            f0.h(function111112, p.d(n2.o(androidx.compose.foundation.layout.k.o(n1.f(b1Var18, (Function1) objU10), in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, kotlin.jvm.internal.m.j(i0Var, in.swiggy.android.dls.h.spacing_medium), 7), 44.0f), androidx.compose.ui.graphics.a0.f7014j, androidx.compose.foundation.shape.g.f4514a), false, b.f43994a, i0Var, 24576, 12);
                        }
                        i0Var.s(false);
                        i0Var.j0(5004770);
                        zI = i0Var.i(bVar);
                        objU7 = i0Var.U();
                        if (zI) {
                            objU7 = new in.swiggy.android.compose.search.result.overlays.g(bVar, 6);
                            i0Var.t0(objU7);
                        } else {
                            objU7 = new in.swiggy.android.compose.search.result.overlays.g(bVar, 6);
                            i0Var.t0(objU7);
                        }
                        i0Var.s(false);
                        q qVarThen18 = n1.f(nVar, (Function1) objU7).then(qVarE);
                        i0Var.j0(1849434622);
                        objU8 = i0Var.U();
                        if (objU8 == w0Var) {
                            objU8 = new in.swiggy.android.discovery.utils.cache.c(21);
                            i0Var.t0(objU8);
                        }
                        i0Var.s(false);
                        q qVarK18 = androidx.compose.foundation.layout.z2.k(androidx.compose.foundation.layout.k.o(p.d(androidx.compose.ui.draw.n.a(p.i(qVarThen18, lVar11, null, false, null, null, (Function0) objU8, 28), androidx.compose.foundation.shape.g.d(24.0f, 24.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 12)), androidx.compose.ui.graphics.a0.f7009e, u0Var9), in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, f115, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 13));
                        z0 z0VarD18 = r.d(androidx.compose.ui.b.f6879a, false);
                        iHashCode2 = Long.hashCode(i0Var.T);
                        androidx.compose.runtime.internal.k kVarM117 = i0Var.m();
                        q qVarD1116 = androidx.compose.ui.j.d(i0Var, qVarK18);
                        i0Var.n0();
                        if (i0Var.S) {
                            i0Var.l(function2);
                        } else {
                            i0Var.w0();
                        }
                        androidx.compose.runtime.j.r(i0Var, z0VarD18, function11118);
                        androidx.compose.runtime.j.r(i0Var, kVarM117, function5);
                        if (i0Var.S) {
                            w.A(iHashCode2, i0Var, iHashCode2, function4);
                        } else {
                            w.A(iHashCode2, i0Var, iHashCode2, function4);
                        }
                        androidx.compose.runtime.j.r(i0Var, qVarD1116, function111111);
                        androidx.compose.runtime.internal.f fVar111 = fVar;
                        fVar111.invoke(androidx.compose.foundation.layout.w.f3660a, Boolean.valueOf(z1114), i0Var, Integer.valueOf(6 | ((i12 >> 18) & 896)));
                        z14 = true;
                        i0Var.s(true);
                        i0Var.s(true);
                        function6 = function1;
                        qVar2 = nVar;
                        f6 = f114;
                        f7 = f115;
                        j3 = j12;
                        z15 = z1115;
                        z16 = z28;
                        fVar2 = fVar111;
                    }
                    y1VarW = i0Var.w();
                    if (y1VarW != null) {
                        y1VarW.f6839d = new Function2() { // from class: in.swiggy.android.dls.bottomhalfcards.g
                            @Override // kotlin.jvm.functions.Function2
                            public final Object invoke(Object obj, Object obj2) {
                                ((Integer) obj2).getClass();
                                h.a(qVar2, f6, j3, f7, z16, function6, z14, z15, fVar2, (m) obj, androidx.compose.runtime.j.t(i2 | 1), i3);
                                return Unit.f87273a;
                            }
                        };
                    }
                }
                i19 |= 24576;
                z4 = z;
                i10 = i3 & 32;
                if (i10 != 0) {
                    i19 |= 196608;
                    function1 = function0;
                } else {
                    function1 = function0;
                    if ((i2 & 196608) == 0) {
                        if (i0Var.i(function1)) {
                            i11 = 131072;
                        } else {
                            i11 = Streams.DEFAULT_BUFFER_SIZE;
                        }
                        i19 |= i11;
                    }
                }
                i12 = i19 | 1572864;
                i13 = i19;
                i14 = i3 & 128;
                if (i14 != 0) {
                    i12 = i13 | 14155776;
                } else if ((i2 & 12582912) == 0) {
                    if (i0Var.h(z3)) {
                        i15 = 8388608;
                    } else {
                        i15 = 4194304;
                    }
                    i12 |= i15;
                }
                if ((i2 & 100663296) == 0) {
                    if (i0Var.i(fVar3)) {
                        i18 = 67108864;
                    } else {
                        i18 = 33554432;
                    }
                    i12 |= i18;
                }
                if ((i12 & 38347923) == 38347922) {
                    if (i20 != 0) {
                        f4 = 0.8f;
                    }
                    if (i4 != 0) {
                        jC = androidx.compose.ui.graphics.i0.c(3003121664L);
                    }
                    if (i6 != 0) {
                        f5 = 24.0f;
                    }
                    if (i8 != 0) {
                        z4 = true;
                    }
                    if (i10 != 0) {
                        function1 = null;
                    }
                    if (i14 != 0) {
                        z5 = false;
                    } else {
                        z5 = z3;
                    }
                    i0Var.j0(1849434622);
                    objU = i0Var.U();
                    w0Var = androidx.compose.runtime.l.f6605a;
                    if (objU == w0Var) {
                        objU = androidx.camera.camera2.internal.l.e(i0Var);
                    }
                    androidx.compose.foundation.interaction.l lVar12 = (androidx.compose.foundation.interaction.l) objU;
                    i0Var.s(false);
                    if (function1 != null) {
                        z6 = true;
                    } else {
                        z6 = false;
                    }
                    z2 z2Var10 = AndroidCompositionLocals_androidKt.b;
                    applicationContext = ((Context) i0Var.k(z2Var10)).getApplicationContext();
                    if (applicationContext instanceof l) {
                        lVar = (l) applicationContext;
                    } else {
                        lVar = null;
                    }
                    if (lVar != null) {
                        aVar = ((CommonAppApplication) lVar).v;
                        if (aVar == null) {
                            Intrinsics.l("remoteConfig");
                            throw null;
                        }
                        zA = ((in.swiggy.android.config.c) ((in.swiggy.android.commoninterfaces.e) aVar.get())).a("enable_dls_halfcard_compose", false);
                    } else {
                        zA = false;
                    }
                    applicationContext2 = ((Context) i0Var.k(z2Var10)).getApplicationContext();
                    if (applicationContext2 instanceof l) {
                        lVar2 = (l) applicationContext2;
                    } else {
                        lVar2 = null;
                    }
                    if (lVar2 != null) {
                        z7 = true;
                    } else {
                        z7 = false;
                    }
                    if (zA) {
                        z8 = false;
                    } else {
                        z8 = false;
                    }
                    float fJ10 = kotlin.jvm.internal.m.j(i0Var, in.swiggy.android.dls.h.half_card_max_width);
                    androidx.compose.ui.unit.d dVar10 = (androidx.compose.ui.unit.d) i0Var.k(i1.f8066h);
                    float f116 = f4;
                    v1Var = (v1) ((v2) i0Var.k(i1.u));
                    float f117 = f5;
                    if (v1Var.b == null) {
                        function7 = v1Var.f8150a;
                        if (function7 != null) {
                            k1Var = k1.f8076c;
                        } else {
                            k1Var = k1.f8076c;
                        }
                        v1Var.b = t.p(k1Var);
                        v1Var.f8150a = null;
                    }
                    h1 h1Var10 = v1Var.b;
                    h1Var10.getClass();
                    i16 = (int) (((k1) ((w2) h1Var10).getValue()).f8077a >> 32);
                    iS = dVar10.S(fJ10);
                    i0Var.j0(-1224400529);
                    boolean zE10 = i0Var.e(i16) | i0Var.e(iS);
                    if ((i12 & 29360128) == 8388608) {
                        z9 = true;
                    } else {
                        z9 = false;
                    }
                    zH = zE10 | z9 | i0Var.h(z7);
                    objU2 = i0Var.U();
                    if (zH) {
                        if (i16 <= 0) {
                            iS = 0;
                        } else if (z5) {
                            iS = kotlin.math.c.b(i16 * 0.6f);
                        } else if (z7) {
                            iS = i16;
                        } else {
                            iS = i16;
                        }
                        objU2 = Integer.valueOf(iS);
                        i0Var.t0(objU2);
                    } else {
                        if (i16 <= 0) {
                            iS = 0;
                        } else if (z5) {
                            iS = kotlin.math.c.b(i16 * 0.6f);
                        } else if (z7) {
                            iS = i16;
                        } else {
                            iS = i16;
                        }
                        objU2 = Integer.valueOf(iS);
                        i0Var.t0(objU2);
                    }
                    iIntValue = ((Number) objU2).intValue();
                    i0Var.s(false);
                    nVar = n.b;
                    if (1 <= iIntValue) {
                        qVarE = n2.e(nVar, 1.0f);
                    } else {
                        qVarE = n2.e(nVar, 1.0f);
                    }
                    i0Var.j0(1956905490);
                    fN0 = dVar10.n0(((Resources) i0Var.k(AndroidCompositionLocals_androidKt.f7933c)).getDisplayMetrics().heightPixels);
                    i0Var.s(false);
                    i0Var.j0(1849434622);
                    objU3 = i0Var.U();
                    if (objU3 == w0Var) {
                        objU3 = androidx.compose.animation.core.c.a(fN0);
                        i0Var.t0(objU3);
                    }
                    bVar = (androidx.compose.animation.core.b) objU3;
                    i0Var.s(false);
                    Unit unit10 = Unit.f87273a;
                    i0Var.j0(-1633490746);
                    zH2 = i0Var.h(z8) | i0Var.i(bVar);
                    objU4 = i0Var.U();
                    if (zH2) {
                        objU4 = new DlsHalfCard$DlsHalfCard$1$1(bVar, null, z8);
                        i0Var.t0(objU4);
                    } else {
                        objU4 = new DlsHalfCard$DlsHalfCard$1$1(bVar, null, z8);
                        i0Var.t0(objU4);
                    }
                    i0Var.s(false);
                    androidx.compose.runtime.j.g(i0Var, unit10, (Function2) objU4);
                    i0Var.j0(5004770);
                    i17 = i12 & 458752;
                    if (i17 == 131072) {
                        z10 = true;
                    } else {
                        z10 = false;
                    }
                    objU5 = i0Var.U();
                    if (z10) {
                        objU5 = new in.swiggy.android.composer.feature.voiceSearch.ui.f(5, function1);
                        i0Var.t0(objU5);
                    } else {
                        objU5 = new in.swiggy.android.composer.feature.voiceSearch.ui.f(5, function1);
                        i0Var.t0(objU5);
                    }
                    i0Var.s(false);
                    coil3.svg.internal.a.a(false, (Function0) objU5, i0Var, 0, 1);
                    k0 k0Var10 = n2.f3607c;
                    i0Var.j0(-1633490746);
                    if ((i12 & 3670016) == 1048576) {
                        z11 = true;
                    } else {
                        z11 = false;
                    }
                    if (i17 == 131072) {
                        z12 = true;
                    } else {
                        z12 = false;
                    }
                    z13 = z11 | z12;
                    objU6 = i0Var.U();
                    if (z13) {
                        objU6 = new in.swiggy.android.composer.feature.voiceSearch.ui.f(6, function1);
                        i0Var.t0(objU6);
                    } else {
                        objU6 = new in.swiggy.android.composer.feature.voiceSearch.ui.f(6, function1);
                        i0Var.t0(objU6);
                    }
                    i0Var.s(false);
                    q qVarI10 = p.i(k0Var10, lVar12, null, false, null, null, (Function0) objU6, 28);
                    u0 u0Var10 = androidx.compose.ui.graphics.i0.b;
                    q qVarD1117 = p.d(qVarI10, jC, u0Var10);
                    eVar = androidx.compose.ui.b.n;
                    boolean z1116 = z8;
                    long j13 = jC;
                    a0 a0VarA10 = z.a(androidx.compose.foundation.layout.k.f3588d, eVar, i0Var, 54);
                    iHashCode = Long.hashCode(i0Var.T);
                    androidx.compose.runtime.internal.k kVarM118 = i0Var.m();
                    q qVarD1118 = androidx.compose.ui.j.d(i0Var, qVarD1117);
                    androidx.compose.ui.node.g.N0.getClass();
                    boolean z1117 = z5;
                    function2 = androidx.compose.ui.node.f.b;
                    i0Var.n0();
                    boolean z29 = z4;
                    if (i0Var.S) {
                        i0Var.l(function2);
                    } else {
                        i0Var.w0();
                    }
                    Function2 function111113 = androidx.compose.ui.node.f.f7797g;
                    androidx.compose.runtime.j.r(i0Var, a0VarA10, function111113);
                    function3 = androidx.compose.ui.node.f.f7796f;
                    androidx.compose.runtime.j.r(i0Var, kVarM118, function3);
                    function4 = androidx.compose.ui.node.f.f7800j;
                    if (i0Var.S) {
                        function5 = function3;
                        if (!Intrinsics.e(i0Var.U(), Integer.valueOf(iHashCode))) {
                        }
                        Function2 function111114 = androidx.compose.ui.node.f.f7794d;
                        androidx.compose.runtime.j.r(i0Var, qVarD1118, function111114);
                        n1.a(i0Var, n2.c(n2.e(nVar, 1.0f), 1.0f - f116));
                        i0Var.j0(901425148);
                        if (z6) {
                            i0Var.j0(5004770);
                            if (i17 == 131072) {
                                z17 = true;
                            } else {
                                z17 = false;
                            }
                            objU9 = i0Var.U();
                            if (z17) {
                                objU9 = new in.swiggy.android.composer.feature.voiceSearch.ui.f(7, function1);
                                i0Var.t0(objU9);
                            } else {
                                objU9 = new in.swiggy.android.composer.feature.voiceSearch.ui.f(7, function1);
                                i0Var.t0(objU9);
                            }
                            Function0 function111115 = (Function0) objU9;
                            i0Var.s(false);
                            b1 b1Var19 = new b1(eVar);
                            i0Var.j0(5004770);
                            zI2 = i0Var.i(bVar);
                            objU10 = i0Var.U();
                            if (zI2) {
                                objU10 = new in.swiggy.android.compose.search.result.overlays.g(bVar, 5);
                                i0Var.t0(objU10);
                            } else {
                                objU10 = new in.swiggy.android.compose.search.result.overlays.g(bVar, 5);
                                i0Var.t0(objU10);
                            }
                            i0Var.s(false);
                            f0.h(function111115, p.d(n2.o(androidx.compose.foundation.layout.k.o(n1.f(b1Var19, (Function1) objU10), in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, kotlin.jvm.internal.m.j(i0Var, in.swiggy.android.dls.h.spacing_medium), 7), 44.0f), androidx.compose.ui.graphics.a0.f7014j, androidx.compose.foundation.shape.g.f4514a), false, b.f43994a, i0Var, 24576, 12);
                        }
                        i0Var.s(false);
                        i0Var.j0(5004770);
                        zI = i0Var.i(bVar);
                        objU7 = i0Var.U();
                        if (zI) {
                            objU7 = new in.swiggy.android.compose.search.result.overlays.g(bVar, 6);
                            i0Var.t0(objU7);
                        } else {
                            objU7 = new in.swiggy.android.compose.search.result.overlays.g(bVar, 6);
                            i0Var.t0(objU7);
                        }
                        i0Var.s(false);
                        q qVarThen19 = n1.f(nVar, (Function1) objU7).then(qVarE);
                        i0Var.j0(1849434622);
                        objU8 = i0Var.U();
                        if (objU8 == w0Var) {
                            objU8 = new in.swiggy.android.discovery.utils.cache.c(21);
                            i0Var.t0(objU8);
                        }
                        i0Var.s(false);
                        q qVarK19 = androidx.compose.foundation.layout.z2.k(androidx.compose.foundation.layout.k.o(p.d(androidx.compose.ui.draw.n.a(p.i(qVarThen19, lVar12, null, false, null, null, (Function0) objU8, 28), androidx.compose.foundation.shape.g.d(24.0f, 24.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 12)), androidx.compose.ui.graphics.a0.f7009e, u0Var10), in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, f117, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 13));
                        z0 z0VarD19 = r.d(androidx.compose.ui.b.f6879a, false);
                        iHashCode2 = Long.hashCode(i0Var.T);
                        androidx.compose.runtime.internal.k kVarM119 = i0Var.m();
                        q qVarD1119 = androidx.compose.ui.j.d(i0Var, qVarK19);
                        i0Var.n0();
                        if (i0Var.S) {
                            i0Var.l(function2);
                        } else {
                            i0Var.w0();
                        }
                        androidx.compose.runtime.j.r(i0Var, z0VarD19, function111113);
                        androidx.compose.runtime.j.r(i0Var, kVarM119, function5);
                        if (i0Var.S) {
                            w.A(iHashCode2, i0Var, iHashCode2, function4);
                        } else {
                            w.A(iHashCode2, i0Var, iHashCode2, function4);
                        }
                        androidx.compose.runtime.j.r(i0Var, qVarD1119, function111114);
                        androidx.compose.runtime.internal.f fVar112 = fVar;
                        fVar112.invoke(androidx.compose.foundation.layout.w.f3660a, Boolean.valueOf(z1116), i0Var, Integer.valueOf(6 | ((i12 >> 18) & 896)));
                        z14 = true;
                        i0Var.s(true);
                        i0Var.s(true);
                        function6 = function1;
                        qVar2 = nVar;
                        f6 = f116;
                        f7 = f117;
                        j3 = j13;
                        z15 = z1117;
                        z16 = z29;
                        fVar2 = fVar112;
                    } else {
                        function5 = function3;
                    }
                    w.A(iHashCode, i0Var, iHashCode, function4);
                    Function2 function111116 = androidx.compose.ui.node.f.f7794d;
                    androidx.compose.runtime.j.r(i0Var, qVarD1118, function111116);
                    n1.a(i0Var, n2.c(n2.e(nVar, 1.0f), 1.0f - f116));
                    i0Var.j0(901425148);
                    if (z6) {
                        i0Var.j0(5004770);
                        if (i17 == 131072) {
                            z17 = true;
                        } else {
                            z17 = false;
                        }
                        objU9 = i0Var.U();
                        if (z17) {
                            objU9 = new in.swiggy.android.composer.feature.voiceSearch.ui.f(7, function1);
                            i0Var.t0(objU9);
                        } else {
                            objU9 = new in.swiggy.android.composer.feature.voiceSearch.ui.f(7, function1);
                            i0Var.t0(objU9);
                        }
                        Function0 function111117 = (Function0) objU9;
                        i0Var.s(false);
                        b1 b1Var110 = new b1(eVar);
                        i0Var.j0(5004770);
                        zI2 = i0Var.i(bVar);
                        objU10 = i0Var.U();
                        if (zI2) {
                            objU10 = new in.swiggy.android.compose.search.result.overlays.g(bVar, 5);
                            i0Var.t0(objU10);
                        } else {
                            objU10 = new in.swiggy.android.compose.search.result.overlays.g(bVar, 5);
                            i0Var.t0(objU10);
                        }
                        i0Var.s(false);
                        f0.h(function111117, p.d(n2.o(androidx.compose.foundation.layout.k.o(n1.f(b1Var110, (Function1) objU10), in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, kotlin.jvm.internal.m.j(i0Var, in.swiggy.android.dls.h.spacing_medium), 7), 44.0f), androidx.compose.ui.graphics.a0.f7014j, androidx.compose.foundation.shape.g.f4514a), false, b.f43994a, i0Var, 24576, 12);
                    }
                    i0Var.s(false);
                    i0Var.j0(5004770);
                    zI = i0Var.i(bVar);
                    objU7 = i0Var.U();
                    if (zI) {
                        objU7 = new in.swiggy.android.compose.search.result.overlays.g(bVar, 6);
                        i0Var.t0(objU7);
                    } else {
                        objU7 = new in.swiggy.android.compose.search.result.overlays.g(bVar, 6);
                        i0Var.t0(objU7);
                    }
                    i0Var.s(false);
                    q qVarThen110 = n1.f(nVar, (Function1) objU7).then(qVarE);
                    i0Var.j0(1849434622);
                    objU8 = i0Var.U();
                    if (objU8 == w0Var) {
                        objU8 = new in.swiggy.android.discovery.utils.cache.c(21);
                        i0Var.t0(objU8);
                    }
                    i0Var.s(false);
                    q qVarK110 = androidx.compose.foundation.layout.z2.k(androidx.compose.foundation.layout.k.o(p.d(androidx.compose.ui.draw.n.a(p.i(qVarThen110, lVar12, null, false, null, null, (Function0) objU8, 28), androidx.compose.foundation.shape.g.d(24.0f, 24.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 12)), androidx.compose.ui.graphics.a0.f7009e, u0Var10), in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, f117, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 13));
                    z0 z0VarD110 = r.d(androidx.compose.ui.b.f6879a, false);
                    iHashCode2 = Long.hashCode(i0Var.T);
                    androidx.compose.runtime.internal.k kVarM1110 = i0Var.m();
                    q qVarD11110 = androidx.compose.ui.j.d(i0Var, qVarK110);
                    i0Var.n0();
                    if (i0Var.S) {
                        i0Var.l(function2);
                    } else {
                        i0Var.w0();
                    }
                    androidx.compose.runtime.j.r(i0Var, z0VarD110, function111113);
                    androidx.compose.runtime.j.r(i0Var, kVarM1110, function5);
                    if (i0Var.S) {
                        w.A(iHashCode2, i0Var, iHashCode2, function4);
                    } else {
                        w.A(iHashCode2, i0Var, iHashCode2, function4);
                    }
                    androidx.compose.runtime.j.r(i0Var, qVarD11110, function111116);
                    androidx.compose.runtime.internal.f fVar113 = fVar;
                    fVar113.invoke(androidx.compose.foundation.layout.w.f3660a, Boolean.valueOf(z1116), i0Var, Integer.valueOf(6 | ((i12 >> 18) & 896)));
                    z14 = true;
                    i0Var.s(true);
                    i0Var.s(true);
                    function6 = function1;
                    qVar2 = nVar;
                    f6 = f116;
                    f7 = f117;
                    j3 = j13;
                    z15 = z1117;
                    z16 = z29;
                    fVar2 = fVar113;
                } else {
                    if (i20 != 0) {
                        f4 = 0.8f;
                    }
                    if (i4 != 0) {
                        jC = androidx.compose.ui.graphics.i0.c(3003121664L);
                    }
                    if (i6 != 0) {
                        f5 = 24.0f;
                    }
                    if (i8 != 0) {
                        z4 = true;
                    }
                    if (i10 != 0) {
                        function1 = null;
                    }
                    if (i14 != 0) {
                        z5 = false;
                    } else {
                        z5 = z3;
                    }
                    i0Var.j0(1849434622);
                    objU = i0Var.U();
                    w0Var = androidx.compose.runtime.l.f6605a;
                    if (objU == w0Var) {
                        objU = androidx.camera.camera2.internal.l.e(i0Var);
                    }
                    androidx.compose.foundation.interaction.l lVar13 = (androidx.compose.foundation.interaction.l) objU;
                    i0Var.s(false);
                    if (function1 != null) {
                        z6 = true;
                    } else {
                        z6 = false;
                    }
                    z2 z2Var11 = AndroidCompositionLocals_androidKt.b;
                    applicationContext = ((Context) i0Var.k(z2Var11)).getApplicationContext();
                    if (applicationContext instanceof l) {
                        lVar = (l) applicationContext;
                    } else {
                        lVar = null;
                    }
                    if (lVar != null) {
                        aVar = ((CommonAppApplication) lVar).v;
                        if (aVar == null) {
                            Intrinsics.l("remoteConfig");
                            throw null;
                        }
                        zA = ((in.swiggy.android.config.c) ((in.swiggy.android.commoninterfaces.e) aVar.get())).a("enable_dls_halfcard_compose", false);
                    } else {
                        zA = false;
                    }
                    applicationContext2 = ((Context) i0Var.k(z2Var11)).getApplicationContext();
                    if (applicationContext2 instanceof l) {
                        lVar2 = (l) applicationContext2;
                    } else {
                        lVar2 = null;
                    }
                    if (lVar2 != null) {
                        z7 = true;
                    } else {
                        z7 = false;
                    }
                    if (zA) {
                        z8 = false;
                    } else {
                        z8 = false;
                    }
                    float fJ11 = kotlin.jvm.internal.m.j(i0Var, in.swiggy.android.dls.h.half_card_max_width);
                    androidx.compose.ui.unit.d dVar11 = (androidx.compose.ui.unit.d) i0Var.k(i1.f8066h);
                    float f118 = f4;
                    v1Var = (v1) ((v2) i0Var.k(i1.u));
                    float f119 = f5;
                    if (v1Var.b == null) {
                        function7 = v1Var.f8150a;
                        if (function7 != null) {
                            k1Var = k1.f8076c;
                        } else {
                            k1Var = k1.f8076c;
                        }
                        v1Var.b = t.p(k1Var);
                        v1Var.f8150a = null;
                    }
                    h1 h1Var11 = v1Var.b;
                    h1Var11.getClass();
                    i16 = (int) (((k1) ((w2) h1Var11).getValue()).f8077a >> 32);
                    iS = dVar11.S(fJ11);
                    i0Var.j0(-1224400529);
                    boolean zE11 = i0Var.e(i16) | i0Var.e(iS);
                    if ((i12 & 29360128) == 8388608) {
                        z9 = true;
                    } else {
                        z9 = false;
                    }
                    zH = zE11 | z9 | i0Var.h(z7);
                    objU2 = i0Var.U();
                    if (zH) {
                        if (i16 <= 0) {
                            iS = 0;
                        } else if (z5) {
                            iS = kotlin.math.c.b(i16 * 0.6f);
                        } else if (z7) {
                            iS = i16;
                        } else {
                            iS = i16;
                        }
                        objU2 = Integer.valueOf(iS);
                        i0Var.t0(objU2);
                    } else {
                        if (i16 <= 0) {
                            iS = 0;
                        } else if (z5) {
                            iS = kotlin.math.c.b(i16 * 0.6f);
                        } else if (z7) {
                            iS = i16;
                        } else {
                            iS = i16;
                        }
                        objU2 = Integer.valueOf(iS);
                        i0Var.t0(objU2);
                    }
                    iIntValue = ((Number) objU2).intValue();
                    i0Var.s(false);
                    nVar = n.b;
                    if (1 <= iIntValue) {
                        qVarE = n2.e(nVar, 1.0f);
                    } else {
                        qVarE = n2.e(nVar, 1.0f);
                    }
                    i0Var.j0(1956905490);
                    fN0 = dVar11.n0(((Resources) i0Var.k(AndroidCompositionLocals_androidKt.f7933c)).getDisplayMetrics().heightPixels);
                    i0Var.s(false);
                    i0Var.j0(1849434622);
                    objU3 = i0Var.U();
                    if (objU3 == w0Var) {
                        objU3 = androidx.compose.animation.core.c.a(fN0);
                        i0Var.t0(objU3);
                    }
                    bVar = (androidx.compose.animation.core.b) objU3;
                    i0Var.s(false);
                    Unit unit11 = Unit.f87273a;
                    i0Var.j0(-1633490746);
                    zH2 = i0Var.h(z8) | i0Var.i(bVar);
                    objU4 = i0Var.U();
                    if (zH2) {
                        objU4 = new DlsHalfCard$DlsHalfCard$1$1(bVar, null, z8);
                        i0Var.t0(objU4);
                    } else {
                        objU4 = new DlsHalfCard$DlsHalfCard$1$1(bVar, null, z8);
                        i0Var.t0(objU4);
                    }
                    i0Var.s(false);
                    androidx.compose.runtime.j.g(i0Var, unit11, (Function2) objU4);
                    i0Var.j0(5004770);
                    i17 = i12 & 458752;
                    if (i17 == 131072) {
                        z10 = true;
                    } else {
                        z10 = false;
                    }
                    objU5 = i0Var.U();
                    if (z10) {
                        objU5 = new in.swiggy.android.composer.feature.voiceSearch.ui.f(5, function1);
                        i0Var.t0(objU5);
                    } else {
                        objU5 = new in.swiggy.android.composer.feature.voiceSearch.ui.f(5, function1);
                        i0Var.t0(objU5);
                    }
                    i0Var.s(false);
                    coil3.svg.internal.a.a(false, (Function0) objU5, i0Var, 0, 1);
                    k0 k0Var11 = n2.f3607c;
                    i0Var.j0(-1633490746);
                    if ((i12 & 3670016) == 1048576) {
                        z11 = true;
                    } else {
                        z11 = false;
                    }
                    if (i17 == 131072) {
                        z12 = true;
                    } else {
                        z12 = false;
                    }
                    z13 = z11 | z12;
                    objU6 = i0Var.U();
                    if (z13) {
                        objU6 = new in.swiggy.android.composer.feature.voiceSearch.ui.f(6, function1);
                        i0Var.t0(objU6);
                    } else {
                        objU6 = new in.swiggy.android.composer.feature.voiceSearch.ui.f(6, function1);
                        i0Var.t0(objU6);
                    }
                    i0Var.s(false);
                    q qVarI11 = p.i(k0Var11, lVar13, null, false, null, null, (Function0) objU6, 28);
                    u0 u0Var11 = androidx.compose.ui.graphics.i0.b;
                    q qVarD11111 = p.d(qVarI11, jC, u0Var11);
                    eVar = androidx.compose.ui.b.n;
                    boolean z1118 = z8;
                    long j14 = jC;
                    a0 a0VarA11 = z.a(androidx.compose.foundation.layout.k.f3588d, eVar, i0Var, 54);
                    iHashCode = Long.hashCode(i0Var.T);
                    androidx.compose.runtime.internal.k kVarM1111 = i0Var.m();
                    q qVarD11112 = androidx.compose.ui.j.d(i0Var, qVarD11111);
                    androidx.compose.ui.node.g.N0.getClass();
                    boolean z1119 = z5;
                    function2 = androidx.compose.ui.node.f.b;
                    i0Var.n0();
                    boolean z210 = z4;
                    if (i0Var.S) {
                        i0Var.l(function2);
                    } else {
                        i0Var.w0();
                    }
                    Function2 function111118 = androidx.compose.ui.node.f.f7797g;
                    androidx.compose.runtime.j.r(i0Var, a0VarA11, function111118);
                    function3 = androidx.compose.ui.node.f.f7796f;
                    androidx.compose.runtime.j.r(i0Var, kVarM1111, function3);
                    function4 = androidx.compose.ui.node.f.f7800j;
                    if (i0Var.S) {
                        function5 = function3;
                        if (!Intrinsics.e(i0Var.U(), Integer.valueOf(iHashCode))) {
                        }
                        Function2 function111119 = androidx.compose.ui.node.f.f7794d;
                        androidx.compose.runtime.j.r(i0Var, qVarD11112, function111119);
                        n1.a(i0Var, n2.c(n2.e(nVar, 1.0f), 1.0f - f118));
                        i0Var.j0(901425148);
                        if (z6) {
                            i0Var.j0(5004770);
                            if (i17 == 131072) {
                                z17 = true;
                            } else {
                                z17 = false;
                            }
                            objU9 = i0Var.U();
                            if (z17) {
                                objU9 = new in.swiggy.android.composer.feature.voiceSearch.ui.f(7, function1);
                                i0Var.t0(objU9);
                            } else {
                                objU9 = new in.swiggy.android.composer.feature.voiceSearch.ui.f(7, function1);
                                i0Var.t0(objU9);
                            }
                            Function0 function1111110 = (Function0) objU9;
                            i0Var.s(false);
                            b1 b1Var111 = new b1(eVar);
                            i0Var.j0(5004770);
                            zI2 = i0Var.i(bVar);
                            objU10 = i0Var.U();
                            if (zI2) {
                                objU10 = new in.swiggy.android.compose.search.result.overlays.g(bVar, 5);
                                i0Var.t0(objU10);
                            } else {
                                objU10 = new in.swiggy.android.compose.search.result.overlays.g(bVar, 5);
                                i0Var.t0(objU10);
                            }
                            i0Var.s(false);
                            f0.h(function1111110, p.d(n2.o(androidx.compose.foundation.layout.k.o(n1.f(b1Var111, (Function1) objU10), in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, kotlin.jvm.internal.m.j(i0Var, in.swiggy.android.dls.h.spacing_medium), 7), 44.0f), androidx.compose.ui.graphics.a0.f7014j, androidx.compose.foundation.shape.g.f4514a), false, b.f43994a, i0Var, 24576, 12);
                        }
                        i0Var.s(false);
                        i0Var.j0(5004770);
                        zI = i0Var.i(bVar);
                        objU7 = i0Var.U();
                        if (zI) {
                            objU7 = new in.swiggy.android.compose.search.result.overlays.g(bVar, 6);
                            i0Var.t0(objU7);
                        } else {
                            objU7 = new in.swiggy.android.compose.search.result.overlays.g(bVar, 6);
                            i0Var.t0(objU7);
                        }
                        i0Var.s(false);
                        q qVarThen111 = n1.f(nVar, (Function1) objU7).then(qVarE);
                        i0Var.j0(1849434622);
                        objU8 = i0Var.U();
                        if (objU8 == w0Var) {
                            objU8 = new in.swiggy.android.discovery.utils.cache.c(21);
                            i0Var.t0(objU8);
                        }
                        i0Var.s(false);
                        q qVarK111 = androidx.compose.foundation.layout.z2.k(androidx.compose.foundation.layout.k.o(p.d(androidx.compose.ui.draw.n.a(p.i(qVarThen111, lVar13, null, false, null, null, (Function0) objU8, 28), androidx.compose.foundation.shape.g.d(24.0f, 24.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 12)), androidx.compose.ui.graphics.a0.f7009e, u0Var11), in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, f119, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 13));
                        z0 z0VarD111 = r.d(androidx.compose.ui.b.f6879a, false);
                        iHashCode2 = Long.hashCode(i0Var.T);
                        androidx.compose.runtime.internal.k kVarM1112 = i0Var.m();
                        q qVarD11113 = androidx.compose.ui.j.d(i0Var, qVarK111);
                        i0Var.n0();
                        if (i0Var.S) {
                            i0Var.l(function2);
                        } else {
                            i0Var.w0();
                        }
                        androidx.compose.runtime.j.r(i0Var, z0VarD111, function111118);
                        androidx.compose.runtime.j.r(i0Var, kVarM1112, function5);
                        if (i0Var.S) {
                            w.A(iHashCode2, i0Var, iHashCode2, function4);
                        } else {
                            w.A(iHashCode2, i0Var, iHashCode2, function4);
                        }
                        androidx.compose.runtime.j.r(i0Var, qVarD11113, function111119);
                        androidx.compose.runtime.internal.f fVar114 = fVar;
                        fVar114.invoke(androidx.compose.foundation.layout.w.f3660a, Boolean.valueOf(z1118), i0Var, Integer.valueOf(6 | ((i12 >> 18) & 896)));
                        z14 = true;
                        i0Var.s(true);
                        i0Var.s(true);
                        function6 = function1;
                        qVar2 = nVar;
                        f6 = f118;
                        f7 = f119;
                        j3 = j14;
                        z15 = z1119;
                        z16 = z210;
                        fVar2 = fVar114;
                    } else {
                        function5 = function3;
                    }
                    w.A(iHashCode, i0Var, iHashCode, function4);
                    Function2 function1111111 = androidx.compose.ui.node.f.f7794d;
                    androidx.compose.runtime.j.r(i0Var, qVarD11112, function1111111);
                    n1.a(i0Var, n2.c(n2.e(nVar, 1.0f), 1.0f - f118));
                    i0Var.j0(901425148);
                    if (z6) {
                        i0Var.j0(5004770);
                        if (i17 == 131072) {
                            z17 = true;
                        } else {
                            z17 = false;
                        }
                        objU9 = i0Var.U();
                        if (z17) {
                            objU9 = new in.swiggy.android.composer.feature.voiceSearch.ui.f(7, function1);
                            i0Var.t0(objU9);
                        } else {
                            objU9 = new in.swiggy.android.composer.feature.voiceSearch.ui.f(7, function1);
                            i0Var.t0(objU9);
                        }
                        Function0 function1111112 = (Function0) objU9;
                        i0Var.s(false);
                        b1 b1Var112 = new b1(eVar);
                        i0Var.j0(5004770);
                        zI2 = i0Var.i(bVar);
                        objU10 = i0Var.U();
                        if (zI2) {
                            objU10 = new in.swiggy.android.compose.search.result.overlays.g(bVar, 5);
                            i0Var.t0(objU10);
                        } else {
                            objU10 = new in.swiggy.android.compose.search.result.overlays.g(bVar, 5);
                            i0Var.t0(objU10);
                        }
                        i0Var.s(false);
                        f0.h(function1111112, p.d(n2.o(androidx.compose.foundation.layout.k.o(n1.f(b1Var112, (Function1) objU10), in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, kotlin.jvm.internal.m.j(i0Var, in.swiggy.android.dls.h.spacing_medium), 7), 44.0f), androidx.compose.ui.graphics.a0.f7014j, androidx.compose.foundation.shape.g.f4514a), false, b.f43994a, i0Var, 24576, 12);
                    }
                    i0Var.s(false);
                    i0Var.j0(5004770);
                    zI = i0Var.i(bVar);
                    objU7 = i0Var.U();
                    if (zI) {
                        objU7 = new in.swiggy.android.compose.search.result.overlays.g(bVar, 6);
                        i0Var.t0(objU7);
                    } else {
                        objU7 = new in.swiggy.android.compose.search.result.overlays.g(bVar, 6);
                        i0Var.t0(objU7);
                    }
                    i0Var.s(false);
                    q qVarThen112 = n1.f(nVar, (Function1) objU7).then(qVarE);
                    i0Var.j0(1849434622);
                    objU8 = i0Var.U();
                    if (objU8 == w0Var) {
                        objU8 = new in.swiggy.android.discovery.utils.cache.c(21);
                        i0Var.t0(objU8);
                    }
                    i0Var.s(false);
                    q qVarK112 = androidx.compose.foundation.layout.z2.k(androidx.compose.foundation.layout.k.o(p.d(androidx.compose.ui.draw.n.a(p.i(qVarThen112, lVar13, null, false, null, null, (Function0) objU8, 28), androidx.compose.foundation.shape.g.d(24.0f, 24.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 12)), androidx.compose.ui.graphics.a0.f7009e, u0Var11), in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, f119, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 13));
                    z0 z0VarD112 = r.d(androidx.compose.ui.b.f6879a, false);
                    iHashCode2 = Long.hashCode(i0Var.T);
                    androidx.compose.runtime.internal.k kVarM1113 = i0Var.m();
                    q qVarD11114 = androidx.compose.ui.j.d(i0Var, qVarK112);
                    i0Var.n0();
                    if (i0Var.S) {
                        i0Var.l(function2);
                    } else {
                        i0Var.w0();
                    }
                    androidx.compose.runtime.j.r(i0Var, z0VarD112, function111118);
                    androidx.compose.runtime.j.r(i0Var, kVarM1113, function5);
                    if (i0Var.S) {
                        w.A(iHashCode2, i0Var, iHashCode2, function4);
                    } else {
                        w.A(iHashCode2, i0Var, iHashCode2, function4);
                    }
                    androidx.compose.runtime.j.r(i0Var, qVarD11114, function1111111);
                    androidx.compose.runtime.internal.f fVar115 = fVar;
                    fVar115.invoke(androidx.compose.foundation.layout.w.f3660a, Boolean.valueOf(z1118), i0Var, Integer.valueOf(6 | ((i12 >> 18) & 896)));
                    z14 = true;
                    i0Var.s(true);
                    i0Var.s(true);
                    function6 = function1;
                    qVar2 = nVar;
                    f6 = f118;
                    f7 = f119;
                    j3 = j14;
                    z15 = z1119;
                    z16 = z210;
                    fVar2 = fVar115;
                }
                y1VarW = i0Var.w();
                if (y1VarW != null) {
                    y1VarW.f6839d = new Function2() { // from class: in.swiggy.android.dls.bottomhalfcards.g
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            ((Integer) obj2).getClass();
                            h.a(qVar2, f6, j3, f7, z16, function6, z14, z15, fVar2, (m) obj, androidx.compose.runtime.j.t(i2 | 1), i3);
                            return Unit.f87273a;
                        }
                    };
                }
            }
            i19 |= 3072;
            f5 = f3;
            i8 = i3 & 16;
            if (i8 != 0) {
                if ((i2 & 24576) == 0) {
                    z4 = z;
                    if (i0Var.h(z4)) {
                        i9 = 16384;
                    } else {
                        i9 = 8192;
                    }
                    i19 |= i9;
                }
                i10 = i3 & 32;
                if (i10 != 0) {
                    i19 |= 196608;
                    function1 = function0;
                } else {
                    function1 = function0;
                    if ((i2 & 196608) == 0) {
                        if (i0Var.i(function1)) {
                            i11 = 131072;
                        } else {
                            i11 = Streams.DEFAULT_BUFFER_SIZE;
                        }
                        i19 |= i11;
                    }
                }
                i12 = i19 | 1572864;
                i13 = i19;
                i14 = i3 & 128;
                if (i14 != 0) {
                    i12 = i13 | 14155776;
                } else if ((i2 & 12582912) == 0) {
                    if (i0Var.h(z3)) {
                        i15 = 8388608;
                    } else {
                        i15 = 4194304;
                    }
                    i12 |= i15;
                }
                if ((i2 & 100663296) == 0) {
                    if (i0Var.i(fVar3)) {
                        i18 = 67108864;
                    } else {
                        i18 = 33554432;
                    }
                    i12 |= i18;
                }
                if ((i12 & 38347923) == 38347922) {
                    if (i20 != 0) {
                        f4 = 0.8f;
                    }
                    if (i4 != 0) {
                        jC = androidx.compose.ui.graphics.i0.c(3003121664L);
                    }
                    if (i6 != 0) {
                        f5 = 24.0f;
                    }
                    if (i8 != 0) {
                        z4 = true;
                    }
                    if (i10 != 0) {
                        function1 = null;
                    }
                    if (i14 != 0) {
                        z5 = false;
                    } else {
                        z5 = z3;
                    }
                    i0Var.j0(1849434622);
                    objU = i0Var.U();
                    w0Var = androidx.compose.runtime.l.f6605a;
                    if (objU == w0Var) {
                        objU = androidx.camera.camera2.internal.l.e(i0Var);
                    }
                    androidx.compose.foundation.interaction.l lVar14 = (androidx.compose.foundation.interaction.l) objU;
                    i0Var.s(false);
                    if (function1 != null) {
                        z6 = true;
                    } else {
                        z6 = false;
                    }
                    z2 z2Var12 = AndroidCompositionLocals_androidKt.b;
                    applicationContext = ((Context) i0Var.k(z2Var12)).getApplicationContext();
                    if (applicationContext instanceof l) {
                        lVar = (l) applicationContext;
                    } else {
                        lVar = null;
                    }
                    if (lVar != null) {
                        aVar = ((CommonAppApplication) lVar).v;
                        if (aVar == null) {
                            Intrinsics.l("remoteConfig");
                            throw null;
                        }
                        zA = ((in.swiggy.android.config.c) ((in.swiggy.android.commoninterfaces.e) aVar.get())).a("enable_dls_halfcard_compose", false);
                    } else {
                        zA = false;
                    }
                    applicationContext2 = ((Context) i0Var.k(z2Var12)).getApplicationContext();
                    if (applicationContext2 instanceof l) {
                        lVar2 = (l) applicationContext2;
                    } else {
                        lVar2 = null;
                    }
                    if (lVar2 != null) {
                        z7 = true;
                    } else {
                        z7 = false;
                    }
                    if (zA) {
                        z8 = false;
                    } else {
                        z8 = false;
                    }
                    float fJ12 = kotlin.jvm.internal.m.j(i0Var, in.swiggy.android.dls.h.half_card_max_width);
                    androidx.compose.ui.unit.d dVar12 = (androidx.compose.ui.unit.d) i0Var.k(i1.f8066h);
                    float f1110 = f4;
                    v1Var = (v1) ((v2) i0Var.k(i1.u));
                    float f1111 = f5;
                    if (v1Var.b == null) {
                        function7 = v1Var.f8150a;
                        if (function7 != null) {
                            k1Var = k1.f8076c;
                        } else {
                            k1Var = k1.f8076c;
                        }
                        v1Var.b = t.p(k1Var);
                        v1Var.f8150a = null;
                    }
                    h1 h1Var12 = v1Var.b;
                    h1Var12.getClass();
                    i16 = (int) (((k1) ((w2) h1Var12).getValue()).f8077a >> 32);
                    iS = dVar12.S(fJ12);
                    i0Var.j0(-1224400529);
                    boolean zE12 = i0Var.e(i16) | i0Var.e(iS);
                    if ((i12 & 29360128) == 8388608) {
                        z9 = true;
                    } else {
                        z9 = false;
                    }
                    zH = zE12 | z9 | i0Var.h(z7);
                    objU2 = i0Var.U();
                    if (zH) {
                        if (i16 <= 0) {
                            iS = 0;
                        } else if (z5) {
                            iS = kotlin.math.c.b(i16 * 0.6f);
                        } else if (z7) {
                            iS = i16;
                        } else {
                            iS = i16;
                        }
                        objU2 = Integer.valueOf(iS);
                        i0Var.t0(objU2);
                    } else {
                        if (i16 <= 0) {
                            iS = 0;
                        } else if (z5) {
                            iS = kotlin.math.c.b(i16 * 0.6f);
                        } else if (z7) {
                            iS = i16;
                        } else {
                            iS = i16;
                        }
                        objU2 = Integer.valueOf(iS);
                        i0Var.t0(objU2);
                    }
                    iIntValue = ((Number) objU2).intValue();
                    i0Var.s(false);
                    nVar = n.b;
                    if (1 <= iIntValue) {
                        qVarE = n2.e(nVar, 1.0f);
                    } else {
                        qVarE = n2.e(nVar, 1.0f);
                    }
                    i0Var.j0(1956905490);
                    fN0 = dVar12.n0(((Resources) i0Var.k(AndroidCompositionLocals_androidKt.f7933c)).getDisplayMetrics().heightPixels);
                    i0Var.s(false);
                    i0Var.j0(1849434622);
                    objU3 = i0Var.U();
                    if (objU3 == w0Var) {
                        objU3 = androidx.compose.animation.core.c.a(fN0);
                        i0Var.t0(objU3);
                    }
                    bVar = (androidx.compose.animation.core.b) objU3;
                    i0Var.s(false);
                    Unit unit12 = Unit.f87273a;
                    i0Var.j0(-1633490746);
                    zH2 = i0Var.h(z8) | i0Var.i(bVar);
                    objU4 = i0Var.U();
                    if (zH2) {
                        objU4 = new DlsHalfCard$DlsHalfCard$1$1(bVar, null, z8);
                        i0Var.t0(objU4);
                    } else {
                        objU4 = new DlsHalfCard$DlsHalfCard$1$1(bVar, null, z8);
                        i0Var.t0(objU4);
                    }
                    i0Var.s(false);
                    androidx.compose.runtime.j.g(i0Var, unit12, (Function2) objU4);
                    i0Var.j0(5004770);
                    i17 = i12 & 458752;
                    if (i17 == 131072) {
                        z10 = true;
                    } else {
                        z10 = false;
                    }
                    objU5 = i0Var.U();
                    if (z10) {
                        objU5 = new in.swiggy.android.composer.feature.voiceSearch.ui.f(5, function1);
                        i0Var.t0(objU5);
                    } else {
                        objU5 = new in.swiggy.android.composer.feature.voiceSearch.ui.f(5, function1);
                        i0Var.t0(objU5);
                    }
                    i0Var.s(false);
                    coil3.svg.internal.a.a(false, (Function0) objU5, i0Var, 0, 1);
                    k0 k0Var12 = n2.f3607c;
                    i0Var.j0(-1633490746);
                    if ((i12 & 3670016) == 1048576) {
                        z11 = true;
                    } else {
                        z11 = false;
                    }
                    if (i17 == 131072) {
                        z12 = true;
                    } else {
                        z12 = false;
                    }
                    z13 = z11 | z12;
                    objU6 = i0Var.U();
                    if (z13) {
                        objU6 = new in.swiggy.android.composer.feature.voiceSearch.ui.f(6, function1);
                        i0Var.t0(objU6);
                    } else {
                        objU6 = new in.swiggy.android.composer.feature.voiceSearch.ui.f(6, function1);
                        i0Var.t0(objU6);
                    }
                    i0Var.s(false);
                    q qVarI12 = p.i(k0Var12, lVar14, null, false, null, null, (Function0) objU6, 28);
                    u0 u0Var12 = androidx.compose.ui.graphics.i0.b;
                    q qVarD11115 = p.d(qVarI12, jC, u0Var12);
                    eVar = androidx.compose.ui.b.n;
                    boolean z11110 = z8;
                    long j15 = jC;
                    a0 a0VarA12 = z.a(androidx.compose.foundation.layout.k.f3588d, eVar, i0Var, 54);
                    iHashCode = Long.hashCode(i0Var.T);
                    androidx.compose.runtime.internal.k kVarM1114 = i0Var.m();
                    q qVarD11116 = androidx.compose.ui.j.d(i0Var, qVarD11115);
                    androidx.compose.ui.node.g.N0.getClass();
                    boolean z11111 = z5;
                    function2 = androidx.compose.ui.node.f.b;
                    i0Var.n0();
                    boolean z211 = z4;
                    if (i0Var.S) {
                        i0Var.l(function2);
                    } else {
                        i0Var.w0();
                    }
                    Function2 function1111113 = androidx.compose.ui.node.f.f7797g;
                    androidx.compose.runtime.j.r(i0Var, a0VarA12, function1111113);
                    function3 = androidx.compose.ui.node.f.f7796f;
                    androidx.compose.runtime.j.r(i0Var, kVarM1114, function3);
                    function4 = androidx.compose.ui.node.f.f7800j;
                    if (i0Var.S) {
                        function5 = function3;
                        if (!Intrinsics.e(i0Var.U(), Integer.valueOf(iHashCode))) {
                        }
                        Function2 function1111114 = androidx.compose.ui.node.f.f7794d;
                        androidx.compose.runtime.j.r(i0Var, qVarD11116, function1111114);
                        n1.a(i0Var, n2.c(n2.e(nVar, 1.0f), 1.0f - f1110));
                        i0Var.j0(901425148);
                        if (z6) {
                            i0Var.j0(5004770);
                            if (i17 == 131072) {
                                z17 = true;
                            } else {
                                z17 = false;
                            }
                            objU9 = i0Var.U();
                            if (z17) {
                                objU9 = new in.swiggy.android.composer.feature.voiceSearch.ui.f(7, function1);
                                i0Var.t0(objU9);
                            } else {
                                objU9 = new in.swiggy.android.composer.feature.voiceSearch.ui.f(7, function1);
                                i0Var.t0(objU9);
                            }
                            Function0 function1111115 = (Function0) objU9;
                            i0Var.s(false);
                            b1 b1Var113 = new b1(eVar);
                            i0Var.j0(5004770);
                            zI2 = i0Var.i(bVar);
                            objU10 = i0Var.U();
                            if (zI2) {
                                objU10 = new in.swiggy.android.compose.search.result.overlays.g(bVar, 5);
                                i0Var.t0(objU10);
                            } else {
                                objU10 = new in.swiggy.android.compose.search.result.overlays.g(bVar, 5);
                                i0Var.t0(objU10);
                            }
                            i0Var.s(false);
                            f0.h(function1111115, p.d(n2.o(androidx.compose.foundation.layout.k.o(n1.f(b1Var113, (Function1) objU10), in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, kotlin.jvm.internal.m.j(i0Var, in.swiggy.android.dls.h.spacing_medium), 7), 44.0f), androidx.compose.ui.graphics.a0.f7014j, androidx.compose.foundation.shape.g.f4514a), false, b.f43994a, i0Var, 24576, 12);
                        }
                        i0Var.s(false);
                        i0Var.j0(5004770);
                        zI = i0Var.i(bVar);
                        objU7 = i0Var.U();
                        if (zI) {
                            objU7 = new in.swiggy.android.compose.search.result.overlays.g(bVar, 6);
                            i0Var.t0(objU7);
                        } else {
                            objU7 = new in.swiggy.android.compose.search.result.overlays.g(bVar, 6);
                            i0Var.t0(objU7);
                        }
                        i0Var.s(false);
                        q qVarThen113 = n1.f(nVar, (Function1) objU7).then(qVarE);
                        i0Var.j0(1849434622);
                        objU8 = i0Var.U();
                        if (objU8 == w0Var) {
                            objU8 = new in.swiggy.android.discovery.utils.cache.c(21);
                            i0Var.t0(objU8);
                        }
                        i0Var.s(false);
                        q qVarK113 = androidx.compose.foundation.layout.z2.k(androidx.compose.foundation.layout.k.o(p.d(androidx.compose.ui.draw.n.a(p.i(qVarThen113, lVar14, null, false, null, null, (Function0) objU8, 28), androidx.compose.foundation.shape.g.d(24.0f, 24.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 12)), androidx.compose.ui.graphics.a0.f7009e, u0Var12), in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, f1111, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 13));
                        z0 z0VarD113 = r.d(androidx.compose.ui.b.f6879a, false);
                        iHashCode2 = Long.hashCode(i0Var.T);
                        androidx.compose.runtime.internal.k kVarM1115 = i0Var.m();
                        q qVarD11117 = androidx.compose.ui.j.d(i0Var, qVarK113);
                        i0Var.n0();
                        if (i0Var.S) {
                            i0Var.l(function2);
                        } else {
                            i0Var.w0();
                        }
                        androidx.compose.runtime.j.r(i0Var, z0VarD113, function1111113);
                        androidx.compose.runtime.j.r(i0Var, kVarM1115, function5);
                        if (i0Var.S) {
                            w.A(iHashCode2, i0Var, iHashCode2, function4);
                        } else {
                            w.A(iHashCode2, i0Var, iHashCode2, function4);
                        }
                        androidx.compose.runtime.j.r(i0Var, qVarD11117, function1111114);
                        androidx.compose.runtime.internal.f fVar116 = fVar;
                        fVar116.invoke(androidx.compose.foundation.layout.w.f3660a, Boolean.valueOf(z11110), i0Var, Integer.valueOf(6 | ((i12 >> 18) & 896)));
                        z14 = true;
                        i0Var.s(true);
                        i0Var.s(true);
                        function6 = function1;
                        qVar2 = nVar;
                        f6 = f1110;
                        f7 = f1111;
                        j3 = j15;
                        z15 = z11111;
                        z16 = z211;
                        fVar2 = fVar116;
                    } else {
                        function5 = function3;
                    }
                    w.A(iHashCode, i0Var, iHashCode, function4);
                    Function2 function1111116 = androidx.compose.ui.node.f.f7794d;
                    androidx.compose.runtime.j.r(i0Var, qVarD11116, function1111116);
                    n1.a(i0Var, n2.c(n2.e(nVar, 1.0f), 1.0f - f1110));
                    i0Var.j0(901425148);
                    if (z6) {
                        i0Var.j0(5004770);
                        if (i17 == 131072) {
                            z17 = true;
                        } else {
                            z17 = false;
                        }
                        objU9 = i0Var.U();
                        if (z17) {
                            objU9 = new in.swiggy.android.composer.feature.voiceSearch.ui.f(7, function1);
                            i0Var.t0(objU9);
                        } else {
                            objU9 = new in.swiggy.android.composer.feature.voiceSearch.ui.f(7, function1);
                            i0Var.t0(objU9);
                        }
                        Function0 function1111117 = (Function0) objU9;
                        i0Var.s(false);
                        b1 b1Var114 = new b1(eVar);
                        i0Var.j0(5004770);
                        zI2 = i0Var.i(bVar);
                        objU10 = i0Var.U();
                        if (zI2) {
                            objU10 = new in.swiggy.android.compose.search.result.overlays.g(bVar, 5);
                            i0Var.t0(objU10);
                        } else {
                            objU10 = new in.swiggy.android.compose.search.result.overlays.g(bVar, 5);
                            i0Var.t0(objU10);
                        }
                        i0Var.s(false);
                        f0.h(function1111117, p.d(n2.o(androidx.compose.foundation.layout.k.o(n1.f(b1Var114, (Function1) objU10), in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, kotlin.jvm.internal.m.j(i0Var, in.swiggy.android.dls.h.spacing_medium), 7), 44.0f), androidx.compose.ui.graphics.a0.f7014j, androidx.compose.foundation.shape.g.f4514a), false, b.f43994a, i0Var, 24576, 12);
                    }
                    i0Var.s(false);
                    i0Var.j0(5004770);
                    zI = i0Var.i(bVar);
                    objU7 = i0Var.U();
                    if (zI) {
                        objU7 = new in.swiggy.android.compose.search.result.overlays.g(bVar, 6);
                        i0Var.t0(objU7);
                    } else {
                        objU7 = new in.swiggy.android.compose.search.result.overlays.g(bVar, 6);
                        i0Var.t0(objU7);
                    }
                    i0Var.s(false);
                    q qVarThen114 = n1.f(nVar, (Function1) objU7).then(qVarE);
                    i0Var.j0(1849434622);
                    objU8 = i0Var.U();
                    if (objU8 == w0Var) {
                        objU8 = new in.swiggy.android.discovery.utils.cache.c(21);
                        i0Var.t0(objU8);
                    }
                    i0Var.s(false);
                    q qVarK114 = androidx.compose.foundation.layout.z2.k(androidx.compose.foundation.layout.k.o(p.d(androidx.compose.ui.draw.n.a(p.i(qVarThen114, lVar14, null, false, null, null, (Function0) objU8, 28), androidx.compose.foundation.shape.g.d(24.0f, 24.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 12)), androidx.compose.ui.graphics.a0.f7009e, u0Var12), in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, f1111, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 13));
                    z0 z0VarD114 = r.d(androidx.compose.ui.b.f6879a, false);
                    iHashCode2 = Long.hashCode(i0Var.T);
                    androidx.compose.runtime.internal.k kVarM1116 = i0Var.m();
                    q qVarD11118 = androidx.compose.ui.j.d(i0Var, qVarK114);
                    i0Var.n0();
                    if (i0Var.S) {
                        i0Var.l(function2);
                    } else {
                        i0Var.w0();
                    }
                    androidx.compose.runtime.j.r(i0Var, z0VarD114, function1111113);
                    androidx.compose.runtime.j.r(i0Var, kVarM1116, function5);
                    if (i0Var.S) {
                        w.A(iHashCode2, i0Var, iHashCode2, function4);
                    } else {
                        w.A(iHashCode2, i0Var, iHashCode2, function4);
                    }
                    androidx.compose.runtime.j.r(i0Var, qVarD11118, function1111116);
                    androidx.compose.runtime.internal.f fVar117 = fVar;
                    fVar117.invoke(androidx.compose.foundation.layout.w.f3660a, Boolean.valueOf(z11110), i0Var, Integer.valueOf(6 | ((i12 >> 18) & 896)));
                    z14 = true;
                    i0Var.s(true);
                    i0Var.s(true);
                    function6 = function1;
                    qVar2 = nVar;
                    f6 = f1110;
                    f7 = f1111;
                    j3 = j15;
                    z15 = z11111;
                    z16 = z211;
                    fVar2 = fVar117;
                } else {
                    if (i20 != 0) {
                        f4 = 0.8f;
                    }
                    if (i4 != 0) {
                        jC = androidx.compose.ui.graphics.i0.c(3003121664L);
                    }
                    if (i6 != 0) {
                        f5 = 24.0f;
                    }
                    if (i8 != 0) {
                        z4 = true;
                    }
                    if (i10 != 0) {
                        function1 = null;
                    }
                    if (i14 != 0) {
                        z5 = false;
                    } else {
                        z5 = z3;
                    }
                    i0Var.j0(1849434622);
                    objU = i0Var.U();
                    w0Var = androidx.compose.runtime.l.f6605a;
                    if (objU == w0Var) {
                        objU = androidx.camera.camera2.internal.l.e(i0Var);
                    }
                    androidx.compose.foundation.interaction.l lVar15 = (androidx.compose.foundation.interaction.l) objU;
                    i0Var.s(false);
                    if (function1 != null) {
                        z6 = true;
                    } else {
                        z6 = false;
                    }
                    z2 z2Var13 = AndroidCompositionLocals_androidKt.b;
                    applicationContext = ((Context) i0Var.k(z2Var13)).getApplicationContext();
                    if (applicationContext instanceof l) {
                        lVar = (l) applicationContext;
                    } else {
                        lVar = null;
                    }
                    if (lVar != null) {
                        aVar = ((CommonAppApplication) lVar).v;
                        if (aVar == null) {
                            Intrinsics.l("remoteConfig");
                            throw null;
                        }
                        zA = ((in.swiggy.android.config.c) ((in.swiggy.android.commoninterfaces.e) aVar.get())).a("enable_dls_halfcard_compose", false);
                    } else {
                        zA = false;
                    }
                    applicationContext2 = ((Context) i0Var.k(z2Var13)).getApplicationContext();
                    if (applicationContext2 instanceof l) {
                        lVar2 = (l) applicationContext2;
                    } else {
                        lVar2 = null;
                    }
                    if (lVar2 != null) {
                        z7 = true;
                    } else {
                        z7 = false;
                    }
                    if (zA) {
                        z8 = false;
                    } else {
                        z8 = false;
                    }
                    float fJ13 = kotlin.jvm.internal.m.j(i0Var, in.swiggy.android.dls.h.half_card_max_width);
                    androidx.compose.ui.unit.d dVar13 = (androidx.compose.ui.unit.d) i0Var.k(i1.f8066h);
                    float f1112 = f4;
                    v1Var = (v1) ((v2) i0Var.k(i1.u));
                    float f1113 = f5;
                    if (v1Var.b == null) {
                        function7 = v1Var.f8150a;
                        if (function7 != null) {
                            k1Var = k1.f8076c;
                        } else {
                            k1Var = k1.f8076c;
                        }
                        v1Var.b = t.p(k1Var);
                        v1Var.f8150a = null;
                    }
                    h1 h1Var13 = v1Var.b;
                    h1Var13.getClass();
                    i16 = (int) (((k1) ((w2) h1Var13).getValue()).f8077a >> 32);
                    iS = dVar13.S(fJ13);
                    i0Var.j0(-1224400529);
                    boolean zE13 = i0Var.e(i16) | i0Var.e(iS);
                    if ((i12 & 29360128) == 8388608) {
                        z9 = true;
                    } else {
                        z9 = false;
                    }
                    zH = zE13 | z9 | i0Var.h(z7);
                    objU2 = i0Var.U();
                    if (zH) {
                        if (i16 <= 0) {
                            iS = 0;
                        } else if (z5) {
                            iS = kotlin.math.c.b(i16 * 0.6f);
                        } else if (z7) {
                            iS = i16;
                        } else {
                            iS = i16;
                        }
                        objU2 = Integer.valueOf(iS);
                        i0Var.t0(objU2);
                    } else {
                        if (i16 <= 0) {
                            iS = 0;
                        } else if (z5) {
                            iS = kotlin.math.c.b(i16 * 0.6f);
                        } else if (z7) {
                            iS = i16;
                        } else {
                            iS = i16;
                        }
                        objU2 = Integer.valueOf(iS);
                        i0Var.t0(objU2);
                    }
                    iIntValue = ((Number) objU2).intValue();
                    i0Var.s(false);
                    nVar = n.b;
                    if (1 <= iIntValue) {
                        qVarE = n2.e(nVar, 1.0f);
                    } else {
                        qVarE = n2.e(nVar, 1.0f);
                    }
                    i0Var.j0(1956905490);
                    fN0 = dVar13.n0(((Resources) i0Var.k(AndroidCompositionLocals_androidKt.f7933c)).getDisplayMetrics().heightPixels);
                    i0Var.s(false);
                    i0Var.j0(1849434622);
                    objU3 = i0Var.U();
                    if (objU3 == w0Var) {
                        objU3 = androidx.compose.animation.core.c.a(fN0);
                        i0Var.t0(objU3);
                    }
                    bVar = (androidx.compose.animation.core.b) objU3;
                    i0Var.s(false);
                    Unit unit13 = Unit.f87273a;
                    i0Var.j0(-1633490746);
                    zH2 = i0Var.h(z8) | i0Var.i(bVar);
                    objU4 = i0Var.U();
                    if (zH2) {
                        objU4 = new DlsHalfCard$DlsHalfCard$1$1(bVar, null, z8);
                        i0Var.t0(objU4);
                    } else {
                        objU4 = new DlsHalfCard$DlsHalfCard$1$1(bVar, null, z8);
                        i0Var.t0(objU4);
                    }
                    i0Var.s(false);
                    androidx.compose.runtime.j.g(i0Var, unit13, (Function2) objU4);
                    i0Var.j0(5004770);
                    i17 = i12 & 458752;
                    if (i17 == 131072) {
                        z10 = true;
                    } else {
                        z10 = false;
                    }
                    objU5 = i0Var.U();
                    if (z10) {
                        objU5 = new in.swiggy.android.composer.feature.voiceSearch.ui.f(5, function1);
                        i0Var.t0(objU5);
                    } else {
                        objU5 = new in.swiggy.android.composer.feature.voiceSearch.ui.f(5, function1);
                        i0Var.t0(objU5);
                    }
                    i0Var.s(false);
                    coil3.svg.internal.a.a(false, (Function0) objU5, i0Var, 0, 1);
                    k0 k0Var13 = n2.f3607c;
                    i0Var.j0(-1633490746);
                    if ((i12 & 3670016) == 1048576) {
                        z11 = true;
                    } else {
                        z11 = false;
                    }
                    if (i17 == 131072) {
                        z12 = true;
                    } else {
                        z12 = false;
                    }
                    z13 = z11 | z12;
                    objU6 = i0Var.U();
                    if (z13) {
                        objU6 = new in.swiggy.android.composer.feature.voiceSearch.ui.f(6, function1);
                        i0Var.t0(objU6);
                    } else {
                        objU6 = new in.swiggy.android.composer.feature.voiceSearch.ui.f(6, function1);
                        i0Var.t0(objU6);
                    }
                    i0Var.s(false);
                    q qVarI13 = p.i(k0Var13, lVar15, null, false, null, null, (Function0) objU6, 28);
                    u0 u0Var13 = androidx.compose.ui.graphics.i0.b;
                    q qVarD11119 = p.d(qVarI13, jC, u0Var13);
                    eVar = androidx.compose.ui.b.n;
                    boolean z11112 = z8;
                    long j16 = jC;
                    a0 a0VarA13 = z.a(androidx.compose.foundation.layout.k.f3588d, eVar, i0Var, 54);
                    iHashCode = Long.hashCode(i0Var.T);
                    androidx.compose.runtime.internal.k kVarM1117 = i0Var.m();
                    q qVarD111110 = androidx.compose.ui.j.d(i0Var, qVarD11119);
                    androidx.compose.ui.node.g.N0.getClass();
                    boolean z11113 = z5;
                    function2 = androidx.compose.ui.node.f.b;
                    i0Var.n0();
                    boolean z212 = z4;
                    if (i0Var.S) {
                        i0Var.l(function2);
                    } else {
                        i0Var.w0();
                    }
                    Function2 function1111118 = androidx.compose.ui.node.f.f7797g;
                    androidx.compose.runtime.j.r(i0Var, a0VarA13, function1111118);
                    function3 = androidx.compose.ui.node.f.f7796f;
                    androidx.compose.runtime.j.r(i0Var, kVarM1117, function3);
                    function4 = androidx.compose.ui.node.f.f7800j;
                    if (i0Var.S) {
                        function5 = function3;
                        if (!Intrinsics.e(i0Var.U(), Integer.valueOf(iHashCode))) {
                        }
                        Function2 function1111119 = androidx.compose.ui.node.f.f7794d;
                        androidx.compose.runtime.j.r(i0Var, qVarD111110, function1111119);
                        n1.a(i0Var, n2.c(n2.e(nVar, 1.0f), 1.0f - f1112));
                        i0Var.j0(901425148);
                        if (z6) {
                            i0Var.j0(5004770);
                            if (i17 == 131072) {
                                z17 = true;
                            } else {
                                z17 = false;
                            }
                            objU9 = i0Var.U();
                            if (z17) {
                                objU9 = new in.swiggy.android.composer.feature.voiceSearch.ui.f(7, function1);
                                i0Var.t0(objU9);
                            } else {
                                objU9 = new in.swiggy.android.composer.feature.voiceSearch.ui.f(7, function1);
                                i0Var.t0(objU9);
                            }
                            Function0 function11111110 = (Function0) objU9;
                            i0Var.s(false);
                            b1 b1Var115 = new b1(eVar);
                            i0Var.j0(5004770);
                            zI2 = i0Var.i(bVar);
                            objU10 = i0Var.U();
                            if (zI2) {
                                objU10 = new in.swiggy.android.compose.search.result.overlays.g(bVar, 5);
                                i0Var.t0(objU10);
                            } else {
                                objU10 = new in.swiggy.android.compose.search.result.overlays.g(bVar, 5);
                                i0Var.t0(objU10);
                            }
                            i0Var.s(false);
                            f0.h(function11111110, p.d(n2.o(androidx.compose.foundation.layout.k.o(n1.f(b1Var115, (Function1) objU10), in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, kotlin.jvm.internal.m.j(i0Var, in.swiggy.android.dls.h.spacing_medium), 7), 44.0f), androidx.compose.ui.graphics.a0.f7014j, androidx.compose.foundation.shape.g.f4514a), false, b.f43994a, i0Var, 24576, 12);
                        }
                        i0Var.s(false);
                        i0Var.j0(5004770);
                        zI = i0Var.i(bVar);
                        objU7 = i0Var.U();
                        if (zI) {
                            objU7 = new in.swiggy.android.compose.search.result.overlays.g(bVar, 6);
                            i0Var.t0(objU7);
                        } else {
                            objU7 = new in.swiggy.android.compose.search.result.overlays.g(bVar, 6);
                            i0Var.t0(objU7);
                        }
                        i0Var.s(false);
                        q qVarThen115 = n1.f(nVar, (Function1) objU7).then(qVarE);
                        i0Var.j0(1849434622);
                        objU8 = i0Var.U();
                        if (objU8 == w0Var) {
                            objU8 = new in.swiggy.android.discovery.utils.cache.c(21);
                            i0Var.t0(objU8);
                        }
                        i0Var.s(false);
                        q qVarK115 = androidx.compose.foundation.layout.z2.k(androidx.compose.foundation.layout.k.o(p.d(androidx.compose.ui.draw.n.a(p.i(qVarThen115, lVar15, null, false, null, null, (Function0) objU8, 28), androidx.compose.foundation.shape.g.d(24.0f, 24.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 12)), androidx.compose.ui.graphics.a0.f7009e, u0Var13), in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, f1113, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 13));
                        z0 z0VarD115 = r.d(androidx.compose.ui.b.f6879a, false);
                        iHashCode2 = Long.hashCode(i0Var.T);
                        androidx.compose.runtime.internal.k kVarM1118 = i0Var.m();
                        q qVarD111111 = androidx.compose.ui.j.d(i0Var, qVarK115);
                        i0Var.n0();
                        if (i0Var.S) {
                            i0Var.l(function2);
                        } else {
                            i0Var.w0();
                        }
                        androidx.compose.runtime.j.r(i0Var, z0VarD115, function1111118);
                        androidx.compose.runtime.j.r(i0Var, kVarM1118, function5);
                        if (i0Var.S) {
                            w.A(iHashCode2, i0Var, iHashCode2, function4);
                        } else {
                            w.A(iHashCode2, i0Var, iHashCode2, function4);
                        }
                        androidx.compose.runtime.j.r(i0Var, qVarD111111, function1111119);
                        androidx.compose.runtime.internal.f fVar118 = fVar;
                        fVar118.invoke(androidx.compose.foundation.layout.w.f3660a, Boolean.valueOf(z11112), i0Var, Integer.valueOf(6 | ((i12 >> 18) & 896)));
                        z14 = true;
                        i0Var.s(true);
                        i0Var.s(true);
                        function6 = function1;
                        qVar2 = nVar;
                        f6 = f1112;
                        f7 = f1113;
                        j3 = j16;
                        z15 = z11113;
                        z16 = z212;
                        fVar2 = fVar118;
                    } else {
                        function5 = function3;
                    }
                    w.A(iHashCode, i0Var, iHashCode, function4);
                    Function2 function11111111 = androidx.compose.ui.node.f.f7794d;
                    androidx.compose.runtime.j.r(i0Var, qVarD111110, function11111111);
                    n1.a(i0Var, n2.c(n2.e(nVar, 1.0f), 1.0f - f1112));
                    i0Var.j0(901425148);
                    if (z6) {
                        i0Var.j0(5004770);
                        if (i17 == 131072) {
                            z17 = true;
                        } else {
                            z17 = false;
                        }
                        objU9 = i0Var.U();
                        if (z17) {
                            objU9 = new in.swiggy.android.composer.feature.voiceSearch.ui.f(7, function1);
                            i0Var.t0(objU9);
                        } else {
                            objU9 = new in.swiggy.android.composer.feature.voiceSearch.ui.f(7, function1);
                            i0Var.t0(objU9);
                        }
                        Function0 function11111112 = (Function0) objU9;
                        i0Var.s(false);
                        b1 b1Var116 = new b1(eVar);
                        i0Var.j0(5004770);
                        zI2 = i0Var.i(bVar);
                        objU10 = i0Var.U();
                        if (zI2) {
                            objU10 = new in.swiggy.android.compose.search.result.overlays.g(bVar, 5);
                            i0Var.t0(objU10);
                        } else {
                            objU10 = new in.swiggy.android.compose.search.result.overlays.g(bVar, 5);
                            i0Var.t0(objU10);
                        }
                        i0Var.s(false);
                        f0.h(function11111112, p.d(n2.o(androidx.compose.foundation.layout.k.o(n1.f(b1Var116, (Function1) objU10), in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, kotlin.jvm.internal.m.j(i0Var, in.swiggy.android.dls.h.spacing_medium), 7), 44.0f), androidx.compose.ui.graphics.a0.f7014j, androidx.compose.foundation.shape.g.f4514a), false, b.f43994a, i0Var, 24576, 12);
                    }
                    i0Var.s(false);
                    i0Var.j0(5004770);
                    zI = i0Var.i(bVar);
                    objU7 = i0Var.U();
                    if (zI) {
                        objU7 = new in.swiggy.android.compose.search.result.overlays.g(bVar, 6);
                        i0Var.t0(objU7);
                    } else {
                        objU7 = new in.swiggy.android.compose.search.result.overlays.g(bVar, 6);
                        i0Var.t0(objU7);
                    }
                    i0Var.s(false);
                    q qVarThen116 = n1.f(nVar, (Function1) objU7).then(qVarE);
                    i0Var.j0(1849434622);
                    objU8 = i0Var.U();
                    if (objU8 == w0Var) {
                        objU8 = new in.swiggy.android.discovery.utils.cache.c(21);
                        i0Var.t0(objU8);
                    }
                    i0Var.s(false);
                    q qVarK116 = androidx.compose.foundation.layout.z2.k(androidx.compose.foundation.layout.k.o(p.d(androidx.compose.ui.draw.n.a(p.i(qVarThen116, lVar15, null, false, null, null, (Function0) objU8, 28), androidx.compose.foundation.shape.g.d(24.0f, 24.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 12)), androidx.compose.ui.graphics.a0.f7009e, u0Var13), in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, f1113, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 13));
                    z0 z0VarD116 = r.d(androidx.compose.ui.b.f6879a, false);
                    iHashCode2 = Long.hashCode(i0Var.T);
                    androidx.compose.runtime.internal.k kVarM1119 = i0Var.m();
                    q qVarD111112 = androidx.compose.ui.j.d(i0Var, qVarK116);
                    i0Var.n0();
                    if (i0Var.S) {
                        i0Var.l(function2);
                    } else {
                        i0Var.w0();
                    }
                    androidx.compose.runtime.j.r(i0Var, z0VarD116, function1111118);
                    androidx.compose.runtime.j.r(i0Var, kVarM1119, function5);
                    if (i0Var.S) {
                        w.A(iHashCode2, i0Var, iHashCode2, function4);
                    } else {
                        w.A(iHashCode2, i0Var, iHashCode2, function4);
                    }
                    androidx.compose.runtime.j.r(i0Var, qVarD111112, function11111111);
                    androidx.compose.runtime.internal.f fVar119 = fVar;
                    fVar119.invoke(androidx.compose.foundation.layout.w.f3660a, Boolean.valueOf(z11112), i0Var, Integer.valueOf(6 | ((i12 >> 18) & 896)));
                    z14 = true;
                    i0Var.s(true);
                    i0Var.s(true);
                    function6 = function1;
                    qVar2 = nVar;
                    f6 = f1112;
                    f7 = f1113;
                    j3 = j16;
                    z15 = z11113;
                    z16 = z212;
                    fVar2 = fVar119;
                }
                y1VarW = i0Var.w();
                if (y1VarW != null) {
                    y1VarW.f6839d = new Function2() { // from class: in.swiggy.android.dls.bottomhalfcards.g
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            ((Integer) obj2).getClass();
                            h.a(qVar2, f6, j3, f7, z16, function6, z14, z15, fVar2, (m) obj, androidx.compose.runtime.j.t(i2 | 1), i3);
                            return Unit.f87273a;
                        }
                    };
                }
            }
            i19 |= 24576;
            z4 = z;
            i10 = i3 & 32;
            if (i10 != 0) {
                i19 |= 196608;
                function1 = function0;
            } else {
                function1 = function0;
                if ((i2 & 196608) == 0) {
                    if (i0Var.i(function1)) {
                        i11 = 131072;
                    } else {
                        i11 = Streams.DEFAULT_BUFFER_SIZE;
                    }
                    i19 |= i11;
                }
            }
            i12 = i19 | 1572864;
            i13 = i19;
            i14 = i3 & 128;
            if (i14 != 0) {
                i12 = i13 | 14155776;
            } else if ((i2 & 12582912) == 0) {
                if (i0Var.h(z3)) {
                    i15 = 8388608;
                } else {
                    i15 = 4194304;
                }
                i12 |= i15;
            }
            if ((i2 & 100663296) == 0) {
                if (i0Var.i(fVar3)) {
                    i18 = 67108864;
                } else {
                    i18 = 33554432;
                }
                i12 |= i18;
            }
            if ((i12 & 38347923) == 38347922) {
                if (i20 != 0) {
                    f4 = 0.8f;
                }
                if (i4 != 0) {
                    jC = androidx.compose.ui.graphics.i0.c(3003121664L);
                }
                if (i6 != 0) {
                    f5 = 24.0f;
                }
                if (i8 != 0) {
                    z4 = true;
                }
                if (i10 != 0) {
                    function1 = null;
                }
                if (i14 != 0) {
                    z5 = false;
                } else {
                    z5 = z3;
                }
                i0Var.j0(1849434622);
                objU = i0Var.U();
                w0Var = androidx.compose.runtime.l.f6605a;
                if (objU == w0Var) {
                    objU = androidx.camera.camera2.internal.l.e(i0Var);
                }
                androidx.compose.foundation.interaction.l lVar16 = (androidx.compose.foundation.interaction.l) objU;
                i0Var.s(false);
                if (function1 != null) {
                    z6 = true;
                } else {
                    z6 = false;
                }
                z2 z2Var14 = AndroidCompositionLocals_androidKt.b;
                applicationContext = ((Context) i0Var.k(z2Var14)).getApplicationContext();
                if (applicationContext instanceof l) {
                    lVar = (l) applicationContext;
                } else {
                    lVar = null;
                }
                if (lVar != null) {
                    aVar = ((CommonAppApplication) lVar).v;
                    if (aVar == null) {
                        Intrinsics.l("remoteConfig");
                        throw null;
                    }
                    zA = ((in.swiggy.android.config.c) ((in.swiggy.android.commoninterfaces.e) aVar.get())).a("enable_dls_halfcard_compose", false);
                } else {
                    zA = false;
                }
                applicationContext2 = ((Context) i0Var.k(z2Var14)).getApplicationContext();
                if (applicationContext2 instanceof l) {
                    lVar2 = (l) applicationContext2;
                } else {
                    lVar2 = null;
                }
                if (lVar2 != null) {
                    z7 = true;
                } else {
                    z7 = false;
                }
                if (zA) {
                    z8 = false;
                } else {
                    z8 = false;
                }
                float fJ14 = kotlin.jvm.internal.m.j(i0Var, in.swiggy.android.dls.h.half_card_max_width);
                androidx.compose.ui.unit.d dVar14 = (androidx.compose.ui.unit.d) i0Var.k(i1.f8066h);
                float f1114 = f4;
                v1Var = (v1) ((v2) i0Var.k(i1.u));
                float f1115 = f5;
                if (v1Var.b == null) {
                    function7 = v1Var.f8150a;
                    if (function7 != null) {
                        k1Var = k1.f8076c;
                    } else {
                        k1Var = k1.f8076c;
                    }
                    v1Var.b = t.p(k1Var);
                    v1Var.f8150a = null;
                }
                h1 h1Var14 = v1Var.b;
                h1Var14.getClass();
                i16 = (int) (((k1) ((w2) h1Var14).getValue()).f8077a >> 32);
                iS = dVar14.S(fJ14);
                i0Var.j0(-1224400529);
                boolean zE14 = i0Var.e(i16) | i0Var.e(iS);
                if ((i12 & 29360128) == 8388608) {
                    z9 = true;
                } else {
                    z9 = false;
                }
                zH = zE14 | z9 | i0Var.h(z7);
                objU2 = i0Var.U();
                if (zH) {
                    if (i16 <= 0) {
                        iS = 0;
                    } else if (z5) {
                        iS = kotlin.math.c.b(i16 * 0.6f);
                    } else if (z7) {
                        iS = i16;
                    } else {
                        iS = i16;
                    }
                    objU2 = Integer.valueOf(iS);
                    i0Var.t0(objU2);
                } else {
                    if (i16 <= 0) {
                        iS = 0;
                    } else if (z5) {
                        iS = kotlin.math.c.b(i16 * 0.6f);
                    } else if (z7) {
                        iS = i16;
                    } else {
                        iS = i16;
                    }
                    objU2 = Integer.valueOf(iS);
                    i0Var.t0(objU2);
                }
                iIntValue = ((Number) objU2).intValue();
                i0Var.s(false);
                nVar = n.b;
                if (1 <= iIntValue) {
                    qVarE = n2.e(nVar, 1.0f);
                } else {
                    qVarE = n2.e(nVar, 1.0f);
                }
                i0Var.j0(1956905490);
                fN0 = dVar14.n0(((Resources) i0Var.k(AndroidCompositionLocals_androidKt.f7933c)).getDisplayMetrics().heightPixels);
                i0Var.s(false);
                i0Var.j0(1849434622);
                objU3 = i0Var.U();
                if (objU3 == w0Var) {
                    objU3 = androidx.compose.animation.core.c.a(fN0);
                    i0Var.t0(objU3);
                }
                bVar = (androidx.compose.animation.core.b) objU3;
                i0Var.s(false);
                Unit unit14 = Unit.f87273a;
                i0Var.j0(-1633490746);
                zH2 = i0Var.h(z8) | i0Var.i(bVar);
                objU4 = i0Var.U();
                if (zH2) {
                    objU4 = new DlsHalfCard$DlsHalfCard$1$1(bVar, null, z8);
                    i0Var.t0(objU4);
                } else {
                    objU4 = new DlsHalfCard$DlsHalfCard$1$1(bVar, null, z8);
                    i0Var.t0(objU4);
                }
                i0Var.s(false);
                androidx.compose.runtime.j.g(i0Var, unit14, (Function2) objU4);
                i0Var.j0(5004770);
                i17 = i12 & 458752;
                if (i17 == 131072) {
                    z10 = true;
                } else {
                    z10 = false;
                }
                objU5 = i0Var.U();
                if (z10) {
                    objU5 = new in.swiggy.android.composer.feature.voiceSearch.ui.f(5, function1);
                    i0Var.t0(objU5);
                } else {
                    objU5 = new in.swiggy.android.composer.feature.voiceSearch.ui.f(5, function1);
                    i0Var.t0(objU5);
                }
                i0Var.s(false);
                coil3.svg.internal.a.a(false, (Function0) objU5, i0Var, 0, 1);
                k0 k0Var14 = n2.f3607c;
                i0Var.j0(-1633490746);
                if ((i12 & 3670016) == 1048576) {
                    z11 = true;
                } else {
                    z11 = false;
                }
                if (i17 == 131072) {
                    z12 = true;
                } else {
                    z12 = false;
                }
                z13 = z11 | z12;
                objU6 = i0Var.U();
                if (z13) {
                    objU6 = new in.swiggy.android.composer.feature.voiceSearch.ui.f(6, function1);
                    i0Var.t0(objU6);
                } else {
                    objU6 = new in.swiggy.android.composer.feature.voiceSearch.ui.f(6, function1);
                    i0Var.t0(objU6);
                }
                i0Var.s(false);
                q qVarI14 = p.i(k0Var14, lVar16, null, false, null, null, (Function0) objU6, 28);
                u0 u0Var14 = androidx.compose.ui.graphics.i0.b;
                q qVarD111113 = p.d(qVarI14, jC, u0Var14);
                eVar = androidx.compose.ui.b.n;
                boolean z11114 = z8;
                long j17 = jC;
                a0 a0VarA14 = z.a(androidx.compose.foundation.layout.k.f3588d, eVar, i0Var, 54);
                iHashCode = Long.hashCode(i0Var.T);
                androidx.compose.runtime.internal.k kVarM11110 = i0Var.m();
                q qVarD111114 = androidx.compose.ui.j.d(i0Var, qVarD111113);
                androidx.compose.ui.node.g.N0.getClass();
                boolean z11115 = z5;
                function2 = androidx.compose.ui.node.f.b;
                i0Var.n0();
                boolean z213 = z4;
                if (i0Var.S) {
                    i0Var.l(function2);
                } else {
                    i0Var.w0();
                }
                Function2 function11111113 = androidx.compose.ui.node.f.f7797g;
                androidx.compose.runtime.j.r(i0Var, a0VarA14, function11111113);
                function3 = androidx.compose.ui.node.f.f7796f;
                androidx.compose.runtime.j.r(i0Var, kVarM11110, function3);
                function4 = androidx.compose.ui.node.f.f7800j;
                if (i0Var.S) {
                    function5 = function3;
                    if (!Intrinsics.e(i0Var.U(), Integer.valueOf(iHashCode))) {
                    }
                    Function2 function11111114 = androidx.compose.ui.node.f.f7794d;
                    androidx.compose.runtime.j.r(i0Var, qVarD111114, function11111114);
                    n1.a(i0Var, n2.c(n2.e(nVar, 1.0f), 1.0f - f1114));
                    i0Var.j0(901425148);
                    if (z6) {
                        i0Var.j0(5004770);
                        if (i17 == 131072) {
                            z17 = true;
                        } else {
                            z17 = false;
                        }
                        objU9 = i0Var.U();
                        if (z17) {
                            objU9 = new in.swiggy.android.composer.feature.voiceSearch.ui.f(7, function1);
                            i0Var.t0(objU9);
                        } else {
                            objU9 = new in.swiggy.android.composer.feature.voiceSearch.ui.f(7, function1);
                            i0Var.t0(objU9);
                        }
                        Function0 function11111115 = (Function0) objU9;
                        i0Var.s(false);
                        b1 b1Var117 = new b1(eVar);
                        i0Var.j0(5004770);
                        zI2 = i0Var.i(bVar);
                        objU10 = i0Var.U();
                        if (zI2) {
                            objU10 = new in.swiggy.android.compose.search.result.overlays.g(bVar, 5);
                            i0Var.t0(objU10);
                        } else {
                            objU10 = new in.swiggy.android.compose.search.result.overlays.g(bVar, 5);
                            i0Var.t0(objU10);
                        }
                        i0Var.s(false);
                        f0.h(function11111115, p.d(n2.o(androidx.compose.foundation.layout.k.o(n1.f(b1Var117, (Function1) objU10), in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, kotlin.jvm.internal.m.j(i0Var, in.swiggy.android.dls.h.spacing_medium), 7), 44.0f), androidx.compose.ui.graphics.a0.f7014j, androidx.compose.foundation.shape.g.f4514a), false, b.f43994a, i0Var, 24576, 12);
                    }
                    i0Var.s(false);
                    i0Var.j0(5004770);
                    zI = i0Var.i(bVar);
                    objU7 = i0Var.U();
                    if (zI) {
                        objU7 = new in.swiggy.android.compose.search.result.overlays.g(bVar, 6);
                        i0Var.t0(objU7);
                    } else {
                        objU7 = new in.swiggy.android.compose.search.result.overlays.g(bVar, 6);
                        i0Var.t0(objU7);
                    }
                    i0Var.s(false);
                    q qVarThen117 = n1.f(nVar, (Function1) objU7).then(qVarE);
                    i0Var.j0(1849434622);
                    objU8 = i0Var.U();
                    if (objU8 == w0Var) {
                        objU8 = new in.swiggy.android.discovery.utils.cache.c(21);
                        i0Var.t0(objU8);
                    }
                    i0Var.s(false);
                    q qVarK117 = androidx.compose.foundation.layout.z2.k(androidx.compose.foundation.layout.k.o(p.d(androidx.compose.ui.draw.n.a(p.i(qVarThen117, lVar16, null, false, null, null, (Function0) objU8, 28), androidx.compose.foundation.shape.g.d(24.0f, 24.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 12)), androidx.compose.ui.graphics.a0.f7009e, u0Var14), in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, f1115, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 13));
                    z0 z0VarD117 = r.d(androidx.compose.ui.b.f6879a, false);
                    iHashCode2 = Long.hashCode(i0Var.T);
                    androidx.compose.runtime.internal.k kVarM11111 = i0Var.m();
                    q qVarD111115 = androidx.compose.ui.j.d(i0Var, qVarK117);
                    i0Var.n0();
                    if (i0Var.S) {
                        i0Var.l(function2);
                    } else {
                        i0Var.w0();
                    }
                    androidx.compose.runtime.j.r(i0Var, z0VarD117, function11111113);
                    androidx.compose.runtime.j.r(i0Var, kVarM11111, function5);
                    if (i0Var.S) {
                        w.A(iHashCode2, i0Var, iHashCode2, function4);
                    } else {
                        w.A(iHashCode2, i0Var, iHashCode2, function4);
                    }
                    androidx.compose.runtime.j.r(i0Var, qVarD111115, function11111114);
                    androidx.compose.runtime.internal.f fVar1110 = fVar;
                    fVar1110.invoke(androidx.compose.foundation.layout.w.f3660a, Boolean.valueOf(z11114), i0Var, Integer.valueOf(6 | ((i12 >> 18) & 896)));
                    z14 = true;
                    i0Var.s(true);
                    i0Var.s(true);
                    function6 = function1;
                    qVar2 = nVar;
                    f6 = f1114;
                    f7 = f1115;
                    j3 = j17;
                    z15 = z11115;
                    z16 = z213;
                    fVar2 = fVar1110;
                } else {
                    function5 = function3;
                }
                w.A(iHashCode, i0Var, iHashCode, function4);
                Function2 function11111116 = androidx.compose.ui.node.f.f7794d;
                androidx.compose.runtime.j.r(i0Var, qVarD111114, function11111116);
                n1.a(i0Var, n2.c(n2.e(nVar, 1.0f), 1.0f - f1114));
                i0Var.j0(901425148);
                if (z6) {
                    i0Var.j0(5004770);
                    if (i17 == 131072) {
                        z17 = true;
                    } else {
                        z17 = false;
                    }
                    objU9 = i0Var.U();
                    if (z17) {
                        objU9 = new in.swiggy.android.composer.feature.voiceSearch.ui.f(7, function1);
                        i0Var.t0(objU9);
                    } else {
                        objU9 = new in.swiggy.android.composer.feature.voiceSearch.ui.f(7, function1);
                        i0Var.t0(objU9);
                    }
                    Function0 function11111117 = (Function0) objU9;
                    i0Var.s(false);
                    b1 b1Var118 = new b1(eVar);
                    i0Var.j0(5004770);
                    zI2 = i0Var.i(bVar);
                    objU10 = i0Var.U();
                    if (zI2) {
                        objU10 = new in.swiggy.android.compose.search.result.overlays.g(bVar, 5);
                        i0Var.t0(objU10);
                    } else {
                        objU10 = new in.swiggy.android.compose.search.result.overlays.g(bVar, 5);
                        i0Var.t0(objU10);
                    }
                    i0Var.s(false);
                    f0.h(function11111117, p.d(n2.o(androidx.compose.foundation.layout.k.o(n1.f(b1Var118, (Function1) objU10), in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, kotlin.jvm.internal.m.j(i0Var, in.swiggy.android.dls.h.spacing_medium), 7), 44.0f), androidx.compose.ui.graphics.a0.f7014j, androidx.compose.foundation.shape.g.f4514a), false, b.f43994a, i0Var, 24576, 12);
                }
                i0Var.s(false);
                i0Var.j0(5004770);
                zI = i0Var.i(bVar);
                objU7 = i0Var.U();
                if (zI) {
                    objU7 = new in.swiggy.android.compose.search.result.overlays.g(bVar, 6);
                    i0Var.t0(objU7);
                } else {
                    objU7 = new in.swiggy.android.compose.search.result.overlays.g(bVar, 6);
                    i0Var.t0(objU7);
                }
                i0Var.s(false);
                q qVarThen118 = n1.f(nVar, (Function1) objU7).then(qVarE);
                i0Var.j0(1849434622);
                objU8 = i0Var.U();
                if (objU8 == w0Var) {
                    objU8 = new in.swiggy.android.discovery.utils.cache.c(21);
                    i0Var.t0(objU8);
                }
                i0Var.s(false);
                q qVarK118 = androidx.compose.foundation.layout.z2.k(androidx.compose.foundation.layout.k.o(p.d(androidx.compose.ui.draw.n.a(p.i(qVarThen118, lVar16, null, false, null, null, (Function0) objU8, 28), androidx.compose.foundation.shape.g.d(24.0f, 24.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 12)), androidx.compose.ui.graphics.a0.f7009e, u0Var14), in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, f1115, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 13));
                z0 z0VarD118 = r.d(androidx.compose.ui.b.f6879a, false);
                iHashCode2 = Long.hashCode(i0Var.T);
                androidx.compose.runtime.internal.k kVarM11112 = i0Var.m();
                q qVarD111116 = androidx.compose.ui.j.d(i0Var, qVarK118);
                i0Var.n0();
                if (i0Var.S) {
                    i0Var.l(function2);
                } else {
                    i0Var.w0();
                }
                androidx.compose.runtime.j.r(i0Var, z0VarD118, function11111113);
                androidx.compose.runtime.j.r(i0Var, kVarM11112, function5);
                if (i0Var.S) {
                    w.A(iHashCode2, i0Var, iHashCode2, function4);
                } else {
                    w.A(iHashCode2, i0Var, iHashCode2, function4);
                }
                androidx.compose.runtime.j.r(i0Var, qVarD111116, function11111116);
                androidx.compose.runtime.internal.f fVar1111 = fVar;
                fVar1111.invoke(androidx.compose.foundation.layout.w.f3660a, Boolean.valueOf(z11114), i0Var, Integer.valueOf(6 | ((i12 >> 18) & 896)));
                z14 = true;
                i0Var.s(true);
                i0Var.s(true);
                function6 = function1;
                qVar2 = nVar;
                f6 = f1114;
                f7 = f1115;
                j3 = j17;
                z15 = z11115;
                z16 = z213;
                fVar2 = fVar1111;
            } else {
                if (i20 != 0) {
                    f4 = 0.8f;
                }
                if (i4 != 0) {
                    jC = androidx.compose.ui.graphics.i0.c(3003121664L);
                }
                if (i6 != 0) {
                    f5 = 24.0f;
                }
                if (i8 != 0) {
                    z4 = true;
                }
                if (i10 != 0) {
                    function1 = null;
                }
                if (i14 != 0) {
                    z5 = false;
                } else {
                    z5 = z3;
                }
                i0Var.j0(1849434622);
                objU = i0Var.U();
                w0Var = androidx.compose.runtime.l.f6605a;
                if (objU == w0Var) {
                    objU = androidx.camera.camera2.internal.l.e(i0Var);
                }
                androidx.compose.foundation.interaction.l lVar17 = (androidx.compose.foundation.interaction.l) objU;
                i0Var.s(false);
                if (function1 != null) {
                    z6 = true;
                } else {
                    z6 = false;
                }
                z2 z2Var15 = AndroidCompositionLocals_androidKt.b;
                applicationContext = ((Context) i0Var.k(z2Var15)).getApplicationContext();
                if (applicationContext instanceof l) {
                    lVar = (l) applicationContext;
                } else {
                    lVar = null;
                }
                if (lVar != null) {
                    aVar = ((CommonAppApplication) lVar).v;
                    if (aVar == null) {
                        Intrinsics.l("remoteConfig");
                        throw null;
                    }
                    zA = ((in.swiggy.android.config.c) ((in.swiggy.android.commoninterfaces.e) aVar.get())).a("enable_dls_halfcard_compose", false);
                } else {
                    zA = false;
                }
                applicationContext2 = ((Context) i0Var.k(z2Var15)).getApplicationContext();
                if (applicationContext2 instanceof l) {
                    lVar2 = (l) applicationContext2;
                } else {
                    lVar2 = null;
                }
                if (lVar2 != null) {
                    z7 = true;
                } else {
                    z7 = false;
                }
                if (zA) {
                    z8 = false;
                } else {
                    z8 = false;
                }
                float fJ15 = kotlin.jvm.internal.m.j(i0Var, in.swiggy.android.dls.h.half_card_max_width);
                androidx.compose.ui.unit.d dVar15 = (androidx.compose.ui.unit.d) i0Var.k(i1.f8066h);
                float f1116 = f4;
                v1Var = (v1) ((v2) i0Var.k(i1.u));
                float f1117 = f5;
                if (v1Var.b == null) {
                    function7 = v1Var.f8150a;
                    if (function7 != null) {
                        k1Var = k1.f8076c;
                    } else {
                        k1Var = k1.f8076c;
                    }
                    v1Var.b = t.p(k1Var);
                    v1Var.f8150a = null;
                }
                h1 h1Var15 = v1Var.b;
                h1Var15.getClass();
                i16 = (int) (((k1) ((w2) h1Var15).getValue()).f8077a >> 32);
                iS = dVar15.S(fJ15);
                i0Var.j0(-1224400529);
                boolean zE15 = i0Var.e(i16) | i0Var.e(iS);
                if ((i12 & 29360128) == 8388608) {
                    z9 = true;
                } else {
                    z9 = false;
                }
                zH = zE15 | z9 | i0Var.h(z7);
                objU2 = i0Var.U();
                if (zH) {
                    if (i16 <= 0) {
                        iS = 0;
                    } else if (z5) {
                        iS = kotlin.math.c.b(i16 * 0.6f);
                    } else if (z7) {
                        iS = i16;
                    } else {
                        iS = i16;
                    }
                    objU2 = Integer.valueOf(iS);
                    i0Var.t0(objU2);
                } else {
                    if (i16 <= 0) {
                        iS = 0;
                    } else if (z5) {
                        iS = kotlin.math.c.b(i16 * 0.6f);
                    } else if (z7) {
                        iS = i16;
                    } else {
                        iS = i16;
                    }
                    objU2 = Integer.valueOf(iS);
                    i0Var.t0(objU2);
                }
                iIntValue = ((Number) objU2).intValue();
                i0Var.s(false);
                nVar = n.b;
                if (1 <= iIntValue) {
                    qVarE = n2.e(nVar, 1.0f);
                } else {
                    qVarE = n2.e(nVar, 1.0f);
                }
                i0Var.j0(1956905490);
                fN0 = dVar15.n0(((Resources) i0Var.k(AndroidCompositionLocals_androidKt.f7933c)).getDisplayMetrics().heightPixels);
                i0Var.s(false);
                i0Var.j0(1849434622);
                objU3 = i0Var.U();
                if (objU3 == w0Var) {
                    objU3 = androidx.compose.animation.core.c.a(fN0);
                    i0Var.t0(objU3);
                }
                bVar = (androidx.compose.animation.core.b) objU3;
                i0Var.s(false);
                Unit unit15 = Unit.f87273a;
                i0Var.j0(-1633490746);
                zH2 = i0Var.h(z8) | i0Var.i(bVar);
                objU4 = i0Var.U();
                if (zH2) {
                    objU4 = new DlsHalfCard$DlsHalfCard$1$1(bVar, null, z8);
                    i0Var.t0(objU4);
                } else {
                    objU4 = new DlsHalfCard$DlsHalfCard$1$1(bVar, null, z8);
                    i0Var.t0(objU4);
                }
                i0Var.s(false);
                androidx.compose.runtime.j.g(i0Var, unit15, (Function2) objU4);
                i0Var.j0(5004770);
                i17 = i12 & 458752;
                if (i17 == 131072) {
                    z10 = true;
                } else {
                    z10 = false;
                }
                objU5 = i0Var.U();
                if (z10) {
                    objU5 = new in.swiggy.android.composer.feature.voiceSearch.ui.f(5, function1);
                    i0Var.t0(objU5);
                } else {
                    objU5 = new in.swiggy.android.composer.feature.voiceSearch.ui.f(5, function1);
                    i0Var.t0(objU5);
                }
                i0Var.s(false);
                coil3.svg.internal.a.a(false, (Function0) objU5, i0Var, 0, 1);
                k0 k0Var15 = n2.f3607c;
                i0Var.j0(-1633490746);
                if ((i12 & 3670016) == 1048576) {
                    z11 = true;
                } else {
                    z11 = false;
                }
                if (i17 == 131072) {
                    z12 = true;
                } else {
                    z12 = false;
                }
                z13 = z11 | z12;
                objU6 = i0Var.U();
                if (z13) {
                    objU6 = new in.swiggy.android.composer.feature.voiceSearch.ui.f(6, function1);
                    i0Var.t0(objU6);
                } else {
                    objU6 = new in.swiggy.android.composer.feature.voiceSearch.ui.f(6, function1);
                    i0Var.t0(objU6);
                }
                i0Var.s(false);
                q qVarI15 = p.i(k0Var15, lVar17, null, false, null, null, (Function0) objU6, 28);
                u0 u0Var15 = androidx.compose.ui.graphics.i0.b;
                q qVarD111117 = p.d(qVarI15, jC, u0Var15);
                eVar = androidx.compose.ui.b.n;
                boolean z11116 = z8;
                long j18 = jC;
                a0 a0VarA15 = z.a(androidx.compose.foundation.layout.k.f3588d, eVar, i0Var, 54);
                iHashCode = Long.hashCode(i0Var.T);
                androidx.compose.runtime.internal.k kVarM11113 = i0Var.m();
                q qVarD111118 = androidx.compose.ui.j.d(i0Var, qVarD111117);
                androidx.compose.ui.node.g.N0.getClass();
                boolean z11117 = z5;
                function2 = androidx.compose.ui.node.f.b;
                i0Var.n0();
                boolean z214 = z4;
                if (i0Var.S) {
                    i0Var.l(function2);
                } else {
                    i0Var.w0();
                }
                Function2 function11111118 = androidx.compose.ui.node.f.f7797g;
                androidx.compose.runtime.j.r(i0Var, a0VarA15, function11111118);
                function3 = androidx.compose.ui.node.f.f7796f;
                androidx.compose.runtime.j.r(i0Var, kVarM11113, function3);
                function4 = androidx.compose.ui.node.f.f7800j;
                if (i0Var.S) {
                    function5 = function3;
                    if (!Intrinsics.e(i0Var.U(), Integer.valueOf(iHashCode))) {
                    }
                    Function2 function11111119 = androidx.compose.ui.node.f.f7794d;
                    androidx.compose.runtime.j.r(i0Var, qVarD111118, function11111119);
                    n1.a(i0Var, n2.c(n2.e(nVar, 1.0f), 1.0f - f1116));
                    i0Var.j0(901425148);
                    if (z6) {
                        i0Var.j0(5004770);
                        if (i17 == 131072) {
                            z17 = true;
                        } else {
                            z17 = false;
                        }
                        objU9 = i0Var.U();
                        if (z17) {
                            objU9 = new in.swiggy.android.composer.feature.voiceSearch.ui.f(7, function1);
                            i0Var.t0(objU9);
                        } else {
                            objU9 = new in.swiggy.android.composer.feature.voiceSearch.ui.f(7, function1);
                            i0Var.t0(objU9);
                        }
                        Function0 function111111110 = (Function0) objU9;
                        i0Var.s(false);
                        b1 b1Var119 = new b1(eVar);
                        i0Var.j0(5004770);
                        zI2 = i0Var.i(bVar);
                        objU10 = i0Var.U();
                        if (zI2) {
                            objU10 = new in.swiggy.android.compose.search.result.overlays.g(bVar, 5);
                            i0Var.t0(objU10);
                        } else {
                            objU10 = new in.swiggy.android.compose.search.result.overlays.g(bVar, 5);
                            i0Var.t0(objU10);
                        }
                        i0Var.s(false);
                        f0.h(function111111110, p.d(n2.o(androidx.compose.foundation.layout.k.o(n1.f(b1Var119, (Function1) objU10), in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, kotlin.jvm.internal.m.j(i0Var, in.swiggy.android.dls.h.spacing_medium), 7), 44.0f), androidx.compose.ui.graphics.a0.f7014j, androidx.compose.foundation.shape.g.f4514a), false, b.f43994a, i0Var, 24576, 12);
                    }
                    i0Var.s(false);
                    i0Var.j0(5004770);
                    zI = i0Var.i(bVar);
                    objU7 = i0Var.U();
                    if (zI) {
                        objU7 = new in.swiggy.android.compose.search.result.overlays.g(bVar, 6);
                        i0Var.t0(objU7);
                    } else {
                        objU7 = new in.swiggy.android.compose.search.result.overlays.g(bVar, 6);
                        i0Var.t0(objU7);
                    }
                    i0Var.s(false);
                    q qVarThen119 = n1.f(nVar, (Function1) objU7).then(qVarE);
                    i0Var.j0(1849434622);
                    objU8 = i0Var.U();
                    if (objU8 == w0Var) {
                        objU8 = new in.swiggy.android.discovery.utils.cache.c(21);
                        i0Var.t0(objU8);
                    }
                    i0Var.s(false);
                    q qVarK119 = androidx.compose.foundation.layout.z2.k(androidx.compose.foundation.layout.k.o(p.d(androidx.compose.ui.draw.n.a(p.i(qVarThen119, lVar17, null, false, null, null, (Function0) objU8, 28), androidx.compose.foundation.shape.g.d(24.0f, 24.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 12)), androidx.compose.ui.graphics.a0.f7009e, u0Var15), in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, f1117, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 13));
                    z0 z0VarD119 = r.d(androidx.compose.ui.b.f6879a, false);
                    iHashCode2 = Long.hashCode(i0Var.T);
                    androidx.compose.runtime.internal.k kVarM11114 = i0Var.m();
                    q qVarD111119 = androidx.compose.ui.j.d(i0Var, qVarK119);
                    i0Var.n0();
                    if (i0Var.S) {
                        i0Var.l(function2);
                    } else {
                        i0Var.w0();
                    }
                    androidx.compose.runtime.j.r(i0Var, z0VarD119, function11111118);
                    androidx.compose.runtime.j.r(i0Var, kVarM11114, function5);
                    if (i0Var.S) {
                        w.A(iHashCode2, i0Var, iHashCode2, function4);
                    } else {
                        w.A(iHashCode2, i0Var, iHashCode2, function4);
                    }
                    androidx.compose.runtime.j.r(i0Var, qVarD111119, function11111119);
                    androidx.compose.runtime.internal.f fVar1112 = fVar;
                    fVar1112.invoke(androidx.compose.foundation.layout.w.f3660a, Boolean.valueOf(z11116), i0Var, Integer.valueOf(6 | ((i12 >> 18) & 896)));
                    z14 = true;
                    i0Var.s(true);
                    i0Var.s(true);
                    function6 = function1;
                    qVar2 = nVar;
                    f6 = f1116;
                    f7 = f1117;
                    j3 = j18;
                    z15 = z11117;
                    z16 = z214;
                    fVar2 = fVar1112;
                } else {
                    function5 = function3;
                }
                w.A(iHashCode, i0Var, iHashCode, function4);
                Function2 function111111111 = androidx.compose.ui.node.f.f7794d;
                androidx.compose.runtime.j.r(i0Var, qVarD111118, function111111111);
                n1.a(i0Var, n2.c(n2.e(nVar, 1.0f), 1.0f - f1116));
                i0Var.j0(901425148);
                if (z6) {
                    i0Var.j0(5004770);
                    if (i17 == 131072) {
                        z17 = true;
                    } else {
                        z17 = false;
                    }
                    objU9 = i0Var.U();
                    if (z17) {
                        objU9 = new in.swiggy.android.composer.feature.voiceSearch.ui.f(7, function1);
                        i0Var.t0(objU9);
                    } else {
                        objU9 = new in.swiggy.android.composer.feature.voiceSearch.ui.f(7, function1);
                        i0Var.t0(objU9);
                    }
                    Function0 function111111112 = (Function0) objU9;
                    i0Var.s(false);
                    b1 b1Var1110 = new b1(eVar);
                    i0Var.j0(5004770);
                    zI2 = i0Var.i(bVar);
                    objU10 = i0Var.U();
                    if (zI2) {
                        objU10 = new in.swiggy.android.compose.search.result.overlays.g(bVar, 5);
                        i0Var.t0(objU10);
                    } else {
                        objU10 = new in.swiggy.android.compose.search.result.overlays.g(bVar, 5);
                        i0Var.t0(objU10);
                    }
                    i0Var.s(false);
                    f0.h(function111111112, p.d(n2.o(androidx.compose.foundation.layout.k.o(n1.f(b1Var1110, (Function1) objU10), in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, kotlin.jvm.internal.m.j(i0Var, in.swiggy.android.dls.h.spacing_medium), 7), 44.0f), androidx.compose.ui.graphics.a0.f7014j, androidx.compose.foundation.shape.g.f4514a), false, b.f43994a, i0Var, 24576, 12);
                }
                i0Var.s(false);
                i0Var.j0(5004770);
                zI = i0Var.i(bVar);
                objU7 = i0Var.U();
                if (zI) {
                    objU7 = new in.swiggy.android.compose.search.result.overlays.g(bVar, 6);
                    i0Var.t0(objU7);
                } else {
                    objU7 = new in.swiggy.android.compose.search.result.overlays.g(bVar, 6);
                    i0Var.t0(objU7);
                }
                i0Var.s(false);
                q qVarThen1110 = n1.f(nVar, (Function1) objU7).then(qVarE);
                i0Var.j0(1849434622);
                objU8 = i0Var.U();
                if (objU8 == w0Var) {
                    objU8 = new in.swiggy.android.discovery.utils.cache.c(21);
                    i0Var.t0(objU8);
                }
                i0Var.s(false);
                q qVarK1110 = androidx.compose.foundation.layout.z2.k(androidx.compose.foundation.layout.k.o(p.d(androidx.compose.ui.draw.n.a(p.i(qVarThen1110, lVar17, null, false, null, null, (Function0) objU8, 28), androidx.compose.foundation.shape.g.d(24.0f, 24.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 12)), androidx.compose.ui.graphics.a0.f7009e, u0Var15), in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, f1117, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 13));
                z0 z0VarD1110 = r.d(androidx.compose.ui.b.f6879a, false);
                iHashCode2 = Long.hashCode(i0Var.T);
                androidx.compose.runtime.internal.k kVarM11115 = i0Var.m();
                q qVarD1111110 = androidx.compose.ui.j.d(i0Var, qVarK1110);
                i0Var.n0();
                if (i0Var.S) {
                    i0Var.l(function2);
                } else {
                    i0Var.w0();
                }
                androidx.compose.runtime.j.r(i0Var, z0VarD1110, function11111118);
                androidx.compose.runtime.j.r(i0Var, kVarM11115, function5);
                if (i0Var.S) {
                    w.A(iHashCode2, i0Var, iHashCode2, function4);
                } else {
                    w.A(iHashCode2, i0Var, iHashCode2, function4);
                }
                androidx.compose.runtime.j.r(i0Var, qVarD1111110, function111111111);
                androidx.compose.runtime.internal.f fVar1113 = fVar;
                fVar1113.invoke(androidx.compose.foundation.layout.w.f3660a, Boolean.valueOf(z11116), i0Var, Integer.valueOf(6 | ((i12 >> 18) & 896)));
                z14 = true;
                i0Var.s(true);
                i0Var.s(true);
                function6 = function1;
                qVar2 = nVar;
                f6 = f1116;
                f7 = f1117;
                j3 = j18;
                z15 = z11117;
                z16 = z214;
                fVar2 = fVar1113;
            }
            y1VarW = i0Var.w();
            if (y1VarW != null) {
                y1VarW.f6839d = new Function2() { // from class: in.swiggy.android.dls.bottomhalfcards.g
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        ((Integer) obj2).getClass();
                        h.a(qVar2, f6, j3, f7, z16, function6, z14, z15, fVar2, (m) obj, androidx.compose.runtime.j.t(i2 | 1), i3);
                        return Unit.f87273a;
                    }
                };
            }
        }
        i19 = i2 | 54;
        f4 = f2;
        i4 = i3 & 4;
        if (i4 != 0) {
            if ((i2 & 384) == 0) {
                jC = j2;
                if (i0Var.f(jC)) {
                    i5 = 256;
                } else {
                    i5 = 128;
                }
                i19 |= i5;
            }
            i6 = i3 & 8;
            if (i6 != 0) {
                if ((i2 & 3072) == 0) {
                    f5 = f3;
                    if (i0Var.d(f5)) {
                        i7 = Barcode.FORMAT_PDF417;
                    } else {
                        i7 = 1024;
                    }
                    i19 |= i7;
                }
                i8 = i3 & 16;
                if (i8 != 0) {
                    if ((i2 & 24576) == 0) {
                        z4 = z;
                        if (i0Var.h(z4)) {
                            i9 = 16384;
                        } else {
                            i9 = 8192;
                        }
                        i19 |= i9;
                    }
                    i10 = i3 & 32;
                    if (i10 != 0) {
                        i19 |= 196608;
                        function1 = function0;
                    } else {
                        function1 = function0;
                        if ((i2 & 196608) == 0) {
                            if (i0Var.i(function1)) {
                                i11 = 131072;
                            } else {
                                i11 = Streams.DEFAULT_BUFFER_SIZE;
                            }
                            i19 |= i11;
                        }
                    }
                    i12 = i19 | 1572864;
                    i13 = i19;
                    i14 = i3 & 128;
                    if (i14 != 0) {
                        i12 = i13 | 14155776;
                    } else if ((i2 & 12582912) == 0) {
                        if (i0Var.h(z3)) {
                            i15 = 8388608;
                        } else {
                            i15 = 4194304;
                        }
                        i12 |= i15;
                    }
                    if ((i2 & 100663296) == 0) {
                        if (i0Var.i(fVar3)) {
                            i18 = 67108864;
                        } else {
                            i18 = 33554432;
                        }
                        i12 |= i18;
                    }
                    if ((i12 & 38347923) == 38347922) {
                        if (i20 != 0) {
                            f4 = 0.8f;
                        }
                        if (i4 != 0) {
                            jC = androidx.compose.ui.graphics.i0.c(3003121664L);
                        }
                        if (i6 != 0) {
                            f5 = 24.0f;
                        }
                        if (i8 != 0) {
                            z4 = true;
                        }
                        if (i10 != 0) {
                            function1 = null;
                        }
                        if (i14 != 0) {
                            z5 = false;
                        } else {
                            z5 = z3;
                        }
                        i0Var.j0(1849434622);
                        objU = i0Var.U();
                        w0Var = androidx.compose.runtime.l.f6605a;
                        if (objU == w0Var) {
                            objU = androidx.camera.camera2.internal.l.e(i0Var);
                        }
                        androidx.compose.foundation.interaction.l lVar18 = (androidx.compose.foundation.interaction.l) objU;
                        i0Var.s(false);
                        if (function1 != null) {
                            z6 = true;
                        } else {
                            z6 = false;
                        }
                        z2 z2Var16 = AndroidCompositionLocals_androidKt.b;
                        applicationContext = ((Context) i0Var.k(z2Var16)).getApplicationContext();
                        if (applicationContext instanceof l) {
                            lVar = (l) applicationContext;
                        } else {
                            lVar = null;
                        }
                        if (lVar != null) {
                            aVar = ((CommonAppApplication) lVar).v;
                            if (aVar == null) {
                                Intrinsics.l("remoteConfig");
                                throw null;
                            }
                            zA = ((in.swiggy.android.config.c) ((in.swiggy.android.commoninterfaces.e) aVar.get())).a("enable_dls_halfcard_compose", false);
                        } else {
                            zA = false;
                        }
                        applicationContext2 = ((Context) i0Var.k(z2Var16)).getApplicationContext();
                        if (applicationContext2 instanceof l) {
                            lVar2 = (l) applicationContext2;
                        } else {
                            lVar2 = null;
                        }
                        if (lVar2 != null) {
                            z7 = true;
                        } else {
                            z7 = false;
                        }
                        if (zA) {
                            z8 = false;
                        } else {
                            z8 = false;
                        }
                        float fJ16 = kotlin.jvm.internal.m.j(i0Var, in.swiggy.android.dls.h.half_card_max_width);
                        androidx.compose.ui.unit.d dVar16 = (androidx.compose.ui.unit.d) i0Var.k(i1.f8066h);
                        float f1118 = f4;
                        v1Var = (v1) ((v2) i0Var.k(i1.u));
                        float f1119 = f5;
                        if (v1Var.b == null) {
                            function7 = v1Var.f8150a;
                            if (function7 != null) {
                                k1Var = k1.f8076c;
                            } else {
                                k1Var = k1.f8076c;
                            }
                            v1Var.b = t.p(k1Var);
                            v1Var.f8150a = null;
                        }
                        h1 h1Var16 = v1Var.b;
                        h1Var16.getClass();
                        i16 = (int) (((k1) ((w2) h1Var16).getValue()).f8077a >> 32);
                        iS = dVar16.S(fJ16);
                        i0Var.j0(-1224400529);
                        boolean zE16 = i0Var.e(i16) | i0Var.e(iS);
                        if ((i12 & 29360128) == 8388608) {
                            z9 = true;
                        } else {
                            z9 = false;
                        }
                        zH = zE16 | z9 | i0Var.h(z7);
                        objU2 = i0Var.U();
                        if (zH) {
                            if (i16 <= 0) {
                                iS = 0;
                            } else if (z5) {
                                iS = kotlin.math.c.b(i16 * 0.6f);
                            } else if (z7) {
                                iS = i16;
                            } else {
                                iS = i16;
                            }
                            objU2 = Integer.valueOf(iS);
                            i0Var.t0(objU2);
                        } else {
                            if (i16 <= 0) {
                                iS = 0;
                            } else if (z5) {
                                iS = kotlin.math.c.b(i16 * 0.6f);
                            } else if (z7) {
                                iS = i16;
                            } else {
                                iS = i16;
                            }
                            objU2 = Integer.valueOf(iS);
                            i0Var.t0(objU2);
                        }
                        iIntValue = ((Number) objU2).intValue();
                        i0Var.s(false);
                        nVar = n.b;
                        if (1 <= iIntValue) {
                            qVarE = n2.e(nVar, 1.0f);
                        } else {
                            qVarE = n2.e(nVar, 1.0f);
                        }
                        i0Var.j0(1956905490);
                        fN0 = dVar16.n0(((Resources) i0Var.k(AndroidCompositionLocals_androidKt.f7933c)).getDisplayMetrics().heightPixels);
                        i0Var.s(false);
                        i0Var.j0(1849434622);
                        objU3 = i0Var.U();
                        if (objU3 == w0Var) {
                            objU3 = androidx.compose.animation.core.c.a(fN0);
                            i0Var.t0(objU3);
                        }
                        bVar = (androidx.compose.animation.core.b) objU3;
                        i0Var.s(false);
                        Unit unit16 = Unit.f87273a;
                        i0Var.j0(-1633490746);
                        zH2 = i0Var.h(z8) | i0Var.i(bVar);
                        objU4 = i0Var.U();
                        if (zH2) {
                            objU4 = new DlsHalfCard$DlsHalfCard$1$1(bVar, null, z8);
                            i0Var.t0(objU4);
                        } else {
                            objU4 = new DlsHalfCard$DlsHalfCard$1$1(bVar, null, z8);
                            i0Var.t0(objU4);
                        }
                        i0Var.s(false);
                        androidx.compose.runtime.j.g(i0Var, unit16, (Function2) objU4);
                        i0Var.j0(5004770);
                        i17 = i12 & 458752;
                        if (i17 == 131072) {
                            z10 = true;
                        } else {
                            z10 = false;
                        }
                        objU5 = i0Var.U();
                        if (z10) {
                            objU5 = new in.swiggy.android.composer.feature.voiceSearch.ui.f(5, function1);
                            i0Var.t0(objU5);
                        } else {
                            objU5 = new in.swiggy.android.composer.feature.voiceSearch.ui.f(5, function1);
                            i0Var.t0(objU5);
                        }
                        i0Var.s(false);
                        coil3.svg.internal.a.a(false, (Function0) objU5, i0Var, 0, 1);
                        k0 k0Var16 = n2.f3607c;
                        i0Var.j0(-1633490746);
                        if ((i12 & 3670016) == 1048576) {
                            z11 = true;
                        } else {
                            z11 = false;
                        }
                        if (i17 == 131072) {
                            z12 = true;
                        } else {
                            z12 = false;
                        }
                        z13 = z11 | z12;
                        objU6 = i0Var.U();
                        if (z13) {
                            objU6 = new in.swiggy.android.composer.feature.voiceSearch.ui.f(6, function1);
                            i0Var.t0(objU6);
                        } else {
                            objU6 = new in.swiggy.android.composer.feature.voiceSearch.ui.f(6, function1);
                            i0Var.t0(objU6);
                        }
                        i0Var.s(false);
                        q qVarI16 = p.i(k0Var16, lVar18, null, false, null, null, (Function0) objU6, 28);
                        u0 u0Var16 = androidx.compose.ui.graphics.i0.b;
                        q qVarD1111111 = p.d(qVarI16, jC, u0Var16);
                        eVar = androidx.compose.ui.b.n;
                        boolean z11118 = z8;
                        long j19 = jC;
                        a0 a0VarA16 = z.a(androidx.compose.foundation.layout.k.f3588d, eVar, i0Var, 54);
                        iHashCode = Long.hashCode(i0Var.T);
                        androidx.compose.runtime.internal.k kVarM11116 = i0Var.m();
                        q qVarD1111112 = androidx.compose.ui.j.d(i0Var, qVarD1111111);
                        androidx.compose.ui.node.g.N0.getClass();
                        boolean z11119 = z5;
                        function2 = androidx.compose.ui.node.f.b;
                        i0Var.n0();
                        boolean z215 = z4;
                        if (i0Var.S) {
                            i0Var.l(function2);
                        } else {
                            i0Var.w0();
                        }
                        Function2 function111111113 = androidx.compose.ui.node.f.f7797g;
                        androidx.compose.runtime.j.r(i0Var, a0VarA16, function111111113);
                        function3 = androidx.compose.ui.node.f.f7796f;
                        androidx.compose.runtime.j.r(i0Var, kVarM11116, function3);
                        function4 = androidx.compose.ui.node.f.f7800j;
                        if (i0Var.S) {
                            function5 = function3;
                            if (!Intrinsics.e(i0Var.U(), Integer.valueOf(iHashCode))) {
                            }
                            Function2 function111111114 = androidx.compose.ui.node.f.f7794d;
                            androidx.compose.runtime.j.r(i0Var, qVarD1111112, function111111114);
                            n1.a(i0Var, n2.c(n2.e(nVar, 1.0f), 1.0f - f1118));
                            i0Var.j0(901425148);
                            if (z6) {
                                i0Var.j0(5004770);
                                if (i17 == 131072) {
                                    z17 = true;
                                } else {
                                    z17 = false;
                                }
                                objU9 = i0Var.U();
                                if (z17) {
                                    objU9 = new in.swiggy.android.composer.feature.voiceSearch.ui.f(7, function1);
                                    i0Var.t0(objU9);
                                } else {
                                    objU9 = new in.swiggy.android.composer.feature.voiceSearch.ui.f(7, function1);
                                    i0Var.t0(objU9);
                                }
                                Function0 function111111115 = (Function0) objU9;
                                i0Var.s(false);
                                b1 b1Var1111 = new b1(eVar);
                                i0Var.j0(5004770);
                                zI2 = i0Var.i(bVar);
                                objU10 = i0Var.U();
                                if (zI2) {
                                    objU10 = new in.swiggy.android.compose.search.result.overlays.g(bVar, 5);
                                    i0Var.t0(objU10);
                                } else {
                                    objU10 = new in.swiggy.android.compose.search.result.overlays.g(bVar, 5);
                                    i0Var.t0(objU10);
                                }
                                i0Var.s(false);
                                f0.h(function111111115, p.d(n2.o(androidx.compose.foundation.layout.k.o(n1.f(b1Var1111, (Function1) objU10), in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, kotlin.jvm.internal.m.j(i0Var, in.swiggy.android.dls.h.spacing_medium), 7), 44.0f), androidx.compose.ui.graphics.a0.f7014j, androidx.compose.foundation.shape.g.f4514a), false, b.f43994a, i0Var, 24576, 12);
                            }
                            i0Var.s(false);
                            i0Var.j0(5004770);
                            zI = i0Var.i(bVar);
                            objU7 = i0Var.U();
                            if (zI) {
                                objU7 = new in.swiggy.android.compose.search.result.overlays.g(bVar, 6);
                                i0Var.t0(objU7);
                            } else {
                                objU7 = new in.swiggy.android.compose.search.result.overlays.g(bVar, 6);
                                i0Var.t0(objU7);
                            }
                            i0Var.s(false);
                            q qVarThen1111 = n1.f(nVar, (Function1) objU7).then(qVarE);
                            i0Var.j0(1849434622);
                            objU8 = i0Var.U();
                            if (objU8 == w0Var) {
                                objU8 = new in.swiggy.android.discovery.utils.cache.c(21);
                                i0Var.t0(objU8);
                            }
                            i0Var.s(false);
                            q qVarK1111 = androidx.compose.foundation.layout.z2.k(androidx.compose.foundation.layout.k.o(p.d(androidx.compose.ui.draw.n.a(p.i(qVarThen1111, lVar18, null, false, null, null, (Function0) objU8, 28), androidx.compose.foundation.shape.g.d(24.0f, 24.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 12)), androidx.compose.ui.graphics.a0.f7009e, u0Var16), in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, f1119, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 13));
                            z0 z0VarD1111 = r.d(androidx.compose.ui.b.f6879a, false);
                            iHashCode2 = Long.hashCode(i0Var.T);
                            androidx.compose.runtime.internal.k kVarM11117 = i0Var.m();
                            q qVarD1111113 = androidx.compose.ui.j.d(i0Var, qVarK1111);
                            i0Var.n0();
                            if (i0Var.S) {
                                i0Var.l(function2);
                            } else {
                                i0Var.w0();
                            }
                            androidx.compose.runtime.j.r(i0Var, z0VarD1111, function111111113);
                            androidx.compose.runtime.j.r(i0Var, kVarM11117, function5);
                            if (i0Var.S) {
                                w.A(iHashCode2, i0Var, iHashCode2, function4);
                            } else {
                                w.A(iHashCode2, i0Var, iHashCode2, function4);
                            }
                            androidx.compose.runtime.j.r(i0Var, qVarD1111113, function111111114);
                            androidx.compose.runtime.internal.f fVar1114 = fVar;
                            fVar1114.invoke(androidx.compose.foundation.layout.w.f3660a, Boolean.valueOf(z11118), i0Var, Integer.valueOf(6 | ((i12 >> 18) & 896)));
                            z14 = true;
                            i0Var.s(true);
                            i0Var.s(true);
                            function6 = function1;
                            qVar2 = nVar;
                            f6 = f1118;
                            f7 = f1119;
                            j3 = j19;
                            z15 = z11119;
                            z16 = z215;
                            fVar2 = fVar1114;
                        } else {
                            function5 = function3;
                        }
                        w.A(iHashCode, i0Var, iHashCode, function4);
                        Function2 function111111116 = androidx.compose.ui.node.f.f7794d;
                        androidx.compose.runtime.j.r(i0Var, qVarD1111112, function111111116);
                        n1.a(i0Var, n2.c(n2.e(nVar, 1.0f), 1.0f - f1118));
                        i0Var.j0(901425148);
                        if (z6) {
                            i0Var.j0(5004770);
                            if (i17 == 131072) {
                                z17 = true;
                            } else {
                                z17 = false;
                            }
                            objU9 = i0Var.U();
                            if (z17) {
                                objU9 = new in.swiggy.android.composer.feature.voiceSearch.ui.f(7, function1);
                                i0Var.t0(objU9);
                            } else {
                                objU9 = new in.swiggy.android.composer.feature.voiceSearch.ui.f(7, function1);
                                i0Var.t0(objU9);
                            }
                            Function0 function111111117 = (Function0) objU9;
                            i0Var.s(false);
                            b1 b1Var1112 = new b1(eVar);
                            i0Var.j0(5004770);
                            zI2 = i0Var.i(bVar);
                            objU10 = i0Var.U();
                            if (zI2) {
                                objU10 = new in.swiggy.android.compose.search.result.overlays.g(bVar, 5);
                                i0Var.t0(objU10);
                            } else {
                                objU10 = new in.swiggy.android.compose.search.result.overlays.g(bVar, 5);
                                i0Var.t0(objU10);
                            }
                            i0Var.s(false);
                            f0.h(function111111117, p.d(n2.o(androidx.compose.foundation.layout.k.o(n1.f(b1Var1112, (Function1) objU10), in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, kotlin.jvm.internal.m.j(i0Var, in.swiggy.android.dls.h.spacing_medium), 7), 44.0f), androidx.compose.ui.graphics.a0.f7014j, androidx.compose.foundation.shape.g.f4514a), false, b.f43994a, i0Var, 24576, 12);
                        }
                        i0Var.s(false);
                        i0Var.j0(5004770);
                        zI = i0Var.i(bVar);
                        objU7 = i0Var.U();
                        if (zI) {
                            objU7 = new in.swiggy.android.compose.search.result.overlays.g(bVar, 6);
                            i0Var.t0(objU7);
                        } else {
                            objU7 = new in.swiggy.android.compose.search.result.overlays.g(bVar, 6);
                            i0Var.t0(objU7);
                        }
                        i0Var.s(false);
                        q qVarThen1112 = n1.f(nVar, (Function1) objU7).then(qVarE);
                        i0Var.j0(1849434622);
                        objU8 = i0Var.U();
                        if (objU8 == w0Var) {
                            objU8 = new in.swiggy.android.discovery.utils.cache.c(21);
                            i0Var.t0(objU8);
                        }
                        i0Var.s(false);
                        q qVarK1112 = androidx.compose.foundation.layout.z2.k(androidx.compose.foundation.layout.k.o(p.d(androidx.compose.ui.draw.n.a(p.i(qVarThen1112, lVar18, null, false, null, null, (Function0) objU8, 28), androidx.compose.foundation.shape.g.d(24.0f, 24.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 12)), androidx.compose.ui.graphics.a0.f7009e, u0Var16), in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, f1119, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 13));
                        z0 z0VarD1112 = r.d(androidx.compose.ui.b.f6879a, false);
                        iHashCode2 = Long.hashCode(i0Var.T);
                        androidx.compose.runtime.internal.k kVarM11118 = i0Var.m();
                        q qVarD1111114 = androidx.compose.ui.j.d(i0Var, qVarK1112);
                        i0Var.n0();
                        if (i0Var.S) {
                            i0Var.l(function2);
                        } else {
                            i0Var.w0();
                        }
                        androidx.compose.runtime.j.r(i0Var, z0VarD1112, function111111113);
                        androidx.compose.runtime.j.r(i0Var, kVarM11118, function5);
                        if (i0Var.S) {
                            w.A(iHashCode2, i0Var, iHashCode2, function4);
                        } else {
                            w.A(iHashCode2, i0Var, iHashCode2, function4);
                        }
                        androidx.compose.runtime.j.r(i0Var, qVarD1111114, function111111116);
                        androidx.compose.runtime.internal.f fVar1115 = fVar;
                        fVar1115.invoke(androidx.compose.foundation.layout.w.f3660a, Boolean.valueOf(z11118), i0Var, Integer.valueOf(6 | ((i12 >> 18) & 896)));
                        z14 = true;
                        i0Var.s(true);
                        i0Var.s(true);
                        function6 = function1;
                        qVar2 = nVar;
                        f6 = f1118;
                        f7 = f1119;
                        j3 = j19;
                        z15 = z11119;
                        z16 = z215;
                        fVar2 = fVar1115;
                    } else {
                        if (i20 != 0) {
                            f4 = 0.8f;
                        }
                        if (i4 != 0) {
                            jC = androidx.compose.ui.graphics.i0.c(3003121664L);
                        }
                        if (i6 != 0) {
                            f5 = 24.0f;
                        }
                        if (i8 != 0) {
                            z4 = true;
                        }
                        if (i10 != 0) {
                            function1 = null;
                        }
                        if (i14 != 0) {
                            z5 = false;
                        } else {
                            z5 = z3;
                        }
                        i0Var.j0(1849434622);
                        objU = i0Var.U();
                        w0Var = androidx.compose.runtime.l.f6605a;
                        if (objU == w0Var) {
                            objU = androidx.camera.camera2.internal.l.e(i0Var);
                        }
                        androidx.compose.foundation.interaction.l lVar19 = (androidx.compose.foundation.interaction.l) objU;
                        i0Var.s(false);
                        if (function1 != null) {
                            z6 = true;
                        } else {
                            z6 = false;
                        }
                        z2 z2Var17 = AndroidCompositionLocals_androidKt.b;
                        applicationContext = ((Context) i0Var.k(z2Var17)).getApplicationContext();
                        if (applicationContext instanceof l) {
                            lVar = (l) applicationContext;
                        } else {
                            lVar = null;
                        }
                        if (lVar != null) {
                            aVar = ((CommonAppApplication) lVar).v;
                            if (aVar == null) {
                                Intrinsics.l("remoteConfig");
                                throw null;
                            }
                            zA = ((in.swiggy.android.config.c) ((in.swiggy.android.commoninterfaces.e) aVar.get())).a("enable_dls_halfcard_compose", false);
                        } else {
                            zA = false;
                        }
                        applicationContext2 = ((Context) i0Var.k(z2Var17)).getApplicationContext();
                        if (applicationContext2 instanceof l) {
                            lVar2 = (l) applicationContext2;
                        } else {
                            lVar2 = null;
                        }
                        if (lVar2 != null) {
                            z7 = true;
                        } else {
                            z7 = false;
                        }
                        if (zA) {
                            z8 = false;
                        } else {
                            z8 = false;
                        }
                        float fJ17 = kotlin.jvm.internal.m.j(i0Var, in.swiggy.android.dls.h.half_card_max_width);
                        androidx.compose.ui.unit.d dVar17 = (androidx.compose.ui.unit.d) i0Var.k(i1.f8066h);
                        float f11110 = f4;
                        v1Var = (v1) ((v2) i0Var.k(i1.u));
                        float f11111 = f5;
                        if (v1Var.b == null) {
                            function7 = v1Var.f8150a;
                            if (function7 != null) {
                                k1Var = k1.f8076c;
                            } else {
                                k1Var = k1.f8076c;
                            }
                            v1Var.b = t.p(k1Var);
                            v1Var.f8150a = null;
                        }
                        h1 h1Var17 = v1Var.b;
                        h1Var17.getClass();
                        i16 = (int) (((k1) ((w2) h1Var17).getValue()).f8077a >> 32);
                        iS = dVar17.S(fJ17);
                        i0Var.j0(-1224400529);
                        boolean zE17 = i0Var.e(i16) | i0Var.e(iS);
                        if ((i12 & 29360128) == 8388608) {
                            z9 = true;
                        } else {
                            z9 = false;
                        }
                        zH = zE17 | z9 | i0Var.h(z7);
                        objU2 = i0Var.U();
                        if (zH) {
                            if (i16 <= 0) {
                                iS = 0;
                            } else if (z5) {
                                iS = kotlin.math.c.b(i16 * 0.6f);
                            } else if (z7) {
                                iS = i16;
                            } else {
                                iS = i16;
                            }
                            objU2 = Integer.valueOf(iS);
                            i0Var.t0(objU2);
                        } else {
                            if (i16 <= 0) {
                                iS = 0;
                            } else if (z5) {
                                iS = kotlin.math.c.b(i16 * 0.6f);
                            } else if (z7) {
                                iS = i16;
                            } else {
                                iS = i16;
                            }
                            objU2 = Integer.valueOf(iS);
                            i0Var.t0(objU2);
                        }
                        iIntValue = ((Number) objU2).intValue();
                        i0Var.s(false);
                        nVar = n.b;
                        if (1 <= iIntValue) {
                            qVarE = n2.e(nVar, 1.0f);
                        } else {
                            qVarE = n2.e(nVar, 1.0f);
                        }
                        i0Var.j0(1956905490);
                        fN0 = dVar17.n0(((Resources) i0Var.k(AndroidCompositionLocals_androidKt.f7933c)).getDisplayMetrics().heightPixels);
                        i0Var.s(false);
                        i0Var.j0(1849434622);
                        objU3 = i0Var.U();
                        if (objU3 == w0Var) {
                            objU3 = androidx.compose.animation.core.c.a(fN0);
                            i0Var.t0(objU3);
                        }
                        bVar = (androidx.compose.animation.core.b) objU3;
                        i0Var.s(false);
                        Unit unit17 = Unit.f87273a;
                        i0Var.j0(-1633490746);
                        zH2 = i0Var.h(z8) | i0Var.i(bVar);
                        objU4 = i0Var.U();
                        if (zH2) {
                            objU4 = new DlsHalfCard$DlsHalfCard$1$1(bVar, null, z8);
                            i0Var.t0(objU4);
                        } else {
                            objU4 = new DlsHalfCard$DlsHalfCard$1$1(bVar, null, z8);
                            i0Var.t0(objU4);
                        }
                        i0Var.s(false);
                        androidx.compose.runtime.j.g(i0Var, unit17, (Function2) objU4);
                        i0Var.j0(5004770);
                        i17 = i12 & 458752;
                        if (i17 == 131072) {
                            z10 = true;
                        } else {
                            z10 = false;
                        }
                        objU5 = i0Var.U();
                        if (z10) {
                            objU5 = new in.swiggy.android.composer.feature.voiceSearch.ui.f(5, function1);
                            i0Var.t0(objU5);
                        } else {
                            objU5 = new in.swiggy.android.composer.feature.voiceSearch.ui.f(5, function1);
                            i0Var.t0(objU5);
                        }
                        i0Var.s(false);
                        coil3.svg.internal.a.a(false, (Function0) objU5, i0Var, 0, 1);
                        k0 k0Var17 = n2.f3607c;
                        i0Var.j0(-1633490746);
                        if ((i12 & 3670016) == 1048576) {
                            z11 = true;
                        } else {
                            z11 = false;
                        }
                        if (i17 == 131072) {
                            z12 = true;
                        } else {
                            z12 = false;
                        }
                        z13 = z11 | z12;
                        objU6 = i0Var.U();
                        if (z13) {
                            objU6 = new in.swiggy.android.composer.feature.voiceSearch.ui.f(6, function1);
                            i0Var.t0(objU6);
                        } else {
                            objU6 = new in.swiggy.android.composer.feature.voiceSearch.ui.f(6, function1);
                            i0Var.t0(objU6);
                        }
                        i0Var.s(false);
                        q qVarI17 = p.i(k0Var17, lVar19, null, false, null, null, (Function0) objU6, 28);
                        u0 u0Var17 = androidx.compose.ui.graphics.i0.b;
                        q qVarD1111115 = p.d(qVarI17, jC, u0Var17);
                        eVar = androidx.compose.ui.b.n;
                        boolean z111110 = z8;
                        long j110 = jC;
                        a0 a0VarA17 = z.a(androidx.compose.foundation.layout.k.f3588d, eVar, i0Var, 54);
                        iHashCode = Long.hashCode(i0Var.T);
                        androidx.compose.runtime.internal.k kVarM11119 = i0Var.m();
                        q qVarD1111116 = androidx.compose.ui.j.d(i0Var, qVarD1111115);
                        androidx.compose.ui.node.g.N0.getClass();
                        boolean z111111 = z5;
                        function2 = androidx.compose.ui.node.f.b;
                        i0Var.n0();
                        boolean z216 = z4;
                        if (i0Var.S) {
                            i0Var.l(function2);
                        } else {
                            i0Var.w0();
                        }
                        Function2 function111111118 = androidx.compose.ui.node.f.f7797g;
                        androidx.compose.runtime.j.r(i0Var, a0VarA17, function111111118);
                        function3 = androidx.compose.ui.node.f.f7796f;
                        androidx.compose.runtime.j.r(i0Var, kVarM11119, function3);
                        function4 = androidx.compose.ui.node.f.f7800j;
                        if (i0Var.S) {
                            function5 = function3;
                            if (!Intrinsics.e(i0Var.U(), Integer.valueOf(iHashCode))) {
                            }
                            Function2 function111111119 = androidx.compose.ui.node.f.f7794d;
                            androidx.compose.runtime.j.r(i0Var, qVarD1111116, function111111119);
                            n1.a(i0Var, n2.c(n2.e(nVar, 1.0f), 1.0f - f11110));
                            i0Var.j0(901425148);
                            if (z6) {
                                i0Var.j0(5004770);
                                if (i17 == 131072) {
                                    z17 = true;
                                } else {
                                    z17 = false;
                                }
                                objU9 = i0Var.U();
                                if (z17) {
                                    objU9 = new in.swiggy.android.composer.feature.voiceSearch.ui.f(7, function1);
                                    i0Var.t0(objU9);
                                } else {
                                    objU9 = new in.swiggy.android.composer.feature.voiceSearch.ui.f(7, function1);
                                    i0Var.t0(objU9);
                                }
                                Function0 function1111111110 = (Function0) objU9;
                                i0Var.s(false);
                                b1 b1Var1113 = new b1(eVar);
                                i0Var.j0(5004770);
                                zI2 = i0Var.i(bVar);
                                objU10 = i0Var.U();
                                if (zI2) {
                                    objU10 = new in.swiggy.android.compose.search.result.overlays.g(bVar, 5);
                                    i0Var.t0(objU10);
                                } else {
                                    objU10 = new in.swiggy.android.compose.search.result.overlays.g(bVar, 5);
                                    i0Var.t0(objU10);
                                }
                                i0Var.s(false);
                                f0.h(function1111111110, p.d(n2.o(androidx.compose.foundation.layout.k.o(n1.f(b1Var1113, (Function1) objU10), in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, kotlin.jvm.internal.m.j(i0Var, in.swiggy.android.dls.h.spacing_medium), 7), 44.0f), androidx.compose.ui.graphics.a0.f7014j, androidx.compose.foundation.shape.g.f4514a), false, b.f43994a, i0Var, 24576, 12);
                            }
                            i0Var.s(false);
                            i0Var.j0(5004770);
                            zI = i0Var.i(bVar);
                            objU7 = i0Var.U();
                            if (zI) {
                                objU7 = new in.swiggy.android.compose.search.result.overlays.g(bVar, 6);
                                i0Var.t0(objU7);
                            } else {
                                objU7 = new in.swiggy.android.compose.search.result.overlays.g(bVar, 6);
                                i0Var.t0(objU7);
                            }
                            i0Var.s(false);
                            q qVarThen1113 = n1.f(nVar, (Function1) objU7).then(qVarE);
                            i0Var.j0(1849434622);
                            objU8 = i0Var.U();
                            if (objU8 == w0Var) {
                                objU8 = new in.swiggy.android.discovery.utils.cache.c(21);
                                i0Var.t0(objU8);
                            }
                            i0Var.s(false);
                            q qVarK1113 = androidx.compose.foundation.layout.z2.k(androidx.compose.foundation.layout.k.o(p.d(androidx.compose.ui.draw.n.a(p.i(qVarThen1113, lVar19, null, false, null, null, (Function0) objU8, 28), androidx.compose.foundation.shape.g.d(24.0f, 24.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 12)), androidx.compose.ui.graphics.a0.f7009e, u0Var17), in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, f11111, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 13));
                            z0 z0VarD1113 = r.d(androidx.compose.ui.b.f6879a, false);
                            iHashCode2 = Long.hashCode(i0Var.T);
                            androidx.compose.runtime.internal.k kVarM111110 = i0Var.m();
                            q qVarD1111117 = androidx.compose.ui.j.d(i0Var, qVarK1113);
                            i0Var.n0();
                            if (i0Var.S) {
                                i0Var.l(function2);
                            } else {
                                i0Var.w0();
                            }
                            androidx.compose.runtime.j.r(i0Var, z0VarD1113, function111111118);
                            androidx.compose.runtime.j.r(i0Var, kVarM111110, function5);
                            if (i0Var.S) {
                                w.A(iHashCode2, i0Var, iHashCode2, function4);
                            } else {
                                w.A(iHashCode2, i0Var, iHashCode2, function4);
                            }
                            androidx.compose.runtime.j.r(i0Var, qVarD1111117, function111111119);
                            androidx.compose.runtime.internal.f fVar1116 = fVar;
                            fVar1116.invoke(androidx.compose.foundation.layout.w.f3660a, Boolean.valueOf(z111110), i0Var, Integer.valueOf(6 | ((i12 >> 18) & 896)));
                            z14 = true;
                            i0Var.s(true);
                            i0Var.s(true);
                            function6 = function1;
                            qVar2 = nVar;
                            f6 = f11110;
                            f7 = f11111;
                            j3 = j110;
                            z15 = z111111;
                            z16 = z216;
                            fVar2 = fVar1116;
                        } else {
                            function5 = function3;
                        }
                        w.A(iHashCode, i0Var, iHashCode, function4);
                        Function2 function1111111111 = androidx.compose.ui.node.f.f7794d;
                        androidx.compose.runtime.j.r(i0Var, qVarD1111116, function1111111111);
                        n1.a(i0Var, n2.c(n2.e(nVar, 1.0f), 1.0f - f11110));
                        i0Var.j0(901425148);
                        if (z6) {
                            i0Var.j0(5004770);
                            if (i17 == 131072) {
                                z17 = true;
                            } else {
                                z17 = false;
                            }
                            objU9 = i0Var.U();
                            if (z17) {
                                objU9 = new in.swiggy.android.composer.feature.voiceSearch.ui.f(7, function1);
                                i0Var.t0(objU9);
                            } else {
                                objU9 = new in.swiggy.android.composer.feature.voiceSearch.ui.f(7, function1);
                                i0Var.t0(objU9);
                            }
                            Function0 function1111111112 = (Function0) objU9;
                            i0Var.s(false);
                            b1 b1Var1114 = new b1(eVar);
                            i0Var.j0(5004770);
                            zI2 = i0Var.i(bVar);
                            objU10 = i0Var.U();
                            if (zI2) {
                                objU10 = new in.swiggy.android.compose.search.result.overlays.g(bVar, 5);
                                i0Var.t0(objU10);
                            } else {
                                objU10 = new in.swiggy.android.compose.search.result.overlays.g(bVar, 5);
                                i0Var.t0(objU10);
                            }
                            i0Var.s(false);
                            f0.h(function1111111112, p.d(n2.o(androidx.compose.foundation.layout.k.o(n1.f(b1Var1114, (Function1) objU10), in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, kotlin.jvm.internal.m.j(i0Var, in.swiggy.android.dls.h.spacing_medium), 7), 44.0f), androidx.compose.ui.graphics.a0.f7014j, androidx.compose.foundation.shape.g.f4514a), false, b.f43994a, i0Var, 24576, 12);
                        }
                        i0Var.s(false);
                        i0Var.j0(5004770);
                        zI = i0Var.i(bVar);
                        objU7 = i0Var.U();
                        if (zI) {
                            objU7 = new in.swiggy.android.compose.search.result.overlays.g(bVar, 6);
                            i0Var.t0(objU7);
                        } else {
                            objU7 = new in.swiggy.android.compose.search.result.overlays.g(bVar, 6);
                            i0Var.t0(objU7);
                        }
                        i0Var.s(false);
                        q qVarThen1114 = n1.f(nVar, (Function1) objU7).then(qVarE);
                        i0Var.j0(1849434622);
                        objU8 = i0Var.U();
                        if (objU8 == w0Var) {
                            objU8 = new in.swiggy.android.discovery.utils.cache.c(21);
                            i0Var.t0(objU8);
                        }
                        i0Var.s(false);
                        q qVarK1114 = androidx.compose.foundation.layout.z2.k(androidx.compose.foundation.layout.k.o(p.d(androidx.compose.ui.draw.n.a(p.i(qVarThen1114, lVar19, null, false, null, null, (Function0) objU8, 28), androidx.compose.foundation.shape.g.d(24.0f, 24.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 12)), androidx.compose.ui.graphics.a0.f7009e, u0Var17), in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, f11111, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 13));
                        z0 z0VarD1114 = r.d(androidx.compose.ui.b.f6879a, false);
                        iHashCode2 = Long.hashCode(i0Var.T);
                        androidx.compose.runtime.internal.k kVarM111111 = i0Var.m();
                        q qVarD1111118 = androidx.compose.ui.j.d(i0Var, qVarK1114);
                        i0Var.n0();
                        if (i0Var.S) {
                            i0Var.l(function2);
                        } else {
                            i0Var.w0();
                        }
                        androidx.compose.runtime.j.r(i0Var, z0VarD1114, function111111118);
                        androidx.compose.runtime.j.r(i0Var, kVarM111111, function5);
                        if (i0Var.S) {
                            w.A(iHashCode2, i0Var, iHashCode2, function4);
                        } else {
                            w.A(iHashCode2, i0Var, iHashCode2, function4);
                        }
                        androidx.compose.runtime.j.r(i0Var, qVarD1111118, function1111111111);
                        androidx.compose.runtime.internal.f fVar1117 = fVar;
                        fVar1117.invoke(androidx.compose.foundation.layout.w.f3660a, Boolean.valueOf(z111110), i0Var, Integer.valueOf(6 | ((i12 >> 18) & 896)));
                        z14 = true;
                        i0Var.s(true);
                        i0Var.s(true);
                        function6 = function1;
                        qVar2 = nVar;
                        f6 = f11110;
                        f7 = f11111;
                        j3 = j110;
                        z15 = z111111;
                        z16 = z216;
                        fVar2 = fVar1117;
                    }
                    y1VarW = i0Var.w();
                    if (y1VarW != null) {
                        y1VarW.f6839d = new Function2() { // from class: in.swiggy.android.dls.bottomhalfcards.g
                            @Override // kotlin.jvm.functions.Function2
                            public final Object invoke(Object obj, Object obj2) {
                                ((Integer) obj2).getClass();
                                h.a(qVar2, f6, j3, f7, z16, function6, z14, z15, fVar2, (m) obj, androidx.compose.runtime.j.t(i2 | 1), i3);
                                return Unit.f87273a;
                            }
                        };
                    }
                }
                i19 |= 24576;
                z4 = z;
                i10 = i3 & 32;
                if (i10 != 0) {
                    i19 |= 196608;
                    function1 = function0;
                } else {
                    function1 = function0;
                    if ((i2 & 196608) == 0) {
                        if (i0Var.i(function1)) {
                            i11 = 131072;
                        } else {
                            i11 = Streams.DEFAULT_BUFFER_SIZE;
                        }
                        i19 |= i11;
                    }
                }
                i12 = i19 | 1572864;
                i13 = i19;
                i14 = i3 & 128;
                if (i14 != 0) {
                    i12 = i13 | 14155776;
                } else if ((i2 & 12582912) == 0) {
                    if (i0Var.h(z3)) {
                        i15 = 8388608;
                    } else {
                        i15 = 4194304;
                    }
                    i12 |= i15;
                }
                if ((i2 & 100663296) == 0) {
                    if (i0Var.i(fVar3)) {
                        i18 = 67108864;
                    } else {
                        i18 = 33554432;
                    }
                    i12 |= i18;
                }
                if ((i12 & 38347923) == 38347922) {
                    if (i20 != 0) {
                        f4 = 0.8f;
                    }
                    if (i4 != 0) {
                        jC = androidx.compose.ui.graphics.i0.c(3003121664L);
                    }
                    if (i6 != 0) {
                        f5 = 24.0f;
                    }
                    if (i8 != 0) {
                        z4 = true;
                    }
                    if (i10 != 0) {
                        function1 = null;
                    }
                    if (i14 != 0) {
                        z5 = false;
                    } else {
                        z5 = z3;
                    }
                    i0Var.j0(1849434622);
                    objU = i0Var.U();
                    w0Var = androidx.compose.runtime.l.f6605a;
                    if (objU == w0Var) {
                        objU = androidx.camera.camera2.internal.l.e(i0Var);
                    }
                    androidx.compose.foundation.interaction.l lVar110 = (androidx.compose.foundation.interaction.l) objU;
                    i0Var.s(false);
                    if (function1 != null) {
                        z6 = true;
                    } else {
                        z6 = false;
                    }
                    z2 z2Var18 = AndroidCompositionLocals_androidKt.b;
                    applicationContext = ((Context) i0Var.k(z2Var18)).getApplicationContext();
                    if (applicationContext instanceof l) {
                        lVar = (l) applicationContext;
                    } else {
                        lVar = null;
                    }
                    if (lVar != null) {
                        aVar = ((CommonAppApplication) lVar).v;
                        if (aVar == null) {
                            Intrinsics.l("remoteConfig");
                            throw null;
                        }
                        zA = ((in.swiggy.android.config.c) ((in.swiggy.android.commoninterfaces.e) aVar.get())).a("enable_dls_halfcard_compose", false);
                    } else {
                        zA = false;
                    }
                    applicationContext2 = ((Context) i0Var.k(z2Var18)).getApplicationContext();
                    if (applicationContext2 instanceof l) {
                        lVar2 = (l) applicationContext2;
                    } else {
                        lVar2 = null;
                    }
                    if (lVar2 != null) {
                        z7 = true;
                    } else {
                        z7 = false;
                    }
                    if (zA) {
                        z8 = false;
                    } else {
                        z8 = false;
                    }
                    float fJ18 = kotlin.jvm.internal.m.j(i0Var, in.swiggy.android.dls.h.half_card_max_width);
                    androidx.compose.ui.unit.d dVar18 = (androidx.compose.ui.unit.d) i0Var.k(i1.f8066h);
                    float f11112 = f4;
                    v1Var = (v1) ((v2) i0Var.k(i1.u));
                    float f11113 = f5;
                    if (v1Var.b == null) {
                        function7 = v1Var.f8150a;
                        if (function7 != null) {
                            k1Var = k1.f8076c;
                        } else {
                            k1Var = k1.f8076c;
                        }
                        v1Var.b = t.p(k1Var);
                        v1Var.f8150a = null;
                    }
                    h1 h1Var18 = v1Var.b;
                    h1Var18.getClass();
                    i16 = (int) (((k1) ((w2) h1Var18).getValue()).f8077a >> 32);
                    iS = dVar18.S(fJ18);
                    i0Var.j0(-1224400529);
                    boolean zE18 = i0Var.e(i16) | i0Var.e(iS);
                    if ((i12 & 29360128) == 8388608) {
                        z9 = true;
                    } else {
                        z9 = false;
                    }
                    zH = zE18 | z9 | i0Var.h(z7);
                    objU2 = i0Var.U();
                    if (zH) {
                        if (i16 <= 0) {
                            iS = 0;
                        } else if (z5) {
                            iS = kotlin.math.c.b(i16 * 0.6f);
                        } else if (z7) {
                            iS = i16;
                        } else {
                            iS = i16;
                        }
                        objU2 = Integer.valueOf(iS);
                        i0Var.t0(objU2);
                    } else {
                        if (i16 <= 0) {
                            iS = 0;
                        } else if (z5) {
                            iS = kotlin.math.c.b(i16 * 0.6f);
                        } else if (z7) {
                            iS = i16;
                        } else {
                            iS = i16;
                        }
                        objU2 = Integer.valueOf(iS);
                        i0Var.t0(objU2);
                    }
                    iIntValue = ((Number) objU2).intValue();
                    i0Var.s(false);
                    nVar = n.b;
                    if (1 <= iIntValue) {
                        qVarE = n2.e(nVar, 1.0f);
                    } else {
                        qVarE = n2.e(nVar, 1.0f);
                    }
                    i0Var.j0(1956905490);
                    fN0 = dVar18.n0(((Resources) i0Var.k(AndroidCompositionLocals_androidKt.f7933c)).getDisplayMetrics().heightPixels);
                    i0Var.s(false);
                    i0Var.j0(1849434622);
                    objU3 = i0Var.U();
                    if (objU3 == w0Var) {
                        objU3 = androidx.compose.animation.core.c.a(fN0);
                        i0Var.t0(objU3);
                    }
                    bVar = (androidx.compose.animation.core.b) objU3;
                    i0Var.s(false);
                    Unit unit18 = Unit.f87273a;
                    i0Var.j0(-1633490746);
                    zH2 = i0Var.h(z8) | i0Var.i(bVar);
                    objU4 = i0Var.U();
                    if (zH2) {
                        objU4 = new DlsHalfCard$DlsHalfCard$1$1(bVar, null, z8);
                        i0Var.t0(objU4);
                    } else {
                        objU4 = new DlsHalfCard$DlsHalfCard$1$1(bVar, null, z8);
                        i0Var.t0(objU4);
                    }
                    i0Var.s(false);
                    androidx.compose.runtime.j.g(i0Var, unit18, (Function2) objU4);
                    i0Var.j0(5004770);
                    i17 = i12 & 458752;
                    if (i17 == 131072) {
                        z10 = true;
                    } else {
                        z10 = false;
                    }
                    objU5 = i0Var.U();
                    if (z10) {
                        objU5 = new in.swiggy.android.composer.feature.voiceSearch.ui.f(5, function1);
                        i0Var.t0(objU5);
                    } else {
                        objU5 = new in.swiggy.android.composer.feature.voiceSearch.ui.f(5, function1);
                        i0Var.t0(objU5);
                    }
                    i0Var.s(false);
                    coil3.svg.internal.a.a(false, (Function0) objU5, i0Var, 0, 1);
                    k0 k0Var18 = n2.f3607c;
                    i0Var.j0(-1633490746);
                    if ((i12 & 3670016) == 1048576) {
                        z11 = true;
                    } else {
                        z11 = false;
                    }
                    if (i17 == 131072) {
                        z12 = true;
                    } else {
                        z12 = false;
                    }
                    z13 = z11 | z12;
                    objU6 = i0Var.U();
                    if (z13) {
                        objU6 = new in.swiggy.android.composer.feature.voiceSearch.ui.f(6, function1);
                        i0Var.t0(objU6);
                    } else {
                        objU6 = new in.swiggy.android.composer.feature.voiceSearch.ui.f(6, function1);
                        i0Var.t0(objU6);
                    }
                    i0Var.s(false);
                    q qVarI18 = p.i(k0Var18, lVar110, null, false, null, null, (Function0) objU6, 28);
                    u0 u0Var18 = androidx.compose.ui.graphics.i0.b;
                    q qVarD1111119 = p.d(qVarI18, jC, u0Var18);
                    eVar = androidx.compose.ui.b.n;
                    boolean z111112 = z8;
                    long j111 = jC;
                    a0 a0VarA18 = z.a(androidx.compose.foundation.layout.k.f3588d, eVar, i0Var, 54);
                    iHashCode = Long.hashCode(i0Var.T);
                    androidx.compose.runtime.internal.k kVarM111112 = i0Var.m();
                    q qVarD11111110 = androidx.compose.ui.j.d(i0Var, qVarD1111119);
                    androidx.compose.ui.node.g.N0.getClass();
                    boolean z111113 = z5;
                    function2 = androidx.compose.ui.node.f.b;
                    i0Var.n0();
                    boolean z217 = z4;
                    if (i0Var.S) {
                        i0Var.l(function2);
                    } else {
                        i0Var.w0();
                    }
                    Function2 function1111111113 = androidx.compose.ui.node.f.f7797g;
                    androidx.compose.runtime.j.r(i0Var, a0VarA18, function1111111113);
                    function3 = androidx.compose.ui.node.f.f7796f;
                    androidx.compose.runtime.j.r(i0Var, kVarM111112, function3);
                    function4 = androidx.compose.ui.node.f.f7800j;
                    if (i0Var.S) {
                        function5 = function3;
                        if (!Intrinsics.e(i0Var.U(), Integer.valueOf(iHashCode))) {
                        }
                        Function2 function1111111114 = androidx.compose.ui.node.f.f7794d;
                        androidx.compose.runtime.j.r(i0Var, qVarD11111110, function1111111114);
                        n1.a(i0Var, n2.c(n2.e(nVar, 1.0f), 1.0f - f11112));
                        i0Var.j0(901425148);
                        if (z6) {
                            i0Var.j0(5004770);
                            if (i17 == 131072) {
                                z17 = true;
                            } else {
                                z17 = false;
                            }
                            objU9 = i0Var.U();
                            if (z17) {
                                objU9 = new in.swiggy.android.composer.feature.voiceSearch.ui.f(7, function1);
                                i0Var.t0(objU9);
                            } else {
                                objU9 = new in.swiggy.android.composer.feature.voiceSearch.ui.f(7, function1);
                                i0Var.t0(objU9);
                            }
                            Function0 function1111111115 = (Function0) objU9;
                            i0Var.s(false);
                            b1 b1Var1115 = new b1(eVar);
                            i0Var.j0(5004770);
                            zI2 = i0Var.i(bVar);
                            objU10 = i0Var.U();
                            if (zI2) {
                                objU10 = new in.swiggy.android.compose.search.result.overlays.g(bVar, 5);
                                i0Var.t0(objU10);
                            } else {
                                objU10 = new in.swiggy.android.compose.search.result.overlays.g(bVar, 5);
                                i0Var.t0(objU10);
                            }
                            i0Var.s(false);
                            f0.h(function1111111115, p.d(n2.o(androidx.compose.foundation.layout.k.o(n1.f(b1Var1115, (Function1) objU10), in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, kotlin.jvm.internal.m.j(i0Var, in.swiggy.android.dls.h.spacing_medium), 7), 44.0f), androidx.compose.ui.graphics.a0.f7014j, androidx.compose.foundation.shape.g.f4514a), false, b.f43994a, i0Var, 24576, 12);
                        }
                        i0Var.s(false);
                        i0Var.j0(5004770);
                        zI = i0Var.i(bVar);
                        objU7 = i0Var.U();
                        if (zI) {
                            objU7 = new in.swiggy.android.compose.search.result.overlays.g(bVar, 6);
                            i0Var.t0(objU7);
                        } else {
                            objU7 = new in.swiggy.android.compose.search.result.overlays.g(bVar, 6);
                            i0Var.t0(objU7);
                        }
                        i0Var.s(false);
                        q qVarThen1115 = n1.f(nVar, (Function1) objU7).then(qVarE);
                        i0Var.j0(1849434622);
                        objU8 = i0Var.U();
                        if (objU8 == w0Var) {
                            objU8 = new in.swiggy.android.discovery.utils.cache.c(21);
                            i0Var.t0(objU8);
                        }
                        i0Var.s(false);
                        q qVarK1115 = androidx.compose.foundation.layout.z2.k(androidx.compose.foundation.layout.k.o(p.d(androidx.compose.ui.draw.n.a(p.i(qVarThen1115, lVar110, null, false, null, null, (Function0) objU8, 28), androidx.compose.foundation.shape.g.d(24.0f, 24.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 12)), androidx.compose.ui.graphics.a0.f7009e, u0Var18), in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, f11113, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 13));
                        z0 z0VarD1115 = r.d(androidx.compose.ui.b.f6879a, false);
                        iHashCode2 = Long.hashCode(i0Var.T);
                        androidx.compose.runtime.internal.k kVarM111113 = i0Var.m();
                        q qVarD11111111 = androidx.compose.ui.j.d(i0Var, qVarK1115);
                        i0Var.n0();
                        if (i0Var.S) {
                            i0Var.l(function2);
                        } else {
                            i0Var.w0();
                        }
                        androidx.compose.runtime.j.r(i0Var, z0VarD1115, function1111111113);
                        androidx.compose.runtime.j.r(i0Var, kVarM111113, function5);
                        if (i0Var.S) {
                            w.A(iHashCode2, i0Var, iHashCode2, function4);
                        } else {
                            w.A(iHashCode2, i0Var, iHashCode2, function4);
                        }
                        androidx.compose.runtime.j.r(i0Var, qVarD11111111, function1111111114);
                        androidx.compose.runtime.internal.f fVar1118 = fVar;
                        fVar1118.invoke(androidx.compose.foundation.layout.w.f3660a, Boolean.valueOf(z111112), i0Var, Integer.valueOf(6 | ((i12 >> 18) & 896)));
                        z14 = true;
                        i0Var.s(true);
                        i0Var.s(true);
                        function6 = function1;
                        qVar2 = nVar;
                        f6 = f11112;
                        f7 = f11113;
                        j3 = j111;
                        z15 = z111113;
                        z16 = z217;
                        fVar2 = fVar1118;
                    } else {
                        function5 = function3;
                    }
                    w.A(iHashCode, i0Var, iHashCode, function4);
                    Function2 function1111111116 = androidx.compose.ui.node.f.f7794d;
                    androidx.compose.runtime.j.r(i0Var, qVarD11111110, function1111111116);
                    n1.a(i0Var, n2.c(n2.e(nVar, 1.0f), 1.0f - f11112));
                    i0Var.j0(901425148);
                    if (z6) {
                        i0Var.j0(5004770);
                        if (i17 == 131072) {
                            z17 = true;
                        } else {
                            z17 = false;
                        }
                        objU9 = i0Var.U();
                        if (z17) {
                            objU9 = new in.swiggy.android.composer.feature.voiceSearch.ui.f(7, function1);
                            i0Var.t0(objU9);
                        } else {
                            objU9 = new in.swiggy.android.composer.feature.voiceSearch.ui.f(7, function1);
                            i0Var.t0(objU9);
                        }
                        Function0 function1111111117 = (Function0) objU9;
                        i0Var.s(false);
                        b1 b1Var1116 = new b1(eVar);
                        i0Var.j0(5004770);
                        zI2 = i0Var.i(bVar);
                        objU10 = i0Var.U();
                        if (zI2) {
                            objU10 = new in.swiggy.android.compose.search.result.overlays.g(bVar, 5);
                            i0Var.t0(objU10);
                        } else {
                            objU10 = new in.swiggy.android.compose.search.result.overlays.g(bVar, 5);
                            i0Var.t0(objU10);
                        }
                        i0Var.s(false);
                        f0.h(function1111111117, p.d(n2.o(androidx.compose.foundation.layout.k.o(n1.f(b1Var1116, (Function1) objU10), in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, kotlin.jvm.internal.m.j(i0Var, in.swiggy.android.dls.h.spacing_medium), 7), 44.0f), androidx.compose.ui.graphics.a0.f7014j, androidx.compose.foundation.shape.g.f4514a), false, b.f43994a, i0Var, 24576, 12);
                    }
                    i0Var.s(false);
                    i0Var.j0(5004770);
                    zI = i0Var.i(bVar);
                    objU7 = i0Var.U();
                    if (zI) {
                        objU7 = new in.swiggy.android.compose.search.result.overlays.g(bVar, 6);
                        i0Var.t0(objU7);
                    } else {
                        objU7 = new in.swiggy.android.compose.search.result.overlays.g(bVar, 6);
                        i0Var.t0(objU7);
                    }
                    i0Var.s(false);
                    q qVarThen1116 = n1.f(nVar, (Function1) objU7).then(qVarE);
                    i0Var.j0(1849434622);
                    objU8 = i0Var.U();
                    if (objU8 == w0Var) {
                        objU8 = new in.swiggy.android.discovery.utils.cache.c(21);
                        i0Var.t0(objU8);
                    }
                    i0Var.s(false);
                    q qVarK1116 = androidx.compose.foundation.layout.z2.k(androidx.compose.foundation.layout.k.o(p.d(androidx.compose.ui.draw.n.a(p.i(qVarThen1116, lVar110, null, false, null, null, (Function0) objU8, 28), androidx.compose.foundation.shape.g.d(24.0f, 24.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 12)), androidx.compose.ui.graphics.a0.f7009e, u0Var18), in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, f11113, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 13));
                    z0 z0VarD1116 = r.d(androidx.compose.ui.b.f6879a, false);
                    iHashCode2 = Long.hashCode(i0Var.T);
                    androidx.compose.runtime.internal.k kVarM111114 = i0Var.m();
                    q qVarD11111112 = androidx.compose.ui.j.d(i0Var, qVarK1116);
                    i0Var.n0();
                    if (i0Var.S) {
                        i0Var.l(function2);
                    } else {
                        i0Var.w0();
                    }
                    androidx.compose.runtime.j.r(i0Var, z0VarD1116, function1111111113);
                    androidx.compose.runtime.j.r(i0Var, kVarM111114, function5);
                    if (i0Var.S) {
                        w.A(iHashCode2, i0Var, iHashCode2, function4);
                    } else {
                        w.A(iHashCode2, i0Var, iHashCode2, function4);
                    }
                    androidx.compose.runtime.j.r(i0Var, qVarD11111112, function1111111116);
                    androidx.compose.runtime.internal.f fVar1119 = fVar;
                    fVar1119.invoke(androidx.compose.foundation.layout.w.f3660a, Boolean.valueOf(z111112), i0Var, Integer.valueOf(6 | ((i12 >> 18) & 896)));
                    z14 = true;
                    i0Var.s(true);
                    i0Var.s(true);
                    function6 = function1;
                    qVar2 = nVar;
                    f6 = f11112;
                    f7 = f11113;
                    j3 = j111;
                    z15 = z111113;
                    z16 = z217;
                    fVar2 = fVar1119;
                } else {
                    if (i20 != 0) {
                        f4 = 0.8f;
                    }
                    if (i4 != 0) {
                        jC = androidx.compose.ui.graphics.i0.c(3003121664L);
                    }
                    if (i6 != 0) {
                        f5 = 24.0f;
                    }
                    if (i8 != 0) {
                        z4 = true;
                    }
                    if (i10 != 0) {
                        function1 = null;
                    }
                    if (i14 != 0) {
                        z5 = false;
                    } else {
                        z5 = z3;
                    }
                    i0Var.j0(1849434622);
                    objU = i0Var.U();
                    w0Var = androidx.compose.runtime.l.f6605a;
                    if (objU == w0Var) {
                        objU = androidx.camera.camera2.internal.l.e(i0Var);
                    }
                    androidx.compose.foundation.interaction.l lVar111 = (androidx.compose.foundation.interaction.l) objU;
                    i0Var.s(false);
                    if (function1 != null) {
                        z6 = true;
                    } else {
                        z6 = false;
                    }
                    z2 z2Var19 = AndroidCompositionLocals_androidKt.b;
                    applicationContext = ((Context) i0Var.k(z2Var19)).getApplicationContext();
                    if (applicationContext instanceof l) {
                        lVar = (l) applicationContext;
                    } else {
                        lVar = null;
                    }
                    if (lVar != null) {
                        aVar = ((CommonAppApplication) lVar).v;
                        if (aVar == null) {
                            Intrinsics.l("remoteConfig");
                            throw null;
                        }
                        zA = ((in.swiggy.android.config.c) ((in.swiggy.android.commoninterfaces.e) aVar.get())).a("enable_dls_halfcard_compose", false);
                    } else {
                        zA = false;
                    }
                    applicationContext2 = ((Context) i0Var.k(z2Var19)).getApplicationContext();
                    if (applicationContext2 instanceof l) {
                        lVar2 = (l) applicationContext2;
                    } else {
                        lVar2 = null;
                    }
                    if (lVar2 != null) {
                        z7 = true;
                    } else {
                        z7 = false;
                    }
                    if (zA) {
                        z8 = false;
                    } else {
                        z8 = false;
                    }
                    float fJ19 = kotlin.jvm.internal.m.j(i0Var, in.swiggy.android.dls.h.half_card_max_width);
                    androidx.compose.ui.unit.d dVar19 = (androidx.compose.ui.unit.d) i0Var.k(i1.f8066h);
                    float f11114 = f4;
                    v1Var = (v1) ((v2) i0Var.k(i1.u));
                    float f11115 = f5;
                    if (v1Var.b == null) {
                        function7 = v1Var.f8150a;
                        if (function7 != null) {
                            k1Var = k1.f8076c;
                        } else {
                            k1Var = k1.f8076c;
                        }
                        v1Var.b = t.p(k1Var);
                        v1Var.f8150a = null;
                    }
                    h1 h1Var19 = v1Var.b;
                    h1Var19.getClass();
                    i16 = (int) (((k1) ((w2) h1Var19).getValue()).f8077a >> 32);
                    iS = dVar19.S(fJ19);
                    i0Var.j0(-1224400529);
                    boolean zE19 = i0Var.e(i16) | i0Var.e(iS);
                    if ((i12 & 29360128) == 8388608) {
                        z9 = true;
                    } else {
                        z9 = false;
                    }
                    zH = zE19 | z9 | i0Var.h(z7);
                    objU2 = i0Var.U();
                    if (zH) {
                        if (i16 <= 0) {
                            iS = 0;
                        } else if (z5) {
                            iS = kotlin.math.c.b(i16 * 0.6f);
                        } else if (z7) {
                            iS = i16;
                        } else {
                            iS = i16;
                        }
                        objU2 = Integer.valueOf(iS);
                        i0Var.t0(objU2);
                    } else {
                        if (i16 <= 0) {
                            iS = 0;
                        } else if (z5) {
                            iS = kotlin.math.c.b(i16 * 0.6f);
                        } else if (z7) {
                            iS = i16;
                        } else {
                            iS = i16;
                        }
                        objU2 = Integer.valueOf(iS);
                        i0Var.t0(objU2);
                    }
                    iIntValue = ((Number) objU2).intValue();
                    i0Var.s(false);
                    nVar = n.b;
                    if (1 <= iIntValue) {
                        qVarE = n2.e(nVar, 1.0f);
                    } else {
                        qVarE = n2.e(nVar, 1.0f);
                    }
                    i0Var.j0(1956905490);
                    fN0 = dVar19.n0(((Resources) i0Var.k(AndroidCompositionLocals_androidKt.f7933c)).getDisplayMetrics().heightPixels);
                    i0Var.s(false);
                    i0Var.j0(1849434622);
                    objU3 = i0Var.U();
                    if (objU3 == w0Var) {
                        objU3 = androidx.compose.animation.core.c.a(fN0);
                        i0Var.t0(objU3);
                    }
                    bVar = (androidx.compose.animation.core.b) objU3;
                    i0Var.s(false);
                    Unit unit19 = Unit.f87273a;
                    i0Var.j0(-1633490746);
                    zH2 = i0Var.h(z8) | i0Var.i(bVar);
                    objU4 = i0Var.U();
                    if (zH2) {
                        objU4 = new DlsHalfCard$DlsHalfCard$1$1(bVar, null, z8);
                        i0Var.t0(objU4);
                    } else {
                        objU4 = new DlsHalfCard$DlsHalfCard$1$1(bVar, null, z8);
                        i0Var.t0(objU4);
                    }
                    i0Var.s(false);
                    androidx.compose.runtime.j.g(i0Var, unit19, (Function2) objU4);
                    i0Var.j0(5004770);
                    i17 = i12 & 458752;
                    if (i17 == 131072) {
                        z10 = true;
                    } else {
                        z10 = false;
                    }
                    objU5 = i0Var.U();
                    if (z10) {
                        objU5 = new in.swiggy.android.composer.feature.voiceSearch.ui.f(5, function1);
                        i0Var.t0(objU5);
                    } else {
                        objU5 = new in.swiggy.android.composer.feature.voiceSearch.ui.f(5, function1);
                        i0Var.t0(objU5);
                    }
                    i0Var.s(false);
                    coil3.svg.internal.a.a(false, (Function0) objU5, i0Var, 0, 1);
                    k0 k0Var19 = n2.f3607c;
                    i0Var.j0(-1633490746);
                    if ((i12 & 3670016) == 1048576) {
                        z11 = true;
                    } else {
                        z11 = false;
                    }
                    if (i17 == 131072) {
                        z12 = true;
                    } else {
                        z12 = false;
                    }
                    z13 = z11 | z12;
                    objU6 = i0Var.U();
                    if (z13) {
                        objU6 = new in.swiggy.android.composer.feature.voiceSearch.ui.f(6, function1);
                        i0Var.t0(objU6);
                    } else {
                        objU6 = new in.swiggy.android.composer.feature.voiceSearch.ui.f(6, function1);
                        i0Var.t0(objU6);
                    }
                    i0Var.s(false);
                    q qVarI19 = p.i(k0Var19, lVar111, null, false, null, null, (Function0) objU6, 28);
                    u0 u0Var19 = androidx.compose.ui.graphics.i0.b;
                    q qVarD11111113 = p.d(qVarI19, jC, u0Var19);
                    eVar = androidx.compose.ui.b.n;
                    boolean z111114 = z8;
                    long j112 = jC;
                    a0 a0VarA19 = z.a(androidx.compose.foundation.layout.k.f3588d, eVar, i0Var, 54);
                    iHashCode = Long.hashCode(i0Var.T);
                    androidx.compose.runtime.internal.k kVarM111115 = i0Var.m();
                    q qVarD11111114 = androidx.compose.ui.j.d(i0Var, qVarD11111113);
                    androidx.compose.ui.node.g.N0.getClass();
                    boolean z111115 = z5;
                    function2 = androidx.compose.ui.node.f.b;
                    i0Var.n0();
                    boolean z218 = z4;
                    if (i0Var.S) {
                        i0Var.l(function2);
                    } else {
                        i0Var.w0();
                    }
                    Function2 function1111111118 = androidx.compose.ui.node.f.f7797g;
                    androidx.compose.runtime.j.r(i0Var, a0VarA19, function1111111118);
                    function3 = androidx.compose.ui.node.f.f7796f;
                    androidx.compose.runtime.j.r(i0Var, kVarM111115, function3);
                    function4 = androidx.compose.ui.node.f.f7800j;
                    if (i0Var.S) {
                        function5 = function3;
                        if (!Intrinsics.e(i0Var.U(), Integer.valueOf(iHashCode))) {
                        }
                        Function2 function1111111119 = androidx.compose.ui.node.f.f7794d;
                        androidx.compose.runtime.j.r(i0Var, qVarD11111114, function1111111119);
                        n1.a(i0Var, n2.c(n2.e(nVar, 1.0f), 1.0f - f11114));
                        i0Var.j0(901425148);
                        if (z6) {
                            i0Var.j0(5004770);
                            if (i17 == 131072) {
                                z17 = true;
                            } else {
                                z17 = false;
                            }
                            objU9 = i0Var.U();
                            if (z17) {
                                objU9 = new in.swiggy.android.composer.feature.voiceSearch.ui.f(7, function1);
                                i0Var.t0(objU9);
                            } else {
                                objU9 = new in.swiggy.android.composer.feature.voiceSearch.ui.f(7, function1);
                                i0Var.t0(objU9);
                            }
                            Function0 function11111111110 = (Function0) objU9;
                            i0Var.s(false);
                            b1 b1Var1117 = new b1(eVar);
                            i0Var.j0(5004770);
                            zI2 = i0Var.i(bVar);
                            objU10 = i0Var.U();
                            if (zI2) {
                                objU10 = new in.swiggy.android.compose.search.result.overlays.g(bVar, 5);
                                i0Var.t0(objU10);
                            } else {
                                objU10 = new in.swiggy.android.compose.search.result.overlays.g(bVar, 5);
                                i0Var.t0(objU10);
                            }
                            i0Var.s(false);
                            f0.h(function11111111110, p.d(n2.o(androidx.compose.foundation.layout.k.o(n1.f(b1Var1117, (Function1) objU10), in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, kotlin.jvm.internal.m.j(i0Var, in.swiggy.android.dls.h.spacing_medium), 7), 44.0f), androidx.compose.ui.graphics.a0.f7014j, androidx.compose.foundation.shape.g.f4514a), false, b.f43994a, i0Var, 24576, 12);
                        }
                        i0Var.s(false);
                        i0Var.j0(5004770);
                        zI = i0Var.i(bVar);
                        objU7 = i0Var.U();
                        if (zI) {
                            objU7 = new in.swiggy.android.compose.search.result.overlays.g(bVar, 6);
                            i0Var.t0(objU7);
                        } else {
                            objU7 = new in.swiggy.android.compose.search.result.overlays.g(bVar, 6);
                            i0Var.t0(objU7);
                        }
                        i0Var.s(false);
                        q qVarThen1117 = n1.f(nVar, (Function1) objU7).then(qVarE);
                        i0Var.j0(1849434622);
                        objU8 = i0Var.U();
                        if (objU8 == w0Var) {
                            objU8 = new in.swiggy.android.discovery.utils.cache.c(21);
                            i0Var.t0(objU8);
                        }
                        i0Var.s(false);
                        q qVarK1117 = androidx.compose.foundation.layout.z2.k(androidx.compose.foundation.layout.k.o(p.d(androidx.compose.ui.draw.n.a(p.i(qVarThen1117, lVar111, null, false, null, null, (Function0) objU8, 28), androidx.compose.foundation.shape.g.d(24.0f, 24.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 12)), androidx.compose.ui.graphics.a0.f7009e, u0Var19), in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, f11115, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 13));
                        z0 z0VarD1117 = r.d(androidx.compose.ui.b.f6879a, false);
                        iHashCode2 = Long.hashCode(i0Var.T);
                        androidx.compose.runtime.internal.k kVarM111116 = i0Var.m();
                        q qVarD11111115 = androidx.compose.ui.j.d(i0Var, qVarK1117);
                        i0Var.n0();
                        if (i0Var.S) {
                            i0Var.l(function2);
                        } else {
                            i0Var.w0();
                        }
                        androidx.compose.runtime.j.r(i0Var, z0VarD1117, function1111111118);
                        androidx.compose.runtime.j.r(i0Var, kVarM111116, function5);
                        if (i0Var.S) {
                            w.A(iHashCode2, i0Var, iHashCode2, function4);
                        } else {
                            w.A(iHashCode2, i0Var, iHashCode2, function4);
                        }
                        androidx.compose.runtime.j.r(i0Var, qVarD11111115, function1111111119);
                        androidx.compose.runtime.internal.f fVar11110 = fVar;
                        fVar11110.invoke(androidx.compose.foundation.layout.w.f3660a, Boolean.valueOf(z111114), i0Var, Integer.valueOf(6 | ((i12 >> 18) & 896)));
                        z14 = true;
                        i0Var.s(true);
                        i0Var.s(true);
                        function6 = function1;
                        qVar2 = nVar;
                        f6 = f11114;
                        f7 = f11115;
                        j3 = j112;
                        z15 = z111115;
                        z16 = z218;
                        fVar2 = fVar11110;
                    } else {
                        function5 = function3;
                    }
                    w.A(iHashCode, i0Var, iHashCode, function4);
                    Function2 function11111111111 = androidx.compose.ui.node.f.f7794d;
                    androidx.compose.runtime.j.r(i0Var, qVarD11111114, function11111111111);
                    n1.a(i0Var, n2.c(n2.e(nVar, 1.0f), 1.0f - f11114));
                    i0Var.j0(901425148);
                    if (z6) {
                        i0Var.j0(5004770);
                        if (i17 == 131072) {
                            z17 = true;
                        } else {
                            z17 = false;
                        }
                        objU9 = i0Var.U();
                        if (z17) {
                            objU9 = new in.swiggy.android.composer.feature.voiceSearch.ui.f(7, function1);
                            i0Var.t0(objU9);
                        } else {
                            objU9 = new in.swiggy.android.composer.feature.voiceSearch.ui.f(7, function1);
                            i0Var.t0(objU9);
                        }
                        Function0 function11111111112 = (Function0) objU9;
                        i0Var.s(false);
                        b1 b1Var1118 = new b1(eVar);
                        i0Var.j0(5004770);
                        zI2 = i0Var.i(bVar);
                        objU10 = i0Var.U();
                        if (zI2) {
                            objU10 = new in.swiggy.android.compose.search.result.overlays.g(bVar, 5);
                            i0Var.t0(objU10);
                        } else {
                            objU10 = new in.swiggy.android.compose.search.result.overlays.g(bVar, 5);
                            i0Var.t0(objU10);
                        }
                        i0Var.s(false);
                        f0.h(function11111111112, p.d(n2.o(androidx.compose.foundation.layout.k.o(n1.f(b1Var1118, (Function1) objU10), in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, kotlin.jvm.internal.m.j(i0Var, in.swiggy.android.dls.h.spacing_medium), 7), 44.0f), androidx.compose.ui.graphics.a0.f7014j, androidx.compose.foundation.shape.g.f4514a), false, b.f43994a, i0Var, 24576, 12);
                    }
                    i0Var.s(false);
                    i0Var.j0(5004770);
                    zI = i0Var.i(bVar);
                    objU7 = i0Var.U();
                    if (zI) {
                        objU7 = new in.swiggy.android.compose.search.result.overlays.g(bVar, 6);
                        i0Var.t0(objU7);
                    } else {
                        objU7 = new in.swiggy.android.compose.search.result.overlays.g(bVar, 6);
                        i0Var.t0(objU7);
                    }
                    i0Var.s(false);
                    q qVarThen1118 = n1.f(nVar, (Function1) objU7).then(qVarE);
                    i0Var.j0(1849434622);
                    objU8 = i0Var.U();
                    if (objU8 == w0Var) {
                        objU8 = new in.swiggy.android.discovery.utils.cache.c(21);
                        i0Var.t0(objU8);
                    }
                    i0Var.s(false);
                    q qVarK1118 = androidx.compose.foundation.layout.z2.k(androidx.compose.foundation.layout.k.o(p.d(androidx.compose.ui.draw.n.a(p.i(qVarThen1118, lVar111, null, false, null, null, (Function0) objU8, 28), androidx.compose.foundation.shape.g.d(24.0f, 24.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 12)), androidx.compose.ui.graphics.a0.f7009e, u0Var19), in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, f11115, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 13));
                    z0 z0VarD1118 = r.d(androidx.compose.ui.b.f6879a, false);
                    iHashCode2 = Long.hashCode(i0Var.T);
                    androidx.compose.runtime.internal.k kVarM111117 = i0Var.m();
                    q qVarD11111116 = androidx.compose.ui.j.d(i0Var, qVarK1118);
                    i0Var.n0();
                    if (i0Var.S) {
                        i0Var.l(function2);
                    } else {
                        i0Var.w0();
                    }
                    androidx.compose.runtime.j.r(i0Var, z0VarD1118, function1111111118);
                    androidx.compose.runtime.j.r(i0Var, kVarM111117, function5);
                    if (i0Var.S) {
                        w.A(iHashCode2, i0Var, iHashCode2, function4);
                    } else {
                        w.A(iHashCode2, i0Var, iHashCode2, function4);
                    }
                    androidx.compose.runtime.j.r(i0Var, qVarD11111116, function11111111111);
                    androidx.compose.runtime.internal.f fVar11111 = fVar;
                    fVar11111.invoke(androidx.compose.foundation.layout.w.f3660a, Boolean.valueOf(z111114), i0Var, Integer.valueOf(6 | ((i12 >> 18) & 896)));
                    z14 = true;
                    i0Var.s(true);
                    i0Var.s(true);
                    function6 = function1;
                    qVar2 = nVar;
                    f6 = f11114;
                    f7 = f11115;
                    j3 = j112;
                    z15 = z111115;
                    z16 = z218;
                    fVar2 = fVar11111;
                }
                y1VarW = i0Var.w();
                if (y1VarW != null) {
                    y1VarW.f6839d = new Function2() { // from class: in.swiggy.android.dls.bottomhalfcards.g
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            ((Integer) obj2).getClass();
                            h.a(qVar2, f6, j3, f7, z16, function6, z14, z15, fVar2, (m) obj, androidx.compose.runtime.j.t(i2 | 1), i3);
                            return Unit.f87273a;
                        }
                    };
                }
            }
            i19 |= 3072;
            f5 = f3;
            i8 = i3 & 16;
            if (i8 != 0) {
                if ((i2 & 24576) == 0) {
                    z4 = z;
                    if (i0Var.h(z4)) {
                        i9 = 16384;
                    } else {
                        i9 = 8192;
                    }
                    i19 |= i9;
                }
                i10 = i3 & 32;
                if (i10 != 0) {
                    i19 |= 196608;
                    function1 = function0;
                } else {
                    function1 = function0;
                    if ((i2 & 196608) == 0) {
                        if (i0Var.i(function1)) {
                            i11 = 131072;
                        } else {
                            i11 = Streams.DEFAULT_BUFFER_SIZE;
                        }
                        i19 |= i11;
                    }
                }
                i12 = i19 | 1572864;
                i13 = i19;
                i14 = i3 & 128;
                if (i14 != 0) {
                    i12 = i13 | 14155776;
                } else if ((i2 & 12582912) == 0) {
                    if (i0Var.h(z3)) {
                        i15 = 8388608;
                    } else {
                        i15 = 4194304;
                    }
                    i12 |= i15;
                }
                if ((i2 & 100663296) == 0) {
                    if (i0Var.i(fVar3)) {
                        i18 = 67108864;
                    } else {
                        i18 = 33554432;
                    }
                    i12 |= i18;
                }
                if ((i12 & 38347923) == 38347922) {
                    if (i20 != 0) {
                        f4 = 0.8f;
                    }
                    if (i4 != 0) {
                        jC = androidx.compose.ui.graphics.i0.c(3003121664L);
                    }
                    if (i6 != 0) {
                        f5 = 24.0f;
                    }
                    if (i8 != 0) {
                        z4 = true;
                    }
                    if (i10 != 0) {
                        function1 = null;
                    }
                    if (i14 != 0) {
                        z5 = false;
                    } else {
                        z5 = z3;
                    }
                    i0Var.j0(1849434622);
                    objU = i0Var.U();
                    w0Var = androidx.compose.runtime.l.f6605a;
                    if (objU == w0Var) {
                        objU = androidx.camera.camera2.internal.l.e(i0Var);
                    }
                    androidx.compose.foundation.interaction.l lVar112 = (androidx.compose.foundation.interaction.l) objU;
                    i0Var.s(false);
                    if (function1 != null) {
                        z6 = true;
                    } else {
                        z6 = false;
                    }
                    z2 z2Var110 = AndroidCompositionLocals_androidKt.b;
                    applicationContext = ((Context) i0Var.k(z2Var110)).getApplicationContext();
                    if (applicationContext instanceof l) {
                        lVar = (l) applicationContext;
                    } else {
                        lVar = null;
                    }
                    if (lVar != null) {
                        aVar = ((CommonAppApplication) lVar).v;
                        if (aVar == null) {
                            Intrinsics.l("remoteConfig");
                            throw null;
                        }
                        zA = ((in.swiggy.android.config.c) ((in.swiggy.android.commoninterfaces.e) aVar.get())).a("enable_dls_halfcard_compose", false);
                    } else {
                        zA = false;
                    }
                    applicationContext2 = ((Context) i0Var.k(z2Var110)).getApplicationContext();
                    if (applicationContext2 instanceof l) {
                        lVar2 = (l) applicationContext2;
                    } else {
                        lVar2 = null;
                    }
                    if (lVar2 != null) {
                        z7 = true;
                    } else {
                        z7 = false;
                    }
                    if (zA) {
                        z8 = false;
                    } else {
                        z8 = false;
                    }
                    float fJ110 = kotlin.jvm.internal.m.j(i0Var, in.swiggy.android.dls.h.half_card_max_width);
                    androidx.compose.ui.unit.d dVar110 = (androidx.compose.ui.unit.d) i0Var.k(i1.f8066h);
                    float f11116 = f4;
                    v1Var = (v1) ((v2) i0Var.k(i1.u));
                    float f11117 = f5;
                    if (v1Var.b == null) {
                        function7 = v1Var.f8150a;
                        if (function7 != null) {
                            k1Var = k1.f8076c;
                        } else {
                            k1Var = k1.f8076c;
                        }
                        v1Var.b = t.p(k1Var);
                        v1Var.f8150a = null;
                    }
                    h1 h1Var110 = v1Var.b;
                    h1Var110.getClass();
                    i16 = (int) (((k1) ((w2) h1Var110).getValue()).f8077a >> 32);
                    iS = dVar110.S(fJ110);
                    i0Var.j0(-1224400529);
                    boolean zE110 = i0Var.e(i16) | i0Var.e(iS);
                    if ((i12 & 29360128) == 8388608) {
                        z9 = true;
                    } else {
                        z9 = false;
                    }
                    zH = zE110 | z9 | i0Var.h(z7);
                    objU2 = i0Var.U();
                    if (zH) {
                        if (i16 <= 0) {
                            iS = 0;
                        } else if (z5) {
                            iS = kotlin.math.c.b(i16 * 0.6f);
                        } else if (z7) {
                            iS = i16;
                        } else {
                            iS = i16;
                        }
                        objU2 = Integer.valueOf(iS);
                        i0Var.t0(objU2);
                    } else {
                        if (i16 <= 0) {
                            iS = 0;
                        } else if (z5) {
                            iS = kotlin.math.c.b(i16 * 0.6f);
                        } else if (z7) {
                            iS = i16;
                        } else {
                            iS = i16;
                        }
                        objU2 = Integer.valueOf(iS);
                        i0Var.t0(objU2);
                    }
                    iIntValue = ((Number) objU2).intValue();
                    i0Var.s(false);
                    nVar = n.b;
                    if (1 <= iIntValue) {
                        qVarE = n2.e(nVar, 1.0f);
                    } else {
                        qVarE = n2.e(nVar, 1.0f);
                    }
                    i0Var.j0(1956905490);
                    fN0 = dVar110.n0(((Resources) i0Var.k(AndroidCompositionLocals_androidKt.f7933c)).getDisplayMetrics().heightPixels);
                    i0Var.s(false);
                    i0Var.j0(1849434622);
                    objU3 = i0Var.U();
                    if (objU3 == w0Var) {
                        objU3 = androidx.compose.animation.core.c.a(fN0);
                        i0Var.t0(objU3);
                    }
                    bVar = (androidx.compose.animation.core.b) objU3;
                    i0Var.s(false);
                    Unit unit110 = Unit.f87273a;
                    i0Var.j0(-1633490746);
                    zH2 = i0Var.h(z8) | i0Var.i(bVar);
                    objU4 = i0Var.U();
                    if (zH2) {
                        objU4 = new DlsHalfCard$DlsHalfCard$1$1(bVar, null, z8);
                        i0Var.t0(objU4);
                    } else {
                        objU4 = new DlsHalfCard$DlsHalfCard$1$1(bVar, null, z8);
                        i0Var.t0(objU4);
                    }
                    i0Var.s(false);
                    androidx.compose.runtime.j.g(i0Var, unit110, (Function2) objU4);
                    i0Var.j0(5004770);
                    i17 = i12 & 458752;
                    if (i17 == 131072) {
                        z10 = true;
                    } else {
                        z10 = false;
                    }
                    objU5 = i0Var.U();
                    if (z10) {
                        objU5 = new in.swiggy.android.composer.feature.voiceSearch.ui.f(5, function1);
                        i0Var.t0(objU5);
                    } else {
                        objU5 = new in.swiggy.android.composer.feature.voiceSearch.ui.f(5, function1);
                        i0Var.t0(objU5);
                    }
                    i0Var.s(false);
                    coil3.svg.internal.a.a(false, (Function0) objU5, i0Var, 0, 1);
                    k0 k0Var110 = n2.f3607c;
                    i0Var.j0(-1633490746);
                    if ((i12 & 3670016) == 1048576) {
                        z11 = true;
                    } else {
                        z11 = false;
                    }
                    if (i17 == 131072) {
                        z12 = true;
                    } else {
                        z12 = false;
                    }
                    z13 = z11 | z12;
                    objU6 = i0Var.U();
                    if (z13) {
                        objU6 = new in.swiggy.android.composer.feature.voiceSearch.ui.f(6, function1);
                        i0Var.t0(objU6);
                    } else {
                        objU6 = new in.swiggy.android.composer.feature.voiceSearch.ui.f(6, function1);
                        i0Var.t0(objU6);
                    }
                    i0Var.s(false);
                    q qVarI110 = p.i(k0Var110, lVar112, null, false, null, null, (Function0) objU6, 28);
                    u0 u0Var110 = androidx.compose.ui.graphics.i0.b;
                    q qVarD11111117 = p.d(qVarI110, jC, u0Var110);
                    eVar = androidx.compose.ui.b.n;
                    boolean z111116 = z8;
                    long j113 = jC;
                    a0 a0VarA110 = z.a(androidx.compose.foundation.layout.k.f3588d, eVar, i0Var, 54);
                    iHashCode = Long.hashCode(i0Var.T);
                    androidx.compose.runtime.internal.k kVarM111118 = i0Var.m();
                    q qVarD11111118 = androidx.compose.ui.j.d(i0Var, qVarD11111117);
                    androidx.compose.ui.node.g.N0.getClass();
                    boolean z111117 = z5;
                    function2 = androidx.compose.ui.node.f.b;
                    i0Var.n0();
                    boolean z219 = z4;
                    if (i0Var.S) {
                        i0Var.l(function2);
                    } else {
                        i0Var.w0();
                    }
                    Function2 function11111111113 = androidx.compose.ui.node.f.f7797g;
                    androidx.compose.runtime.j.r(i0Var, a0VarA110, function11111111113);
                    function3 = androidx.compose.ui.node.f.f7796f;
                    androidx.compose.runtime.j.r(i0Var, kVarM111118, function3);
                    function4 = androidx.compose.ui.node.f.f7800j;
                    if (i0Var.S) {
                        function5 = function3;
                        if (!Intrinsics.e(i0Var.U(), Integer.valueOf(iHashCode))) {
                        }
                        Function2 function11111111114 = androidx.compose.ui.node.f.f7794d;
                        androidx.compose.runtime.j.r(i0Var, qVarD11111118, function11111111114);
                        n1.a(i0Var, n2.c(n2.e(nVar, 1.0f), 1.0f - f11116));
                        i0Var.j0(901425148);
                        if (z6) {
                            i0Var.j0(5004770);
                            if (i17 == 131072) {
                                z17 = true;
                            } else {
                                z17 = false;
                            }
                            objU9 = i0Var.U();
                            if (z17) {
                                objU9 = new in.swiggy.android.composer.feature.voiceSearch.ui.f(7, function1);
                                i0Var.t0(objU9);
                            } else {
                                objU9 = new in.swiggy.android.composer.feature.voiceSearch.ui.f(7, function1);
                                i0Var.t0(objU9);
                            }
                            Function0 function11111111115 = (Function0) objU9;
                            i0Var.s(false);
                            b1 b1Var1119 = new b1(eVar);
                            i0Var.j0(5004770);
                            zI2 = i0Var.i(bVar);
                            objU10 = i0Var.U();
                            if (zI2) {
                                objU10 = new in.swiggy.android.compose.search.result.overlays.g(bVar, 5);
                                i0Var.t0(objU10);
                            } else {
                                objU10 = new in.swiggy.android.compose.search.result.overlays.g(bVar, 5);
                                i0Var.t0(objU10);
                            }
                            i0Var.s(false);
                            f0.h(function11111111115, p.d(n2.o(androidx.compose.foundation.layout.k.o(n1.f(b1Var1119, (Function1) objU10), in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, kotlin.jvm.internal.m.j(i0Var, in.swiggy.android.dls.h.spacing_medium), 7), 44.0f), androidx.compose.ui.graphics.a0.f7014j, androidx.compose.foundation.shape.g.f4514a), false, b.f43994a, i0Var, 24576, 12);
                        }
                        i0Var.s(false);
                        i0Var.j0(5004770);
                        zI = i0Var.i(bVar);
                        objU7 = i0Var.U();
                        if (zI) {
                            objU7 = new in.swiggy.android.compose.search.result.overlays.g(bVar, 6);
                            i0Var.t0(objU7);
                        } else {
                            objU7 = new in.swiggy.android.compose.search.result.overlays.g(bVar, 6);
                            i0Var.t0(objU7);
                        }
                        i0Var.s(false);
                        q qVarThen1119 = n1.f(nVar, (Function1) objU7).then(qVarE);
                        i0Var.j0(1849434622);
                        objU8 = i0Var.U();
                        if (objU8 == w0Var) {
                            objU8 = new in.swiggy.android.discovery.utils.cache.c(21);
                            i0Var.t0(objU8);
                        }
                        i0Var.s(false);
                        q qVarK1119 = androidx.compose.foundation.layout.z2.k(androidx.compose.foundation.layout.k.o(p.d(androidx.compose.ui.draw.n.a(p.i(qVarThen1119, lVar112, null, false, null, null, (Function0) objU8, 28), androidx.compose.foundation.shape.g.d(24.0f, 24.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 12)), androidx.compose.ui.graphics.a0.f7009e, u0Var110), in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, f11117, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 13));
                        z0 z0VarD1119 = r.d(androidx.compose.ui.b.f6879a, false);
                        iHashCode2 = Long.hashCode(i0Var.T);
                        androidx.compose.runtime.internal.k kVarM111119 = i0Var.m();
                        q qVarD11111119 = androidx.compose.ui.j.d(i0Var, qVarK1119);
                        i0Var.n0();
                        if (i0Var.S) {
                            i0Var.l(function2);
                        } else {
                            i0Var.w0();
                        }
                        androidx.compose.runtime.j.r(i0Var, z0VarD1119, function11111111113);
                        androidx.compose.runtime.j.r(i0Var, kVarM111119, function5);
                        if (i0Var.S) {
                            w.A(iHashCode2, i0Var, iHashCode2, function4);
                        } else {
                            w.A(iHashCode2, i0Var, iHashCode2, function4);
                        }
                        androidx.compose.runtime.j.r(i0Var, qVarD11111119, function11111111114);
                        androidx.compose.runtime.internal.f fVar11112 = fVar;
                        fVar11112.invoke(androidx.compose.foundation.layout.w.f3660a, Boolean.valueOf(z111116), i0Var, Integer.valueOf(6 | ((i12 >> 18) & 896)));
                        z14 = true;
                        i0Var.s(true);
                        i0Var.s(true);
                        function6 = function1;
                        qVar2 = nVar;
                        f6 = f11116;
                        f7 = f11117;
                        j3 = j113;
                        z15 = z111117;
                        z16 = z219;
                        fVar2 = fVar11112;
                    } else {
                        function5 = function3;
                    }
                    w.A(iHashCode, i0Var, iHashCode, function4);
                    Function2 function11111111116 = androidx.compose.ui.node.f.f7794d;
                    androidx.compose.runtime.j.r(i0Var, qVarD11111118, function11111111116);
                    n1.a(i0Var, n2.c(n2.e(nVar, 1.0f), 1.0f - f11116));
                    i0Var.j0(901425148);
                    if (z6) {
                        i0Var.j0(5004770);
                        if (i17 == 131072) {
                            z17 = true;
                        } else {
                            z17 = false;
                        }
                        objU9 = i0Var.U();
                        if (z17) {
                            objU9 = new in.swiggy.android.composer.feature.voiceSearch.ui.f(7, function1);
                            i0Var.t0(objU9);
                        } else {
                            objU9 = new in.swiggy.android.composer.feature.voiceSearch.ui.f(7, function1);
                            i0Var.t0(objU9);
                        }
                        Function0 function11111111117 = (Function0) objU9;
                        i0Var.s(false);
                        b1 b1Var11110 = new b1(eVar);
                        i0Var.j0(5004770);
                        zI2 = i0Var.i(bVar);
                        objU10 = i0Var.U();
                        if (zI2) {
                            objU10 = new in.swiggy.android.compose.search.result.overlays.g(bVar, 5);
                            i0Var.t0(objU10);
                        } else {
                            objU10 = new in.swiggy.android.compose.search.result.overlays.g(bVar, 5);
                            i0Var.t0(objU10);
                        }
                        i0Var.s(false);
                        f0.h(function11111111117, p.d(n2.o(androidx.compose.foundation.layout.k.o(n1.f(b1Var11110, (Function1) objU10), in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, kotlin.jvm.internal.m.j(i0Var, in.swiggy.android.dls.h.spacing_medium), 7), 44.0f), androidx.compose.ui.graphics.a0.f7014j, androidx.compose.foundation.shape.g.f4514a), false, b.f43994a, i0Var, 24576, 12);
                    }
                    i0Var.s(false);
                    i0Var.j0(5004770);
                    zI = i0Var.i(bVar);
                    objU7 = i0Var.U();
                    if (zI) {
                        objU7 = new in.swiggy.android.compose.search.result.overlays.g(bVar, 6);
                        i0Var.t0(objU7);
                    } else {
                        objU7 = new in.swiggy.android.compose.search.result.overlays.g(bVar, 6);
                        i0Var.t0(objU7);
                    }
                    i0Var.s(false);
                    q qVarThen11110 = n1.f(nVar, (Function1) objU7).then(qVarE);
                    i0Var.j0(1849434622);
                    objU8 = i0Var.U();
                    if (objU8 == w0Var) {
                        objU8 = new in.swiggy.android.discovery.utils.cache.c(21);
                        i0Var.t0(objU8);
                    }
                    i0Var.s(false);
                    q qVarK11110 = androidx.compose.foundation.layout.z2.k(androidx.compose.foundation.layout.k.o(p.d(androidx.compose.ui.draw.n.a(p.i(qVarThen11110, lVar112, null, false, null, null, (Function0) objU8, 28), androidx.compose.foundation.shape.g.d(24.0f, 24.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 12)), androidx.compose.ui.graphics.a0.f7009e, u0Var110), in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, f11117, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 13));
                    z0 z0VarD11110 = r.d(androidx.compose.ui.b.f6879a, false);
                    iHashCode2 = Long.hashCode(i0Var.T);
                    androidx.compose.runtime.internal.k kVarM1111110 = i0Var.m();
                    q qVarD111111110 = androidx.compose.ui.j.d(i0Var, qVarK11110);
                    i0Var.n0();
                    if (i0Var.S) {
                        i0Var.l(function2);
                    } else {
                        i0Var.w0();
                    }
                    androidx.compose.runtime.j.r(i0Var, z0VarD11110, function11111111113);
                    androidx.compose.runtime.j.r(i0Var, kVarM1111110, function5);
                    if (i0Var.S) {
                        w.A(iHashCode2, i0Var, iHashCode2, function4);
                    } else {
                        w.A(iHashCode2, i0Var, iHashCode2, function4);
                    }
                    androidx.compose.runtime.j.r(i0Var, qVarD111111110, function11111111116);
                    androidx.compose.runtime.internal.f fVar11113 = fVar;
                    fVar11113.invoke(androidx.compose.foundation.layout.w.f3660a, Boolean.valueOf(z111116), i0Var, Integer.valueOf(6 | ((i12 >> 18) & 896)));
                    z14 = true;
                    i0Var.s(true);
                    i0Var.s(true);
                    function6 = function1;
                    qVar2 = nVar;
                    f6 = f11116;
                    f7 = f11117;
                    j3 = j113;
                    z15 = z111117;
                    z16 = z219;
                    fVar2 = fVar11113;
                } else {
                    if (i20 != 0) {
                        f4 = 0.8f;
                    }
                    if (i4 != 0) {
                        jC = androidx.compose.ui.graphics.i0.c(3003121664L);
                    }
                    if (i6 != 0) {
                        f5 = 24.0f;
                    }
                    if (i8 != 0) {
                        z4 = true;
                    }
                    if (i10 != 0) {
                        function1 = null;
                    }
                    if (i14 != 0) {
                        z5 = false;
                    } else {
                        z5 = z3;
                    }
                    i0Var.j0(1849434622);
                    objU = i0Var.U();
                    w0Var = androidx.compose.runtime.l.f6605a;
                    if (objU == w0Var) {
                        objU = androidx.camera.camera2.internal.l.e(i0Var);
                    }
                    androidx.compose.foundation.interaction.l lVar113 = (androidx.compose.foundation.interaction.l) objU;
                    i0Var.s(false);
                    if (function1 != null) {
                        z6 = true;
                    } else {
                        z6 = false;
                    }
                    z2 z2Var111 = AndroidCompositionLocals_androidKt.b;
                    applicationContext = ((Context) i0Var.k(z2Var111)).getApplicationContext();
                    if (applicationContext instanceof l) {
                        lVar = (l) applicationContext;
                    } else {
                        lVar = null;
                    }
                    if (lVar != null) {
                        aVar = ((CommonAppApplication) lVar).v;
                        if (aVar == null) {
                            Intrinsics.l("remoteConfig");
                            throw null;
                        }
                        zA = ((in.swiggy.android.config.c) ((in.swiggy.android.commoninterfaces.e) aVar.get())).a("enable_dls_halfcard_compose", false);
                    } else {
                        zA = false;
                    }
                    applicationContext2 = ((Context) i0Var.k(z2Var111)).getApplicationContext();
                    if (applicationContext2 instanceof l) {
                        lVar2 = (l) applicationContext2;
                    } else {
                        lVar2 = null;
                    }
                    if (lVar2 != null) {
                        z7 = true;
                    } else {
                        z7 = false;
                    }
                    if (zA) {
                        z8 = false;
                    } else {
                        z8 = false;
                    }
                    float fJ111 = kotlin.jvm.internal.m.j(i0Var, in.swiggy.android.dls.h.half_card_max_width);
                    androidx.compose.ui.unit.d dVar111 = (androidx.compose.ui.unit.d) i0Var.k(i1.f8066h);
                    float f11118 = f4;
                    v1Var = (v1) ((v2) i0Var.k(i1.u));
                    float f11119 = f5;
                    if (v1Var.b == null) {
                        function7 = v1Var.f8150a;
                        if (function7 != null) {
                            k1Var = k1.f8076c;
                        } else {
                            k1Var = k1.f8076c;
                        }
                        v1Var.b = t.p(k1Var);
                        v1Var.f8150a = null;
                    }
                    h1 h1Var111 = v1Var.b;
                    h1Var111.getClass();
                    i16 = (int) (((k1) ((w2) h1Var111).getValue()).f8077a >> 32);
                    iS = dVar111.S(fJ111);
                    i0Var.j0(-1224400529);
                    boolean zE111 = i0Var.e(i16) | i0Var.e(iS);
                    if ((i12 & 29360128) == 8388608) {
                        z9 = true;
                    } else {
                        z9 = false;
                    }
                    zH = zE111 | z9 | i0Var.h(z7);
                    objU2 = i0Var.U();
                    if (zH) {
                        if (i16 <= 0) {
                            iS = 0;
                        } else if (z5) {
                            iS = kotlin.math.c.b(i16 * 0.6f);
                        } else if (z7) {
                            iS = i16;
                        } else {
                            iS = i16;
                        }
                        objU2 = Integer.valueOf(iS);
                        i0Var.t0(objU2);
                    } else {
                        if (i16 <= 0) {
                            iS = 0;
                        } else if (z5) {
                            iS = kotlin.math.c.b(i16 * 0.6f);
                        } else if (z7) {
                            iS = i16;
                        } else {
                            iS = i16;
                        }
                        objU2 = Integer.valueOf(iS);
                        i0Var.t0(objU2);
                    }
                    iIntValue = ((Number) objU2).intValue();
                    i0Var.s(false);
                    nVar = n.b;
                    if (1 <= iIntValue) {
                        qVarE = n2.e(nVar, 1.0f);
                    } else {
                        qVarE = n2.e(nVar, 1.0f);
                    }
                    i0Var.j0(1956905490);
                    fN0 = dVar111.n0(((Resources) i0Var.k(AndroidCompositionLocals_androidKt.f7933c)).getDisplayMetrics().heightPixels);
                    i0Var.s(false);
                    i0Var.j0(1849434622);
                    objU3 = i0Var.U();
                    if (objU3 == w0Var) {
                        objU3 = androidx.compose.animation.core.c.a(fN0);
                        i0Var.t0(objU3);
                    }
                    bVar = (androidx.compose.animation.core.b) objU3;
                    i0Var.s(false);
                    Unit unit111 = Unit.f87273a;
                    i0Var.j0(-1633490746);
                    zH2 = i0Var.h(z8) | i0Var.i(bVar);
                    objU4 = i0Var.U();
                    if (zH2) {
                        objU4 = new DlsHalfCard$DlsHalfCard$1$1(bVar, null, z8);
                        i0Var.t0(objU4);
                    } else {
                        objU4 = new DlsHalfCard$DlsHalfCard$1$1(bVar, null, z8);
                        i0Var.t0(objU4);
                    }
                    i0Var.s(false);
                    androidx.compose.runtime.j.g(i0Var, unit111, (Function2) objU4);
                    i0Var.j0(5004770);
                    i17 = i12 & 458752;
                    if (i17 == 131072) {
                        z10 = true;
                    } else {
                        z10 = false;
                    }
                    objU5 = i0Var.U();
                    if (z10) {
                        objU5 = new in.swiggy.android.composer.feature.voiceSearch.ui.f(5, function1);
                        i0Var.t0(objU5);
                    } else {
                        objU5 = new in.swiggy.android.composer.feature.voiceSearch.ui.f(5, function1);
                        i0Var.t0(objU5);
                    }
                    i0Var.s(false);
                    coil3.svg.internal.a.a(false, (Function0) objU5, i0Var, 0, 1);
                    k0 k0Var111 = n2.f3607c;
                    i0Var.j0(-1633490746);
                    if ((i12 & 3670016) == 1048576) {
                        z11 = true;
                    } else {
                        z11 = false;
                    }
                    if (i17 == 131072) {
                        z12 = true;
                    } else {
                        z12 = false;
                    }
                    z13 = z11 | z12;
                    objU6 = i0Var.U();
                    if (z13) {
                        objU6 = new in.swiggy.android.composer.feature.voiceSearch.ui.f(6, function1);
                        i0Var.t0(objU6);
                    } else {
                        objU6 = new in.swiggy.android.composer.feature.voiceSearch.ui.f(6, function1);
                        i0Var.t0(objU6);
                    }
                    i0Var.s(false);
                    q qVarI111 = p.i(k0Var111, lVar113, null, false, null, null, (Function0) objU6, 28);
                    u0 u0Var111 = androidx.compose.ui.graphics.i0.b;
                    q qVarD111111111 = p.d(qVarI111, jC, u0Var111);
                    eVar = androidx.compose.ui.b.n;
                    boolean z111118 = z8;
                    long j114 = jC;
                    a0 a0VarA111 = z.a(androidx.compose.foundation.layout.k.f3588d, eVar, i0Var, 54);
                    iHashCode = Long.hashCode(i0Var.T);
                    androidx.compose.runtime.internal.k kVarM1111111 = i0Var.m();
                    q qVarD111111112 = androidx.compose.ui.j.d(i0Var, qVarD111111111);
                    androidx.compose.ui.node.g.N0.getClass();
                    boolean z111119 = z5;
                    function2 = androidx.compose.ui.node.f.b;
                    i0Var.n0();
                    boolean z2110 = z4;
                    if (i0Var.S) {
                        i0Var.l(function2);
                    } else {
                        i0Var.w0();
                    }
                    Function2 function11111111118 = androidx.compose.ui.node.f.f7797g;
                    androidx.compose.runtime.j.r(i0Var, a0VarA111, function11111111118);
                    function3 = androidx.compose.ui.node.f.f7796f;
                    androidx.compose.runtime.j.r(i0Var, kVarM1111111, function3);
                    function4 = androidx.compose.ui.node.f.f7800j;
                    if (i0Var.S) {
                        function5 = function3;
                        if (!Intrinsics.e(i0Var.U(), Integer.valueOf(iHashCode))) {
                        }
                        Function2 function11111111119 = androidx.compose.ui.node.f.f7794d;
                        androidx.compose.runtime.j.r(i0Var, qVarD111111112, function11111111119);
                        n1.a(i0Var, n2.c(n2.e(nVar, 1.0f), 1.0f - f11118));
                        i0Var.j0(901425148);
                        if (z6) {
                            i0Var.j0(5004770);
                            if (i17 == 131072) {
                                z17 = true;
                            } else {
                                z17 = false;
                            }
                            objU9 = i0Var.U();
                            if (z17) {
                                objU9 = new in.swiggy.android.composer.feature.voiceSearch.ui.f(7, function1);
                                i0Var.t0(objU9);
                            } else {
                                objU9 = new in.swiggy.android.composer.feature.voiceSearch.ui.f(7, function1);
                                i0Var.t0(objU9);
                            }
                            Function0 function111111111110 = (Function0) objU9;
                            i0Var.s(false);
                            b1 b1Var11111 = new b1(eVar);
                            i0Var.j0(5004770);
                            zI2 = i0Var.i(bVar);
                            objU10 = i0Var.U();
                            if (zI2) {
                                objU10 = new in.swiggy.android.compose.search.result.overlays.g(bVar, 5);
                                i0Var.t0(objU10);
                            } else {
                                objU10 = new in.swiggy.android.compose.search.result.overlays.g(bVar, 5);
                                i0Var.t0(objU10);
                            }
                            i0Var.s(false);
                            f0.h(function111111111110, p.d(n2.o(androidx.compose.foundation.layout.k.o(n1.f(b1Var11111, (Function1) objU10), in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, kotlin.jvm.internal.m.j(i0Var, in.swiggy.android.dls.h.spacing_medium), 7), 44.0f), androidx.compose.ui.graphics.a0.f7014j, androidx.compose.foundation.shape.g.f4514a), false, b.f43994a, i0Var, 24576, 12);
                        }
                        i0Var.s(false);
                        i0Var.j0(5004770);
                        zI = i0Var.i(bVar);
                        objU7 = i0Var.U();
                        if (zI) {
                            objU7 = new in.swiggy.android.compose.search.result.overlays.g(bVar, 6);
                            i0Var.t0(objU7);
                        } else {
                            objU7 = new in.swiggy.android.compose.search.result.overlays.g(bVar, 6);
                            i0Var.t0(objU7);
                        }
                        i0Var.s(false);
                        q qVarThen11111 = n1.f(nVar, (Function1) objU7).then(qVarE);
                        i0Var.j0(1849434622);
                        objU8 = i0Var.U();
                        if (objU8 == w0Var) {
                            objU8 = new in.swiggy.android.discovery.utils.cache.c(21);
                            i0Var.t0(objU8);
                        }
                        i0Var.s(false);
                        q qVarK11111 = androidx.compose.foundation.layout.z2.k(androidx.compose.foundation.layout.k.o(p.d(androidx.compose.ui.draw.n.a(p.i(qVarThen11111, lVar113, null, false, null, null, (Function0) objU8, 28), androidx.compose.foundation.shape.g.d(24.0f, 24.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 12)), androidx.compose.ui.graphics.a0.f7009e, u0Var111), in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, f11119, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 13));
                        z0 z0VarD11111 = r.d(androidx.compose.ui.b.f6879a, false);
                        iHashCode2 = Long.hashCode(i0Var.T);
                        androidx.compose.runtime.internal.k kVarM1111112 = i0Var.m();
                        q qVarD111111113 = androidx.compose.ui.j.d(i0Var, qVarK11111);
                        i0Var.n0();
                        if (i0Var.S) {
                            i0Var.l(function2);
                        } else {
                            i0Var.w0();
                        }
                        androidx.compose.runtime.j.r(i0Var, z0VarD11111, function11111111118);
                        androidx.compose.runtime.j.r(i0Var, kVarM1111112, function5);
                        if (i0Var.S) {
                            w.A(iHashCode2, i0Var, iHashCode2, function4);
                        } else {
                            w.A(iHashCode2, i0Var, iHashCode2, function4);
                        }
                        androidx.compose.runtime.j.r(i0Var, qVarD111111113, function11111111119);
                        androidx.compose.runtime.internal.f fVar11114 = fVar;
                        fVar11114.invoke(androidx.compose.foundation.layout.w.f3660a, Boolean.valueOf(z111118), i0Var, Integer.valueOf(6 | ((i12 >> 18) & 896)));
                        z14 = true;
                        i0Var.s(true);
                        i0Var.s(true);
                        function6 = function1;
                        qVar2 = nVar;
                        f6 = f11118;
                        f7 = f11119;
                        j3 = j114;
                        z15 = z111119;
                        z16 = z2110;
                        fVar2 = fVar11114;
                    } else {
                        function5 = function3;
                    }
                    w.A(iHashCode, i0Var, iHashCode, function4);
                    Function2 function111111111111 = androidx.compose.ui.node.f.f7794d;
                    androidx.compose.runtime.j.r(i0Var, qVarD111111112, function111111111111);
                    n1.a(i0Var, n2.c(n2.e(nVar, 1.0f), 1.0f - f11118));
                    i0Var.j0(901425148);
                    if (z6) {
                        i0Var.j0(5004770);
                        if (i17 == 131072) {
                            z17 = true;
                        } else {
                            z17 = false;
                        }
                        objU9 = i0Var.U();
                        if (z17) {
                            objU9 = new in.swiggy.android.composer.feature.voiceSearch.ui.f(7, function1);
                            i0Var.t0(objU9);
                        } else {
                            objU9 = new in.swiggy.android.composer.feature.voiceSearch.ui.f(7, function1);
                            i0Var.t0(objU9);
                        }
                        Function0 function111111111112 = (Function0) objU9;
                        i0Var.s(false);
                        b1 b1Var11112 = new b1(eVar);
                        i0Var.j0(5004770);
                        zI2 = i0Var.i(bVar);
                        objU10 = i0Var.U();
                        if (zI2) {
                            objU10 = new in.swiggy.android.compose.search.result.overlays.g(bVar, 5);
                            i0Var.t0(objU10);
                        } else {
                            objU10 = new in.swiggy.android.compose.search.result.overlays.g(bVar, 5);
                            i0Var.t0(objU10);
                        }
                        i0Var.s(false);
                        f0.h(function111111111112, p.d(n2.o(androidx.compose.foundation.layout.k.o(n1.f(b1Var11112, (Function1) objU10), in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, kotlin.jvm.internal.m.j(i0Var, in.swiggy.android.dls.h.spacing_medium), 7), 44.0f), androidx.compose.ui.graphics.a0.f7014j, androidx.compose.foundation.shape.g.f4514a), false, b.f43994a, i0Var, 24576, 12);
                    }
                    i0Var.s(false);
                    i0Var.j0(5004770);
                    zI = i0Var.i(bVar);
                    objU7 = i0Var.U();
                    if (zI) {
                        objU7 = new in.swiggy.android.compose.search.result.overlays.g(bVar, 6);
                        i0Var.t0(objU7);
                    } else {
                        objU7 = new in.swiggy.android.compose.search.result.overlays.g(bVar, 6);
                        i0Var.t0(objU7);
                    }
                    i0Var.s(false);
                    q qVarThen11112 = n1.f(nVar, (Function1) objU7).then(qVarE);
                    i0Var.j0(1849434622);
                    objU8 = i0Var.U();
                    if (objU8 == w0Var) {
                        objU8 = new in.swiggy.android.discovery.utils.cache.c(21);
                        i0Var.t0(objU8);
                    }
                    i0Var.s(false);
                    q qVarK11112 = androidx.compose.foundation.layout.z2.k(androidx.compose.foundation.layout.k.o(p.d(androidx.compose.ui.draw.n.a(p.i(qVarThen11112, lVar113, null, false, null, null, (Function0) objU8, 28), androidx.compose.foundation.shape.g.d(24.0f, 24.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 12)), androidx.compose.ui.graphics.a0.f7009e, u0Var111), in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, f11119, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 13));
                    z0 z0VarD11112 = r.d(androidx.compose.ui.b.f6879a, false);
                    iHashCode2 = Long.hashCode(i0Var.T);
                    androidx.compose.runtime.internal.k kVarM1111113 = i0Var.m();
                    q qVarD111111114 = androidx.compose.ui.j.d(i0Var, qVarK11112);
                    i0Var.n0();
                    if (i0Var.S) {
                        i0Var.l(function2);
                    } else {
                        i0Var.w0();
                    }
                    androidx.compose.runtime.j.r(i0Var, z0VarD11112, function11111111118);
                    androidx.compose.runtime.j.r(i0Var, kVarM1111113, function5);
                    if (i0Var.S) {
                        w.A(iHashCode2, i0Var, iHashCode2, function4);
                    } else {
                        w.A(iHashCode2, i0Var, iHashCode2, function4);
                    }
                    androidx.compose.runtime.j.r(i0Var, qVarD111111114, function111111111111);
                    androidx.compose.runtime.internal.f fVar11115 = fVar;
                    fVar11115.invoke(androidx.compose.foundation.layout.w.f3660a, Boolean.valueOf(z111118), i0Var, Integer.valueOf(6 | ((i12 >> 18) & 896)));
                    z14 = true;
                    i0Var.s(true);
                    i0Var.s(true);
                    function6 = function1;
                    qVar2 = nVar;
                    f6 = f11118;
                    f7 = f11119;
                    j3 = j114;
                    z15 = z111119;
                    z16 = z2110;
                    fVar2 = fVar11115;
                }
                y1VarW = i0Var.w();
                if (y1VarW != null) {
                    y1VarW.f6839d = new Function2() { // from class: in.swiggy.android.dls.bottomhalfcards.g
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            ((Integer) obj2).getClass();
                            h.a(qVar2, f6, j3, f7, z16, function6, z14, z15, fVar2, (m) obj, androidx.compose.runtime.j.t(i2 | 1), i3);
                            return Unit.f87273a;
                        }
                    };
                }
            }
            i19 |= 24576;
            z4 = z;
            i10 = i3 & 32;
            if (i10 != 0) {
                i19 |= 196608;
                function1 = function0;
            } else {
                function1 = function0;
                if ((i2 & 196608) == 0) {
                    if (i0Var.i(function1)) {
                        i11 = 131072;
                    } else {
                        i11 = Streams.DEFAULT_BUFFER_SIZE;
                    }
                    i19 |= i11;
                }
            }
            i12 = i19 | 1572864;
            i13 = i19;
            i14 = i3 & 128;
            if (i14 != 0) {
                i12 = i13 | 14155776;
            } else if ((i2 & 12582912) == 0) {
                if (i0Var.h(z3)) {
                    i15 = 8388608;
                } else {
                    i15 = 4194304;
                }
                i12 |= i15;
            }
            if ((i2 & 100663296) == 0) {
                if (i0Var.i(fVar3)) {
                    i18 = 67108864;
                } else {
                    i18 = 33554432;
                }
                i12 |= i18;
            }
            if ((i12 & 38347923) == 38347922) {
                if (i20 != 0) {
                    f4 = 0.8f;
                }
                if (i4 != 0) {
                    jC = androidx.compose.ui.graphics.i0.c(3003121664L);
                }
                if (i6 != 0) {
                    f5 = 24.0f;
                }
                if (i8 != 0) {
                    z4 = true;
                }
                if (i10 != 0) {
                    function1 = null;
                }
                if (i14 != 0) {
                    z5 = false;
                } else {
                    z5 = z3;
                }
                i0Var.j0(1849434622);
                objU = i0Var.U();
                w0Var = androidx.compose.runtime.l.f6605a;
                if (objU == w0Var) {
                    objU = androidx.camera.camera2.internal.l.e(i0Var);
                }
                androidx.compose.foundation.interaction.l lVar114 = (androidx.compose.foundation.interaction.l) objU;
                i0Var.s(false);
                if (function1 != null) {
                    z6 = true;
                } else {
                    z6 = false;
                }
                z2 z2Var112 = AndroidCompositionLocals_androidKt.b;
                applicationContext = ((Context) i0Var.k(z2Var112)).getApplicationContext();
                if (applicationContext instanceof l) {
                    lVar = (l) applicationContext;
                } else {
                    lVar = null;
                }
                if (lVar != null) {
                    aVar = ((CommonAppApplication) lVar).v;
                    if (aVar == null) {
                        Intrinsics.l("remoteConfig");
                        throw null;
                    }
                    zA = ((in.swiggy.android.config.c) ((in.swiggy.android.commoninterfaces.e) aVar.get())).a("enable_dls_halfcard_compose", false);
                } else {
                    zA = false;
                }
                applicationContext2 = ((Context) i0Var.k(z2Var112)).getApplicationContext();
                if (applicationContext2 instanceof l) {
                    lVar2 = (l) applicationContext2;
                } else {
                    lVar2 = null;
                }
                if (lVar2 != null) {
                    z7 = true;
                } else {
                    z7 = false;
                }
                if (zA) {
                    z8 = false;
                } else {
                    z8 = false;
                }
                float fJ112 = kotlin.jvm.internal.m.j(i0Var, in.swiggy.android.dls.h.half_card_max_width);
                androidx.compose.ui.unit.d dVar112 = (androidx.compose.ui.unit.d) i0Var.k(i1.f8066h);
                float f111110 = f4;
                v1Var = (v1) ((v2) i0Var.k(i1.u));
                float f111111 = f5;
                if (v1Var.b == null) {
                    function7 = v1Var.f8150a;
                    if (function7 != null) {
                        k1Var = k1.f8076c;
                    } else {
                        k1Var = k1.f8076c;
                    }
                    v1Var.b = t.p(k1Var);
                    v1Var.f8150a = null;
                }
                h1 h1Var112 = v1Var.b;
                h1Var112.getClass();
                i16 = (int) (((k1) ((w2) h1Var112).getValue()).f8077a >> 32);
                iS = dVar112.S(fJ112);
                i0Var.j0(-1224400529);
                boolean zE112 = i0Var.e(i16) | i0Var.e(iS);
                if ((i12 & 29360128) == 8388608) {
                    z9 = true;
                } else {
                    z9 = false;
                }
                zH = zE112 | z9 | i0Var.h(z7);
                objU2 = i0Var.U();
                if (zH) {
                    if (i16 <= 0) {
                        iS = 0;
                    } else if (z5) {
                        iS = kotlin.math.c.b(i16 * 0.6f);
                    } else if (z7) {
                        iS = i16;
                    } else {
                        iS = i16;
                    }
                    objU2 = Integer.valueOf(iS);
                    i0Var.t0(objU2);
                } else {
                    if (i16 <= 0) {
                        iS = 0;
                    } else if (z5) {
                        iS = kotlin.math.c.b(i16 * 0.6f);
                    } else if (z7) {
                        iS = i16;
                    } else {
                        iS = i16;
                    }
                    objU2 = Integer.valueOf(iS);
                    i0Var.t0(objU2);
                }
                iIntValue = ((Number) objU2).intValue();
                i0Var.s(false);
                nVar = n.b;
                if (1 <= iIntValue) {
                    qVarE = n2.e(nVar, 1.0f);
                } else {
                    qVarE = n2.e(nVar, 1.0f);
                }
                i0Var.j0(1956905490);
                fN0 = dVar112.n0(((Resources) i0Var.k(AndroidCompositionLocals_androidKt.f7933c)).getDisplayMetrics().heightPixels);
                i0Var.s(false);
                i0Var.j0(1849434622);
                objU3 = i0Var.U();
                if (objU3 == w0Var) {
                    objU3 = androidx.compose.animation.core.c.a(fN0);
                    i0Var.t0(objU3);
                }
                bVar = (androidx.compose.animation.core.b) objU3;
                i0Var.s(false);
                Unit unit112 = Unit.f87273a;
                i0Var.j0(-1633490746);
                zH2 = i0Var.h(z8) | i0Var.i(bVar);
                objU4 = i0Var.U();
                if (zH2) {
                    objU4 = new DlsHalfCard$DlsHalfCard$1$1(bVar, null, z8);
                    i0Var.t0(objU4);
                } else {
                    objU4 = new DlsHalfCard$DlsHalfCard$1$1(bVar, null, z8);
                    i0Var.t0(objU4);
                }
                i0Var.s(false);
                androidx.compose.runtime.j.g(i0Var, unit112, (Function2) objU4);
                i0Var.j0(5004770);
                i17 = i12 & 458752;
                if (i17 == 131072) {
                    z10 = true;
                } else {
                    z10 = false;
                }
                objU5 = i0Var.U();
                if (z10) {
                    objU5 = new in.swiggy.android.composer.feature.voiceSearch.ui.f(5, function1);
                    i0Var.t0(objU5);
                } else {
                    objU5 = new in.swiggy.android.composer.feature.voiceSearch.ui.f(5, function1);
                    i0Var.t0(objU5);
                }
                i0Var.s(false);
                coil3.svg.internal.a.a(false, (Function0) objU5, i0Var, 0, 1);
                k0 k0Var112 = n2.f3607c;
                i0Var.j0(-1633490746);
                if ((i12 & 3670016) == 1048576) {
                    z11 = true;
                } else {
                    z11 = false;
                }
                if (i17 == 131072) {
                    z12 = true;
                } else {
                    z12 = false;
                }
                z13 = z11 | z12;
                objU6 = i0Var.U();
                if (z13) {
                    objU6 = new in.swiggy.android.composer.feature.voiceSearch.ui.f(6, function1);
                    i0Var.t0(objU6);
                } else {
                    objU6 = new in.swiggy.android.composer.feature.voiceSearch.ui.f(6, function1);
                    i0Var.t0(objU6);
                }
                i0Var.s(false);
                q qVarI112 = p.i(k0Var112, lVar114, null, false, null, null, (Function0) objU6, 28);
                u0 u0Var112 = androidx.compose.ui.graphics.i0.b;
                q qVarD111111115 = p.d(qVarI112, jC, u0Var112);
                eVar = androidx.compose.ui.b.n;
                boolean z1111110 = z8;
                long j115 = jC;
                a0 a0VarA112 = z.a(androidx.compose.foundation.layout.k.f3588d, eVar, i0Var, 54);
                iHashCode = Long.hashCode(i0Var.T);
                androidx.compose.runtime.internal.k kVarM1111114 = i0Var.m();
                q qVarD111111116 = androidx.compose.ui.j.d(i0Var, qVarD111111115);
                androidx.compose.ui.node.g.N0.getClass();
                boolean z1111111 = z5;
                function2 = androidx.compose.ui.node.f.b;
                i0Var.n0();
                boolean z2111 = z4;
                if (i0Var.S) {
                    i0Var.l(function2);
                } else {
                    i0Var.w0();
                }
                Function2 function111111111113 = androidx.compose.ui.node.f.f7797g;
                androidx.compose.runtime.j.r(i0Var, a0VarA112, function111111111113);
                function3 = androidx.compose.ui.node.f.f7796f;
                androidx.compose.runtime.j.r(i0Var, kVarM1111114, function3);
                function4 = androidx.compose.ui.node.f.f7800j;
                if (i0Var.S) {
                    function5 = function3;
                    if (!Intrinsics.e(i0Var.U(), Integer.valueOf(iHashCode))) {
                    }
                    Function2 function111111111114 = androidx.compose.ui.node.f.f7794d;
                    androidx.compose.runtime.j.r(i0Var, qVarD111111116, function111111111114);
                    n1.a(i0Var, n2.c(n2.e(nVar, 1.0f), 1.0f - f111110));
                    i0Var.j0(901425148);
                    if (z6) {
                        i0Var.j0(5004770);
                        if (i17 == 131072) {
                            z17 = true;
                        } else {
                            z17 = false;
                        }
                        objU9 = i0Var.U();
                        if (z17) {
                            objU9 = new in.swiggy.android.composer.feature.voiceSearch.ui.f(7, function1);
                            i0Var.t0(objU9);
                        } else {
                            objU9 = new in.swiggy.android.composer.feature.voiceSearch.ui.f(7, function1);
                            i0Var.t0(objU9);
                        }
                        Function0 function111111111115 = (Function0) objU9;
                        i0Var.s(false);
                        b1 b1Var11113 = new b1(eVar);
                        i0Var.j0(5004770);
                        zI2 = i0Var.i(bVar);
                        objU10 = i0Var.U();
                        if (zI2) {
                            objU10 = new in.swiggy.android.compose.search.result.overlays.g(bVar, 5);
                            i0Var.t0(objU10);
                        } else {
                            objU10 = new in.swiggy.android.compose.search.result.overlays.g(bVar, 5);
                            i0Var.t0(objU10);
                        }
                        i0Var.s(false);
                        f0.h(function111111111115, p.d(n2.o(androidx.compose.foundation.layout.k.o(n1.f(b1Var11113, (Function1) objU10), in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, kotlin.jvm.internal.m.j(i0Var, in.swiggy.android.dls.h.spacing_medium), 7), 44.0f), androidx.compose.ui.graphics.a0.f7014j, androidx.compose.foundation.shape.g.f4514a), false, b.f43994a, i0Var, 24576, 12);
                    }
                    i0Var.s(false);
                    i0Var.j0(5004770);
                    zI = i0Var.i(bVar);
                    objU7 = i0Var.U();
                    if (zI) {
                        objU7 = new in.swiggy.android.compose.search.result.overlays.g(bVar, 6);
                        i0Var.t0(objU7);
                    } else {
                        objU7 = new in.swiggy.android.compose.search.result.overlays.g(bVar, 6);
                        i0Var.t0(objU7);
                    }
                    i0Var.s(false);
                    q qVarThen11113 = n1.f(nVar, (Function1) objU7).then(qVarE);
                    i0Var.j0(1849434622);
                    objU8 = i0Var.U();
                    if (objU8 == w0Var) {
                        objU8 = new in.swiggy.android.discovery.utils.cache.c(21);
                        i0Var.t0(objU8);
                    }
                    i0Var.s(false);
                    q qVarK11113 = androidx.compose.foundation.layout.z2.k(androidx.compose.foundation.layout.k.o(p.d(androidx.compose.ui.draw.n.a(p.i(qVarThen11113, lVar114, null, false, null, null, (Function0) objU8, 28), androidx.compose.foundation.shape.g.d(24.0f, 24.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 12)), androidx.compose.ui.graphics.a0.f7009e, u0Var112), in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, f111111, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 13));
                    z0 z0VarD11113 = r.d(androidx.compose.ui.b.f6879a, false);
                    iHashCode2 = Long.hashCode(i0Var.T);
                    androidx.compose.runtime.internal.k kVarM1111115 = i0Var.m();
                    q qVarD111111117 = androidx.compose.ui.j.d(i0Var, qVarK11113);
                    i0Var.n0();
                    if (i0Var.S) {
                        i0Var.l(function2);
                    } else {
                        i0Var.w0();
                    }
                    androidx.compose.runtime.j.r(i0Var, z0VarD11113, function111111111113);
                    androidx.compose.runtime.j.r(i0Var, kVarM1111115, function5);
                    if (i0Var.S) {
                        w.A(iHashCode2, i0Var, iHashCode2, function4);
                    } else {
                        w.A(iHashCode2, i0Var, iHashCode2, function4);
                    }
                    androidx.compose.runtime.j.r(i0Var, qVarD111111117, function111111111114);
                    androidx.compose.runtime.internal.f fVar11116 = fVar;
                    fVar11116.invoke(androidx.compose.foundation.layout.w.f3660a, Boolean.valueOf(z1111110), i0Var, Integer.valueOf(6 | ((i12 >> 18) & 896)));
                    z14 = true;
                    i0Var.s(true);
                    i0Var.s(true);
                    function6 = function1;
                    qVar2 = nVar;
                    f6 = f111110;
                    f7 = f111111;
                    j3 = j115;
                    z15 = z1111111;
                    z16 = z2111;
                    fVar2 = fVar11116;
                } else {
                    function5 = function3;
                }
                w.A(iHashCode, i0Var, iHashCode, function4);
                Function2 function111111111116 = androidx.compose.ui.node.f.f7794d;
                androidx.compose.runtime.j.r(i0Var, qVarD111111116, function111111111116);
                n1.a(i0Var, n2.c(n2.e(nVar, 1.0f), 1.0f - f111110));
                i0Var.j0(901425148);
                if (z6) {
                    i0Var.j0(5004770);
                    if (i17 == 131072) {
                        z17 = true;
                    } else {
                        z17 = false;
                    }
                    objU9 = i0Var.U();
                    if (z17) {
                        objU9 = new in.swiggy.android.composer.feature.voiceSearch.ui.f(7, function1);
                        i0Var.t0(objU9);
                    } else {
                        objU9 = new in.swiggy.android.composer.feature.voiceSearch.ui.f(7, function1);
                        i0Var.t0(objU9);
                    }
                    Function0 function111111111117 = (Function0) objU9;
                    i0Var.s(false);
                    b1 b1Var11114 = new b1(eVar);
                    i0Var.j0(5004770);
                    zI2 = i0Var.i(bVar);
                    objU10 = i0Var.U();
                    if (zI2) {
                        objU10 = new in.swiggy.android.compose.search.result.overlays.g(bVar, 5);
                        i0Var.t0(objU10);
                    } else {
                        objU10 = new in.swiggy.android.compose.search.result.overlays.g(bVar, 5);
                        i0Var.t0(objU10);
                    }
                    i0Var.s(false);
                    f0.h(function111111111117, p.d(n2.o(androidx.compose.foundation.layout.k.o(n1.f(b1Var11114, (Function1) objU10), in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, kotlin.jvm.internal.m.j(i0Var, in.swiggy.android.dls.h.spacing_medium), 7), 44.0f), androidx.compose.ui.graphics.a0.f7014j, androidx.compose.foundation.shape.g.f4514a), false, b.f43994a, i0Var, 24576, 12);
                }
                i0Var.s(false);
                i0Var.j0(5004770);
                zI = i0Var.i(bVar);
                objU7 = i0Var.U();
                if (zI) {
                    objU7 = new in.swiggy.android.compose.search.result.overlays.g(bVar, 6);
                    i0Var.t0(objU7);
                } else {
                    objU7 = new in.swiggy.android.compose.search.result.overlays.g(bVar, 6);
                    i0Var.t0(objU7);
                }
                i0Var.s(false);
                q qVarThen11114 = n1.f(nVar, (Function1) objU7).then(qVarE);
                i0Var.j0(1849434622);
                objU8 = i0Var.U();
                if (objU8 == w0Var) {
                    objU8 = new in.swiggy.android.discovery.utils.cache.c(21);
                    i0Var.t0(objU8);
                }
                i0Var.s(false);
                q qVarK11114 = androidx.compose.foundation.layout.z2.k(androidx.compose.foundation.layout.k.o(p.d(androidx.compose.ui.draw.n.a(p.i(qVarThen11114, lVar114, null, false, null, null, (Function0) objU8, 28), androidx.compose.foundation.shape.g.d(24.0f, 24.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 12)), androidx.compose.ui.graphics.a0.f7009e, u0Var112), in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, f111111, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 13));
                z0 z0VarD11114 = r.d(androidx.compose.ui.b.f6879a, false);
                iHashCode2 = Long.hashCode(i0Var.T);
                androidx.compose.runtime.internal.k kVarM1111116 = i0Var.m();
                q qVarD111111118 = androidx.compose.ui.j.d(i0Var, qVarK11114);
                i0Var.n0();
                if (i0Var.S) {
                    i0Var.l(function2);
                } else {
                    i0Var.w0();
                }
                androidx.compose.runtime.j.r(i0Var, z0VarD11114, function111111111113);
                androidx.compose.runtime.j.r(i0Var, kVarM1111116, function5);
                if (i0Var.S) {
                    w.A(iHashCode2, i0Var, iHashCode2, function4);
                } else {
                    w.A(iHashCode2, i0Var, iHashCode2, function4);
                }
                androidx.compose.runtime.j.r(i0Var, qVarD111111118, function111111111116);
                androidx.compose.runtime.internal.f fVar11117 = fVar;
                fVar11117.invoke(androidx.compose.foundation.layout.w.f3660a, Boolean.valueOf(z1111110), i0Var, Integer.valueOf(6 | ((i12 >> 18) & 896)));
                z14 = true;
                i0Var.s(true);
                i0Var.s(true);
                function6 = function1;
                qVar2 = nVar;
                f6 = f111110;
                f7 = f111111;
                j3 = j115;
                z15 = z1111111;
                z16 = z2111;
                fVar2 = fVar11117;
            } else {
                if (i20 != 0) {
                    f4 = 0.8f;
                }
                if (i4 != 0) {
                    jC = androidx.compose.ui.graphics.i0.c(3003121664L);
                }
                if (i6 != 0) {
                    f5 = 24.0f;
                }
                if (i8 != 0) {
                    z4 = true;
                }
                if (i10 != 0) {
                    function1 = null;
                }
                if (i14 != 0) {
                    z5 = false;
                } else {
                    z5 = z3;
                }
                i0Var.j0(1849434622);
                objU = i0Var.U();
                w0Var = androidx.compose.runtime.l.f6605a;
                if (objU == w0Var) {
                    objU = androidx.camera.camera2.internal.l.e(i0Var);
                }
                androidx.compose.foundation.interaction.l lVar115 = (androidx.compose.foundation.interaction.l) objU;
                i0Var.s(false);
                if (function1 != null) {
                    z6 = true;
                } else {
                    z6 = false;
                }
                z2 z2Var113 = AndroidCompositionLocals_androidKt.b;
                applicationContext = ((Context) i0Var.k(z2Var113)).getApplicationContext();
                if (applicationContext instanceof l) {
                    lVar = (l) applicationContext;
                } else {
                    lVar = null;
                }
                if (lVar != null) {
                    aVar = ((CommonAppApplication) lVar).v;
                    if (aVar == null) {
                        Intrinsics.l("remoteConfig");
                        throw null;
                    }
                    zA = ((in.swiggy.android.config.c) ((in.swiggy.android.commoninterfaces.e) aVar.get())).a("enable_dls_halfcard_compose", false);
                } else {
                    zA = false;
                }
                applicationContext2 = ((Context) i0Var.k(z2Var113)).getApplicationContext();
                if (applicationContext2 instanceof l) {
                    lVar2 = (l) applicationContext2;
                } else {
                    lVar2 = null;
                }
                if (lVar2 != null) {
                    z7 = true;
                } else {
                    z7 = false;
                }
                if (zA) {
                    z8 = false;
                } else {
                    z8 = false;
                }
                float fJ113 = kotlin.jvm.internal.m.j(i0Var, in.swiggy.android.dls.h.half_card_max_width);
                androidx.compose.ui.unit.d dVar113 = (androidx.compose.ui.unit.d) i0Var.k(i1.f8066h);
                float f111112 = f4;
                v1Var = (v1) ((v2) i0Var.k(i1.u));
                float f111113 = f5;
                if (v1Var.b == null) {
                    function7 = v1Var.f8150a;
                    if (function7 != null) {
                        k1Var = k1.f8076c;
                    } else {
                        k1Var = k1.f8076c;
                    }
                    v1Var.b = t.p(k1Var);
                    v1Var.f8150a = null;
                }
                h1 h1Var113 = v1Var.b;
                h1Var113.getClass();
                i16 = (int) (((k1) ((w2) h1Var113).getValue()).f8077a >> 32);
                iS = dVar113.S(fJ113);
                i0Var.j0(-1224400529);
                boolean zE113 = i0Var.e(i16) | i0Var.e(iS);
                if ((i12 & 29360128) == 8388608) {
                    z9 = true;
                } else {
                    z9 = false;
                }
                zH = zE113 | z9 | i0Var.h(z7);
                objU2 = i0Var.U();
                if (zH) {
                    if (i16 <= 0) {
                        iS = 0;
                    } else if (z5) {
                        iS = kotlin.math.c.b(i16 * 0.6f);
                    } else if (z7) {
                        iS = i16;
                    } else {
                        iS = i16;
                    }
                    objU2 = Integer.valueOf(iS);
                    i0Var.t0(objU2);
                } else {
                    if (i16 <= 0) {
                        iS = 0;
                    } else if (z5) {
                        iS = kotlin.math.c.b(i16 * 0.6f);
                    } else if (z7) {
                        iS = i16;
                    } else {
                        iS = i16;
                    }
                    objU2 = Integer.valueOf(iS);
                    i0Var.t0(objU2);
                }
                iIntValue = ((Number) objU2).intValue();
                i0Var.s(false);
                nVar = n.b;
                if (1 <= iIntValue) {
                    qVarE = n2.e(nVar, 1.0f);
                } else {
                    qVarE = n2.e(nVar, 1.0f);
                }
                i0Var.j0(1956905490);
                fN0 = dVar113.n0(((Resources) i0Var.k(AndroidCompositionLocals_androidKt.f7933c)).getDisplayMetrics().heightPixels);
                i0Var.s(false);
                i0Var.j0(1849434622);
                objU3 = i0Var.U();
                if (objU3 == w0Var) {
                    objU3 = androidx.compose.animation.core.c.a(fN0);
                    i0Var.t0(objU3);
                }
                bVar = (androidx.compose.animation.core.b) objU3;
                i0Var.s(false);
                Unit unit113 = Unit.f87273a;
                i0Var.j0(-1633490746);
                zH2 = i0Var.h(z8) | i0Var.i(bVar);
                objU4 = i0Var.U();
                if (zH2) {
                    objU4 = new DlsHalfCard$DlsHalfCard$1$1(bVar, null, z8);
                    i0Var.t0(objU4);
                } else {
                    objU4 = new DlsHalfCard$DlsHalfCard$1$1(bVar, null, z8);
                    i0Var.t0(objU4);
                }
                i0Var.s(false);
                androidx.compose.runtime.j.g(i0Var, unit113, (Function2) objU4);
                i0Var.j0(5004770);
                i17 = i12 & 458752;
                if (i17 == 131072) {
                    z10 = true;
                } else {
                    z10 = false;
                }
                objU5 = i0Var.U();
                if (z10) {
                    objU5 = new in.swiggy.android.composer.feature.voiceSearch.ui.f(5, function1);
                    i0Var.t0(objU5);
                } else {
                    objU5 = new in.swiggy.android.composer.feature.voiceSearch.ui.f(5, function1);
                    i0Var.t0(objU5);
                }
                i0Var.s(false);
                coil3.svg.internal.a.a(false, (Function0) objU5, i0Var, 0, 1);
                k0 k0Var113 = n2.f3607c;
                i0Var.j0(-1633490746);
                if ((i12 & 3670016) == 1048576) {
                    z11 = true;
                } else {
                    z11 = false;
                }
                if (i17 == 131072) {
                    z12 = true;
                } else {
                    z12 = false;
                }
                z13 = z11 | z12;
                objU6 = i0Var.U();
                if (z13) {
                    objU6 = new in.swiggy.android.composer.feature.voiceSearch.ui.f(6, function1);
                    i0Var.t0(objU6);
                } else {
                    objU6 = new in.swiggy.android.composer.feature.voiceSearch.ui.f(6, function1);
                    i0Var.t0(objU6);
                }
                i0Var.s(false);
                q qVarI113 = p.i(k0Var113, lVar115, null, false, null, null, (Function0) objU6, 28);
                u0 u0Var113 = androidx.compose.ui.graphics.i0.b;
                q qVarD111111119 = p.d(qVarI113, jC, u0Var113);
                eVar = androidx.compose.ui.b.n;
                boolean z1111112 = z8;
                long j116 = jC;
                a0 a0VarA113 = z.a(androidx.compose.foundation.layout.k.f3588d, eVar, i0Var, 54);
                iHashCode = Long.hashCode(i0Var.T);
                androidx.compose.runtime.internal.k kVarM1111117 = i0Var.m();
                q qVarD1111111110 = androidx.compose.ui.j.d(i0Var, qVarD111111119);
                androidx.compose.ui.node.g.N0.getClass();
                boolean z1111113 = z5;
                function2 = androidx.compose.ui.node.f.b;
                i0Var.n0();
                boolean z2112 = z4;
                if (i0Var.S) {
                    i0Var.l(function2);
                } else {
                    i0Var.w0();
                }
                Function2 function111111111118 = androidx.compose.ui.node.f.f7797g;
                androidx.compose.runtime.j.r(i0Var, a0VarA113, function111111111118);
                function3 = androidx.compose.ui.node.f.f7796f;
                androidx.compose.runtime.j.r(i0Var, kVarM1111117, function3);
                function4 = androidx.compose.ui.node.f.f7800j;
                if (i0Var.S) {
                    function5 = function3;
                    if (!Intrinsics.e(i0Var.U(), Integer.valueOf(iHashCode))) {
                    }
                    Function2 function111111111119 = androidx.compose.ui.node.f.f7794d;
                    androidx.compose.runtime.j.r(i0Var, qVarD1111111110, function111111111119);
                    n1.a(i0Var, n2.c(n2.e(nVar, 1.0f), 1.0f - f111112));
                    i0Var.j0(901425148);
                    if (z6) {
                        i0Var.j0(5004770);
                        if (i17 == 131072) {
                            z17 = true;
                        } else {
                            z17 = false;
                        }
                        objU9 = i0Var.U();
                        if (z17) {
                            objU9 = new in.swiggy.android.composer.feature.voiceSearch.ui.f(7, function1);
                            i0Var.t0(objU9);
                        } else {
                            objU9 = new in.swiggy.android.composer.feature.voiceSearch.ui.f(7, function1);
                            i0Var.t0(objU9);
                        }
                        Function0 function1111111111110 = (Function0) objU9;
                        i0Var.s(false);
                        b1 b1Var11115 = new b1(eVar);
                        i0Var.j0(5004770);
                        zI2 = i0Var.i(bVar);
                        objU10 = i0Var.U();
                        if (zI2) {
                            objU10 = new in.swiggy.android.compose.search.result.overlays.g(bVar, 5);
                            i0Var.t0(objU10);
                        } else {
                            objU10 = new in.swiggy.android.compose.search.result.overlays.g(bVar, 5);
                            i0Var.t0(objU10);
                        }
                        i0Var.s(false);
                        f0.h(function1111111111110, p.d(n2.o(androidx.compose.foundation.layout.k.o(n1.f(b1Var11115, (Function1) objU10), in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, kotlin.jvm.internal.m.j(i0Var, in.swiggy.android.dls.h.spacing_medium), 7), 44.0f), androidx.compose.ui.graphics.a0.f7014j, androidx.compose.foundation.shape.g.f4514a), false, b.f43994a, i0Var, 24576, 12);
                    }
                    i0Var.s(false);
                    i0Var.j0(5004770);
                    zI = i0Var.i(bVar);
                    objU7 = i0Var.U();
                    if (zI) {
                        objU7 = new in.swiggy.android.compose.search.result.overlays.g(bVar, 6);
                        i0Var.t0(objU7);
                    } else {
                        objU7 = new in.swiggy.android.compose.search.result.overlays.g(bVar, 6);
                        i0Var.t0(objU7);
                    }
                    i0Var.s(false);
                    q qVarThen11115 = n1.f(nVar, (Function1) objU7).then(qVarE);
                    i0Var.j0(1849434622);
                    objU8 = i0Var.U();
                    if (objU8 == w0Var) {
                        objU8 = new in.swiggy.android.discovery.utils.cache.c(21);
                        i0Var.t0(objU8);
                    }
                    i0Var.s(false);
                    q qVarK11115 = androidx.compose.foundation.layout.z2.k(androidx.compose.foundation.layout.k.o(p.d(androidx.compose.ui.draw.n.a(p.i(qVarThen11115, lVar115, null, false, null, null, (Function0) objU8, 28), androidx.compose.foundation.shape.g.d(24.0f, 24.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 12)), androidx.compose.ui.graphics.a0.f7009e, u0Var113), in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, f111113, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 13));
                    z0 z0VarD11115 = r.d(androidx.compose.ui.b.f6879a, false);
                    iHashCode2 = Long.hashCode(i0Var.T);
                    androidx.compose.runtime.internal.k kVarM1111118 = i0Var.m();
                    q qVarD1111111111 = androidx.compose.ui.j.d(i0Var, qVarK11115);
                    i0Var.n0();
                    if (i0Var.S) {
                        i0Var.l(function2);
                    } else {
                        i0Var.w0();
                    }
                    androidx.compose.runtime.j.r(i0Var, z0VarD11115, function111111111118);
                    androidx.compose.runtime.j.r(i0Var, kVarM1111118, function5);
                    if (i0Var.S) {
                        w.A(iHashCode2, i0Var, iHashCode2, function4);
                    } else {
                        w.A(iHashCode2, i0Var, iHashCode2, function4);
                    }
                    androidx.compose.runtime.j.r(i0Var, qVarD1111111111, function111111111119);
                    androidx.compose.runtime.internal.f fVar11118 = fVar;
                    fVar11118.invoke(androidx.compose.foundation.layout.w.f3660a, Boolean.valueOf(z1111112), i0Var, Integer.valueOf(6 | ((i12 >> 18) & 896)));
                    z14 = true;
                    i0Var.s(true);
                    i0Var.s(true);
                    function6 = function1;
                    qVar2 = nVar;
                    f6 = f111112;
                    f7 = f111113;
                    j3 = j116;
                    z15 = z1111113;
                    z16 = z2112;
                    fVar2 = fVar11118;
                } else {
                    function5 = function3;
                }
                w.A(iHashCode, i0Var, iHashCode, function4);
                Function2 function1111111111111 = androidx.compose.ui.node.f.f7794d;
                androidx.compose.runtime.j.r(i0Var, qVarD1111111110, function1111111111111);
                n1.a(i0Var, n2.c(n2.e(nVar, 1.0f), 1.0f - f111112));
                i0Var.j0(901425148);
                if (z6) {
                    i0Var.j0(5004770);
                    if (i17 == 131072) {
                        z17 = true;
                    } else {
                        z17 = false;
                    }
                    objU9 = i0Var.U();
                    if (z17) {
                        objU9 = new in.swiggy.android.composer.feature.voiceSearch.ui.f(7, function1);
                        i0Var.t0(objU9);
                    } else {
                        objU9 = new in.swiggy.android.composer.feature.voiceSearch.ui.f(7, function1);
                        i0Var.t0(objU9);
                    }
                    Function0 function1111111111112 = (Function0) objU9;
                    i0Var.s(false);
                    b1 b1Var11116 = new b1(eVar);
                    i0Var.j0(5004770);
                    zI2 = i0Var.i(bVar);
                    objU10 = i0Var.U();
                    if (zI2) {
                        objU10 = new in.swiggy.android.compose.search.result.overlays.g(bVar, 5);
                        i0Var.t0(objU10);
                    } else {
                        objU10 = new in.swiggy.android.compose.search.result.overlays.g(bVar, 5);
                        i0Var.t0(objU10);
                    }
                    i0Var.s(false);
                    f0.h(function1111111111112, p.d(n2.o(androidx.compose.foundation.layout.k.o(n1.f(b1Var11116, (Function1) objU10), in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, kotlin.jvm.internal.m.j(i0Var, in.swiggy.android.dls.h.spacing_medium), 7), 44.0f), androidx.compose.ui.graphics.a0.f7014j, androidx.compose.foundation.shape.g.f4514a), false, b.f43994a, i0Var, 24576, 12);
                }
                i0Var.s(false);
                i0Var.j0(5004770);
                zI = i0Var.i(bVar);
                objU7 = i0Var.U();
                if (zI) {
                    objU7 = new in.swiggy.android.compose.search.result.overlays.g(bVar, 6);
                    i0Var.t0(objU7);
                } else {
                    objU7 = new in.swiggy.android.compose.search.result.overlays.g(bVar, 6);
                    i0Var.t0(objU7);
                }
                i0Var.s(false);
                q qVarThen11116 = n1.f(nVar, (Function1) objU7).then(qVarE);
                i0Var.j0(1849434622);
                objU8 = i0Var.U();
                if (objU8 == w0Var) {
                    objU8 = new in.swiggy.android.discovery.utils.cache.c(21);
                    i0Var.t0(objU8);
                }
                i0Var.s(false);
                q qVarK11116 = androidx.compose.foundation.layout.z2.k(androidx.compose.foundation.layout.k.o(p.d(androidx.compose.ui.draw.n.a(p.i(qVarThen11116, lVar115, null, false, null, null, (Function0) objU8, 28), androidx.compose.foundation.shape.g.d(24.0f, 24.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 12)), androidx.compose.ui.graphics.a0.f7009e, u0Var113), in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, f111113, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 13));
                z0 z0VarD11116 = r.d(androidx.compose.ui.b.f6879a, false);
                iHashCode2 = Long.hashCode(i0Var.T);
                androidx.compose.runtime.internal.k kVarM1111119 = i0Var.m();
                q qVarD1111111112 = androidx.compose.ui.j.d(i0Var, qVarK11116);
                i0Var.n0();
                if (i0Var.S) {
                    i0Var.l(function2);
                } else {
                    i0Var.w0();
                }
                androidx.compose.runtime.j.r(i0Var, z0VarD11116, function111111111118);
                androidx.compose.runtime.j.r(i0Var, kVarM1111119, function5);
                if (i0Var.S) {
                    w.A(iHashCode2, i0Var, iHashCode2, function4);
                } else {
                    w.A(iHashCode2, i0Var, iHashCode2, function4);
                }
                androidx.compose.runtime.j.r(i0Var, qVarD1111111112, function1111111111111);
                androidx.compose.runtime.internal.f fVar11119 = fVar;
                fVar11119.invoke(androidx.compose.foundation.layout.w.f3660a, Boolean.valueOf(z1111112), i0Var, Integer.valueOf(6 | ((i12 >> 18) & 896)));
                z14 = true;
                i0Var.s(true);
                i0Var.s(true);
                function6 = function1;
                qVar2 = nVar;
                f6 = f111112;
                f7 = f111113;
                j3 = j116;
                z15 = z1111113;
                z16 = z2112;
                fVar2 = fVar11119;
            }
            y1VarW = i0Var.w();
            if (y1VarW != null) {
                y1VarW.f6839d = new Function2() { // from class: in.swiggy.android.dls.bottomhalfcards.g
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        ((Integer) obj2).getClass();
                        h.a(qVar2, f6, j3, f7, z16, function6, z14, z15, fVar2, (m) obj, androidx.compose.runtime.j.t(i2 | 1), i3);
                        return Unit.f87273a;
                    }
                };
            }
        }
        i19 |= 384;
        jC = j2;
        i6 = i3 & 8;
        if (i6 != 0) {
            if ((i2 & 3072) == 0) {
                f5 = f3;
                if (i0Var.d(f5)) {
                    i7 = Barcode.FORMAT_PDF417;
                } else {
                    i7 = 1024;
                }
                i19 |= i7;
            }
            i8 = i3 & 16;
            if (i8 != 0) {
                if ((i2 & 24576) == 0) {
                    z4 = z;
                    if (i0Var.h(z4)) {
                        i9 = 16384;
                    } else {
                        i9 = 8192;
                    }
                    i19 |= i9;
                }
                i10 = i3 & 32;
                if (i10 != 0) {
                    i19 |= 196608;
                    function1 = function0;
                } else {
                    function1 = function0;
                    if ((i2 & 196608) == 0) {
                        if (i0Var.i(function1)) {
                            i11 = 131072;
                        } else {
                            i11 = Streams.DEFAULT_BUFFER_SIZE;
                        }
                        i19 |= i11;
                    }
                }
                i12 = i19 | 1572864;
                i13 = i19;
                i14 = i3 & 128;
                if (i14 != 0) {
                    i12 = i13 | 14155776;
                } else if ((i2 & 12582912) == 0) {
                    if (i0Var.h(z3)) {
                        i15 = 8388608;
                    } else {
                        i15 = 4194304;
                    }
                    i12 |= i15;
                }
                if ((i2 & 100663296) == 0) {
                    if (i0Var.i(fVar3)) {
                        i18 = 67108864;
                    } else {
                        i18 = 33554432;
                    }
                    i12 |= i18;
                }
                if ((i12 & 38347923) == 38347922) {
                    if (i20 != 0) {
                        f4 = 0.8f;
                    }
                    if (i4 != 0) {
                        jC = androidx.compose.ui.graphics.i0.c(3003121664L);
                    }
                    if (i6 != 0) {
                        f5 = 24.0f;
                    }
                    if (i8 != 0) {
                        z4 = true;
                    }
                    if (i10 != 0) {
                        function1 = null;
                    }
                    if (i14 != 0) {
                        z5 = false;
                    } else {
                        z5 = z3;
                    }
                    i0Var.j0(1849434622);
                    objU = i0Var.U();
                    w0Var = androidx.compose.runtime.l.f6605a;
                    if (objU == w0Var) {
                        objU = androidx.camera.camera2.internal.l.e(i0Var);
                    }
                    androidx.compose.foundation.interaction.l lVar116 = (androidx.compose.foundation.interaction.l) objU;
                    i0Var.s(false);
                    if (function1 != null) {
                        z6 = true;
                    } else {
                        z6 = false;
                    }
                    z2 z2Var114 = AndroidCompositionLocals_androidKt.b;
                    applicationContext = ((Context) i0Var.k(z2Var114)).getApplicationContext();
                    if (applicationContext instanceof l) {
                        lVar = (l) applicationContext;
                    } else {
                        lVar = null;
                    }
                    if (lVar != null) {
                        aVar = ((CommonAppApplication) lVar).v;
                        if (aVar == null) {
                            Intrinsics.l("remoteConfig");
                            throw null;
                        }
                        zA = ((in.swiggy.android.config.c) ((in.swiggy.android.commoninterfaces.e) aVar.get())).a("enable_dls_halfcard_compose", false);
                    } else {
                        zA = false;
                    }
                    applicationContext2 = ((Context) i0Var.k(z2Var114)).getApplicationContext();
                    if (applicationContext2 instanceof l) {
                        lVar2 = (l) applicationContext2;
                    } else {
                        lVar2 = null;
                    }
                    if (lVar2 != null) {
                        z7 = true;
                    } else {
                        z7 = false;
                    }
                    if (zA) {
                        z8 = false;
                    } else {
                        z8 = false;
                    }
                    float fJ114 = kotlin.jvm.internal.m.j(i0Var, in.swiggy.android.dls.h.half_card_max_width);
                    androidx.compose.ui.unit.d dVar114 = (androidx.compose.ui.unit.d) i0Var.k(i1.f8066h);
                    float f111114 = f4;
                    v1Var = (v1) ((v2) i0Var.k(i1.u));
                    float f111115 = f5;
                    if (v1Var.b == null) {
                        function7 = v1Var.f8150a;
                        if (function7 != null) {
                            k1Var = k1.f8076c;
                        } else {
                            k1Var = k1.f8076c;
                        }
                        v1Var.b = t.p(k1Var);
                        v1Var.f8150a = null;
                    }
                    h1 h1Var114 = v1Var.b;
                    h1Var114.getClass();
                    i16 = (int) (((k1) ((w2) h1Var114).getValue()).f8077a >> 32);
                    iS = dVar114.S(fJ114);
                    i0Var.j0(-1224400529);
                    boolean zE114 = i0Var.e(i16) | i0Var.e(iS);
                    if ((i12 & 29360128) == 8388608) {
                        z9 = true;
                    } else {
                        z9 = false;
                    }
                    zH = zE114 | z9 | i0Var.h(z7);
                    objU2 = i0Var.U();
                    if (zH) {
                        if (i16 <= 0) {
                            iS = 0;
                        } else if (z5) {
                            iS = kotlin.math.c.b(i16 * 0.6f);
                        } else if (z7) {
                            iS = i16;
                        } else {
                            iS = i16;
                        }
                        objU2 = Integer.valueOf(iS);
                        i0Var.t0(objU2);
                    } else {
                        if (i16 <= 0) {
                            iS = 0;
                        } else if (z5) {
                            iS = kotlin.math.c.b(i16 * 0.6f);
                        } else if (z7) {
                            iS = i16;
                        } else {
                            iS = i16;
                        }
                        objU2 = Integer.valueOf(iS);
                        i0Var.t0(objU2);
                    }
                    iIntValue = ((Number) objU2).intValue();
                    i0Var.s(false);
                    nVar = n.b;
                    if (1 <= iIntValue) {
                        qVarE = n2.e(nVar, 1.0f);
                    } else {
                        qVarE = n2.e(nVar, 1.0f);
                    }
                    i0Var.j0(1956905490);
                    fN0 = dVar114.n0(((Resources) i0Var.k(AndroidCompositionLocals_androidKt.f7933c)).getDisplayMetrics().heightPixels);
                    i0Var.s(false);
                    i0Var.j0(1849434622);
                    objU3 = i0Var.U();
                    if (objU3 == w0Var) {
                        objU3 = androidx.compose.animation.core.c.a(fN0);
                        i0Var.t0(objU3);
                    }
                    bVar = (androidx.compose.animation.core.b) objU3;
                    i0Var.s(false);
                    Unit unit114 = Unit.f87273a;
                    i0Var.j0(-1633490746);
                    zH2 = i0Var.h(z8) | i0Var.i(bVar);
                    objU4 = i0Var.U();
                    if (zH2) {
                        objU4 = new DlsHalfCard$DlsHalfCard$1$1(bVar, null, z8);
                        i0Var.t0(objU4);
                    } else {
                        objU4 = new DlsHalfCard$DlsHalfCard$1$1(bVar, null, z8);
                        i0Var.t0(objU4);
                    }
                    i0Var.s(false);
                    androidx.compose.runtime.j.g(i0Var, unit114, (Function2) objU4);
                    i0Var.j0(5004770);
                    i17 = i12 & 458752;
                    if (i17 == 131072) {
                        z10 = true;
                    } else {
                        z10 = false;
                    }
                    objU5 = i0Var.U();
                    if (z10) {
                        objU5 = new in.swiggy.android.composer.feature.voiceSearch.ui.f(5, function1);
                        i0Var.t0(objU5);
                    } else {
                        objU5 = new in.swiggy.android.composer.feature.voiceSearch.ui.f(5, function1);
                        i0Var.t0(objU5);
                    }
                    i0Var.s(false);
                    coil3.svg.internal.a.a(false, (Function0) objU5, i0Var, 0, 1);
                    k0 k0Var114 = n2.f3607c;
                    i0Var.j0(-1633490746);
                    if ((i12 & 3670016) == 1048576) {
                        z11 = true;
                    } else {
                        z11 = false;
                    }
                    if (i17 == 131072) {
                        z12 = true;
                    } else {
                        z12 = false;
                    }
                    z13 = z11 | z12;
                    objU6 = i0Var.U();
                    if (z13) {
                        objU6 = new in.swiggy.android.composer.feature.voiceSearch.ui.f(6, function1);
                        i0Var.t0(objU6);
                    } else {
                        objU6 = new in.swiggy.android.composer.feature.voiceSearch.ui.f(6, function1);
                        i0Var.t0(objU6);
                    }
                    i0Var.s(false);
                    q qVarI114 = p.i(k0Var114, lVar116, null, false, null, null, (Function0) objU6, 28);
                    u0 u0Var114 = androidx.compose.ui.graphics.i0.b;
                    q qVarD1111111113 = p.d(qVarI114, jC, u0Var114);
                    eVar = androidx.compose.ui.b.n;
                    boolean z1111114 = z8;
                    long j117 = jC;
                    a0 a0VarA114 = z.a(androidx.compose.foundation.layout.k.f3588d, eVar, i0Var, 54);
                    iHashCode = Long.hashCode(i0Var.T);
                    androidx.compose.runtime.internal.k kVarM11111110 = i0Var.m();
                    q qVarD1111111114 = androidx.compose.ui.j.d(i0Var, qVarD1111111113);
                    androidx.compose.ui.node.g.N0.getClass();
                    boolean z1111115 = z5;
                    function2 = androidx.compose.ui.node.f.b;
                    i0Var.n0();
                    boolean z2113 = z4;
                    if (i0Var.S) {
                        i0Var.l(function2);
                    } else {
                        i0Var.w0();
                    }
                    Function2 function1111111111113 = androidx.compose.ui.node.f.f7797g;
                    androidx.compose.runtime.j.r(i0Var, a0VarA114, function1111111111113);
                    function3 = androidx.compose.ui.node.f.f7796f;
                    androidx.compose.runtime.j.r(i0Var, kVarM11111110, function3);
                    function4 = androidx.compose.ui.node.f.f7800j;
                    if (i0Var.S) {
                        function5 = function3;
                        if (!Intrinsics.e(i0Var.U(), Integer.valueOf(iHashCode))) {
                        }
                        Function2 function1111111111114 = androidx.compose.ui.node.f.f7794d;
                        androidx.compose.runtime.j.r(i0Var, qVarD1111111114, function1111111111114);
                        n1.a(i0Var, n2.c(n2.e(nVar, 1.0f), 1.0f - f111114));
                        i0Var.j0(901425148);
                        if (z6) {
                            i0Var.j0(5004770);
                            if (i17 == 131072) {
                                z17 = true;
                            } else {
                                z17 = false;
                            }
                            objU9 = i0Var.U();
                            if (z17) {
                                objU9 = new in.swiggy.android.composer.feature.voiceSearch.ui.f(7, function1);
                                i0Var.t0(objU9);
                            } else {
                                objU9 = new in.swiggy.android.composer.feature.voiceSearch.ui.f(7, function1);
                                i0Var.t0(objU9);
                            }
                            Function0 function1111111111115 = (Function0) objU9;
                            i0Var.s(false);
                            b1 b1Var11117 = new b1(eVar);
                            i0Var.j0(5004770);
                            zI2 = i0Var.i(bVar);
                            objU10 = i0Var.U();
                            if (zI2) {
                                objU10 = new in.swiggy.android.compose.search.result.overlays.g(bVar, 5);
                                i0Var.t0(objU10);
                            } else {
                                objU10 = new in.swiggy.android.compose.search.result.overlays.g(bVar, 5);
                                i0Var.t0(objU10);
                            }
                            i0Var.s(false);
                            f0.h(function1111111111115, p.d(n2.o(androidx.compose.foundation.layout.k.o(n1.f(b1Var11117, (Function1) objU10), in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, kotlin.jvm.internal.m.j(i0Var, in.swiggy.android.dls.h.spacing_medium), 7), 44.0f), androidx.compose.ui.graphics.a0.f7014j, androidx.compose.foundation.shape.g.f4514a), false, b.f43994a, i0Var, 24576, 12);
                        }
                        i0Var.s(false);
                        i0Var.j0(5004770);
                        zI = i0Var.i(bVar);
                        objU7 = i0Var.U();
                        if (zI) {
                            objU7 = new in.swiggy.android.compose.search.result.overlays.g(bVar, 6);
                            i0Var.t0(objU7);
                        } else {
                            objU7 = new in.swiggy.android.compose.search.result.overlays.g(bVar, 6);
                            i0Var.t0(objU7);
                        }
                        i0Var.s(false);
                        q qVarThen11117 = n1.f(nVar, (Function1) objU7).then(qVarE);
                        i0Var.j0(1849434622);
                        objU8 = i0Var.U();
                        if (objU8 == w0Var) {
                            objU8 = new in.swiggy.android.discovery.utils.cache.c(21);
                            i0Var.t0(objU8);
                        }
                        i0Var.s(false);
                        q qVarK11117 = androidx.compose.foundation.layout.z2.k(androidx.compose.foundation.layout.k.o(p.d(androidx.compose.ui.draw.n.a(p.i(qVarThen11117, lVar116, null, false, null, null, (Function0) objU8, 28), androidx.compose.foundation.shape.g.d(24.0f, 24.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 12)), androidx.compose.ui.graphics.a0.f7009e, u0Var114), in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, f111115, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 13));
                        z0 z0VarD11117 = r.d(androidx.compose.ui.b.f6879a, false);
                        iHashCode2 = Long.hashCode(i0Var.T);
                        androidx.compose.runtime.internal.k kVarM11111111 = i0Var.m();
                        q qVarD1111111115 = androidx.compose.ui.j.d(i0Var, qVarK11117);
                        i0Var.n0();
                        if (i0Var.S) {
                            i0Var.l(function2);
                        } else {
                            i0Var.w0();
                        }
                        androidx.compose.runtime.j.r(i0Var, z0VarD11117, function1111111111113);
                        androidx.compose.runtime.j.r(i0Var, kVarM11111111, function5);
                        if (i0Var.S) {
                            w.A(iHashCode2, i0Var, iHashCode2, function4);
                        } else {
                            w.A(iHashCode2, i0Var, iHashCode2, function4);
                        }
                        androidx.compose.runtime.j.r(i0Var, qVarD1111111115, function1111111111114);
                        androidx.compose.runtime.internal.f fVar111110 = fVar;
                        fVar111110.invoke(androidx.compose.foundation.layout.w.f3660a, Boolean.valueOf(z1111114), i0Var, Integer.valueOf(6 | ((i12 >> 18) & 896)));
                        z14 = true;
                        i0Var.s(true);
                        i0Var.s(true);
                        function6 = function1;
                        qVar2 = nVar;
                        f6 = f111114;
                        f7 = f111115;
                        j3 = j117;
                        z15 = z1111115;
                        z16 = z2113;
                        fVar2 = fVar111110;
                    } else {
                        function5 = function3;
                    }
                    w.A(iHashCode, i0Var, iHashCode, function4);
                    Function2 function1111111111116 = androidx.compose.ui.node.f.f7794d;
                    androidx.compose.runtime.j.r(i0Var, qVarD1111111114, function1111111111116);
                    n1.a(i0Var, n2.c(n2.e(nVar, 1.0f), 1.0f - f111114));
                    i0Var.j0(901425148);
                    if (z6) {
                        i0Var.j0(5004770);
                        if (i17 == 131072) {
                            z17 = true;
                        } else {
                            z17 = false;
                        }
                        objU9 = i0Var.U();
                        if (z17) {
                            objU9 = new in.swiggy.android.composer.feature.voiceSearch.ui.f(7, function1);
                            i0Var.t0(objU9);
                        } else {
                            objU9 = new in.swiggy.android.composer.feature.voiceSearch.ui.f(7, function1);
                            i0Var.t0(objU9);
                        }
                        Function0 function1111111111117 = (Function0) objU9;
                        i0Var.s(false);
                        b1 b1Var11118 = new b1(eVar);
                        i0Var.j0(5004770);
                        zI2 = i0Var.i(bVar);
                        objU10 = i0Var.U();
                        if (zI2) {
                            objU10 = new in.swiggy.android.compose.search.result.overlays.g(bVar, 5);
                            i0Var.t0(objU10);
                        } else {
                            objU10 = new in.swiggy.android.compose.search.result.overlays.g(bVar, 5);
                            i0Var.t0(objU10);
                        }
                        i0Var.s(false);
                        f0.h(function1111111111117, p.d(n2.o(androidx.compose.foundation.layout.k.o(n1.f(b1Var11118, (Function1) objU10), in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, kotlin.jvm.internal.m.j(i0Var, in.swiggy.android.dls.h.spacing_medium), 7), 44.0f), androidx.compose.ui.graphics.a0.f7014j, androidx.compose.foundation.shape.g.f4514a), false, b.f43994a, i0Var, 24576, 12);
                    }
                    i0Var.s(false);
                    i0Var.j0(5004770);
                    zI = i0Var.i(bVar);
                    objU7 = i0Var.U();
                    if (zI) {
                        objU7 = new in.swiggy.android.compose.search.result.overlays.g(bVar, 6);
                        i0Var.t0(objU7);
                    } else {
                        objU7 = new in.swiggy.android.compose.search.result.overlays.g(bVar, 6);
                        i0Var.t0(objU7);
                    }
                    i0Var.s(false);
                    q qVarThen11118 = n1.f(nVar, (Function1) objU7).then(qVarE);
                    i0Var.j0(1849434622);
                    objU8 = i0Var.U();
                    if (objU8 == w0Var) {
                        objU8 = new in.swiggy.android.discovery.utils.cache.c(21);
                        i0Var.t0(objU8);
                    }
                    i0Var.s(false);
                    q qVarK11118 = androidx.compose.foundation.layout.z2.k(androidx.compose.foundation.layout.k.o(p.d(androidx.compose.ui.draw.n.a(p.i(qVarThen11118, lVar116, null, false, null, null, (Function0) objU8, 28), androidx.compose.foundation.shape.g.d(24.0f, 24.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 12)), androidx.compose.ui.graphics.a0.f7009e, u0Var114), in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, f111115, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 13));
                    z0 z0VarD11118 = r.d(androidx.compose.ui.b.f6879a, false);
                    iHashCode2 = Long.hashCode(i0Var.T);
                    androidx.compose.runtime.internal.k kVarM11111112 = i0Var.m();
                    q qVarD1111111116 = androidx.compose.ui.j.d(i0Var, qVarK11118);
                    i0Var.n0();
                    if (i0Var.S) {
                        i0Var.l(function2);
                    } else {
                        i0Var.w0();
                    }
                    androidx.compose.runtime.j.r(i0Var, z0VarD11118, function1111111111113);
                    androidx.compose.runtime.j.r(i0Var, kVarM11111112, function5);
                    if (i0Var.S) {
                        w.A(iHashCode2, i0Var, iHashCode2, function4);
                    } else {
                        w.A(iHashCode2, i0Var, iHashCode2, function4);
                    }
                    androidx.compose.runtime.j.r(i0Var, qVarD1111111116, function1111111111116);
                    androidx.compose.runtime.internal.f fVar111111 = fVar;
                    fVar111111.invoke(androidx.compose.foundation.layout.w.f3660a, Boolean.valueOf(z1111114), i0Var, Integer.valueOf(6 | ((i12 >> 18) & 896)));
                    z14 = true;
                    i0Var.s(true);
                    i0Var.s(true);
                    function6 = function1;
                    qVar2 = nVar;
                    f6 = f111114;
                    f7 = f111115;
                    j3 = j117;
                    z15 = z1111115;
                    z16 = z2113;
                    fVar2 = fVar111111;
                } else {
                    if (i20 != 0) {
                        f4 = 0.8f;
                    }
                    if (i4 != 0) {
                        jC = androidx.compose.ui.graphics.i0.c(3003121664L);
                    }
                    if (i6 != 0) {
                        f5 = 24.0f;
                    }
                    if (i8 != 0) {
                        z4 = true;
                    }
                    if (i10 != 0) {
                        function1 = null;
                    }
                    if (i14 != 0) {
                        z5 = false;
                    } else {
                        z5 = z3;
                    }
                    i0Var.j0(1849434622);
                    objU = i0Var.U();
                    w0Var = androidx.compose.runtime.l.f6605a;
                    if (objU == w0Var) {
                        objU = androidx.camera.camera2.internal.l.e(i0Var);
                    }
                    androidx.compose.foundation.interaction.l lVar117 = (androidx.compose.foundation.interaction.l) objU;
                    i0Var.s(false);
                    if (function1 != null) {
                        z6 = true;
                    } else {
                        z6 = false;
                    }
                    z2 z2Var115 = AndroidCompositionLocals_androidKt.b;
                    applicationContext = ((Context) i0Var.k(z2Var115)).getApplicationContext();
                    if (applicationContext instanceof l) {
                        lVar = (l) applicationContext;
                    } else {
                        lVar = null;
                    }
                    if (lVar != null) {
                        aVar = ((CommonAppApplication) lVar).v;
                        if (aVar == null) {
                            Intrinsics.l("remoteConfig");
                            throw null;
                        }
                        zA = ((in.swiggy.android.config.c) ((in.swiggy.android.commoninterfaces.e) aVar.get())).a("enable_dls_halfcard_compose", false);
                    } else {
                        zA = false;
                    }
                    applicationContext2 = ((Context) i0Var.k(z2Var115)).getApplicationContext();
                    if (applicationContext2 instanceof l) {
                        lVar2 = (l) applicationContext2;
                    } else {
                        lVar2 = null;
                    }
                    if (lVar2 != null) {
                        z7 = true;
                    } else {
                        z7 = false;
                    }
                    if (zA) {
                        z8 = false;
                    } else {
                        z8 = false;
                    }
                    float fJ115 = kotlin.jvm.internal.m.j(i0Var, in.swiggy.android.dls.h.half_card_max_width);
                    androidx.compose.ui.unit.d dVar115 = (androidx.compose.ui.unit.d) i0Var.k(i1.f8066h);
                    float f111116 = f4;
                    v1Var = (v1) ((v2) i0Var.k(i1.u));
                    float f111117 = f5;
                    if (v1Var.b == null) {
                        function7 = v1Var.f8150a;
                        if (function7 != null) {
                            k1Var = k1.f8076c;
                        } else {
                            k1Var = k1.f8076c;
                        }
                        v1Var.b = t.p(k1Var);
                        v1Var.f8150a = null;
                    }
                    h1 h1Var115 = v1Var.b;
                    h1Var115.getClass();
                    i16 = (int) (((k1) ((w2) h1Var115).getValue()).f8077a >> 32);
                    iS = dVar115.S(fJ115);
                    i0Var.j0(-1224400529);
                    boolean zE115 = i0Var.e(i16) | i0Var.e(iS);
                    if ((i12 & 29360128) == 8388608) {
                        z9 = true;
                    } else {
                        z9 = false;
                    }
                    zH = zE115 | z9 | i0Var.h(z7);
                    objU2 = i0Var.U();
                    if (zH) {
                        if (i16 <= 0) {
                            iS = 0;
                        } else if (z5) {
                            iS = kotlin.math.c.b(i16 * 0.6f);
                        } else if (z7) {
                            iS = i16;
                        } else {
                            iS = i16;
                        }
                        objU2 = Integer.valueOf(iS);
                        i0Var.t0(objU2);
                    } else {
                        if (i16 <= 0) {
                            iS = 0;
                        } else if (z5) {
                            iS = kotlin.math.c.b(i16 * 0.6f);
                        } else if (z7) {
                            iS = i16;
                        } else {
                            iS = i16;
                        }
                        objU2 = Integer.valueOf(iS);
                        i0Var.t0(objU2);
                    }
                    iIntValue = ((Number) objU2).intValue();
                    i0Var.s(false);
                    nVar = n.b;
                    if (1 <= iIntValue) {
                        qVarE = n2.e(nVar, 1.0f);
                    } else {
                        qVarE = n2.e(nVar, 1.0f);
                    }
                    i0Var.j0(1956905490);
                    fN0 = dVar115.n0(((Resources) i0Var.k(AndroidCompositionLocals_androidKt.f7933c)).getDisplayMetrics().heightPixels);
                    i0Var.s(false);
                    i0Var.j0(1849434622);
                    objU3 = i0Var.U();
                    if (objU3 == w0Var) {
                        objU3 = androidx.compose.animation.core.c.a(fN0);
                        i0Var.t0(objU3);
                    }
                    bVar = (androidx.compose.animation.core.b) objU3;
                    i0Var.s(false);
                    Unit unit115 = Unit.f87273a;
                    i0Var.j0(-1633490746);
                    zH2 = i0Var.h(z8) | i0Var.i(bVar);
                    objU4 = i0Var.U();
                    if (zH2) {
                        objU4 = new DlsHalfCard$DlsHalfCard$1$1(bVar, null, z8);
                        i0Var.t0(objU4);
                    } else {
                        objU4 = new DlsHalfCard$DlsHalfCard$1$1(bVar, null, z8);
                        i0Var.t0(objU4);
                    }
                    i0Var.s(false);
                    androidx.compose.runtime.j.g(i0Var, unit115, (Function2) objU4);
                    i0Var.j0(5004770);
                    i17 = i12 & 458752;
                    if (i17 == 131072) {
                        z10 = true;
                    } else {
                        z10 = false;
                    }
                    objU5 = i0Var.U();
                    if (z10) {
                        objU5 = new in.swiggy.android.composer.feature.voiceSearch.ui.f(5, function1);
                        i0Var.t0(objU5);
                    } else {
                        objU5 = new in.swiggy.android.composer.feature.voiceSearch.ui.f(5, function1);
                        i0Var.t0(objU5);
                    }
                    i0Var.s(false);
                    coil3.svg.internal.a.a(false, (Function0) objU5, i0Var, 0, 1);
                    k0 k0Var115 = n2.f3607c;
                    i0Var.j0(-1633490746);
                    if ((i12 & 3670016) == 1048576) {
                        z11 = true;
                    } else {
                        z11 = false;
                    }
                    if (i17 == 131072) {
                        z12 = true;
                    } else {
                        z12 = false;
                    }
                    z13 = z11 | z12;
                    objU6 = i0Var.U();
                    if (z13) {
                        objU6 = new in.swiggy.android.composer.feature.voiceSearch.ui.f(6, function1);
                        i0Var.t0(objU6);
                    } else {
                        objU6 = new in.swiggy.android.composer.feature.voiceSearch.ui.f(6, function1);
                        i0Var.t0(objU6);
                    }
                    i0Var.s(false);
                    q qVarI115 = p.i(k0Var115, lVar117, null, false, null, null, (Function0) objU6, 28);
                    u0 u0Var115 = androidx.compose.ui.graphics.i0.b;
                    q qVarD1111111117 = p.d(qVarI115, jC, u0Var115);
                    eVar = androidx.compose.ui.b.n;
                    boolean z1111116 = z8;
                    long j118 = jC;
                    a0 a0VarA115 = z.a(androidx.compose.foundation.layout.k.f3588d, eVar, i0Var, 54);
                    iHashCode = Long.hashCode(i0Var.T);
                    androidx.compose.runtime.internal.k kVarM11111113 = i0Var.m();
                    q qVarD1111111118 = androidx.compose.ui.j.d(i0Var, qVarD1111111117);
                    androidx.compose.ui.node.g.N0.getClass();
                    boolean z1111117 = z5;
                    function2 = androidx.compose.ui.node.f.b;
                    i0Var.n0();
                    boolean z2114 = z4;
                    if (i0Var.S) {
                        i0Var.l(function2);
                    } else {
                        i0Var.w0();
                    }
                    Function2 function1111111111118 = androidx.compose.ui.node.f.f7797g;
                    androidx.compose.runtime.j.r(i0Var, a0VarA115, function1111111111118);
                    function3 = androidx.compose.ui.node.f.f7796f;
                    androidx.compose.runtime.j.r(i0Var, kVarM11111113, function3);
                    function4 = androidx.compose.ui.node.f.f7800j;
                    if (i0Var.S) {
                        function5 = function3;
                        if (!Intrinsics.e(i0Var.U(), Integer.valueOf(iHashCode))) {
                        }
                        Function2 function1111111111119 = androidx.compose.ui.node.f.f7794d;
                        androidx.compose.runtime.j.r(i0Var, qVarD1111111118, function1111111111119);
                        n1.a(i0Var, n2.c(n2.e(nVar, 1.0f), 1.0f - f111116));
                        i0Var.j0(901425148);
                        if (z6) {
                            i0Var.j0(5004770);
                            if (i17 == 131072) {
                                z17 = true;
                            } else {
                                z17 = false;
                            }
                            objU9 = i0Var.U();
                            if (z17) {
                                objU9 = new in.swiggy.android.composer.feature.voiceSearch.ui.f(7, function1);
                                i0Var.t0(objU9);
                            } else {
                                objU9 = new in.swiggy.android.composer.feature.voiceSearch.ui.f(7, function1);
                                i0Var.t0(objU9);
                            }
                            Function0 function11111111111110 = (Function0) objU9;
                            i0Var.s(false);
                            b1 b1Var11119 = new b1(eVar);
                            i0Var.j0(5004770);
                            zI2 = i0Var.i(bVar);
                            objU10 = i0Var.U();
                            if (zI2) {
                                objU10 = new in.swiggy.android.compose.search.result.overlays.g(bVar, 5);
                                i0Var.t0(objU10);
                            } else {
                                objU10 = new in.swiggy.android.compose.search.result.overlays.g(bVar, 5);
                                i0Var.t0(objU10);
                            }
                            i0Var.s(false);
                            f0.h(function11111111111110, p.d(n2.o(androidx.compose.foundation.layout.k.o(n1.f(b1Var11119, (Function1) objU10), in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, kotlin.jvm.internal.m.j(i0Var, in.swiggy.android.dls.h.spacing_medium), 7), 44.0f), androidx.compose.ui.graphics.a0.f7014j, androidx.compose.foundation.shape.g.f4514a), false, b.f43994a, i0Var, 24576, 12);
                        }
                        i0Var.s(false);
                        i0Var.j0(5004770);
                        zI = i0Var.i(bVar);
                        objU7 = i0Var.U();
                        if (zI) {
                            objU7 = new in.swiggy.android.compose.search.result.overlays.g(bVar, 6);
                            i0Var.t0(objU7);
                        } else {
                            objU7 = new in.swiggy.android.compose.search.result.overlays.g(bVar, 6);
                            i0Var.t0(objU7);
                        }
                        i0Var.s(false);
                        q qVarThen11119 = n1.f(nVar, (Function1) objU7).then(qVarE);
                        i0Var.j0(1849434622);
                        objU8 = i0Var.U();
                        if (objU8 == w0Var) {
                            objU8 = new in.swiggy.android.discovery.utils.cache.c(21);
                            i0Var.t0(objU8);
                        }
                        i0Var.s(false);
                        q qVarK11119 = androidx.compose.foundation.layout.z2.k(androidx.compose.foundation.layout.k.o(p.d(androidx.compose.ui.draw.n.a(p.i(qVarThen11119, lVar117, null, false, null, null, (Function0) objU8, 28), androidx.compose.foundation.shape.g.d(24.0f, 24.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 12)), androidx.compose.ui.graphics.a0.f7009e, u0Var115), in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, f111117, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 13));
                        z0 z0VarD11119 = r.d(androidx.compose.ui.b.f6879a, false);
                        iHashCode2 = Long.hashCode(i0Var.T);
                        androidx.compose.runtime.internal.k kVarM11111114 = i0Var.m();
                        q qVarD1111111119 = androidx.compose.ui.j.d(i0Var, qVarK11119);
                        i0Var.n0();
                        if (i0Var.S) {
                            i0Var.l(function2);
                        } else {
                            i0Var.w0();
                        }
                        androidx.compose.runtime.j.r(i0Var, z0VarD11119, function1111111111118);
                        androidx.compose.runtime.j.r(i0Var, kVarM11111114, function5);
                        if (i0Var.S) {
                            w.A(iHashCode2, i0Var, iHashCode2, function4);
                        } else {
                            w.A(iHashCode2, i0Var, iHashCode2, function4);
                        }
                        androidx.compose.runtime.j.r(i0Var, qVarD1111111119, function1111111111119);
                        androidx.compose.runtime.internal.f fVar111112 = fVar;
                        fVar111112.invoke(androidx.compose.foundation.layout.w.f3660a, Boolean.valueOf(z1111116), i0Var, Integer.valueOf(6 | ((i12 >> 18) & 896)));
                        z14 = true;
                        i0Var.s(true);
                        i0Var.s(true);
                        function6 = function1;
                        qVar2 = nVar;
                        f6 = f111116;
                        f7 = f111117;
                        j3 = j118;
                        z15 = z1111117;
                        z16 = z2114;
                        fVar2 = fVar111112;
                    } else {
                        function5 = function3;
                    }
                    w.A(iHashCode, i0Var, iHashCode, function4);
                    Function2 function11111111111111 = androidx.compose.ui.node.f.f7794d;
                    androidx.compose.runtime.j.r(i0Var, qVarD1111111118, function11111111111111);
                    n1.a(i0Var, n2.c(n2.e(nVar, 1.0f), 1.0f - f111116));
                    i0Var.j0(901425148);
                    if (z6) {
                        i0Var.j0(5004770);
                        if (i17 == 131072) {
                            z17 = true;
                        } else {
                            z17 = false;
                        }
                        objU9 = i0Var.U();
                        if (z17) {
                            objU9 = new in.swiggy.android.composer.feature.voiceSearch.ui.f(7, function1);
                            i0Var.t0(objU9);
                        } else {
                            objU9 = new in.swiggy.android.composer.feature.voiceSearch.ui.f(7, function1);
                            i0Var.t0(objU9);
                        }
                        Function0 function11111111111112 = (Function0) objU9;
                        i0Var.s(false);
                        b1 b1Var111110 = new b1(eVar);
                        i0Var.j0(5004770);
                        zI2 = i0Var.i(bVar);
                        objU10 = i0Var.U();
                        if (zI2) {
                            objU10 = new in.swiggy.android.compose.search.result.overlays.g(bVar, 5);
                            i0Var.t0(objU10);
                        } else {
                            objU10 = new in.swiggy.android.compose.search.result.overlays.g(bVar, 5);
                            i0Var.t0(objU10);
                        }
                        i0Var.s(false);
                        f0.h(function11111111111112, p.d(n2.o(androidx.compose.foundation.layout.k.o(n1.f(b1Var111110, (Function1) objU10), in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, kotlin.jvm.internal.m.j(i0Var, in.swiggy.android.dls.h.spacing_medium), 7), 44.0f), androidx.compose.ui.graphics.a0.f7014j, androidx.compose.foundation.shape.g.f4514a), false, b.f43994a, i0Var, 24576, 12);
                    }
                    i0Var.s(false);
                    i0Var.j0(5004770);
                    zI = i0Var.i(bVar);
                    objU7 = i0Var.U();
                    if (zI) {
                        objU7 = new in.swiggy.android.compose.search.result.overlays.g(bVar, 6);
                        i0Var.t0(objU7);
                    } else {
                        objU7 = new in.swiggy.android.compose.search.result.overlays.g(bVar, 6);
                        i0Var.t0(objU7);
                    }
                    i0Var.s(false);
                    q qVarThen111110 = n1.f(nVar, (Function1) objU7).then(qVarE);
                    i0Var.j0(1849434622);
                    objU8 = i0Var.U();
                    if (objU8 == w0Var) {
                        objU8 = new in.swiggy.android.discovery.utils.cache.c(21);
                        i0Var.t0(objU8);
                    }
                    i0Var.s(false);
                    q qVarK111110 = androidx.compose.foundation.layout.z2.k(androidx.compose.foundation.layout.k.o(p.d(androidx.compose.ui.draw.n.a(p.i(qVarThen111110, lVar117, null, false, null, null, (Function0) objU8, 28), androidx.compose.foundation.shape.g.d(24.0f, 24.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 12)), androidx.compose.ui.graphics.a0.f7009e, u0Var115), in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, f111117, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 13));
                    z0 z0VarD111110 = r.d(androidx.compose.ui.b.f6879a, false);
                    iHashCode2 = Long.hashCode(i0Var.T);
                    androidx.compose.runtime.internal.k kVarM11111115 = i0Var.m();
                    q qVarD11111111110 = androidx.compose.ui.j.d(i0Var, qVarK111110);
                    i0Var.n0();
                    if (i0Var.S) {
                        i0Var.l(function2);
                    } else {
                        i0Var.w0();
                    }
                    androidx.compose.runtime.j.r(i0Var, z0VarD111110, function1111111111118);
                    androidx.compose.runtime.j.r(i0Var, kVarM11111115, function5);
                    if (i0Var.S) {
                        w.A(iHashCode2, i0Var, iHashCode2, function4);
                    } else {
                        w.A(iHashCode2, i0Var, iHashCode2, function4);
                    }
                    androidx.compose.runtime.j.r(i0Var, qVarD11111111110, function11111111111111);
                    androidx.compose.runtime.internal.f fVar111113 = fVar;
                    fVar111113.invoke(androidx.compose.foundation.layout.w.f3660a, Boolean.valueOf(z1111116), i0Var, Integer.valueOf(6 | ((i12 >> 18) & 896)));
                    z14 = true;
                    i0Var.s(true);
                    i0Var.s(true);
                    function6 = function1;
                    qVar2 = nVar;
                    f6 = f111116;
                    f7 = f111117;
                    j3 = j118;
                    z15 = z1111117;
                    z16 = z2114;
                    fVar2 = fVar111113;
                }
                y1VarW = i0Var.w();
                if (y1VarW != null) {
                    y1VarW.f6839d = new Function2() { // from class: in.swiggy.android.dls.bottomhalfcards.g
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            ((Integer) obj2).getClass();
                            h.a(qVar2, f6, j3, f7, z16, function6, z14, z15, fVar2, (m) obj, androidx.compose.runtime.j.t(i2 | 1), i3);
                            return Unit.f87273a;
                        }
                    };
                }
            }
            i19 |= 24576;
            z4 = z;
            i10 = i3 & 32;
            if (i10 != 0) {
                i19 |= 196608;
                function1 = function0;
            } else {
                function1 = function0;
                if ((i2 & 196608) == 0) {
                    if (i0Var.i(function1)) {
                        i11 = 131072;
                    } else {
                        i11 = Streams.DEFAULT_BUFFER_SIZE;
                    }
                    i19 |= i11;
                }
            }
            i12 = i19 | 1572864;
            i13 = i19;
            i14 = i3 & 128;
            if (i14 != 0) {
                i12 = i13 | 14155776;
            } else if ((i2 & 12582912) == 0) {
                if (i0Var.h(z3)) {
                    i15 = 8388608;
                } else {
                    i15 = 4194304;
                }
                i12 |= i15;
            }
            if ((i2 & 100663296) == 0) {
                if (i0Var.i(fVar3)) {
                    i18 = 67108864;
                } else {
                    i18 = 33554432;
                }
                i12 |= i18;
            }
            if ((i12 & 38347923) == 38347922) {
                if (i20 != 0) {
                    f4 = 0.8f;
                }
                if (i4 != 0) {
                    jC = androidx.compose.ui.graphics.i0.c(3003121664L);
                }
                if (i6 != 0) {
                    f5 = 24.0f;
                }
                if (i8 != 0) {
                    z4 = true;
                }
                if (i10 != 0) {
                    function1 = null;
                }
                if (i14 != 0) {
                    z5 = false;
                } else {
                    z5 = z3;
                }
                i0Var.j0(1849434622);
                objU = i0Var.U();
                w0Var = androidx.compose.runtime.l.f6605a;
                if (objU == w0Var) {
                    objU = androidx.camera.camera2.internal.l.e(i0Var);
                }
                androidx.compose.foundation.interaction.l lVar118 = (androidx.compose.foundation.interaction.l) objU;
                i0Var.s(false);
                if (function1 != null) {
                    z6 = true;
                } else {
                    z6 = false;
                }
                z2 z2Var116 = AndroidCompositionLocals_androidKt.b;
                applicationContext = ((Context) i0Var.k(z2Var116)).getApplicationContext();
                if (applicationContext instanceof l) {
                    lVar = (l) applicationContext;
                } else {
                    lVar = null;
                }
                if (lVar != null) {
                    aVar = ((CommonAppApplication) lVar).v;
                    if (aVar == null) {
                        Intrinsics.l("remoteConfig");
                        throw null;
                    }
                    zA = ((in.swiggy.android.config.c) ((in.swiggy.android.commoninterfaces.e) aVar.get())).a("enable_dls_halfcard_compose", false);
                } else {
                    zA = false;
                }
                applicationContext2 = ((Context) i0Var.k(z2Var116)).getApplicationContext();
                if (applicationContext2 instanceof l) {
                    lVar2 = (l) applicationContext2;
                } else {
                    lVar2 = null;
                }
                if (lVar2 != null) {
                    z7 = true;
                } else {
                    z7 = false;
                }
                if (zA) {
                    z8 = false;
                } else {
                    z8 = false;
                }
                float fJ116 = kotlin.jvm.internal.m.j(i0Var, in.swiggy.android.dls.h.half_card_max_width);
                androidx.compose.ui.unit.d dVar116 = (androidx.compose.ui.unit.d) i0Var.k(i1.f8066h);
                float f111118 = f4;
                v1Var = (v1) ((v2) i0Var.k(i1.u));
                float f111119 = f5;
                if (v1Var.b == null) {
                    function7 = v1Var.f8150a;
                    if (function7 != null) {
                        k1Var = k1.f8076c;
                    } else {
                        k1Var = k1.f8076c;
                    }
                    v1Var.b = t.p(k1Var);
                    v1Var.f8150a = null;
                }
                h1 h1Var116 = v1Var.b;
                h1Var116.getClass();
                i16 = (int) (((k1) ((w2) h1Var116).getValue()).f8077a >> 32);
                iS = dVar116.S(fJ116);
                i0Var.j0(-1224400529);
                boolean zE116 = i0Var.e(i16) | i0Var.e(iS);
                if ((i12 & 29360128) == 8388608) {
                    z9 = true;
                } else {
                    z9 = false;
                }
                zH = zE116 | z9 | i0Var.h(z7);
                objU2 = i0Var.U();
                if (zH) {
                    if (i16 <= 0) {
                        iS = 0;
                    } else if (z5) {
                        iS = kotlin.math.c.b(i16 * 0.6f);
                    } else if (z7) {
                        iS = i16;
                    } else {
                        iS = i16;
                    }
                    objU2 = Integer.valueOf(iS);
                    i0Var.t0(objU2);
                } else {
                    if (i16 <= 0) {
                        iS = 0;
                    } else if (z5) {
                        iS = kotlin.math.c.b(i16 * 0.6f);
                    } else if (z7) {
                        iS = i16;
                    } else {
                        iS = i16;
                    }
                    objU2 = Integer.valueOf(iS);
                    i0Var.t0(objU2);
                }
                iIntValue = ((Number) objU2).intValue();
                i0Var.s(false);
                nVar = n.b;
                if (1 <= iIntValue) {
                    qVarE = n2.e(nVar, 1.0f);
                } else {
                    qVarE = n2.e(nVar, 1.0f);
                }
                i0Var.j0(1956905490);
                fN0 = dVar116.n0(((Resources) i0Var.k(AndroidCompositionLocals_androidKt.f7933c)).getDisplayMetrics().heightPixels);
                i0Var.s(false);
                i0Var.j0(1849434622);
                objU3 = i0Var.U();
                if (objU3 == w0Var) {
                    objU3 = androidx.compose.animation.core.c.a(fN0);
                    i0Var.t0(objU3);
                }
                bVar = (androidx.compose.animation.core.b) objU3;
                i0Var.s(false);
                Unit unit116 = Unit.f87273a;
                i0Var.j0(-1633490746);
                zH2 = i0Var.h(z8) | i0Var.i(bVar);
                objU4 = i0Var.U();
                if (zH2) {
                    objU4 = new DlsHalfCard$DlsHalfCard$1$1(bVar, null, z8);
                    i0Var.t0(objU4);
                } else {
                    objU4 = new DlsHalfCard$DlsHalfCard$1$1(bVar, null, z8);
                    i0Var.t0(objU4);
                }
                i0Var.s(false);
                androidx.compose.runtime.j.g(i0Var, unit116, (Function2) objU4);
                i0Var.j0(5004770);
                i17 = i12 & 458752;
                if (i17 == 131072) {
                    z10 = true;
                } else {
                    z10 = false;
                }
                objU5 = i0Var.U();
                if (z10) {
                    objU5 = new in.swiggy.android.composer.feature.voiceSearch.ui.f(5, function1);
                    i0Var.t0(objU5);
                } else {
                    objU5 = new in.swiggy.android.composer.feature.voiceSearch.ui.f(5, function1);
                    i0Var.t0(objU5);
                }
                i0Var.s(false);
                coil3.svg.internal.a.a(false, (Function0) objU5, i0Var, 0, 1);
                k0 k0Var116 = n2.f3607c;
                i0Var.j0(-1633490746);
                if ((i12 & 3670016) == 1048576) {
                    z11 = true;
                } else {
                    z11 = false;
                }
                if (i17 == 131072) {
                    z12 = true;
                } else {
                    z12 = false;
                }
                z13 = z11 | z12;
                objU6 = i0Var.U();
                if (z13) {
                    objU6 = new in.swiggy.android.composer.feature.voiceSearch.ui.f(6, function1);
                    i0Var.t0(objU6);
                } else {
                    objU6 = new in.swiggy.android.composer.feature.voiceSearch.ui.f(6, function1);
                    i0Var.t0(objU6);
                }
                i0Var.s(false);
                q qVarI116 = p.i(k0Var116, lVar118, null, false, null, null, (Function0) objU6, 28);
                u0 u0Var116 = androidx.compose.ui.graphics.i0.b;
                q qVarD11111111111 = p.d(qVarI116, jC, u0Var116);
                eVar = androidx.compose.ui.b.n;
                boolean z1111118 = z8;
                long j119 = jC;
                a0 a0VarA116 = z.a(androidx.compose.foundation.layout.k.f3588d, eVar, i0Var, 54);
                iHashCode = Long.hashCode(i0Var.T);
                androidx.compose.runtime.internal.k kVarM11111116 = i0Var.m();
                q qVarD11111111112 = androidx.compose.ui.j.d(i0Var, qVarD11111111111);
                androidx.compose.ui.node.g.N0.getClass();
                boolean z1111119 = z5;
                function2 = androidx.compose.ui.node.f.b;
                i0Var.n0();
                boolean z2115 = z4;
                if (i0Var.S) {
                    i0Var.l(function2);
                } else {
                    i0Var.w0();
                }
                Function2 function11111111111113 = androidx.compose.ui.node.f.f7797g;
                androidx.compose.runtime.j.r(i0Var, a0VarA116, function11111111111113);
                function3 = androidx.compose.ui.node.f.f7796f;
                androidx.compose.runtime.j.r(i0Var, kVarM11111116, function3);
                function4 = androidx.compose.ui.node.f.f7800j;
                if (i0Var.S) {
                    function5 = function3;
                    if (!Intrinsics.e(i0Var.U(), Integer.valueOf(iHashCode))) {
                    }
                    Function2 function11111111111114 = androidx.compose.ui.node.f.f7794d;
                    androidx.compose.runtime.j.r(i0Var, qVarD11111111112, function11111111111114);
                    n1.a(i0Var, n2.c(n2.e(nVar, 1.0f), 1.0f - f111118));
                    i0Var.j0(901425148);
                    if (z6) {
                        i0Var.j0(5004770);
                        if (i17 == 131072) {
                            z17 = true;
                        } else {
                            z17 = false;
                        }
                        objU9 = i0Var.U();
                        if (z17) {
                            objU9 = new in.swiggy.android.composer.feature.voiceSearch.ui.f(7, function1);
                            i0Var.t0(objU9);
                        } else {
                            objU9 = new in.swiggy.android.composer.feature.voiceSearch.ui.f(7, function1);
                            i0Var.t0(objU9);
                        }
                        Function0 function11111111111115 = (Function0) objU9;
                        i0Var.s(false);
                        b1 b1Var111111 = new b1(eVar);
                        i0Var.j0(5004770);
                        zI2 = i0Var.i(bVar);
                        objU10 = i0Var.U();
                        if (zI2) {
                            objU10 = new in.swiggy.android.compose.search.result.overlays.g(bVar, 5);
                            i0Var.t0(objU10);
                        } else {
                            objU10 = new in.swiggy.android.compose.search.result.overlays.g(bVar, 5);
                            i0Var.t0(objU10);
                        }
                        i0Var.s(false);
                        f0.h(function11111111111115, p.d(n2.o(androidx.compose.foundation.layout.k.o(n1.f(b1Var111111, (Function1) objU10), in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, kotlin.jvm.internal.m.j(i0Var, in.swiggy.android.dls.h.spacing_medium), 7), 44.0f), androidx.compose.ui.graphics.a0.f7014j, androidx.compose.foundation.shape.g.f4514a), false, b.f43994a, i0Var, 24576, 12);
                    }
                    i0Var.s(false);
                    i0Var.j0(5004770);
                    zI = i0Var.i(bVar);
                    objU7 = i0Var.U();
                    if (zI) {
                        objU7 = new in.swiggy.android.compose.search.result.overlays.g(bVar, 6);
                        i0Var.t0(objU7);
                    } else {
                        objU7 = new in.swiggy.android.compose.search.result.overlays.g(bVar, 6);
                        i0Var.t0(objU7);
                    }
                    i0Var.s(false);
                    q qVarThen111111 = n1.f(nVar, (Function1) objU7).then(qVarE);
                    i0Var.j0(1849434622);
                    objU8 = i0Var.U();
                    if (objU8 == w0Var) {
                        objU8 = new in.swiggy.android.discovery.utils.cache.c(21);
                        i0Var.t0(objU8);
                    }
                    i0Var.s(false);
                    q qVarK111111 = androidx.compose.foundation.layout.z2.k(androidx.compose.foundation.layout.k.o(p.d(androidx.compose.ui.draw.n.a(p.i(qVarThen111111, lVar118, null, false, null, null, (Function0) objU8, 28), androidx.compose.foundation.shape.g.d(24.0f, 24.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 12)), androidx.compose.ui.graphics.a0.f7009e, u0Var116), in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, f111119, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 13));
                    z0 z0VarD111111 = r.d(androidx.compose.ui.b.f6879a, false);
                    iHashCode2 = Long.hashCode(i0Var.T);
                    androidx.compose.runtime.internal.k kVarM11111117 = i0Var.m();
                    q qVarD11111111113 = androidx.compose.ui.j.d(i0Var, qVarK111111);
                    i0Var.n0();
                    if (i0Var.S) {
                        i0Var.l(function2);
                    } else {
                        i0Var.w0();
                    }
                    androidx.compose.runtime.j.r(i0Var, z0VarD111111, function11111111111113);
                    androidx.compose.runtime.j.r(i0Var, kVarM11111117, function5);
                    if (i0Var.S) {
                        w.A(iHashCode2, i0Var, iHashCode2, function4);
                    } else {
                        w.A(iHashCode2, i0Var, iHashCode2, function4);
                    }
                    androidx.compose.runtime.j.r(i0Var, qVarD11111111113, function11111111111114);
                    androidx.compose.runtime.internal.f fVar111114 = fVar;
                    fVar111114.invoke(androidx.compose.foundation.layout.w.f3660a, Boolean.valueOf(z1111118), i0Var, Integer.valueOf(6 | ((i12 >> 18) & 896)));
                    z14 = true;
                    i0Var.s(true);
                    i0Var.s(true);
                    function6 = function1;
                    qVar2 = nVar;
                    f6 = f111118;
                    f7 = f111119;
                    j3 = j119;
                    z15 = z1111119;
                    z16 = z2115;
                    fVar2 = fVar111114;
                } else {
                    function5 = function3;
                }
                w.A(iHashCode, i0Var, iHashCode, function4);
                Function2 function11111111111116 = androidx.compose.ui.node.f.f7794d;
                androidx.compose.runtime.j.r(i0Var, qVarD11111111112, function11111111111116);
                n1.a(i0Var, n2.c(n2.e(nVar, 1.0f), 1.0f - f111118));
                i0Var.j0(901425148);
                if (z6) {
                    i0Var.j0(5004770);
                    if (i17 == 131072) {
                        z17 = true;
                    } else {
                        z17 = false;
                    }
                    objU9 = i0Var.U();
                    if (z17) {
                        objU9 = new in.swiggy.android.composer.feature.voiceSearch.ui.f(7, function1);
                        i0Var.t0(objU9);
                    } else {
                        objU9 = new in.swiggy.android.composer.feature.voiceSearch.ui.f(7, function1);
                        i0Var.t0(objU9);
                    }
                    Function0 function11111111111117 = (Function0) objU9;
                    i0Var.s(false);
                    b1 b1Var111112 = new b1(eVar);
                    i0Var.j0(5004770);
                    zI2 = i0Var.i(bVar);
                    objU10 = i0Var.U();
                    if (zI2) {
                        objU10 = new in.swiggy.android.compose.search.result.overlays.g(bVar, 5);
                        i0Var.t0(objU10);
                    } else {
                        objU10 = new in.swiggy.android.compose.search.result.overlays.g(bVar, 5);
                        i0Var.t0(objU10);
                    }
                    i0Var.s(false);
                    f0.h(function11111111111117, p.d(n2.o(androidx.compose.foundation.layout.k.o(n1.f(b1Var111112, (Function1) objU10), in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, kotlin.jvm.internal.m.j(i0Var, in.swiggy.android.dls.h.spacing_medium), 7), 44.0f), androidx.compose.ui.graphics.a0.f7014j, androidx.compose.foundation.shape.g.f4514a), false, b.f43994a, i0Var, 24576, 12);
                }
                i0Var.s(false);
                i0Var.j0(5004770);
                zI = i0Var.i(bVar);
                objU7 = i0Var.U();
                if (zI) {
                    objU7 = new in.swiggy.android.compose.search.result.overlays.g(bVar, 6);
                    i0Var.t0(objU7);
                } else {
                    objU7 = new in.swiggy.android.compose.search.result.overlays.g(bVar, 6);
                    i0Var.t0(objU7);
                }
                i0Var.s(false);
                q qVarThen111112 = n1.f(nVar, (Function1) objU7).then(qVarE);
                i0Var.j0(1849434622);
                objU8 = i0Var.U();
                if (objU8 == w0Var) {
                    objU8 = new in.swiggy.android.discovery.utils.cache.c(21);
                    i0Var.t0(objU8);
                }
                i0Var.s(false);
                q qVarK111112 = androidx.compose.foundation.layout.z2.k(androidx.compose.foundation.layout.k.o(p.d(androidx.compose.ui.draw.n.a(p.i(qVarThen111112, lVar118, null, false, null, null, (Function0) objU8, 28), androidx.compose.foundation.shape.g.d(24.0f, 24.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 12)), androidx.compose.ui.graphics.a0.f7009e, u0Var116), in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, f111119, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 13));
                z0 z0VarD111112 = r.d(androidx.compose.ui.b.f6879a, false);
                iHashCode2 = Long.hashCode(i0Var.T);
                androidx.compose.runtime.internal.k kVarM11111118 = i0Var.m();
                q qVarD11111111114 = androidx.compose.ui.j.d(i0Var, qVarK111112);
                i0Var.n0();
                if (i0Var.S) {
                    i0Var.l(function2);
                } else {
                    i0Var.w0();
                }
                androidx.compose.runtime.j.r(i0Var, z0VarD111112, function11111111111113);
                androidx.compose.runtime.j.r(i0Var, kVarM11111118, function5);
                if (i0Var.S) {
                    w.A(iHashCode2, i0Var, iHashCode2, function4);
                } else {
                    w.A(iHashCode2, i0Var, iHashCode2, function4);
                }
                androidx.compose.runtime.j.r(i0Var, qVarD11111111114, function11111111111116);
                androidx.compose.runtime.internal.f fVar111115 = fVar;
                fVar111115.invoke(androidx.compose.foundation.layout.w.f3660a, Boolean.valueOf(z1111118), i0Var, Integer.valueOf(6 | ((i12 >> 18) & 896)));
                z14 = true;
                i0Var.s(true);
                i0Var.s(true);
                function6 = function1;
                qVar2 = nVar;
                f6 = f111118;
                f7 = f111119;
                j3 = j119;
                z15 = z1111119;
                z16 = z2115;
                fVar2 = fVar111115;
            } else {
                if (i20 != 0) {
                    f4 = 0.8f;
                }
                if (i4 != 0) {
                    jC = androidx.compose.ui.graphics.i0.c(3003121664L);
                }
                if (i6 != 0) {
                    f5 = 24.0f;
                }
                if (i8 != 0) {
                    z4 = true;
                }
                if (i10 != 0) {
                    function1 = null;
                }
                if (i14 != 0) {
                    z5 = false;
                } else {
                    z5 = z3;
                }
                i0Var.j0(1849434622);
                objU = i0Var.U();
                w0Var = androidx.compose.runtime.l.f6605a;
                if (objU == w0Var) {
                    objU = androidx.camera.camera2.internal.l.e(i0Var);
                }
                androidx.compose.foundation.interaction.l lVar119 = (androidx.compose.foundation.interaction.l) objU;
                i0Var.s(false);
                if (function1 != null) {
                    z6 = true;
                } else {
                    z6 = false;
                }
                z2 z2Var117 = AndroidCompositionLocals_androidKt.b;
                applicationContext = ((Context) i0Var.k(z2Var117)).getApplicationContext();
                if (applicationContext instanceof l) {
                    lVar = (l) applicationContext;
                } else {
                    lVar = null;
                }
                if (lVar != null) {
                    aVar = ((CommonAppApplication) lVar).v;
                    if (aVar == null) {
                        Intrinsics.l("remoteConfig");
                        throw null;
                    }
                    zA = ((in.swiggy.android.config.c) ((in.swiggy.android.commoninterfaces.e) aVar.get())).a("enable_dls_halfcard_compose", false);
                } else {
                    zA = false;
                }
                applicationContext2 = ((Context) i0Var.k(z2Var117)).getApplicationContext();
                if (applicationContext2 instanceof l) {
                    lVar2 = (l) applicationContext2;
                } else {
                    lVar2 = null;
                }
                if (lVar2 != null) {
                    z7 = true;
                } else {
                    z7 = false;
                }
                if (zA) {
                    z8 = false;
                } else {
                    z8 = false;
                }
                float fJ117 = kotlin.jvm.internal.m.j(i0Var, in.swiggy.android.dls.h.half_card_max_width);
                androidx.compose.ui.unit.d dVar117 = (androidx.compose.ui.unit.d) i0Var.k(i1.f8066h);
                float f1111110 = f4;
                v1Var = (v1) ((v2) i0Var.k(i1.u));
                float f1111111 = f5;
                if (v1Var.b == null) {
                    function7 = v1Var.f8150a;
                    if (function7 != null) {
                        k1Var = k1.f8076c;
                    } else {
                        k1Var = k1.f8076c;
                    }
                    v1Var.b = t.p(k1Var);
                    v1Var.f8150a = null;
                }
                h1 h1Var117 = v1Var.b;
                h1Var117.getClass();
                i16 = (int) (((k1) ((w2) h1Var117).getValue()).f8077a >> 32);
                iS = dVar117.S(fJ117);
                i0Var.j0(-1224400529);
                boolean zE117 = i0Var.e(i16) | i0Var.e(iS);
                if ((i12 & 29360128) == 8388608) {
                    z9 = true;
                } else {
                    z9 = false;
                }
                zH = zE117 | z9 | i0Var.h(z7);
                objU2 = i0Var.U();
                if (zH) {
                    if (i16 <= 0) {
                        iS = 0;
                    } else if (z5) {
                        iS = kotlin.math.c.b(i16 * 0.6f);
                    } else if (z7) {
                        iS = i16;
                    } else {
                        iS = i16;
                    }
                    objU2 = Integer.valueOf(iS);
                    i0Var.t0(objU2);
                } else {
                    if (i16 <= 0) {
                        iS = 0;
                    } else if (z5) {
                        iS = kotlin.math.c.b(i16 * 0.6f);
                    } else if (z7) {
                        iS = i16;
                    } else {
                        iS = i16;
                    }
                    objU2 = Integer.valueOf(iS);
                    i0Var.t0(objU2);
                }
                iIntValue = ((Number) objU2).intValue();
                i0Var.s(false);
                nVar = n.b;
                if (1 <= iIntValue) {
                    qVarE = n2.e(nVar, 1.0f);
                } else {
                    qVarE = n2.e(nVar, 1.0f);
                }
                i0Var.j0(1956905490);
                fN0 = dVar117.n0(((Resources) i0Var.k(AndroidCompositionLocals_androidKt.f7933c)).getDisplayMetrics().heightPixels);
                i0Var.s(false);
                i0Var.j0(1849434622);
                objU3 = i0Var.U();
                if (objU3 == w0Var) {
                    objU3 = androidx.compose.animation.core.c.a(fN0);
                    i0Var.t0(objU3);
                }
                bVar = (androidx.compose.animation.core.b) objU3;
                i0Var.s(false);
                Unit unit117 = Unit.f87273a;
                i0Var.j0(-1633490746);
                zH2 = i0Var.h(z8) | i0Var.i(bVar);
                objU4 = i0Var.U();
                if (zH2) {
                    objU4 = new DlsHalfCard$DlsHalfCard$1$1(bVar, null, z8);
                    i0Var.t0(objU4);
                } else {
                    objU4 = new DlsHalfCard$DlsHalfCard$1$1(bVar, null, z8);
                    i0Var.t0(objU4);
                }
                i0Var.s(false);
                androidx.compose.runtime.j.g(i0Var, unit117, (Function2) objU4);
                i0Var.j0(5004770);
                i17 = i12 & 458752;
                if (i17 == 131072) {
                    z10 = true;
                } else {
                    z10 = false;
                }
                objU5 = i0Var.U();
                if (z10) {
                    objU5 = new in.swiggy.android.composer.feature.voiceSearch.ui.f(5, function1);
                    i0Var.t0(objU5);
                } else {
                    objU5 = new in.swiggy.android.composer.feature.voiceSearch.ui.f(5, function1);
                    i0Var.t0(objU5);
                }
                i0Var.s(false);
                coil3.svg.internal.a.a(false, (Function0) objU5, i0Var, 0, 1);
                k0 k0Var117 = n2.f3607c;
                i0Var.j0(-1633490746);
                if ((i12 & 3670016) == 1048576) {
                    z11 = true;
                } else {
                    z11 = false;
                }
                if (i17 == 131072) {
                    z12 = true;
                } else {
                    z12 = false;
                }
                z13 = z11 | z12;
                objU6 = i0Var.U();
                if (z13) {
                    objU6 = new in.swiggy.android.composer.feature.voiceSearch.ui.f(6, function1);
                    i0Var.t0(objU6);
                } else {
                    objU6 = new in.swiggy.android.composer.feature.voiceSearch.ui.f(6, function1);
                    i0Var.t0(objU6);
                }
                i0Var.s(false);
                q qVarI117 = p.i(k0Var117, lVar119, null, false, null, null, (Function0) objU6, 28);
                u0 u0Var117 = androidx.compose.ui.graphics.i0.b;
                q qVarD11111111115 = p.d(qVarI117, jC, u0Var117);
                eVar = androidx.compose.ui.b.n;
                boolean z11111110 = z8;
                long j1110 = jC;
                a0 a0VarA117 = z.a(androidx.compose.foundation.layout.k.f3588d, eVar, i0Var, 54);
                iHashCode = Long.hashCode(i0Var.T);
                androidx.compose.runtime.internal.k kVarM11111119 = i0Var.m();
                q qVarD11111111116 = androidx.compose.ui.j.d(i0Var, qVarD11111111115);
                androidx.compose.ui.node.g.N0.getClass();
                boolean z11111111 = z5;
                function2 = androidx.compose.ui.node.f.b;
                i0Var.n0();
                boolean z2116 = z4;
                if (i0Var.S) {
                    i0Var.l(function2);
                } else {
                    i0Var.w0();
                }
                Function2 function11111111111118 = androidx.compose.ui.node.f.f7797g;
                androidx.compose.runtime.j.r(i0Var, a0VarA117, function11111111111118);
                function3 = androidx.compose.ui.node.f.f7796f;
                androidx.compose.runtime.j.r(i0Var, kVarM11111119, function3);
                function4 = androidx.compose.ui.node.f.f7800j;
                if (i0Var.S) {
                    function5 = function3;
                    if (!Intrinsics.e(i0Var.U(), Integer.valueOf(iHashCode))) {
                    }
                    Function2 function11111111111119 = androidx.compose.ui.node.f.f7794d;
                    androidx.compose.runtime.j.r(i0Var, qVarD11111111116, function11111111111119);
                    n1.a(i0Var, n2.c(n2.e(nVar, 1.0f), 1.0f - f1111110));
                    i0Var.j0(901425148);
                    if (z6) {
                        i0Var.j0(5004770);
                        if (i17 == 131072) {
                            z17 = true;
                        } else {
                            z17 = false;
                        }
                        objU9 = i0Var.U();
                        if (z17) {
                            objU9 = new in.swiggy.android.composer.feature.voiceSearch.ui.f(7, function1);
                            i0Var.t0(objU9);
                        } else {
                            objU9 = new in.swiggy.android.composer.feature.voiceSearch.ui.f(7, function1);
                            i0Var.t0(objU9);
                        }
                        Function0 function111111111111110 = (Function0) objU9;
                        i0Var.s(false);
                        b1 b1Var111113 = new b1(eVar);
                        i0Var.j0(5004770);
                        zI2 = i0Var.i(bVar);
                        objU10 = i0Var.U();
                        if (zI2) {
                            objU10 = new in.swiggy.android.compose.search.result.overlays.g(bVar, 5);
                            i0Var.t0(objU10);
                        } else {
                            objU10 = new in.swiggy.android.compose.search.result.overlays.g(bVar, 5);
                            i0Var.t0(objU10);
                        }
                        i0Var.s(false);
                        f0.h(function111111111111110, p.d(n2.o(androidx.compose.foundation.layout.k.o(n1.f(b1Var111113, (Function1) objU10), in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, kotlin.jvm.internal.m.j(i0Var, in.swiggy.android.dls.h.spacing_medium), 7), 44.0f), androidx.compose.ui.graphics.a0.f7014j, androidx.compose.foundation.shape.g.f4514a), false, b.f43994a, i0Var, 24576, 12);
                    }
                    i0Var.s(false);
                    i0Var.j0(5004770);
                    zI = i0Var.i(bVar);
                    objU7 = i0Var.U();
                    if (zI) {
                        objU7 = new in.swiggy.android.compose.search.result.overlays.g(bVar, 6);
                        i0Var.t0(objU7);
                    } else {
                        objU7 = new in.swiggy.android.compose.search.result.overlays.g(bVar, 6);
                        i0Var.t0(objU7);
                    }
                    i0Var.s(false);
                    q qVarThen111113 = n1.f(nVar, (Function1) objU7).then(qVarE);
                    i0Var.j0(1849434622);
                    objU8 = i0Var.U();
                    if (objU8 == w0Var) {
                        objU8 = new in.swiggy.android.discovery.utils.cache.c(21);
                        i0Var.t0(objU8);
                    }
                    i0Var.s(false);
                    q qVarK111113 = androidx.compose.foundation.layout.z2.k(androidx.compose.foundation.layout.k.o(p.d(androidx.compose.ui.draw.n.a(p.i(qVarThen111113, lVar119, null, false, null, null, (Function0) objU8, 28), androidx.compose.foundation.shape.g.d(24.0f, 24.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 12)), androidx.compose.ui.graphics.a0.f7009e, u0Var117), in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, f1111111, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 13));
                    z0 z0VarD111113 = r.d(androidx.compose.ui.b.f6879a, false);
                    iHashCode2 = Long.hashCode(i0Var.T);
                    androidx.compose.runtime.internal.k kVarM111111110 = i0Var.m();
                    q qVarD11111111117 = androidx.compose.ui.j.d(i0Var, qVarK111113);
                    i0Var.n0();
                    if (i0Var.S) {
                        i0Var.l(function2);
                    } else {
                        i0Var.w0();
                    }
                    androidx.compose.runtime.j.r(i0Var, z0VarD111113, function11111111111118);
                    androidx.compose.runtime.j.r(i0Var, kVarM111111110, function5);
                    if (i0Var.S) {
                        w.A(iHashCode2, i0Var, iHashCode2, function4);
                    } else {
                        w.A(iHashCode2, i0Var, iHashCode2, function4);
                    }
                    androidx.compose.runtime.j.r(i0Var, qVarD11111111117, function11111111111119);
                    androidx.compose.runtime.internal.f fVar111116 = fVar;
                    fVar111116.invoke(androidx.compose.foundation.layout.w.f3660a, Boolean.valueOf(z11111110), i0Var, Integer.valueOf(6 | ((i12 >> 18) & 896)));
                    z14 = true;
                    i0Var.s(true);
                    i0Var.s(true);
                    function6 = function1;
                    qVar2 = nVar;
                    f6 = f1111110;
                    f7 = f1111111;
                    j3 = j1110;
                    z15 = z11111111;
                    z16 = z2116;
                    fVar2 = fVar111116;
                } else {
                    function5 = function3;
                }
                w.A(iHashCode, i0Var, iHashCode, function4);
                Function2 function111111111111111 = androidx.compose.ui.node.f.f7794d;
                androidx.compose.runtime.j.r(i0Var, qVarD11111111116, function111111111111111);
                n1.a(i0Var, n2.c(n2.e(nVar, 1.0f), 1.0f - f1111110));
                i0Var.j0(901425148);
                if (z6) {
                    i0Var.j0(5004770);
                    if (i17 == 131072) {
                        z17 = true;
                    } else {
                        z17 = false;
                    }
                    objU9 = i0Var.U();
                    if (z17) {
                        objU9 = new in.swiggy.android.composer.feature.voiceSearch.ui.f(7, function1);
                        i0Var.t0(objU9);
                    } else {
                        objU9 = new in.swiggy.android.composer.feature.voiceSearch.ui.f(7, function1);
                        i0Var.t0(objU9);
                    }
                    Function0 function111111111111112 = (Function0) objU9;
                    i0Var.s(false);
                    b1 b1Var111114 = new b1(eVar);
                    i0Var.j0(5004770);
                    zI2 = i0Var.i(bVar);
                    objU10 = i0Var.U();
                    if (zI2) {
                        objU10 = new in.swiggy.android.compose.search.result.overlays.g(bVar, 5);
                        i0Var.t0(objU10);
                    } else {
                        objU10 = new in.swiggy.android.compose.search.result.overlays.g(bVar, 5);
                        i0Var.t0(objU10);
                    }
                    i0Var.s(false);
                    f0.h(function111111111111112, p.d(n2.o(androidx.compose.foundation.layout.k.o(n1.f(b1Var111114, (Function1) objU10), in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, kotlin.jvm.internal.m.j(i0Var, in.swiggy.android.dls.h.spacing_medium), 7), 44.0f), androidx.compose.ui.graphics.a0.f7014j, androidx.compose.foundation.shape.g.f4514a), false, b.f43994a, i0Var, 24576, 12);
                }
                i0Var.s(false);
                i0Var.j0(5004770);
                zI = i0Var.i(bVar);
                objU7 = i0Var.U();
                if (zI) {
                    objU7 = new in.swiggy.android.compose.search.result.overlays.g(bVar, 6);
                    i0Var.t0(objU7);
                } else {
                    objU7 = new in.swiggy.android.compose.search.result.overlays.g(bVar, 6);
                    i0Var.t0(objU7);
                }
                i0Var.s(false);
                q qVarThen111114 = n1.f(nVar, (Function1) objU7).then(qVarE);
                i0Var.j0(1849434622);
                objU8 = i0Var.U();
                if (objU8 == w0Var) {
                    objU8 = new in.swiggy.android.discovery.utils.cache.c(21);
                    i0Var.t0(objU8);
                }
                i0Var.s(false);
                q qVarK111114 = androidx.compose.foundation.layout.z2.k(androidx.compose.foundation.layout.k.o(p.d(androidx.compose.ui.draw.n.a(p.i(qVarThen111114, lVar119, null, false, null, null, (Function0) objU8, 28), androidx.compose.foundation.shape.g.d(24.0f, 24.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 12)), androidx.compose.ui.graphics.a0.f7009e, u0Var117), in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, f1111111, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 13));
                z0 z0VarD111114 = r.d(androidx.compose.ui.b.f6879a, false);
                iHashCode2 = Long.hashCode(i0Var.T);
                androidx.compose.runtime.internal.k kVarM111111111 = i0Var.m();
                q qVarD11111111118 = androidx.compose.ui.j.d(i0Var, qVarK111114);
                i0Var.n0();
                if (i0Var.S) {
                    i0Var.l(function2);
                } else {
                    i0Var.w0();
                }
                androidx.compose.runtime.j.r(i0Var, z0VarD111114, function11111111111118);
                androidx.compose.runtime.j.r(i0Var, kVarM111111111, function5);
                if (i0Var.S) {
                    w.A(iHashCode2, i0Var, iHashCode2, function4);
                } else {
                    w.A(iHashCode2, i0Var, iHashCode2, function4);
                }
                androidx.compose.runtime.j.r(i0Var, qVarD11111111118, function111111111111111);
                androidx.compose.runtime.internal.f fVar111117 = fVar;
                fVar111117.invoke(androidx.compose.foundation.layout.w.f3660a, Boolean.valueOf(z11111110), i0Var, Integer.valueOf(6 | ((i12 >> 18) & 896)));
                z14 = true;
                i0Var.s(true);
                i0Var.s(true);
                function6 = function1;
                qVar2 = nVar;
                f6 = f1111110;
                f7 = f1111111;
                j3 = j1110;
                z15 = z11111111;
                z16 = z2116;
                fVar2 = fVar111117;
            }
            y1VarW = i0Var.w();
            if (y1VarW != null) {
                y1VarW.f6839d = new Function2() { // from class: in.swiggy.android.dls.bottomhalfcards.g
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        ((Integer) obj2).getClass();
                        h.a(qVar2, f6, j3, f7, z16, function6, z14, z15, fVar2, (m) obj, androidx.compose.runtime.j.t(i2 | 1), i3);
                        return Unit.f87273a;
                    }
                };
            }
        }
        i19 |= 3072;
        f5 = f3;
        i8 = i3 & 16;
        if (i8 != 0) {
            if ((i2 & 24576) == 0) {
                z4 = z;
                if (i0Var.h(z4)) {
                    i9 = 16384;
                } else {
                    i9 = 8192;
                }
                i19 |= i9;
            }
            i10 = i3 & 32;
            if (i10 != 0) {
                i19 |= 196608;
                function1 = function0;
            } else {
                function1 = function0;
                if ((i2 & 196608) == 0) {
                    if (i0Var.i(function1)) {
                        i11 = 131072;
                    } else {
                        i11 = Streams.DEFAULT_BUFFER_SIZE;
                    }
                    i19 |= i11;
                }
            }
            i12 = i19 | 1572864;
            i13 = i19;
            i14 = i3 & 128;
            if (i14 != 0) {
                i12 = i13 | 14155776;
            } else if ((i2 & 12582912) == 0) {
                if (i0Var.h(z3)) {
                    i15 = 8388608;
                } else {
                    i15 = 4194304;
                }
                i12 |= i15;
            }
            if ((i2 & 100663296) == 0) {
                if (i0Var.i(fVar3)) {
                    i18 = 67108864;
                } else {
                    i18 = 33554432;
                }
                i12 |= i18;
            }
            if ((i12 & 38347923) == 38347922) {
                if (i20 != 0) {
                    f4 = 0.8f;
                }
                if (i4 != 0) {
                    jC = androidx.compose.ui.graphics.i0.c(3003121664L);
                }
                if (i6 != 0) {
                    f5 = 24.0f;
                }
                if (i8 != 0) {
                    z4 = true;
                }
                if (i10 != 0) {
                    function1 = null;
                }
                if (i14 != 0) {
                    z5 = false;
                } else {
                    z5 = z3;
                }
                i0Var.j0(1849434622);
                objU = i0Var.U();
                w0Var = androidx.compose.runtime.l.f6605a;
                if (objU == w0Var) {
                    objU = androidx.camera.camera2.internal.l.e(i0Var);
                }
                androidx.compose.foundation.interaction.l lVar1110 = (androidx.compose.foundation.interaction.l) objU;
                i0Var.s(false);
                if (function1 != null) {
                    z6 = true;
                } else {
                    z6 = false;
                }
                z2 z2Var118 = AndroidCompositionLocals_androidKt.b;
                applicationContext = ((Context) i0Var.k(z2Var118)).getApplicationContext();
                if (applicationContext instanceof l) {
                    lVar = (l) applicationContext;
                } else {
                    lVar = null;
                }
                if (lVar != null) {
                    aVar = ((CommonAppApplication) lVar).v;
                    if (aVar == null) {
                        Intrinsics.l("remoteConfig");
                        throw null;
                    }
                    zA = ((in.swiggy.android.config.c) ((in.swiggy.android.commoninterfaces.e) aVar.get())).a("enable_dls_halfcard_compose", false);
                } else {
                    zA = false;
                }
                applicationContext2 = ((Context) i0Var.k(z2Var118)).getApplicationContext();
                if (applicationContext2 instanceof l) {
                    lVar2 = (l) applicationContext2;
                } else {
                    lVar2 = null;
                }
                if (lVar2 != null) {
                    z7 = true;
                } else {
                    z7 = false;
                }
                if (zA) {
                    z8 = false;
                } else {
                    z8 = false;
                }
                float fJ118 = kotlin.jvm.internal.m.j(i0Var, in.swiggy.android.dls.h.half_card_max_width);
                androidx.compose.ui.unit.d dVar118 = (androidx.compose.ui.unit.d) i0Var.k(i1.f8066h);
                float f1111112 = f4;
                v1Var = (v1) ((v2) i0Var.k(i1.u));
                float f1111113 = f5;
                if (v1Var.b == null) {
                    function7 = v1Var.f8150a;
                    if (function7 != null) {
                        k1Var = k1.f8076c;
                    } else {
                        k1Var = k1.f8076c;
                    }
                    v1Var.b = t.p(k1Var);
                    v1Var.f8150a = null;
                }
                h1 h1Var118 = v1Var.b;
                h1Var118.getClass();
                i16 = (int) (((k1) ((w2) h1Var118).getValue()).f8077a >> 32);
                iS = dVar118.S(fJ118);
                i0Var.j0(-1224400529);
                boolean zE118 = i0Var.e(i16) | i0Var.e(iS);
                if ((i12 & 29360128) == 8388608) {
                    z9 = true;
                } else {
                    z9 = false;
                }
                zH = zE118 | z9 | i0Var.h(z7);
                objU2 = i0Var.U();
                if (zH) {
                    if (i16 <= 0) {
                        iS = 0;
                    } else if (z5) {
                        iS = kotlin.math.c.b(i16 * 0.6f);
                    } else if (z7) {
                        iS = i16;
                    } else {
                        iS = i16;
                    }
                    objU2 = Integer.valueOf(iS);
                    i0Var.t0(objU2);
                } else {
                    if (i16 <= 0) {
                        iS = 0;
                    } else if (z5) {
                        iS = kotlin.math.c.b(i16 * 0.6f);
                    } else if (z7) {
                        iS = i16;
                    } else {
                        iS = i16;
                    }
                    objU2 = Integer.valueOf(iS);
                    i0Var.t0(objU2);
                }
                iIntValue = ((Number) objU2).intValue();
                i0Var.s(false);
                nVar = n.b;
                if (1 <= iIntValue) {
                    qVarE = n2.e(nVar, 1.0f);
                } else {
                    qVarE = n2.e(nVar, 1.0f);
                }
                i0Var.j0(1956905490);
                fN0 = dVar118.n0(((Resources) i0Var.k(AndroidCompositionLocals_androidKt.f7933c)).getDisplayMetrics().heightPixels);
                i0Var.s(false);
                i0Var.j0(1849434622);
                objU3 = i0Var.U();
                if (objU3 == w0Var) {
                    objU3 = androidx.compose.animation.core.c.a(fN0);
                    i0Var.t0(objU3);
                }
                bVar = (androidx.compose.animation.core.b) objU3;
                i0Var.s(false);
                Unit unit118 = Unit.f87273a;
                i0Var.j0(-1633490746);
                zH2 = i0Var.h(z8) | i0Var.i(bVar);
                objU4 = i0Var.U();
                if (zH2) {
                    objU4 = new DlsHalfCard$DlsHalfCard$1$1(bVar, null, z8);
                    i0Var.t0(objU4);
                } else {
                    objU4 = new DlsHalfCard$DlsHalfCard$1$1(bVar, null, z8);
                    i0Var.t0(objU4);
                }
                i0Var.s(false);
                androidx.compose.runtime.j.g(i0Var, unit118, (Function2) objU4);
                i0Var.j0(5004770);
                i17 = i12 & 458752;
                if (i17 == 131072) {
                    z10 = true;
                } else {
                    z10 = false;
                }
                objU5 = i0Var.U();
                if (z10) {
                    objU5 = new in.swiggy.android.composer.feature.voiceSearch.ui.f(5, function1);
                    i0Var.t0(objU5);
                } else {
                    objU5 = new in.swiggy.android.composer.feature.voiceSearch.ui.f(5, function1);
                    i0Var.t0(objU5);
                }
                i0Var.s(false);
                coil3.svg.internal.a.a(false, (Function0) objU5, i0Var, 0, 1);
                k0 k0Var118 = n2.f3607c;
                i0Var.j0(-1633490746);
                if ((i12 & 3670016) == 1048576) {
                    z11 = true;
                } else {
                    z11 = false;
                }
                if (i17 == 131072) {
                    z12 = true;
                } else {
                    z12 = false;
                }
                z13 = z11 | z12;
                objU6 = i0Var.U();
                if (z13) {
                    objU6 = new in.swiggy.android.composer.feature.voiceSearch.ui.f(6, function1);
                    i0Var.t0(objU6);
                } else {
                    objU6 = new in.swiggy.android.composer.feature.voiceSearch.ui.f(6, function1);
                    i0Var.t0(objU6);
                }
                i0Var.s(false);
                q qVarI118 = p.i(k0Var118, lVar1110, null, false, null, null, (Function0) objU6, 28);
                u0 u0Var118 = androidx.compose.ui.graphics.i0.b;
                q qVarD11111111119 = p.d(qVarI118, jC, u0Var118);
                eVar = androidx.compose.ui.b.n;
                boolean z11111112 = z8;
                long j1111 = jC;
                a0 a0VarA118 = z.a(androidx.compose.foundation.layout.k.f3588d, eVar, i0Var, 54);
                iHashCode = Long.hashCode(i0Var.T);
                androidx.compose.runtime.internal.k kVarM111111112 = i0Var.m();
                q qVarD111111111110 = androidx.compose.ui.j.d(i0Var, qVarD11111111119);
                androidx.compose.ui.node.g.N0.getClass();
                boolean z11111113 = z5;
                function2 = androidx.compose.ui.node.f.b;
                i0Var.n0();
                boolean z2117 = z4;
                if (i0Var.S) {
                    i0Var.l(function2);
                } else {
                    i0Var.w0();
                }
                Function2 function111111111111113 = androidx.compose.ui.node.f.f7797g;
                androidx.compose.runtime.j.r(i0Var, a0VarA118, function111111111111113);
                function3 = androidx.compose.ui.node.f.f7796f;
                androidx.compose.runtime.j.r(i0Var, kVarM111111112, function3);
                function4 = androidx.compose.ui.node.f.f7800j;
                if (i0Var.S) {
                    function5 = function3;
                    if (!Intrinsics.e(i0Var.U(), Integer.valueOf(iHashCode))) {
                    }
                    Function2 function111111111111114 = androidx.compose.ui.node.f.f7794d;
                    androidx.compose.runtime.j.r(i0Var, qVarD111111111110, function111111111111114);
                    n1.a(i0Var, n2.c(n2.e(nVar, 1.0f), 1.0f - f1111112));
                    i0Var.j0(901425148);
                    if (z6) {
                        i0Var.j0(5004770);
                        if (i17 == 131072) {
                            z17 = true;
                        } else {
                            z17 = false;
                        }
                        objU9 = i0Var.U();
                        if (z17) {
                            objU9 = new in.swiggy.android.composer.feature.voiceSearch.ui.f(7, function1);
                            i0Var.t0(objU9);
                        } else {
                            objU9 = new in.swiggy.android.composer.feature.voiceSearch.ui.f(7, function1);
                            i0Var.t0(objU9);
                        }
                        Function0 function111111111111115 = (Function0) objU9;
                        i0Var.s(false);
                        b1 b1Var111115 = new b1(eVar);
                        i0Var.j0(5004770);
                        zI2 = i0Var.i(bVar);
                        objU10 = i0Var.U();
                        if (zI2) {
                            objU10 = new in.swiggy.android.compose.search.result.overlays.g(bVar, 5);
                            i0Var.t0(objU10);
                        } else {
                            objU10 = new in.swiggy.android.compose.search.result.overlays.g(bVar, 5);
                            i0Var.t0(objU10);
                        }
                        i0Var.s(false);
                        f0.h(function111111111111115, p.d(n2.o(androidx.compose.foundation.layout.k.o(n1.f(b1Var111115, (Function1) objU10), in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, kotlin.jvm.internal.m.j(i0Var, in.swiggy.android.dls.h.spacing_medium), 7), 44.0f), androidx.compose.ui.graphics.a0.f7014j, androidx.compose.foundation.shape.g.f4514a), false, b.f43994a, i0Var, 24576, 12);
                    }
                    i0Var.s(false);
                    i0Var.j0(5004770);
                    zI = i0Var.i(bVar);
                    objU7 = i0Var.U();
                    if (zI) {
                        objU7 = new in.swiggy.android.compose.search.result.overlays.g(bVar, 6);
                        i0Var.t0(objU7);
                    } else {
                        objU7 = new in.swiggy.android.compose.search.result.overlays.g(bVar, 6);
                        i0Var.t0(objU7);
                    }
                    i0Var.s(false);
                    q qVarThen111115 = n1.f(nVar, (Function1) objU7).then(qVarE);
                    i0Var.j0(1849434622);
                    objU8 = i0Var.U();
                    if (objU8 == w0Var) {
                        objU8 = new in.swiggy.android.discovery.utils.cache.c(21);
                        i0Var.t0(objU8);
                    }
                    i0Var.s(false);
                    q qVarK111115 = androidx.compose.foundation.layout.z2.k(androidx.compose.foundation.layout.k.o(p.d(androidx.compose.ui.draw.n.a(p.i(qVarThen111115, lVar1110, null, false, null, null, (Function0) objU8, 28), androidx.compose.foundation.shape.g.d(24.0f, 24.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 12)), androidx.compose.ui.graphics.a0.f7009e, u0Var118), in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, f1111113, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 13));
                    z0 z0VarD111115 = r.d(androidx.compose.ui.b.f6879a, false);
                    iHashCode2 = Long.hashCode(i0Var.T);
                    androidx.compose.runtime.internal.k kVarM111111113 = i0Var.m();
                    q qVarD111111111111 = androidx.compose.ui.j.d(i0Var, qVarK111115);
                    i0Var.n0();
                    if (i0Var.S) {
                        i0Var.l(function2);
                    } else {
                        i0Var.w0();
                    }
                    androidx.compose.runtime.j.r(i0Var, z0VarD111115, function111111111111113);
                    androidx.compose.runtime.j.r(i0Var, kVarM111111113, function5);
                    if (i0Var.S) {
                        w.A(iHashCode2, i0Var, iHashCode2, function4);
                    } else {
                        w.A(iHashCode2, i0Var, iHashCode2, function4);
                    }
                    androidx.compose.runtime.j.r(i0Var, qVarD111111111111, function111111111111114);
                    androidx.compose.runtime.internal.f fVar111118 = fVar;
                    fVar111118.invoke(androidx.compose.foundation.layout.w.f3660a, Boolean.valueOf(z11111112), i0Var, Integer.valueOf(6 | ((i12 >> 18) & 896)));
                    z14 = true;
                    i0Var.s(true);
                    i0Var.s(true);
                    function6 = function1;
                    qVar2 = nVar;
                    f6 = f1111112;
                    f7 = f1111113;
                    j3 = j1111;
                    z15 = z11111113;
                    z16 = z2117;
                    fVar2 = fVar111118;
                } else {
                    function5 = function3;
                }
                w.A(iHashCode, i0Var, iHashCode, function4);
                Function2 function111111111111116 = androidx.compose.ui.node.f.f7794d;
                androidx.compose.runtime.j.r(i0Var, qVarD111111111110, function111111111111116);
                n1.a(i0Var, n2.c(n2.e(nVar, 1.0f), 1.0f - f1111112));
                i0Var.j0(901425148);
                if (z6) {
                    i0Var.j0(5004770);
                    if (i17 == 131072) {
                        z17 = true;
                    } else {
                        z17 = false;
                    }
                    objU9 = i0Var.U();
                    if (z17) {
                        objU9 = new in.swiggy.android.composer.feature.voiceSearch.ui.f(7, function1);
                        i0Var.t0(objU9);
                    } else {
                        objU9 = new in.swiggy.android.composer.feature.voiceSearch.ui.f(7, function1);
                        i0Var.t0(objU9);
                    }
                    Function0 function111111111111117 = (Function0) objU9;
                    i0Var.s(false);
                    b1 b1Var111116 = new b1(eVar);
                    i0Var.j0(5004770);
                    zI2 = i0Var.i(bVar);
                    objU10 = i0Var.U();
                    if (zI2) {
                        objU10 = new in.swiggy.android.compose.search.result.overlays.g(bVar, 5);
                        i0Var.t0(objU10);
                    } else {
                        objU10 = new in.swiggy.android.compose.search.result.overlays.g(bVar, 5);
                        i0Var.t0(objU10);
                    }
                    i0Var.s(false);
                    f0.h(function111111111111117, p.d(n2.o(androidx.compose.foundation.layout.k.o(n1.f(b1Var111116, (Function1) objU10), in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, kotlin.jvm.internal.m.j(i0Var, in.swiggy.android.dls.h.spacing_medium), 7), 44.0f), androidx.compose.ui.graphics.a0.f7014j, androidx.compose.foundation.shape.g.f4514a), false, b.f43994a, i0Var, 24576, 12);
                }
                i0Var.s(false);
                i0Var.j0(5004770);
                zI = i0Var.i(bVar);
                objU7 = i0Var.U();
                if (zI) {
                    objU7 = new in.swiggy.android.compose.search.result.overlays.g(bVar, 6);
                    i0Var.t0(objU7);
                } else {
                    objU7 = new in.swiggy.android.compose.search.result.overlays.g(bVar, 6);
                    i0Var.t0(objU7);
                }
                i0Var.s(false);
                q qVarThen111116 = n1.f(nVar, (Function1) objU7).then(qVarE);
                i0Var.j0(1849434622);
                objU8 = i0Var.U();
                if (objU8 == w0Var) {
                    objU8 = new in.swiggy.android.discovery.utils.cache.c(21);
                    i0Var.t0(objU8);
                }
                i0Var.s(false);
                q qVarK111116 = androidx.compose.foundation.layout.z2.k(androidx.compose.foundation.layout.k.o(p.d(androidx.compose.ui.draw.n.a(p.i(qVarThen111116, lVar1110, null, false, null, null, (Function0) objU8, 28), androidx.compose.foundation.shape.g.d(24.0f, 24.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 12)), androidx.compose.ui.graphics.a0.f7009e, u0Var118), in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, f1111113, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 13));
                z0 z0VarD111116 = r.d(androidx.compose.ui.b.f6879a, false);
                iHashCode2 = Long.hashCode(i0Var.T);
                androidx.compose.runtime.internal.k kVarM111111114 = i0Var.m();
                q qVarD111111111112 = androidx.compose.ui.j.d(i0Var, qVarK111116);
                i0Var.n0();
                if (i0Var.S) {
                    i0Var.l(function2);
                } else {
                    i0Var.w0();
                }
                androidx.compose.runtime.j.r(i0Var, z0VarD111116, function111111111111113);
                androidx.compose.runtime.j.r(i0Var, kVarM111111114, function5);
                if (i0Var.S) {
                    w.A(iHashCode2, i0Var, iHashCode2, function4);
                } else {
                    w.A(iHashCode2, i0Var, iHashCode2, function4);
                }
                androidx.compose.runtime.j.r(i0Var, qVarD111111111112, function111111111111116);
                androidx.compose.runtime.internal.f fVar111119 = fVar;
                fVar111119.invoke(androidx.compose.foundation.layout.w.f3660a, Boolean.valueOf(z11111112), i0Var, Integer.valueOf(6 | ((i12 >> 18) & 896)));
                z14 = true;
                i0Var.s(true);
                i0Var.s(true);
                function6 = function1;
                qVar2 = nVar;
                f6 = f1111112;
                f7 = f1111113;
                j3 = j1111;
                z15 = z11111113;
                z16 = z2117;
                fVar2 = fVar111119;
            } else {
                if (i20 != 0) {
                    f4 = 0.8f;
                }
                if (i4 != 0) {
                    jC = androidx.compose.ui.graphics.i0.c(3003121664L);
                }
                if (i6 != 0) {
                    f5 = 24.0f;
                }
                if (i8 != 0) {
                    z4 = true;
                }
                if (i10 != 0) {
                    function1 = null;
                }
                if (i14 != 0) {
                    z5 = false;
                } else {
                    z5 = z3;
                }
                i0Var.j0(1849434622);
                objU = i0Var.U();
                w0Var = androidx.compose.runtime.l.f6605a;
                if (objU == w0Var) {
                    objU = androidx.camera.camera2.internal.l.e(i0Var);
                }
                androidx.compose.foundation.interaction.l lVar1111 = (androidx.compose.foundation.interaction.l) objU;
                i0Var.s(false);
                if (function1 != null) {
                    z6 = true;
                } else {
                    z6 = false;
                }
                z2 z2Var119 = AndroidCompositionLocals_androidKt.b;
                applicationContext = ((Context) i0Var.k(z2Var119)).getApplicationContext();
                if (applicationContext instanceof l) {
                    lVar = (l) applicationContext;
                } else {
                    lVar = null;
                }
                if (lVar != null) {
                    aVar = ((CommonAppApplication) lVar).v;
                    if (aVar == null) {
                        Intrinsics.l("remoteConfig");
                        throw null;
                    }
                    zA = ((in.swiggy.android.config.c) ((in.swiggy.android.commoninterfaces.e) aVar.get())).a("enable_dls_halfcard_compose", false);
                } else {
                    zA = false;
                }
                applicationContext2 = ((Context) i0Var.k(z2Var119)).getApplicationContext();
                if (applicationContext2 instanceof l) {
                    lVar2 = (l) applicationContext2;
                } else {
                    lVar2 = null;
                }
                if (lVar2 != null) {
                    z7 = true;
                } else {
                    z7 = false;
                }
                if (zA) {
                    z8 = false;
                } else {
                    z8 = false;
                }
                float fJ119 = kotlin.jvm.internal.m.j(i0Var, in.swiggy.android.dls.h.half_card_max_width);
                androidx.compose.ui.unit.d dVar119 = (androidx.compose.ui.unit.d) i0Var.k(i1.f8066h);
                float f1111114 = f4;
                v1Var = (v1) ((v2) i0Var.k(i1.u));
                float f1111115 = f5;
                if (v1Var.b == null) {
                    function7 = v1Var.f8150a;
                    if (function7 != null) {
                        k1Var = k1.f8076c;
                    } else {
                        k1Var = k1.f8076c;
                    }
                    v1Var.b = t.p(k1Var);
                    v1Var.f8150a = null;
                }
                h1 h1Var119 = v1Var.b;
                h1Var119.getClass();
                i16 = (int) (((k1) ((w2) h1Var119).getValue()).f8077a >> 32);
                iS = dVar119.S(fJ119);
                i0Var.j0(-1224400529);
                boolean zE119 = i0Var.e(i16) | i0Var.e(iS);
                if ((i12 & 29360128) == 8388608) {
                    z9 = true;
                } else {
                    z9 = false;
                }
                zH = zE119 | z9 | i0Var.h(z7);
                objU2 = i0Var.U();
                if (zH) {
                    if (i16 <= 0) {
                        iS = 0;
                    } else if (z5) {
                        iS = kotlin.math.c.b(i16 * 0.6f);
                    } else if (z7) {
                        iS = i16;
                    } else {
                        iS = i16;
                    }
                    objU2 = Integer.valueOf(iS);
                    i0Var.t0(objU2);
                } else {
                    if (i16 <= 0) {
                        iS = 0;
                    } else if (z5) {
                        iS = kotlin.math.c.b(i16 * 0.6f);
                    } else if (z7) {
                        iS = i16;
                    } else {
                        iS = i16;
                    }
                    objU2 = Integer.valueOf(iS);
                    i0Var.t0(objU2);
                }
                iIntValue = ((Number) objU2).intValue();
                i0Var.s(false);
                nVar = n.b;
                if (1 <= iIntValue) {
                    qVarE = n2.e(nVar, 1.0f);
                } else {
                    qVarE = n2.e(nVar, 1.0f);
                }
                i0Var.j0(1956905490);
                fN0 = dVar119.n0(((Resources) i0Var.k(AndroidCompositionLocals_androidKt.f7933c)).getDisplayMetrics().heightPixels);
                i0Var.s(false);
                i0Var.j0(1849434622);
                objU3 = i0Var.U();
                if (objU3 == w0Var) {
                    objU3 = androidx.compose.animation.core.c.a(fN0);
                    i0Var.t0(objU3);
                }
                bVar = (androidx.compose.animation.core.b) objU3;
                i0Var.s(false);
                Unit unit119 = Unit.f87273a;
                i0Var.j0(-1633490746);
                zH2 = i0Var.h(z8) | i0Var.i(bVar);
                objU4 = i0Var.U();
                if (zH2) {
                    objU4 = new DlsHalfCard$DlsHalfCard$1$1(bVar, null, z8);
                    i0Var.t0(objU4);
                } else {
                    objU4 = new DlsHalfCard$DlsHalfCard$1$1(bVar, null, z8);
                    i0Var.t0(objU4);
                }
                i0Var.s(false);
                androidx.compose.runtime.j.g(i0Var, unit119, (Function2) objU4);
                i0Var.j0(5004770);
                i17 = i12 & 458752;
                if (i17 == 131072) {
                    z10 = true;
                } else {
                    z10 = false;
                }
                objU5 = i0Var.U();
                if (z10) {
                    objU5 = new in.swiggy.android.composer.feature.voiceSearch.ui.f(5, function1);
                    i0Var.t0(objU5);
                } else {
                    objU5 = new in.swiggy.android.composer.feature.voiceSearch.ui.f(5, function1);
                    i0Var.t0(objU5);
                }
                i0Var.s(false);
                coil3.svg.internal.a.a(false, (Function0) objU5, i0Var, 0, 1);
                k0 k0Var119 = n2.f3607c;
                i0Var.j0(-1633490746);
                if ((i12 & 3670016) == 1048576) {
                    z11 = true;
                } else {
                    z11 = false;
                }
                if (i17 == 131072) {
                    z12 = true;
                } else {
                    z12 = false;
                }
                z13 = z11 | z12;
                objU6 = i0Var.U();
                if (z13) {
                    objU6 = new in.swiggy.android.composer.feature.voiceSearch.ui.f(6, function1);
                    i0Var.t0(objU6);
                } else {
                    objU6 = new in.swiggy.android.composer.feature.voiceSearch.ui.f(6, function1);
                    i0Var.t0(objU6);
                }
                i0Var.s(false);
                q qVarI119 = p.i(k0Var119, lVar1111, null, false, null, null, (Function0) objU6, 28);
                u0 u0Var119 = androidx.compose.ui.graphics.i0.b;
                q qVarD111111111113 = p.d(qVarI119, jC, u0Var119);
                eVar = androidx.compose.ui.b.n;
                boolean z11111114 = z8;
                long j1112 = jC;
                a0 a0VarA119 = z.a(androidx.compose.foundation.layout.k.f3588d, eVar, i0Var, 54);
                iHashCode = Long.hashCode(i0Var.T);
                androidx.compose.runtime.internal.k kVarM111111115 = i0Var.m();
                q qVarD111111111114 = androidx.compose.ui.j.d(i0Var, qVarD111111111113);
                androidx.compose.ui.node.g.N0.getClass();
                boolean z11111115 = z5;
                function2 = androidx.compose.ui.node.f.b;
                i0Var.n0();
                boolean z2118 = z4;
                if (i0Var.S) {
                    i0Var.l(function2);
                } else {
                    i0Var.w0();
                }
                Function2 function111111111111118 = androidx.compose.ui.node.f.f7797g;
                androidx.compose.runtime.j.r(i0Var, a0VarA119, function111111111111118);
                function3 = androidx.compose.ui.node.f.f7796f;
                androidx.compose.runtime.j.r(i0Var, kVarM111111115, function3);
                function4 = androidx.compose.ui.node.f.f7800j;
                if (i0Var.S) {
                    function5 = function3;
                    if (!Intrinsics.e(i0Var.U(), Integer.valueOf(iHashCode))) {
                    }
                    Function2 function111111111111119 = androidx.compose.ui.node.f.f7794d;
                    androidx.compose.runtime.j.r(i0Var, qVarD111111111114, function111111111111119);
                    n1.a(i0Var, n2.c(n2.e(nVar, 1.0f), 1.0f - f1111114));
                    i0Var.j0(901425148);
                    if (z6) {
                        i0Var.j0(5004770);
                        if (i17 == 131072) {
                            z17 = true;
                        } else {
                            z17 = false;
                        }
                        objU9 = i0Var.U();
                        if (z17) {
                            objU9 = new in.swiggy.android.composer.feature.voiceSearch.ui.f(7, function1);
                            i0Var.t0(objU9);
                        } else {
                            objU9 = new in.swiggy.android.composer.feature.voiceSearch.ui.f(7, function1);
                            i0Var.t0(objU9);
                        }
                        Function0 function1111111111111110 = (Function0) objU9;
                        i0Var.s(false);
                        b1 b1Var111117 = new b1(eVar);
                        i0Var.j0(5004770);
                        zI2 = i0Var.i(bVar);
                        objU10 = i0Var.U();
                        if (zI2) {
                            objU10 = new in.swiggy.android.compose.search.result.overlays.g(bVar, 5);
                            i0Var.t0(objU10);
                        } else {
                            objU10 = new in.swiggy.android.compose.search.result.overlays.g(bVar, 5);
                            i0Var.t0(objU10);
                        }
                        i0Var.s(false);
                        f0.h(function1111111111111110, p.d(n2.o(androidx.compose.foundation.layout.k.o(n1.f(b1Var111117, (Function1) objU10), in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, kotlin.jvm.internal.m.j(i0Var, in.swiggy.android.dls.h.spacing_medium), 7), 44.0f), androidx.compose.ui.graphics.a0.f7014j, androidx.compose.foundation.shape.g.f4514a), false, b.f43994a, i0Var, 24576, 12);
                    }
                    i0Var.s(false);
                    i0Var.j0(5004770);
                    zI = i0Var.i(bVar);
                    objU7 = i0Var.U();
                    if (zI) {
                        objU7 = new in.swiggy.android.compose.search.result.overlays.g(bVar, 6);
                        i0Var.t0(objU7);
                    } else {
                        objU7 = new in.swiggy.android.compose.search.result.overlays.g(bVar, 6);
                        i0Var.t0(objU7);
                    }
                    i0Var.s(false);
                    q qVarThen111117 = n1.f(nVar, (Function1) objU7).then(qVarE);
                    i0Var.j0(1849434622);
                    objU8 = i0Var.U();
                    if (objU8 == w0Var) {
                        objU8 = new in.swiggy.android.discovery.utils.cache.c(21);
                        i0Var.t0(objU8);
                    }
                    i0Var.s(false);
                    q qVarK111117 = androidx.compose.foundation.layout.z2.k(androidx.compose.foundation.layout.k.o(p.d(androidx.compose.ui.draw.n.a(p.i(qVarThen111117, lVar1111, null, false, null, null, (Function0) objU8, 28), androidx.compose.foundation.shape.g.d(24.0f, 24.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 12)), androidx.compose.ui.graphics.a0.f7009e, u0Var119), in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, f1111115, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 13));
                    z0 z0VarD111117 = r.d(androidx.compose.ui.b.f6879a, false);
                    iHashCode2 = Long.hashCode(i0Var.T);
                    androidx.compose.runtime.internal.k kVarM111111116 = i0Var.m();
                    q qVarD111111111115 = androidx.compose.ui.j.d(i0Var, qVarK111117);
                    i0Var.n0();
                    if (i0Var.S) {
                        i0Var.l(function2);
                    } else {
                        i0Var.w0();
                    }
                    androidx.compose.runtime.j.r(i0Var, z0VarD111117, function111111111111118);
                    androidx.compose.runtime.j.r(i0Var, kVarM111111116, function5);
                    if (i0Var.S) {
                        w.A(iHashCode2, i0Var, iHashCode2, function4);
                    } else {
                        w.A(iHashCode2, i0Var, iHashCode2, function4);
                    }
                    androidx.compose.runtime.j.r(i0Var, qVarD111111111115, function111111111111119);
                    androidx.compose.runtime.internal.f fVar1111110 = fVar;
                    fVar1111110.invoke(androidx.compose.foundation.layout.w.f3660a, Boolean.valueOf(z11111114), i0Var, Integer.valueOf(6 | ((i12 >> 18) & 896)));
                    z14 = true;
                    i0Var.s(true);
                    i0Var.s(true);
                    function6 = function1;
                    qVar2 = nVar;
                    f6 = f1111114;
                    f7 = f1111115;
                    j3 = j1112;
                    z15 = z11111115;
                    z16 = z2118;
                    fVar2 = fVar1111110;
                } else {
                    function5 = function3;
                }
                w.A(iHashCode, i0Var, iHashCode, function4);
                Function2 function1111111111111111 = androidx.compose.ui.node.f.f7794d;
                androidx.compose.runtime.j.r(i0Var, qVarD111111111114, function1111111111111111);
                n1.a(i0Var, n2.c(n2.e(nVar, 1.0f), 1.0f - f1111114));
                i0Var.j0(901425148);
                if (z6) {
                    i0Var.j0(5004770);
                    if (i17 == 131072) {
                        z17 = true;
                    } else {
                        z17 = false;
                    }
                    objU9 = i0Var.U();
                    if (z17) {
                        objU9 = new in.swiggy.android.composer.feature.voiceSearch.ui.f(7, function1);
                        i0Var.t0(objU9);
                    } else {
                        objU9 = new in.swiggy.android.composer.feature.voiceSearch.ui.f(7, function1);
                        i0Var.t0(objU9);
                    }
                    Function0 function1111111111111112 = (Function0) objU9;
                    i0Var.s(false);
                    b1 b1Var111118 = new b1(eVar);
                    i0Var.j0(5004770);
                    zI2 = i0Var.i(bVar);
                    objU10 = i0Var.U();
                    if (zI2) {
                        objU10 = new in.swiggy.android.compose.search.result.overlays.g(bVar, 5);
                        i0Var.t0(objU10);
                    } else {
                        objU10 = new in.swiggy.android.compose.search.result.overlays.g(bVar, 5);
                        i0Var.t0(objU10);
                    }
                    i0Var.s(false);
                    f0.h(function1111111111111112, p.d(n2.o(androidx.compose.foundation.layout.k.o(n1.f(b1Var111118, (Function1) objU10), in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, kotlin.jvm.internal.m.j(i0Var, in.swiggy.android.dls.h.spacing_medium), 7), 44.0f), androidx.compose.ui.graphics.a0.f7014j, androidx.compose.foundation.shape.g.f4514a), false, b.f43994a, i0Var, 24576, 12);
                }
                i0Var.s(false);
                i0Var.j0(5004770);
                zI = i0Var.i(bVar);
                objU7 = i0Var.U();
                if (zI) {
                    objU7 = new in.swiggy.android.compose.search.result.overlays.g(bVar, 6);
                    i0Var.t0(objU7);
                } else {
                    objU7 = new in.swiggy.android.compose.search.result.overlays.g(bVar, 6);
                    i0Var.t0(objU7);
                }
                i0Var.s(false);
                q qVarThen111118 = n1.f(nVar, (Function1) objU7).then(qVarE);
                i0Var.j0(1849434622);
                objU8 = i0Var.U();
                if (objU8 == w0Var) {
                    objU8 = new in.swiggy.android.discovery.utils.cache.c(21);
                    i0Var.t0(objU8);
                }
                i0Var.s(false);
                q qVarK111118 = androidx.compose.foundation.layout.z2.k(androidx.compose.foundation.layout.k.o(p.d(androidx.compose.ui.draw.n.a(p.i(qVarThen111118, lVar1111, null, false, null, null, (Function0) objU8, 28), androidx.compose.foundation.shape.g.d(24.0f, 24.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 12)), androidx.compose.ui.graphics.a0.f7009e, u0Var119), in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, f1111115, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 13));
                z0 z0VarD111118 = r.d(androidx.compose.ui.b.f6879a, false);
                iHashCode2 = Long.hashCode(i0Var.T);
                androidx.compose.runtime.internal.k kVarM111111117 = i0Var.m();
                q qVarD111111111116 = androidx.compose.ui.j.d(i0Var, qVarK111118);
                i0Var.n0();
                if (i0Var.S) {
                    i0Var.l(function2);
                } else {
                    i0Var.w0();
                }
                androidx.compose.runtime.j.r(i0Var, z0VarD111118, function111111111111118);
                androidx.compose.runtime.j.r(i0Var, kVarM111111117, function5);
                if (i0Var.S) {
                    w.A(iHashCode2, i0Var, iHashCode2, function4);
                } else {
                    w.A(iHashCode2, i0Var, iHashCode2, function4);
                }
                androidx.compose.runtime.j.r(i0Var, qVarD111111111116, function1111111111111111);
                androidx.compose.runtime.internal.f fVar1111111 = fVar;
                fVar1111111.invoke(androidx.compose.foundation.layout.w.f3660a, Boolean.valueOf(z11111114), i0Var, Integer.valueOf(6 | ((i12 >> 18) & 896)));
                z14 = true;
                i0Var.s(true);
                i0Var.s(true);
                function6 = function1;
                qVar2 = nVar;
                f6 = f1111114;
                f7 = f1111115;
                j3 = j1112;
                z15 = z11111115;
                z16 = z2118;
                fVar2 = fVar1111111;
            }
            y1VarW = i0Var.w();
            if (y1VarW != null) {
                y1VarW.f6839d = new Function2() { // from class: in.swiggy.android.dls.bottomhalfcards.g
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        ((Integer) obj2).getClass();
                        h.a(qVar2, f6, j3, f7, z16, function6, z14, z15, fVar2, (m) obj, androidx.compose.runtime.j.t(i2 | 1), i3);
                        return Unit.f87273a;
                    }
                };
            }
        }
        i19 |= 24576;
        z4 = z;
        i10 = i3 & 32;
        if (i10 != 0) {
            i19 |= 196608;
            function1 = function0;
        } else {
            function1 = function0;
            if ((i2 & 196608) == 0) {
                if (i0Var.i(function1)) {
                    i11 = 131072;
                } else {
                    i11 = Streams.DEFAULT_BUFFER_SIZE;
                }
                i19 |= i11;
            }
        }
        i12 = i19 | 1572864;
        i13 = i19;
        i14 = i3 & 128;
        if (i14 != 0) {
            i12 = i13 | 14155776;
        } else if ((i2 & 12582912) == 0) {
            if (i0Var.h(z3)) {
                i15 = 8388608;
            } else {
                i15 = 4194304;
            }
            i12 |= i15;
        }
        if ((i2 & 100663296) == 0) {
            if (i0Var.i(fVar3)) {
                i18 = 67108864;
            } else {
                i18 = 33554432;
            }
            i12 |= i18;
        }
        if ((i12 & 38347923) == 38347922) {
            if (i20 != 0) {
                f4 = 0.8f;
            }
            if (i4 != 0) {
                jC = androidx.compose.ui.graphics.i0.c(3003121664L);
            }
            if (i6 != 0) {
                f5 = 24.0f;
            }
            if (i8 != 0) {
                z4 = true;
            }
            if (i10 != 0) {
                function1 = null;
            }
            if (i14 != 0) {
                z5 = false;
            } else {
                z5 = z3;
            }
            i0Var.j0(1849434622);
            objU = i0Var.U();
            w0Var = androidx.compose.runtime.l.f6605a;
            if (objU == w0Var) {
                objU = androidx.camera.camera2.internal.l.e(i0Var);
            }
            androidx.compose.foundation.interaction.l lVar1112 = (androidx.compose.foundation.interaction.l) objU;
            i0Var.s(false);
            if (function1 != null) {
                z6 = true;
            } else {
                z6 = false;
            }
            z2 z2Var1110 = AndroidCompositionLocals_androidKt.b;
            applicationContext = ((Context) i0Var.k(z2Var1110)).getApplicationContext();
            if (applicationContext instanceof l) {
                lVar = (l) applicationContext;
            } else {
                lVar = null;
            }
            if (lVar != null) {
                aVar = ((CommonAppApplication) lVar).v;
                if (aVar == null) {
                    Intrinsics.l("remoteConfig");
                    throw null;
                }
                zA = ((in.swiggy.android.config.c) ((in.swiggy.android.commoninterfaces.e) aVar.get())).a("enable_dls_halfcard_compose", false);
            } else {
                zA = false;
            }
            applicationContext2 = ((Context) i0Var.k(z2Var1110)).getApplicationContext();
            if (applicationContext2 instanceof l) {
                lVar2 = (l) applicationContext2;
            } else {
                lVar2 = null;
            }
            if (lVar2 != null) {
                z7 = true;
            } else {
                z7 = false;
            }
            if (zA) {
                z8 = false;
            } else {
                z8 = false;
            }
            float fJ1110 = kotlin.jvm.internal.m.j(i0Var, in.swiggy.android.dls.h.half_card_max_width);
            androidx.compose.ui.unit.d dVar1110 = (androidx.compose.ui.unit.d) i0Var.k(i1.f8066h);
            float f1111116 = f4;
            v1Var = (v1) ((v2) i0Var.k(i1.u));
            float f1111117 = f5;
            if (v1Var.b == null) {
                function7 = v1Var.f8150a;
                if (function7 != null) {
                    k1Var = k1.f8076c;
                } else {
                    k1Var = k1.f8076c;
                }
                v1Var.b = t.p(k1Var);
                v1Var.f8150a = null;
            }
            h1 h1Var1110 = v1Var.b;
            h1Var1110.getClass();
            i16 = (int) (((k1) ((w2) h1Var1110).getValue()).f8077a >> 32);
            iS = dVar1110.S(fJ1110);
            i0Var.j0(-1224400529);
            boolean zE1110 = i0Var.e(i16) | i0Var.e(iS);
            if ((i12 & 29360128) == 8388608) {
                z9 = true;
            } else {
                z9 = false;
            }
            zH = zE1110 | z9 | i0Var.h(z7);
            objU2 = i0Var.U();
            if (zH) {
                if (i16 <= 0) {
                    iS = 0;
                } else if (z5) {
                    iS = kotlin.math.c.b(i16 * 0.6f);
                } else if (z7) {
                    iS = i16;
                } else {
                    iS = i16;
                }
                objU2 = Integer.valueOf(iS);
                i0Var.t0(objU2);
            } else {
                if (i16 <= 0) {
                    iS = 0;
                } else if (z5) {
                    iS = kotlin.math.c.b(i16 * 0.6f);
                } else if (z7) {
                    iS = i16;
                } else {
                    iS = i16;
                }
                objU2 = Integer.valueOf(iS);
                i0Var.t0(objU2);
            }
            iIntValue = ((Number) objU2).intValue();
            i0Var.s(false);
            nVar = n.b;
            if (1 <= iIntValue) {
                qVarE = n2.e(nVar, 1.0f);
            } else {
                qVarE = n2.e(nVar, 1.0f);
            }
            i0Var.j0(1956905490);
            fN0 = dVar1110.n0(((Resources) i0Var.k(AndroidCompositionLocals_androidKt.f7933c)).getDisplayMetrics().heightPixels);
            i0Var.s(false);
            i0Var.j0(1849434622);
            objU3 = i0Var.U();
            if (objU3 == w0Var) {
                objU3 = androidx.compose.animation.core.c.a(fN0);
                i0Var.t0(objU3);
            }
            bVar = (androidx.compose.animation.core.b) objU3;
            i0Var.s(false);
            Unit unit1110 = Unit.f87273a;
            i0Var.j0(-1633490746);
            zH2 = i0Var.h(z8) | i0Var.i(bVar);
            objU4 = i0Var.U();
            if (zH2) {
                objU4 = new DlsHalfCard$DlsHalfCard$1$1(bVar, null, z8);
                i0Var.t0(objU4);
            } else {
                objU4 = new DlsHalfCard$DlsHalfCard$1$1(bVar, null, z8);
                i0Var.t0(objU4);
            }
            i0Var.s(false);
            androidx.compose.runtime.j.g(i0Var, unit1110, (Function2) objU4);
            i0Var.j0(5004770);
            i17 = i12 & 458752;
            if (i17 == 131072) {
                z10 = true;
            } else {
                z10 = false;
            }
            objU5 = i0Var.U();
            if (z10) {
                objU5 = new in.swiggy.android.composer.feature.voiceSearch.ui.f(5, function1);
                i0Var.t0(objU5);
            } else {
                objU5 = new in.swiggy.android.composer.feature.voiceSearch.ui.f(5, function1);
                i0Var.t0(objU5);
            }
            i0Var.s(false);
            coil3.svg.internal.a.a(false, (Function0) objU5, i0Var, 0, 1);
            k0 k0Var1110 = n2.f3607c;
            i0Var.j0(-1633490746);
            if ((i12 & 3670016) == 1048576) {
                z11 = true;
            } else {
                z11 = false;
            }
            if (i17 == 131072) {
                z12 = true;
            } else {
                z12 = false;
            }
            z13 = z11 | z12;
            objU6 = i0Var.U();
            if (z13) {
                objU6 = new in.swiggy.android.composer.feature.voiceSearch.ui.f(6, function1);
                i0Var.t0(objU6);
            } else {
                objU6 = new in.swiggy.android.composer.feature.voiceSearch.ui.f(6, function1);
                i0Var.t0(objU6);
            }
            i0Var.s(false);
            q qVarI1110 = p.i(k0Var1110, lVar1112, null, false, null, null, (Function0) objU6, 28);
            u0 u0Var1110 = androidx.compose.ui.graphics.i0.b;
            q qVarD111111111117 = p.d(qVarI1110, jC, u0Var1110);
            eVar = androidx.compose.ui.b.n;
            boolean z11111116 = z8;
            long j1113 = jC;
            a0 a0VarA1110 = z.a(androidx.compose.foundation.layout.k.f3588d, eVar, i0Var, 54);
            iHashCode = Long.hashCode(i0Var.T);
            androidx.compose.runtime.internal.k kVarM111111118 = i0Var.m();
            q qVarD111111111118 = androidx.compose.ui.j.d(i0Var, qVarD111111111117);
            androidx.compose.ui.node.g.N0.getClass();
            boolean z11111117 = z5;
            function2 = androidx.compose.ui.node.f.b;
            i0Var.n0();
            boolean z2119 = z4;
            if (i0Var.S) {
                i0Var.l(function2);
            } else {
                i0Var.w0();
            }
            Function2 function1111111111111113 = androidx.compose.ui.node.f.f7797g;
            androidx.compose.runtime.j.r(i0Var, a0VarA1110, function1111111111111113);
            function3 = androidx.compose.ui.node.f.f7796f;
            androidx.compose.runtime.j.r(i0Var, kVarM111111118, function3);
            function4 = androidx.compose.ui.node.f.f7800j;
            if (i0Var.S) {
                function5 = function3;
                if (!Intrinsics.e(i0Var.U(), Integer.valueOf(iHashCode))) {
                }
                Function2 function1111111111111114 = androidx.compose.ui.node.f.f7794d;
                androidx.compose.runtime.j.r(i0Var, qVarD111111111118, function1111111111111114);
                n1.a(i0Var, n2.c(n2.e(nVar, 1.0f), 1.0f - f1111116));
                i0Var.j0(901425148);
                if (z6) {
                    i0Var.j0(5004770);
                    if (i17 == 131072) {
                        z17 = true;
                    } else {
                        z17 = false;
                    }
                    objU9 = i0Var.U();
                    if (z17) {
                        objU9 = new in.swiggy.android.composer.feature.voiceSearch.ui.f(7, function1);
                        i0Var.t0(objU9);
                    } else {
                        objU9 = new in.swiggy.android.composer.feature.voiceSearch.ui.f(7, function1);
                        i0Var.t0(objU9);
                    }
                    Function0 function1111111111111115 = (Function0) objU9;
                    i0Var.s(false);
                    b1 b1Var111119 = new b1(eVar);
                    i0Var.j0(5004770);
                    zI2 = i0Var.i(bVar);
                    objU10 = i0Var.U();
                    if (zI2) {
                        objU10 = new in.swiggy.android.compose.search.result.overlays.g(bVar, 5);
                        i0Var.t0(objU10);
                    } else {
                        objU10 = new in.swiggy.android.compose.search.result.overlays.g(bVar, 5);
                        i0Var.t0(objU10);
                    }
                    i0Var.s(false);
                    f0.h(function1111111111111115, p.d(n2.o(androidx.compose.foundation.layout.k.o(n1.f(b1Var111119, (Function1) objU10), in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, kotlin.jvm.internal.m.j(i0Var, in.swiggy.android.dls.h.spacing_medium), 7), 44.0f), androidx.compose.ui.graphics.a0.f7014j, androidx.compose.foundation.shape.g.f4514a), false, b.f43994a, i0Var, 24576, 12);
                }
                i0Var.s(false);
                i0Var.j0(5004770);
                zI = i0Var.i(bVar);
                objU7 = i0Var.U();
                if (zI) {
                    objU7 = new in.swiggy.android.compose.search.result.overlays.g(bVar, 6);
                    i0Var.t0(objU7);
                } else {
                    objU7 = new in.swiggy.android.compose.search.result.overlays.g(bVar, 6);
                    i0Var.t0(objU7);
                }
                i0Var.s(false);
                q qVarThen111119 = n1.f(nVar, (Function1) objU7).then(qVarE);
                i0Var.j0(1849434622);
                objU8 = i0Var.U();
                if (objU8 == w0Var) {
                    objU8 = new in.swiggy.android.discovery.utils.cache.c(21);
                    i0Var.t0(objU8);
                }
                i0Var.s(false);
                q qVarK111119 = androidx.compose.foundation.layout.z2.k(androidx.compose.foundation.layout.k.o(p.d(androidx.compose.ui.draw.n.a(p.i(qVarThen111119, lVar1112, null, false, null, null, (Function0) objU8, 28), androidx.compose.foundation.shape.g.d(24.0f, 24.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 12)), androidx.compose.ui.graphics.a0.f7009e, u0Var1110), in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, f1111117, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 13));
                z0 z0VarD111119 = r.d(androidx.compose.ui.b.f6879a, false);
                iHashCode2 = Long.hashCode(i0Var.T);
                androidx.compose.runtime.internal.k kVarM111111119 = i0Var.m();
                q qVarD111111111119 = androidx.compose.ui.j.d(i0Var, qVarK111119);
                i0Var.n0();
                if (i0Var.S) {
                    i0Var.l(function2);
                } else {
                    i0Var.w0();
                }
                androidx.compose.runtime.j.r(i0Var, z0VarD111119, function1111111111111113);
                androidx.compose.runtime.j.r(i0Var, kVarM111111119, function5);
                if (i0Var.S) {
                    w.A(iHashCode2, i0Var, iHashCode2, function4);
                } else {
                    w.A(iHashCode2, i0Var, iHashCode2, function4);
                }
                androidx.compose.runtime.j.r(i0Var, qVarD111111111119, function1111111111111114);
                androidx.compose.runtime.internal.f fVar1111112 = fVar;
                fVar1111112.invoke(androidx.compose.foundation.layout.w.f3660a, Boolean.valueOf(z11111116), i0Var, Integer.valueOf(6 | ((i12 >> 18) & 896)));
                z14 = true;
                i0Var.s(true);
                i0Var.s(true);
                function6 = function1;
                qVar2 = nVar;
                f6 = f1111116;
                f7 = f1111117;
                j3 = j1113;
                z15 = z11111117;
                z16 = z2119;
                fVar2 = fVar1111112;
            } else {
                function5 = function3;
            }
            w.A(iHashCode, i0Var, iHashCode, function4);
            Function2 function1111111111111116 = androidx.compose.ui.node.f.f7794d;
            androidx.compose.runtime.j.r(i0Var, qVarD111111111118, function1111111111111116);
            n1.a(i0Var, n2.c(n2.e(nVar, 1.0f), 1.0f - f1111116));
            i0Var.j0(901425148);
            if (z6) {
                i0Var.j0(5004770);
                if (i17 == 131072) {
                    z17 = true;
                } else {
                    z17 = false;
                }
                objU9 = i0Var.U();
                if (z17) {
                    objU9 = new in.swiggy.android.composer.feature.voiceSearch.ui.f(7, function1);
                    i0Var.t0(objU9);
                } else {
                    objU9 = new in.swiggy.android.composer.feature.voiceSearch.ui.f(7, function1);
                    i0Var.t0(objU9);
                }
                Function0 function1111111111111117 = (Function0) objU9;
                i0Var.s(false);
                b1 b1Var1111110 = new b1(eVar);
                i0Var.j0(5004770);
                zI2 = i0Var.i(bVar);
                objU10 = i0Var.U();
                if (zI2) {
                    objU10 = new in.swiggy.android.compose.search.result.overlays.g(bVar, 5);
                    i0Var.t0(objU10);
                } else {
                    objU10 = new in.swiggy.android.compose.search.result.overlays.g(bVar, 5);
                    i0Var.t0(objU10);
                }
                i0Var.s(false);
                f0.h(function1111111111111117, p.d(n2.o(androidx.compose.foundation.layout.k.o(n1.f(b1Var1111110, (Function1) objU10), in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, kotlin.jvm.internal.m.j(i0Var, in.swiggy.android.dls.h.spacing_medium), 7), 44.0f), androidx.compose.ui.graphics.a0.f7014j, androidx.compose.foundation.shape.g.f4514a), false, b.f43994a, i0Var, 24576, 12);
            }
            i0Var.s(false);
            i0Var.j0(5004770);
            zI = i0Var.i(bVar);
            objU7 = i0Var.U();
            if (zI) {
                objU7 = new in.swiggy.android.compose.search.result.overlays.g(bVar, 6);
                i0Var.t0(objU7);
            } else {
                objU7 = new in.swiggy.android.compose.search.result.overlays.g(bVar, 6);
                i0Var.t0(objU7);
            }
            i0Var.s(false);
            q qVarThen1111110 = n1.f(nVar, (Function1) objU7).then(qVarE);
            i0Var.j0(1849434622);
            objU8 = i0Var.U();
            if (objU8 == w0Var) {
                objU8 = new in.swiggy.android.discovery.utils.cache.c(21);
                i0Var.t0(objU8);
            }
            i0Var.s(false);
            q qVarK1111110 = androidx.compose.foundation.layout.z2.k(androidx.compose.foundation.layout.k.o(p.d(androidx.compose.ui.draw.n.a(p.i(qVarThen1111110, lVar1112, null, false, null, null, (Function0) objU8, 28), androidx.compose.foundation.shape.g.d(24.0f, 24.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 12)), androidx.compose.ui.graphics.a0.f7009e, u0Var1110), in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, f1111117, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 13));
            z0 z0VarD1111110 = r.d(androidx.compose.ui.b.f6879a, false);
            iHashCode2 = Long.hashCode(i0Var.T);
            androidx.compose.runtime.internal.k kVarM1111111110 = i0Var.m();
            q qVarD1111111111110 = androidx.compose.ui.j.d(i0Var, qVarK1111110);
            i0Var.n0();
            if (i0Var.S) {
                i0Var.l(function2);
            } else {
                i0Var.w0();
            }
            androidx.compose.runtime.j.r(i0Var, z0VarD1111110, function1111111111111113);
            androidx.compose.runtime.j.r(i0Var, kVarM1111111110, function5);
            if (i0Var.S) {
                w.A(iHashCode2, i0Var, iHashCode2, function4);
            } else {
                w.A(iHashCode2, i0Var, iHashCode2, function4);
            }
            androidx.compose.runtime.j.r(i0Var, qVarD1111111111110, function1111111111111116);
            androidx.compose.runtime.internal.f fVar1111113 = fVar;
            fVar1111113.invoke(androidx.compose.foundation.layout.w.f3660a, Boolean.valueOf(z11111116), i0Var, Integer.valueOf(6 | ((i12 >> 18) & 896)));
            z14 = true;
            i0Var.s(true);
            i0Var.s(true);
            function6 = function1;
            qVar2 = nVar;
            f6 = f1111116;
            f7 = f1111117;
            j3 = j1113;
            z15 = z11111117;
            z16 = z2119;
            fVar2 = fVar1111113;
        } else {
            if (i20 != 0) {
                f4 = 0.8f;
            }
            if (i4 != 0) {
                jC = androidx.compose.ui.graphics.i0.c(3003121664L);
            }
            if (i6 != 0) {
                f5 = 24.0f;
            }
            if (i8 != 0) {
                z4 = true;
            }
            if (i10 != 0) {
                function1 = null;
            }
            if (i14 != 0) {
                z5 = false;
            } else {
                z5 = z3;
            }
            i0Var.j0(1849434622);
            objU = i0Var.U();
            w0Var = androidx.compose.runtime.l.f6605a;
            if (objU == w0Var) {
                objU = androidx.camera.camera2.internal.l.e(i0Var);
            }
            androidx.compose.foundation.interaction.l lVar1113 = (androidx.compose.foundation.interaction.l) objU;
            i0Var.s(false);
            if (function1 != null) {
                z6 = true;
            } else {
                z6 = false;
            }
            z2 z2Var1111 = AndroidCompositionLocals_androidKt.b;
            applicationContext = ((Context) i0Var.k(z2Var1111)).getApplicationContext();
            if (applicationContext instanceof l) {
                lVar = (l) applicationContext;
            } else {
                lVar = null;
            }
            if (lVar != null) {
                aVar = ((CommonAppApplication) lVar).v;
                if (aVar == null) {
                    Intrinsics.l("remoteConfig");
                    throw null;
                }
                zA = ((in.swiggy.android.config.c) ((in.swiggy.android.commoninterfaces.e) aVar.get())).a("enable_dls_halfcard_compose", false);
            } else {
                zA = false;
            }
            applicationContext2 = ((Context) i0Var.k(z2Var1111)).getApplicationContext();
            if (applicationContext2 instanceof l) {
                lVar2 = (l) applicationContext2;
            } else {
                lVar2 = null;
            }
            if (lVar2 != null) {
                z7 = true;
            } else {
                z7 = false;
            }
            if (zA) {
                z8 = false;
            } else {
                z8 = false;
            }
            float fJ1111 = kotlin.jvm.internal.m.j(i0Var, in.swiggy.android.dls.h.half_card_max_width);
            androidx.compose.ui.unit.d dVar1111 = (androidx.compose.ui.unit.d) i0Var.k(i1.f8066h);
            float f1111118 = f4;
            v1Var = (v1) ((v2) i0Var.k(i1.u));
            float f1111119 = f5;
            if (v1Var.b == null) {
                function7 = v1Var.f8150a;
                if (function7 != null) {
                    k1Var = k1.f8076c;
                } else {
                    k1Var = k1.f8076c;
                }
                v1Var.b = t.p(k1Var);
                v1Var.f8150a = null;
            }
            h1 h1Var1111 = v1Var.b;
            h1Var1111.getClass();
            i16 = (int) (((k1) ((w2) h1Var1111).getValue()).f8077a >> 32);
            iS = dVar1111.S(fJ1111);
            i0Var.j0(-1224400529);
            boolean zE1111 = i0Var.e(i16) | i0Var.e(iS);
            if ((i12 & 29360128) == 8388608) {
                z9 = true;
            } else {
                z9 = false;
            }
            zH = zE1111 | z9 | i0Var.h(z7);
            objU2 = i0Var.U();
            if (zH) {
                if (i16 <= 0) {
                    iS = 0;
                } else if (z5) {
                    iS = kotlin.math.c.b(i16 * 0.6f);
                } else if (z7) {
                    iS = i16;
                } else {
                    iS = i16;
                }
                objU2 = Integer.valueOf(iS);
                i0Var.t0(objU2);
            } else {
                if (i16 <= 0) {
                    iS = 0;
                } else if (z5) {
                    iS = kotlin.math.c.b(i16 * 0.6f);
                } else if (z7) {
                    iS = i16;
                } else {
                    iS = i16;
                }
                objU2 = Integer.valueOf(iS);
                i0Var.t0(objU2);
            }
            iIntValue = ((Number) objU2).intValue();
            i0Var.s(false);
            nVar = n.b;
            if (1 <= iIntValue) {
                qVarE = n2.e(nVar, 1.0f);
            } else {
                qVarE = n2.e(nVar, 1.0f);
            }
            i0Var.j0(1956905490);
            fN0 = dVar1111.n0(((Resources) i0Var.k(AndroidCompositionLocals_androidKt.f7933c)).getDisplayMetrics().heightPixels);
            i0Var.s(false);
            i0Var.j0(1849434622);
            objU3 = i0Var.U();
            if (objU3 == w0Var) {
                objU3 = androidx.compose.animation.core.c.a(fN0);
                i0Var.t0(objU3);
            }
            bVar = (androidx.compose.animation.core.b) objU3;
            i0Var.s(false);
            Unit unit1111 = Unit.f87273a;
            i0Var.j0(-1633490746);
            zH2 = i0Var.h(z8) | i0Var.i(bVar);
            objU4 = i0Var.U();
            if (zH2) {
                objU4 = new DlsHalfCard$DlsHalfCard$1$1(bVar, null, z8);
                i0Var.t0(objU4);
            } else {
                objU4 = new DlsHalfCard$DlsHalfCard$1$1(bVar, null, z8);
                i0Var.t0(objU4);
            }
            i0Var.s(false);
            androidx.compose.runtime.j.g(i0Var, unit1111, (Function2) objU4);
            i0Var.j0(5004770);
            i17 = i12 & 458752;
            if (i17 == 131072) {
                z10 = true;
            } else {
                z10 = false;
            }
            objU5 = i0Var.U();
            if (z10) {
                objU5 = new in.swiggy.android.composer.feature.voiceSearch.ui.f(5, function1);
                i0Var.t0(objU5);
            } else {
                objU5 = new in.swiggy.android.composer.feature.voiceSearch.ui.f(5, function1);
                i0Var.t0(objU5);
            }
            i0Var.s(false);
            coil3.svg.internal.a.a(false, (Function0) objU5, i0Var, 0, 1);
            k0 k0Var1111 = n2.f3607c;
            i0Var.j0(-1633490746);
            if ((i12 & 3670016) == 1048576) {
                z11 = true;
            } else {
                z11 = false;
            }
            if (i17 == 131072) {
                z12 = true;
            } else {
                z12 = false;
            }
            z13 = z11 | z12;
            objU6 = i0Var.U();
            if (z13) {
                objU6 = new in.swiggy.android.composer.feature.voiceSearch.ui.f(6, function1);
                i0Var.t0(objU6);
            } else {
                objU6 = new in.swiggy.android.composer.feature.voiceSearch.ui.f(6, function1);
                i0Var.t0(objU6);
            }
            i0Var.s(false);
            q qVarI1111 = p.i(k0Var1111, lVar1113, null, false, null, null, (Function0) objU6, 28);
            u0 u0Var1111 = androidx.compose.ui.graphics.i0.b;
            q qVarD1111111111111 = p.d(qVarI1111, jC, u0Var1111);
            eVar = androidx.compose.ui.b.n;
            boolean z11111118 = z8;
            long j1114 = jC;
            a0 a0VarA1111 = z.a(androidx.compose.foundation.layout.k.f3588d, eVar, i0Var, 54);
            iHashCode = Long.hashCode(i0Var.T);
            androidx.compose.runtime.internal.k kVarM1111111111 = i0Var.m();
            q qVarD1111111111112 = androidx.compose.ui.j.d(i0Var, qVarD1111111111111);
            androidx.compose.ui.node.g.N0.getClass();
            boolean z11111119 = z5;
            function2 = androidx.compose.ui.node.f.b;
            i0Var.n0();
            boolean z21110 = z4;
            if (i0Var.S) {
                i0Var.l(function2);
            } else {
                i0Var.w0();
            }
            Function2 function1111111111111118 = androidx.compose.ui.node.f.f7797g;
            androidx.compose.runtime.j.r(i0Var, a0VarA1111, function1111111111111118);
            function3 = androidx.compose.ui.node.f.f7796f;
            androidx.compose.runtime.j.r(i0Var, kVarM1111111111, function3);
            function4 = androidx.compose.ui.node.f.f7800j;
            if (i0Var.S) {
                function5 = function3;
                if (!Intrinsics.e(i0Var.U(), Integer.valueOf(iHashCode))) {
                }
                Function2 function1111111111111119 = androidx.compose.ui.node.f.f7794d;
                androidx.compose.runtime.j.r(i0Var, qVarD1111111111112, function1111111111111119);
                n1.a(i0Var, n2.c(n2.e(nVar, 1.0f), 1.0f - f1111118));
                i0Var.j0(901425148);
                if (z6) {
                    i0Var.j0(5004770);
                    if (i17 == 131072) {
                        z17 = true;
                    } else {
                        z17 = false;
                    }
                    objU9 = i0Var.U();
                    if (z17) {
                        objU9 = new in.swiggy.android.composer.feature.voiceSearch.ui.f(7, function1);
                        i0Var.t0(objU9);
                    } else {
                        objU9 = new in.swiggy.android.composer.feature.voiceSearch.ui.f(7, function1);
                        i0Var.t0(objU9);
                    }
                    Function0 function11111111111111110 = (Function0) objU9;
                    i0Var.s(false);
                    b1 b1Var1111111 = new b1(eVar);
                    i0Var.j0(5004770);
                    zI2 = i0Var.i(bVar);
                    objU10 = i0Var.U();
                    if (zI2) {
                        objU10 = new in.swiggy.android.compose.search.result.overlays.g(bVar, 5);
                        i0Var.t0(objU10);
                    } else {
                        objU10 = new in.swiggy.android.compose.search.result.overlays.g(bVar, 5);
                        i0Var.t0(objU10);
                    }
                    i0Var.s(false);
                    f0.h(function11111111111111110, p.d(n2.o(androidx.compose.foundation.layout.k.o(n1.f(b1Var1111111, (Function1) objU10), in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, kotlin.jvm.internal.m.j(i0Var, in.swiggy.android.dls.h.spacing_medium), 7), 44.0f), androidx.compose.ui.graphics.a0.f7014j, androidx.compose.foundation.shape.g.f4514a), false, b.f43994a, i0Var, 24576, 12);
                }
                i0Var.s(false);
                i0Var.j0(5004770);
                zI = i0Var.i(bVar);
                objU7 = i0Var.U();
                if (zI) {
                    objU7 = new in.swiggy.android.compose.search.result.overlays.g(bVar, 6);
                    i0Var.t0(objU7);
                } else {
                    objU7 = new in.swiggy.android.compose.search.result.overlays.g(bVar, 6);
                    i0Var.t0(objU7);
                }
                i0Var.s(false);
                q qVarThen1111111 = n1.f(nVar, (Function1) objU7).then(qVarE);
                i0Var.j0(1849434622);
                objU8 = i0Var.U();
                if (objU8 == w0Var) {
                    objU8 = new in.swiggy.android.discovery.utils.cache.c(21);
                    i0Var.t0(objU8);
                }
                i0Var.s(false);
                q qVarK1111111 = androidx.compose.foundation.layout.z2.k(androidx.compose.foundation.layout.k.o(p.d(androidx.compose.ui.draw.n.a(p.i(qVarThen1111111, lVar1113, null, false, null, null, (Function0) objU8, 28), androidx.compose.foundation.shape.g.d(24.0f, 24.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 12)), androidx.compose.ui.graphics.a0.f7009e, u0Var1111), in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, f1111119, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 13));
                z0 z0VarD1111111 = r.d(androidx.compose.ui.b.f6879a, false);
                iHashCode2 = Long.hashCode(i0Var.T);
                androidx.compose.runtime.internal.k kVarM1111111112 = i0Var.m();
                q qVarD1111111111113 = androidx.compose.ui.j.d(i0Var, qVarK1111111);
                i0Var.n0();
                if (i0Var.S) {
                    i0Var.l(function2);
                } else {
                    i0Var.w0();
                }
                androidx.compose.runtime.j.r(i0Var, z0VarD1111111, function1111111111111118);
                androidx.compose.runtime.j.r(i0Var, kVarM1111111112, function5);
                if (i0Var.S) {
                    w.A(iHashCode2, i0Var, iHashCode2, function4);
                } else {
                    w.A(iHashCode2, i0Var, iHashCode2, function4);
                }
                androidx.compose.runtime.j.r(i0Var, qVarD1111111111113, function1111111111111119);
                androidx.compose.runtime.internal.f fVar1111114 = fVar;
                fVar1111114.invoke(androidx.compose.foundation.layout.w.f3660a, Boolean.valueOf(z11111118), i0Var, Integer.valueOf(6 | ((i12 >> 18) & 896)));
                z14 = true;
                i0Var.s(true);
                i0Var.s(true);
                function6 = function1;
                qVar2 = nVar;
                f6 = f1111118;
                f7 = f1111119;
                j3 = j1114;
                z15 = z11111119;
                z16 = z21110;
                fVar2 = fVar1111114;
            } else {
                function5 = function3;
            }
            w.A(iHashCode, i0Var, iHashCode, function4);
            Function2 function11111111111111111 = androidx.compose.ui.node.f.f7794d;
            androidx.compose.runtime.j.r(i0Var, qVarD1111111111112, function11111111111111111);
            n1.a(i0Var, n2.c(n2.e(nVar, 1.0f), 1.0f - f1111118));
            i0Var.j0(901425148);
            if (z6) {
                i0Var.j0(5004770);
                if (i17 == 131072) {
                    z17 = true;
                } else {
                    z17 = false;
                }
                objU9 = i0Var.U();
                if (z17) {
                    objU9 = new in.swiggy.android.composer.feature.voiceSearch.ui.f(7, function1);
                    i0Var.t0(objU9);
                } else {
                    objU9 = new in.swiggy.android.composer.feature.voiceSearch.ui.f(7, function1);
                    i0Var.t0(objU9);
                }
                Function0 function11111111111111112 = (Function0) objU9;
                i0Var.s(false);
                b1 b1Var1111112 = new b1(eVar);
                i0Var.j0(5004770);
                zI2 = i0Var.i(bVar);
                objU10 = i0Var.U();
                if (zI2) {
                    objU10 = new in.swiggy.android.compose.search.result.overlays.g(bVar, 5);
                    i0Var.t0(objU10);
                } else {
                    objU10 = new in.swiggy.android.compose.search.result.overlays.g(bVar, 5);
                    i0Var.t0(objU10);
                }
                i0Var.s(false);
                f0.h(function11111111111111112, p.d(n2.o(androidx.compose.foundation.layout.k.o(n1.f(b1Var1111112, (Function1) objU10), in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, kotlin.jvm.internal.m.j(i0Var, in.swiggy.android.dls.h.spacing_medium), 7), 44.0f), androidx.compose.ui.graphics.a0.f7014j, androidx.compose.foundation.shape.g.f4514a), false, b.f43994a, i0Var, 24576, 12);
            }
            i0Var.s(false);
            i0Var.j0(5004770);
            zI = i0Var.i(bVar);
            objU7 = i0Var.U();
            if (zI) {
                objU7 = new in.swiggy.android.compose.search.result.overlays.g(bVar, 6);
                i0Var.t0(objU7);
            } else {
                objU7 = new in.swiggy.android.compose.search.result.overlays.g(bVar, 6);
                i0Var.t0(objU7);
            }
            i0Var.s(false);
            q qVarThen1111112 = n1.f(nVar, (Function1) objU7).then(qVarE);
            i0Var.j0(1849434622);
            objU8 = i0Var.U();
            if (objU8 == w0Var) {
                objU8 = new in.swiggy.android.discovery.utils.cache.c(21);
                i0Var.t0(objU8);
            }
            i0Var.s(false);
            q qVarK1111112 = androidx.compose.foundation.layout.z2.k(androidx.compose.foundation.layout.k.o(p.d(androidx.compose.ui.draw.n.a(p.i(qVarThen1111112, lVar1113, null, false, null, null, (Function0) objU8, 28), androidx.compose.foundation.shape.g.d(24.0f, 24.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 12)), androidx.compose.ui.graphics.a0.f7009e, u0Var1111), in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, f1111119, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 13));
            z0 z0VarD1111112 = r.d(androidx.compose.ui.b.f6879a, false);
            iHashCode2 = Long.hashCode(i0Var.T);
            androidx.compose.runtime.internal.k kVarM1111111113 = i0Var.m();
            q qVarD1111111111114 = androidx.compose.ui.j.d(i0Var, qVarK1111112);
            i0Var.n0();
            if (i0Var.S) {
                i0Var.l(function2);
            } else {
                i0Var.w0();
            }
            androidx.compose.runtime.j.r(i0Var, z0VarD1111112, function1111111111111118);
            androidx.compose.runtime.j.r(i0Var, kVarM1111111113, function5);
            if (i0Var.S) {
                w.A(iHashCode2, i0Var, iHashCode2, function4);
            } else {
                w.A(iHashCode2, i0Var, iHashCode2, function4);
            }
            androidx.compose.runtime.j.r(i0Var, qVarD1111111111114, function11111111111111111);
            androidx.compose.runtime.internal.f fVar1111115 = fVar;
            fVar1111115.invoke(androidx.compose.foundation.layout.w.f3660a, Boolean.valueOf(z11111118), i0Var, Integer.valueOf(6 | ((i12 >> 18) & 896)));
            z14 = true;
            i0Var.s(true);
            i0Var.s(true);
            function6 = function1;
            qVar2 = nVar;
            f6 = f1111118;
            f7 = f1111119;
            j3 = j1114;
            z15 = z11111119;
            z16 = z21110;
            fVar2 = fVar1111115;
        }
        y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new Function2() { // from class: in.swiggy.android.dls.bottomhalfcards.g
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    h.a(qVar2, f6, j3, f7, z16, function6, z14, z15, fVar2, (m) obj, androidx.compose.runtime.j.t(i2 | 1), i3);
                    return Unit.f87273a;
                }
            };
        }
    }
}
