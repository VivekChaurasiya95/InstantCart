package in.swiggy.android.fragments.dynamicWidget;

import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.FragmentActivity;
import in.swiggy.android.commoninterfaces.l;
import in.swiggy.android.commons.featureFlags.IFeatureFlags;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
public final /* synthetic */ class a implements Function0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f51391a;
    public final /* synthetic */ DynamicWidgetFragment b;

    public /* synthetic */ a(DynamicWidgetFragment dynamicWidgetFragment, int i2) {
        this.f51391a = i2;
        this.b = dynamicWidgetFragment;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        int i2 = this.f51391a;
        DynamicWidgetFragment dynamicWidgetFragment = this.b;
        switch (i2) {
            case 0:
                in.swiggy.android.commonapp.navigator.d dVar = DynamicWidgetFragment.L2;
                dagger.a aVar = dynamicWidgetFragment.n2;
                if (aVar != null) {
                    return com.airbnb.lottie.compose.a.h((IFeatureFlags) aVar.get(), "external_widget_fragment_video_transform_enabled", true);
                }
                Intrinsics.l("featureFlags");
                throw null;
            case 1:
                l lVar = dynamicWidgetFragment.p2;
                if (lVar == null) {
                    Intrinsics.l("webConstants");
                    throw null;
                }
                FragmentActivity activity = dynamicWidgetFragment.getActivity();
                AppCompatActivity appCompatActivity = activity instanceof AppCompatActivity ? (AppCompatActivity) activity : null;
                in.swiggy.android.deeplink.c cVar = dynamicWidgetFragment.q2;
                if (cVar != null) {
                    return new in.swiggy.android.fragmentservices.interfaces.a(lVar, appCompatActivity, cVar, dynamicWidgetFragment.M1(), "External Widgets", null, null, 96);
                }
                Intrinsics.l("deepLinkHandler");
                throw null;
            case 2:
                return new in.swiggy.android.feature.home.viewmodel.delegates.a((in.swiggy.android.fragmentservices.interfaces.a) dynamicWidgetFragment.x2.getF87262a());
            default:
                return DynamicWidgetFragment.u1(dynamicWidgetFragment);
        }
    }
}
