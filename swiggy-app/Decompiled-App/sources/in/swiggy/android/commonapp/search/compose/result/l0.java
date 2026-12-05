package in.swiggy.android.commonapp.search.compose.result;

import in.swiggy.android.tejas.commons.feature.listing.ListingCardEntity;
import in.swiggy.android.tejas.commons.feature.listing.dish.model.MenuItemEntity;
import in.swiggy.android.tejas.commons.feature.listing.dish.model.MenuItemV2Entity;
import in.swiggy.android.tejas.commons.feature.listing.metadata.model.RequestContextMetadata;
import in.swiggy.android.tejas.commons.listing.analytics.model.AnalyticsData;
import java.util.Map;

/* JADX INFO: loaded from: classes4.dex */
public final class l0 implements in.swiggy.android.listingkit.interfaces.e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f31591a;

    public l0(String str, int i2, String str2, Map map) {
        this.f31591a = i2;
        str.getClass();
        map.getClass();
        str2.getClass();
        switch (i2) {
            case 4:
                break;
        }
    }

    @Override // in.swiggy.android.listingkit.interfaces.e
    public final Object a(int i2, ListingCardEntity listingCardEntity) {
        MenuItemV2Entity menuItemV2Entity;
        AnalyticsData analyticsData;
        String requestId;
        String requestId2;
        switch (this.f31591a) {
            case 0:
                listingCardEntity.getClass();
                return null;
            case 1:
                listingCardEntity.getClass();
                return null;
            case 2:
                listingCardEntity.getClass();
                return null;
            case 3:
                listingCardEntity.getClass();
                String str = "null";
                if (!(listingCardEntity instanceof MenuItemEntity)) {
                    if (!(listingCardEntity instanceof MenuItemV2Entity) || (analyticsData = (menuItemV2Entity = (MenuItemV2Entity) listingCardEntity).getAnalyticsData()) == null) {
                        return null;
                    }
                    RequestContextMetadata contextMetadata = menuItemV2Entity.getContextMetadata();
                    if (contextMetadata != null && (requestId = contextMetadata.getRequestId()) != null) {
                        str = requestId;
                    }
                    return analyticsData.copyWithExtraParams(str, menuItemV2Entity.getWidgetId());
                }
                MenuItemEntity menuItemEntity = (MenuItemEntity) listingCardEntity;
                AnalyticsData analyticsData2 = menuItemEntity.getAnalyticsData();
                if (analyticsData2 == null) {
                    return null;
                }
                RequestContextMetadata contextMetadata2 = menuItemEntity.getContextMetadata();
                if (contextMetadata2 != null && (requestId2 = contextMetadata2.getRequestId()) != null) {
                    str = requestId2;
                }
                return analyticsData2.copyWithExtraParams(str, menuItemEntity.getWidgetId());
            default:
                listingCardEntity.getClass();
                return null;
        }
    }

    public /* synthetic */ l0(boolean z) {
        this.f31591a = 3;
    }

    public /* synthetic */ l0(int i2) {
        this.f31591a = i2;
    }
}
