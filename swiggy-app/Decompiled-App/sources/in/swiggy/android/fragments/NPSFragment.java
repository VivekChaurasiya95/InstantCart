package in.swiggy.android.fragments;

import android.content.SharedPreferences;
import androidx.databinding.ObservableField;
import in.swiggy.android.SwiggyApplication;
import in.swiggy.android.commons.featureFlags.IFeatureFlags;
import in.swiggy.android.dagger.w1;
import in.swiggy.android.t;

/* JADX INFO: loaded from: classes6.dex */
public class NPSFragment extends MvvmSwiggyBottomSheetFragment {
    public static final /* synthetic */ int e1 = 0;
    public in.swiggy.android.mvvm.viewmodels.account.a c1;

    @Override // in.swiggy.android.mvvm.base.MvvmBottomSheetDialogFragment
    public final in.swiggy.android.mvvm.base.a x1() {
        if (this.c1 == null) {
            if (this.Z == null) {
                in.swiggy.android.fragmentservices.impl.f fVar = new in.swiggy.android.fragmentservices.impl.f(this);
                fVar.f51562e = this;
                w1 w1Var = (w1) ((SwiggyApplication) getContext().getApplicationContext()).u();
                fVar.b = (in.swiggy.android.analytics.newrelic.b) w1Var.f40465j.get();
                fVar.f12630c = (IFeatureFlags) w1Var.f40463h.get();
                fVar.f12631d = (in.swiggy.android.commons.utils.a) w1Var.f40467l.get();
                fVar.f51563f = (SharedPreferences) w1Var.f40459d.get();
                this.Z = fVar;
            }
            in.swiggy.android.fragmentservices.impl.f fVar2 = (in.swiggy.android.fragmentservices.impl.f) this.Z;
            in.swiggy.android.mvvm.viewmodels.account.a aVar = new in.swiggy.android.mvvm.viewmodels.account.a();
            aVar.E = new ObservableField("");
            aVar.F = new ObservableField("");
            aVar.G = new ObservableField("");
            aVar.D = fVar2;
            this.c1 = aVar;
        }
        return this.c1;
    }

    @Override // in.swiggy.android.mvvm.base.MvvmBottomSheetDialogFragment
    public final int y1() {
        return t.account_nps_view;
    }

    @Override // in.swiggy.android.fragments.MvvmSwiggyBottomSheetFragment
    public final void z1() {
        w1();
    }
}
