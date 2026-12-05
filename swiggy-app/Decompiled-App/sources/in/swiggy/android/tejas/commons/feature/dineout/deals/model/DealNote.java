package in.swiggy.android.tejas.commons.feature.dineout.deals.model;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\t\u0010\n\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000b\u001a\u00020\u0003HÆ\u0003J\u001d\u0010\f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\r\u001a\u00020\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0010\u001a\u00020\u0011HÖ\u0001J\t\u0010\u0012\u001a\u00020\u0013HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\b¨\u0006\u0014"}, d2 = {"Lin/swiggy/android/tejas/commons/feature/dineout/deals/model/DealNote;", "", "tnc", "Lin/swiggy/android/tejas/commons/feature/dineout/deals/model/InventoryTextInfo;", "thingsToRemember", "<init>", "(Lin/swiggy/android/tejas/commons/feature/dineout/deals/model/InventoryTextInfo;Lin/swiggy/android/tejas/commons/feature/dineout/deals/model/InventoryTextInfo;)V", "getTnc", "()Lin/swiggy/android/tejas/commons/feature/dineout/deals/model/InventoryTextInfo;", "getThingsToRemember", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final /* data */ class DealNote {

    @NotNull
    private final InventoryTextInfo thingsToRemember;

    @NotNull
    private final InventoryTextInfo tnc;

    public DealNote(@NotNull InventoryTextInfo inventoryTextInfo, @NotNull InventoryTextInfo inventoryTextInfo2) {
        inventoryTextInfo.getClass();
        inventoryTextInfo2.getClass();
        this.tnc = inventoryTextInfo;
        this.thingsToRemember = inventoryTextInfo2;
    }

    public static /* synthetic */ DealNote copy$default(DealNote dealNote, InventoryTextInfo inventoryTextInfo, InventoryTextInfo inventoryTextInfo2, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            inventoryTextInfo = dealNote.tnc;
        }
        if ((i2 & 2) != 0) {
            inventoryTextInfo2 = dealNote.thingsToRemember;
        }
        return dealNote.copy(inventoryTextInfo, inventoryTextInfo2);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final InventoryTextInfo getTnc() {
        return this.tnc;
    }

    @NotNull
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final InventoryTextInfo getThingsToRemember() {
        return this.thingsToRemember;
    }

    @NotNull
    public final DealNote copy(@NotNull InventoryTextInfo tnc, @NotNull InventoryTextInfo thingsToRemember) {
        tnc.getClass();
        thingsToRemember.getClass();
        return new DealNote(tnc, thingsToRemember);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof DealNote)) {
            return false;
        }
        DealNote dealNote = (DealNote) other;
        return Intrinsics.e(this.tnc, dealNote.tnc) && Intrinsics.e(this.thingsToRemember, dealNote.thingsToRemember);
    }

    @NotNull
    public final InventoryTextInfo getThingsToRemember() {
        return this.thingsToRemember;
    }

    @NotNull
    public final InventoryTextInfo getTnc() {
        return this.tnc;
    }

    public int hashCode() {
        return this.thingsToRemember.hashCode() + (this.tnc.hashCode() * 31);
    }

    @NotNull
    public String toString() {
        return "DealNote(tnc=" + this.tnc + ", thingsToRemember=" + this.thingsToRemember + ")";
    }
}
