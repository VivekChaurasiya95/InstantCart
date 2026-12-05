package in.swiggy.android.feature.search.collections;

import androidx.databinding.ObservableField;
import com.facebook.appevents.j;
import in.swiggy.android.commons.featureFlags.IFeatureFlags;
import in.swiggy.android.dls.h;
import in.swiggy.android.mvvm.services.k;
import in.swiggy.android.tejas.commons.listing.analytics.model.AnalyticsData;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
public final class g implements in.swiggy.android.mvvm.base.a, in.swiggy.android.listingkit.interfaces.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final AnalyticsData f50221a;
    public in.swiggy.android.analytics.interfaces.a b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public k f50222c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public IFeatureFlags f50223d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final String f50224e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final ObservableField f50225f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public boolean f50226g;

    public g(in.swiggy.android.tejas.feature.listing.collection.model.f fVar, AnalyticsData analyticsData) {
        fVar.getClass();
        this.f50221a = analyticsData;
        this.f50224e = fVar.a().e();
        this.f50225f = new ObservableField();
    }

    @Override // in.swiggy.android.mvvm.base.a
    public final void init() {
        boolean z = this.f50226g;
        ObservableField observableField = this.f50225f;
        if (z) {
            IFeatureFlags iFeatureFlags = this.f50223d;
            if (iFeatureFlags == null) {
                Intrinsics.l("featureFlags");
                throw null;
            }
            if (j.O(iFeatureFlags.getValue("enabled_padding_fix_restaurant_collection"), j.O("true", true))) {
                k kVar = this.f50222c;
                if (kVar != null) {
                    com.google.android.gms.internal.mlkit_genai_prompt.a.n(kVar, h.spacing_medium, observableField);
                    return;
                } else {
                    Intrinsics.l("resourcesService");
                    throw null;
                }
            }
        }
        k kVar2 = this.f50222c;
        if (kVar2 != null) {
            com.google.android.gms.internal.mlkit_genai_prompt.a.n(kVar2, h.spacing_x_large, observableField);
        } else {
            Intrinsics.l("resourcesService");
            throw null;
        }
    }

    @Override // in.swiggy.android.listingkit.interfaces.a
    public final in.swiggy.android.analytics.interfaces.a k() {
        in.swiggy.android.analytics.interfaces.a aVar = this.b;
        if (aVar != null) {
            return aVar;
        }
        Intrinsics.l("eventHandler");
        throw null;
    }

    @Override // in.swiggy.android.listingkit.interfaces.a
    public final AnalyticsData l() {
        return this.f50221a;
    }
}
