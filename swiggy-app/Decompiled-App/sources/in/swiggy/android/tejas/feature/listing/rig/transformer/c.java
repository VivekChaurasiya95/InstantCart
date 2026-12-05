package in.swiggy.android.tejas.feature.listing.rig.transformer;

import com.google.mlkit.vision.barcode.common.Barcode;
import com.swiggy.gandalf.widgets.v2.Analytics;
import com.swiggy.gandalf.widgets.v2.Cta;
import com.swiggy.presentation.food.v2.Dish;
import com.swiggy.presentation.food.v2.DishGroup;
import com.swiggy.presentation.food.v2.DishInfo;
import com.swiggy.presentation.food.v2.Explore;
import com.swiggy.presentation.food.v2.HeaderAction;
import com.swiggy.presentation.food.v2.Restaurant;
import com.swiggy.presentation.food.v2.RestaurantCtaWithParams;
import com.swiggy.presentation.food.v2.RestaurantInfo;
import in.swiggy.android.tejas.commons.feature.listing.dish.model.ListingMenuItem;
import in.swiggy.android.tejas.commons.feature.menu.health.model.MenuSpecialItemCategoryTags;
import in.swiggy.android.tejas.commons.listing.analytics.model.AnalyticsData;
import in.swiggy.android.tejas.commons.listing.cta.model.CTA;
import in.swiggy.android.tejas.commons.oldapi.models.menu.MenuItem;
import in.swiggy.android.tejas.feature.listing.rig.model.DishGroupViewType;
import in.swiggy.android.tejas.feature.listing.rig.model.ExploreEntity;
import in.swiggy.android.tejas.feature.listing.rig.model.RIGItem;
import in.swiggy.android.tejas.feature.listing.rig.model.SRPOfferVariantType;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public final class c implements in.swiggy.android.tejas.commons.transformers.c {

    @NotNull
    private final in.swiggy.android.tejas.commons.transformers.c analyticsTransformer;

    @NotNull
    private final in.swiggy.android.tejas.commons.transformers.c ctaTransformer;

    @NotNull
    private final in.swiggy.android.tejas.commons.transformers.c ctaWithParamsTransformer;

    @NotNull
    private final in.swiggy.android.tejas.commons.transformers.c dishGroupViewTypeTransformer;

    @NotNull
    private final in.swiggy.android.tejas.commons.transformers.c headerActionTransformer;

    @NotNull
    private final in.swiggy.android.tejas.commons.transformers.c menuItemTransformer;

    @NotNull
    private final in.swiggy.android.tejas.commons.transformers.c offerVariantTransformer;

    @NotNull
    private final in.swiggy.android.tejas.commons.transformers.c restaurantTransformer;

    public c(in.swiggy.android.tejas.commons.transformers.c cVar, in.swiggy.android.tejas.commons.transformers.c cVar2, in.swiggy.android.tejas.commons.transformers.c cVar3, in.swiggy.android.tejas.commons.transformers.c cVar4, in.swiggy.android.tejas.feature.listing.cta.transformer.b bVar, d dVar, a aVar, in.swiggy.android.tejas.feature.listing.rig.transformer.headerAction.a aVar2) {
        cVar.getClass();
        cVar2.getClass();
        cVar3.getClass();
        cVar4.getClass();
        this.menuItemTransformer = cVar;
        this.restaurantTransformer = cVar2;
        this.analyticsTransformer = cVar3;
        this.ctaTransformer = cVar4;
        this.ctaWithParamsTransformer = bVar;
        this.offerVariantTransformer = dVar;
        this.dishGroupViewTypeTransformer = aVar;
        this.headerActionTransformer = aVar2;
    }

    @Override // in.swiggy.android.tejas.commons.transformers.c
    public final Object transform(Object obj) {
        RestaurantInfo restaurantInfo;
        Analytics analytics;
        RestaurantCtaWithParams restaurantCtaWithParams;
        Object next;
        Cta cta;
        Cta cta2;
        String text;
        List<String> image_ids;
        List<MenuSpecialItemCategoryTags> list;
        DishGroup dishGroup = (DishGroup) obj;
        dishGroup.getClass();
        in.swiggy.android.tejas.commons.transformers.c cVar = this.restaurantTransformer;
        Restaurant restaurant = dishGroup.getRestaurant();
        if (restaurant == null || (restaurantInfo = restaurant.getInfo()) == null) {
            restaurantInfo = new RestaurantInfo(null, null, null, null, null, null, null, null, null, null, null, null, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, false, false, null, 0L, null, null, false, null, null, null, null, null, false, false, null, null, null, false, false, null, null, null, null, false, null, false, false, null, null, null, false, null, null, 0, null, false, null, null, null, null, null, false, null, null, null, null, null, null, null, null, null, null, null, null, null, null, false, null, null, null, false, false, false, null, null, null, null, null, null, null, null, null, null, null, null, false, null, null, null, null, null, null, null, null, false, null, false, null, null, null, null, null, null, null, null, null, null, null, null, null, false, false, false, null, false, false, null, null, null, null, false, null, null, null, false, false, null, null, null, null, null, null, false, null, -1, -1, -1, -1, 511, null);
        }
        in.swiggy.android.tejas.commons.oldapi.models.restaurant.Restaurant restaurant2 = (in.swiggy.android.tejas.commons.oldapi.models.restaurant.Restaurant) cVar.transform(restaurantInfo);
        in.swiggy.android.tejas.commons.transformers.c cVar2 = this.analyticsTransformer;
        Restaurant restaurant3 = dishGroup.getRestaurant();
        if (restaurant3 == null || (analytics = restaurant3.getAnalytics()) == null) {
            analytics = new Analytics(null, null, null, null, null, null, null, 0, null, 511, null);
        }
        AnalyticsData analyticsData = (AnalyticsData) cVar2.transform(analytics);
        in.swiggy.android.tejas.commons.transformers.c cVar3 = this.ctaWithParamsTransformer;
        Restaurant restaurant4 = dishGroup.getRestaurant();
        if (restaurant4 == null || (restaurantCtaWithParams = restaurant4.getCta_with_params()) == null) {
            restaurantCtaWithParams = new RestaurantCtaWithParams(null, null, null, null, null, 31, null);
        }
        CTA cta3 = (CTA) cVar3.transform(restaurantCtaWithParams);
        if (restaurant2 == null) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        if (restaurant2.cta == null) {
            restaurant2.cta = new in.swiggy.android.tejas.commons.feature.tracking.cards.model.CTA(null, cta3 != null ? cta3.getLink() : null, null, null, 13, null);
        }
        for (Dish dish : dishGroup.getDishes()) {
            in.swiggy.android.tejas.commons.transformers.c cVar4 = this.menuItemTransformer;
            DishInfo info = dish.getInfo();
            if (info == null) {
                info = new DishInfo(null, null, null, null, null, 0, 0, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, null, null, 0, 0, null, null, null, null, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, null, null, null, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 0, false, null, null, null, false, null, null, null, null, null, null, null, null, null, false, null, null, false, false, null, null, null, null, 0, null, false, false, null, null, null, null, false, null, null, null, false, null, null, null, null, null, null, false, null, null, null, false, null, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, null, null, null, null, null, null, null, null, null, false, null, null, false, null, null, null, null, -1, -1, 33554431, null);
            }
            MenuItem menuItem = (MenuItem) cVar4.transform(info);
            in.swiggy.android.tejas.commons.transformers.c cVar5 = this.analyticsTransformer;
            Analytics analytics2 = dish.getAnalytics();
            if (analytics2 == null) {
                analytics2 = new Analytics(null, null, null, null, null, null, null, 0, null, 511, null);
            }
            AnalyticsData analyticsData2 = (AnalyticsData) cVar5.transform(analytics2);
            if (menuItem != null) {
                arrayList.add(new ListingMenuItem(menuItem, restaurant2, analyticsData2, null, null, 24, null));
            }
        }
        Iterator it = arrayList.iterator();
        do {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
            list = ((ListingMenuItem) next).getMenuItem().newSpecialCategoryTags;
            list.getClass();
        } while (list.isEmpty());
        boolean z = next != null;
        Iterator it2 = arrayList.iterator();
        while (it2.hasNext()) {
            ((ListingMenuItem) it2.next()).setParentHasTags(z);
        }
        in.swiggy.android.tejas.commons.transformers.c cVar6 = this.ctaTransformer;
        Restaurant restaurant5 = dishGroup.getRestaurant();
        if (restaurant5 == null || (cta = restaurant5.getCta()) == null) {
            cta = new Cta(null, null, null, null, null, null, null, null, null, null, null, null, null, false, null, 32767, null);
        }
        CTA cta4 = (CTA) cVar6.transform(cta);
        SRPOfferVariantType sRPOfferVariantType = (SRPOfferVariantType) this.offerVariantTransformer.transform(dishGroup.getDish_srp_offer_variant_type());
        if (sRPOfferVariantType == null) {
            sRPOfferVariantType = SRPOfferVariantType.DISH_SRP_OFFER_VARIANT_TYPE_DEFAULT;
        }
        SRPOfferVariantType sRPOfferVariantType2 = sRPOfferVariantType;
        DishGroupViewType dishGroupViewType = (DishGroupViewType) this.dishGroupViewTypeTransformer.transform(dishGroup.getDish_group_view_type());
        if (dishGroupViewType == null) {
            dishGroupViewType = DishGroupViewType.DISH_GROUP_VIEW_TYPE_DEFAULT;
        }
        in.swiggy.android.tejas.commons.transformers.c cVar7 = this.headerActionTransformer;
        HeaderAction header_action = dishGroup.getHeader_action();
        if (header_action == null) {
            header_action = new HeaderAction(null, null, null, 7, null);
        }
        in.swiggy.android.tejas.feature.listing.rig.model.HeaderAction headerAction = (in.swiggy.android.tejas.feature.listing.rig.model.HeaderAction) cVar7.transform(header_action);
        ArrayList arrayList2 = new ArrayList();
        Explore explore = dishGroup.getExplore();
        if (explore != null && (image_ids = explore.getImage_ids()) != null) {
            Iterator<T> it3 = image_ids.iterator();
            while (it3.hasNext()) {
                arrayList2.add((String) it3.next());
            }
        }
        in.swiggy.android.tejas.commons.transformers.c cVar8 = this.ctaTransformer;
        Restaurant restaurant6 = dishGroup.getRestaurant();
        if (restaurant6 == null || (cta2 = restaurant6.getCta()) == null) {
            cta2 = new Cta(null, null, null, null, null, null, null, null, null, null, null, null, null, false, null, 32767, null);
        }
        restaurant2.redirectionCta = (CTA) cVar8.transform(cta2);
        DishGroupViewType dishGroupViewType2 = dishGroupViewType;
        String id = dishGroup.getId();
        boolean is_menu_visitable = dishGroup.getIs_menu_visitable();
        String dish_group_title = dishGroup.getDish_group_title();
        Explore explore2 = dishGroup.getExplore();
        if (explore2 == null || (text = explore2.getText()) == null) {
            text = "";
        }
        return new RIGItem(arrayList, restaurant2, cta4, analyticsData, id, is_menu_visitable, sRPOfferVariantType2, dishGroupViewType2, dish_group_title, new ExploreEntity(text, arrayList2, null), headerAction, false, Barcode.FORMAT_PDF417);
    }
}
