package in.swiggy.android.tejas.dinersone.feature.dineout.restaurant.transformers;

import dagger.internal.e;
import in.swiggy.android.tejas.commons.transformers.c;

/* JADX INFO: loaded from: classes7.dex */
public final class DinersoneRestaurantInfoEntityTransformer_Factory implements e {
    private final e accessibilityTransformerProvider;
    private final e locationInfoTransformerProvider;
    private final e mediaTransformerProvider;
    private final e offerInfoV3TransformerProvider;
    private final e ratingTransformerProvider;
    private final e restaurantImageBadgeTransformerProvider;
    private final e restaurantRibbonTransformerProvider;
    private final e textContainerV2TransformerProvider;
    private final e ticketInfoTransformerProvider;
    private final e vendorHighlightsTransformerProvider;

    private DinersoneRestaurantInfoEntityTransformer_Factory(e eVar, e eVar2, e eVar3, e eVar4, e eVar5, e eVar6, e eVar7, e eVar8, e eVar9, e eVar10) {
        this.ratingTransformerProvider = eVar;
        this.mediaTransformerProvider = eVar2;
        this.locationInfoTransformerProvider = eVar3;
        this.offerInfoV3TransformerProvider = eVar4;
        this.restaurantImageBadgeTransformerProvider = eVar5;
        this.restaurantRibbonTransformerProvider = eVar6;
        this.vendorHighlightsTransformerProvider = eVar7;
        this.accessibilityTransformerProvider = eVar8;
        this.ticketInfoTransformerProvider = eVar9;
        this.textContainerV2TransformerProvider = eVar10;
    }

    public static DinersoneRestaurantInfoEntityTransformer_Factory create(e eVar, e eVar2, e eVar3, e eVar4, e eVar5, e eVar6, e eVar7, e eVar8, e eVar9, e eVar10) {
        return new DinersoneRestaurantInfoEntityTransformer_Factory(eVar, eVar2, eVar3, eVar4, eVar5, eVar6, eVar7, eVar8, eVar9, eVar10);
    }

    public static DinersoneRestaurantInfoEntityTransformer newInstance(c cVar, c cVar2, c cVar3, c cVar4, c cVar5, c cVar6, c cVar7, c cVar8, c cVar9, c cVar10) {
        return new DinersoneRestaurantInfoEntityTransformer(cVar, cVar2, cVar3, cVar4, cVar5, cVar6, cVar7, cVar8, cVar9, cVar10);
    }

    @Override // javax.inject.a
    public DinersoneRestaurantInfoEntityTransformer get() {
        return newInstance((c) this.ratingTransformerProvider.get(), (c) this.mediaTransformerProvider.get(), (c) this.locationInfoTransformerProvider.get(), (c) this.offerInfoV3TransformerProvider.get(), (c) this.restaurantImageBadgeTransformerProvider.get(), (c) this.restaurantRibbonTransformerProvider.get(), (c) this.vendorHighlightsTransformerProvider.get(), (c) this.accessibilityTransformerProvider.get(), (c) this.ticketInfoTransformerProvider.get(), (c) this.textContainerV2TransformerProvider.get());
    }
}
