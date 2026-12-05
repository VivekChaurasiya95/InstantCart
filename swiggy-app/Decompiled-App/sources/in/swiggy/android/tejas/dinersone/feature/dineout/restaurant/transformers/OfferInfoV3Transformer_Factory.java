package in.swiggy.android.tejas.dinersone.feature.dineout.restaurant.transformers;

import dagger.internal.e;
import in.swiggy.android.tejas.commons.transformers.c;

/* JADX INFO: loaded from: classes7.dex */
public final class OfferInfoV3Transformer_Factory implements e {
    private final e logoCtxTransformerProvider;
    private final e offerPresentationV2TransformerProvider;

    private OfferInfoV3Transformer_Factory(e eVar, e eVar2) {
        this.logoCtxTransformerProvider = eVar;
        this.offerPresentationV2TransformerProvider = eVar2;
    }

    public static OfferInfoV3Transformer_Factory create(e eVar, e eVar2) {
        return new OfferInfoV3Transformer_Factory(eVar, eVar2);
    }

    public static OfferInfoV3Transformer newInstance(c cVar, c cVar2) {
        return new OfferInfoV3Transformer(cVar, cVar2);
    }

    @Override // javax.inject.a
    public OfferInfoV3Transformer get() {
        return newInstance((c) this.logoCtxTransformerProvider.get(), (c) this.offerPresentationV2TransformerProvider.get());
    }
}
