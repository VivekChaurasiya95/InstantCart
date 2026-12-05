package in.swiggy.android.docamerapaybill.fragments;

import androidx.databinding.m;
import androidx.databinding.n;
import in.swiggy.android.view.SwiggyEditText;

/* JADX INFO: loaded from: classes6.dex */
public final class h extends m {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ PayBillDineoutFragment f45390a;

    public h(PayBillDineoutFragment payBillDineoutFragment) {
        this.f45390a = payBillDineoutFragment;
    }

    @Override // androidx.databinding.m
    public final void d(int i2, n nVar) {
        PayBillDineoutFragment payBillDineoutFragment = this.f45390a;
        String str = (String) ((in.swiggy.android.docamerapaybill.viewmodels.e) payBillDineoutFragment.u1()).T1.b;
        if (str == null || str.length() == 0) {
            return;
        }
        SwiggyEditText swiggyEditTextA1 = payBillDineoutFragment.A1();
        swiggyEditTextA1.post(new com.moengage.pushbase.activities.d(18, payBillDineoutFragment.getViewLifecycleOwner().getLifecycle(), swiggyEditTextA1, str));
    }
}
