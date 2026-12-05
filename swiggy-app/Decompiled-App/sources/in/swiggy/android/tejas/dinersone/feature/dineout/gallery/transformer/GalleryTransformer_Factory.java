package in.swiggy.android.tejas.dinersone.feature.dineout.gallery.transformer;

import dagger.internal.e;
import in.swiggy.android.tejas.commons.transformers.c;

/* JADX INFO: loaded from: classes7.dex */
public final class GalleryTransformer_Factory implements e {
    private final e mediaTransformerProvider;

    private GalleryTransformer_Factory(e eVar) {
        this.mediaTransformerProvider = eVar;
    }

    public static GalleryTransformer_Factory create(e eVar) {
        return new GalleryTransformer_Factory(eVar);
    }

    public static GalleryTransformer newInstance(c cVar) {
        return new GalleryTransformer(cVar);
    }

    @Override // javax.inject.a
    public GalleryTransformer get() {
        return newInstance((c) this.mediaTransformerProvider.get());
    }
}
