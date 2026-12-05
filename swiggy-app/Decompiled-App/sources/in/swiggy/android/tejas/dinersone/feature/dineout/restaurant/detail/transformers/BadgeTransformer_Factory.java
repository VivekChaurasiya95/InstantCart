package in.swiggy.android.tejas.dinersone.feature.dineout.restaurant.detail.transformers;

import dagger.internal.e;
import in.swiggy.android.tejas.commons.container.transformers.AnimationTypeTransformer;

/* JADX INFO: loaded from: classes7.dex */
public final class BadgeTransformer_Factory implements e {
    private final e animationTypeTransformerProvider;

    private BadgeTransformer_Factory(e eVar) {
        this.animationTypeTransformerProvider = eVar;
    }

    public static BadgeTransformer_Factory create(e eVar) {
        return new BadgeTransformer_Factory(eVar);
    }

    public static BadgeTransformer newInstance(AnimationTypeTransformer animationTypeTransformer) {
        return new BadgeTransformer(animationTypeTransformer);
    }

    @Override // javax.inject.a
    public BadgeTransformer get() {
        return newInstance((AnimationTypeTransformer) this.animationTypeTransformerProvider.get());
    }
}
