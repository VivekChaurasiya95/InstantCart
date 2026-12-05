package in.swiggy.android.nux.services;

import android.view.View;
import com.google.android.material.bottomsheet.BottomSheetBehavior;
import in.swiggy.android.nux.databinding.n;

/* JADX INFO: loaded from: classes6.dex */
public final class e extends com.google.android.material.bottomsheet.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ LoginSignupServices f61007a;
    public final /* synthetic */ BottomSheetBehavior b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ n f61008c;

    public e(LoginSignupServices loginSignupServices, BottomSheetBehavior bottomSheetBehavior, n nVar) {
        this.f61007a = loginSignupServices;
        this.b = bottomSheetBehavior;
        this.f61008c = nVar;
    }

    @Override // com.google.android.material.bottomsheet.b
    public final void onSlide(View view, float f2) {
    }

    @Override // com.google.android.material.bottomsheet.b
    public final void onStateChanged(View view, int i2) {
        if (i2 == 4) {
            LoginSignupServices loginSignupServices = this.f61007a;
            if (loginSignupServices.u) {
                float f2 = loginSignupServices.v;
                BottomSheetBehavior bottomSheetBehavior = this.b;
                if (f2 > bottomSheetBehavior.A() / 2.0f) {
                    double dM = loginSignupServices.M();
                    n nVar = this.f61008c;
                    if (dM != 1.8d) {
                        nVar.I.setTranslationY(-(bottomSheetBehavior.A() / 2.0f));
                    } else {
                        bottomSheetBehavior.I((int) (((double) loginSignupServices.N()) / 1.35d));
                        nVar.I.setTranslationY(-(bottomSheetBehavior.A() / 2.0f));
                    }
                }
            }
        }
    }
}
