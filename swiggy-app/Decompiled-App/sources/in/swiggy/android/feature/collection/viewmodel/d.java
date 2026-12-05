package in.swiggy.android.feature.collection.viewmodel;

import in.swiggy.android.commons.featureFlags.IFeatureFlags;
import in.swiggy.android.feature.search.facets.u;
import kotlin.Lazy;
import kotlin.LazyKt;

/* JADX INFO: loaded from: classes6.dex */
public final class d extends u {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final IFeatureFlags f48265g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final Lazy f48266h;

    public d(IFeatureFlags iFeatureFlags) {
        super(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, false, false, false, null, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 62);
        this.f48265g = iFeatureFlags;
        this.f48266h = LazyKt.lazy(new in.swiggy.android.dodigitalmenu.ui.bottomsheet.b(this, 17));
    }

    @Override // in.swiggy.android.feature.search.facets.u, in.swiggy.android.mvvm.base.a
    public final void init() {
    }
}
