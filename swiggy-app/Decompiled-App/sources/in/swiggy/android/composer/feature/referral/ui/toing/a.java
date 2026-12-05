package in.swiggy.android.composer.feature.referral.ui.toing;

import android.content.Context;
import androidx.compose.animation.core.e1;
import androidx.compose.foundation.layout.a0;
import androidx.compose.foundation.layout.n1;
import androidx.compose.foundation.layout.n2;
import androidx.compose.runtime.i0;
import androidx.compose.runtime.y1;
import androidx.compose.runtime.y2;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import androidx.compose.ui.platform.i1;
import com.google.mlkit.vision.barcode.common.Barcode;
import com.newrelic.agent.android.util.Streams;
import in.swiggy.android.commons.utils.imageutil.BusinessLine;
import in.swiggy.android.compose.screen.host.yf;
import in.swiggy.android.compose.search.result.filters.j0;
import in.swiggy.android.composer.feature.referral.data.n0;
import in.swiggy.android.composer.feature.referral.data.t0;
import in.swiggy.android.dls.compose.theme.d0;
import in.swiggy.android.dls.compose.theme.e0;
import in.swiggy.android.dls.textview.TextColor;
import in.swiggy.android.dls.textview.TextStyleV2;
import in.swiggy.android.dls.theme.ThemeColorMode;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* JADX INFO: loaded from: classes5.dex */
public abstract class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final androidx.compose.runtime.internal.f f38627a = new androidx.compose.runtime.internal.f(new yf(13), false, 1636857454);

    public static final void a(androidx.compose.ui.q qVar, t0 t0Var, androidx.compose.runtime.m mVar, int i2) {
        i0 i0Var;
        i0 i0Var2 = (i0) mVar;
        i0Var2.l0(-1160169652);
        int i3 = (i0Var2.g(qVar) ? 4 : 2) | i2 | (i0Var2.g(t0Var) ? 32 : 16);
        if (i0Var2.Z(i3 & 1, (i3 & 19) != 18)) {
            String str = t0Var.f38281a;
            String str2 = t0Var.b;
            String str3 = t0Var.f38282c;
            a0 a0VarA = androidx.compose.foundation.layout.z.a(androidx.compose.foundation.layout.k.f3587c, androidx.compose.ui.b.n, i0Var2, 48);
            int iHashCode = Long.hashCode(i0Var2.T);
            androidx.compose.runtime.internal.k kVarM = i0Var2.m();
            androidx.compose.ui.q qVarD = androidx.compose.ui.j.d(i0Var2, qVar);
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
            androidx.compose.runtime.j.r(i0Var2, Integer.valueOf(iHashCode), androidx.compose.ui.node.f.f7800j);
            androidx.compose.runtime.j.q(i0Var2, androidx.compose.ui.node.f.f7801k);
            androidx.compose.runtime.j.r(i0Var2, qVarD, androidx.compose.ui.node.f.f7794d);
            b(0, i0Var2, null, str);
            n1.a(i0Var2, n2.g(androidx.compose.ui.n.b, 8.0f));
            com.facebook.internal.x.g(str2, TextStyleV2.HEADER2_NEUTRAL_BOLD, TextColor.TEXT_COLOR_HIGH_EMPHASIS, null, 1, new androidx.compose.ui.text.style.j(3), 2, false, null, false, null, null, null, i0Var2, 1597872, 0, 8072);
            com.facebook.internal.x.g(str3, TextStyleV2.BODY1_NEUTRAL_REGULAR, TextColor.TEXT_COLOR_MED_EMPHASIS, null, 1, new androidx.compose.ui.text.style.j(3), 2, false, null, false, null, null, null, i0Var2, 1597872, 0, 8072);
            i0Var = i0Var2;
            i0Var.s(true);
        } else {
            i0Var = i0Var2;
            i0Var.c0();
        }
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new j0(qVar, t0Var, i2, 19);
        }
    }

    public static final void b(int i2, androidx.compose.runtime.m mVar, androidx.compose.ui.q qVar, String str) {
        String str2;
        i0 i0Var;
        androidx.compose.ui.q qVar2;
        int i3;
        int i4;
        i0 i0Var2 = (i0) mVar;
        i0Var2.l0(1867548222);
        int i5 = i2 | 6 | (i0Var2.g(str) ? 32 : 16);
        if (i0Var2.Z(i5 & 1, (i5 & 19) != 18)) {
            androidx.compose.ui.unit.d dVar = (androidx.compose.ui.unit.d) i0Var2.k(i1.f8066h);
            Context context = (Context) i0Var2.k(AndroidCompositionLocals_androidKt.b);
            int iS = dVar.S(104.0f);
            int iS2 = dVar.S(24.0f);
            boolean z = (i5 & 112) == 32;
            Object objU = i0Var2.U();
            if (z || objU == androidx.compose.runtime.l.f6605a) {
                i3 = iS2;
                i4 = iS;
                objU = in.swiggy.android.commons.utils.imageutil.g.j(context, str, i4, i3, false, false, false, BusinessLine.Food, false, false, 1728);
                i0Var2.t0(objU);
            } else {
                i3 = iS2;
                i4 = iS;
            }
            androidx.compose.runtime.internal.f fVarD = androidx.compose.runtime.internal.g.d(2025299991, new yf(15), i0Var2);
            androidx.compose.ui.n nVar = androidx.compose.ui.n.b;
            i0Var = i0Var2;
            qVar2 = nVar;
            str2 = str;
            in.swiggy.android.composer.common.g.g((String) objU, i4, i3, androidx.compose.ui.layout.o.b, fVarD, null, n2.p(nVar, 104.0f, 24.0f), in.swiggy.android.commons.utils.imageutil.g.f(str, false, null, 56), null, null, i0Var, 224256, 768);
        } else {
            str2 = str;
            i0Var = i0Var2;
            i0Var.c0();
            qVar2 = qVar;
        }
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new in.swiggy.android.composer.feature.onboarding.compose.giftreveal.b(qVar2, str2, i2, 2);
        }
    }

    public static final void c(final y2 y2Var, final int i2, final Function1 function1, final Function1 function2, final Function0 function0, final Function0 function3, final Function2 function4, final Function2 function5, final Function2 function6, final Function0 function7, final Function1 function8, final Function1 function9, final Function1 function10, final Function0 function11, final Function0 function12, androidx.compose.runtime.m mVar, final int i3, final int i4) {
        final Function1 function13;
        Function1 function14;
        int i5;
        y2Var.getClass();
        function1.getClass();
        function2.getClass();
        function0.getClass();
        function3.getClass();
        function4.getClass();
        function5.getClass();
        function6.getClass();
        function7.getClass();
        function8.getClass();
        function9.getClass();
        function10.getClass();
        function11.getClass();
        function12.getClass();
        i0 i0Var = (i0) mVar;
        i0Var.l0(908893377);
        int i6 = (i0Var.g(y2Var) ? 4 : 2) | i3 | (i0Var.e(i2) ? 32 : 16);
        if ((i3 & 384) == 0) {
            function13 = function1;
            i6 |= i0Var.i(function13) ? 256 : 128;
        } else {
            function13 = function1;
        }
        if ((i3 & 3072) == 0) {
            function14 = function2;
            i6 |= i0Var.i(function14) ? Barcode.FORMAT_PDF417 : 1024;
        } else {
            function14 = function2;
        }
        if ((i3 & 24576) == 0) {
            i6 |= i0Var.i(function0) ? 16384 : 8192;
        }
        if ((i3 & 196608) == 0) {
            i6 |= i0Var.i(function3) ? 131072 : Streams.DEFAULT_BUFFER_SIZE;
        }
        if ((i3 & 1572864) == 0) {
            i6 |= i0Var.i(function4) ? 1048576 : 524288;
        }
        if ((i3 & 12582912) == 0) {
            i6 |= i0Var.i(function5) ? 8388608 : 4194304;
        }
        if ((i3 & 100663296) == 0) {
            i6 |= i0Var.i(function6) ? 67108864 : 33554432;
        }
        if ((i3 & 805306368) == 0) {
            i6 |= i0Var.i(function7) ? 536870912 : 268435456;
        }
        if ((i4 & 6) == 0) {
            i5 = i4 | (i0Var.i(function8) ? 4 : 2);
        } else {
            i5 = i4;
        }
        if ((i4 & 48) == 0) {
            i5 |= i0Var.i(function9) ? 32 : 16;
        }
        if ((i4 & 384) == 0) {
            i5 |= i0Var.i(function10) ? 256 : 128;
        }
        if ((i4 & 3072) == 0) {
            i5 |= i0Var.i(function11) ? Barcode.FORMAT_PDF417 : 1024;
        }
        if ((i4 & 24576) == 0) {
            i5 |= i0Var.i(function12) ? 16384 : 8192;
        }
        if (i0Var.Z(i6 & 1, ((i6 & 306783379) == 306783378 && (i5 & 9363) == 9362) ? false : true)) {
            final Function1 function15 = function14;
            com.facebook.appevents.internal.e.e(ThemeColorMode.POP, androidx.compose.runtime.internal.g.d(-1094193034, new Function2() { // from class: in.swiggy.android.composer.feature.referral.ui.toing.u
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    androidx.compose.runtime.m mVar2 = (androidx.compose.runtime.m) obj;
                    int iIntValue = ((Integer) obj2).intValue();
                    i0 i0Var2 = (i0) mVar2;
                    if (i0Var2.Z(iIntValue & 1, (iIntValue & 3) != 2)) {
                        float fN0 = ((androidx.compose.ui.unit.d) i0Var2.k(i1.f8066h)).n0(i2);
                        i0Var2.j0(1043118094);
                        d0 d0Var = (d0) i0Var2.k(e0.f44707a);
                        i0Var2.s(false);
                        d0Var.getClass();
                        float f2 = fN0 + 20.0f;
                        y2 y2Var2 = y2Var;
                        Object value = y2Var2.getValue();
                        boolean z = value instanceof in.swiggy.android.composer.feature.referral.data.r;
                        Function1 function16 = function10;
                        Function0 function17 = function3;
                        if (z) {
                            i0Var2.j0(1697408547);
                            function16.invoke(Boolean.FALSE);
                            b.e(function17, f2, null, i0Var2, 0);
                            i0Var2.s(false);
                        } else if (value instanceof in.swiggy.android.composer.feature.referral.data.s) {
                            i0Var2.j0(1697781601);
                            in.swiggy.android.composer.feature.referral.data.s sVar = (in.swiggy.android.composer.feature.referral.data.s) value;
                            n0 n0Var = sVar.b;
                            n0 n0Var2 = n0Var == null ? new n0("", ThemeColorMode.TOING, in.swiggy.android.composer.theme.colors.a.f38995a.e()) : n0Var;
                            List list = sVar.f38280a;
                            Function2 function18 = function5;
                            boolean zG = i0Var2.g(function18);
                            Object objU = i0Var2.U();
                            if (zG || objU == androidx.compose.runtime.l.f6605a) {
                                objU = new e1(4, function18);
                                i0Var2.t0(objU);
                            }
                            b.d(list, n0Var2, function13, function9, function15, function7, function6, function0, function17, function8, f2, function4, (Function1) objU, function16, function11, function12, i0Var2, 0);
                            i0Var2.s(false);
                        } else if (value instanceof in.swiggy.android.composer.feature.referral.data.q) {
                            i0Var2.j0(1699196906);
                            function16.invoke(Boolean.TRUE);
                            in.swiggy.android.composer.feature.referral.ui.c.b(((in.swiggy.android.composer.feature.referral.data.q) value).f38276a, f2, function17, i0Var2, 0);
                            i0Var2.s(false);
                        } else {
                            i0Var2.j0(1699532512);
                            i0Var2.s(false);
                            in.swiggy.android.commons.utils.w.l("", new Throwable(defpackage.w.j(y2Var2.getValue(), "ReferralApiState not handled: ")));
                        }
                    } else {
                        i0Var2.c0();
                    }
                    return Unit.f87273a;
                }
            }, i0Var), i0Var, 54);
        } else {
            i0Var.c0();
        }
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new Function2() { // from class: in.swiggy.android.composer.feature.referral.ui.toing.v
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iT = androidx.compose.runtime.j.t(i3 | 1);
                    int iT2 = androidx.compose.runtime.j.t(i4);
                    a.c(y2Var, i2, function1, function2, function0, function3, function4, function5, function6, function7, function8, function9, function10, function11, function12, (androidx.compose.runtime.m) obj, iT, iT2);
                    return Unit.f87273a;
                }
            };
        }
    }

    public static final void d(n0 n0Var, float f2, Function0 function0, Function0 function1, androidx.compose.runtime.m mVar, int i2) {
        function0.getClass();
        function1.getClass();
        i0 i0Var = (i0) mVar;
        i0Var.l0(735353865);
        int i3 = (i0Var.g(n0Var) ? 4 : 2) | i2 | (i0Var.d(16.0f) ? 32 : 16) | (i0Var.d(f2) ? 256 : 128) | (i0Var.d(24.0f) ? Barcode.FORMAT_PDF417 : 1024) | (i0Var.d(16.0f) ? 16384 : 8192) | (i0Var.i(function0) ? 131072 : Streams.DEFAULT_BUFFER_SIZE) | (i0Var.i(function1) ? 1048576 : 524288);
        if (i0Var.Z(i3 & 1, (599187 & i3) != 599186)) {
            com.facebook.appevents.internal.e.e(n0Var.b, androidx.compose.runtime.internal.g.d(1450611966, new y(n0Var, f2, function0, function1), i0Var), i0Var, 48);
        } else {
            i0Var.c0();
        }
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new y(n0Var, f2, function0, function1, i2);
        }
    }
}
