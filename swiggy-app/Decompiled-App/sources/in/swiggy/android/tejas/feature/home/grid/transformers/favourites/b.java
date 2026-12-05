package in.swiggy.android.tejas.feature.home.grid.transformers.favourites;

import com.facebook.appevents.ml.g;
import com.swiggy.gandalf.widgets.v2.Cta;
import com.swiggy.presentation.food.v2.FavouriteRestaurantInfoWithStyle;
import com.swiggy.presentation.food.v2.Restaurant;
import com.swiggy.presentation.food.v2.Style;
import in.swiggy.android.commons.utils.w;
import in.swiggy.android.tejas.commons.feature.listing.restaurant.model.CollectionMetadata;
import in.swiggy.android.tejas.commons.feature.listing.restaurant.model.RestaurantEntity;
import in.swiggy.android.tejas.commons.listing.cta.model.CTA;
import in.swiggy.android.tejas.commons.listing.grid.model.FavouriteItemStyle;
import in.swiggy.android.tejas.commons.listing.grid.model.WidgetType;
import in.swiggy.android.tejas.commons.transformers.c;
import in.swiggy.android.tejas.feature.listing.restaurant.transformer.p0;
import in.swiggy.android.tejas.feature.listing.rig.model.ExploreEntity;
import java.util.ArrayList;
import java.util.List;
import kotlin.collections.EmptyList;
import kotlin.collections.a0;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public final class b implements c {

    @NotNull
    private final c ctaTransformer;

    @NotNull
    private final c restaurantTransformer;

    @NotNull
    private final c styleTransformer;

    public b(c cVar, a aVar, p0 p0Var) {
        cVar.getClass();
        this.restaurantTransformer = p0Var;
        this.styleTransformer = aVar;
        this.ctaTransformer = cVar;
    }

    @Override // in.swiggy.android.tejas.commons.transformers.c
    public final Object transform(Object obj) {
        WidgetType widgetTypeValueOf;
        ExploreEntity exploreEntity;
        List<String> image_ids;
        Cta cta;
        String name;
        FavouriteRestaurantInfoWithStyle favouriteRestaurantInfoWithStyle = (FavouriteRestaurantInfoWithStyle) obj;
        favouriteRestaurantInfoWithStyle.getClass();
        if (favouriteRestaurantInfoWithStyle.equals(new FavouriteRestaurantInfoWithStyle(null, null, null, null, null, null, null, null, 255, null))) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        com.swiggy.presentation.food.v2.WidgetType widget_type = favouriteRestaurantInfoWithStyle.getWidget_type();
        widget_type.getClass();
        int i2 = 0;
        if (widget_type.getF26884a() == com.swiggy.presentation.food.v2.WidgetType.WIDGET_TYPE_INVALID.INSTANCE.f27134a || (widget_type instanceof com.swiggy.presentation.food.v2.WidgetType.Unrecognized)) {
            widgetTypeValueOf = WidgetType.valueOf("WIDGET_TYPE_FAVOURITES");
        } else {
            try {
                widgetTypeValueOf = WidgetType.valueOf(g.D(widget_type));
            } catch (Throwable th) {
                if (b.class.isAnonymousClass()) {
                    name = b.class.getName();
                    if (name.length() > 23) {
                        name = name.substring(name.length() - 23, name.length());
                    }
                } else {
                    name = b.class.getSimpleName();
                    if (name.length() > 23) {
                        name = name.substring(0, 23);
                    }
                }
                w.l(name, th);
                widgetTypeValueOf = WidgetType.valueOf("WIDGET_TYPE_FAVOURITES");
            }
        }
        WidgetType widgetType = widgetTypeValueOf;
        c cVar = this.styleTransformer;
        Style style = favouriteRestaurantInfoWithStyle.getStyle();
        if (style == null) {
            style = new Style(null, null, null, false, null, null, null, null, 255, null);
        }
        FavouriteItemStyle favouriteItemStyle = (FavouriteItemStyle) cVar.transform(style);
        int i3 = 1;
        for (Object obj2 : favouriteRestaurantInfoWithStyle.getRestaurants()) {
            int i4 = i2 + 1;
            if (i2 < 0) {
                a0.p();
                throw null;
            }
            RestaurantEntity restaurantEntity = (RestaurantEntity) this.restaurantTransformer.transform((Restaurant) obj2);
            if (restaurantEntity != null) {
                if (widgetType != WidgetType.WIDGET_TYPE_BIG_RX_CARD_GRID) {
                    restaurantEntity.setCollectionMetadata(new CollectionMetadata(favouriteRestaurantInfoWithStyle.getCollection_id(), i2, favouriteRestaurantInfoWithStyle.getTheme()));
                }
                if (widgetType == WidgetType.WIDGET_TYPE_TRENDING && !restaurantEntity.getData().isPromoted) {
                    restaurantEntity.setTrendingRank(Integer.valueOf(i3));
                    i3++;
                }
                arrayList.add(restaurantEntity);
            }
            i2 = i4;
        }
        String theme = favouriteRestaurantInfoWithStyle.getTheme();
        String collection_id = favouriteRestaurantInfoWithStyle.getCollection_id();
        FavouriteRestaurantInfoWithStyle.Explore explore = favouriteRestaurantInfoWithStyle.getExplore();
        String text = explore != null ? explore.getText() : null;
        if (text == null || text.length() == 0) {
            exploreEntity = null;
        } else {
            FavouriteRestaurantInfoWithStyle.Explore explore2 = favouriteRestaurantInfoWithStyle.getExplore();
            String text2 = explore2 != null ? explore2.getText() : null;
            if (text2 == null) {
                text2 = "";
            }
            FavouriteRestaurantInfoWithStyle.Explore explore3 = favouriteRestaurantInfoWithStyle.getExplore();
            if (explore3 == null || (image_ids = explore3.getImage_ids()) == null) {
                image_ids = EmptyList.f87280a;
            }
            c cVar2 = this.ctaTransformer;
            FavouriteRestaurantInfoWithStyle.Explore explore4 = favouriteRestaurantInfoWithStyle.getExplore();
            if (explore4 == null || (cta = explore4.getCta()) == null) {
                cta = new Cta(null, null, null, null, null, null, null, null, null, null, null, null, null, false, null, 32767, null);
            }
            exploreEntity = new ExploreEntity(text2, image_ids, (CTA) cVar2.transform(cta));
        }
        return new in.swiggy.android.tejas.feature.home.grid.model.favourite.b(arrayList, theme, collection_id, widgetType, favouriteItemStyle, exploreEntity);
    }
}
