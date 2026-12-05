package in.swiggy.android.widget.rxcards.viewmodels.cta;

import in.swiggy.android.dls.imageloading.h;
import in.swiggy.android.tejas.feature.listing.rig.model.ExploreEntity;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.jvm.functions.Function0;

/* JADX INFO: loaded from: classes8.dex */
public final class c extends b {
    public final Lazy w;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c(ExploreEntity exploreEntity, Function0 function0, Integer num, in.swiggy.android.analytics.interfaces.a aVar, in.swiggy.android.widget.grid.rxcards.dependencies.a aVar2) {
        super(exploreEntity, function0, num, null, aVar, "impression-favorite-restaurant-item-see-all", "", "explore", "click-favorite-restaurant-item-see-all", "", "explore", 9999, "explore", aVar2);
        aVar.getClass();
        aVar2.getClass();
        this.w = LazyKt.lazy(new in.swiggy.android.widget.instamart.item.component.reels.b(this, 14));
    }

    @Override // in.swiggy.android.widget.rxcards.viewmodels.cta.b
    public final h M0() {
        return (h) this.w.getF87262a();
    }
}
