package in.swiggy.android.tejas.im.reels.transformers;

import dagger.internal.e;
import in.swiggy.android.tejas.commons.transformers.c;

/* JADX INFO: loaded from: classes7.dex */
public final class ImReelsCollectionTransformer_Factory implements e {
    private final e imReelsVideoItemTransformerProvider;
    private final e itemStyleTransformerProvider;

    private ImReelsCollectionTransformer_Factory(e eVar, e eVar2) {
        this.imReelsVideoItemTransformerProvider = eVar;
        this.itemStyleTransformerProvider = eVar2;
    }

    public static ImReelsCollectionTransformer_Factory create(e eVar, e eVar2) {
        return new ImReelsCollectionTransformer_Factory(eVar, eVar2);
    }

    public static ImReelsCollectionTransformer newInstance(c cVar, c cVar2) {
        return new ImReelsCollectionTransformer(cVar, cVar2);
    }

    @Override // javax.inject.a
    public ImReelsCollectionTransformer get() {
        return newInstance((c) this.imReelsVideoItemTransformerProvider.get(), (c) this.itemStyleTransformerProvider.get());
    }
}
