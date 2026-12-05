package in.swiggy.android.tejas.feature.listing.trackactions.model;

import com.swiggy.gandalf.widgets.v2.ActionWidget;
import in.swiggy.android.tejas.commons.feature.listing.ListingCardEntity;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public final class a extends ListingCardEntity {

    @NotNull
    private final ActionWidget data;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a(ActionWidget actionWidget) {
        super(null, null, false, null, 15, null);
        actionWidget.getClass();
        this.data = actionWidget;
    }

    public final ActionWidget a() {
        return this.data;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof a) && Intrinsics.e(this.data, ((a) obj).data);
    }

    @Override // in.swiggy.android.tejas.commons.feature.listing.ListingCardEntity
    public final Object getData() {
        return this.data;
    }

    public final int hashCode() {
        return this.data.hashCode();
    }

    public final String toString() {
        return "ActionWidgetEntity(data=" + this.data + ")";
    }
}
