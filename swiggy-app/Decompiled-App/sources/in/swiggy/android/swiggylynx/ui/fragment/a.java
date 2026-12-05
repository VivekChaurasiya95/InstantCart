package in.swiggy.android.swiggylynx.ui.fragment;

import androidx.fragment.app.FragmentActivity;
import in.swiggy.android.activities.HomeActivity;
import in.swiggy.android.swiggylynx.ui.SwiggyLynxWebView;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* JADX INFO: loaded from: classes7.dex */
public final /* synthetic */ class a implements Function0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f65945a;
    public final /* synthetic */ LynxFragment b;

    public /* synthetic */ a(LynxFragment lynxFragment, int i2) {
        this.f65945a = i2;
        this.b = lynxFragment;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        int i2 = this.f65945a;
        int i3 = 1;
        LynxFragment lynxFragment = this.b;
        switch (i2) {
            case 0:
                h hVar = LynxFragment.Companion;
                return new in.swiggy.android.swiggylynx.mixpanel.b("LynxFragment", new a(lynxFragment, i3));
            case 1:
                return lynxFragment.O != null ? lynxFragment.u1().G : lynxFragment.v1();
            case 2:
                h hVar2 = LynxFragment.Companion;
                String value = lynxFragment.x1().getValue("enable_lynx_keyboard_callback");
                if (value == null) {
                    value = "true";
                }
                return Boolean.valueOf(com.facebook.appevents.j.O(value, true));
            case 3:
                h hVar3 = LynxFragment.Companion;
                lynxFragment.e0();
                return Unit.f87273a;
            case 4:
                h hVar4 = LynxFragment.Companion;
                return new in.swiggy.android.swiggylynx.utils.j(lynxFragment.F1());
            case 5:
                h hVar5 = LynxFragment.Companion;
                SwiggyLynxWebView swiggyLynxWebViewV1 = lynxFragment.v1();
                if (swiggyLynxWebViewV1 != null) {
                    swiggyLynxWebViewV1.k();
                }
                SwiggyLynxWebView swiggyLynxWebViewV2 = lynxFragment.v1();
                if (swiggyLynxWebViewV2 != null) {
                    swiggyLynxWebViewV2.reload();
                }
                return Unit.f87273a;
            default:
                h hVar6 = LynxFragment.Companion;
                if (lynxFragment.getActivity() instanceof HomeActivity ? ((in.swiggy.android.discovery.datamanager.c) ((in.swiggy.android.discovery.pageskeleton.datamanager.b) lynxFragment.w1().f65960l.f60456d)).y : false) {
                    lynxFragment.w1();
                    FragmentActivity fragmentActivityRequireActivity = lynxFragment.requireActivity();
                    fragmentActivityRequireActivity.getClass();
                    in.swiggy.android.notificationkit.utils.j.j(fragmentActivityRequireActivity, ((in.swiggy.koordinates.compass.core.dataModels.j) ((in.swiggy.koordinates.compass.impl.c) lynxFragment.z1()).f85010f.getValue()).f84864a);
                }
                SwiggyLynxWebView swiggyLynxWebViewV3 = lynxFragment.v1();
                if (swiggyLynxWebViewV3 != null) {
                    swiggyLynxWebViewV3.k();
                }
                SwiggyLynxWebView swiggyLynxWebViewV4 = lynxFragment.v1();
                if (swiggyLynxWebViewV4 != null) {
                    swiggyLynxWebViewV4.reload();
                }
                return Unit.f87273a;
        }
    }
}
