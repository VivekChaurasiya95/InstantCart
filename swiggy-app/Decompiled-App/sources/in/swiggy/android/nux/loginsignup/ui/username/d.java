package in.swiggy.android.nux.loginsignup.ui.username;

import androidx.constraintlayout.widget.ConstraintLayout;
import in.swiggy.android.nux.databinding.y;
import in.swiggy.android.view.l;
import kotlin.Lazy;
import kotlin.LazyKt;

/* JADX INFO: loaded from: classes6.dex */
public final class d implements in.swiggy.android.nux.onboarding.services.interfaces.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public l f60856a;
    public final Lazy b;

    public d(SignUpFragmentV3 signUpFragmentV3) {
        signUpFragmentV3.getClass();
        this.b = LazyKt.lazy(new c(signUpFragmentV3, 1));
    }

    @Override // in.swiggy.android.nux.onboarding.services.interfaces.a
    public final void a(String str) {
        str.getClass();
        l lVar = this.f60856a;
        ConstraintLayout constraintLayout = ((y) this.b.getF87262a()).y;
        constraintLayout.getClass();
        this.f60856a = in.swiggy.android.notificationkit.processors.b.I(lVar, constraintLayout, str, 0);
    }
}
