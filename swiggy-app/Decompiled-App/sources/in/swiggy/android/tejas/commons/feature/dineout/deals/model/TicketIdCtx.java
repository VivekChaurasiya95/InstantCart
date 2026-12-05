package in.swiggy.android.tejas.commons.feature.dineout.deals.model;

import androidx.camera.camera2.internal.l;
import androidx.compose.ui.unit.a;
import com.swiggy.assure.v1.x0;
import defpackage.w;
import in.swiggy.android.tejas.commons.events.grid.model.EntityTileTextContainer;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\"\b\u0086\b\u0018\u00002\u00020\u0001Bg\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\b\u0012\b\u0010\t\u001a\u0004\u0018\u00010\b\u0012\b\u0010\n\u001a\u0004\u0018\u00010\b\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\f\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\r\u001a\u0004\u0018\u00010\u0006\u0012\b\b\u0002\u0010\u000e\u001a\u00020\u000f¢\u0006\u0004\b\u0010\u0010\u0011J\t\u0010!\u001a\u00020\u0003HÆ\u0003J\t\u0010\"\u001a\u00020\u0003HÆ\u0003J\u000b\u0010#\u001a\u0004\u0018\u00010\u0006HÆ\u0003J\u0010\u0010$\u001a\u0004\u0018\u00010\bHÆ\u0003¢\u0006\u0002\u0010\u0018J\u0010\u0010%\u001a\u0004\u0018\u00010\bHÆ\u0003¢\u0006\u0002\u0010\u0018J\u0010\u0010&\u001a\u0004\u0018\u00010\bHÆ\u0003¢\u0006\u0002\u0010\u0018J\u000b\u0010'\u001a\u0004\u0018\u00010\u0006HÆ\u0003J\u000b\u0010(\u001a\u0004\u0018\u00010\u0006HÆ\u0003J\u000b\u0010)\u001a\u0004\u0018\u00010\u0006HÆ\u0003J\t\u0010*\u001a\u00020\u000fHÆ\u0003J\u0080\u0001\u0010+\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\b2\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\b2\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\b2\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u00062\b\b\u0002\u0010\u000e\u001a\u00020\u000fHÆ\u0001¢\u0006\u0002\u0010,J\u0013\u0010-\u001a\u00020\u000f2\b\u0010.\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010/\u001a\u00020\u0003HÖ\u0001J\t\u00100\u001a\u00020\u0006HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0013R\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016R\u0015\u0010\u0007\u001a\u0004\u0018\u00010\b¢\u0006\n\n\u0002\u0010\u0019\u001a\u0004\b\u0017\u0010\u0018R\u0015\u0010\t\u001a\u0004\u0018\u00010\b¢\u0006\n\n\u0002\u0010\u0019\u001a\u0004\b\u001a\u0010\u0018R\u0015\u0010\n\u001a\u0004\u0018\u00010\b¢\u0006\n\n\u0002\u0010\u0019\u001a\u0004\b\u001b\u0010\u0018R\u0013\u0010\u000b\u001a\u0004\u0018\u00010\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u0016R\u0013\u0010\f\u001a\u0004\u0018\u00010\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u0016R\u0013\u0010\r\u001a\u0004\u0018\u00010\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u0016R\u0011\u0010\u000e\u001a\u00020\u000f¢\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010 ¨\u00061"}, d2 = {"Lin/swiggy/android/tejas/commons/feature/dineout/deals/model/TicketIdCtx;", "", "slotId", "", "availableInventoryCount", EntityTileTextContainer.TITLE, "", "bookingPrice", "", "flashBookingPrice", "discountPercentage", "displayFee", "offerSubText", "offerSubTextColor", "showSeat", "", "<init>", "(IILjava/lang/String;Ljava/lang/Float;Ljava/lang/Float;Ljava/lang/Float;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Z)V", "getSlotId", "()I", "getAvailableInventoryCount", "getTitle", "()Ljava/lang/String;", "getBookingPrice", "()Ljava/lang/Float;", "Ljava/lang/Float;", "getFlashBookingPrice", "getDiscountPercentage", "getDisplayFee", "getOfferSubText", "getOfferSubTextColor", "getShowSeat", "()Z", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "copy", "(IILjava/lang/String;Ljava/lang/Float;Ljava/lang/Float;Ljava/lang/Float;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Z)Lin/swiggy/android/tejas/commons/feature/dineout/deals/model/TicketIdCtx;", "equals", "other", "hashCode", "toString", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final /* data */ class TicketIdCtx {
    private final int availableInventoryCount;
    private final Float bookingPrice;
    private final Float discountPercentage;
    private final String displayFee;
    private final Float flashBookingPrice;
    private final String offerSubText;
    private final String offerSubTextColor;
    private final boolean showSeat;
    private final int slotId;
    private final String title;

    public /* synthetic */ TicketIdCtx(int i2, int i3, String str, Float f2, Float f3, Float f4, String str2, String str3, String str4, boolean z, int i4, DefaultConstructorMarker defaultConstructorMarker) {
        this(i2, i3, str, f2, f3, f4, str2, str3, str4, (i4 & 512) != 0 ? true : z);
    }

    public static /* synthetic */ TicketIdCtx copy$default(TicketIdCtx ticketIdCtx, int i2, int i3, String str, Float f2, Float f3, Float f4, String str2, String str3, String str4, boolean z, int i4, Object obj) {
        if ((i4 & 1) != 0) {
            i2 = ticketIdCtx.slotId;
        }
        if ((i4 & 2) != 0) {
            i3 = ticketIdCtx.availableInventoryCount;
        }
        if ((i4 & 4) != 0) {
            str = ticketIdCtx.title;
        }
        if ((i4 & 8) != 0) {
            f2 = ticketIdCtx.bookingPrice;
        }
        if ((i4 & 16) != 0) {
            f3 = ticketIdCtx.flashBookingPrice;
        }
        if ((i4 & 32) != 0) {
            f4 = ticketIdCtx.discountPercentage;
        }
        if ((i4 & 64) != 0) {
            str2 = ticketIdCtx.displayFee;
        }
        if ((i4 & 128) != 0) {
            str3 = ticketIdCtx.offerSubText;
        }
        if ((i4 & 256) != 0) {
            str4 = ticketIdCtx.offerSubTextColor;
        }
        if ((i4 & 512) != 0) {
            z = ticketIdCtx.showSeat;
        }
        String str5 = str4;
        boolean z2 = z;
        String str6 = str2;
        String str7 = str3;
        Float f5 = f3;
        Float f6 = f4;
        return ticketIdCtx.copy(i2, i3, str, f2, f5, f6, str6, str7, str5, z2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final int getSlotId() {
        return this.slotId;
    }

    /* JADX INFO: renamed from: component10, reason: from getter */
    public final boolean getShowSeat() {
        return this.showSeat;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final int getAvailableInventoryCount() {
        return this.availableInventoryCount;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getTitle() {
        return this.title;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final Float getBookingPrice() {
        return this.bookingPrice;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final Float getFlashBookingPrice() {
        return this.flashBookingPrice;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final Float getDiscountPercentage() {
        return this.discountPercentage;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final String getDisplayFee() {
        return this.displayFee;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final String getOfferSubText() {
        return this.offerSubText;
    }

    /* JADX INFO: renamed from: component9, reason: from getter */
    public final String getOfferSubTextColor() {
        return this.offerSubTextColor;
    }

    @NotNull
    public final TicketIdCtx copy(int slotId, int availableInventoryCount, String title, Float bookingPrice, Float flashBookingPrice, Float discountPercentage, String displayFee, String offerSubText, String offerSubTextColor, boolean showSeat) {
        return new TicketIdCtx(slotId, availableInventoryCount, title, bookingPrice, flashBookingPrice, discountPercentage, displayFee, offerSubText, offerSubTextColor, showSeat);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof TicketIdCtx)) {
            return false;
        }
        TicketIdCtx ticketIdCtx = (TicketIdCtx) other;
        return this.slotId == ticketIdCtx.slotId && this.availableInventoryCount == ticketIdCtx.availableInventoryCount && Intrinsics.e(this.title, ticketIdCtx.title) && Intrinsics.e(this.bookingPrice, ticketIdCtx.bookingPrice) && Intrinsics.e(this.flashBookingPrice, ticketIdCtx.flashBookingPrice) && Intrinsics.e(this.discountPercentage, ticketIdCtx.discountPercentage) && Intrinsics.e(this.displayFee, ticketIdCtx.displayFee) && Intrinsics.e(this.offerSubText, ticketIdCtx.offerSubText) && Intrinsics.e(this.offerSubTextColor, ticketIdCtx.offerSubTextColor) && this.showSeat == ticketIdCtx.showSeat;
    }

    public final int getAvailableInventoryCount() {
        return this.availableInventoryCount;
    }

    public final Float getBookingPrice() {
        return this.bookingPrice;
    }

    public final Float getDiscountPercentage() {
        return this.discountPercentage;
    }

    public final String getDisplayFee() {
        return this.displayFee;
    }

    public final Float getFlashBookingPrice() {
        return this.flashBookingPrice;
    }

    public final String getOfferSubText() {
        return this.offerSubText;
    }

    public final String getOfferSubTextColor() {
        return this.offerSubTextColor;
    }

    public final boolean getShowSeat() {
        return this.showSeat;
    }

    public final int getSlotId() {
        return this.slotId;
    }

    public final String getTitle() {
        return this.title;
    }

    public int hashCode() {
        int iB = l.b(this.availableInventoryCount, Integer.hashCode(this.slotId) * 31, 31);
        String str = this.title;
        int iHashCode = (iB + (str == null ? 0 : str.hashCode())) * 31;
        Float f2 = this.bookingPrice;
        int iHashCode2 = (iHashCode + (f2 == null ? 0 : f2.hashCode())) * 31;
        Float f3 = this.flashBookingPrice;
        int iHashCode3 = (iHashCode2 + (f3 == null ? 0 : f3.hashCode())) * 31;
        Float f4 = this.discountPercentage;
        int iHashCode4 = (iHashCode3 + (f4 == null ? 0 : f4.hashCode())) * 31;
        String str2 = this.displayFee;
        int iHashCode5 = (iHashCode4 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.offerSubText;
        int iHashCode6 = (iHashCode5 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.offerSubTextColor;
        return Boolean.hashCode(this.showSeat) + ((iHashCode6 + (str4 != null ? str4.hashCode() : 0)) * 31);
    }

    @NotNull
    public String toString() {
        int i2 = this.slotId;
        int i3 = this.availableInventoryCount;
        String str = this.title;
        Float f2 = this.bookingPrice;
        Float f3 = this.flashBookingPrice;
        Float f4 = this.discountPercentage;
        String str2 = this.displayFee;
        String str3 = this.offerSubText;
        String str4 = this.offerSubTextColor;
        boolean z = this.showSeat;
        StringBuilder sbU = w.u("TicketIdCtx(slotId=", ", availableInventoryCount=", i2, i3, ", title=");
        sbU.append(str);
        sbU.append(", bookingPrice=");
        sbU.append(f2);
        sbU.append(", flashBookingPrice=");
        sbU.append(f3);
        sbU.append(", discountPercentage=");
        sbU.append(f4);
        sbU.append(", displayFee=");
        a.z(sbU, str2, ", offerSubText=", str3, ", offerSubTextColor=");
        return x0.n(sbU, str4, ", showSeat=", z, ")");
    }

    public TicketIdCtx(int i2, int i3, String str, Float f2, Float f3, Float f4, String str2, String str3, String str4, boolean z) {
        this.slotId = i2;
        this.availableInventoryCount = i3;
        this.title = str;
        this.bookingPrice = f2;
        this.flashBookingPrice = f3;
        this.discountPercentage = f4;
        this.displayFee = str2;
        this.offerSubText = str3;
        this.offerSubTextColor = str4;
        this.showSeat = z;
    }
}
