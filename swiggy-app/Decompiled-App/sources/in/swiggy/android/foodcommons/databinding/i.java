package in.swiggy.android.foodcommons.databinding;

import in.swiggy.android.tejas.commons.feature.listing.metadata.model.RequestContextMetadata;
import in.swiggy.android.tejas.commons.feature.listing.restaurant.model.RestaurantEntity;
import kotlin.jvm.functions.Function0;

/* JADX INFO: loaded from: classes6.dex */
public final class i implements Function0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f51344a;
    public in.swiggy.android.feature.explicitSignals.viewmodels.d b;

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        String requestId;
        switch (this.f51344a) {
            case 0:
                this.b.a();
                break;
            case 1:
                in.swiggy.android.feature.explicitSignals.viewmodels.d dVar = this.b;
                in.swiggy.android.analytics.interfaces.a aVar = dVar.f48689d;
                String str = dVar.f48691f;
                RestaurantEntity restaurantEntity = dVar.f48687a;
                aVar.d(aVar.s(str, "click-hide-comm", restaurantEntity.getData().mId, dVar.b, "Tell us more", dVar.b()));
                in.swiggy.android.analytics.interfaces.a aVar2 = dVar.f48689d;
                aVar2.a(aVar2.v(dVar.b, dVar.f48691f, "impression-submit-feedback", restaurantEntity.getData().mId, dVar.b()));
                in.swiggy.android.listingkit.handlers.c cVar = dVar.f48692g;
                if (cVar != null) {
                    cVar.I2(in.swiggy.android.feature.explicitSignals.viewmodels.f.f48700a, dVar);
                }
                break;
            default:
                in.swiggy.android.feature.explicitSignals.viewmodels.d dVar2 = this.b;
                in.swiggy.android.analytics.interfaces.a aVar3 = dVar2.f48689d;
                String str2 = dVar2.f48691f;
                RestaurantEntity restaurantEntity2 = dVar2.f48687a;
                aVar3.d(aVar3.s(str2, "click-hide-comm", restaurantEntity2.getData().mId, dVar2.b, "Undo", dVar2.b()));
                String str3 = restaurantEntity2.getData().parentId;
                if (str3 == null) {
                    str3 = "";
                }
                String str4 = restaurantEntity2.getData().mId;
                str4.getClass();
                RequestContextMetadata contextMetadata = restaurantEntity2.getContextMetadata();
                if (contextMetadata == null || (requestId = contextMetadata.getRequestId()) == null) {
                    requestId = "null";
                }
                in.swiggy.android.tejas.feature.menu.explicitsignals.d dVar3 = new in.swiggy.android.tejas.feature.menu.explicitsignals.d(str3, str4, false, new in.swiggy.android.tejas.feature.menu.explicitsignals.a(requestId, restaurantEntity2.getWidgetId(), dVar2.f48691f));
                in.swiggy.android.listingkit.handlers.c cVar2 = dVar2.f48692g;
                if (cVar2 != null) {
                    cVar2.I2(new in.swiggy.android.feature.explicitSignals.viewmodels.g(dVar3), dVar2);
                }
                break;
        }
        return null;
    }
}
