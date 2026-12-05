package in.swiggy.android.tejas.im.reels.transformers;

import dagger.internal.e;
import in.swiggy.android.tejas.commons.transformers.c;

/* JADX INFO: loaded from: classes7.dex */
public final class ImReelsVideoItemTransformer_Factory implements e {
    private final e analyticsTransformerProvider;
    private final e ctaTransformerProvider;

    private ImReelsVideoItemTransformer_Factory(e eVar, e eVar2) {
        this.analyticsTransformerProvider = eVar;
        this.ctaTransformerProvider = eVar2;
    }

    public static ImReelsVideoItemTransformer_Factory create(e eVar, e eVar2) {
        return new ImReelsVideoItemTransformer_Factory(eVar, eVar2);
    }

    public static ImReelsVideoItemTransformer newInstance(c cVar, c cVar2) {
        return new ImReelsVideoItemTransformer(cVar, cVar2);
    }

    @Override // javax.inject.a
    public ImReelsVideoItemTransformer get() {
        return newInstance((c) this.analyticsTransformerProvider.get(), (c) this.ctaTransformerProvider.get());
    }
}
