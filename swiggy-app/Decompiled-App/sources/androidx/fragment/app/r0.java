package androidx.fragment.app;

import com.newrelic.agent.android.instrumentation.androidx.navigation.NavigationController;
import in.swiggy.android.activities.HomeActivity;
import in.swiggy.android.nux.loginsignup.phonenumber.PhoneNumberFragmentV3;

/* JADX INFO: loaded from: classes.dex */
public final class r0 extends androidx.activity.d0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f10783a;
    public final /* synthetic */ Object b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ r0(Object obj, int i2) {
        super(false);
        this.f10783a = i2;
        this.b = obj;
    }

    @Override // androidx.activity.d0
    public final void handleOnBackPressed() {
        int i2 = this.f10783a;
        Object obj = this.b;
        switch (i2) {
            case 0:
                ((FragmentManager) obj).handleOnBackPressed();
                return;
            case 1:
                ((androidx.navigation.q) obj).e();
                return;
            case 2:
                HomeActivity homeActivity = (HomeActivity) obj;
                if (homeActivity.v1().v5().i()) {
                    return;
                }
                if (Boolean.valueOf(((in.swiggy.android.mvvm.home.services.o) ((in.swiggy.android.mndutils.interfaces.t) homeActivity.u1().get())).B()).equals(Boolean.TRUE)) {
                    homeActivity.v1().D5();
                    return;
                }
                setEnabled(false);
                try {
                    homeActivity.getOnBackPressedDispatcher().c();
                    return;
                } finally {
                    setEnabled(true);
                }
            default:
                PhoneNumberFragmentV3 phoneNumberFragmentV3 = (PhoneNumberFragmentV3) obj;
                if (!phoneNumberFragmentV3.e1) {
                    phoneNumberFragmentV3.requireActivity().finish();
                    return;
                }
                androidx.navigation.q qVarS = in.swiggy.android.widget.rxcards.viewmodels.rdg.h.s(phoneNumberFragmentV3);
                if (qVarS == null) {
                    qVarS.d();
                    return;
                } else {
                    NavigationController.navigateUp(qVarS);
                    return;
                }
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ r0(Object obj, boolean z, int i2) {
        super(true);
        this.f10783a = i2;
        this.b = obj;
    }
}
