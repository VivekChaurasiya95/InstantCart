package in.swiggy.android.tejas.dinersone.feature.dineout.deals.transformers;

import dagger.internal.e;

/* JADX INFO: loaded from: classes7.dex */
public final class TicketIdCtxTransformer_Factory implements e {

    public static final class InstanceHolder {
        static final TicketIdCtxTransformer_Factory INSTANCE = new TicketIdCtxTransformer_Factory();

        private InstanceHolder() {
        }
    }

    public static TicketIdCtxTransformer_Factory create() {
        return InstanceHolder.INSTANCE;
    }

    public static TicketIdCtxTransformer newInstance() {
        return new TicketIdCtxTransformer();
    }

    @Override // javax.inject.a
    public TicketIdCtxTransformer get() {
        return newInstance();
    }
}
