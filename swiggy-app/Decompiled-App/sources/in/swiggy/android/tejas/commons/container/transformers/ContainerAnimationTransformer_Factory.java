package in.swiggy.android.tejas.commons.container.transformers;

import dagger.internal.e;

/* JADX INFO: loaded from: classes7.dex */
public final class ContainerAnimationTransformer_Factory implements e {
    private final e animationTypeTransformerProvider;

    private ContainerAnimationTransformer_Factory(e eVar) {
        this.animationTypeTransformerProvider = eVar;
    }

    public static ContainerAnimationTransformer_Factory create(e eVar) {
        return new ContainerAnimationTransformer_Factory(eVar);
    }

    public static ContainerAnimationTransformer newInstance(AnimationTypeTransformer animationTypeTransformer) {
        return new ContainerAnimationTransformer(animationTypeTransformer);
    }

    @Override // javax.inject.a
    public ContainerAnimationTransformer get() {
        return newInstance((AnimationTypeTransformer) this.animationTypeTransformerProvider.get());
    }
}
