package in.swiggy.android.dagger;

import in.swiggy.android.commons.featureFlags.IFeatureFlags;

/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class t9 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f40348a;
    public final /* synthetic */ IFeatureFlags b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ in.swiggy.android.repositories.interfaces.b f40349c;

    public /* synthetic */ t9(IFeatureFlags iFeatureFlags, in.swiggy.android.repositories.interfaces.b bVar, int i2) {
        this.f40348a = i2;
        this.b = iFeatureFlags;
        this.f40349c = bVar;
    }

    public final boolean a() {
        int i2 = this.f40348a;
        in.swiggy.android.repositories.interfaces.b bVar = this.f40349c;
        IFeatureFlags iFeatureFlags = this.b;
        switch (i2) {
            case 0:
                return com.facebook.appevents.j.O(iFeatureFlags.getValue("android_enable_as_revamp_search"), com.facebook.appevents.j.O(in.swiggy.android.tejas.feature.listing.v.DISABLE_PARALLEL_TRANSFORMATION_DEFAULT, false)) && ((in.swiggy.android.repositories.saveablecontexts.h) bVar).b("search_as_revamp", in.swiggy.android.tejas.feature.listing.v.DISABLE_PARALLEL_TRANSFORMATION_DEFAULT).equals("true");
            default:
                return com.facebook.appevents.j.O(iFeatureFlags.getValue("android_enable_as_revamp_search"), com.facebook.appevents.j.O(in.swiggy.android.tejas.feature.listing.v.DISABLE_PARALLEL_TRANSFORMATION_DEFAULT, false)) && ((in.swiggy.android.repositories.saveablecontexts.h) bVar).b("search_as_revamp", in.swiggy.android.tejas.feature.listing.v.DISABLE_PARALLEL_TRANSFORMATION_DEFAULT).equals("true");
        }
    }
}
