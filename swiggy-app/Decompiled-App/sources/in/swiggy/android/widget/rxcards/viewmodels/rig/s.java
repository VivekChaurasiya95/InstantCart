package in.swiggy.android.widget.rxcards.viewmodels.rig;

import in.swiggy.android.tejas.commons.listing.analytics.model.AnalyticsData;
import in.swiggy.android.tejas.feature.listing.rig.model.DishGroupViewType;
import in.swiggy.android.tejas.feature.listing.rig.model.RIGEntity;
import java.util.Map;

/* JADX INFO: loaded from: classes8.dex */
public final class s extends w {
    public final RIGEntity A1;
    public final AnalyticsData C1;
    public Map T1;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public s(RIGEntity rIGEntity, AnalyticsData analyticsData, in.swiggy.android.analytics.attribution.b bVar, io.reactivex.internal.disposables.a aVar, in.swiggy.android.widget.grid.rxcards.dependencies.a aVar2, boolean z, DishGroupViewType dishGroupViewType, boolean z2) {
        super(rIGEntity, analyticsData, bVar, aVar, (Map) null, aVar2, z, dishGroupViewType, z2);
        rIGEntity.getClass();
        aVar.getClass();
        aVar2.getClass();
        dishGroupViewType.getClass();
        this.A1 = rIGEntity;
        this.C1 = analyticsData;
        this.T1 = null;
    }

    @Override // in.swiggy.android.widget.rxcards.viewmodels.rig.w, in.swiggy.android.widget.rxcards.viewmodels.rig.r, in.swiggy.android.menucommons.intefaces.f
    public final void B3(Map map) {
        this.T1 = map;
    }

    @Override // in.swiggy.android.widget.rxcards.viewmodels.rig.w, in.swiggy.android.widget.rxcards.viewmodels.rig.r, in.swiggy.android.menucommons.intefaces.f
    public final Map j2() {
        return this.T1;
    }

    @Override // in.swiggy.android.widget.rxcards.viewmodels.rig.w, in.swiggy.android.widget.rxcards.viewmodels.rig.r, in.swiggy.android.listingkit.interfaces.a
    public final AnalyticsData l() {
        return this.C1;
    }

    @Override // in.swiggy.android.widget.rxcards.viewmodels.rig.w
    public final RIGEntity p() {
        return this.A1;
    }
}
