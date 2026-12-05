package in.swiggy.android.tejas.dinersone.feature.dineout.restaurant.transformers;

import dagger.internal.e;
import in.swiggy.android.tejas.commons.transformers.c;

/* JADX INFO: loaded from: classes7.dex */
public final class OfferPresentationV2Transformer_Factory implements e {
    private final e fontTransformerProvider;

    private OfferPresentationV2Transformer_Factory(e eVar) {
        this.fontTransformerProvider = eVar;
    }

    public static OfferPresentationV2Transformer_Factory create(e eVar) {
        return new OfferPresentationV2Transformer_Factory(eVar);
    }

    public static OfferPresentationV2Transformer newInstance(c cVar) {
        return new OfferPresentationV2Transformer(cVar);
    }

    @Override // javax.inject.a
    public OfferPresentationV2Transformer get() {
        return newInstance((c) this.fontTransformerProvider.get());
    }
}
