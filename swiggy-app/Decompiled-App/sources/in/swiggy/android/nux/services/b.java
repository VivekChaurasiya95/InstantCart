package in.swiggy.android.nux.services;

import com.google.android.material.bottomsheet.BottomSheetBehavior;
import in.swiggy.android.commons.utils.w;
import in.swiggy.android.nux.databinding.n;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: classes6.dex */
public final /* synthetic */ class b implements Function1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f61003a;
    public final /* synthetic */ LoginSignupServices b;

    public /* synthetic */ b(LoginSignupServices loginSignupServices, int i2) {
        this.f61003a = i2;
        this.b = loginSignupServices;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        int i2 = this.f61003a;
        LoginSignupServices loginSignupServices = this.b;
        switch (i2) {
            case 0:
                w.e("LoginSignupServices", "smsVerificationTimerExpired: Timer expired after 5 secs or not?");
                w.e("LoginSignupServices", "handleSmsNotVerified: Not verified SMS");
                loginSignupServices.U();
                break;
            default:
                if (((Boolean) obj).booleanValue()) {
                    int iN = (int) (((double) loginSignupServices.N()) / 0.9d);
                    n nVar = loginSignupServices.t;
                    if (nVar != null) {
                        BottomSheetBehavior bottomSheetBehaviorY = BottomSheetBehavior.y(nVar.I);
                        bottomSheetBehaviorY.I(iN);
                        bottomSheetBehaviorY.L(4);
                    }
                }
                break;
        }
        return Unit.f87273a;
    }
}
