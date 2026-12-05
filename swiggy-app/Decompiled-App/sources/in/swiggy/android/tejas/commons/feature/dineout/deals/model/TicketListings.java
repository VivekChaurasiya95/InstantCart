package in.swiggy.android.tejas.commons.feature.dineout.deals.model;

import androidx.camera.camera2.internal.l;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0014\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001BA\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\n0\t\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\f¢\u0006\u0004\b\r\u0010\u000eJ\t\u0010\u0019\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001a\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001b\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u001c\u001a\u0004\u0018\u00010\u0007HÆ\u0003J\u000f\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\n0\tHÆ\u0003J\u000b\u0010\u001e\u001a\u0004\u0018\u00010\fHÆ\u0003JO\u0010\u001f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00072\u000e\b\u0002\u0010\b\u001a\b\u0012\u0004\u0012\u00020\n0\t2\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\fHÆ\u0001J\u0013\u0010 \u001a\u00020!2\b\u0010\"\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010#\u001a\u00020$HÖ\u0001J\t\u0010%\u001a\u00020\u0007HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0010R\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0010R\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u0017\u0010\b\u001a\b\u0012\u0004\u0012\u00020\n0\t¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016R\u0013\u0010\u000b\u001a\u0004\u0018\u00010\f¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0018¨\u0006&"}, d2 = {"Lin/swiggy/android/tejas/commons/feature/dineout/deals/model/TicketListings;", "", "disabledHeaders", "Lin/swiggy/android/tejas/commons/feature/dineout/deals/model/InventoryTextInfo;", "header", "footer", "backgroundColor", "", "ticketDetail", "", "Lin/swiggy/android/tejas/commons/feature/dineout/deals/model/TicketDetail;", "slotStyles", "Lin/swiggy/android/tejas/commons/feature/dineout/deals/model/SlotStylesData;", "<init>", "(Lin/swiggy/android/tejas/commons/feature/dineout/deals/model/InventoryTextInfo;Lin/swiggy/android/tejas/commons/feature/dineout/deals/model/InventoryTextInfo;Lin/swiggy/android/tejas/commons/feature/dineout/deals/model/InventoryTextInfo;Ljava/lang/String;Ljava/util/List;Lin/swiggy/android/tejas/commons/feature/dineout/deals/model/SlotStylesData;)V", "getDisabledHeaders", "()Lin/swiggy/android/tejas/commons/feature/dineout/deals/model/InventoryTextInfo;", "getHeader", "getFooter", "getBackgroundColor", "()Ljava/lang/String;", "getTicketDetail", "()Ljava/util/List;", "getSlotStyles", "()Lin/swiggy/android/tejas/commons/feature/dineout/deals/model/SlotStylesData;", "component1", "component2", "component3", "component4", "component5", "component6", "copy", "equals", "", "other", "hashCode", "", "toString", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final /* data */ class TicketListings {
    private final String backgroundColor;

    @NotNull
    private final InventoryTextInfo disabledHeaders;

    @NotNull
    private final InventoryTextInfo footer;

    @NotNull
    private final InventoryTextInfo header;
    private final SlotStylesData slotStyles;

    @NotNull
    private final List<TicketDetail> ticketDetail;

    public TicketListings(@NotNull InventoryTextInfo inventoryTextInfo, @NotNull InventoryTextInfo inventoryTextInfo2, @NotNull InventoryTextInfo inventoryTextInfo3, String str, @NotNull List<TicketDetail> list, SlotStylesData slotStylesData) {
        inventoryTextInfo.getClass();
        inventoryTextInfo2.getClass();
        inventoryTextInfo3.getClass();
        list.getClass();
        this.disabledHeaders = inventoryTextInfo;
        this.header = inventoryTextInfo2;
        this.footer = inventoryTextInfo3;
        this.backgroundColor = str;
        this.ticketDetail = list;
        this.slotStyles = slotStylesData;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ TicketListings copy$default(TicketListings ticketListings, InventoryTextInfo inventoryTextInfo, InventoryTextInfo inventoryTextInfo2, InventoryTextInfo inventoryTextInfo3, String str, List list, SlotStylesData slotStylesData, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            inventoryTextInfo = ticketListings.disabledHeaders;
        }
        if ((i2 & 2) != 0) {
            inventoryTextInfo2 = ticketListings.header;
        }
        if ((i2 & 4) != 0) {
            inventoryTextInfo3 = ticketListings.footer;
        }
        if ((i2 & 8) != 0) {
            str = ticketListings.backgroundColor;
        }
        if ((i2 & 16) != 0) {
            list = ticketListings.ticketDetail;
        }
        if ((i2 & 32) != 0) {
            slotStylesData = ticketListings.slotStyles;
        }
        List list2 = list;
        SlotStylesData slotStylesData2 = slotStylesData;
        return ticketListings.copy(inventoryTextInfo, inventoryTextInfo2, inventoryTextInfo3, str, list2, slotStylesData2);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final InventoryTextInfo getDisabledHeaders() {
        return this.disabledHeaders;
    }

    @NotNull
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final InventoryTextInfo getHeader() {
        return this.header;
    }

    @NotNull
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final InventoryTextInfo getFooter() {
        return this.footer;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getBackgroundColor() {
        return this.backgroundColor;
    }

    @NotNull
    public final List<TicketDetail> component5() {
        return this.ticketDetail;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final SlotStylesData getSlotStyles() {
        return this.slotStyles;
    }

    @NotNull
    public final TicketListings copy(@NotNull InventoryTextInfo disabledHeaders, @NotNull InventoryTextInfo header, @NotNull InventoryTextInfo footer, String backgroundColor, @NotNull List<TicketDetail> ticketDetail, SlotStylesData slotStyles) {
        disabledHeaders.getClass();
        header.getClass();
        footer.getClass();
        ticketDetail.getClass();
        return new TicketListings(disabledHeaders, header, footer, backgroundColor, ticketDetail, slotStyles);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof TicketListings)) {
            return false;
        }
        TicketListings ticketListings = (TicketListings) other;
        return Intrinsics.e(this.disabledHeaders, ticketListings.disabledHeaders) && Intrinsics.e(this.header, ticketListings.header) && Intrinsics.e(this.footer, ticketListings.footer) && Intrinsics.e(this.backgroundColor, ticketListings.backgroundColor) && Intrinsics.e(this.ticketDetail, ticketListings.ticketDetail) && Intrinsics.e(this.slotStyles, ticketListings.slotStyles);
    }

    public final String getBackgroundColor() {
        return this.backgroundColor;
    }

    @NotNull
    public final InventoryTextInfo getDisabledHeaders() {
        return this.disabledHeaders;
    }

    @NotNull
    public final InventoryTextInfo getFooter() {
        return this.footer;
    }

    @NotNull
    public final InventoryTextInfo getHeader() {
        return this.header;
    }

    public final SlotStylesData getSlotStyles() {
        return this.slotStyles;
    }

    @NotNull
    public final List<TicketDetail> getTicketDetail() {
        return this.ticketDetail;
    }

    public int hashCode() {
        int iHashCode = (this.footer.hashCode() + ((this.header.hashCode() + (this.disabledHeaders.hashCode() * 31)) * 31)) * 31;
        String str = this.backgroundColor;
        int iD = l.d((iHashCode + (str == null ? 0 : str.hashCode())) * 31, 31, this.ticketDetail);
        SlotStylesData slotStylesData = this.slotStyles;
        return iD + (slotStylesData != null ? slotStylesData.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "TicketListings(disabledHeaders=" + this.disabledHeaders + ", header=" + this.header + ", footer=" + this.footer + ", backgroundColor=" + this.backgroundColor + ", ticketDetail=" + this.ticketDetail + ", slotStyles=" + this.slotStyles + ")";
    }
}
