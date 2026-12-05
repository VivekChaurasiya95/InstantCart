package in.swiggy.android.tejas.feature.listing.trackactions.model;

import com.swiggy.gandalf.widgets.v2.OrderInfoInstructionsWidget;
import in.swiggy.android.tejas.commons.feature.listing.ListingCardEntity;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public final class c extends ListingCardEntity {

    @NotNull
    private final OrderInfoInstructionsWidget data;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c(OrderInfoInstructionsWidget orderInfoInstructionsWidget) {
        super(null, null, false, null, 15, null);
        orderInfoInstructionsWidget.getClass();
        this.data = orderInfoInstructionsWidget;
    }

    public final OrderInfoInstructionsWidget a() {
        return this.data;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof c) && Intrinsics.e(this.data, ((c) obj).data);
    }

    @Override // in.swiggy.android.tejas.commons.feature.listing.ListingCardEntity
    public final Object getData() {
        return this.data;
    }

    public final int hashCode() {
        return this.data.hashCode();
    }

    public final String toString() {
        return "OrderInfoInstructionsWidgetEntity(data=" + this.data + ")";
    }
}
