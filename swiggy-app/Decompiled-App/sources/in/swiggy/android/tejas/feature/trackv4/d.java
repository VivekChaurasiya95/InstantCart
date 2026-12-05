package in.swiggy.android.tejas.feature.trackv4;

import com.squareup.wire.AnyMessage;
import in.swiggy.android.tejas.commons.feature.listing.ListingCardEntity;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public final class d extends ListingCardEntity {
    private final AnyMessage data;
    private final int pollingInterval;

    @NotNull
    private final String widgetId;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d(AnyMessage anyMessage, String str, int i2) {
        super(null, null, false, null, 15, null);
        str.getClass();
        this.data = anyMessage;
        this.widgetId = str;
        this.pollingInterval = i2;
    }

    public final AnyMessage a() {
        return this.data;
    }

    public final int b() {
        return this.pollingInterval;
    }

    @Override // in.swiggy.android.tejas.commons.feature.listing.ListingCardEntity
    public final Object getData() {
        return this.data;
    }

    public final String getWidgetId() {
        return this.widgetId;
    }
}
