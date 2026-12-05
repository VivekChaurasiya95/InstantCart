package in.swiggy.android.tejas.commons.feature.dineout.deals.model;

import in.swiggy.android.tejas.commons.feature.dineout.widgets.model.GuestTicketDetail;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0012\u001a\u00020\u0013HÖ\u0001J\t\u0010\u0014\u001a\u00020\u0015HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0016"}, d2 = {"Lin/swiggy/android/tejas/commons/feature/dineout/deals/model/DateAndGuestData;", "", "ticketDetail", "Lin/swiggy/android/tejas/commons/feature/dineout/widgets/model/GuestTicketDetail;", "dealTimingInfo", "Lin/swiggy/android/tejas/commons/feature/dineout/deals/model/CombinedInventoryEntity;", "<init>", "(Lin/swiggy/android/tejas/commons/feature/dineout/widgets/model/GuestTicketDetail;Lin/swiggy/android/tejas/commons/feature/dineout/deals/model/CombinedInventoryEntity;)V", "getTicketDetail", "()Lin/swiggy/android/tejas/commons/feature/dineout/widgets/model/GuestTicketDetail;", "getDealTimingInfo", "()Lin/swiggy/android/tejas/commons/feature/dineout/deals/model/CombinedInventoryEntity;", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final /* data */ class DateAndGuestData {

    @NotNull
    private final CombinedInventoryEntity dealTimingInfo;

    @NotNull
    private final GuestTicketDetail ticketDetail;

    public DateAndGuestData(@NotNull GuestTicketDetail guestTicketDetail, @NotNull CombinedInventoryEntity combinedInventoryEntity) {
        guestTicketDetail.getClass();
        combinedInventoryEntity.getClass();
        this.ticketDetail = guestTicketDetail;
        this.dealTimingInfo = combinedInventoryEntity;
    }

    public static /* synthetic */ DateAndGuestData copy$default(DateAndGuestData dateAndGuestData, GuestTicketDetail guestTicketDetail, CombinedInventoryEntity combinedInventoryEntity, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            guestTicketDetail = dateAndGuestData.ticketDetail;
        }
        if ((i2 & 2) != 0) {
            combinedInventoryEntity = dateAndGuestData.dealTimingInfo;
        }
        return dateAndGuestData.copy(guestTicketDetail, combinedInventoryEntity);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final GuestTicketDetail getTicketDetail() {
        return this.ticketDetail;
    }

    @NotNull
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final CombinedInventoryEntity getDealTimingInfo() {
        return this.dealTimingInfo;
    }

    @NotNull
    public final DateAndGuestData copy(@NotNull GuestTicketDetail ticketDetail, @NotNull CombinedInventoryEntity dealTimingInfo) {
        ticketDetail.getClass();
        dealTimingInfo.getClass();
        return new DateAndGuestData(ticketDetail, dealTimingInfo);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof DateAndGuestData)) {
            return false;
        }
        DateAndGuestData dateAndGuestData = (DateAndGuestData) other;
        return Intrinsics.e(this.ticketDetail, dateAndGuestData.ticketDetail) && Intrinsics.e(this.dealTimingInfo, dateAndGuestData.dealTimingInfo);
    }

    @NotNull
    public final CombinedInventoryEntity getDealTimingInfo() {
        return this.dealTimingInfo;
    }

    @NotNull
    public final GuestTicketDetail getTicketDetail() {
        return this.ticketDetail;
    }

    public int hashCode() {
        return this.dealTimingInfo.hashCode() + (this.ticketDetail.hashCode() * 31);
    }

    @NotNull
    public String toString() {
        return "DateAndGuestData(ticketDetail=" + this.ticketDetail + ", dealTimingInfo=" + this.dealTimingInfo + ")";
    }
}
