package in.swiggy.android.tejas.commons.feature.dineout.widgets.model;

import androidx.camera.camera2.internal.l;
import androidx.compose.ui.unit.a;
import com.google.mlkit.vision.barcode.common.Barcode;
import defpackage.w;
import in.swiggy.android.tejas.commons.events.grid.model.EntityTileTextContainer;
import in.swiggy.android.tejas.commons.listing.cta.model.CTA;
import in.swiggy.android.tejas.commons.listing.grid.model.WidgetBorder;
import in.swiggy.android.tejas.commons.widgets.model.NudgeData;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000X\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b'\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001Bw\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u0006\u0010\n\u001a\u00020\u000b\u0012\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000e0\r\u0012\u0006\u0010\u000f\u001a\u00020\u0003\u0012\u0006\u0010\u0010\u001a\u00020\u0003\u0012\u0006\u0010\u0011\u001a\u00020\u0003\u0012\u0006\u0010\u0012\u001a\u00020\u0003\u0012\u0006\u0010\u0013\u001a\u00020\u0014\u0012\u0006\u0010\u0015\u001a\u00020\u0016\u0012\b\u0010\u0017\u001a\u0004\u0018\u00010\u0018¢\u0006\u0004\b\u0019\u0010\u001aJ\t\u00101\u001a\u00020\u0003HÆ\u0003J\t\u00102\u001a\u00020\u0005HÆ\u0003J\t\u00103\u001a\u00020\u0007HÆ\u0003J\t\u00104\u001a\u00020\tHÆ\u0003J\t\u00105\u001a\u00020\u000bHÆ\u0003J\u000f\u00106\u001a\b\u0012\u0004\u0012\u00020\u000e0\rHÆ\u0003J\t\u00107\u001a\u00020\u0003HÆ\u0003J\t\u00108\u001a\u00020\u0003HÆ\u0003J\t\u00109\u001a\u00020\u0003HÆ\u0003J\t\u0010:\u001a\u00020\u0003HÆ\u0003J\t\u0010;\u001a\u00020\u0014HÆ\u0003J\t\u0010<\u001a\u00020\u0016HÆ\u0003J\u000b\u0010=\u001a\u0004\u0018\u00010\u0018HÆ\u0003J\u0093\u0001\u0010>\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\t2\b\b\u0002\u0010\n\u001a\u00020\u000b2\u000e\b\u0002\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000e0\r2\b\b\u0002\u0010\u000f\u001a\u00020\u00032\b\b\u0002\u0010\u0010\u001a\u00020\u00032\b\b\u0002\u0010\u0011\u001a\u00020\u00032\b\b\u0002\u0010\u0012\u001a\u00020\u00032\b\b\u0002\u0010\u0013\u001a\u00020\u00142\b\b\u0002\u0010\u0015\u001a\u00020\u00162\n\b\u0002\u0010\u0017\u001a\u0004\u0018\u00010\u0018HÆ\u0001J\u0013\u0010?\u001a\u00020@2\b\u0010A\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010B\u001a\u00020CHÖ\u0001J\t\u0010D\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u001cR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u001eR\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010 R\u0011\u0010\b\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b!\u0010\"R\u0011\u0010\n\u001a\u00020\u000b¢\u0006\b\n\u0000\u001a\u0004\b#\u0010$R\u0017\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000e0\r¢\u0006\b\n\u0000\u001a\u0004\b%\u0010&R\u0011\u0010\u000f\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b'\u0010\u001cR\u0011\u0010\u0010\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b(\u0010\u001cR\u0011\u0010\u0011\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b)\u0010\u001cR\u0011\u0010\u0012\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b*\u0010\u001cR\u0011\u0010\u0013\u001a\u00020\u0014¢\u0006\b\n\u0000\u001a\u0004\b+\u0010,R\u0011\u0010\u0015\u001a\u00020\u0016¢\u0006\b\n\u0000\u001a\u0004\b-\u0010.R\u0013\u0010\u0017\u001a\u0004\u0018\u00010\u0018¢\u0006\b\n\u0000\u001a\u0004\b/\u00100¨\u0006E"}, d2 = {"Lin/swiggy/android/tejas/commons/feature/dineout/widgets/model/Deal;", "", EntityTileTextContainer.TITLE, "", "dealInfo", "Lin/swiggy/android/tejas/commons/feature/dineout/widgets/model/DealInfo;", "offerDetails", "Lin/swiggy/android/tejas/commons/feature/dineout/widgets/model/OfferDetails;", "restaurantInfo", "Lin/swiggy/android/tejas/commons/feature/dineout/widgets/model/RestaurantInfo;", "phoneDetails", "Lin/swiggy/android/tejas/commons/feature/dineout/widgets/model/PhoneDetails;", "ctas", "", "Lin/swiggy/android/tejas/commons/listing/cta/model/CTA;", "calloutText", "calloutTextColor", "orderId", "accessibilityText", "borderStyle", "Lin/swiggy/android/tejas/commons/listing/grid/model/WidgetBorder;", "bookingCardType", "Lin/swiggy/android/tejas/commons/feature/dineout/widgets/model/BookingCardType;", "nudge", "Lin/swiggy/android/tejas/commons/widgets/model/NudgeData;", "<init>", "(Ljava/lang/String;Lin/swiggy/android/tejas/commons/feature/dineout/widgets/model/DealInfo;Lin/swiggy/android/tejas/commons/feature/dineout/widgets/model/OfferDetails;Lin/swiggy/android/tejas/commons/feature/dineout/widgets/model/RestaurantInfo;Lin/swiggy/android/tejas/commons/feature/dineout/widgets/model/PhoneDetails;Ljava/util/List;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lin/swiggy/android/tejas/commons/listing/grid/model/WidgetBorder;Lin/swiggy/android/tejas/commons/feature/dineout/widgets/model/BookingCardType;Lin/swiggy/android/tejas/commons/widgets/model/NudgeData;)V", "getTitle", "()Ljava/lang/String;", "getDealInfo", "()Lin/swiggy/android/tejas/commons/feature/dineout/widgets/model/DealInfo;", "getOfferDetails", "()Lin/swiggy/android/tejas/commons/feature/dineout/widgets/model/OfferDetails;", "getRestaurantInfo", "()Lin/swiggy/android/tejas/commons/feature/dineout/widgets/model/RestaurantInfo;", "getPhoneDetails", "()Lin/swiggy/android/tejas/commons/feature/dineout/widgets/model/PhoneDetails;", "getCtas", "()Ljava/util/List;", "getCalloutText", "getCalloutTextColor", "getOrderId", "getAccessibilityText", "getBorderStyle", "()Lin/swiggy/android/tejas/commons/listing/grid/model/WidgetBorder;", "getBookingCardType", "()Lin/swiggy/android/tejas/commons/feature/dineout/widgets/model/BookingCardType;", "getNudge", "()Lin/swiggy/android/tejas/commons/widgets/model/NudgeData;", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "component12", "component13", "copy", "equals", "", "other", "hashCode", "", "toString", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final /* data */ class Deal {

    @NotNull
    private final String accessibilityText;

    @NotNull
    private final BookingCardType bookingCardType;

    @NotNull
    private final WidgetBorder borderStyle;

    @NotNull
    private final String calloutText;

    @NotNull
    private final String calloutTextColor;

    @NotNull
    private final List<CTA> ctas;

    @NotNull
    private final DealInfo dealInfo;
    private final NudgeData nudge;

    @NotNull
    private final OfferDetails offerDetails;

    @NotNull
    private final String orderId;

    @NotNull
    private final PhoneDetails phoneDetails;

    @NotNull
    private final RestaurantInfo restaurantInfo;

    @NotNull
    private final String title;

    public Deal(@NotNull String str, @NotNull DealInfo dealInfo, @NotNull OfferDetails offerDetails, @NotNull RestaurantInfo restaurantInfo, @NotNull PhoneDetails phoneDetails, @NotNull List<CTA> list, @NotNull String str2, @NotNull String str3, @NotNull String str4, @NotNull String str5, @NotNull WidgetBorder widgetBorder, @NotNull BookingCardType bookingCardType, NudgeData nudgeData) {
        str.getClass();
        dealInfo.getClass();
        offerDetails.getClass();
        restaurantInfo.getClass();
        phoneDetails.getClass();
        list.getClass();
        str2.getClass();
        str3.getClass();
        str4.getClass();
        str5.getClass();
        widgetBorder.getClass();
        bookingCardType.getClass();
        this.title = str;
        this.dealInfo = dealInfo;
        this.offerDetails = offerDetails;
        this.restaurantInfo = restaurantInfo;
        this.phoneDetails = phoneDetails;
        this.ctas = list;
        this.calloutText = str2;
        this.calloutTextColor = str3;
        this.orderId = str4;
        this.accessibilityText = str5;
        this.borderStyle = widgetBorder;
        this.bookingCardType = bookingCardType;
        this.nudge = nudgeData;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ Deal copy$default(Deal deal, String str, DealInfo dealInfo, OfferDetails offerDetails, RestaurantInfo restaurantInfo, PhoneDetails phoneDetails, List list, String str2, String str3, String str4, String str5, WidgetBorder widgetBorder, BookingCardType bookingCardType, NudgeData nudgeData, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = deal.title;
        }
        return deal.copy(str, (i2 & 2) != 0 ? deal.dealInfo : dealInfo, (i2 & 4) != 0 ? deal.offerDetails : offerDetails, (i2 & 8) != 0 ? deal.restaurantInfo : restaurantInfo, (i2 & 16) != 0 ? deal.phoneDetails : phoneDetails, (i2 & 32) != 0 ? deal.ctas : list, (i2 & 64) != 0 ? deal.calloutText : str2, (i2 & 128) != 0 ? deal.calloutTextColor : str3, (i2 & 256) != 0 ? deal.orderId : str4, (i2 & 512) != 0 ? deal.accessibilityText : str5, (i2 & 1024) != 0 ? deal.borderStyle : widgetBorder, (i2 & Barcode.FORMAT_PDF417) != 0 ? deal.bookingCardType : bookingCardType, (i2 & 4096) != 0 ? deal.nudge : nudgeData);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getTitle() {
        return this.title;
    }

    @NotNull
    /* JADX INFO: renamed from: component10, reason: from getter */
    public final String getAccessibilityText() {
        return this.accessibilityText;
    }

    @NotNull
    /* JADX INFO: renamed from: component11, reason: from getter */
    public final WidgetBorder getBorderStyle() {
        return this.borderStyle;
    }

    @NotNull
    /* JADX INFO: renamed from: component12, reason: from getter */
    public final BookingCardType getBookingCardType() {
        return this.bookingCardType;
    }

    /* JADX INFO: renamed from: component13, reason: from getter */
    public final NudgeData getNudge() {
        return this.nudge;
    }

    @NotNull
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final DealInfo getDealInfo() {
        return this.dealInfo;
    }

    @NotNull
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final OfferDetails getOfferDetails() {
        return this.offerDetails;
    }

    @NotNull
    /* JADX INFO: renamed from: component4, reason: from getter */
    public final RestaurantInfo getRestaurantInfo() {
        return this.restaurantInfo;
    }

    @NotNull
    /* JADX INFO: renamed from: component5, reason: from getter */
    public final PhoneDetails getPhoneDetails() {
        return this.phoneDetails;
    }

    @NotNull
    public final List<CTA> component6() {
        return this.ctas;
    }

    @NotNull
    /* JADX INFO: renamed from: component7, reason: from getter */
    public final String getCalloutText() {
        return this.calloutText;
    }

    @NotNull
    /* JADX INFO: renamed from: component8, reason: from getter */
    public final String getCalloutTextColor() {
        return this.calloutTextColor;
    }

    @NotNull
    /* JADX INFO: renamed from: component9, reason: from getter */
    public final String getOrderId() {
        return this.orderId;
    }

    @NotNull
    public final Deal copy(@NotNull String title, @NotNull DealInfo dealInfo, @NotNull OfferDetails offerDetails, @NotNull RestaurantInfo restaurantInfo, @NotNull PhoneDetails phoneDetails, @NotNull List<CTA> ctas, @NotNull String calloutText, @NotNull String calloutTextColor, @NotNull String orderId, @NotNull String accessibilityText, @NotNull WidgetBorder borderStyle, @NotNull BookingCardType bookingCardType, NudgeData nudge) {
        title.getClass();
        dealInfo.getClass();
        offerDetails.getClass();
        restaurantInfo.getClass();
        phoneDetails.getClass();
        ctas.getClass();
        calloutText.getClass();
        calloutTextColor.getClass();
        orderId.getClass();
        accessibilityText.getClass();
        borderStyle.getClass();
        bookingCardType.getClass();
        return new Deal(title, dealInfo, offerDetails, restaurantInfo, phoneDetails, ctas, calloutText, calloutTextColor, orderId, accessibilityText, borderStyle, bookingCardType, nudge);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof Deal)) {
            return false;
        }
        Deal deal = (Deal) other;
        return Intrinsics.e(this.title, deal.title) && Intrinsics.e(this.dealInfo, deal.dealInfo) && Intrinsics.e(this.offerDetails, deal.offerDetails) && Intrinsics.e(this.restaurantInfo, deal.restaurantInfo) && Intrinsics.e(this.phoneDetails, deal.phoneDetails) && Intrinsics.e(this.ctas, deal.ctas) && Intrinsics.e(this.calloutText, deal.calloutText) && Intrinsics.e(this.calloutTextColor, deal.calloutTextColor) && Intrinsics.e(this.orderId, deal.orderId) && Intrinsics.e(this.accessibilityText, deal.accessibilityText) && Intrinsics.e(this.borderStyle, deal.borderStyle) && this.bookingCardType == deal.bookingCardType && Intrinsics.e(this.nudge, deal.nudge);
    }

    @NotNull
    public final String getAccessibilityText() {
        return this.accessibilityText;
    }

    @NotNull
    public final BookingCardType getBookingCardType() {
        return this.bookingCardType;
    }

    @NotNull
    public final WidgetBorder getBorderStyle() {
        return this.borderStyle;
    }

    @NotNull
    public final String getCalloutText() {
        return this.calloutText;
    }

    @NotNull
    public final String getCalloutTextColor() {
        return this.calloutTextColor;
    }

    @NotNull
    public final List<CTA> getCtas() {
        return this.ctas;
    }

    @NotNull
    public final DealInfo getDealInfo() {
        return this.dealInfo;
    }

    public final NudgeData getNudge() {
        return this.nudge;
    }

    @NotNull
    public final OfferDetails getOfferDetails() {
        return this.offerDetails;
    }

    @NotNull
    public final String getOrderId() {
        return this.orderId;
    }

    @NotNull
    public final PhoneDetails getPhoneDetails() {
        return this.phoneDetails;
    }

    @NotNull
    public final RestaurantInfo getRestaurantInfo() {
        return this.restaurantInfo;
    }

    @NotNull
    public final String getTitle() {
        return this.title;
    }

    public int hashCode() {
        int iHashCode = (this.bookingCardType.hashCode() + ((this.borderStyle.hashCode() + w.b(w.b(w.b(w.b(l.d((this.phoneDetails.hashCode() + ((this.restaurantInfo.hashCode() + ((this.offerDetails.hashCode() + ((this.dealInfo.hashCode() + (this.title.hashCode() * 31)) * 31)) * 31)) * 31)) * 31, 31, this.ctas), 31, this.calloutText), 31, this.calloutTextColor), 31, this.orderId), 31, this.accessibilityText)) * 31)) * 31;
        NudgeData nudgeData = this.nudge;
        return iHashCode + (nudgeData == null ? 0 : nudgeData.hashCode());
    }

    @NotNull
    public String toString() {
        String str = this.title;
        DealInfo dealInfo = this.dealInfo;
        OfferDetails offerDetails = this.offerDetails;
        RestaurantInfo restaurantInfo = this.restaurantInfo;
        PhoneDetails phoneDetails = this.phoneDetails;
        List<CTA> list = this.ctas;
        String str2 = this.calloutText;
        String str3 = this.calloutTextColor;
        String str4 = this.orderId;
        String str5 = this.accessibilityText;
        WidgetBorder widgetBorder = this.borderStyle;
        BookingCardType bookingCardType = this.bookingCardType;
        NudgeData nudgeData = this.nudge;
        StringBuilder sb = new StringBuilder("Deal(title=");
        sb.append(str);
        sb.append(", dealInfo=");
        sb.append(dealInfo);
        sb.append(", offerDetails=");
        sb.append(offerDetails);
        sb.append(", restaurantInfo=");
        sb.append(restaurantInfo);
        sb.append(", phoneDetails=");
        sb.append(phoneDetails);
        sb.append(", ctas=");
        sb.append(list);
        sb.append(", calloutText=");
        a.z(sb, str2, ", calloutTextColor=", str3, ", orderId=");
        a.z(sb, str4, ", accessibilityText=", str5, ", borderStyle=");
        sb.append(widgetBorder);
        sb.append(", bookingCardType=");
        sb.append(bookingCardType);
        sb.append(", nudge=");
        sb.append(nudgeData);
        sb.append(")");
        return sb.toString();
    }
}
