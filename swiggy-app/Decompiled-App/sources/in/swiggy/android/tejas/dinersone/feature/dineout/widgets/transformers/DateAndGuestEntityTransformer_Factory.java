package in.swiggy.android.tejas.dinersone.feature.dineout.widgets.transformers;

import dagger.internal.e;
import in.swiggy.android.tejas.dinersone.feature.dineout.deals.transformers.DateAndGuestWidgetTransformer;

/* JADX INFO: loaded from: classes7.dex */
public final class DateAndGuestEntityTransformer_Factory implements e {
    private final e dateAndGuestWidgetTransformerProvider;

    private DateAndGuestEntityTransformer_Factory(e eVar) {
        this.dateAndGuestWidgetTransformerProvider = eVar;
    }

    public static DateAndGuestEntityTransformer_Factory create(e eVar) {
        return new DateAndGuestEntityTransformer_Factory(eVar);
    }

    public static DateAndGuestEntityTransformer newInstance(DateAndGuestWidgetTransformer dateAndGuestWidgetTransformer) {
        return new DateAndGuestEntityTransformer(dateAndGuestWidgetTransformer);
    }

    @Override // javax.inject.a
    public DateAndGuestEntityTransformer get() {
        return newInstance((DateAndGuestWidgetTransformer) this.dateAndGuestWidgetTransformerProvider.get());
    }
}
