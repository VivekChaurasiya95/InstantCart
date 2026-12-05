package in.swiggy.android.widget.rxcards.viewmodels.item;

import in.swiggy.android.tejas.commons.feature.listing.restaurant.model.RestaurantEntity;
import in.swiggy.android.tejas.commons.listing.grid.model.WidgetTheme;
import in.swiggy.android.tejas.commons.listing.grid.model.WidgetType;
import java.util.HashMap;
import java.util.Map;
import kotlin.Pair;
import kotlin.collections.p0;

/* JADX INFO: loaded from: classes8.dex */
public final class t extends p {
    public final HashMap b2;
    public final HashMap c2;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public t(RestaurantEntity restaurantEntity, Integer num, Integer num2, WidgetType widgetType, String str, int i2, in.swiggy.android.commons.utils.contextservice.c cVar, in.swiggy.android.mvvm.services.k kVar, in.swiggy.android.analytics.interfaces.a aVar, String str2, kotlin.jvm.functions.c cVar2, String str3, in.swiggy.android.listingkit.interfaces.k kVar2, io.reactivex.internal.disposables.a aVar2, HashMap map, WidgetTheme widgetTheme, in.swiggy.android.widget.grid.rxcards.dependencies.a aVar3) {
        super(restaurantEntity, num, num2, widgetType, str, i2, cVar, kVar, aVar, str2, cVar2, str3, null, kVar2, aVar2, map, widgetTheme, aVar3, 593920);
        str.getClass();
        str2.getClass();
        aVar3.getClass();
        this.b2 = map;
        this.c2 = p0.e(new Pair("widgetId", restaurantEntity.getWidgetId()));
    }

    @Override // in.swiggy.android.widget.rxcards.viewmodels.item.p, in.swiggy.android.widget.rxcards.viewmodels.q
    public final Map P0() {
        return this.b2;
    }
}
