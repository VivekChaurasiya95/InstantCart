package in.swiggy.android.tejas.feature.home.transformers.config;

import com.squareup.wire.AnyMessage;
import com.swiggy.gandalf.widgets.v2.Card;
import com.swiggy.gandalf.widgets.v2.SuccessResponse;
import com.swiggy.presentation.food.v2.Restaurant;
import com.swiggy.presentation.food.v2.RestaurantInfo;
import in.swiggy.android.tejas.commons.feature.home.model.pageconfig.utils.HomeConfigData;
import java.util.ArrayList;
import java.util.Iterator;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public final class h implements in.swiggy.android.tejas.commons.transformers.c {

    @NotNull
    private final in.swiggy.android.tejas.commons.transformers.c restaurantTransformer;

    public h(in.swiggy.android.tejas.commons.transformers.c cVar) {
        cVar.getClass();
        this.restaurantTransformer = cVar;
    }

    @Override // in.swiggy.android.tejas.commons.transformers.c
    public final Object transform(Object obj) {
        Restaurant restaurant;
        HomeConfigData homeConfigData = (HomeConfigData) obj;
        homeConfigData.getClass();
        SuccessResponse.PageConfigs pageConfig = homeConfigData.getPageConfig();
        ArrayList arrayList = new ArrayList();
        Iterator<T> it = pageConfig.getConfig_info().iterator();
        while (it.hasNext()) {
            AnyMessage card = ((Card) it.next()).getCard();
            if (card != null && (restaurant = (Restaurant) card.unpackOrNull(Restaurant.ADAPTER)) != null) {
                in.swiggy.android.tejas.commons.transformers.c cVar = this.restaurantTransformer;
                RestaurantInfo info = restaurant.getInfo();
                if (info == null) {
                    info = new RestaurantInfo(null, null, null, null, null, null, null, null, null, null, null, null, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, false, false, null, 0L, null, null, false, null, null, null, null, null, false, false, null, null, null, false, false, null, null, null, null, false, null, false, false, null, null, null, false, null, null, 0, null, false, null, null, null, null, null, false, null, null, null, null, null, null, null, null, null, null, null, null, null, null, false, null, null, null, false, false, false, null, null, null, null, null, null, null, null, null, null, null, null, false, null, null, null, null, null, null, null, null, false, null, false, null, null, null, null, null, null, null, null, null, null, null, null, null, false, false, false, null, false, false, null, null, null, null, false, null, null, null, false, false, null, null, null, null, null, null, false, null, -1, -1, -1, -1, 511, null);
                }
                in.swiggy.android.tejas.commons.oldapi.models.restaurant.Restaurant restaurant2 = (in.swiggy.android.tejas.commons.oldapi.models.restaurant.Restaurant) cVar.transform(info);
                if (restaurant2 != null) {
                    arrayList.add(new in.swiggy.android.tejas.feature.home.model.pageconfig.j(restaurant2));
                }
            }
        }
        return arrayList;
    }
}
