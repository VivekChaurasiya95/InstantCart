package in.swiggy.android.tejas.feature.listing.restaurant.transformer;

import com.payu.threedsbase.constants.PayU3DS2ErrorConstants;
import com.swiggy.gandalf.widgets.v2.Analytics;
import com.swiggy.gandalf.widgets.v2.Cta;
import com.swiggy.gandalf.widgets.v2.Layout;
import com.swiggy.presentation.food.v2.GroupCartInfo;
import com.swiggy.presentation.food.v2.Restaurant;
import com.swiggy.presentation.food.v2.RestaurantCtaWithParams;
import com.swiggy.presentation.food.v2.RestaurantInfo;
import in.swiggy.android.dagger.j4;
import in.swiggy.android.tejas.commons.feature.listing.restaurant.model.RestaurantEntity;
import in.swiggy.android.tejas.commons.listing.analytics.model.AnalyticsData;
import in.swiggy.android.tejas.commons.listing.cta.model.CTA;
import in.swiggy.android.tejas.commons.listing.grid.model.WidgetTheme;
import in.swiggy.android.tejas.commons.listing.grid.transformer.v2.GridThemeTransformer;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public final class p0 implements in.swiggy.android.tejas.commons.transformers.c {

    @NotNull
    private final in.swiggy.android.tejas.commons.transformers.c analyticsTransformer;

    @NotNull
    private final in.swiggy.android.tejas.commons.transformers.c ctaTransformer;

    @NotNull
    private final in.swiggy.android.tejas.commons.transformers.c ctaWithParamsTransformer;

    @NotNull
    private final in.swiggy.android.tejas.commons.transformers.c gridThemeTransformer;

    @NotNull
    private final in.swiggy.android.tejas.commons.transformers.c groupCartDataTransformer;

    @NotNull
    private final in.swiggy.android.tejas.commons.transformers.c restaurantTransformer;

    public p0(in.swiggy.android.tejas.commons.transformers.c cVar, in.swiggy.android.tejas.commons.transformers.c cVar2, in.swiggy.android.tejas.commons.transformers.c cVar3, in.swiggy.android.tejas.feature.listing.cta.transformer.b bVar, w wVar, GridThemeTransformer gridThemeTransformer) {
        j4.u(cVar, cVar2, cVar3);
        this.restaurantTransformer = cVar;
        this.analyticsTransformer = cVar2;
        this.ctaTransformer = cVar3;
        this.ctaWithParamsTransformer = bVar;
        this.groupCartDataTransformer = wVar;
        this.gridThemeTransformer = gridThemeTransformer;
    }

    @Override // in.swiggy.android.tejas.commons.transformers.c
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public final RestaurantEntity transform(Restaurant restaurant) {
        restaurant.getClass();
        in.swiggy.android.tejas.commons.transformers.c cVar = this.restaurantTransformer;
        RestaurantInfo info = restaurant.getInfo();
        if (info == null) {
            info = new RestaurantInfo(null, null, null, null, null, null, null, null, null, null, null, null, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, false, false, null, 0L, null, null, false, null, null, null, null, null, false, false, null, null, null, false, false, null, null, null, null, false, null, false, false, null, null, null, false, null, null, 0, null, false, null, null, null, null, null, false, null, null, null, null, null, null, null, null, null, null, null, null, null, null, false, null, null, null, false, false, false, null, null, null, null, null, null, null, null, null, null, null, null, false, null, null, null, null, null, null, null, null, false, null, false, null, null, null, null, null, null, null, null, null, null, null, null, null, false, false, false, null, false, false, null, null, null, null, false, null, null, null, false, false, null, null, null, null, null, null, false, null, -1, -1, -1, -1, 511, null);
        }
        in.swiggy.android.tejas.commons.oldapi.models.restaurant.Restaurant restaurant2 = (in.swiggy.android.tejas.commons.oldapi.models.restaurant.Restaurant) cVar.transform(info);
        in.swiggy.android.tejas.commons.transformers.c cVar2 = this.analyticsTransformer;
        Analytics analytics = restaurant.getAnalytics();
        if (analytics == null) {
            analytics = new Analytics(null, null, null, null, null, null, null, 0, null, 511, null);
        }
        AnalyticsData analyticsData = (AnalyticsData) cVar2.transform(analytics);
        in.swiggy.android.tejas.commons.transformers.c cVar3 = this.ctaTransformer;
        Cta cta = restaurant.getCta();
        if (cta == null) {
            cta = new Cta(null, null, null, null, null, null, null, null, null, null, null, null, null, false, null, 32767, null);
        }
        CTA cta2 = (CTA) cVar3.transform(cta);
        in.swiggy.android.tejas.commons.transformers.c cVar4 = this.ctaWithParamsTransformer;
        RestaurantCtaWithParams cta_with_params = restaurant.getCta_with_params();
        if (cta_with_params == null) {
            cta_with_params = new RestaurantCtaWithParams(null, null, null, null, null, 31, null);
        }
        CTA cta3 = (CTA) cVar4.transform(cta_with_params);
        in.swiggy.android.tejas.commons.transformers.c cVar5 = this.groupCartDataTransformer;
        GroupCartInfo group_cart_info = restaurant.getGroup_cart_info();
        if (group_cart_info == null) {
            group_cart_info = new GroupCartInfo(null, null, 0, null, null, null, 63, null);
        }
        in.swiggy.android.tejas.commons.oldapi.models.restaurant.c cVar6 = (in.swiggy.android.tejas.commons.oldapi.models.restaurant.c) cVar5.transform(group_cart_info);
        String widget_id = restaurant.getWidget_id();
        in.swiggy.android.tejas.commons.transformers.c cVar7 = this.gridThemeTransformer;
        Layout.Theme widget_theme = restaurant.getWidget_theme();
        if (widget_theme == null) {
            widget_theme = new Layout.Theme(null, null, null, 7, null);
        }
        WidgetTheme widgetTheme = (WidgetTheme) cVar7.transform(widget_theme);
        CTA cta4 = cta3 != null ? cta3 : cta2;
        if (restaurant2 != null) {
            return new RestaurantEntity(restaurant2, analyticsData, cta4, null, widget_id, null, false, cVar6, widgetTheme, PayU3DS2ErrorConstants.TXN_ID_ERROR_CODE, null);
        }
        return null;
    }
}
