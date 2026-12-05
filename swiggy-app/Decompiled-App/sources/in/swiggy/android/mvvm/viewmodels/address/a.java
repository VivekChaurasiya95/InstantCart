package in.swiggy.android.mvvm.viewmodels.address;

import in.swiggy.android.commons.featureFlags.IFeatureFlags;
import in.swiggy.android.dash.tracking.cards.viewmodels.l;

/* JADX INFO: loaded from: classes6.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final in.swiggy.android.feature.address.smartNudges.latLngCorrection.h f58028a;
    public final l b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final IFeatureFlags f58029c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final boolean f58030d;

    public a(in.swiggy.android.feature.address.smartNudges.latLngCorrection.h hVar, l lVar, IFeatureFlags iFeatureFlags) {
        iFeatureFlags.getClass();
        this.f58028a = hVar;
        this.b = lVar;
        this.f58029c = iFeatureFlags;
        this.f58030d = com.facebook.appevents.j.O(iFeatureFlags.getValue("search_bar_on_map_enabled"), false);
    }
}
