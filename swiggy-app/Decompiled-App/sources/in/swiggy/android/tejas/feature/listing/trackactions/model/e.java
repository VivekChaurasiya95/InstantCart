package in.swiggy.android.tejas.feature.listing.trackactions.model;

import com.swiggy.gandalf.widgets.v2.ActionableInfoPanel;
import in.swiggy.android.tejas.commons.feature.listing.ListingCardEntity;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public final class e extends ListingCardEntity {

    @NotNull
    private final ActionableInfoPanel data;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e(ActionableInfoPanel actionableInfoPanel) {
        super(null, null, false, null, 15, null);
        actionableInfoPanel.getClass();
        this.data = actionableInfoPanel;
    }

    public final ActionableInfoPanel a() {
        return this.data;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof e) && Intrinsics.e(this.data, ((e) obj).data);
    }

    @Override // in.swiggy.android.tejas.commons.feature.listing.ListingCardEntity
    public final Object getData() {
        return this.data;
    }

    public final int hashCode() {
        return this.data.hashCode();
    }

    public final String toString() {
        return "TrackActionsActionableInfoPanelEntity(data=" + this.data + ")";
    }
}
