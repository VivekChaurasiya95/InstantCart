package in.swiggy.android.tejas.commons.feature.dineout.deals.model;

import androidx.appcompat.widget.a1;
import androidx.camera.camera2.internal.l;
import defpackage.w;
import in.swiggy.android.tejas.commons.feature.dineout.widgets.model.DisplayType;
import in.swiggy.android.tejas.commons.listing.navigation.model.TabEntity;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.EmptyList;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0017\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001BO\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007\u0012\u0006\u0010\t\u001a\u00020\n\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\u0006\u0010\f\u001a\u00020\r\u0012\u000e\b\u0002\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u000f0\u0007¢\u0006\u0004\b\u0010\u0010\u0011J\t\u0010\u001c\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u001d\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000f\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\b0\u0007HÆ\u0003J\t\u0010\u001f\u001a\u00020\nHÆ\u0003J\t\u0010 \u001a\u00020\nHÆ\u0003J\t\u0010!\u001a\u00020\rHÆ\u0003J\u000f\u0010\"\u001a\b\u0012\u0004\u0012\u00020\u000f0\u0007HÆ\u0003J]\u0010#\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\u000e\b\u0002\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u00072\b\b\u0002\u0010\t\u001a\u00020\n2\b\b\u0002\u0010\u000b\u001a\u00020\n2\b\b\u0002\u0010\f\u001a\u00020\r2\u000e\b\u0002\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u000f0\u0007HÆ\u0001J\u0013\u0010$\u001a\u00020\n2\b\u0010%\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010&\u001a\u00020'HÖ\u0001J\t\u0010(\u001a\u00020)HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015R\u0017\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017R\u0011\u0010\t\u001a\u00020\n¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\u0018R\u0011\u0010\u000b\u001a\u00020\n¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\u0018R\u0011\u0010\f\u001a\u00020\r¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u001aR\u0017\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u000f0\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u0017¨\u0006*"}, d2 = {"Lin/swiggy/android/tejas/commons/feature/dineout/deals/model/CombinedInventoryInfo;", "", "header", "Lin/swiggy/android/tejas/commons/feature/dineout/deals/model/InventoryTextInfo;", "offers", "Lin/swiggy/android/tejas/commons/feature/dineout/deals/model/CombinedInventoryOffers;", "dates", "", "Lin/swiggy/android/tejas/commons/feature/dineout/deals/model/DealDateInfoInternal;", "isSlotSoldOutEnabled", "", "isOfferDefaultSelectionEnabled", "displayType", "Lin/swiggy/android/tejas/commons/feature/dineout/widgets/model/DisplayType;", "slotGroupHeader", "Lin/swiggy/android/tejas/commons/listing/navigation/model/TabEntity;", "<init>", "(Lin/swiggy/android/tejas/commons/feature/dineout/deals/model/InventoryTextInfo;Lin/swiggy/android/tejas/commons/feature/dineout/deals/model/CombinedInventoryOffers;Ljava/util/List;ZZLin/swiggy/android/tejas/commons/feature/dineout/widgets/model/DisplayType;Ljava/util/List;)V", "getHeader", "()Lin/swiggy/android/tejas/commons/feature/dineout/deals/model/InventoryTextInfo;", "getOffers", "()Lin/swiggy/android/tejas/commons/feature/dineout/deals/model/CombinedInventoryOffers;", "getDates", "()Ljava/util/List;", "()Z", "getDisplayType", "()Lin/swiggy/android/tejas/commons/feature/dineout/widgets/model/DisplayType;", "getSlotGroupHeader", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "copy", "equals", "other", "hashCode", "", "toString", "", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final /* data */ class CombinedInventoryInfo {

    @NotNull
    private final List<DealDateInfoInternal> dates;

    @NotNull
    private final DisplayType displayType;

    @NotNull
    private final InventoryTextInfo header;
    private final boolean isOfferDefaultSelectionEnabled;
    private final boolean isSlotSoldOutEnabled;
    private final CombinedInventoryOffers offers;

    @NotNull
    private final List<TabEntity> slotGroupHeader;

    public CombinedInventoryInfo(@NotNull InventoryTextInfo inventoryTextInfo, CombinedInventoryOffers combinedInventoryOffers, @NotNull List<DealDateInfoInternal> list, boolean z, boolean z2, @NotNull DisplayType displayType, @NotNull List<TabEntity> list2) {
        inventoryTextInfo.getClass();
        list.getClass();
        displayType.getClass();
        list2.getClass();
        this.header = inventoryTextInfo;
        this.offers = combinedInventoryOffers;
        this.dates = list;
        this.isSlotSoldOutEnabled = z;
        this.isOfferDefaultSelectionEnabled = z2;
        this.displayType = displayType;
        this.slotGroupHeader = list2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ CombinedInventoryInfo copy$default(CombinedInventoryInfo combinedInventoryInfo, InventoryTextInfo inventoryTextInfo, CombinedInventoryOffers combinedInventoryOffers, List list, boolean z, boolean z2, DisplayType displayType, List list2, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            inventoryTextInfo = combinedInventoryInfo.header;
        }
        if ((i2 & 2) != 0) {
            combinedInventoryOffers = combinedInventoryInfo.offers;
        }
        if ((i2 & 4) != 0) {
            list = combinedInventoryInfo.dates;
        }
        if ((i2 & 8) != 0) {
            z = combinedInventoryInfo.isSlotSoldOutEnabled;
        }
        if ((i2 & 16) != 0) {
            z2 = combinedInventoryInfo.isOfferDefaultSelectionEnabled;
        }
        if ((i2 & 32) != 0) {
            displayType = combinedInventoryInfo.displayType;
        }
        if ((i2 & 64) != 0) {
            list2 = combinedInventoryInfo.slotGroupHeader;
        }
        DisplayType displayType2 = displayType;
        List list3 = list2;
        boolean z3 = z2;
        List list4 = list;
        return combinedInventoryInfo.copy(inventoryTextInfo, combinedInventoryOffers, list4, z, z3, displayType2, list3);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final InventoryTextInfo getHeader() {
        return this.header;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final CombinedInventoryOffers getOffers() {
        return this.offers;
    }

    @NotNull
    public final List<DealDateInfoInternal> component3() {
        return this.dates;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final boolean getIsSlotSoldOutEnabled() {
        return this.isSlotSoldOutEnabled;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final boolean getIsOfferDefaultSelectionEnabled() {
        return this.isOfferDefaultSelectionEnabled;
    }

    @NotNull
    /* JADX INFO: renamed from: component6, reason: from getter */
    public final DisplayType getDisplayType() {
        return this.displayType;
    }

    @NotNull
    public final List<TabEntity> component7() {
        return this.slotGroupHeader;
    }

    @NotNull
    public final CombinedInventoryInfo copy(@NotNull InventoryTextInfo header, CombinedInventoryOffers offers, @NotNull List<DealDateInfoInternal> dates, boolean isSlotSoldOutEnabled, boolean isOfferDefaultSelectionEnabled, @NotNull DisplayType displayType, @NotNull List<TabEntity> slotGroupHeader) {
        header.getClass();
        dates.getClass();
        displayType.getClass();
        slotGroupHeader.getClass();
        return new CombinedInventoryInfo(header, offers, dates, isSlotSoldOutEnabled, isOfferDefaultSelectionEnabled, displayType, slotGroupHeader);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof CombinedInventoryInfo)) {
            return false;
        }
        CombinedInventoryInfo combinedInventoryInfo = (CombinedInventoryInfo) other;
        return Intrinsics.e(this.header, combinedInventoryInfo.header) && Intrinsics.e(this.offers, combinedInventoryInfo.offers) && Intrinsics.e(this.dates, combinedInventoryInfo.dates) && this.isSlotSoldOutEnabled == combinedInventoryInfo.isSlotSoldOutEnabled && this.isOfferDefaultSelectionEnabled == combinedInventoryInfo.isOfferDefaultSelectionEnabled && this.displayType == combinedInventoryInfo.displayType && Intrinsics.e(this.slotGroupHeader, combinedInventoryInfo.slotGroupHeader);
    }

    @NotNull
    public final List<DealDateInfoInternal> getDates() {
        return this.dates;
    }

    @NotNull
    public final DisplayType getDisplayType() {
        return this.displayType;
    }

    @NotNull
    public final InventoryTextInfo getHeader() {
        return this.header;
    }

    public final CombinedInventoryOffers getOffers() {
        return this.offers;
    }

    @NotNull
    public final List<TabEntity> getSlotGroupHeader() {
        return this.slotGroupHeader;
    }

    public int hashCode() {
        int iHashCode = this.header.hashCode() * 31;
        CombinedInventoryOffers combinedInventoryOffers = this.offers;
        return this.slotGroupHeader.hashCode() + ((this.displayType.hashCode() + w.c(w.c(l.d((iHashCode + (combinedInventoryOffers == null ? 0 : combinedInventoryOffers.hashCode())) * 31, 31, this.dates), 31, this.isSlotSoldOutEnabled), 31, this.isOfferDefaultSelectionEnabled)) * 31);
    }

    public final boolean isOfferDefaultSelectionEnabled() {
        return this.isOfferDefaultSelectionEnabled;
    }

    public final boolean isSlotSoldOutEnabled() {
        return this.isSlotSoldOutEnabled;
    }

    @NotNull
    public String toString() {
        InventoryTextInfo inventoryTextInfo = this.header;
        CombinedInventoryOffers combinedInventoryOffers = this.offers;
        List<DealDateInfoInternal> list = this.dates;
        boolean z = this.isSlotSoldOutEnabled;
        boolean z2 = this.isOfferDefaultSelectionEnabled;
        DisplayType displayType = this.displayType;
        List<TabEntity> list2 = this.slotGroupHeader;
        StringBuilder sb = new StringBuilder("CombinedInventoryInfo(header=");
        sb.append(inventoryTextInfo);
        sb.append(", offers=");
        sb.append(combinedInventoryOffers);
        sb.append(", dates=");
        sb.append(list);
        sb.append(", isSlotSoldOutEnabled=");
        sb.append(z);
        sb.append(", isOfferDefaultSelectionEnabled=");
        sb.append(z2);
        sb.append(", displayType=");
        sb.append(displayType);
        sb.append(", slotGroupHeader=");
        return a1.m(sb, list2, ")");
    }

    public CombinedInventoryInfo(InventoryTextInfo inventoryTextInfo, CombinedInventoryOffers combinedInventoryOffers, List list, boolean z, boolean z2, DisplayType displayType, List list2, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(inventoryTextInfo, combinedInventoryOffers, list, z, z2, displayType, (i2 & 64) != 0 ? EmptyList.f87280a : list2);
    }
}
