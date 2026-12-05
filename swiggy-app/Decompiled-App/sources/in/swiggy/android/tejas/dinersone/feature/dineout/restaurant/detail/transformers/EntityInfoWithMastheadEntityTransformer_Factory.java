package in.swiggy.android.tejas.dinersone.feature.dineout.restaurant.detail.transformers;

import dagger.internal.e;
import in.swiggy.android.tejas.commons.feature.dineout.restaurant.transformers.MediaTransformer;
import in.swiggy.android.tejas.commons.listing.grid.transformer.v2.AutoscrollTransformer;
import in.swiggy.android.tejas.commons.listing.grid.transformer.v2.ScrollAnchorTransformer;
import in.swiggy.android.tejas.commons.transformers.c;

/* JADX INFO: loaded from: classes7.dex */
public final class EntityInfoWithMastheadEntityTransformer_Factory implements e {
    private final e analyticsTransformerProvider;
    private final e autoscrollTransformerProvider;
    private final e ctaTransformerProvider;
    private final e entityInfoTransformerProvider;
    private final e mediaTransformerProvider;
    private final e scrollAnchorTransformerProvider;

    private EntityInfoWithMastheadEntityTransformer_Factory(e eVar, e eVar2, e eVar3, e eVar4, e eVar5, e eVar6) {
        this.entityInfoTransformerProvider = eVar;
        this.mediaTransformerProvider = eVar2;
        this.autoscrollTransformerProvider = eVar3;
        this.ctaTransformerProvider = eVar4;
        this.analyticsTransformerProvider = eVar5;
        this.scrollAnchorTransformerProvider = eVar6;
    }

    public static EntityInfoWithMastheadEntityTransformer_Factory create(e eVar, e eVar2, e eVar3, e eVar4, e eVar5, e eVar6) {
        return new EntityInfoWithMastheadEntityTransformer_Factory(eVar, eVar2, eVar3, eVar4, eVar5, eVar6);
    }

    public static EntityInfoWithMastheadEntityTransformer newInstance(c cVar, MediaTransformer mediaTransformer, AutoscrollTransformer autoscrollTransformer, c cVar2, c cVar3, ScrollAnchorTransformer scrollAnchorTransformer) {
        return new EntityInfoWithMastheadEntityTransformer(cVar, mediaTransformer, autoscrollTransformer, cVar2, cVar3, scrollAnchorTransformer);
    }

    @Override // javax.inject.a
    public EntityInfoWithMastheadEntityTransformer get() {
        return newInstance((c) this.entityInfoTransformerProvider.get(), (MediaTransformer) this.mediaTransformerProvider.get(), (AutoscrollTransformer) this.autoscrollTransformerProvider.get(), (c) this.ctaTransformerProvider.get(), (c) this.analyticsTransformerProvider.get(), (ScrollAnchorTransformer) this.scrollAnchorTransformerProvider.get());
    }
}
