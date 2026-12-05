package in.swiggy.android.tejas.dinersone.feature.dineout.widgets.transformers;

import dagger.internal.e;
import in.swiggy.android.tejas.commons.listing.cta.transformer.CtaTransformer;
import in.swiggy.android.tejas.commons.transformers.g;
import in.swiggy.android.tejas.dinersone.feature.dineout.restaurant.transformers.RatingTransformer;

/* JADX INFO: loaded from: classes7.dex */
public final class VendorInfoTransformer_Factory implements e {
    private final e ctaTransformerProvider;
    private final e ratingTransformerProvider;
    private final e textInfoV2TransformerProvider;

    private VendorInfoTransformer_Factory(e eVar, e eVar2, e eVar3) {
        this.textInfoV2TransformerProvider = eVar;
        this.ratingTransformerProvider = eVar2;
        this.ctaTransformerProvider = eVar3;
    }

    public static VendorInfoTransformer_Factory create(e eVar, e eVar2, e eVar3) {
        return new VendorInfoTransformer_Factory(eVar, eVar2, eVar3);
    }

    public static VendorInfoTransformer newInstance(g gVar, RatingTransformer ratingTransformer, CtaTransformer ctaTransformer) {
        return new VendorInfoTransformer(gVar, ratingTransformer, ctaTransformer);
    }

    @Override // javax.inject.a
    public VendorInfoTransformer get() {
        return newInstance((g) this.textInfoV2TransformerProvider.get(), (RatingTransformer) this.ratingTransformerProvider.get(), (CtaTransformer) this.ctaTransformerProvider.get());
    }
}
