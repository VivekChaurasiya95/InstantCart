package in.swiggy.android.tejas.commons.container.transformers;

import dagger.internal.e;

/* JADX INFO: loaded from: classes7.dex */
public final class AnimationTypeTransformer_Factory implements e {

    public static final class InstanceHolder {
        static final AnimationTypeTransformer_Factory INSTANCE = new AnimationTypeTransformer_Factory();

        private InstanceHolder() {
        }
    }

    public static AnimationTypeTransformer_Factory create() {
        return InstanceHolder.INSTANCE;
    }

    public static AnimationTypeTransformer newInstance() {
        return new AnimationTypeTransformer();
    }

    @Override // javax.inject.a
    public AnimationTypeTransformer get() {
        return newInstance();
    }
}
