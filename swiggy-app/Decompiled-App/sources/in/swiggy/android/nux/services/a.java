package in.swiggy.android.nux.services;

import com.google.android.material.bottomsheet.BottomSheetBehavior;
import in.swiggy.android.mvvm.services.k;
import in.swiggy.android.nux.databinding.n;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
public final /* synthetic */ class a implements Function0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f61002a;
    public final /* synthetic */ LoginSignupServices b;

    public /* synthetic */ a(LoginSignupServices loginSignupServices, int i2) {
        this.f61002a = i2;
        this.b = loginSignupServices;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        int i2 = this.f61002a;
        LoginSignupServices loginSignupServices = this.b;
        switch (i2) {
            case 0:
                int iN = loginSignupServices.N();
                n nVar = loginSignupServices.t;
                if (nVar != null) {
                    BottomSheetBehavior bottomSheetBehaviorY = BottomSheetBehavior.y(nVar.I);
                    bottomSheetBehaviorY.I(iN);
                    bottomSheetBehaviorY.L(4);
                }
                return Unit.f87273a;
            case 1:
                return Integer.valueOf(loginSignupServices.p.getResources().getDisplayMetrics().heightPixels);
            case 2:
                loginSignupServices.R(150L, new a(loginSignupServices, 0));
                return Unit.f87273a;
            case 3:
                k kVar = loginSignupServices.f55586f;
                if (kVar != null) {
                    return Integer.valueOf(kVar.e());
                }
                Intrinsics.l("resourceServices");
                throw null;
            default:
                k kVar2 = loginSignupServices.f55586f;
                if (kVar2 != null) {
                    return Integer.valueOf(kVar2.p());
                }
                Intrinsics.l("resourceServices");
                throw null;
        }
    }
}
