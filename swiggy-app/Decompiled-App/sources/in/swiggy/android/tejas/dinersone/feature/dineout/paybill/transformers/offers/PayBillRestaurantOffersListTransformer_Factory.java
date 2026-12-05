package in.swiggy.android.tejas.dinersone.feature.dineout.paybill.transformers.offers;

import dagger.internal.e;
import in.swiggy.android.tejas.commons.listing.grid.transformer.v2.GridScrollDotIndicatorTransformer;
import in.swiggy.android.tejas.commons.transformers.c;
import in.swiggy.android.tejas.commons.transformers.g;

/* JADX INFO: loaded from: classes7.dex */
public final class PayBillRestaurantOffersListTransformer_Factory implements e {
    private final e autoscrollTransformerProvider;
    private final e gridScrollDotIndicatorTransformerProvider;
    private final e payBillRestaurantOffersOrientationTransformerProvider;
    private final e payBillRestaurantOffersTransformerProvider;
    private final e textInfoV2TransformerProvider;

    private PayBillRestaurantOffersListTransformer_Factory(e eVar, e eVar2, e eVar3, e eVar4, e eVar5) {
        this.textInfoV2TransformerProvider = eVar;
        this.payBillRestaurantOffersTransformerProvider = eVar2;
        this.autoscrollTransformerProvider = eVar3;
        this.gridScrollDotIndicatorTransformerProvider = eVar4;
        this.payBillRestaurantOffersOrientationTransformerProvider = eVar5;
    }

    public static PayBillRestaurantOffersListTransformer_Factory create(e eVar, e eVar2, e eVar3, e eVar4, e eVar5) {
        return new PayBillRestaurantOffersListTransformer_Factory(eVar, eVar2, eVar3, eVar4, eVar5);
    }

    public static PayBillRestaurantOffersListTransformer newInstance(g gVar, PayBillRestaurantOffersTransformer payBillRestaurantOffersTransformer, c cVar, GridScrollDotIndicatorTransformer gridScrollDotIndicatorTransformer, PayBillRestaurantOffersOrientationTransformer payBillRestaurantOffersOrientationTransformer) {
        return new PayBillRestaurantOffersListTransformer(gVar, payBillRestaurantOffersTransformer, cVar, gridScrollDotIndicatorTransformer, payBillRestaurantOffersOrientationTransformer);
    }

    @Override // javax.inject.a
    public PayBillRestaurantOffersListTransformer get() {
        return newInstance((g) this.textInfoV2TransformerProvider.get(), (PayBillRestaurantOffersTransformer) this.payBillRestaurantOffersTransformerProvider.get(), (c) this.autoscrollTransformerProvider.get(), (GridScrollDotIndicatorTransformer) this.gridScrollDotIndicatorTransformerProvider.get(), (PayBillRestaurantOffersOrientationTransformer) this.payBillRestaurantOffersOrientationTransformerProvider.get());
    }
}
