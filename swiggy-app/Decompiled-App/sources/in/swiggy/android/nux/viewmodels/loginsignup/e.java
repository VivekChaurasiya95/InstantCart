package in.swiggy.android.nux.viewmodels.loginsignup;

import android.app.Activity;
import in.swiggy.android.nux.loginlimit.LoginLimitErrorActivity;
import in.swiggy.android.nux.services.LoginSignupServices;
import in.swiggy.android.tejas.oldapi.network.responses.m0;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import org.npci.upi.security.pinactivitycomponent.CLConstants;

/* JADX INFO: loaded from: classes6.dex */
public final /* synthetic */ class e implements Function0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f61061a;
    public final /* synthetic */ n b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ in.swiggy.android.tejas.commons.api.models.a f61062c;

    public /* synthetic */ e(n nVar, in.swiggy.android.tejas.commons.api.models.a aVar, int i2) {
        this.f61061a = i2;
        this.b = nVar;
        this.f61062c = aVar;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        Activity activity;
        int i2 = this.f61061a;
        in.swiggy.android.tejas.commons.api.models.a aVar = this.f61062c;
        n nVar = this.b;
        switch (i2) {
            case 0:
                LoginSignupServices loginSignupServices = nVar.I;
                loginSignupServices.J(aVar, nVar.d4());
                nVar.p4();
                m0 m0Var = (m0) aVar.getData();
                if (m0Var != null) {
                    boolean zE = Intrinsics.e(nVar.a4().getString("android_enable_abuse_breach_feature", "true"), "true");
                    if (m0Var.mSwiggyOneAbuseBreach && zE) {
                        String str = m0Var.mSwiggyOneDeviceLimit;
                        str.getClass();
                        in.swiggy.android.mvvm.services.m mVar = (in.swiggy.android.mvvm.services.m) loginSignupServices.f12629a;
                        if (mVar != null && (activity = mVar.getActivity()) != null) {
                            loginSignupServices.H();
                            int i3 = LoginLimitErrorActivity.J;
                            in.swiggy.android.feature.egregiouscart.d.a0(22, activity, CLConstants.LABEL_ACCOUNT, str);
                        }
                    } else {
                        loginSignupServices.P();
                        ((in.swiggy.android.repositories.saveablecontexts.f) nVar.d4()).q0();
                    }
                }
                break;
            default:
                LoginSignupServices loginSignupServices2 = nVar.I;
                loginSignupServices2.J(aVar, nVar.d4());
                loginSignupServices2.P();
                ((in.swiggy.android.repositories.saveablecontexts.f) nVar.d4()).q0();
                nVar.p4();
                break;
        }
        return Unit.f87273a;
    }
}
