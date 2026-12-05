package in.swiggy.android.tejas.im.actionMenu.transformer;

import dagger.internal.e;

/* JADX INFO: loaded from: classes7.dex */
public final class ActionMenuTransformer_Factory implements e {

    public static final class InstanceHolder {
        static final ActionMenuTransformer_Factory INSTANCE = new ActionMenuTransformer_Factory();

        private InstanceHolder() {
        }
    }

    public static ActionMenuTransformer_Factory create() {
        return InstanceHolder.INSTANCE;
    }

    public static ActionMenuTransformer newInstance() {
        return new ActionMenuTransformer();
    }

    @Override // javax.inject.a
    public ActionMenuTransformer get() {
        return newInstance();
    }
}
