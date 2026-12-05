package in.swiggy.android.tejas.feature.home.grid.transformers.restaurant;

import com.swiggy.gandalf.widgets.v2.Cta;
import com.swiggy.presentation.food.v2.Restaurant;
import com.swiggy.presentation.food.v2.RestaurantInfoWithStyle;
import com.swiggy.presentation.food.v2.Style;
import in.swiggy.android.tejas.commons.feature.listing.restaurant.model.CollectionMetadata;
import in.swiggy.android.tejas.commons.feature.listing.restaurant.model.RestaurantEntity;
import in.swiggy.android.tejas.commons.listing.cta.model.CTA;
import in.swiggy.android.tejas.commons.listing.grid.model.FavouriteItemStyle;
import in.swiggy.android.tejas.commons.transformers.c;
import in.swiggy.android.tejas.feature.listing.restaurant.transformer.p0;
import in.swiggy.android.tejas.feature.listing.rig.model.ExploreEntity;
import java.util.ArrayList;
import java.util.List;
import kotlin.collections.EmptyList;
import kotlin.collections.a0;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public final class a implements c {

    @NotNull
    private final c ctaTransformer;

    @NotNull
    private final c restaurantTransformer;

    @NotNull
    private final c styleTransformer;

    public a(c cVar, in.swiggy.android.tejas.feature.home.grid.transformers.favourites.a aVar, p0 p0Var) {
        cVar.getClass();
        this.restaurantTransformer = p0Var;
        this.styleTransformer = aVar;
        this.ctaTransformer = cVar;
    }

    @Override // in.swiggy.android.tejas.commons.transformers.c
    public final Object transform(Object obj) {
        ExploreEntity exploreEntity;
        List<String> image_ids;
        Cta cta;
        RestaurantInfoWithStyle restaurantInfoWithStyle = (RestaurantInfoWithStyle) obj;
        restaurantInfoWithStyle.getClass();
        if (restaurantInfoWithStyle.equals(new RestaurantInfoWithStyle(null, null, null, null, null, null, null, null, 255, null))) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        int i2 = 0;
        for (Object obj2 : restaurantInfoWithStyle.getRestaurants()) {
            int i3 = i2 + 1;
            if (i2 < 0) {
                a0.p();
                throw null;
            }
            RestaurantEntity restaurantEntity = (RestaurantEntity) this.restaurantTransformer.transform((Restaurant) obj2);
            if (restaurantEntity != null) {
                restaurantEntity.setCollectionMetadata(new CollectionMetadata(restaurantInfoWithStyle.getCollection_id(), i2, restaurantInfoWithStyle.getTheme()));
                arrayList.add(restaurantEntity);
            }
            i2 = i3;
        }
        String theme = restaurantInfoWithStyle.getTheme();
        String collection_id = restaurantInfoWithStyle.getCollection_id();
        c cVar = this.styleTransformer;
        Style style = restaurantInfoWithStyle.getStyle();
        if (style == null) {
            style = new Style(null, null, null, false, null, null, null, null, 255, null);
        }
        FavouriteItemStyle favouriteItemStyle = (FavouriteItemStyle) cVar.transform(style);
        RestaurantInfoWithStyle.Explore explore = restaurantInfoWithStyle.getExplore();
        String text = explore != null ? explore.getText() : null;
        if (text == null || text.length() == 0) {
            exploreEntity = null;
        } else {
            RestaurantInfoWithStyle.Explore explore2 = restaurantInfoWithStyle.getExplore();
            String text2 = explore2 != null ? explore2.getText() : null;
            if (text2 == null) {
                text2 = "";
            }
            RestaurantInfoWithStyle.Explore explore3 = restaurantInfoWithStyle.getExplore();
            if (explore3 == null || (image_ids = explore3.getImage_ids()) == null) {
                image_ids = EmptyList.f87280a;
            }
            c cVar2 = this.ctaTransformer;
            RestaurantInfoWithStyle.Explore explore4 = restaurantInfoWithStyle.getExplore();
            if (explore4 == null || (cta = explore4.getCta()) == null) {
                cta = new Cta(null, null, null, null, null, null, null, null, null, null, null, null, null, false, null, 32767, null);
            }
            exploreEntity = new ExploreEntity(text2, image_ids, (CTA) cVar2.transform(cta));
        }
        return new in.swiggy.android.tejas.feature.home.grid.model.restaurants.a(arrayList, theme, collection_id, favouriteItemStyle, exploreEntity);
    }
}
