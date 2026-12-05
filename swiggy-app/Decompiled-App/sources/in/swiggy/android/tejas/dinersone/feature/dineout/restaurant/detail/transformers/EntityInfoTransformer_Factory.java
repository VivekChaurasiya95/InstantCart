package in.swiggy.android.tejas.dinersone.feature.dineout.restaurant.detail.transformers;

import dagger.internal.e;
import in.swiggy.android.tejas.commons.transformers.c;
import in.swiggy.android.tejas.commons.transformers.g;
import in.swiggy.android.tejas.dinersone.feature.dineout.restaurant.transformers.RatingTransformer;

/* JADX INFO: loaded from: classes7.dex */
public final class EntityInfoTransformer_Factory implements e {
    private final e actionButtonTransformerProvider;
    private final e callOutTransformerProvider;
    private final e locationInfoTransformerProvider;
    private final e ratingTransformerProvider;
    private final e restaurantFavoriteEntityTransformerProvider;
    private final e restaurantShareEntityTransformerProvider;
    private final e restaurantShortInfoStyleTransformerProvider;
    private final e textInfoV2TransformerProvider;
    private final e timingsInfoTransformerProvider;

    private EntityInfoTransformer_Factory(e eVar, e eVar2, e eVar3, e eVar4, e eVar5, e eVar6, e eVar7, e eVar8, e eVar9) {
        this.locationInfoTransformerProvider = eVar;
        this.timingsInfoTransformerProvider = eVar2;
        this.actionButtonTransformerProvider = eVar3;
        this.ratingTransformerProvider = eVar4;
        this.restaurantShortInfoStyleTransformerProvider = eVar5;
        this.restaurantFavoriteEntityTransformerProvider = eVar6;
        this.restaurantShareEntityTransformerProvider = eVar7;
        this.textInfoV2TransformerProvider = eVar8;
        this.callOutTransformerProvider = eVar9;
    }

    public static EntityInfoTransformer_Factory create(e eVar, e eVar2, e eVar3, e eVar4, e eVar5, e eVar6, e eVar7, e eVar8, e eVar9) {
        return new EntityInfoTransformer_Factory(eVar, eVar2, eVar3, eVar4, eVar5, eVar6, eVar7, eVar8, eVar9);
    }

    public static EntityInfoTransformer newInstance(c cVar, TimingsInfoTransformer timingsInfoTransformer, c cVar2, RatingTransformer ratingTransformer, RestaurantShortInfoStyleTransformer restaurantShortInfoStyleTransformer, RestaurantFavoriteEntityTransformer restaurantFavoriteEntityTransformer, RestaurantShareEntityTransformer restaurantShareEntityTransformer, g gVar, CallOutTransformer callOutTransformer) {
        return new EntityInfoTransformer(cVar, timingsInfoTransformer, cVar2, ratingTransformer, restaurantShortInfoStyleTransformer, restaurantFavoriteEntityTransformer, restaurantShareEntityTransformer, gVar, callOutTransformer);
    }

    @Override // javax.inject.a
    public EntityInfoTransformer get() {
        return newInstance((c) this.locationInfoTransformerProvider.get(), (TimingsInfoTransformer) this.timingsInfoTransformerProvider.get(), (c) this.actionButtonTransformerProvider.get(), (RatingTransformer) this.ratingTransformerProvider.get(), (RestaurantShortInfoStyleTransformer) this.restaurantShortInfoStyleTransformerProvider.get(), (RestaurantFavoriteEntityTransformer) this.restaurantFavoriteEntityTransformerProvider.get(), (RestaurantShareEntityTransformer) this.restaurantShareEntityTransformerProvider.get(), (g) this.textInfoV2TransformerProvider.get(), (CallOutTransformer) this.callOutTransformerProvider.get());
    }
}
