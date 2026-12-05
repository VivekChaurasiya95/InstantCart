package in.swiggy.android.tejas.dinersone.feature.dineout.paybill.transformers.offers;

import dagger.internal.e;
import in.swiggy.android.tejas.commons.container.transformers.ContainerAnimationTransformer;
import in.swiggy.android.tejas.commons.transformers.g;

/* JADX INFO: loaded from: classes7.dex */
public final class PayBillRestaurantOffersEntityTransformer_Factory implements e {
    private final e containerAnimationTransformerProvider;
    private final e payBillRestaurantOffersListTransformerProvider;
    private final e textInfoV2TransformerProvider;

    private PayBillRestaurantOffersEntityTransformer_Factory(e eVar, e eVar2, e eVar3) {
        this.textInfoV2TransformerProvider = eVar;
        this.containerAnimationTransformerProvider = eVar2;
        this.payBillRestaurantOffersListTransformerProvider = eVar3;
    }

    public static PayBillRestaurantOffersEntityTransformer_Factory create(e eVar, e eVar2, e eVar3) {
        return new PayBillRestaurantOffersEntityTransformer_Factory(eVar, eVar2, eVar3);
    }

    public static PayBillRestaurantOffersEntityTransformer newInstance(g gVar, ContainerAnimationTransformer containerAnimationTransformer, PayBillRestaurantOffersListTransformer payBillRestaurantOffersListTransformer) {
        return new PayBillRestaurantOffersEntityTransformer(gVar, containerAnimationTransformer, payBillRestaurantOffersListTransformer);
    }

    @Override // javax.inject.a
    public PayBillRestaurantOffersEntityTransformer get() {
        return newInstance((g) this.textInfoV2TransformerProvider.get(), (ContainerAnimationTransformer) this.containerAnimationTransformerProvider.get(), (PayBillRestaurantOffersListTransformer) this.payBillRestaurantOffersListTransformerProvider.get());
    }
}
