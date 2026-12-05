package in.swiggy.android.tejas.feature.listing.navigation.model;

import in.swiggy.android.tejas.commons.feature.listing.ListingCardEntity;
import kotlin.jvm.internal.m;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public final class d extends ListingCardEntity {

    @NotNull
    private final c data;

    @NotNull
    private final String widgetId;

    public d(c cVar) {
        super(null, null, false, null, 15, null);
        this.data = cVar;
        this.widgetId = "null";
    }

    public final d a() {
        Object objA = m.t().a(m.t().c(this), d.class);
        objA.getClass();
        return (d) objA;
    }

    public final c b() {
        return this.data;
    }

    @Override // in.swiggy.android.tejas.commons.feature.listing.ListingCardEntity
    public final Object getData() {
        return this.data;
    }

    public final String getWidgetId() {
        return this.widgetId;
    }
}
