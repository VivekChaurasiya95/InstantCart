package in.swiggy.android.tejas.commons.feature.dineout.deals.model;

import androidx.appcompat.widget.a1;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B)\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006¢\u0006\u0004\b\b\u0010\tJ\u000b\u0010\u000f\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0010\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006HÆ\u0003J1\u0010\u0012\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\u000e\b\u0002\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006HÆ\u0001J\u0013\u0010\u0013\u001a\u00020\u00142\b\u0010\u0015\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0016\u001a\u00020\u0017HÖ\u0001J\t\u0010\u0018\u001a\u00020\u0019HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\u000bR\u0017\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000e¨\u0006\u001a"}, d2 = {"Lin/swiggy/android/tejas/commons/feature/dineout/deals/model/CombinedInventoryOffers;", "", "header", "Lin/swiggy/android/tejas/commons/feature/dineout/deals/model/InventoryTextInfo;", "footer", "ticketListings", "", "Lin/swiggy/android/tejas/commons/feature/dineout/deals/model/TicketListings;", "<init>", "(Lin/swiggy/android/tejas/commons/feature/dineout/deals/model/InventoryTextInfo;Lin/swiggy/android/tejas/commons/feature/dineout/deals/model/InventoryTextInfo;Ljava/util/List;)V", "getHeader", "()Lin/swiggy/android/tejas/commons/feature/dineout/deals/model/InventoryTextInfo;", "getFooter", "getTicketListings", "()Ljava/util/List;", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "", "toString", "", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final /* data */ class CombinedInventoryOffers {
    private final InventoryTextInfo footer;
    private final InventoryTextInfo header;

    @NotNull
    private final List<TicketListings> ticketListings;

    public CombinedInventoryOffers(InventoryTextInfo inventoryTextInfo, InventoryTextInfo inventoryTextInfo2, @NotNull List<TicketListings> list) {
        list.getClass();
        this.header = inventoryTextInfo;
        this.footer = inventoryTextInfo2;
        this.ticketListings = list;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ CombinedInventoryOffers copy$default(CombinedInventoryOffers combinedInventoryOffers, InventoryTextInfo inventoryTextInfo, InventoryTextInfo inventoryTextInfo2, List list, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            inventoryTextInfo = combinedInventoryOffers.header;
        }
        if ((i2 & 2) != 0) {
            inventoryTextInfo2 = combinedInventoryOffers.footer;
        }
        if ((i2 & 4) != 0) {
            list = combinedInventoryOffers.ticketListings;
        }
        return combinedInventoryOffers.copy(inventoryTextInfo, inventoryTextInfo2, list);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final InventoryTextInfo getHeader() {
        return this.header;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final InventoryTextInfo getFooter() {
        return this.footer;
    }

    @NotNull
    public final List<TicketListings> component3() {
        return this.ticketListings;
    }

    @NotNull
    public final CombinedInventoryOffers copy(InventoryTextInfo header, InventoryTextInfo footer, @NotNull List<TicketListings> ticketListings) {
        ticketListings.getClass();
        return new CombinedInventoryOffers(header, footer, ticketListings);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof CombinedInventoryOffers)) {
            return false;
        }
        CombinedInventoryOffers combinedInventoryOffers = (CombinedInventoryOffers) other;
        return Intrinsics.e(this.header, combinedInventoryOffers.header) && Intrinsics.e(this.footer, combinedInventoryOffers.footer) && Intrinsics.e(this.ticketListings, combinedInventoryOffers.ticketListings);
    }

    public final InventoryTextInfo getFooter() {
        return this.footer;
    }

    public final InventoryTextInfo getHeader() {
        return this.header;
    }

    @NotNull
    public final List<TicketListings> getTicketListings() {
        return this.ticketListings;
    }

    public int hashCode() {
        InventoryTextInfo inventoryTextInfo = this.header;
        int iHashCode = (inventoryTextInfo == null ? 0 : inventoryTextInfo.hashCode()) * 31;
        InventoryTextInfo inventoryTextInfo2 = this.footer;
        return this.ticketListings.hashCode() + ((iHashCode + (inventoryTextInfo2 != null ? inventoryTextInfo2.hashCode() : 0)) * 31);
    }

    @NotNull
    public String toString() {
        InventoryTextInfo inventoryTextInfo = this.header;
        InventoryTextInfo inventoryTextInfo2 = this.footer;
        List<TicketListings> list = this.ticketListings;
        StringBuilder sb = new StringBuilder("CombinedInventoryOffers(header=");
        sb.append(inventoryTextInfo);
        sb.append(", footer=");
        sb.append(inventoryTextInfo2);
        sb.append(", ticketListings=");
        return a1.m(sb, list, ")");
    }
}
