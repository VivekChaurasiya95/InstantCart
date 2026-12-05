package in.swiggy.android.nux.loginsignup.ui.otp;

import android.content.Context;
import androidx.compose.runtime.i0;
import androidx.compose.runtime.internal.g;
import androidx.compose.runtime.l;
import androidx.compose.runtime.m;
import androidx.compose.runtime.w0;
import androidx.compose.runtime.w2;
import androidx.compose.ui.graphics.drawscope.h;
import androidx.compose.ui.n;
import androidx.compose.ui.platform.ComposeView;
import androidx.compose.ui.platform.h2;
import androidx.compose.ui.q;
import androidx.compose.ui.semantics.r;
import androidx.compose.ui.text.b1;
import androidx.compose.ui.text.font.t;
import in.swiggy.android.commons.utils.AppType;
import in.swiggy.android.utils.k;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* JADX INFO: loaded from: classes6.dex */
public final /* synthetic */ class e implements Function2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f60849a;
    public final /* synthetic */ OtpFragmentV3 b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ float f60850c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ComposeView f60851d;

    public /* synthetic */ e(OtpFragmentV3 otpFragmentV3, float f2, ComposeView composeView, int i2) {
        this.f60849a = i2;
        this.b = otpFragmentV3;
        this.f60850c = f2;
        this.f60851d = composeView;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        int i2 = this.f60849a;
        ComposeView composeView = this.f60851d;
        OtpFragmentV3 otpFragmentV3 = this.b;
        int i3 = 1;
        switch (i2) {
            case 0:
                m mVar = (m) obj;
                int iIntValue = ((Integer) obj2).intValue();
                int i4 = OtpFragmentV3.y1;
                i0 i0Var = (i0) mVar;
                if (i0Var.Z(iIntValue & 1, (iIntValue & 3) != 2)) {
                    com.facebook.appevents.internal.e.e(in.swiggy.android.apputils.c.h(null, ((in.swiggy.android.dependencyconfig.d) ((f) otpFragmentV3.u1()).v2).a(), null, 29), g.d(-1038377645, new e(otpFragmentV3, this.f60850c, composeView, i3), i0Var), i0Var, 48);
                } else {
                    i0Var.c0();
                }
                break;
            default:
                m mVar2 = (m) obj;
                int iIntValue2 = ((Integer) obj2).intValue();
                int i5 = OtpFragmentV3.y1;
                i0 i0Var2 = (i0) mVar2;
                if (i0Var2.Z(iIntValue2 & 1, (iIntValue2 & 3) != 2)) {
                    AppType appTypeA = ((in.swiggy.android.dependencyconfig.d) otpFragmentV3.v1()).a();
                    appTypeA.getClass();
                    int i6 = in.swiggy.android.nux.utils.b.f61016a[appTypeA.ordinal()];
                    float f2 = this.f60850c;
                    float f3 = i6 == 1 ? f2 : 3.0f + f2;
                    Object objU = i0Var2.U();
                    w0 w0Var = l.f6605a;
                    if (objU == w0Var) {
                        objU = new in.swiggy.android.mxn.feature.reels.analytics.a(16);
                        i0Var2.t0(objU);
                    }
                    q qVarG = h2.g(r.b(n.b, false, (Function1) objU), "myOtpViewV3");
                    String strC4 = ((f) otpFragmentV3.u1()).c4();
                    boolean zJ4 = ((f) otpFragmentV3.u1()).j4();
                    boolean zBooleanValue = ((Boolean) ((w2) ((f) otpFragmentV3.u1()).q2).getValue()).booleanValue();
                    boolean zI4 = ((f) otpFragmentV3.u1()).i4();
                    boolean zBooleanValue2 = ((Boolean) ((w2) otpFragmentV3.c0).getValue()).booleanValue();
                    Context context = composeView.getContext();
                    context.getClass();
                    androidx.dynamicanimation.animation.g gVar = new androidx.dynamicanimation.animation.g(kotlin.jvm.internal.m.T(context, in.swiggy.android.dls.f.cornerRadiusS));
                    h hVar = new h(k.d(2.0f, ((f) otpFragmentV3.u1()).Y3()), in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 0, 0, null, 30);
                    b1 b1VarB = b1.b(com.google.android.gms.dynamite.f.q0(i0Var2).f44734c, 0L, 0L, t.f8449c, null, 0L, 0, com.google.android.gms.dynamite.f.o0(19), null, null, 16646139);
                    long jI = com.google.android.gms.dynamite.f.b0(i0Var2).I();
                    long j2 = in.swiggy.android.dls.compose.theme.a.f44644a;
                    AppType appTypeA2 = ((in.swiggy.android.dependencyconfig.d) ((f) otpFragmentV3.u1()).v2).a();
                    appTypeA2.getClass();
                    long j3 = (com.bumptech.glide.d.c0(appTypeA2) || com.bumptech.glide.d.g0(appTypeA2) || com.bumptech.glide.d.h0(appTypeA2)) ? jI : j2;
                    long jI2 = com.google.android.gms.dynamite.f.b0(i0Var2).I();
                    AppType appTypeA3 = ((in.swiggy.android.dependencyconfig.d) ((f) otpFragmentV3.u1()).v2).a();
                    appTypeA3.getClass();
                    long j4 = (com.bumptech.glide.d.c0(appTypeA3) || com.bumptech.glide.d.g0(appTypeA3) || com.bumptech.glide.d.h0(appTypeA3)) ? jI2 : j2;
                    long jI3 = com.google.android.gms.dynamite.f.b0(i0Var2).I();
                    AppType appTypeA4 = ((in.swiggy.android.dependencyconfig.d) ((f) otpFragmentV3.u1()).v2).a();
                    appTypeA4.getClass();
                    long j5 = (com.bumptech.glide.d.c0(appTypeA4) || com.bumptech.glide.d.g0(appTypeA4) || com.bumptech.glide.d.h0(appTypeA4)) ? jI3 : j2;
                    boolean zI = i0Var2.i(otpFragmentV3);
                    Object objU2 = i0Var2.U();
                    if (zI || objU2 == w0Var) {
                        objU2 = new in.swiggy.android.nux.login.b(otpFragmentV3, 4);
                        i0Var2.t0(objU2);
                    }
                    in.swiggy.android.composer.feature.onboarding.compose.otp.e.b(qVarG, 0, strC4, f2, f3, false, 0L, j3, j4, 0L, j5, zJ4, zBooleanValue, zI4, zBooleanValue2, hVar, gVar, b1VarB, (Function1) objU2, i0Var2, 0);
                } else {
                    i0Var2.c0();
                }
                break;
        }
        return Unit.f87273a;
    }
}
