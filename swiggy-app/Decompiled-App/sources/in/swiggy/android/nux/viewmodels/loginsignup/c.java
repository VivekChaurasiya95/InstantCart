package in.swiggy.android.nux.viewmodels.loginsignup;

import android.app.Activity;
import android.content.Intent;
import android.content.SharedPreferences;
import com.payu.threeDS2.constants.LoggingConstants;
import in.swiggy.android.commons.utils.w;
import in.swiggy.android.network.interceptors.v;
import in.swiggy.android.nux.services.LoginSignupServices;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: classes6.dex */
public final /* synthetic */ class c implements in.swiggy.android.tejas.oldapi.d, io.reactivex.functions.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f61059a;
    public final /* synthetic */ n b;

    public /* synthetic */ c(n nVar, int i2) {
        this.f61059a = i2;
        this.b = nVar;
    }

    @Override // io.reactivex.functions.b
    public void accept(Object obj) {
        int i2 = this.f61059a;
        n nVar = this.b;
        Throwable th = (Throwable) obj;
        switch (i2) {
            case 3:
                nVar.u4();
                nVar.I.S(0, "Not able to process your request, please try again later");
                nVar.S.f(false);
                break;
            case 4:
                nVar.C4(nVar.f4().getString(in.swiggy.android.nux_kit.c.verification_failed_error_message), true);
                break;
            case 5:
            case 6:
            default:
                nVar.C4(nVar.f4().getString(in.swiggy.android.nux_kit.c.verification_failed_error_message), true);
                break;
            case 7:
                nVar.I.S(-1, nVar.f4().getString(in.swiggy.android.nux_kit.c.something_went_wrong_try_again));
                nVar.u4();
                w.i("n", "Received failure in SendOTPRequestSetPassword", th);
                break;
        }
    }

    @Override // in.swiggy.android.tejas.oldapi.d
    public void g(Object obj) {
        int i2 = this.f61059a;
        n nVar = this.b;
        switch (i2) {
            case 0:
                in.swiggy.android.tejas.commons.api.models.a aVar = (in.swiggy.android.tejas.commons.api.models.a) obj;
                aVar.getClass();
                String statusMessage = aVar.getStatusMessage();
                if (statusMessage != null) {
                    nVar.C4(statusMessage, true);
                    nVar.v4("otp-verify-edit-number", LoggingConstants.FAILURE);
                    return;
                }
                return;
            case 1:
                w.e("n", "Request success");
                nVar.S.f(false);
                nVar.K4(false);
                return;
            case 2:
                nVar.u4();
                nVar.I.S(0, "Not able to process your request, please try again later");
                nVar.S.f(false);
                return;
            case 3:
            case 4:
            default:
                dagger.a aVar2 = nVar.p1;
                if (aVar2 == null) {
                    Intrinsics.l("userDetailsUseCase");
                    throw null;
                }
                LoginSignupServices loginSignupServices = nVar.I;
                ((in.swiggy.android.dataencryption.userdetails.g) aVar2.get()).i(nVar.O);
                if (Intrinsics.e(nVar.P, "webEditProfile")) {
                    SharedPreferences.Editor editorEdit = nVar.a4().edit();
                    editorEdit.putBoolean("refresh_edit_profile", true);
                    editorEdit.commit();
                    in.swiggy.android.mvvm.services.m mVar = (in.swiggy.android.mvvm.services.m) loginSignupServices.f12629a;
                    Activity activity = mVar.getActivity();
                    if (activity != null) {
                        activity.setResult(-1, new Intent());
                    }
                    Activity activity2 = mVar.getActivity();
                    if (activity2 != null) {
                        activity2.finish();
                    }
                } else {
                    loginSignupServices.P();
                }
                nVar.v4("otp-verify-edit-number", "success");
                return;
            case 5:
                in.swiggy.android.tejas.commons.api.models.a aVar3 = (in.swiggy.android.tejas.commons.api.models.a) obj;
                if (nVar.c1 == null) {
                    Intrinsics.l("tidRecorder");
                    throw null;
                }
                String tid = aVar3.getTid();
                v.y(tid != null ? StringsKt.u0(tid).toString() : null, "api/v1/user/mobile/{number}", nVar.d4());
                nVar.I.W(new d(nVar, 4));
                nVar.K4(false);
                return;
            case 6:
                in.swiggy.android.tejas.commons.api.models.a aVar4 = (in.swiggy.android.tejas.commons.api.models.a) obj;
                aVar4.getClass();
                String statusMessage2 = aVar4.getStatusMessage();
                if (statusMessage2 != null) {
                    nVar.C4(statusMessage2, true);
                    nVar.v4("otp-verify-edit-number", LoggingConstants.FAILURE);
                    return;
                }
                return;
        }
    }
}
