package in.swiggy.android.nux.loginsignup.ui.otp;

import defpackage.w;
import in.swiggy.android.nux.onboarding.viewmodel.OTPFragmentViewModel$Loader;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import org.json.JSONException;

/* JADX INFO: loaded from: classes6.dex */
public final /* synthetic */ class c implements Function0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f60847a;
    public final /* synthetic */ OtpFragmentV3 b;

    public /* synthetic */ c(OtpFragmentV3 otpFragmentV3, int i2) {
        this.f60847a = i2;
        this.b = otpFragmentV3;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() throws JSONException {
        int i2 = this.f60847a;
        OtpFragmentV3 otpFragmentV3 = this.b;
        switch (i2) {
            case 0:
                int i3 = OtpFragmentV3.y1;
                ((f) otpFragmentV3.u1()).s4();
                return Unit.f87273a;
            case 1:
                int i4 = OtpFragmentV3.y1;
                f fVar = (f) otpFragmentV3.u1();
                fVar.M4("via_SMS");
                fVar.p0.setValue(in.swiggy.android.dls.compose.superbutton.d.f44487a);
                fVar.e2 = true;
                fVar.v4();
                fVar.m4("click-resend-sms");
                fVar.V3();
                OTPFragmentViewModel$Loader.SmsRetry.getClass();
                fVar.s2.f(true);
                String strM = w.m(fVar.d4().getString(in.swiggy.android.nux_kit.c.otp_has_been_sent_by_sms), " \n", fVar.d4().getString(in.swiggy.android.nux_kit.c.retry_countdown_timer_text));
                String strM2 = w.m(fVar.d4().getString(in.swiggy.android.nux_kit.c.otp_has_been_sent_by_sms), " \n", fVar.d4().getString(in.swiggy.android.nux_kit.c.retry_via_text));
                if (fVar.i2) {
                    strM = fVar.d4().getString(in.swiggy.android.nux_kit.c.get_verification_code_again_in_timer);
                    strM2 = "";
                }
                fVar.w4(strM, strM2);
                return Unit.f87273a;
            case 2:
                int i5 = OtpFragmentV3.y1;
                ((f) otpFragmentV3.u1()).p4();
                return Unit.f87273a;
            default:
                int i6 = OtpFragmentV3.y1;
                return new in.swiggy.android.accounts.fragment.d(otpFragmentV3, 5);
        }
    }
}
