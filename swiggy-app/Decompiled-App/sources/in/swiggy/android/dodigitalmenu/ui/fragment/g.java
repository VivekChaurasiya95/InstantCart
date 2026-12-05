package in.swiggy.android.dodigitalmenu.ui.fragment;

import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.ViewModelProvider;
import in.swiggy.android.dagger.d2;
import in.swiggy.android.dodigitalmenu.ui.activity.DoDigitalMenuActivity;
import in.swiggy.android.dodigitalmenu.viewmodel.e0;
import in.swiggy.dls.do_component_kit.sideNavigationMenuBarWidget.ui.SideNavigationMenuBarWidget;
import in.swiggy.dls.dodigitalmenu.databinding.q;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.u1;

/* JADX INFO: loaded from: classes6.dex */
public final /* synthetic */ class g implements Function0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f46196a;
    public final /* synthetic */ Fragment b;

    public /* synthetic */ g(Fragment fragment, int i2) {
        this.f46196a = i2;
        this.b = fragment;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        SideNavigationMenuBarWidget sideNavigationMenuBarWidget;
        int i2 = this.f46196a;
        Fragment fragment = this.b;
        switch (i2) {
            case 0:
                DoDigitalMenuFragment doDigitalMenuFragment = (DoDigitalMenuFragment) fragment;
                j jVar = DoDigitalMenuFragment.Companion;
                FragmentActivity fragmentActivityRequireActivity = doDigitalMenuFragment.requireActivity();
                DoDigitalMenuActivity doDigitalMenuActivity = fragmentActivityRequireActivity instanceof DoDigitalMenuActivity ? (DoDigitalMenuActivity) fragmentActivityRequireActivity : null;
                if (doDigitalMenuActivity == null) {
                    return null;
                }
                d2 d2Var = doDigitalMenuFragment.V1;
                if (d2Var != null) {
                    return (in.swiggy.android.dodigitalmenu.viewmodel.l) new ViewModelProvider(doDigitalMenuActivity, new in.swiggy.android.mvvm.utils.i(d2Var)).get(in.swiggy.android.dodigitalmenu.viewmodel.l.class);
                }
                Intrinsics.l("activityViewModelProvider");
                throw null;
            case 1:
                DoDigitalMenuFragment doDigitalMenuFragment2 = (DoDigitalMenuFragment) fragment;
                q qVar = doDigitalMenuFragment2.c0;
                if (qVar != null && (sideNavigationMenuBarWidget = qVar.D) != null) {
                    sideNavigationMenuBarWidget.i();
                }
                e0 e0Var = (e0) doDigitalMenuFragment2.u1();
                u1 u1Var = e0Var.b3;
                if (u1Var != null) {
                    u1Var.e(null);
                }
                e0Var.b3 = null;
                e0Var.Q2.postValue(in.swiggy.android.dodigitalmenu.model.k.f45982a);
                return Unit.f87273a;
            case 2:
                DoDigitalMenuFragment doDigitalMenuFragment3 = (DoDigitalMenuFragment) fragment;
                doDigitalMenuFragment3.A1 = true;
                doDigitalMenuFragment3.I1();
                return Unit.f87273a;
            default:
                FragmentActivity fragmentActivityRequireActivity2 = ((DoDigitalMenuSearchFragment) fragment).requireActivity();
                if (fragmentActivityRequireActivity2 instanceof DoDigitalMenuActivity) {
                    ((DoDigitalMenuActivity) fragmentActivityRequireActivity2).getSupportFragmentManager().popBackStack();
                }
                return Unit.f87273a;
        }
    }
}
