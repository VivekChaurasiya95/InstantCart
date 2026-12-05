package in.swiggy.android.tejas.dinersone.feature.dineout.restaurant.detail.transformers;

import dagger.internal.e;
import in.swiggy.android.tejas.commons.container.transformers.AnimationTypeTransformer;
import in.swiggy.android.tejas.commons.transformers.g;

/* JADX INFO: loaded from: classes7.dex */
public final class CallOutTransformer_Factory implements e {
    private final e animationTypeTransformerProvider;
    private final e badgeTransformerProvider;
    private final e textInfoV2TransformerProvider;

    private CallOutTransformer_Factory(e eVar, e eVar2, e eVar3) {
        this.badgeTransformerProvider = eVar;
        this.textInfoV2TransformerProvider = eVar2;
        this.animationTypeTransformerProvider = eVar3;
    }

    public static CallOutTransformer_Factory create(e eVar, e eVar2, e eVar3) {
        return new CallOutTransformer_Factory(eVar, eVar2, eVar3);
    }

    public static CallOutTransformer newInstance(BadgeTransformer badgeTransformer, g gVar, AnimationTypeTransformer animationTypeTransformer) {
        return new CallOutTransformer(badgeTransformer, gVar, animationTypeTransformer);
    }

    @Override // javax.inject.a
    public CallOutTransformer get() {
        return newInstance((BadgeTransformer) this.badgeTransformerProvider.get(), (g) this.textInfoV2TransformerProvider.get(), (AnimationTypeTransformer) this.animationTypeTransformerProvider.get());
    }
}
