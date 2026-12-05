package in.swiggy.android.tejas.dinersone.feature.dineout.restaurant.detail.transformers;

import dagger.internal.e;
import in.swiggy.android.tejas.commons.feature.dineout.restaurant.transformers.MediaTransformer;
import in.swiggy.android.tejas.commons.transformers.c;

/* JADX INFO: loaded from: classes7.dex */
public final class MediaCardEntityTransformer_Factory implements e {
    private final e analyticsTransformerProvider;
    private final e ctaTransformerProvider;
    private final e mediaTransformerProvider;

    private MediaCardEntityTransformer_Factory(e eVar, e eVar2, e eVar3) {
        this.ctaTransformerProvider = eVar;
        this.mediaTransformerProvider = eVar2;
        this.analyticsTransformerProvider = eVar3;
    }

    public static MediaCardEntityTransformer_Factory create(e eVar, e eVar2, e eVar3) {
        return new MediaCardEntityTransformer_Factory(eVar, eVar2, eVar3);
    }

    public static MediaCardEntityTransformer newInstance(c cVar, MediaTransformer mediaTransformer, c cVar2) {
        return new MediaCardEntityTransformer(cVar, mediaTransformer, cVar2);
    }

    @Override // javax.inject.a
    public MediaCardEntityTransformer get() {
        return newInstance((c) this.ctaTransformerProvider.get(), (MediaTransformer) this.mediaTransformerProvider.get(), (c) this.analyticsTransformerProvider.get());
    }
}
