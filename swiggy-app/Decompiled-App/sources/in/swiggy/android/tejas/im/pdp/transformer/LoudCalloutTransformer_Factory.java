package in.swiggy.android.tejas.im.pdp.transformer;

import dagger.internal.e;

/* JADX INFO: loaded from: classes7.dex */
public final class LoudCalloutTransformer_Factory implements e {

    public static final class InstanceHolder {
        static final LoudCalloutTransformer_Factory INSTANCE = new LoudCalloutTransformer_Factory();

        private InstanceHolder() {
        }
    }

    public static LoudCalloutTransformer_Factory create() {
        return InstanceHolder.INSTANCE;
    }

    public static LoudCalloutTransformer newInstance() {
        return new LoudCalloutTransformer();
    }

    @Override // javax.inject.a
    public LoudCalloutTransformer get() {
        return newInstance();
    }
}
