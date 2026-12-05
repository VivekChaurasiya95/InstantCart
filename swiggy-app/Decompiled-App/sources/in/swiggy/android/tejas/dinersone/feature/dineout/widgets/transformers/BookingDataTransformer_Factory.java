package in.swiggy.android.tejas.dinersone.feature.dineout.widgets.transformers;

import dagger.internal.e;
import in.swiggy.android.tejas.commons.transformers.c;

/* JADX INFO: loaded from: classes7.dex */
public final class BookingDataTransformer_Factory implements e {
    private final e dealTransformerProvider;
    private final e headerTransformerProvider;

    private BookingDataTransformer_Factory(e eVar, e eVar2) {
        this.dealTransformerProvider = eVar;
        this.headerTransformerProvider = eVar2;
    }

    public static BookingDataTransformer_Factory create(e eVar, e eVar2) {
        return new BookingDataTransformer_Factory(eVar, eVar2);
    }

    public static BookingDataTransformer newInstance(c cVar, c cVar2) {
        return new BookingDataTransformer(cVar, cVar2);
    }

    @Override // javax.inject.a
    public BookingDataTransformer get() {
        return newInstance((c) this.dealTransformerProvider.get(), (c) this.headerTransformerProvider.get());
    }
}
