package in.swiggy.android.tejas.dinersone.feature.dineout.gallery.transformer;

import dagger.internal.e;
import in.swiggy.android.tejas.commons.transformers.c;

/* JADX INFO: loaded from: classes7.dex */
public final class GalleryEntityTransformer_Factory implements e {
    private final e galleryTransformerProvider;

    private GalleryEntityTransformer_Factory(e eVar) {
        this.galleryTransformerProvider = eVar;
    }

    public static GalleryEntityTransformer_Factory create(e eVar) {
        return new GalleryEntityTransformer_Factory(eVar);
    }

    public static GalleryEntityTransformer newInstance(c cVar) {
        return new GalleryEntityTransformer(cVar);
    }

    @Override // javax.inject.a
    public GalleryEntityTransformer get() {
        return newInstance((c) this.galleryTransformerProvider.get());
    }
}
