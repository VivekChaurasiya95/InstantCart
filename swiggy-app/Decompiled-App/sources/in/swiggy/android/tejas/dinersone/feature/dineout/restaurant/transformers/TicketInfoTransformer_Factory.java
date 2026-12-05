package in.swiggy.android.tejas.dinersone.feature.dineout.restaurant.transformers;

import dagger.internal.e;

/* JADX INFO: loaded from: classes7.dex */
public final class TicketInfoTransformer_Factory implements e {

    public static final class InstanceHolder {
        static final TicketInfoTransformer_Factory INSTANCE = new TicketInfoTransformer_Factory();

        private InstanceHolder() {
        }
    }

    public static TicketInfoTransformer_Factory create() {
        return InstanceHolder.INSTANCE;
    }

    public static TicketInfoTransformer newInstance() {
        return new TicketInfoTransformer();
    }

    @Override // javax.inject.a
    public TicketInfoTransformer get() {
        return newInstance();
    }
}
