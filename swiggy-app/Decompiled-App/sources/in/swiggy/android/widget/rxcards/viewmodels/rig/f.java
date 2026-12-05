package in.swiggy.android.widget.rxcards.viewmodels.rig;

import in.swiggy.android.tejas.commons.feature.listing.dish.model.ListingMenuItem;
import in.swiggy.android.tejas.commons.feature.listing.restaurant.model.RestaurantEntity;
import in.swiggy.android.tejas.commons.feature.tracking.cards.model.CardContainer;
import in.swiggy.android.tejas.commons.listing.analytics.model.AnalyticsData;
import in.swiggy.android.tejas.commons.oldapi.models.restaurant.Restaurant;
import kotlin.Lazy;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* JADX INFO: loaded from: classes8.dex */
public final /* synthetic */ class f implements Function0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f78059a;
    public final /* synthetic */ i b;

    public /* synthetic */ f(i iVar, int i2) {
        this.f78059a = i2;
        this.b = iVar;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        int i2 = this.f78059a;
        i iVar = this.b;
        switch (i2) {
            case 0:
                in.swiggy.android.commons.utils.contextservice.c cVar = iVar.s;
                ListingMenuItem listingMenuItem = iVar.f78061a;
                return in.swiggy.android.commons.utils.contextservice.c.k(cVar, listingMenuItem.getMenuItem().mImagePath, (iVar.I && listingMenuItem.getMenuItem().mIsInStock) ? false : true);
            case 1:
                AnalyticsData analyticsData = iVar.f78062c;
                iVar.b(analyticsData.getPosition(), "click-item-info");
                in.swiggy.android.dishkit.interfaces.a aVar = iVar.f78067h;
                if (aVar != null) {
                    ListingMenuItem listingMenuItem2 = iVar.f78061a;
                    Restaurant restaurant = iVar.b;
                    AnalyticsData analyticsDataCopyWithModifiedContext = analyticsData.copyWithModifiedContext(iVar.d("item_info"));
                    aVar.F(listingMenuItem2, iVar.f78071l, analyticsDataCopyWithModifiedContext != null ? analyticsDataCopyWithModifiedContext.copyWithModifiedClickObjectName("click-item") : null, (224 & 64) != 0 ? null : null, restaurant, iVar.f78070k, (224 & 32) != 0 ? new in.swiggy.android.discovery.utils.cache.c(19) : null, (224 & 128) != 0 ? false : false);
                }
                return Unit.f87273a;
            case 2:
                ((in.swiggy.android.dish.dishviewmodels.t) iVar.N.getF87262a()).b();
                return Unit.f87273a;
            case 3:
                boolean z = iVar.B;
                AnalyticsData analyticsData2 = iVar.f78062c;
                iVar.b(analyticsData2.getPosition(), z ? "click-item-image-ad" : "click-item-image");
                in.swiggy.android.dishkit.interfaces.a aVar2 = iVar.f78067h;
                if (aVar2 != null) {
                    ListingMenuItem listingMenuItem3 = iVar.f78061a;
                    Restaurant restaurant2 = iVar.b;
                    AnalyticsData analyticsDataCopyWithModifiedContext2 = analyticsData2.copyWithModifiedContext(iVar.d(CardContainer.SubTypes.SUBTYPE_MEDIA_IMAGE));
                    aVar2.F(listingMenuItem3, iVar.f78071l, analyticsDataCopyWithModifiedContext2 != null ? analyticsDataCopyWithModifiedContext2.copyWithModifiedClickObjectName("click-item") : null, (224 & 64) != 0 ? null : iVar.p, restaurant2, iVar.f78070k, (224 & 32) != 0 ? new in.swiggy.android.discovery.utils.cache.c(19) : null, (224 & 128) != 0 ? false : iVar.A);
                }
                return Unit.f87273a;
            case 4:
                return new in.swiggy.android.dish.dishviewmodels.t(iVar, 8);
            case 5:
                RestaurantEntity restaurantEntity = new RestaurantEntity(iVar.b, null, null, null, null, null, false, null, null, 510, null);
                restaurantEntity.setContextMetadata(iVar.f78071l);
                return restaurantEntity;
            default:
                Lazy lazy = iVar.N;
                Integer num = (Integer) iVar.G.b;
                if (num != null && num.intValue() == 0) {
                    ((in.swiggy.android.dish.dishviewmodels.t) lazy.getF87262a()).a();
                } else {
                    ((in.swiggy.android.dish.dishviewmodels.t) lazy.getF87262a()).c();
                }
                return Unit.f87273a;
        }
    }
}
