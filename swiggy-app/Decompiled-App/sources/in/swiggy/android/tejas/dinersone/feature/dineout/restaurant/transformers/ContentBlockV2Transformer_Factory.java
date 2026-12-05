package in.swiggy.android.tejas.dinersone.feature.dineout.restaurant.transformers;

import dagger.internal.e;
import in.swiggy.android.tejas.commons.feature.dineout.restaurant.transformers.MediaTransformer;
import in.swiggy.android.tejas.commons.listing.cta.transformer.CtaTransformer;
import in.swiggy.android.tejas.commons.transformers.c;
import in.swiggy.android.tejas.commons.transformers.g;

/* JADX INFO: loaded from: classes7.dex */
public final class ContentBlockV2Transformer_Factory implements e {
    private final e ctaTransformerProvider;
    private final e mediaTransformerProvider;
    private final e textInfoV2TransformerProvider;
    private final e tooltipV2Provider;

    private ContentBlockV2Transformer_Factory(e eVar, e eVar2, e eVar3, e eVar4) {
        this.textInfoV2TransformerProvider = eVar;
        this.ctaTransformerProvider = eVar2;
        this.mediaTransformerProvider = eVar3;
        this.tooltipV2Provider = eVar4;
    }

    public static ContentBlockV2Transformer_Factory create(e eVar, e eVar2, e eVar3, e eVar4) {
        return new ContentBlockV2Transformer_Factory(eVar, eVar2, eVar3, eVar4);
    }

    public static ContentBlockV2Transformer newInstance(g gVar, CtaTransformer ctaTransformer, MediaTransformer mediaTransformer, c cVar) {
        return new ContentBlockV2Transformer(gVar, ctaTransformer, mediaTransformer, cVar);
    }

    @Override // javax.inject.a
    public ContentBlockV2Transformer get() {
        return newInstance((g) this.textInfoV2TransformerProvider.get(), (CtaTransformer) this.ctaTransformerProvider.get(), (MediaTransformer) this.mediaTransformerProvider.get(), (c) this.tooltipV2Provider.get());
    }
}
