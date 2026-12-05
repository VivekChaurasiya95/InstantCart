package in.swiggy.android.tejas.dinersone.feature.dineout.menu.transformers;

import dagger.internal.e;
import in.swiggy.android.tejas.commons.listing.grid.transformer.v2.ScrollAnchorTransformer;
import in.swiggy.android.tejas.commons.transformers.c;

/* JADX INFO: loaded from: classes7.dex */
public final class MenuImagesEntityTransformer_Factory implements e {
    private final e dataTransformerProvider;
    private final e scrollAnchorTransformerProvider;

    private MenuImagesEntityTransformer_Factory(e eVar, e eVar2) {
        this.dataTransformerProvider = eVar;
        this.scrollAnchorTransformerProvider = eVar2;
    }

    public static MenuImagesEntityTransformer_Factory create(e eVar, e eVar2) {
        return new MenuImagesEntityTransformer_Factory(eVar, eVar2);
    }

    public static MenuImagesEntityTransformer newInstance(c cVar, ScrollAnchorTransformer scrollAnchorTransformer) {
        return new MenuImagesEntityTransformer(cVar, scrollAnchorTransformer);
    }

    @Override // javax.inject.a
    public MenuImagesEntityTransformer get() {
        return newInstance((c) this.dataTransformerProvider.get(), (ScrollAnchorTransformer) this.scrollAnchorTransformerProvider.get());
    }
}
