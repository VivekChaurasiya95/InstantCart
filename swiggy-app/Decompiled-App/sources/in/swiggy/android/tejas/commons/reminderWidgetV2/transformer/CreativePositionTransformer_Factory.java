package in.swiggy.android.tejas.commons.reminderWidgetV2.transformer;

import dagger.internal.e;

/* JADX INFO: loaded from: classes7.dex */
public final class CreativePositionTransformer_Factory implements e {

    public static final class InstanceHolder {
        static final CreativePositionTransformer_Factory INSTANCE = new CreativePositionTransformer_Factory();

        private InstanceHolder() {
        }
    }

    public static CreativePositionTransformer_Factory create() {
        return InstanceHolder.INSTANCE;
    }

    public static CreativePositionTransformer newInstance() {
        return new CreativePositionTransformer();
    }

    @Override // javax.inject.a
    public CreativePositionTransformer get() {
        return newInstance();
    }
}
