package in.swiggy.android.tejas.feature.home.grid.transformers.restaurants;

import com.swiggy.gandalf.widgets.v2.Analytics;
import com.swiggy.presentation.food.v2.Restaurant;
import com.swiggy.presentation.food.v2.SimilarRestaurantsInfoWithStyle;
import com.swiggy.presentation.food.v2.Style;
import com.swiggy.presentation.food.v2.WidgetType;
import in.swiggy.android.tejas.commons.feature.listing.restaurant.model.RestaurantEntity;
import in.swiggy.android.tejas.commons.listing.analytics.model.AnalyticsData;
import in.swiggy.android.tejas.commons.listing.grid.model.FavouriteItemStyle;
import in.swiggy.android.tejas.commons.listing.grid.model.GridSimilarRestaurantSection;
import in.swiggy.android.tejas.commons.transformers.c;
import in.swiggy.android.tejas.feature.listing.restaurant.transformer.p0;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public final class a implements c {

    @NotNull
    private final c analyticsTransformer;

    @NotNull
    private final c restaurantTransformer;

    @NotNull
    private final c styleTransformer;

    public a(c cVar, in.swiggy.android.tejas.feature.home.grid.transformers.favourites.a aVar, p0 p0Var) {
        cVar.getClass();
        this.restaurantTransformer = p0Var;
        this.analyticsTransformer = cVar;
        this.styleTransformer = aVar;
    }

    @Override // in.swiggy.android.tejas.commons.transformers.c
    public final Object transform(Object obj) {
        SimilarRestaurantsInfoWithStyle similarRestaurantsInfoWithStyle = (SimilarRestaurantsInfoWithStyle) obj;
        similarRestaurantsInfoWithStyle.getClass();
        ArrayList arrayList = new ArrayList();
        boolean zE = Intrinsics.e(similarRestaurantsInfoWithStyle.getWidget_type(), WidgetType.WIDGET_TYPE_BYO.INSTANCE);
        for (Restaurant restaurant : similarRestaurantsInfoWithStyle.getRestaurants()) {
            RestaurantEntity restaurantEntity = (RestaurantEntity) this.restaurantTransformer.transform(restaurant);
            if (zE) {
                Analytics analytics = restaurant.getAnalytics();
                if (analytics == null) {
                    analytics = new Analytics(null, null, null, null, null, null, null, 0, null, 511, null);
                }
                AnalyticsData analyticsData = (AnalyticsData) this.analyticsTransformer.transform(Analytics.a(analytics, null, 510));
                if (restaurantEntity != null) {
                    restaurantEntity.setAnalyticsData(analyticsData);
                }
            }
            if (restaurantEntity != null) {
                arrayList.add(restaurantEntity);
            }
        }
        String theme = similarRestaurantsInfoWithStyle.getTheme();
        String collection_id = similarRestaurantsInfoWithStyle.getCollection_id();
        in.swiggy.android.tejas.commons.listing.grid.model.WidgetType widgetType = zE ? in.swiggy.android.tejas.commons.listing.grid.model.WidgetType.WIDGET_TYPE_BYO : in.swiggy.android.tejas.commons.listing.grid.model.WidgetType.WIDGET_TYPE_SIMILAR_RESTAURANTS;
        c cVar = this.styleTransformer;
        Style style = similarRestaurantsInfoWithStyle.getStyle();
        if (style == null) {
            style = new Style(null, null, null, false, null, null, null, null, 255, null);
        }
        return new GridSimilarRestaurantSection(arrayList, theme, collection_id, widgetType, (FavouriteItemStyle) cVar.transform(style));
    }
}
