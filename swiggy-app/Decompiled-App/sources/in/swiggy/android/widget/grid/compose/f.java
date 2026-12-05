package in.swiggy.android.widget.grid.compose;

import androidx.compose.animation.core.u1;
import androidx.compose.animation.core.v1;
import androidx.compose.animation.core.x1;
import androidx.compose.foundation.layout.g2;
import androidx.compose.foundation.layout.i2;
import androidx.compose.foundation.layout.j2;
import androidx.compose.foundation.layout.n2;
import androidx.compose.foundation.layout.v2;
import androidx.compose.foundation.layout.y2;
import androidx.compose.material.q5;
import androidx.compose.runtime.w1;
import androidx.compose.runtime.w2;
import androidx.compose.runtime.y1;
import androidx.compose.runtime.z2;
import com.google.firebase.sessions.settings.RemoteSettings;
import com.google.mlkit.common.MlKitException;
import com.google.mlkit.vision.barcode.common.Barcode;
import com.newrelic.agent.android.util.Streams;
import in.swiggy.android.dls.icon.IconColor;
import in.swiggy.android.dls.textview.TextColor;
import in.swiggy.android.dls.textview.TextStyleV2;
import in.swiggy.android.dls.theme.ThemeColorMode;
import in.swiggy.android.widget.compose.kit.ComposeItemTheme;
import in.swiggy.android.widget.compose.kit.c2;
import in.swiggy.android.widget.compose.kit.e2;
import in.swiggy.android.widget.compose.kit.f2;
import in.swiggy.android.widget.compose.kit.h2;
import in.swiggy.android.widget.compose.kit.k2;
import in.swiggy.android.widget.compose.kit.l2;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.WeakHashMap;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes8.dex */
public abstract class f {
    public static final void a(int i2, b bVar, androidx.compose.ui.q qVar, androidx.compose.runtime.m mVar, int i3, int i4) {
        androidx.compose.ui.q qVar2;
        int i5;
        androidx.compose.ui.q qVar3;
        Object dotIndicatorKt$DotIndicator$1$1;
        androidx.compose.foundation.lazy.d0 d0Var;
        androidx.compose.runtime.w0 w0Var;
        final int i6;
        final b bVar2;
        float f2;
        androidx.compose.runtime.i0 i0Var = (androidx.compose.runtime.i0) mVar;
        i0Var.l0(1895207753);
        int i7 = i3 | (i0Var.e(i2) ? 4 : 2) | (i0Var.i(bVar) ? 32 : 16);
        int i8 = i4 & 4;
        if (i8 != 0) {
            i5 = i7 | 384;
            qVar2 = qVar;
        } else {
            qVar2 = qVar;
            i5 = i7 | (i0Var.g(qVar2) ? 256 : 128);
        }
        if (i0Var.Z(i5 & 1, (i5 & 147) != 146)) {
            androidx.compose.ui.q qVarS = androidx.compose.ui.n.b;
            androidx.compose.ui.q qVar4 = i8 != 0 ? qVarS : qVar2;
            androidx.compose.foundation.lazy.d0 d0VarA = androidx.compose.foundation.lazy.g0.a(0, 0, i0Var, 3);
            int i9 = bVar.f71488a;
            boolean z = bVar.f71498l;
            int i10 = bVar.b;
            float f3 = bVar.f71493g.f71477a;
            boolean z2 = bVar.f71490d;
            boolean zE = i0Var.e(i9);
            Object objU = i0Var.U();
            androidx.compose.runtime.w0 w0Var2 = androidx.compose.runtime.l.f6605a;
            if (zE || objU == w0Var2) {
                objU = androidx.compose.runtime.t.p(0);
                i0Var.t0(objU);
            }
            androidx.compose.runtime.h1 h1Var = (androidx.compose.runtime.h1) objU;
            float fL0 = ((androidx.compose.ui.unit.d) i0Var.k(androidx.compose.ui.platform.i1.f8066h)).l0();
            i0Var.j0(1076531830);
            in.swiggy.android.dls.compose.theme.g0 g0Var = (in.swiggy.android.dls.compose.theme.g0) i0Var.k(in.swiggy.android.dls.compose.theme.l0.f44793a);
            int i11 = i5;
            i0Var.s(false);
            androidx.compose.ui.text.b1 b1Var = g0Var.s;
            long jF0 = com.google.android.gms.dynamite.f.F0(4294967296L, bVar.f71491e);
            androidx.compose.ui.graphics.a0 a0VarE0 = com.payu.otpparser.d.e0(bVar.f71492f);
            final androidx.compose.ui.text.b1 b1VarB = androidx.compose.ui.text.b1.b(b1Var, a0VarE0 != null ? a0VarE0.f7017a : androidx.compose.ui.graphics.a0.f7009e, jF0, null, null, 0L, 0, 0L, null, null, 16777212);
            boolean zE2 = i0Var.e(i9) | i0Var.h(z2) | i0Var.g(b1VarB) | i0Var.d(fL0);
            Object objU2 = i0Var.U();
            if (zE2 || objU2 == w0Var2) {
                objU2 = Float.valueOf(z2 ? f3 * 2.0f : f3);
                i0Var.t0(objU2);
            }
            final float fFloatValue = ((Number) objU2).floatValue();
            int iIntValue = (i2 < 0 || i2 >= i9) ? ((Number) h1Var.getValue()).intValue() : i2;
            Object[] objArr = {Integer.valueOf(iIntValue), Float.valueOf(fFloatValue), Integer.valueOf(i9), Integer.valueOf(i10)};
            int i12 = i11 & 112;
            boolean zG = i0Var.g(h1Var) | i0Var.e(iIntValue) | (i12 == 32 || i0Var.i(bVar)) | i0Var.g(d0VarA);
            Object objU3 = i0Var.U();
            if (zG || objU3 == w0Var2) {
                d0Var = d0VarA;
                w0Var = w0Var2;
                i6 = iIntValue;
                dotIndicatorKt$DotIndicator$1$1 = new DotIndicatorKt$DotIndicator$1$1(h1Var, i6, bVar, d0Var, null);
                bVar2 = bVar;
                i0Var.t0(dotIndicatorKt$DotIndicator$1$1);
            } else {
                bVar2 = bVar;
                dotIndicatorKt$DotIndicator$1$1 = objU3;
                d0Var = d0VarA;
                i6 = iIntValue;
                w0Var = w0Var2;
            }
            androidx.compose.runtime.j.j(objArr, (Function2) dotIndicatorKt$DotIndicator$1$1, i0Var);
            if (z == 0) {
                f2 = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
            } else {
                int i13 = r35 - 3;
                int i14 = i13 / 2;
                int i15 = i13 - i14;
                int i16 = (i9 - i6) - 1;
                if (i14 > i6 || i15 > i16) {
                    if (i14 > i6 && i15 <= i16) {
                        i15 = i13 - i6;
                        i14 = i6;
                    } else if (i15 <= i16 || i14 > i6) {
                        i15 = 0;
                        i14 = 0;
                    } else {
                        i14 = i13 - i16;
                        i15 = i16;
                    }
                }
                f2 = ((((int) ((bVar2.f71489c / 2.0f) * fL0)) / fL0) * i10 * 2.0f) + ((((r35 - i14) - i15) - 1) * bVar2.f71495i.f71477a) + ((i14 + i15) * bVar2.f71494h.f71477a) + r18;
            }
            androidx.compose.foundation.lazy.d0 d0Var2 = d0Var;
            androidx.compose.ui.f fVar = androidx.compose.ui.b.f6888k;
            androidx.compose.ui.q qVarG = n2.g(qVar4, f3);
            if (z) {
                qVarS = n2.s(qVarS, f2);
            }
            androidx.compose.ui.q qVarThen = qVarG.then(qVarS);
            boolean zE3 = i0Var.e(i6) | (i12 == 32 || i0Var.i(bVar2)) | i0Var.d(r18) | i0Var.g(b1VarB);
            Object objU4 = i0Var.U();
            if (zE3 || objU4 == w0Var) {
                objU4 = new Function1() { // from class: in.swiggy.android.widget.grid.compose.c
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        androidx.compose.foundation.lazy.l lVar = (androidx.compose.foundation.lazy.l) obj;
                        lVar.getClass();
                        final b bVar3 = bVar2;
                        int i17 = bVar3.f71488a;
                        final int i18 = i6;
                        final float f4 = fFloatValue;
                        final androidx.compose.ui.text.b1 b1Var2 = b1VarB;
                        androidx.compose.foundation.lazy.l.o(lVar, i17, null, new androidx.compose.runtime.internal.f(new kotlin.jvm.functions.d() { // from class: in.swiggy.android.widget.grid.compose.d
                            @Override // kotlin.jvm.functions.d
                            public final Object invoke(Object obj2, Object obj3, Object obj4, Object obj5) {
                                DotState dotState;
                                String str;
                                int iIntValue2 = ((Integer) obj3).intValue();
                                androidx.compose.runtime.m mVar2 = (androidx.compose.runtime.m) obj4;
                                int iIntValue3 = ((Integer) obj5).intValue();
                                ((androidx.compose.foundation.lazy.d) obj2).getClass();
                                if ((iIntValue3 & 48) == 0) {
                                    iIntValue3 |= ((androidx.compose.runtime.i0) mVar2).e(iIntValue2) ? 32 : 16;
                                }
                                int i19 = 0;
                                androidx.compose.runtime.i0 i0Var2 = (androidx.compose.runtime.i0) mVar2;
                                if (i0Var2.Z(iIntValue3 & 1, (iIntValue3 & 145) != 144)) {
                                    b bVar4 = bVar3;
                                    int i20 = bVar4.b - 3;
                                    int i21 = bVar4.f71488a;
                                    int i22 = i18;
                                    int i23 = (i21 - i22) - 1;
                                    int i24 = i20 / 2;
                                    int i25 = i20 - i24;
                                    if (i24 <= i22 && i25 <= i23) {
                                        i19 = i24;
                                        i23 = i25;
                                    } else if (i24 > i22 && i25 <= i23) {
                                        i23 = i20 - i22;
                                        i19 = i22;
                                    } else if (i25 <= i23 || i24 > i22) {
                                        i23 = 0;
                                    } else {
                                        i19 = i20 - i23;
                                    }
                                    if (iIntValue2 == i22) {
                                        dotState = DotState.ACTIVE;
                                    } else if (!bVar4.f71498l) {
                                        dotState = DotState.INACTIVE_MEDIUM;
                                    } else if (iIntValue2 >= i22 || i22 - iIntValue2 > i19) {
                                        dotState = (iIntValue2 <= i22 || iIntValue2 - i22 > i23) ? DotState.INACTIVE_SMALL : DotState.INACTIVE_MEDIUM;
                                    } else {
                                        dotState = DotState.INACTIVE_MEDIUM;
                                    }
                                    DotState dotState2 = dotState;
                                    if (bVar4.f71490d) {
                                        str = (iIntValue2 + 1) + RemoteSettings.FORWARD_SLASH_STRING + i21;
                                    } else {
                                        str = "";
                                    }
                                    f.k(bVar4, str, dotState2, f4, b1Var2, i0Var2, 196616);
                                } else {
                                    i0Var2.c0();
                                }
                                return Unit.f87273a;
                            }
                        }, true, -536442595), 6);
                        return Unit.f87273a;
                    }
                };
                i0Var.t0(objU4);
            }
            androidx.compose.foundation.lazy.s.c(qVarThen, d0Var2, null, null, fVar, null, false, null, (Function1) objU4, i0Var, 12779520, 348);
            qVar3 = qVar4;
        } else {
            i0Var.c0();
            qVar3 = qVar2;
        }
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new in.swiggy.android.dls.compose.superbutton.f0(i2, bVar, qVar3, i3, i4);
        }
    }

    /* JADX WARN: Code duplicated, block: B:136:0x02fa  */
    /* JADX WARN: Code duplicated, block: B:150:0x0316  */
    /* JADX WARN: Code duplicated, block: B:152:0x0325  */
    /* JADX WARN: Code duplicated, block: B:154:0x0328  */
    /* JADX WARN: Code duplicated, block: B:156:0x032b  */
    /* JADX WARN: Code duplicated, block: B:158:0x032e  */
    /* JADX WARN: Code duplicated, block: B:161:0x0335  */
    /* JADX WARN: Code duplicated, block: B:162:0x0339  */
    /* JADX WARN: Code duplicated, block: B:163:0x033e  */
    /* JADX WARN: Code duplicated, block: B:180:0x0331 A[SYNTHETIC] */
    public static final void b(i1 i1Var, List list, boolean z, int i2, LinkedHashMap linkedHashMap, Float f2, Float f3, float f4, in.swiggy.android.widget.compose.kit.k0 k0Var, Function0 function0, androidx.compose.ui.q qVar, androidx.compose.runtime.m mVar, int i3) {
        androidx.compose.ui.q qVarS;
        int i4;
        int i5;
        ThemeColorMode themeColorMode;
        boolean z2;
        ComposeItemTheme composeItemTheme;
        androidx.compose.ui.q qVarS2;
        androidx.compose.ui.q qVarG;
        LinkedHashMap linkedHashMap2 = linkedHashMap;
        Float f5 = f2;
        Float f6 = f3;
        androidx.compose.runtime.i0 i0Var = (androidx.compose.runtime.i0) mVar;
        i0Var.l0(1504470844);
        int i6 = i3 | (i0Var.g(i1Var) ? 4 : 2) | (i0Var.i(list) ? 32 : 16) | (i0Var.h(z) ? 256 : 128) | (i0Var.e(i2) ? Barcode.FORMAT_PDF417 : 1024) | (i0Var.i(linkedHashMap2) ? 16384 : 8192) | (i0Var.g(f5) ? 131072 : Streams.DEFAULT_BUFFER_SIZE) | (i0Var.g(f6) ? 1048576 : 524288) | (i0Var.d(f4) ? 8388608 : 4194304) | (i0Var.g(k0Var) ? 67108864 : 33554432) | (i0Var.i(function0) ? 536870912 : 268435456);
        int i7 = 3;
        if (i0Var.Z(i6 & 1, ((i6 & 306783379) == 306783378 && ((i0Var.g(qVar) ? (char) 4 : (char) 2) & 3) == 2) ? false : true)) {
            boolean zBooleanValue = ((Boolean) i0Var.k(in.swiggy.android.widget.compose.kit.l.f69923a)).booleanValue();
            androidx.compose.foundation.layout.a0 a0VarA = androidx.compose.foundation.layout.z.a(new androidx.compose.foundation.layout.h(i1Var.f71627k, true, new androidx.appcompat.app.c0(false)), androidx.compose.ui.b.f6890m, i0Var, 0);
            int iHashCode = Long.hashCode(i0Var.T);
            androidx.compose.runtime.internal.k kVarM = i0Var.m();
            androidx.compose.ui.q qVarD = androidx.compose.ui.j.d(i0Var, qVar);
            androidx.compose.ui.node.g.N0.getClass();
            Function0 function1 = androidx.compose.ui.node.f.b;
            i0Var.n0();
            if (i0Var.S) {
                i0Var.l(function1);
            } else {
                i0Var.w0();
            }
            androidx.compose.runtime.j.r(i0Var, a0VarA, androidx.compose.ui.node.f.f7797g);
            androidx.compose.runtime.j.r(i0Var, kVarM, androidx.compose.ui.node.f.f7796f);
            androidx.compose.runtime.j.r(i0Var, Integer.valueOf(iHashCode), androidx.compose.ui.node.f.f7800j);
            androidx.compose.runtime.j.q(i0Var, androidx.compose.ui.node.f.f7801k);
            androidx.compose.runtime.j.r(i0Var, qVarD, androidx.compose.ui.node.f.f7794d);
            i0Var.j0(-797696744);
            Iterator it = list.iterator();
            int i8 = 0;
            while (it.hasNext()) {
                Object next = it.next();
                int i9 = i8 + 1;
                if (i8 < 0) {
                    kotlin.collections.a0.p();
                    throw null;
                }
                l lVar = (l) next;
                androidx.compose.ui.q qVarC = androidx.compose.ui.n.b;
                if (lVar == null) {
                    i0Var.j0(-489997213);
                    if (f5 == null || (qVarS2 = n2.s(qVarC, f5.floatValue())) == null) {
                        qVarS2 = qVarC;
                    }
                    if (f6 != null && (qVarG = n2.g(qVarC, f6.floatValue())) != null) {
                        qVarC = qVarG;
                    }
                    androidx.compose.foundation.layout.n1.a(i0Var, qVarS2.then(qVarC));
                    i0Var.s(false);
                    i6 = i6;
                    zBooleanValue = zBooleanValue;
                    i9 = i9;
                    i5 = i7;
                } else {
                    c2 c2Var = lVar.b;
                    i0Var.j0(-489607853);
                    o1 o1Var = (o1) kotlin.collections.p0.d(linkedHashMap2, lVar);
                    in.swiggy.android.widget.compose.kit.h0 h0Var = lVar.f71655a;
                    boolean zG = i0Var.g(h0Var);
                    Object objU = i0Var.U();
                    androidx.compose.runtime.w0 w0Var = androidx.compose.runtime.l.f6605a;
                    if (zG || objU == w0Var) {
                        objU = new in.swiggy.android.widget.compose.kit.y(h0Var.t, h0Var.f69898k, h0Var.f69899l, 2);
                        i0Var.t0(objU);
                    }
                    in.swiggy.android.widget.compose.kit.y yVar = (in.swiggy.android.widget.compose.kit.y) objU;
                    boolean zG2 = i0Var.g(h0Var);
                    Object objU2 = i0Var.U();
                    if (zG2 || objU2 == w0Var) {
                        objU2 = new int[4];
                        i0Var.t0(objU2);
                    }
                    int[] iArr = (int[]) objU2;
                    boolean zI = ((i6 & 29360128) == 8388608) | i0Var.i(iArr) | i0Var.g(h0Var);
                    Object objU3 = i0Var.U();
                    if (zI || objU3 == w0Var) {
                        objU3 = new t0(f4, iArr, h0Var, 0);
                        i0Var.t0(objU3);
                    }
                    androidx.compose.ui.q qVarL = in.swiggy.android.widget.compose.kit.e.l(androidx.compose.ui.layout.j1.b(qVarC, (Function1) objU3).then(in.swiggy.android.widget.compose.kit.d0.a(h0Var, null, c2Var.k(), 5)));
                    Float f7 = o1Var.f71699a;
                    if (f7 == null || (qVarS = n2.s(qVarC, f7.floatValue())) == null) {
                        qVarS = qVarC;
                    }
                    androidx.compose.ui.q qVarThen = qVarL.then(qVarS);
                    Float f8 = o1Var.b;
                    if (f8 != null) {
                        qVarC = n2.i(f8.floatValue(), in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 2, qVarC);
                    } else if (zBooleanValue != 0) {
                        qVarC = n2.c(qVarC, 1.0f);
                    }
                    androidx.compose.ui.q qVarThen2 = qVarThen.then(qVarC);
                    boolean z3 = i1Var.F.f71672g;
                    final boolean z4 = !z;
                    final boolean z5 = i8 < i2 + (-1);
                    i0Var.j0(468356887);
                    in.swiggy.android.dls.compose.theme.w wVar = (in.swiggy.android.dls.compose.theme.w) i0Var.k(in.swiggy.android.dls.compose.theme.i0.b);
                    i0Var.s(false);
                    final long jW1 = wVar.w1();
                    qVarThen2.getClass();
                    if (z3) {
                        qVarThen2 = androidx.compose.ui.draw.h.a(qVarThen2, new Function1() { // from class: in.swiggy.android.widget.grid.compose.k0
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj) {
                                androidx.compose.ui.graphics.drawscope.d dVar = (androidx.compose.ui.graphics.drawscope.d) obj;
                                dVar.getClass();
                                boolean z6 = z4;
                                long j2 = jW1;
                                if (z6) {
                                    long jFloatToRawIntBits = (((long) Float.floatToRawIntBits(Float.intBitsToFloat((int) (dVar.h() >> 32)))) << 32) | (((long) Float.floatToRawIntBits(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO)) & 4294967295L);
                                    float fIntBitsToFloat = Float.intBitsToFloat((int) (dVar.h() >> 32));
                                    dVar.w(j2, jFloatToRawIntBits, (((long) Float.floatToRawIntBits(Float.intBitsToFloat((int) (dVar.h() & 4294967295L)))) & 4294967295L) | (Float.floatToRawIntBits(fIntBitsToFloat) << 32), (496 & 8) != 0 ? 0.0f : dVar.v0(1.0f), (496 & 16) != 0 ? 0 : 0, (496 & 32) != 0 ? null : null);
                                }
                                if (z5) {
                                    dVar.w(j2, (((long) Float.floatToRawIntBits(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO)) << 32) | (((long) Float.floatToRawIntBits(Float.intBitsToFloat((int) (dVar.h() & 4294967295L)))) & 4294967295L), (((long) Float.floatToRawIntBits(Float.intBitsToFloat((int) (dVar.h() >> 32)))) << 32) | (((long) Float.floatToRawIntBits(Float.intBitsToFloat((int) (dVar.h() & 4294967295L)))) & 4294967295L), (496 & 8) != 0 ? 0.0f : dVar.v0(1.0f), (496 & 16) != 0 ? 0 : 0, (496 & 32) != 0 ? null : null);
                                }
                                return Unit.f87273a;
                            }
                        });
                    }
                    androidx.compose.ui.layout.z0 z0VarD = androidx.compose.foundation.layout.r.d(androidx.compose.ui.b.f6879a, false);
                    int iHashCode2 = Long.hashCode(i0Var.T);
                    androidx.compose.runtime.internal.k kVarM2 = i0Var.m();
                    androidx.compose.ui.q qVarD2 = androidx.compose.ui.j.d(i0Var, qVarThen2);
                    androidx.compose.ui.node.g.N0.getClass();
                    Function0 function2 = androidx.compose.ui.node.f.b;
                    i0Var.n0();
                    if (i0Var.S) {
                        i0Var.l(function2);
                    } else {
                        i0Var.w0();
                    }
                    androidx.compose.runtime.j.r(i0Var, z0VarD, androidx.compose.ui.node.f.f7797g);
                    androidx.compose.runtime.j.r(i0Var, kVarM2, androidx.compose.ui.node.f.f7796f);
                    androidx.compose.runtime.j.r(i0Var, Integer.valueOf(iHashCode2), androidx.compose.ui.node.f.f7800j);
                    androidx.compose.runtime.j.q(i0Var, androidx.compose.ui.node.f.f7801k);
                    androidx.compose.runtime.j.r(i0Var, qVarD2, androidx.compose.ui.node.f.f7794d);
                    ComposeItemTheme composeItemTheme2 = i1Var.f71621e;
                    composeItemTheme2.getClass();
                    in.swiggy.android.widget.adaptive.restaurant.chiclet.compose.kit.c cVar = c2Var instanceof in.swiggy.android.widget.adaptive.restaurant.chiclet.compose.kit.c ? (in.swiggy.android.widget.adaptive.restaurant.chiclet.compose.kit.c) c2Var : null;
                    if (cVar != null && (composeItemTheme = cVar.u) != null) {
                        composeItemTheme2 = composeItemTheme;
                    }
                    androidx.compose.runtime.internal.f fVarD = androidx.compose.runtime.internal.g.d(-1206650003, new in.swiggy.android.widget.dish.compose.v(function0, lVar, k0Var, yVar), i0Var);
                    ThemeColorMode themeColorMode2 = i1Var.f71622f;
                    int[] iArr2 = u0.f71762a;
                    int i10 = iArr2[composeItemTheme2.ordinal()];
                    if (i10 != 1) {
                        if (i10 != 2) {
                            if (i10 != i7) {
                                if (i10 != 4) {
                                    androidx.work.impl.model.p.j();
                                    return;
                                }
                                if (themeColorMode2 == ThemeColorMode.InstamartDark) {
                                    z2 = false;
                                    i5 = 3;
                                    i0Var.j0(-1510588762);
                                    fVarD.invoke(i0Var, 6);
                                    i0Var.s(false);
                                } else {
                                    i0Var.j0(-1510520748);
                                    i4 = iArr2[composeItemTheme2.ordinal()];
                                    if (i4 != 1) {
                                        i5 = 3;
                                        themeColorMode = ThemeColorMode.Dark;
                                    } else if (i4 != 2) {
                                        i5 = 3;
                                        if (i4 != 3) {
                                            themeColorMode = ThemeColorMode.InstamartLight;
                                        } else {
                                            if (i4 == 4) {
                                                androidx.work.impl.model.p.j();
                                                return;
                                            }
                                            themeColorMode = ThemeColorMode.InstamartDark;
                                        }
                                    } else {
                                        i5 = 3;
                                        themeColorMode = ThemeColorMode.Light;
                                    }
                                    com.facebook.appevents.internal.e.e(themeColorMode, androidx.compose.runtime.internal.g.d(263823448, new androidx.compose.foundation.layout.s0(fVarD, 14), i0Var), i0Var, 48);
                                    z2 = false;
                                    i0Var.s(false);
                                }
                            } else if (themeColorMode2 == ThemeColorMode.InstamartLight) {
                                z2 = false;
                                i5 = 3;
                                i0Var.j0(-1510588762);
                                fVarD.invoke(i0Var, 6);
                                i0Var.s(false);
                            } else {
                                i0Var.j0(-1510520748);
                                i4 = iArr2[composeItemTheme2.ordinal()];
                                if (i4 != 1) {
                                    i5 = 3;
                                    themeColorMode = ThemeColorMode.Dark;
                                } else if (i4 != 2) {
                                    i5 = 3;
                                    if (i4 != 3) {
                                        themeColorMode = ThemeColorMode.InstamartLight;
                                    } else {
                                        if (i4 == 4) {
                                            androidx.work.impl.model.p.j();
                                            return;
                                        }
                                        themeColorMode = ThemeColorMode.InstamartDark;
                                    }
                                } else {
                                    i5 = 3;
                                    themeColorMode = ThemeColorMode.Light;
                                }
                                com.facebook.appevents.internal.e.e(themeColorMode, androidx.compose.runtime.internal.g.d(263823448, new androidx.compose.foundation.layout.s0(fVarD, 14), i0Var), i0Var, 48);
                                z2 = false;
                                i0Var.s(false);
                            }
                        } else if (themeColorMode2 == ThemeColorMode.Light) {
                            z2 = false;
                            i5 = 3;
                            i0Var.j0(-1510588762);
                            fVarD.invoke(i0Var, 6);
                            i0Var.s(false);
                        } else {
                            i0Var.j0(-1510520748);
                            i4 = iArr2[composeItemTheme2.ordinal()];
                            if (i4 != 1) {
                                i5 = 3;
                                themeColorMode = ThemeColorMode.Dark;
                            } else if (i4 != 2) {
                                i5 = 3;
                                if (i4 != 3) {
                                    themeColorMode = ThemeColorMode.InstamartLight;
                                } else {
                                    if (i4 == 4) {
                                        androidx.work.impl.model.p.j();
                                        return;
                                    }
                                    themeColorMode = ThemeColorMode.InstamartDark;
                                }
                            } else {
                                i5 = 3;
                                themeColorMode = ThemeColorMode.Light;
                            }
                            com.facebook.appevents.internal.e.e(themeColorMode, androidx.compose.runtime.internal.g.d(263823448, new androidx.compose.foundation.layout.s0(fVarD, 14), i0Var), i0Var, 48);
                            z2 = false;
                            i0Var.s(false);
                        }
                    } else if (themeColorMode2 == ThemeColorMode.Dark || themeColorMode2 == ThemeColorMode.GourmetDark) {
                        z2 = false;
                        i5 = 3;
                        i0Var.j0(-1510588762);
                        fVarD.invoke(i0Var, 6);
                        i0Var.s(false);
                    } else {
                        i0Var.j0(-1510520748);
                        i4 = iArr2[composeItemTheme2.ordinal()];
                        if (i4 != 1) {
                            i5 = 3;
                            themeColorMode = ThemeColorMode.Dark;
                        } else if (i4 != 2) {
                            i5 = 3;
                            if (i4 != 3) {
                                themeColorMode = ThemeColorMode.InstamartLight;
                            } else {
                                if (i4 == 4) {
                                    androidx.work.impl.model.p.j();
                                    return;
                                }
                                themeColorMode = ThemeColorMode.InstamartDark;
                            }
                        } else {
                            i5 = 3;
                            themeColorMode = ThemeColorMode.Light;
                        }
                        com.facebook.appevents.internal.e.e(themeColorMode, androidx.compose.runtime.internal.g.d(263823448, new androidx.compose.foundation.layout.s0(fVarD, 14), i0Var), i0Var, 48);
                        z2 = false;
                        i0Var.s(false);
                    }
                    i0Var.s(true);
                    i0Var.s(z2);
                }
                linkedHashMap2 = linkedHashMap;
                f5 = f2;
                i7 = i5;
                it = it;
                i6 = i6;
                zBooleanValue = zBooleanValue;
                i8 = i9;
                f6 = f3;
            }
            i0Var.s(false);
            i0Var.s(true);
        } else {
            i0Var.c0();
        }
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new n0(i1Var, list, z, i2, linkedHashMap, f2, f3, f4, k0Var, function0, qVar, i3);
        }
    }

    public static final void c(final i1 i1Var, final List list, final int i2, final boolean z, final androidx.compose.ui.unit.g gVar, final int i3, final LinkedHashMap linkedHashMap, final Float f2, final Float f3, final float f4, final in.swiggy.android.widget.compose.kit.k0 k0Var, final Function0 function0, androidx.compose.runtime.m mVar, final int i4, final int i5) {
        int i6;
        List list2;
        LinkedHashMap linkedHashMap2;
        Float f5;
        Float f6;
        int i7;
        androidx.compose.runtime.i0 i0Var = (androidx.compose.runtime.i0) mVar;
        i0Var.l0(1931427117);
        if ((i4 & 6) == 0) {
            i6 = (i0Var.g(i1Var) ? 4 : 2) | i4;
        } else {
            i6 = i4;
        }
        if ((i4 & 48) == 0) {
            list2 = list;
            i6 |= i0Var.i(list2) ? 32 : 16;
        } else {
            list2 = list;
        }
        if ((i4 & 384) == 0) {
            i6 |= i0Var.e(i2) ? 256 : 128;
        }
        if ((i4 & 3072) == 0) {
            i6 |= i0Var.h(z) ? Barcode.FORMAT_PDF417 : 1024;
        }
        if ((i4 & 24576) == 0) {
            i6 |= i0Var.g(gVar) ? 16384 : 8192;
        }
        if ((196608 & i4) == 0) {
            i6 |= i0Var.e(i3) ? 131072 : Streams.DEFAULT_BUFFER_SIZE;
        }
        if ((1572864 & i4) == 0) {
            linkedHashMap2 = linkedHashMap;
            i6 |= i0Var.i(linkedHashMap2) ? 1048576 : 524288;
        } else {
            linkedHashMap2 = linkedHashMap;
        }
        if ((12582912 & i4) == 0) {
            f5 = f2;
            i6 |= i0Var.g(f5) ? 8388608 : 4194304;
        } else {
            f5 = f2;
        }
        if ((100663296 & i4) == 0) {
            f6 = f3;
            i6 |= i0Var.g(f6) ? 67108864 : 33554432;
        } else {
            f6 = f3;
        }
        if ((i4 & 805306368) == 0) {
            i6 |= i0Var.d(f4) ? 536870912 : 268435456;
        }
        if ((i5 & 6) == 0) {
            i7 = i5 | (i0Var.g(k0Var) ? 4 : 2);
        } else {
            i7 = i5;
        }
        if ((i5 & 48) == 0) {
            i7 |= i0Var.i(function0) ? 32 : 16;
        }
        boolean z2 = false;
        if (i0Var.Z(i6 & 1, ((306783379 & i6) == 306783378 && (i7 & 19) == 18) ? false : true)) {
            int iC = z ? h1.c(i2, list2.size()) : i2;
            z2 z2Var = in.swiggy.android.widget.compose.kit.l.f69923a;
            if (gVar != null && i3 == 1) {
                z2 = true;
            }
            w1 w1VarA = z2Var.a(Boolean.valueOf(z2));
            final LinkedHashMap linkedHashMap3 = linkedHashMap2;
            final List list3 = list2;
            final Float f7 = f6;
            final Float f8 = f5;
            final int i8 = iC;
            androidx.compose.runtime.j.a(w1VarA, androidx.compose.runtime.internal.g.d(897798637, new Function2() { // from class: in.swiggy.android.widget.grid.compose.q0
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    androidx.compose.ui.q qVarI;
                    androidx.compose.runtime.m mVar2 = (androidx.compose.runtime.m) obj;
                    int iIntValue = ((Integer) obj2).intValue();
                    androidx.compose.runtime.i0 i0Var2 = (androidx.compose.runtime.i0) mVar2;
                    if (i0Var2.Z(iIntValue & 1, (iIntValue & 3) != 2)) {
                        List list4 = list3;
                        int i9 = i8;
                        List list5 = (List) list4.get(i9);
                        boolean z3 = i9 >= list4.size() - 1;
                        androidx.compose.ui.n nVar = androidx.compose.ui.n.b;
                        androidx.compose.ui.unit.g gVar2 = gVar;
                        f.b(i1Var, list5, z3, i3, linkedHashMap3, f8, f7, f4, k0Var, function0, (gVar2 == null || (qVarI = n2.i(gVar2.f8729a, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 2, nVar)) == null) ? nVar : qVarI, i0Var2, 0);
                    } else {
                        i0Var2.c0();
                    }
                    return Unit.f87273a;
                }
            }, i0Var), i0Var, 56);
        } else {
            i0Var.c0();
        }
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new Function2() { // from class: in.swiggy.android.widget.grid.compose.r0
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iT = androidx.compose.runtime.j.t(i4 | 1);
                    int iT2 = androidx.compose.runtime.j.t(i5);
                    f.c(i1Var, list, i2, z, gVar, i3, linkedHashMap, f2, f3, f4, k0Var, function0, (androidx.compose.runtime.m) obj, iT, iT2);
                    return Unit.f87273a;
                }
            };
        }
    }

    /* JADX WARN: Code duplicated, block: B:154:0x02f9  */
    /* JADX WARN: Multi-variable type inference failed */
    public static final void d(final i1 i1Var, List list, final n1 n1Var, float f2, final o1 o1Var, androidx.compose.foundation.lazy.d0 d0Var, int i2, boolean z, j1 j1Var, in.swiggy.android.widget.compose.kit.k0 k0Var, Function0 function0, androidx.compose.runtime.m mVar, int i3) {
        androidx.compose.runtime.i0 i0Var;
        int i4;
        androidx.compose.runtime.w0 w0Var;
        int i5;
        androidx.compose.ui.q qVarI;
        int i6;
        Throwable th;
        androidx.compose.ui.q qVar;
        int i7;
        Float fValueOf;
        int i8;
        boolean z2;
        i1 i1Var2;
        j1 j1Var2;
        Object objValueOf;
        Pair pair;
        boolean z3;
        androidx.compose.foundation.lazy.d0 d0Var2 = d0Var;
        boolean z4 = j1Var.f71633a;
        i1Var.getClass();
        k0Var.getClass();
        androidx.compose.runtime.i0 i0Var2 = (androidx.compose.runtime.i0) mVar;
        i0Var2.l0(-291173578);
        int i9 = i3 | (i0Var2.g(i1Var) ? 4 : 2) | (i0Var2.i(list) ? 32 : 16) | (i0Var2.g(n1Var) ? 256 : 128) | (i0Var2.d(f2) ? Barcode.FORMAT_PDF417 : 1024) | (i0Var2.g(o1Var) ? 16384 : 8192) | (i0Var2.g(d0Var2) ? 131072 : Streams.DEFAULT_BUFFER_SIZE) | (i0Var2.e(i2) ? 1048576 : 524288) | (i0Var2.h(z) ? 8388608 : 4194304) | (i0Var2.g(j1Var) ? 67108864 : 33554432) | (i0Var2.g(k0Var) ? 536870912 : 268435456);
        int i10 = i0Var2.i(function0) ? 4 : 2;
        if (i0Var2.Z(i9 & 1, ((i9 & 306783379) == 306783378 && (i10 & 3) == 2) ? false : true)) {
            int i11 = i1Var.f71624h;
            float f3 = i1Var.f71627k;
            i0 i0Var3 = i1Var.E;
            if (i11 < 1) {
                i11 = 1;
                i4 = 1;
            } else {
                i4 = 1;
            }
            i0Var2.j0(-644918599);
            List<List> list2 = list;
            ArrayList arrayListS = CollectionsKt.S(kotlin.collections.b0.r(list2));
            int iA = kotlin.collections.o0.a(kotlin.collections.b0.q(arrayListS, 10));
            if (iA < 16) {
                iA = 16;
            }
            LinkedHashMap linkedHashMap = new LinkedHashMap(iA);
            Iterator it = arrayListS.iterator();
            while (true) {
                boolean zHasNext = it.hasNext();
                Iterator it2 = it;
                w0Var = androidx.compose.runtime.l.f6605a;
                if (!zHasNext) {
                    break;
                }
                Object next = it2.next();
                l lVar = (l) next;
                in.swiggy.android.widget.griddishfirst.view.di.a aVarM = lVar.b.m();
                in.swiggy.android.widget.griddishfirst.view.di.a aVarJ = lVar.b.j();
                int i12 = i9;
                int i13 = ((i9 & 896) == 256 ? i4 : 0) | ((i12 & 14) == 4 ? i4 : 0) | ((i12 & 57344) == 16384 ? i4 : 0);
                Object objU = i0Var2.U();
                if (i13 != 0 || objU == w0Var) {
                    objU = new Function1() { // from class: in.swiggy.android.widget.grid.compose.m0
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            float f4;
                            Float f5;
                            float fFloatValue = ((Float) obj).floatValue();
                            float f6 = n1Var.f71685a;
                            o1 o1Var2 = o1Var;
                            float f7 = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
                            float fFloatValue2 = (o1Var2 == null || (f5 = o1Var2.f71699a) == null) ? 0.0f : f5.floatValue();
                            i1 i1Var3 = i1Var;
                            i1Var3.getClass();
                            if (fFloatValue > in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO && Math.abs(fFloatValue) <= Float.MAX_VALUE) {
                                int i14 = i1Var3.f71625i;
                                float f8 = i1Var3.f71626j;
                                if (i14 < 1) {
                                    i14 = 1;
                                }
                                int i15 = (int) (1.0f / fFloatValue);
                                if (i15 < 1) {
                                    i15 = 1;
                                }
                                float f9 = ((f6 - i1Var3.f71628l) - i1Var3.p) - fFloatValue2;
                                if (i15 < i14) {
                                    f4 = f8 * i15;
                                } else {
                                    f4 = i15 == i14 ? (f8 * (i15 - 1)) + i1Var3.n + i1Var3.r : 0.0f;
                                }
                                float f10 = f9 - f4;
                                if (f10 >= in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO) {
                                    f7 = f10;
                                }
                            }
                            return Float.valueOf(f7);
                        }
                    };
                    i0Var2.t0(objU);
                }
                o1 o1VarL = l(aVarM, aVarJ, n1Var, (Function1) objU);
                Float f4 = i0Var3.f71618c;
                if (f4 != null) {
                    o1VarL = new o1(o1VarL.f71699a, Float.valueOf(f4.floatValue()));
                }
                linkedHashMap.put(next, o1VarL);
                it = it2;
                i9 = i12;
            }
            int i14 = i9;
            i0Var2.s(false);
            Collection collectionValues = linkedHashMap.values();
            ArrayList arrayList = new ArrayList();
            Iterator it3 = collectionValues.iterator();
            while (it3.hasNext()) {
                Float f5 = ((o1) it3.next()).f71699a;
                if (f5 != null) {
                    arrayList.add(f5);
                }
            }
            Float fF0 = CollectionsKt.f0(arrayList);
            Collection collectionValues2 = linkedHashMap.values();
            ArrayList arrayList2 = new ArrayList();
            Iterator it4 = collectionValues2.iterator();
            while (it4.hasNext()) {
                Float f6 = ((o1) it4.next()).b;
                if (f6 != null) {
                    arrayList2.add(f6);
                }
            }
            Float fF1 = CollectionsKt.f0(arrayList2);
            ArrayList arrayListS2 = CollectionsKt.S(kotlin.collections.b0.r(list2));
            if (arrayListS2.isEmpty()) {
                i5 = i4;
                break;
            }
            Iterator it5 = arrayListS2.iterator();
            while (true) {
                if (it5.hasNext()) {
                    if (!(((l) it5.next()).b.j() instanceof l2)) {
                        i5 = 0;
                        break;
                    }
                } else {
                    i5 = i4;
                    break;
                }
            }
            int i15 = (i11 < 2 || i5 != 0 || fF1 == null) ? 0 : i4;
            androidx.compose.ui.n nVar = androidx.compose.ui.n.b;
            if (i15 != 0) {
                fF1.getClass();
                qVarI = n2.i(((i11 - 1) * f3) + (fF1.floatValue() * i11) + i1Var.q + i1Var.s, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 2, nVar);
            } else {
                qVarI = nVar;
            }
            if (i15 != 0) {
                qVar = qVarI;
                i6 = i15;
                i7 = i11;
                fValueOf = null;
                th = null;
            } else {
                i6 = i15;
                int i16 = 10;
                th = null;
                ArrayList<List> arrayList3 = new ArrayList(kotlin.collections.b0.q(list2, 10));
                Iterator it6 = list2.iterator();
                while (it6.hasNext()) {
                    Iterator it7 = it6;
                    List<l> list3 = (List) it6.next();
                    int i17 = i11;
                    androidx.compose.ui.q qVar2 = qVarI;
                    ArrayList arrayList4 = new ArrayList(kotlin.collections.b0.q(list3, i16));
                    for (l lVar2 : list3) {
                        arrayList4.add(lVar2 == null ? Float.valueOf(fF1 != 0 ? fF1.floatValue() : in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO) : ((o1) kotlin.collections.p0.d(linkedHashMap, lVar2)).b);
                    }
                    arrayList3.add(arrayList4);
                    it6 = it7;
                    i11 = i17;
                    qVarI = qVar2;
                    i16 = 10;
                }
                qVar = qVarI;
                i7 = i11;
                if (!arrayList3.isEmpty()) {
                    loop11: for (List list4 : arrayList3) {
                        if (!(list4 instanceof Collection) || !list4.isEmpty()) {
                            Iterator it8 = list4.iterator();
                            while (it8.hasNext()) {
                                if (((Float) it8.next()) == null) {
                                    arrayList3 = null;
                                    break loop11;
                                }
                            }
                        }
                    }
                }
                if (arrayList3 != null) {
                    Iterator it9 = arrayList3.iterator();
                    if (it9.hasNext()) {
                        List<Float> list5 = (List) it9.next();
                        double dFloatValue = 0.0d;
                        for (Float f7 : list5) {
                            f7.getClass();
                            dFloatValue += (double) f7.floatValue();
                            it9 = it9;
                        }
                        Iterator it10 = it9;
                        float f8 = (float) dFloatValue;
                        int size = list5.size() - 1;
                        if (size < 0) {
                            size = 0;
                        }
                        float fMax = (f3 * size) + f8;
                        while (it10.hasNext()) {
                            List list6 = (List) it10.next();
                            double dFloatValue2 = 0.0d;
                            for (Iterator it11 = list6.iterator(); it11.hasNext(); it11 = it11) {
                                Float f9 = (Float) it11.next();
                                f9.getClass();
                                dFloatValue2 += (double) f9.floatValue();
                                list6 = list6;
                            }
                            List list7 = list6;
                            float f10 = (float) dFloatValue2;
                            int size2 = list7.size() - 1;
                            if (size2 < 0) {
                                size2 = 0;
                            }
                            fMax = Math.max(fMax, (size2 * f3) + f10);
                        }
                        fValueOf = Float.valueOf(fMax);
                    } else {
                        fValueOf = null;
                    }
                } else {
                    fValueOf = null;
                }
            }
            in.swiggy.android.widget.compose.kit.z0 z0VarD = in.swiggy.android.widget.clustercard.di.a.D(d0Var, i2, z, i0Var2, (i14 >> 15) & 1022);
            boolean z5 = list2 instanceof Collection;
            if (z5 && list2.isEmpty()) {
                i8 = 0;
            } else {
                i8 = 0;
                for (List list8 : list2) {
                    Float f11 = fValueOf;
                    if (!(list8 instanceof Collection) || !list8.isEmpty()) {
                        Iterator it12 = list8.iterator();
                        while (it12.hasNext()) {
                            if (((l) it12.next()) != null) {
                                i8++;
                                if (i8 >= 0) {
                                    break;
                                }
                                kotlin.collections.a0.o();
                                throw th;
                            }
                        }
                    }
                    fValueOf = f11;
                }
            }
            Float f12 = fValueOf;
            boolean z6 = z4 && i8 > i4;
            WeakHashMap weakHashMap = y2.v;
            androidx.compose.foundation.layout.b bVar = com.moengage.core.internal.utils.a.q(i0Var2).f3697f;
            float f13 = bVar.e().b;
            boolean z7 = z6;
            boolean zG = ((i14 & 7168) == 2048) | ((i14 & 14) == 4) | i0Var2.g(list) | i0Var2.g(linkedHashMap) | i0Var2.g(fF0) | ((3670016 & i14) == 1048576) | ((234881024 & i14) == 67108864) | ((29360128 & i14) == 8388608);
            Object objU2 = i0Var2.U();
            if (zG || objU2 == w0Var) {
                if (z5 && list2.isEmpty()) {
                    z2 = true;
                } else {
                    Iterator it13 = list2.iterator();
                    while (true) {
                        if (it13.hasNext()) {
                            List list9 = (List) it13.next();
                            if (!(list9 instanceof Collection) || !list9.isEmpty()) {
                                Iterator it14 = list9.iterator();
                                while (true) {
                                    if (it14.hasNext()) {
                                        l lVar3 = (l) it14.next();
                                        if (lVar3 == null) {
                                            if (fF0 == null) {
                                                z2 = false;
                                            }
                                        } else if (((o1) kotlin.collections.p0.d(linkedHashMap, lVar3)).f71699a == null) {
                                            z2 = false;
                                        }
                                    } else {
                                        continue;
                                    }
                                }
                            }
                        } else {
                            z2 = true;
                        }
                    }
                }
                i1Var2 = i1Var;
                float f14 = i1Var2.p;
                if (f14 < in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO) {
                    f14 = 0.0f;
                }
                float f15 = f2 - f14;
                float f16 = i1Var2.r;
                if (f16 < in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO) {
                    f16 = 0.0f;
                }
                float f17 = f15 - f16;
                float f18 = i1Var2.f71626j;
                int i18 = i2 - 1;
                if (i18 < 0) {
                    i18 = 0;
                }
                float f19 = f17 - (f18 * i18);
                Iterator it15 = CollectionsKt.w0(list2, i2).iterator();
                float fFloatValue = 0.0f;
                while (it15.hasNext()) {
                    ArrayList arrayListS3 = CollectionsKt.S((List) it15.next());
                    boolean z8 = z2;
                    ArrayList arrayList5 = new ArrayList();
                    Iterator it16 = arrayListS3.iterator();
                    while (it16.hasNext()) {
                        Float f20 = ((o1) kotlin.collections.p0.d(linkedHashMap, (l) it16.next())).f71699a;
                        if (f20 != null) {
                            arrayList5.add(f20);
                        }
                    }
                    Float fF2 = CollectionsKt.f0(arrayList5);
                    fFloatValue += fF2 != null ? fF2.floatValue() : fF0 != null ? fF0.floatValue() : 0.0f;
                    z2 = z8;
                }
                if (!z2 || fFloatValue > f19 + 0.5f || i2 > 10 || z4) {
                    j1Var2 = j1Var;
                } else {
                    j1Var2 = j1Var;
                    if (j1Var2.f71634c == GridAutoScrollTypeUi.None && !j1Var2.b && !z) {
                        boolean z9 = i0Var3.b <= 1;
                        objValueOf = Boolean.valueOf(z9);
                        i0Var2.t0(objValueOf);
                    }
                    objValueOf = Boolean.valueOf(z9);
                    i0Var2.t0(objValueOf);
                }
                objValueOf = Boolean.valueOf(z9);
                i0Var2.t0(objValueOf);
            } else {
                j1Var2 = j1Var;
                objValueOf = objU2;
                i1Var2 = i1Var;
            }
            boolean zBooleanValue = ((Boolean) objValueOf).booleanValue();
            androidx.compose.ui.q qVarE = n2.e(nVar, 1.0f);
            i2 i2VarA = g2.a(androidx.compose.foundation.layout.k.f3586a, androidx.compose.ui.b.f6887j, i0Var2, 0);
            int iHashCode = Long.hashCode(i0Var2.T);
            androidx.compose.runtime.internal.k kVarM = i0Var2.m();
            androidx.compose.ui.q qVarD = androidx.compose.ui.j.d(i0Var2, qVarE);
            androidx.compose.ui.node.g.N0.getClass();
            Function0 function1 = androidx.compose.ui.node.f.b;
            i0Var2.n0();
            if (i0Var2.S) {
                i0Var2.l(function1);
            } else {
                i0Var2.w0();
            }
            androidx.compose.runtime.j.r(i0Var2, i2VarA, androidx.compose.ui.node.f.f7797g);
            androidx.compose.runtime.j.r(i0Var2, kVarM, androidx.compose.ui.node.f.f7796f);
            androidx.compose.runtime.j.r(i0Var2, Integer.valueOf(iHashCode), androidx.compose.ui.node.f.f7800j);
            androidx.compose.runtime.j.q(i0Var2, androidx.compose.ui.node.f.f7801k);
            androidx.compose.runtime.j.r(i0Var2, qVarD, androidx.compose.ui.node.f.f7794d);
            c0 c0Var = i1Var2.I;
            k1 k1Var = c0Var != null ? c0Var.y : th;
            if (k1Var == 0) {
                i0Var2.j0(1010085377);
                i0Var2.s(false);
            } else {
                i0Var2.j0(1010085378);
                in.swiggy.android.commons.utils.c.i(k1Var, o1Var, i0Var2, (i14 >> 9) & 112);
                i0Var2.s(false);
            }
            if (i6 != 0) {
                pair = new Pair(th, j2.a(nVar, 1.0f).then(qVar));
            } else {
                Object gVar = th;
                if (f12 != null) {
                    gVar = new androidx.compose.ui.unit.g(f12.floatValue());
                }
                pair = new Pair(gVar, j2.a(nVar, 1.0f));
            }
            int i19 = i14 >> 12;
            h(zBooleanValue, i1Var2, list, i2, i7, linkedHashMap, fF0, fF1, f13, k0Var, function0, d0Var, z7, z0VarD, j1Var2, z, (androidx.compose.ui.unit.g) pair.f87263a, (androidx.compose.ui.q) pair.b, i0Var2, ((i14 << 3) & 1008) | ((i14 >> 9) & 7168) | (1879048192 & i14), (i10 & 14) | (i19 & 112) | (i19 & 57344) | (458752 & (i14 >> 6)));
            d0Var2 = d0Var;
            i0Var = i0Var2;
            if (i0Var3.b > 1) {
                i0Var.j0(1011322495);
                z3 = false;
                f(d0Var2.f3759e.a(), i0Var3.b, 0, i0Var, androidx.compose.foundation.layout.k.o(new v2(androidx.compose.ui.b.f6888k), 8.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 14));
            } else {
                z3 = false;
                i0Var.j0(1002930640);
            }
            i0Var.s(z3);
            i0Var.s(true);
        } else {
            i0Var = i0Var2;
            i0Var.c0();
        }
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new n0(i1Var, list, n1Var, f2, o1Var, d0Var2, i2, z, j1Var, k0Var, function0, i3);
        }
    }

    public static final void e(final g0 g0Var, final int i2, final int i3, final int i4, final int i5, final androidx.compose.runtime.y2 y2Var, final float f2, Function0 function0, Function0 function1, androidx.compose.runtime.m mVar, final int i6) {
        androidx.compose.runtime.i0 i0Var;
        int i7;
        boolean z;
        Function0 function2 = function0;
        Function0 function3 = function1;
        androidx.compose.ui.g gVar = androidx.compose.ui.b.f6882e;
        g0Var.getClass();
        y2Var.getClass();
        function2.getClass();
        function3.getClass();
        androidx.compose.runtime.i0 i0Var2 = (androidx.compose.runtime.i0) mVar;
        i0Var2.l0(1404731664);
        int i8 = i6 | (i0Var2.i(g0Var) ? 4 : 2) | (i0Var2.e(i2) ? 32 : 16) | (i0Var2.e(i3) ? 256 : 128) | (i0Var2.e(i4) ? Barcode.FORMAT_PDF417 : 1024) | (i0Var2.e(i5) ? 16384 : 8192) | (i0Var2.g(y2Var) ? 131072 : Streams.DEFAULT_BUFFER_SIZE) | (i0Var2.d(f2) ? 1048576 : 524288) | (i0Var2.i(function2) ? 8388608 : 4194304) | (i0Var2.i(function3) ? 67108864 : 33554432);
        if (i0Var2.Z(i8 & 1, (i8 & 38347923) != 38347922)) {
            h0 h0VarA = g0Var.a();
            androidx.compose.ui.n nVar = androidx.compose.ui.n.b;
            androidx.compose.ui.q qVarE = n2.e(nVar, 1.0f);
            float f3 = h0VarA.f71607a;
            if (f3 > in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO) {
                f3 = 0.0f;
            }
            float f4 = h0VarA.b;
            if (f4 > in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO) {
                f4 = 0.0f;
            }
            androidx.compose.ui.q qVarJ = androidx.compose.foundation.layout.k.j(androidx.compose.foundation.layout.n1.g(qVarE, f3, f4), com.payu.otpparser.d.g0(h0VarA));
            if (g0Var instanceof d0) {
                i0Var2.j0(1327410366);
                androidx.compose.ui.layout.z0 z0VarD = androidx.compose.foundation.layout.r.d(gVar, false);
                int iHashCode = Long.hashCode(i0Var2.T);
                androidx.compose.runtime.internal.k kVarM = i0Var2.m();
                androidx.compose.ui.q qVarD = androidx.compose.ui.j.d(i0Var2, qVarJ);
                androidx.compose.ui.node.g.N0.getClass();
                Function0 function4 = androidx.compose.ui.node.f.b;
                i0Var2.n0();
                if (i0Var2.S) {
                    i0Var2.l(function4);
                } else {
                    i0Var2.w0();
                }
                androidx.compose.runtime.j.r(i0Var2, z0VarD, androidx.compose.ui.node.f.f7797g);
                androidx.compose.runtime.j.r(i0Var2, kVarM, androidx.compose.ui.node.f.f7796f);
                androidx.compose.runtime.j.r(i0Var2, Integer.valueOf(iHashCode), androidx.compose.ui.node.f.f7800j);
                androidx.compose.runtime.j.q(i0Var2, androidx.compose.ui.node.f.f7801k);
                androidx.compose.runtime.j.r(i0Var2, qVarD, androidx.compose.ui.node.f.f7794d);
                int i9 = i2 * i5;
                int i10 = i4 - 1;
                if (i10 < 0) {
                    i10 = 0;
                }
                int iD = kotlin.ranges.r.d(i9, 0, i10);
                b bVar = ((d0) g0Var).f71553a;
                int i11 = bVar.b;
                float f5 = bVar.f71489c;
                boolean z2 = bVar.f71490d;
                float f6 = bVar.f71491e;
                String str = bVar.f71492f;
                a aVar = bVar.f71493g;
                a aVar2 = bVar.f71494h;
                a aVar3 = bVar.f71495i;
                TextStyleV2 textStyleV2 = bVar.f71496j;
                TextColor textColor = bVar.f71497k;
                textStyleV2.getClass();
                textColor.getClass();
                b bVar2 = new b(i4, i11, f5, z2, f6, str, aVar, aVar2, aVar3, textStyleV2, textColor);
                i0Var = i0Var2;
                a(iD, bVar2, null, i0Var, 64, 4);
                i0Var.s(true);
                i0Var.s(false);
            } else {
                i0Var = i0Var2;
                if (g0Var instanceof f0) {
                    i0Var.j0(1327421369);
                    androidx.compose.ui.layout.z0 z0VarD2 = androidx.compose.foundation.layout.r.d(gVar, false);
                    int iHashCode2 = Long.hashCode(i0Var.T);
                    androidx.compose.runtime.internal.k kVarM2 = i0Var.m();
                    androidx.compose.ui.q qVarD2 = androidx.compose.ui.j.d(i0Var, qVarJ);
                    androidx.compose.ui.node.g.N0.getClass();
                    Function0 function5 = androidx.compose.ui.node.f.b;
                    i0Var.n0();
                    if (i0Var.S) {
                        i0Var.l(function5);
                    } else {
                        i0Var.w0();
                    }
                    androidx.compose.runtime.j.r(i0Var, z0VarD2, androidx.compose.ui.node.f.f7797g);
                    androidx.compose.runtime.j.r(i0Var, kVarM2, androidx.compose.ui.node.f.f7796f);
                    androidx.compose.runtime.j.r(i0Var, Integer.valueOf(iHashCode2), androidx.compose.ui.node.f.f7800j);
                    androidx.compose.runtime.j.q(i0Var, androidx.compose.ui.node.f.f7801k);
                    androidx.compose.runtime.j.r(i0Var, qVarD2, androidx.compose.ui.node.f.f7794d);
                    i((f0) g0Var, ((Number) y2Var.getValue()).floatValue(), f2, i0Var, (i8 & 14) | ((i8 >> 12) & 896));
                    i0Var.s(true);
                    i0Var.s(false);
                } else {
                    if (!(g0Var instanceof e0)) {
                        throw defpackage.w.y(1327410236, i0Var, false);
                    }
                    i0Var.j0(1327429419);
                    androidx.compose.ui.layout.z0 z0VarD3 = androidx.compose.foundation.layout.r.d(gVar, false);
                    int iHashCode3 = Long.hashCode(i0Var.T);
                    androidx.compose.runtime.internal.k kVarM3 = i0Var.m();
                    androidx.compose.ui.q qVarD3 = androidx.compose.ui.j.d(i0Var, qVarJ);
                    androidx.compose.ui.node.g.N0.getClass();
                    Function0 function6 = androidx.compose.ui.node.f.b;
                    i0Var.n0();
                    if (i0Var.S) {
                        i0Var.l(function6);
                    } else {
                        i0Var.w0();
                    }
                    Function2 function7 = androidx.compose.ui.node.f.f7797g;
                    androidx.compose.runtime.j.r(i0Var, z0VarD3, function7);
                    Function2 function8 = androidx.compose.ui.node.f.f7796f;
                    androidx.compose.runtime.j.r(i0Var, kVarM3, function8);
                    Integer numValueOf = Integer.valueOf(iHashCode3);
                    Function2 function9 = androidx.compose.ui.node.f.f7800j;
                    androidx.compose.runtime.j.r(i0Var, numValueOf, function9);
                    Function1 function10 = androidx.compose.ui.node.f.f7801k;
                    androidx.compose.runtime.j.q(i0Var, function10);
                    Function2 function11 = androidx.compose.ui.node.f.f7794d;
                    androidx.compose.runtime.j.r(i0Var, qVarD3, function11);
                    e0 e0Var = (e0) g0Var;
                    int i12 = e0Var.f71557a;
                    Integer numValueOf2 = Integer.valueOf(i12);
                    if (i12 <= 0) {
                        numValueOf2 = null;
                    }
                    final int iIntValue = numValueOf2 != null ? numValueOf2.intValue() : (i3 + 2) / 3;
                    int iD2 = kotlin.ranges.r.d((i2 / 3) + 1, 1, iIntValue < 1 ? 1 : iIntValue);
                    androidx.compose.ui.q qVarG = n2.g(n2.s(nVar, e0Var.b), e0Var.f71558c);
                    i2 i2VarA = g2.a(androidx.compose.foundation.layout.k.f3591g, androidx.compose.ui.b.f6888k, i0Var, 54);
                    int iHashCode4 = Long.hashCode(i0Var.T);
                    androidx.compose.runtime.internal.k kVarM4 = i0Var.m();
                    androidx.compose.ui.q qVarD4 = androidx.compose.ui.j.d(i0Var, qVarG);
                    i0Var.n0();
                    if (i0Var.S) {
                        i0Var.l(function6);
                    } else {
                        i0Var.w0();
                    }
                    androidx.compose.runtime.j.r(i0Var, i2VarA, function7);
                    androidx.compose.runtime.j.r(i0Var, kVarM4, function8);
                    androidx.activity.a.u(iHashCode4, i0Var, function9, i0Var, function10);
                    androidx.compose.runtime.j.r(i0Var, qVarD4, function11);
                    function2 = function0;
                    j(((i8 >> 15) & 896) | 48, i0Var, function2, iD2 > 1, true);
                    if (e0Var.f71559d) {
                        i0Var.j0(-829503773);
                        i7 = iIntValue;
                        androidx.compose.animation.f.b(Integer.valueOf(iD2), null, null, null, "grid-page-number", null, androidx.compose.runtime.internal.g.d(-821635233, new kotlin.jvm.functions.d() { // from class: in.swiggy.android.widget.grid.compose.w0
                            @Override // kotlin.jvm.functions.d
                            public final Object invoke(Object obj, Object obj2, Object obj3, Object obj4) {
                                int iIntValue2 = ((Integer) obj4).intValue();
                                ((androidx.compose.animation.h) obj).getClass();
                                TextColor textColor2 = ((e0) g0Var).f71561f;
                                f.g(((Integer) obj2).intValue(), iIntValue, textColor2, (androidx.compose.runtime.m) obj3, (iIntValue2 >> 3) & 14);
                                return Unit.f87273a;
                            }
                        }, i0Var), i0Var, 1597440, 46);
                        i0Var = i0Var;
                        z = false;
                        i0Var.s(false);
                    } else {
                        i7 = iIntValue;
                        z = false;
                        i0Var.j0(1358722479);
                        g(iD2, i7, e0Var.f71561f, i0Var, 0);
                        i0Var.s(false);
                    }
                    function3 = function1;
                    j(((i8 >> 18) & 896) | 48, i0Var, function3, iD2 < i7 ? true : z, z);
                    androidx.appcompat.widget.a1.x(i0Var, true, true, z);
                }
            }
            function2 = function0;
            function3 = function1;
        } else {
            i0Var = i0Var2;
            i0Var.c0();
        }
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            final Function0 function12 = function2;
            final Function0 function13 = function3;
            y1VarW.f6839d = new Function2(i2, i3, i4, i5, y2Var, f2, function12, function13, i6) { // from class: in.swiggy.android.widget.grid.compose.x0
                public final /* synthetic */ int b;

                /* JADX INFO: renamed from: c, reason: collision with root package name */
                public final /* synthetic */ int f71780c;

                /* JADX INFO: renamed from: d, reason: collision with root package name */
                public final /* synthetic */ int f71781d;

                /* JADX INFO: renamed from: e, reason: collision with root package name */
                public final /* synthetic */ int f71782e;

                /* JADX INFO: renamed from: f, reason: collision with root package name */
                public final /* synthetic */ androidx.compose.runtime.y2 f71783f;

                /* JADX INFO: renamed from: g, reason: collision with root package name */
                public final /* synthetic */ float f71784g;

                /* JADX INFO: renamed from: h, reason: collision with root package name */
                public final /* synthetic */ Function0 f71785h;

                /* JADX INFO: renamed from: i, reason: collision with root package name */
                public final /* synthetic */ Function0 f71786i;

                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iT = androidx.compose.runtime.j.t(1);
                    f.e(this.f71779a, this.b, this.f71780c, this.f71781d, this.f71782e, this.f71783f, this.f71784g, this.f71785h, this.f71786i, (androidx.compose.runtime.m) obj, iT);
                    return Unit.f87273a;
                }
            };
        }
    }

    public static final void f(int i2, int i3, int i4, androidx.compose.runtime.m mVar, androidx.compose.ui.q qVar) {
        androidx.compose.runtime.i0 i0Var;
        int i5;
        long jX1;
        androidx.compose.runtime.i0 i0Var2 = (androidx.compose.runtime.i0) mVar;
        i0Var2.l0(-1219594527);
        int i6 = 2;
        int i7 = i4 | (i0Var2.e(i2) ? 4 : 2) | (i0Var2.e(i3) ? 32 : 16) | (i0Var2.g(qVar) ? 256 : 128);
        if (i0Var2.Z(i7 & 1, (i7 & 147) != 146)) {
            int i8 = (i2 % (i3 < 1 ? 1 : i3)) + 1;
            if (i8 == 1) {
                i6 = 0;
            } else if (i8 != i3) {
                i6 = 1;
            }
            androidx.compose.ui.q qVarS = n2.s(qVar, 56.0f);
            androidx.compose.ui.layout.z0 z0VarD = androidx.compose.foundation.layout.r.d(androidx.compose.ui.b.f6883f, false);
            int iHashCode = Long.hashCode(i0Var2.T);
            androidx.compose.runtime.internal.k kVarM = i0Var2.m();
            androidx.compose.ui.q qVarD = androidx.compose.ui.j.d(i0Var2, qVarS);
            androidx.compose.ui.node.g.N0.getClass();
            Function0 function0 = androidx.compose.ui.node.f.b;
            i0Var2.n0();
            if (i0Var2.S) {
                i0Var2.l(function0);
            } else {
                i0Var2.w0();
            }
            Function2 function2 = androidx.compose.ui.node.f.f7797g;
            androidx.compose.runtime.j.r(i0Var2, z0VarD, function2);
            Function2 function3 = androidx.compose.ui.node.f.f7796f;
            androidx.compose.runtime.j.r(i0Var2, kVarM, function3);
            Integer numValueOf = Integer.valueOf(iHashCode);
            Function2 function4 = androidx.compose.ui.node.f.f7800j;
            androidx.compose.runtime.j.r(i0Var2, numValueOf, function4);
            Function1 function1 = androidx.compose.ui.node.f.f7801k;
            androidx.compose.runtime.j.q(i0Var2, function1);
            Function2 function5 = androidx.compose.ui.node.f.f7794d;
            androidx.compose.runtime.j.r(i0Var2, qVarD, function5);
            androidx.compose.ui.n nVar = androidx.compose.ui.n.b;
            androidx.compose.ui.q qVarS2 = n2.s(nVar, 56.0f);
            androidx.compose.foundation.layout.a0 a0VarA = androidx.compose.foundation.layout.z.a(androidx.compose.foundation.layout.k.f3587c, androidx.compose.ui.b.n, i0Var2, 48);
            int iHashCode2 = Long.hashCode(i0Var2.T);
            androidx.compose.runtime.internal.k kVarM2 = i0Var2.m();
            androidx.compose.ui.q qVarD2 = androidx.compose.ui.j.d(i0Var2, qVarS2);
            i0Var2.n0();
            if (i0Var2.S) {
                i0Var2.l(function0);
            } else {
                i0Var2.w0();
            }
            androidx.compose.runtime.j.r(i0Var2, a0VarA, function2);
            androidx.compose.runtime.j.r(i0Var2, kVarM2, function3);
            androidx.activity.a.u(iHashCode2, i0Var2, function4, i0Var2, function1);
            androidx.compose.runtime.j.r(i0Var2, qVarD2, function5);
            int i9 = i6;
            com.facebook.internal.x.g(i8 + RemoteSettings.FORWARD_SLASH_STRING + i3, TextStyleV2.BODY2_NEUTRAL_MEDIUM, TextColor.SPECIAL_BUTTON_TEXT, null, 1, null, 0, false, null, false, null, null, null, i0Var2, 25008, 0, 8168);
            i0Var = i0Var2;
            androidx.compose.foundation.layout.n1.a(i0Var, n2.g(nVar, 2.0f));
            i2 i2VarA = g2.a(new androidx.compose.foundation.layout.h(4.0f, true, new androidx.appcompat.app.c0(false)), androidx.compose.ui.b.f6888k, i0Var, 54);
            int iHashCode3 = Long.hashCode(i0Var.T);
            androidx.compose.runtime.internal.k kVarM3 = i0Var.m();
            androidx.compose.ui.q qVarD3 = androidx.compose.ui.j.d(i0Var, nVar);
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
            i0Var.j0(1337215801);
            int i10 = 0;
            while (i10 < 3) {
                androidx.compose.ui.q qVarO = n2.o(nVar, i10 == i9 ? 6.0f : 4.0f);
                if (i10 == i9) {
                    i0Var.j0(-521381672);
                    i0Var.j0(468356887);
                    i5 = 0;
                    jX1 = com.airbnb.lottie.compose.a.D(i0Var, false, (in.swiggy.android.dls.compose.theme.w) i0Var.k(in.swiggy.android.dls.compose.theme.i0.b), false);
                } else {
                    i5 = 0;
                    i0Var.j0(-521379616);
                    i0Var.j0(468356887);
                    in.swiggy.android.dls.compose.theme.w wVar = (in.swiggy.android.dls.compose.theme.w) i0Var.k(in.swiggy.android.dls.compose.theme.i0.b);
                    i0Var.s(false);
                    jX1 = wVar.X1();
                    i0Var.s(false);
                }
                androidx.compose.foundation.layout.r.a(androidx.compose.foundation.p.d(qVarO, jX1, androidx.compose.foundation.shape.g.f4514a), i0Var, i5);
                i10++;
            }
            i0Var.s(false);
            i0Var.s(true);
            i0Var.s(true);
            i0Var.s(true);
        } else {
            i0Var = i0Var2;
            i0Var.c0();
        }
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new in.swiggy.android.composer.common.h(i2, i3, qVar, i4, 1);
        }
    }

    public static final void g(final int i2, final int i3, final TextColor textColor, androidx.compose.runtime.m mVar, final int i4) {
        int i5;
        androidx.compose.runtime.i0 i0Var;
        androidx.compose.runtime.i0 i0Var2 = (androidx.compose.runtime.i0) mVar;
        i0Var2.l0(-645541099);
        if ((i4 & 6) == 0) {
            i5 = (i0Var2.e(i2) ? 4 : 2) | i4;
        } else {
            i5 = i4;
        }
        if ((i4 & 48) == 0) {
            i5 |= i0Var2.e(i3) ? 32 : 16;
        }
        if ((i4 & 384) == 0) {
            i5 |= i0Var2.e(textColor.ordinal()) ? 256 : 128;
        }
        if (i0Var2.Z(i5 & 1, (i5 & 147) != 146)) {
            i0Var = i0Var2;
            com.facebook.internal.x.g(i2 + RemoteSettings.FORWARD_SLASH_STRING + i3, TextStyleV2.OVERLINE_NEUTRAL_BLACK, textColor, null, 1, null, 0, false, null, false, null, null, null, i0Var, (i5 & 896) | 24624, 0, 8168);
        } else {
            i0Var = i0Var2;
            i0Var.c0();
        }
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new Function2() { // from class: in.swiggy.android.widget.grid.compose.z0
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).intValue();
                    int iT = androidx.compose.runtime.j.t(i4 | 1);
                    f.g(i2, i3, textColor, (androidx.compose.runtime.m) obj, iT);
                    return Unit.f87273a;
                }
            };
        }
    }

    public static final void h(final boolean z, final i1 i1Var, final List list, final int i2, final int i3, final LinkedHashMap linkedHashMap, final Float f2, final Float f3, final float f4, final in.swiggy.android.widget.compose.kit.k0 k0Var, final Function0 function0, final androidx.compose.foundation.lazy.d0 d0Var, final boolean z2, final androidx.compose.foundation.gestures.c0 c0Var, final j1 j1Var, final boolean z3, final androidx.compose.ui.unit.g gVar, final androidx.compose.ui.q qVar, androidx.compose.runtime.m mVar, final int i4, final int i5) {
        androidx.compose.foundation.gestures.c0 c0Var2;
        Object objValueOf;
        c2 c2Var;
        androidx.compose.runtime.i0 i0Var = (androidx.compose.runtime.i0) mVar;
        i0Var.l0(-1749292303);
        int i6 = (i0Var.h(z) ? 4 : 2) | i4;
        if ((i4 & 48) == 0) {
            i6 |= i0Var.g(i1Var) ? 32 : 16;
        }
        if ((i4 & 384) == 0) {
            i6 |= i0Var.i(list) ? 256 : 128;
        }
        if ((i4 & 3072) == 0) {
            i6 |= i0Var.e(i2) ? Barcode.FORMAT_PDF417 : 1024;
        }
        int i7 = i6 | (i0Var.e(i3) ? 16384 : 8192);
        boolean zI = i0Var.i(linkedHashMap);
        int i8 = Streams.DEFAULT_BUFFER_SIZE;
        int i9 = i7 | (zI ? 131072 : 65536);
        Float f5 = f2;
        Float f6 = f3;
        float f7 = f4;
        in.swiggy.android.widget.compose.kit.k0 k0Var2 = k0Var;
        int i10 = i9 | (i0Var.g(f5) ? 1048576 : 524288) | (i0Var.g(f6) ? 8388608 : 4194304) | (i0Var.d(f7) ? 67108864 : 33554432) | (i0Var.g(k0Var2) ? 536870912 : 268435456);
        Function0 function1 = function0;
        int i11 = i5 | (i0Var.i(function1) ? 4 : 2);
        if ((i5 & 48) == 0) {
            i11 |= i0Var.g(d0Var) ? 32 : 16;
        }
        int i12 = i11 | (i0Var.h(z2) ? 256 : 128) | (i0Var.g(c0Var) ? Barcode.FORMAT_PDF417 : 1024);
        if ((i5 & 24576) == 0) {
            i12 |= (32768 & i5) == 0 ? i0Var.g(j1Var) : i0Var.i(j1Var) ? 16384 : 8192;
        }
        if ((196608 & i5) == 0) {
            if (i0Var.h(z3)) {
                i8 = 131072;
            }
            i12 |= i8;
        }
        int i13 = i12 | (i0Var.g(gVar) ? 1048576 : 524288) | (i0Var.g(qVar) ? 8388608 : 4194304);
        if (!i0Var.Z(i10 & 1, ((i10 & 306783379) == 306783378 && (i13 & 4793491) == 4793490) ? false : true)) {
            i0Var.c0();
        } else if (z) {
            i0Var.j0(1966801006);
            androidx.compose.ui.q qVarE = n2.e(qVar, 1.0f);
            float f8 = i1Var.p;
            if (f8 < in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO) {
                f8 = 0.0f;
            }
            float f9 = i1Var.q;
            if (f9 < in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO) {
                f9 = 0.0f;
            }
            float f10 = i1Var.r;
            if (f10 < in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO) {
                f10 = 0.0f;
            }
            float f11 = i1Var.s;
            if (f11 < in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO) {
                f11 = 0.0f;
            }
            androidx.compose.ui.q qVarN = androidx.compose.foundation.layout.k.n(qVarE, f8, f9, f10, f11);
            i2 i2VarA = g2.a(new androidx.compose.foundation.layout.h(i1Var.f71626j, true, new androidx.appcompat.app.c0(false)), androidx.compose.ui.b.f6887j, i0Var, 0);
            int iHashCode = Long.hashCode(i0Var.T);
            androidx.compose.runtime.internal.k kVarM = i0Var.m();
            androidx.compose.ui.q qVarD = androidx.compose.ui.j.d(i0Var, qVarN);
            androidx.compose.ui.node.g.N0.getClass();
            Function0 function2 = androidx.compose.ui.node.f.b;
            i0Var.n0();
            if (i0Var.S) {
                i0Var.l(function2);
            } else {
                i0Var.w0();
            }
            androidx.compose.runtime.j.r(i0Var, i2VarA, androidx.compose.ui.node.f.f7797g);
            androidx.compose.runtime.j.r(i0Var, kVarM, androidx.compose.ui.node.f.f7796f);
            androidx.compose.runtime.j.r(i0Var, Integer.valueOf(iHashCode), androidx.compose.ui.node.f.f7800j);
            androidx.compose.runtime.j.q(i0Var, androidx.compose.ui.node.f.f7801k);
            androidx.compose.runtime.j.r(i0Var, qVarD, androidx.compose.ui.node.f.f7794d);
            i0Var.j0(-764827210);
            int i14 = 0;
            while (i14 < i2) {
                Iterator it = ((Iterable) list.get(i14)).iterator();
                do {
                    objValueOf = null;
                    if (!it.hasNext()) {
                        break;
                    }
                    l lVar = (l) it.next();
                    if (lVar != null && (c2Var = lVar.b) != null) {
                        objValueOf = c2Var.k();
                    }
                } while (objValueOf == null);
                if (objValueOf == null) {
                    objValueOf = Integer.valueOf(i14);
                }
                i0Var.g0(-1364508823, i0Var.L(i0Var.L(i1Var.f71619c, Integer.valueOf(i14)), objValueOf));
                int i15 = i10 >> 3;
                int i16 = i10 << 3;
                int i17 = ((i10 >> 27) & 14) | ((i13 << 3) & 112);
                int i18 = i10;
                Float f12 = f5;
                Function0 function3 = function1;
                Float f13 = f6;
                androidx.compose.runtime.i0 i0Var2 = i0Var;
                c(i1Var, list, i14, false, gVar, i3, linkedHashMap, f12, f13, f7, k0Var2, function3, i0Var2, (i15 & 112) | (i15 & 14) | 3072 | ((i13 >> 6) & 57344) | (i16 & 458752) | (i16 & 3670016) | (i16 & 29360128) | (i16 & 234881024) | (i16 & 1879048192), i17);
                i0Var2.s(false);
                i14++;
                f5 = f2;
                f6 = f3;
                k0Var2 = k0Var;
                function1 = function0;
                i0Var = i0Var2;
                i10 = i18;
                f7 = f4;
            }
            androidx.appcompat.widget.a1.x(i0Var, false, true, false);
        } else {
            i0Var.j0(1968362972);
            boolean z4 = j1Var.b;
            androidx.compose.runtime.w0 w0Var = androidx.compose.runtime.l.f6605a;
            if (z4) {
                i0Var.j0(-1737611491);
                i0Var.s(false);
                c0Var2 = c0Var;
            } else {
                i0Var.j0(-1737610304);
                androidx.compose.animation.core.u uVarA = androidx.compose.animation.w1.a(i0Var);
                boolean zG = i0Var.g(uVarA);
                Object objU = i0Var.U();
                if (zG || objU == w0Var) {
                    objU = new androidx.compose.foundation.gestures.j(uVarA);
                    i0Var.t0(objU);
                }
                i0Var.s(false);
                c0Var2 = (androidx.compose.foundation.gestures.j) objU;
            }
            float f14 = i1Var.p;
            if (f14 < in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO) {
                f14 = 0.0f;
            }
            float f15 = i1Var.q;
            if (f15 < in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO) {
                f15 = 0.0f;
            }
            float f16 = i1Var.r;
            if (f16 < in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO) {
                f16 = 0.0f;
            }
            float f17 = i1Var.s;
            if (f17 < in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO) {
                f17 = 0.0f;
            }
            androidx.compose.foundation.layout.c2 c2Var2 = new androidx.compose.foundation.layout.c2(f14, f15, f16, f17);
            androidx.compose.foundation.layout.h hVar = new androidx.compose.foundation.layout.h(i1Var.f71626j, true, new androidx.appcompat.app.c0(false));
            boolean zI2 = ((i10 & 1879048192) == 536870912) | ((i10 & 7168) == 2048) | ((i13 & 458752) == 131072) | i0Var.i(list) | ((i10 & 112) == 32) | ((i13 & 3670016) == 1048576) | ((i10 & 57344) == 16384) | i0Var.i(linkedHashMap) | ((i10 & 3670016) == 1048576) | ((i10 & 29360128) == 8388608) | ((i10 & 234881024) == 67108864) | ((i13 & 14) == 4);
            Object objU2 = i0Var.U();
            if (zI2 || objU2 == w0Var) {
                Function1 function4 = new Function1() { // from class: in.swiggy.android.widget.grid.compose.o0
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        androidx.compose.foundation.lazy.l lVar2 = (androidx.compose.foundation.lazy.l) obj;
                        lVar2.getClass();
                        final boolean z5 = z3;
                        final List list2 = list;
                        final i1 i1Var2 = i1Var;
                        androidx.compose.foundation.pager.s sVar = new androidx.compose.foundation.pager.s(z5, list2, i1Var2, 5);
                        androidx.activity.compose.h hVar2 = new androidx.activity.compose.h(z5, list2, 6);
                        final androidx.compose.ui.unit.g gVar2 = gVar;
                        final int i19 = i3;
                        final LinkedHashMap linkedHashMap2 = linkedHashMap;
                        final Float f18 = f2;
                        final Float f19 = f3;
                        final float f20 = f4;
                        final in.swiggy.android.widget.compose.kit.k0 k0Var3 = k0Var;
                        final Function0 function5 = function0;
                        lVar2.n(i2, sVar, hVar2, new androidx.compose.runtime.internal.f(new kotlin.jvm.functions.d() { // from class: in.swiggy.android.widget.grid.compose.s0
                            @Override // kotlin.jvm.functions.d
                            public final Object invoke(Object obj2, Object obj3, Object obj4, Object obj5) {
                                int iIntValue = ((Integer) obj3).intValue();
                                androidx.compose.runtime.m mVar2 = (androidx.compose.runtime.m) obj4;
                                int iIntValue2 = ((Integer) obj5).intValue();
                                ((androidx.compose.foundation.lazy.d) obj2).getClass();
                                if ((iIntValue2 & 48) == 0) {
                                    iIntValue2 |= ((androidx.compose.runtime.i0) mVar2).e(iIntValue) ? 32 : 16;
                                }
                                androidx.compose.runtime.i0 i0Var3 = (androidx.compose.runtime.i0) mVar2;
                                if (i0Var3.Z(iIntValue2 & 1, (iIntValue2 & 145) != 144)) {
                                    f.c(i1Var2, list2, iIntValue, z5, gVar2, i19, linkedHashMap2, f18, f19, f20, k0Var3, function5, i0Var3, (iIntValue2 << 3) & 896, 0);
                                } else {
                                    i0Var3.c0();
                                }
                                return Unit.f87273a;
                            }
                        }, true, -1133632919));
                        return Unit.f87273a;
                    }
                };
                i0Var.t0(function4);
                objU2 = function4;
            }
            i0Var = i0Var;
            androidx.compose.foundation.lazy.s.c(qVar, d0Var, c2Var2, hVar, null, c0Var2, z2, null, (Function1) objU2, i0Var, ((i13 >> 21) & 14) | (i13 & 112) | ((i13 << 15) & 29360128), 296);
            i0Var.s(false);
        }
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new Function2() { // from class: in.swiggy.android.widget.grid.compose.p0
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iT = androidx.compose.runtime.j.t(i4 | 1);
                    int iT2 = androidx.compose.runtime.j.t(i5);
                    f.h(z, i1Var, list, i2, i3, linkedHashMap, f2, f3, f4, k0Var, function0, d0Var, z2, c0Var, j1Var, z3, gVar, qVar, (androidx.compose.runtime.m) obj, iT, iT2);
                    return Unit.f87273a;
                }
            };
        }
    }

    public static final void i(final f0 f0Var, final float f2, final float f3, androidx.compose.runtime.m mVar, final int i2) {
        long jM1;
        androidx.compose.runtime.i0 i0Var = (androidx.compose.runtime.i0) mVar;
        i0Var.l0(1977367474);
        int i3 = (i0Var.g(f0Var) ? 4 : 2) | i2 | (i0Var.d(f2) ? 32 : 16);
        if ((i2 & 384) == 0) {
            i3 |= i0Var.d(f3) ? 256 : 128;
        }
        if (i0Var.Z(i3 & 1, (i3 & 147) != 146)) {
            androidx.compose.ui.q qVarA = androidx.compose.ui.draw.n.a(n2.g(n2.s(androidx.compose.ui.n.b, f0Var.f71568a), f0Var.b), androidx.compose.foundation.shape.g.a(50));
            androidx.compose.ui.graphics.a0 a0VarE0 = com.payu.otpparser.d.e0(f0Var.f71570d);
            if (a0VarE0 == null) {
                i0Var.j0(1874608768);
                i0Var.j0(468356887);
                in.swiggy.android.dls.compose.theme.w wVar = (in.swiggy.android.dls.compose.theme.w) i0Var.k(in.swiggy.android.dls.compose.theme.i0.b);
                i0Var.s(false);
                jM1 = wVar.m1();
                i0Var.s(false);
            } else {
                i0Var.j0(1874606753);
                i0Var.s(false);
                jM1 = a0VarE0.f7017a;
            }
            androidx.compose.foundation.layout.z2.a(androidx.compose.foundation.p.d(qVarA, jM1, androidx.compose.ui.graphics.i0.b), null, false, androidx.compose.runtime.internal.g.d(-958461028, new com.swiggy.android.dw.renderer.compose.view.s(f3, f2, f0Var), i0Var), i0Var, 3072, 6);
        } else {
            i0Var.c0();
        }
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new Function2() { // from class: in.swiggy.android.widget.grid.compose.y0
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iT = androidx.compose.runtime.j.t(i2 | 1);
                    f.i(f0Var, f2, f3, (androidx.compose.runtime.m) obj, iT);
                    return Unit.f87273a;
                }
            };
        }
    }

    public static final void j(int i2, androidx.compose.runtime.m mVar, Function0 function0, boolean z, boolean z2) {
        int i3;
        in.swiggy.android.dls.icon.compose.b bVar;
        androidx.compose.runtime.i0 i0Var = (androidx.compose.runtime.i0) mVar;
        i0Var.l0(-1535380458);
        if ((i2 & 6) == 0) {
            i3 = (i0Var.h(z) ? 4 : 2) | i2;
        } else {
            i3 = i2;
        }
        if ((i2 & 48) == 0) {
            i3 |= i0Var.h(z2) ? 32 : 16;
        }
        if ((i2 & 384) == 0) {
            i3 |= i0Var.i(function0) ? 256 : 128;
        }
        if (i0Var.Z(i3 & 1, (i3 & 147) != 146)) {
            androidx.compose.ui.n nVar = androidx.compose.ui.n.b;
            androidx.compose.ui.q qVarJ = com.google.android.gms.ads.y.j(n2.o(nVar, 44.0f), z ? 1.0f : 0.5f);
            androidx.compose.foundation.shape.f fVar = androidx.compose.foundation.shape.g.f4514a;
            androidx.compose.ui.q qVarA = androidx.compose.ui.draw.n.a(qVarJ, fVar);
            i0Var.j0(468356887);
            z2 z2Var = in.swiggy.android.dls.compose.theme.i0.b;
            in.swiggy.android.dls.compose.theme.w wVar = (in.swiggy.android.dls.compose.theme.w) i0Var.k(z2Var);
            i0Var.s(false);
            androidx.compose.ui.q qVarD = androidx.compose.foundation.p.d(qVarA, wVar.r0(), androidx.compose.ui.graphics.i0.b);
            i0Var.j0(468356887);
            in.swiggy.android.dls.compose.theme.w wVar2 = (in.swiggy.android.dls.compose.theme.w) i0Var.k(z2Var);
            i0Var.s(false);
            androidx.compose.ui.q qVarK = androidx.compose.foundation.p.k(androidx.compose.foundation.p.f(qVarD, 1.0f, wVar2.m1(), fVar), z, null, null, null, function0, 14);
            androidx.compose.ui.layout.z0 z0VarD = androidx.compose.foundation.layout.r.d(androidx.compose.ui.b.f6882e, false);
            int iHashCode = Long.hashCode(i0Var.T);
            androidx.compose.runtime.internal.k kVarM = i0Var.m();
            androidx.compose.ui.q qVarD2 = androidx.compose.ui.j.d(i0Var, qVarK);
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
            androidx.compose.runtime.j.r(i0Var, qVarD2, androidx.compose.ui.node.f.f7794d);
            if (z2) {
                bVar = in.swiggy.android.widget.list.label.di.a.b;
                if (bVar == null) {
                    bVar = new in.swiggy.android.dls.icon.compose.b(in.swiggy.android.dls.i.dls_generic_chevron_left_12dp);
                    in.swiggy.android.widget.list.label.di.a.b = bVar;
                }
            } else {
                bVar = androidx.transition.h.f12101d;
                if (bVar == null) {
                    bVar = new in.swiggy.android.dls.icon.compose.b(in.swiggy.android.dls.i.dls_generic_chevron_right_12dp);
                    androidx.transition.h.f12101d = bVar;
                }
            }
            in.swiggy.android.widget.grid.rxcards.view.di.b.a(bVar, null, n2.o(nVar, 12.0f), IconColor.TEXT_COLOR_MED_EMPHASIS, false, i0Var, 3504, 16);
            i0Var.s(true);
        } else {
            i0Var.c0();
        }
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new in.swiggy.android.composer.feature.addressHalfCard.ui.a(z, z2, function0, i2);
        }
    }

    public static final void k(b bVar, String str, DotState dotState, float f2, androidx.compose.ui.text.b1 b1Var, androidx.compose.runtime.m mVar, int i2) {
        Object objH;
        float f3;
        boolean z;
        Object objH2;
        float f4;
        float f5;
        Object objH3;
        long jA;
        Object objH4;
        long jA2;
        long jA3;
        a aVar = bVar.f71495i;
        a aVar2 = bVar.f71494h;
        a aVar3 = bVar.f71493g;
        dotState.getClass();
        androidx.compose.runtime.i0 i0Var = (androidx.compose.runtime.i0) mVar;
        i0Var.l0(-321009453);
        int i3 = i2 | (i0Var.i(bVar) ? 4 : 2) | (i0Var.g(str) ? 32 : 16) | (i0Var.e(dotState.ordinal()) ? 256 : 128) | (i0Var.d(f2) ? Barcode.FORMAT_PDF417 : 1024) | (i0Var.g(b1Var) ? 16384 : 8192);
        boolean z2 = false;
        if (i0Var.Z(i3 & 1, (74899 & i3) != 74898)) {
            float fL0 = ((androidx.compose.ui.unit.d) i0Var.k(androidx.compose.ui.platform.i1.f8066h)).l0();
            float f6 = ((int) (aVar3.f71477a * fL0)) / fL0;
            float f7 = ((int) (aVar2.f71477a * fL0)) / fL0;
            float f8 = ((int) (aVar.f71477a * fL0)) / fL0;
            androidx.compose.animation.core.q1 q1VarJ = u1.j(dotState, "", i0Var, ((i3 >> 6) & 14) | 48, 0);
            v1 v1Var = q1VarJ.f2630a;
            x1 x1Var = androidx.compose.animation.core.c.f2490k;
            boolean zG = q1VarJ.g();
            androidx.compose.runtime.w0 w0Var = androidx.compose.runtime.l.f6605a;
            if (zG) {
                i0Var.j0(1666827533);
                i0Var.s(false);
                objH = v1Var.h();
            } else {
                i0Var.j0(1666573488);
                boolean zG2 = i0Var.g(q1VarJ);
                Object objU = i0Var.U();
                if (zG2 || objU == w0Var) {
                    androidx.compose.runtime.snapshots.f fVarD = androidx.compose.runtime.snapshots.q.d();
                    Function1 function1E = fVarD != null ? fVarD.e() : null;
                    androidx.compose.runtime.snapshots.f fVarG = androidx.compose.runtime.snapshots.q.g(fVarD);
                    try {
                        Object objH5 = v1Var.h();
                        androidx.compose.runtime.snapshots.q.j(fVarD, fVarG, function1E);
                        i0Var.t0(objH5);
                        objU = objH5;
                        z2 = false;
                    } catch (Throwable th) {
                        androidx.compose.runtime.snapshots.q.j(fVarD, fVarG, function1E);
                        throw th;
                    }
                }
                i0Var.s(z2);
                objH = objU;
            }
            i0Var.j0(-1814579089);
            int[] iArr = e.f71556a;
            int i4 = iArr[((DotState) objH).ordinal()];
            if (i4 == 1) {
                f3 = f6;
            } else if (i4 == 2) {
                f3 = f7;
            } else {
                if (i4 != 3) {
                    androidx.work.impl.model.p.j();
                    return;
                }
                f3 = f8;
            }
            i0Var.s(false);
            androidx.compose.ui.unit.g gVar = new androidx.compose.ui.unit.g(f3);
            boolean zG3 = i0Var.g(q1VarJ);
            Object objU2 = i0Var.U();
            if (zG3 || objU2 == w0Var) {
                objU2 = androidx.compose.runtime.t.h(new androidx.compose.animation.w(q1VarJ, 16));
                i0Var.t0(objU2);
            }
            DotState dotState2 = (DotState) ((androidx.compose.runtime.y2) objU2).getValue();
            i0Var.j0(-1814579089);
            int i5 = iArr[dotState2.ordinal()];
            if (i5 != 1) {
                if (i5 == 2) {
                    f6 = f7;
                } else {
                    if (i5 != 3) {
                        androidx.work.impl.model.p.j();
                        return;
                    }
                    f6 = f8;
                }
            }
            i0Var.s(false);
            androidx.compose.ui.unit.g gVar2 = new androidx.compose.ui.unit.g(f6);
            boolean zG4 = i0Var.g(q1VarJ);
            Object objU3 = i0Var.U();
            if (zG4 || objU3 == w0Var) {
                objU3 = androidx.compose.runtime.t.h(new androidx.compose.animation.w(q1VarJ, 17));
                i0Var.t0(objU3);
            }
            ((androidx.compose.animation.core.l1) ((androidx.compose.runtime.y2) objU3).getValue()).getClass();
            i0Var.j0(1691989862);
            Object objU4 = i0Var.U();
            if (objU4 == w0Var) {
                objU4 = new androidx.compose.animation.core.x(27);
                i0Var.t0(objU4);
            }
            androidx.compose.animation.core.w1 w1VarI = androidx.compose.animation.core.c.i(MlKitException.LOW_LIGHT_AUTO_EXPOSURE_COMPUTATION_FAILURE, 0, (androidx.compose.animation.core.w) objU4, 2);
            i0Var.s(false);
            androidx.compose.animation.core.n1 n1VarG = u1.g(q1VarJ, gVar, gVar2, w1VarI, x1Var, i0Var, 196608);
            if (q1VarJ.g()) {
                z = false;
                i0Var.j0(1666827533);
                i0Var.s(false);
                objH2 = v1Var.h();
            } else {
                i0Var.j0(1666573488);
                boolean zG5 = i0Var.g(q1VarJ);
                objH2 = i0Var.U();
                if (zG5 || objH2 == w0Var) {
                    androidx.compose.runtime.snapshots.f fVarD2 = androidx.compose.runtime.snapshots.q.d();
                    Function1 function1E2 = fVarD2 != null ? fVarD2.e() : null;
                    androidx.compose.runtime.snapshots.f fVarG2 = androidx.compose.runtime.snapshots.q.g(fVarD2);
                    try {
                        Object objH6 = v1Var.h();
                        androidx.compose.runtime.snapshots.q.j(fVarD2, fVarG2, function1E2);
                        i0Var.t0(objH6);
                        objH2 = objH6;
                    } catch (Throwable th2) {
                        androidx.compose.runtime.snapshots.q.j(fVarD2, fVarG2, function1E2);
                        throw th2;
                    }
                }
                z = false;
                i0Var.s(false);
            }
            i0Var.j0(-248270840);
            int i6 = iArr[((DotState) objH2).ordinal()];
            if (i6 == 1) {
                f4 = f2;
            } else if (i6 == 2) {
                f4 = f7;
            } else {
                if (i6 != 3) {
                    androidx.work.impl.model.p.j();
                    return;
                }
                f4 = f8;
            }
            i0Var.s(z);
            androidx.compose.ui.unit.g gVar3 = new androidx.compose.ui.unit.g(f4);
            boolean zG6 = i0Var.g(q1VarJ);
            Object objU5 = i0Var.U();
            if (zG6 || objU5 == w0Var) {
                objU5 = androidx.compose.runtime.t.h(new androidx.compose.animation.w(q1VarJ, 18));
                i0Var.t0(objU5);
            }
            DotState dotState3 = (DotState) ((androidx.compose.runtime.y2) objU5).getValue();
            i0Var.j0(-248270840);
            int i7 = iArr[dotState3.ordinal()];
            if (i7 == 1) {
                f5 = f2;
            } else if (i7 == 2) {
                f5 = f7;
            } else {
                if (i7 != 3) {
                    androidx.work.impl.model.p.j();
                    return;
                }
                f5 = f8;
            }
            i0Var.s(false);
            androidx.compose.ui.unit.g gVar4 = new androidx.compose.ui.unit.g(f5);
            boolean zG7 = i0Var.g(q1VarJ);
            Object objU6 = i0Var.U();
            if (zG7 || objU6 == w0Var) {
                objU6 = androidx.compose.runtime.t.h(new androidx.compose.animation.w(q1VarJ, 19));
                i0Var.t0(objU6);
            }
            ((androidx.compose.animation.core.l1) ((androidx.compose.runtime.y2) objU6).getValue()).getClass();
            i0Var.j0(1527412273);
            Object objU7 = i0Var.U();
            if (objU7 == w0Var) {
                objU7 = new androidx.compose.animation.core.x(25);
                i0Var.t0(objU7);
            }
            androidx.compose.animation.core.w1 w1VarI2 = androidx.compose.animation.core.c.i(MlKitException.LOW_LIGHT_AUTO_EXPOSURE_COMPUTATION_FAILURE, 0, (androidx.compose.animation.core.w) objU7, 2);
            i0Var.s(false);
            androidx.compose.animation.core.n1 n1VarG2 = u1.g(q1VarJ, gVar3, gVar4, w1VarI2, x1Var, i0Var, 196608);
            x1 x1Var2 = androidx.compose.animation.core.c.f2488i;
            if (q1VarJ.g()) {
                i0Var.j0(1666827533);
                i0Var.s(false);
                objH3 = v1Var.h();
            } else {
                i0Var.j0(1666573488);
                boolean zG8 = i0Var.g(q1VarJ);
                objH3 = i0Var.U();
                if (zG8 || objH3 == w0Var) {
                    androidx.compose.runtime.snapshots.f fVarD3 = androidx.compose.runtime.snapshots.q.d();
                    Function1 function1E3 = fVarD3 != null ? fVarD3.e() : null;
                    androidx.compose.runtime.snapshots.f fVarG3 = androidx.compose.runtime.snapshots.q.g(fVarD3);
                    try {
                        Object objH7 = v1Var.h();
                        androidx.compose.runtime.snapshots.q.j(fVarD3, fVarG3, function1E3);
                        i0Var.t0(objH7);
                        objH3 = objH7;
                    } catch (Throwable th3) {
                        androidx.compose.runtime.snapshots.q.j(fVarD3, fVarG3, function1E3);
                        throw th3;
                    }
                }
                i0Var.s(false);
            }
            i0Var.j0(1212392770);
            float f9 = iArr[((DotState) objH3).ordinal()] == 1 ? 1.0f : in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
            i0Var.s(false);
            Float fValueOf = Float.valueOf(f9);
            boolean zG9 = i0Var.g(q1VarJ);
            Object objU8 = i0Var.U();
            if (zG9 || objU8 == w0Var) {
                objU8 = androidx.compose.runtime.t.h(new androidx.compose.animation.w(q1VarJ, 20));
                i0Var.t0(objU8);
            }
            DotState dotState4 = (DotState) ((androidx.compose.runtime.y2) objU8).getValue();
            i0Var.j0(1212392770);
            float f10 = iArr[dotState4.ordinal()] == 1 ? 1.0f : in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
            i0Var.s(false);
            Float fValueOf2 = Float.valueOf(f10);
            boolean zG10 = i0Var.g(q1VarJ);
            Object objU9 = i0Var.U();
            if (zG10 || objU9 == w0Var) {
                objU9 = androidx.compose.runtime.t.h(new androidx.compose.animation.w(q1VarJ, 21));
                i0Var.t0(objU9);
            }
            ((androidx.compose.animation.core.l1) ((androidx.compose.runtime.y2) objU9).getValue()).getClass();
            i0Var.j0(-695200579);
            Object objU10 = i0Var.U();
            if (objU10 == w0Var) {
                objU10 = new androidx.compose.animation.core.x(28);
                i0Var.t0(objU10);
            }
            androidx.compose.animation.core.w1 w1VarI3 = androidx.compose.animation.core.c.i(MlKitException.LOW_LIGHT_AUTO_EXPOSURE_COMPUTATION_FAILURE, 0, (androidx.compose.animation.core.w) objU10, 2);
            i0Var.s(false);
            androidx.compose.animation.core.n1 n1VarG3 = u1.g(q1VarJ, fValueOf, fValueOf2, w1VarI3, x1Var2, i0Var, 196608);
            DotState dotState5 = (DotState) ((w2) q1VarJ.f2632d).getValue();
            i0Var.j0(330621775);
            int i8 = iArr[dotState5.ordinal()];
            if (i8 == 1) {
                jA = aVar3.a();
            } else if (i8 == 2) {
                jA = aVar2.a();
            } else {
                if (i8 != 3) {
                    androidx.work.impl.model.p.j();
                    return;
                }
                jA = aVar.a();
            }
            i0Var.s(false);
            androidx.compose.ui.graphics.colorspace.b bVarG = androidx.compose.ui.graphics.a0.g(jA);
            boolean zG11 = i0Var.g(bVarG);
            Object objU11 = i0Var.U();
            if (zG11 || objU11 == w0Var) {
                int i9 = androidx.compose.ui.graphics.a0.f7016l;
                objU11 = (x1) androidx.compose.animation.u.a().invoke(bVarG);
                i0Var.t0(objU11);
            }
            x1 x1Var3 = (x1) objU11;
            if (q1VarJ.g()) {
                i0Var.j0(1666827533);
                i0Var.s(false);
                objH4 = v1Var.h();
            } else {
                i0Var.j0(1666573488);
                boolean zG12 = i0Var.g(q1VarJ);
                objH4 = i0Var.U();
                if (zG12 || objH4 == w0Var) {
                    androidx.compose.runtime.snapshots.f fVarD4 = androidx.compose.runtime.snapshots.q.d();
                    Function1 function1E4 = fVarD4 != null ? fVarD4.e() : null;
                    androidx.compose.runtime.snapshots.f fVarG4 = androidx.compose.runtime.snapshots.q.g(fVarD4);
                    try {
                        Object objH8 = v1Var.h();
                        androidx.compose.runtime.snapshots.q.j(fVarD4, fVarG4, function1E4);
                        i0Var.t0(objH8);
                        objH4 = objH8;
                    } catch (Throwable th4) {
                        androidx.compose.runtime.snapshots.q.j(fVarD4, fVarG4, function1E4);
                        throw th4;
                    }
                }
                i0Var.s(false);
            }
            i0Var.j0(330621775);
            int i10 = iArr[((DotState) objH4).ordinal()];
            if (i10 == 1) {
                jA2 = aVar3.a();
            } else if (i10 == 2) {
                jA2 = aVar2.a();
            } else {
                if (i10 != 3) {
                    androidx.work.impl.model.p.j();
                    return;
                }
                jA2 = aVar.a();
            }
            long j2 = jA2;
            i0Var.s(false);
            androidx.compose.ui.graphics.a0 a0Var = new androidx.compose.ui.graphics.a0(j2);
            boolean zG13 = i0Var.g(q1VarJ);
            Object objU12 = i0Var.U();
            if (zG13 || objU12 == w0Var) {
                objU12 = androidx.compose.runtime.t.h(new androidx.compose.animation.w(q1VarJ, 14));
                i0Var.t0(objU12);
            }
            DotState dotState6 = (DotState) ((androidx.compose.runtime.y2) objU12).getValue();
            i0Var.j0(330621775);
            int i11 = iArr[dotState6.ordinal()];
            if (i11 == 1) {
                jA3 = aVar3.a();
            } else if (i11 == 2) {
                jA3 = aVar2.a();
            } else {
                if (i11 != 3) {
                    androidx.work.impl.model.p.j();
                    return;
                }
                jA3 = aVar.a();
            }
            i0Var.s(false);
            androidx.compose.ui.graphics.a0 a0Var2 = new androidx.compose.ui.graphics.a0(jA3);
            boolean zG14 = i0Var.g(q1VarJ);
            Object objU13 = i0Var.U();
            if (zG14 || objU13 == w0Var) {
                objU13 = androidx.compose.runtime.t.h(new androidx.compose.animation.w(q1VarJ, 15));
                i0Var.t0(objU13);
            }
            ((androidx.compose.animation.core.l1) ((androidx.compose.runtime.y2) objU13).getValue()).getClass();
            i0Var.j0(366724337);
            Object objU14 = i0Var.U();
            if (objU14 == w0Var) {
                objU14 = new androidx.compose.animation.core.x(26);
                i0Var.t0(objU14);
            }
            androidx.compose.animation.core.w1 w1VarI4 = androidx.compose.animation.core.c.i(MlKitException.LOW_LIGHT_AUTO_EXPOSURE_COMPUTATION_FAILURE, 0, (androidx.compose.animation.core.w) objU14, 2);
            i0Var.s(false);
            androidx.compose.animation.core.n1 n1VarG4 = u1.g(q1VarJ, a0Var, a0Var2, w1VarI4, x1Var3, i0Var, 196608);
            float f11 = ((int) ((bVar.f71489c / 2.0f) * fL0)) / fL0;
            androidx.compose.ui.n nVar = androidx.compose.ui.n.b;
            androidx.compose.ui.q qVarS = n2.s(n2.g(androidx.compose.foundation.layout.k.m(f11, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 2, nVar), ((androidx.compose.ui.unit.g) n1VarG.getValue()).f8729a), ((androidx.compose.ui.unit.g) n1VarG2.getValue()).f8729a);
            boolean zG15 = i0Var.g(n1VarG4);
            Object objU15 = i0Var.U();
            if (zG15 || objU15 == w0Var) {
                objU15 = new defpackage.r(n1VarG4, 18);
                i0Var.t0(objU15);
            }
            androidx.compose.ui.q qVarA = androidx.compose.ui.draw.h.a(qVarS, (Function1) objU15);
            androidx.compose.ui.layout.z0 z0VarD = androidx.compose.foundation.layout.r.d(androidx.compose.ui.b.f6879a, false);
            int iHashCode = Long.hashCode(i0Var.T);
            androidx.compose.runtime.internal.k kVarM = i0Var.m();
            androidx.compose.ui.q qVarD = androidx.compose.ui.j.d(i0Var, qVarA);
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
            q5.b(str, androidx.compose.foundation.layout.w.f3660a.a(androidx.compose.foundation.layout.k.o(com.google.android.gms.ads.y.j(nVar, ((Number) n1VarG3.getValue()).floatValue()), in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 1.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 13), androidx.compose.ui.b.f6882e), 0L, 0L, null, null, 0L, null, new androidx.compose.ui.text.style.j(3), 0L, 0, false, 1, 0, null, b1Var, i0Var, (i3 >> 3) & 14, ((i3 << 6) & 3670016) | 3456, 52732);
            i0Var = i0Var;
            i0Var.s(true);
        } else {
            i0Var.c0();
        }
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new in.swiggy.android.composer.feature.referral.ui.pop.r(bVar, str, dotState, f2, b1Var, i2, 3);
        }
    }

    /* JADX WARN: Code duplicated, block: B:24:0x006e  */
    public static final o1 l(in.swiggy.android.widget.griddishfirst.view.di.a aVar, in.swiggy.android.widget.griddishfirst.view.di.a aVar2, n1 n1Var, Function1 function1) {
        Float fValueOf;
        aVar.getClass();
        aVar2.getClass();
        function1.getClass();
        float f2 = n1Var.f71685a;
        Float fM = m(f2, n1Var, function1, aVar);
        Float fM2 = m(f2, n1Var, function1, aVar2);
        if (fM2 == null && (aVar2 instanceof in.swiggy.android.widget.compose.kit.i2) && fM != null) {
            fM2 = Float.valueOf(kotlin.math.c.c(fM.floatValue() * ((in.swiggy.android.widget.compose.kit.i2) aVar2).b));
        }
        if (fM == null && (aVar instanceof h2) && fM2 != null) {
            fM = Float.valueOf(kotlin.math.c.c(fM2.floatValue() * ((h2) aVar).b));
        }
        float f3 = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
        Float fValueOf2 = null;
        if (fM == null) {
            fValueOf = null;
        } else {
            if (Math.abs(fM.floatValue()) > Float.MAX_VALUE) {
                fM = null;
            }
            if (fM != null) {
                float fFloatValue = fM.floatValue();
                if (fFloatValue < in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO) {
                    fFloatValue = 0.0f;
                }
                fValueOf = Float.valueOf(fFloatValue);
            } else {
                fValueOf = null;
            }
        }
        if (fM2 != null) {
            if (Math.abs(fM2.floatValue()) > Float.MAX_VALUE) {
                fM2 = null;
            }
            if (fM2 != null) {
                float fFloatValue2 = fM2.floatValue();
                if (fFloatValue2 >= in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO) {
                    f3 = fFloatValue2;
                }
                fValueOf2 = Float.valueOf(f3);
            }
        }
        return new o1(fValueOf, fValueOf2);
    }

    public static final Float m(float f2, n1 n1Var, Function1 function1, in.swiggy.android.widget.griddishfirst.view.di.a aVar) {
        if (aVar instanceof e2) {
            return Float.valueOf(((e2) aVar).b);
        }
        if (aVar instanceof k2) {
            return Float.valueOf(f2 * ((k2) aVar).b);
        }
        if (aVar instanceof in.swiggy.android.widget.compose.kit.j2) {
            return Float.valueOf(n1Var.b * ((in.swiggy.android.widget.compose.kit.j2) aVar).b);
        }
        if (aVar instanceof in.swiggy.android.widget.compose.kit.g2) {
            return Float.valueOf(n1Var.f71686c * ((in.swiggy.android.widget.compose.kit.g2) aVar).b);
        }
        if (!(aVar instanceof f2)) {
            if (!Intrinsics.e(aVar, l2.b) && !(aVar instanceof in.swiggy.android.widget.compose.kit.i2) && !(aVar instanceof h2)) {
                androidx.work.impl.model.p.j();
            }
            return null;
        }
        float f3 = ((f2) aVar).b;
        float fFloatValue = n1Var.f71685a - ((Number) function1.invoke(Float.valueOf(f3))).floatValue();
        float f4 = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
        if (fFloatValue < in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO) {
            fFloatValue = 0.0f;
        }
        float f5 = f2 - fFloatValue;
        if (f5 >= in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO) {
            f4 = f5;
        }
        return Float.valueOf(f4 * f3);
    }
}
