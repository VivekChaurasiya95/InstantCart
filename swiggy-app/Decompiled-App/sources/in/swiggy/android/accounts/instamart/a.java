package in.swiggy.android.accounts.instamart;

import com.facebook.appevents.j;
import in.swiggy.android.commons.featureFlags.IFeatureFlags;
import in.swiggy.android.perfkit.perfprofiling.constants.PerformanceLevel;
import in.swiggy.android.tejas.feature.listing.v;
import kotlin.jvm.functions.Function0;

/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class a implements Function0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f29625a;
    public final /* synthetic */ IFeatureFlags b;

    public /* synthetic */ a(int i2, IFeatureFlags iFeatureFlags) {
        this.f29625a = i2;
        this.b = iFeatureFlags;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        int i2 = this.f29625a;
        IFeatureFlags iFeatureFlags = this.b;
        switch (i2) {
            case 0:
                iFeatureFlags.getClass();
                return Boolean.valueOf(j.O(iFeatureFlags.getValue("shopping_list_enabled"), j.O(v.DISABLE_PARALLEL_TRANSFORMATION_DEFAULT, false)) && j.O(iFeatureFlags.getValue("android_shopping_list_v2_enabled"), j.O(v.DISABLE_PARALLEL_TRANSFORMATION_DEFAULT, false)));
            case 1:
                iFeatureFlags.getClass();
                return Boolean.valueOf(j.O(iFeatureFlags.getValue("shopping_list_enabled"), j.O(v.DISABLE_PARALLEL_TRANSFORMATION_DEFAULT, false)) && j.O(iFeatureFlags.getValue("android_shopping_list_v2_enabled"), j.O(v.DISABLE_PARALLEL_TRANSFORMATION_DEFAULT, false)));
            case 2:
                return com.airbnb.lottie.compose.a.i(v.DISABLE_PARALLEL_TRANSFORMATION_DEFAULT, iFeatureFlags.getValue("xp_food_ai_search"), false);
            case 3:
                return com.airbnb.lottie.compose.a.h(iFeatureFlags, "android_international_login_enabled", false);
            case 4:
                in.swiggy.android.perfkit.perfprofiling.a aVar = in.swiggy.android.perfkit.perfprofiling.a.f61960a;
                PerformanceLevel performanceLevelB = in.swiggy.android.perfkit.perfprofiling.a.b(1);
                PerformanceLevel performanceLevel = PerformanceLevel.LOW;
                return Boolean.valueOf(performanceLevelB == performanceLevel && in.swiggy.android.perfkit.perfprofiling.a.b(2) == performanceLevel && in.swiggy.android.perfkit.perfprofiling.a.b(4) == performanceLevel && j.O(iFeatureFlags.getValue("xp_food_degradation"), false));
            default:
                String value = iFeatureFlags.getValue("search_is_recent_search_xp_enabled");
                return Boolean.valueOf(value != null && j.O(value, j.O(v.DISABLE_PARALLEL_TRANSFORMATION_DEFAULT, false)));
        }
    }
}
