package in.swiggy.android.tejas.commons.feature.dineout.widgets.model;

import androidx.compose.ui.unit.a;
import defpackage.w;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0019\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001BK\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\t\u001a\u00020\u0007\u0012\u0006\u0010\n\u001a\u00020\u0007\u0012\u0006\u0010\u000b\u001a\u00020\f\u0012\b\u0010\r\u001a\u0004\u0018\u00010\u000e¢\u0006\u0004\b\u000f\u0010\u0010J\t\u0010\u001e\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u001f\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\t\u0010 \u001a\u00020\u0007HÆ\u0003J\t\u0010!\u001a\u00020\u0007HÆ\u0003J\t\u0010\"\u001a\u00020\u0007HÆ\u0003J\t\u0010#\u001a\u00020\u0007HÆ\u0003J\t\u0010$\u001a\u00020\fHÆ\u0003J\u000b\u0010%\u001a\u0004\u0018\u00010\u000eHÆ\u0003J]\u0010&\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\u00072\b\b\u0002\u0010\t\u001a\u00020\u00072\b\b\u0002\u0010\n\u001a\u00020\u00072\b\b\u0002\u0010\u000b\u001a\u00020\f2\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u000eHÆ\u0001J\u0013\u0010'\u001a\u00020(2\b\u0010)\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010*\u001a\u00020+HÖ\u0001J\t\u0010,\u001a\u00020\u0007HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016R\u0011\u0010\b\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0016R\u0011\u0010\t\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0016R\u0011\u0010\n\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u0016R\u0011\u0010\u000b\u001a\u00020\f¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u001bR\u0013\u0010\r\u001a\u0004\u0018\u00010\u000e¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u001d¨\u0006-"}, d2 = {"Lin/swiggy/android/tejas/commons/feature/dineout/widgets/model/DealInfo;", "", "dateTimeInfo", "Lin/swiggy/android/tejas/commons/feature/dineout/widgets/model/DateTimeInfo;", "dealValidityInfo", "Lin/swiggy/android/tejas/commons/feature/dineout/widgets/model/DealValidityInfo;", "bookingStatusText", "", "bookingStatusColor", "slot", "dealCategory", "guestInfo", "Lin/swiggy/android/tejas/commons/feature/dineout/widgets/model/GuestInfo;", "ticketCost", "Lin/swiggy/android/tejas/commons/feature/dineout/widgets/model/TicketCost;", "<init>", "(Lin/swiggy/android/tejas/commons/feature/dineout/widgets/model/DateTimeInfo;Lin/swiggy/android/tejas/commons/feature/dineout/widgets/model/DealValidityInfo;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lin/swiggy/android/tejas/commons/feature/dineout/widgets/model/GuestInfo;Lin/swiggy/android/tejas/commons/feature/dineout/widgets/model/TicketCost;)V", "getDateTimeInfo", "()Lin/swiggy/android/tejas/commons/feature/dineout/widgets/model/DateTimeInfo;", "getDealValidityInfo", "()Lin/swiggy/android/tejas/commons/feature/dineout/widgets/model/DealValidityInfo;", "getBookingStatusText", "()Ljava/lang/String;", "getBookingStatusColor", "getSlot", "getDealCategory", "getGuestInfo", "()Lin/swiggy/android/tejas/commons/feature/dineout/widgets/model/GuestInfo;", "getTicketCost", "()Lin/swiggy/android/tejas/commons/feature/dineout/widgets/model/TicketCost;", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "copy", "equals", "", "other", "hashCode", "", "toString", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final /* data */ class DealInfo {

    @NotNull
    private final String bookingStatusColor;

    @NotNull
    private final String bookingStatusText;

    @NotNull
    private final DateTimeInfo dateTimeInfo;

    @NotNull
    private final String dealCategory;
    private final DealValidityInfo dealValidityInfo;

    @NotNull
    private final GuestInfo guestInfo;

    @NotNull
    private final String slot;
    private final TicketCost ticketCost;

    public DealInfo(@NotNull DateTimeInfo dateTimeInfo, DealValidityInfo dealValidityInfo, @NotNull String str, @NotNull String str2, @NotNull String str3, @NotNull String str4, @NotNull GuestInfo guestInfo, TicketCost ticketCost) {
        dateTimeInfo.getClass();
        str.getClass();
        str2.getClass();
        str3.getClass();
        str4.getClass();
        guestInfo.getClass();
        this.dateTimeInfo = dateTimeInfo;
        this.dealValidityInfo = dealValidityInfo;
        this.bookingStatusText = str;
        this.bookingStatusColor = str2;
        this.slot = str3;
        this.dealCategory = str4;
        this.guestInfo = guestInfo;
        this.ticketCost = ticketCost;
    }

    public static /* synthetic */ DealInfo copy$default(DealInfo dealInfo, DateTimeInfo dateTimeInfo, DealValidityInfo dealValidityInfo, String str, String str2, String str3, String str4, GuestInfo guestInfo, TicketCost ticketCost, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            dateTimeInfo = dealInfo.dateTimeInfo;
        }
        if ((i2 & 2) != 0) {
            dealValidityInfo = dealInfo.dealValidityInfo;
        }
        if ((i2 & 4) != 0) {
            str = dealInfo.bookingStatusText;
        }
        if ((i2 & 8) != 0) {
            str2 = dealInfo.bookingStatusColor;
        }
        if ((i2 & 16) != 0) {
            str3 = dealInfo.slot;
        }
        if ((i2 & 32) != 0) {
            str4 = dealInfo.dealCategory;
        }
        if ((i2 & 64) != 0) {
            guestInfo = dealInfo.guestInfo;
        }
        if ((i2 & 128) != 0) {
            ticketCost = dealInfo.ticketCost;
        }
        GuestInfo guestInfo2 = guestInfo;
        TicketCost ticketCost2 = ticketCost;
        String str5 = str3;
        String str6 = str4;
        return dealInfo.copy(dateTimeInfo, dealValidityInfo, str, str2, str5, str6, guestInfo2, ticketCost2);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final DateTimeInfo getDateTimeInfo() {
        return this.dateTimeInfo;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final DealValidityInfo getDealValidityInfo() {
        return this.dealValidityInfo;
    }

    @NotNull
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getBookingStatusText() {
        return this.bookingStatusText;
    }

    @NotNull
    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getBookingStatusColor() {
        return this.bookingStatusColor;
    }

    @NotNull
    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getSlot() {
        return this.slot;
    }

    @NotNull
    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getDealCategory() {
        return this.dealCategory;
    }

    @NotNull
    /* JADX INFO: renamed from: component7, reason: from getter */
    public final GuestInfo getGuestInfo() {
        return this.guestInfo;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final TicketCost getTicketCost() {
        return this.ticketCost;
    }

    @NotNull
    public final DealInfo copy(@NotNull DateTimeInfo dateTimeInfo, DealValidityInfo dealValidityInfo, @NotNull String bookingStatusText, @NotNull String bookingStatusColor, @NotNull String slot, @NotNull String dealCategory, @NotNull GuestInfo guestInfo, TicketCost ticketCost) {
        dateTimeInfo.getClass();
        bookingStatusText.getClass();
        bookingStatusColor.getClass();
        slot.getClass();
        dealCategory.getClass();
        guestInfo.getClass();
        return new DealInfo(dateTimeInfo, dealValidityInfo, bookingStatusText, bookingStatusColor, slot, dealCategory, guestInfo, ticketCost);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof DealInfo)) {
            return false;
        }
        DealInfo dealInfo = (DealInfo) other;
        return Intrinsics.e(this.dateTimeInfo, dealInfo.dateTimeInfo) && Intrinsics.e(this.dealValidityInfo, dealInfo.dealValidityInfo) && Intrinsics.e(this.bookingStatusText, dealInfo.bookingStatusText) && Intrinsics.e(this.bookingStatusColor, dealInfo.bookingStatusColor) && Intrinsics.e(this.slot, dealInfo.slot) && Intrinsics.e(this.dealCategory, dealInfo.dealCategory) && Intrinsics.e(this.guestInfo, dealInfo.guestInfo) && Intrinsics.e(this.ticketCost, dealInfo.ticketCost);
    }

    @NotNull
    public final String getBookingStatusColor() {
        return this.bookingStatusColor;
    }

    @NotNull
    public final String getBookingStatusText() {
        return this.bookingStatusText;
    }

    @NotNull
    public final DateTimeInfo getDateTimeInfo() {
        return this.dateTimeInfo;
    }

    @NotNull
    public final String getDealCategory() {
        return this.dealCategory;
    }

    public final DealValidityInfo getDealValidityInfo() {
        return this.dealValidityInfo;
    }

    @NotNull
    public final GuestInfo getGuestInfo() {
        return this.guestInfo;
    }

    @NotNull
    public final String getSlot() {
        return this.slot;
    }

    public final TicketCost getTicketCost() {
        return this.ticketCost;
    }

    public int hashCode() {
        int iHashCode = this.dateTimeInfo.hashCode() * 31;
        DealValidityInfo dealValidityInfo = this.dealValidityInfo;
        int iHashCode2 = (this.guestInfo.hashCode() + w.b(w.b(w.b(w.b((iHashCode + (dealValidityInfo == null ? 0 : dealValidityInfo.hashCode())) * 31, 31, this.bookingStatusText), 31, this.bookingStatusColor), 31, this.slot), 31, this.dealCategory)) * 31;
        TicketCost ticketCost = this.ticketCost;
        return iHashCode2 + (ticketCost != null ? ticketCost.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        DateTimeInfo dateTimeInfo = this.dateTimeInfo;
        DealValidityInfo dealValidityInfo = this.dealValidityInfo;
        String str = this.bookingStatusText;
        String str2 = this.bookingStatusColor;
        String str3 = this.slot;
        String str4 = this.dealCategory;
        GuestInfo guestInfo = this.guestInfo;
        TicketCost ticketCost = this.ticketCost;
        StringBuilder sb = new StringBuilder("DealInfo(dateTimeInfo=");
        sb.append(dateTimeInfo);
        sb.append(", dealValidityInfo=");
        sb.append(dealValidityInfo);
        sb.append(", bookingStatusText=");
        a.z(sb, str, ", bookingStatusColor=", str2, ", slot=");
        a.z(sb, str3, ", dealCategory=", str4, ", guestInfo=");
        sb.append(guestInfo);
        sb.append(", ticketCost=");
        sb.append(ticketCost);
        sb.append(")");
        return sb.toString();
    }
}
