package in.swiggy.android.feature.collection;

import android.widget.LinearLayout;
import androidx.fragment.app.FragmentActivity;
import in.swiggy.android.imCart.view.LocationChangeFragment;
import java.util.HashMap;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* JADX INFO: loaded from: classes6.dex */
public final /* synthetic */ class h implements Function0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f48055a;
    public final /* synthetic */ Object b;

    public /* synthetic */ h(Object obj, int i2) {
        this.f48055a = i2;
        this.b = obj;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        int i2 = this.f48055a;
        Object obj = this.b;
        switch (i2) {
            case 0:
                LinearLayout linearLayout = ((k) obj).f48063a.g2;
                linearLayout.getClass();
                if (linearLayout.getVisibility() != 0) {
                    linearLayout = null;
                }
                return Integer.valueOf(linearLayout != null ? linearLayout.getHeight() : 0);
            case 1:
                return Boolean.valueOf(in.swiggy.android.network.interceptors.v.t(((m0) obj).f48077a, "enable_fav_collection", "true"));
            case 2:
                int i3 = CollectionViewPagerFragment.U1;
                ((in.swiggy.android.imCart.y) ((s0) ((CollectionViewPagerFragment) obj).u1()).U3().get()).o(new in.swiggy.android.imCart.operations.d(false));
                return Unit.f87273a;
            case 3:
                int i4 = CollectionViewPagerFragment.U1;
                FragmentActivity activity = ((LocationChangeFragment) obj).getActivity();
                if (activity != null) {
                    activity.onBackPressed();
                }
                return Unit.f87273a;
            default:
                t0 t0Var = (t0) obj;
                in.swiggy.android.contextualtriggerkit.models.a aVar = (in.swiggy.android.contextualtriggerkit.models.a) t0Var.f48190e.b;
                if (aVar != null) {
                    String str = aVar.u;
                    if (str == null) {
                        str = "";
                    }
                    HashMap mapE = kotlin.collections.p0.e(new Pair("contactNo", str));
                    in.swiggy.android.listingkit.interfaces.k kVar = t0Var.b;
                    String str2 = aVar.t;
                    kVar.c(mapE, str2 != null ? str2 : "", aVar.f39071k);
                    if (t0Var.f48194i.b) {
                        in.swiggy.android.analytics.interfaces.a aVar2 = t0Var.f48189d;
                        aVar2.d(aVar2.t(t0Var.f48188c, "click-need-help-button", "-", 9999));
                    }
                }
                return Unit.f87273a;
        }
    }
}
