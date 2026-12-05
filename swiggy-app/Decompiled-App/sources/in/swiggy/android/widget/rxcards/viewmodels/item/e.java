package in.swiggy.android.widget.rxcards.viewmodels.item;

import in.swiggy.android.tejas.commons.feature.listing.metadata.model.RequestContextMetadata;
import in.swiggy.android.tejas.commons.feature.listing.restaurant.model.RestaurantEntity;
import in.swiggy.android.tejas.commons.listing.grid.model.LayoutAlignment;
import in.swiggy.android.tejas.commons.listing.grid.model.WidgetType;

/* JADX INFO: loaded from: classes8.dex */
public final class e extends k {
    public final int A0;
    public final int C0;

    /* JADX WARN: Illegal instructions before constructor call */
    public e(RestaurantEntity restaurantEntity, int i2, int i3, LayoutAlignment layoutAlignment, WidgetType widgetType, String str, int i4, in.swiggy.android.commons.utils.contextservice.c cVar, in.swiggy.android.mvvm.services.k kVar, in.swiggy.android.analytics.interfaces.a aVar, String str2, String str3, in.swiggy.android.discovery.pageskeleton.datamanager.b bVar, kotlin.jvm.functions.c cVar2) {
        str.getClass();
        str2.getClass();
        Integer numValueOf = Integer.valueOf(i2);
        Integer numValueOf2 = Integer.valueOf(i3);
        RequestContextMetadata contextMetadata = restaurantEntity.getContextMetadata();
        super(restaurantEntity, numValueOf, numValueOf2, layoutAlignment, widgetType, str, i4, cVar, kVar, aVar, str2, cVar2, str3, false, bVar, contextMetadata != null ? contextMetadata.getRequestId() : null, null, 73728);
        this.A0 = i2;
        this.C0 = i3;
    }
}
