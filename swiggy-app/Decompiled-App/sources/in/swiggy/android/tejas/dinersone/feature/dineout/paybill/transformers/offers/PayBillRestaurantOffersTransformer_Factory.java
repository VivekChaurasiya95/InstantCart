package in.swiggy.android.tejas.dinersone.feature.dineout.paybill.transformers.offers;

import dagger.internal.e;
import in.swiggy.android.tejas.commons.transformers.c;
import in.swiggy.android.tejas.commons.transformers.g;
import in.swiggy.android.tejas.dinersone.feature.dineout.restaurant.transformers.LogoCtxTransformer;

/* JADX INFO: loaded from: classes7.dex */
public final class PayBillRestaurantOffersTransformer_Factory implements e {
    private final e logoCtxTransformerProvider;
    private final e offerTimerTransformerProvider;
    private final e textInfoV2TransformerProvider;
    private final e tooltipInfoTransformerProvider;

    private PayBillRestaurantOffersTransformer_Factory(e eVar, e eVar2, e eVar3, e eVar4) {
        this.textInfoV2TransformerProvider = eVar;
        this.logoCtxTransformerProvider = eVar2;
        this.offerTimerTransformerProvider = eVar3;
        this.tooltipInfoTransformerProvider = eVar4;
    }

    public static PayBillRestaurantOffersTransformer_Factory create(e eVar, e eVar2, e eVar3, e eVar4) {
        return new PayBillRestaurantOffersTransformer_Factory(eVar, eVar2, eVar3, eVar4);
    }

    public static PayBillRestaurantOffersTransformer newInstance(g gVar, LogoCtxTransformer logoCtxTransformer, c cVar, c cVar2) {
        return new PayBillRestaurantOffersTransformer(gVar, logoCtxTransformer, cVar, cVar2);
    }

    @Override // javax.inject.a
    public PayBillRestaurantOffersTransformer get() {
        return newInstance((g) this.textInfoV2TransformerProvider.get(), (LogoCtxTransformer) this.logoCtxTransformerProvider.get(), (c) this.offerTimerTransformerProvider.get(), (c) this.tooltipInfoTransformerProvider.get());
    }
}
