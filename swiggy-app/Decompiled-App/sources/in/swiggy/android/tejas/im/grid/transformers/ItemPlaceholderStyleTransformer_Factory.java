package in.swiggy.android.tejas.im.grid.transformers;

import dagger.internal.e;
import in.swiggy.android.tejas.commons.transformers.c;

/* JADX INFO: loaded from: classes7.dex */
public final class ItemPlaceholderStyleTransformer_Factory implements e {
    private final e dimensionTransformerProvider;

    private ItemPlaceholderStyleTransformer_Factory(e eVar) {
        this.dimensionTransformerProvider = eVar;
    }

    public static ItemPlaceholderStyleTransformer_Factory create(e eVar) {
        return new ItemPlaceholderStyleTransformer_Factory(eVar);
    }

    public static ItemPlaceholderStyleTransformer newInstance(c cVar) {
        return new ItemPlaceholderStyleTransformer(cVar);
    }

    @Override // javax.inject.a
    public ItemPlaceholderStyleTransformer get() {
        return newInstance((c) this.dimensionTransformerProvider.get());
    }
}
