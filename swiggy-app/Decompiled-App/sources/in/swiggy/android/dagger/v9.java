package in.swiggy.android.dagger;

import in.swiggy.android.commons.featureFlags.IFeatureFlags;

/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class v9 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f40446a;
    public final /* synthetic */ IFeatureFlags b;

    public /* synthetic */ v9(int i2, IFeatureFlags iFeatureFlags) {
        this.f40446a = i2;
        this.b = iFeatureFlags;
    }

    public final in.swiggy.android.compose.search.suggestion.z a() {
        int i2 = this.f40446a;
        IFeatureFlags iFeatureFlags = this.b;
        switch (i2) {
            case 0:
                boolean zO = com.facebook.appevents.j.O(iFeatureFlags.getValue("search_autosuggest_remove_hit_enter"), com.facebook.appevents.j.O(in.swiggy.android.tejas.feature.listing.v.DISABLE_PARALLEL_TRANSFORMATION_DEFAULT, false));
                String value = iFeatureFlags.getValue("use_first_suggestion_on_hit_enter");
                if (value == null) {
                    value = in.swiggy.android.tejas.feature.listing.v.DISABLE_PARALLEL_TRANSFORMATION_DEFAULT;
                }
                return new in.swiggy.android.compose.search.suggestion.z(zO, com.facebook.appevents.j.O(value, false), com.facebook.appevents.j.O(iFeatureFlags.getValue("xp_food_ai_search"), com.facebook.appevents.j.O(in.swiggy.android.tejas.feature.listing.v.DISABLE_PARALLEL_TRANSFORMATION_DEFAULT, false)));
            default:
                boolean zO2 = com.facebook.appevents.j.O(iFeatureFlags.getValue("search_autosuggest_remove_hit_enter"), com.facebook.appevents.j.O(in.swiggy.android.tejas.feature.listing.v.DISABLE_PARALLEL_TRANSFORMATION_DEFAULT, false));
                String value2 = iFeatureFlags.getValue("use_first_suggestion_on_hit_enter");
                if (value2 == null) {
                    value2 = in.swiggy.android.tejas.feature.listing.v.DISABLE_PARALLEL_TRANSFORMATION_DEFAULT;
                }
                return new in.swiggy.android.compose.search.suggestion.z(zO2, com.facebook.appevents.j.O(value2, false), com.facebook.appevents.j.O(iFeatureFlags.getValue("xp_food_ai_search"), com.facebook.appevents.j.O(in.swiggy.android.tejas.feature.listing.v.DISABLE_PARALLEL_TRANSFORMATION_DEFAULT, false)));
        }
    }
}
