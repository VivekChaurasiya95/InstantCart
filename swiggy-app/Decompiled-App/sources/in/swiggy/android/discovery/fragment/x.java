package in.swiggy.android.discovery.fragment;

import android.view.View;
import androidx.fragment.app.FragmentActivity;
import in.swiggy.android.activities.HomeActivity;
import in.swiggy.android.databinding.p0;
import in.swiggy.android.discovery.pageviewmodels.c0;
import in.swiggy.android.splashcommon.models.InitialSplashPage;

/* JADX INFO: loaded from: classes6.dex */
public final class x implements View.OnLayoutChangeListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f41938a = 0;
    public final /* synthetic */ HomeDiscoveryFragment b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ p0 f41939c;

    public x(p0 p0Var, HomeDiscoveryFragment homeDiscoveryFragment) {
        this.f41939c = p0Var;
        this.b = homeDiscoveryFragment;
    }

    @Override // android.view.View.OnLayoutChangeListener
    public final void onLayoutChange(View view, int i2, int i3, int i4, int i5, int i6, int i7, int i8, int i9) {
        int i10 = this.f41938a;
        HomeDiscoveryFragment homeDiscoveryFragment = this.b;
        p0 p0Var = this.f41939c;
        switch (i10) {
            case 0:
                view.removeOnLayoutChangeListener(this);
                ((c0) homeDiscoveryFragment.u1()).f5(p0Var.C.w.getHeight());
                break;
            default:
                view.removeOnLayoutChangeListener(this);
                int[] iArr = new int[2];
                if (((c0) homeDiscoveryFragment.u1()).f42200m.f64514f) {
                    p0Var.C.w.getIconIvBinding().setVisibility(4);
                    p0Var.C.w.getIconIvBinding().getLocationOnScreen(iArr);
                    FragmentActivity activity = homeDiscoveryFragment.getActivity();
                    HomeActivity homeActivity = activity instanceof HomeActivity ? (HomeActivity) activity : null;
                    if (homeActivity != null) {
                        homeActivity.G1(iArr, InitialSplashPage.Home);
                    }
                }
                break;
        }
    }

    public x(HomeDiscoveryFragment homeDiscoveryFragment, p0 p0Var) {
        this.b = homeDiscoveryFragment;
        this.f41939c = p0Var;
    }
}
