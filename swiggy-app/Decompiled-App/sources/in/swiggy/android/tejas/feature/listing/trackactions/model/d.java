package in.swiggy.android.tejas.feature.listing.trackactions.model;

import com.swiggy.gandalf.widgets.v2.OrderInfoToolbarWidget;
import in.swiggy.android.tejas.commons.feature.listing.ListingCardEntity;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public final class d extends ListingCardEntity {

    @NotNull
    private final OrderInfoToolbarWidget data;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d(OrderInfoToolbarWidget orderInfoToolbarWidget) {
        super(null, null, false, null, 15, null);
        orderInfoToolbarWidget.getClass();
        this.data = orderInfoToolbarWidget;
    }

    public final OrderInfoToolbarWidget a() {
        return this.data;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof d) && Intrinsics.e(this.data, ((d) obj).data);
    }

    @Override // in.swiggy.android.tejas.commons.feature.listing.ListingCardEntity
    public final Object getData() {
        return this.data;
    }

    public final int hashCode() {
        return this.data.hashCode();
    }

    public final String toString() {
        return "OrderInfoToolbarDetailsEntity(data=" + this.data + ")";
    }
}
