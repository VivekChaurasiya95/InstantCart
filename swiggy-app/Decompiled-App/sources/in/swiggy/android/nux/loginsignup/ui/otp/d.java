package in.swiggy.android.nux.loginsignup.ui.otp;

import androidx.compose.runtime.h1;
import androidx.compose.runtime.i0;
import androidx.compose.runtime.l;
import androidx.compose.runtime.m;
import androidx.compose.runtime.w0;
import androidx.compose.ui.n;
import coil3.network.g;
import in.swiggy.android.composer.feature.onboarding.compose.otp.h;
import in.swiggy.android.dls.compose.superbutton.ButtonElevationConfig;
import in.swiggy.android.dls.compose.superbutton.i;
import in.swiggy.android.dls.compose.superbutton.k;
import in.swiggy.android.dls.compose.superbutton.o;
import in.swiggy.android.dls.compose.superbutton.r;
import in.swiggy.android.dls.compose.superbutton.w;
import in.swiggy.android.dls.compose.superbutton.y;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;

/* JADX INFO: loaded from: classes6.dex */
public final /* synthetic */ class d implements Function2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f60848a;
    public final /* synthetic */ OtpFragmentV3 b;

    public /* synthetic */ d(OtpFragmentV3 otpFragmentV3, int i2) {
        this.f60848a = i2;
        this.b = otpFragmentV3;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        int i2 = this.f60848a;
        w0 w0Var = l.f6605a;
        OtpFragmentV3 otpFragmentV3 = this.b;
        boolean z = false;
        switch (i2) {
            case 0:
                m mVar = (m) obj;
                int iIntValue = ((Integer) obj2).intValue();
                int i3 = OtpFragmentV3.y1;
                i0 i0Var = (i0) mVar;
                if (i0Var.Z(iIntValue & 1, (iIntValue & 3) != 2)) {
                    h1 h1VarN = g.N(((f) otpFragmentV3.u1()).A0, i0Var);
                    boolean zI = i0Var.i(otpFragmentV3);
                    Object objU = i0Var.U();
                    if (zI || objU == w0Var) {
                        objU = new c(otpFragmentV3, 1);
                        i0Var.t0(objU);
                    }
                    Function0 function0 = (Function0) objU;
                    boolean zI2 = i0Var.i(otpFragmentV3);
                    Object objU2 = i0Var.U();
                    if (zI2 || objU2 == w0Var) {
                        objU2 = new c(otpFragmentV3, 2);
                        i0Var.t0(objU2);
                    }
                    in.swiggy.android.notificationkit.processors.b.e(function0, (Function0) objU2, h1VarN, i0Var, 1573302);
                } else {
                    i0Var.c0();
                }
                break;
            case 1:
                m mVar2 = (m) obj;
                int iIntValue2 = ((Integer) obj2).intValue();
                int i4 = OtpFragmentV3.y1;
                i0 i0Var2 = (i0) mVar2;
                if (i0Var2.Z(iIntValue2 & 1, (iIntValue2 & 3) != 2)) {
                    com.facebook.appevents.internal.e.e(in.swiggy.android.apputils.c.h(null, ((in.swiggy.android.dependencyconfig.d) ((f) otpFragmentV3.u1()).v2).a(), null, 29), androidx.compose.runtime.internal.g.d(1818994122, new d(otpFragmentV3, 4), i0Var2), i0Var2, 48);
                } else {
                    i0Var2.c0();
                }
                break;
            case 2:
                m mVar3 = (m) obj;
                int iIntValue3 = ((Integer) obj2).intValue();
                int i5 = OtpFragmentV3.y1;
                i0 i0Var3 = (i0) mVar3;
                if (i0Var3.Z(iIntValue3 & 1, (iIntValue3 & 3) != 2)) {
                    com.facebook.appevents.internal.e.e(in.swiggy.android.apputils.c.h(null, ((in.swiggy.android.dependencyconfig.d) ((f) otpFragmentV3.u1()).v2).a(), null, 29), androidx.compose.runtime.internal.g.d(-2045056373, new d(otpFragmentV3, 3), i0Var3), i0Var3, 48);
                } else {
                    i0Var3.c0();
                }
                break;
            case 3:
                m mVar4 = (m) obj;
                int iIntValue4 = ((Integer) obj2).intValue();
                int i6 = OtpFragmentV3.y1;
                i0 i0Var4 = (i0) mVar4;
                if (i0Var4.Z(iIntValue4 & 1, (iIntValue4 & 3) != 2)) {
                    h.b(g.N(((f) otpFragmentV3.u1()).c1, i0Var4), i0Var4, 0);
                } else {
                    i0Var4.c0();
                }
                break;
            default:
                m mVar5 = (m) obj;
                int iIntValue5 = ((Integer) obj2).intValue();
                int i7 = OtpFragmentV3.y1;
                i0 i0Var5 = (i0) mVar5;
                if (!i0Var5.Z(1 & iIntValue5, (iIntValue5 & 3) != 2)) {
                    i0Var5.c0();
                } else if (((f) otpFragmentV3.u1()).D) {
                    i0Var5.j0(51601920);
                    o oVar = new o(null);
                    in.swiggy.android.dls.compose.superbutton.f fVar = (in.swiggy.android.dls.compose.superbutton.f) g.N(((f) otpFragmentV3.u1()).A0, i0Var5).getValue();
                    if (fVar == null) {
                        fVar = in.swiggy.android.dls.compose.superbutton.d.f44487a;
                    }
                    in.swiggy.android.dls.compose.superbutton.f fVar2 = fVar;
                    ButtonElevationConfig buttonElevationConfig = ButtonElevationConfig.OFF;
                    boolean zI3 = i0Var5.i(otpFragmentV3);
                    Object objU3 = i0Var5.U();
                    if (zI3 || objU3 == w0Var) {
                        objU3 = new c(otpFragmentV3, 0);
                        i0Var5.t0(objU3);
                    }
                    in.swiggy.android.instamart_widgets.di.b.i(new y(oVar, k.b, in.swiggy.android.dls.compose.superbutton.a.f44472c, fVar2, w.f44519a, r.b, buttonElevationConfig, "Get via Whatsapp", (String) null, (i) null, (Function0) objU3, 1792), n.b, null, null, null, null, i0Var5, 48, 60);
                    i0Var5.s(false);
                } else {
                    i0Var5.j0(52522992);
                    com.facebook.appevents.internal.e.e(in.swiggy.android.apputils.c.h(null, ((in.swiggy.android.dependencyconfig.d) ((f) otpFragmentV3.u1()).v2).a(), null, 29), androidx.compose.runtime.internal.g.d(1497094947, new d(otpFragmentV3, z ? 1 : 0), i0Var5), i0Var5, 48);
                    i0Var5.s(false);
                }
                break;
        }
        return Unit.f87273a;
    }
}
