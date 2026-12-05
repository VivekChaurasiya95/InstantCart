package in.swiggy.android.tejas.dinersone.feature.dineout.digitalmenuconfig.transformer;

import dagger.internal.e;

/* JADX INFO: loaded from: classes7.dex */
public final class DineoutDigitalMenuConfigTransformer_Factory implements e {

    public static final class InstanceHolder {
        static final DineoutDigitalMenuConfigTransformer_Factory INSTANCE = new DineoutDigitalMenuConfigTransformer_Factory();

        private InstanceHolder() {
        }
    }

    public static DineoutDigitalMenuConfigTransformer_Factory create() {
        return InstanceHolder.INSTANCE;
    }

    public static DineoutDigitalMenuConfigTransformer newInstance() {
        return new DineoutDigitalMenuConfigTransformer();
    }

    @Override // javax.inject.a
    public DineoutDigitalMenuConfigTransformer get() {
        return newInstance();
    }
}
