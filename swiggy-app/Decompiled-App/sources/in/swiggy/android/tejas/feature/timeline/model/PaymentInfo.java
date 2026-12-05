package in.swiggy.android.tejas.feature.timeline.model;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.gson.annotations.SerializedName;
import defpackage.w;
import in.swiggy.android.dagger.j4;
import in.swiggy.android.deeplinks.processor.EditReceiverDetailsProcessor;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\t\n\u0002\u0010\u0006\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0007\b\u0087\b\u0018\u00002\u00020\u0001R$\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\bR$\u0010\t\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\t\u0010\u0004\u001a\u0004\b\n\u0010\u0006\"\u0004\b\u000b\u0010\bR$\u0010\r\u001a\u0004\u0018\u00010\f8\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\r\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010\"\u0004\b\u0011\u0010\u0012R$\u0010\u0014\u001a\u0004\u0018\u00010\u00138\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017\"\u0004\b\u0018\u0010\u0019R$\u0010\u001b\u001a\u0004\u0018\u00010\u001a8\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u001d\u0010\u001e\"\u0004\b\u001f\u0010 R\"\u0010\"\u001a\u00020!8\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\"\u0010#\u001a\u0004\b$\u0010%\"\u0004\b&\u0010'¨\u0006("}, d2 = {"Lin/swiggy/android/tejas/feature/timeline/model/PaymentInfo;", "Landroid/os/Parcelable;", "", "paymentLink", "Ljava/lang/String;", "b", "()Ljava/lang/String;", "setPaymentLink", "(Ljava/lang/String;)V", "addressId", "getAddressId", "setAddressId", "", "paymentAmount", "Ljava/lang/Double;", "getPaymentAmount", "()Ljava/lang/Double;", "setPaymentAmount", "(Ljava/lang/Double;)V", "Lin/swiggy/android/tejas/feature/timeline/model/PaymentViewData;", "paymentView", "Lin/swiggy/android/tejas/feature/timeline/model/PaymentViewData;", "c", "()Lin/swiggy/android/tejas/feature/timeline/model/PaymentViewData;", "setPaymentView", "(Lin/swiggy/android/tejas/feature/timeline/model/PaymentViewData;)V", "Lin/swiggy/android/tejas/feature/timeline/model/OverlayCtaType;", "overlayCta", "Lin/swiggy/android/tejas/feature/timeline/model/OverlayCtaType;", "a", "()Lin/swiggy/android/tejas/feature/timeline/model/OverlayCtaType;", "setOverlayCta", "(Lin/swiggy/android/tejas/feature/timeline/model/OverlayCtaType;)V", "", "showPaidStamp", "Z", "e", "()Z", "setShowPaidStamp", "(Z)V", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final /* data */ class PaymentInfo implements Parcelable {

    @NotNull
    public static final Parcelable.Creator<PaymentInfo> CREATOR = new a();

    @SerializedName(EditReceiverDetailsProcessor.KEY_ADDRESS_ID)
    private String addressId;

    @SerializedName("overlay_cta")
    private OverlayCtaType overlayCta;

    @SerializedName("payment_amount")
    private Double paymentAmount;

    @SerializedName("payment_link")
    private String paymentLink;

    @SerializedName("payment_view")
    private PaymentViewData paymentView;

    @SerializedName("show_paid_stamp")
    private boolean showPaidStamp;

    public static final class a implements Parcelable.Creator {
        @Override // android.os.Parcelable.Creator
        public final Object createFromParcel(Parcel parcel) {
            parcel.getClass();
            return new PaymentInfo(parcel.readString(), parcel.readString(), parcel.readInt() == 0 ? null : Double.valueOf(parcel.readDouble()), parcel.readInt() == 0 ? null : PaymentViewData.CREATOR.createFromParcel(parcel), parcel.readInt() != 0 ? OverlayCtaType.CREATOR.createFromParcel(parcel) : null, parcel.readInt() != 0);
        }

        @Override // android.os.Parcelable.Creator
        public final Object[] newArray(int i2) {
            return new PaymentInfo[i2];
        }
    }

    public PaymentInfo(String str, String str2, Double d2, PaymentViewData paymentViewData, OverlayCtaType overlayCtaType, boolean z) {
        this.paymentLink = str;
        this.addressId = str2;
        this.paymentAmount = d2;
        this.paymentView = paymentViewData;
        this.overlayCta = overlayCtaType;
        this.showPaidStamp = z;
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final OverlayCtaType getOverlayCta() {
        return this.overlayCta;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final String getPaymentLink() {
        return this.paymentLink;
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public final PaymentViewData getPaymentView() {
        return this.paymentView;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    /* JADX INFO: renamed from: e, reason: from getter */
    public final boolean getShowPaidStamp() {
        return this.showPaidStamp;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof PaymentInfo)) {
            return false;
        }
        PaymentInfo paymentInfo = (PaymentInfo) obj;
        return Intrinsics.e(this.paymentLink, paymentInfo.paymentLink) && Intrinsics.e(this.addressId, paymentInfo.addressId) && Intrinsics.e(this.paymentAmount, paymentInfo.paymentAmount) && Intrinsics.e(this.paymentView, paymentInfo.paymentView) && Intrinsics.e(this.overlayCta, paymentInfo.overlayCta) && this.showPaidStamp == paymentInfo.showPaidStamp;
    }

    public final int hashCode() {
        String str = this.paymentLink;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.addressId;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        Double d2 = this.paymentAmount;
        int iHashCode3 = (iHashCode2 + (d2 == null ? 0 : d2.hashCode())) * 31;
        PaymentViewData paymentViewData = this.paymentView;
        int iHashCode4 = (iHashCode3 + (paymentViewData == null ? 0 : paymentViewData.hashCode())) * 31;
        OverlayCtaType overlayCtaType = this.overlayCta;
        return Boolean.hashCode(this.showPaidStamp) + ((iHashCode4 + (overlayCtaType != null ? overlayCtaType.hashCode() : 0)) * 31);
    }

    public final String toString() {
        String str = this.paymentLink;
        String str2 = this.addressId;
        Double d2 = this.paymentAmount;
        PaymentViewData paymentViewData = this.paymentView;
        OverlayCtaType overlayCtaType = this.overlayCta;
        boolean z = this.showPaidStamp;
        StringBuilder sbW = w.w("PaymentInfo(paymentLink=", str, ", addressId=", str2, ", paymentAmount=");
        sbW.append(d2);
        sbW.append(", paymentView=");
        sbW.append(paymentViewData);
        sbW.append(", overlayCta=");
        sbW.append(overlayCtaType);
        sbW.append(", showPaidStamp=");
        sbW.append(z);
        sbW.append(")");
        return sbW.toString();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i2) {
        parcel.getClass();
        parcel.writeString(this.paymentLink);
        parcel.writeString(this.addressId);
        Double d2 = this.paymentAmount;
        if (d2 == null) {
            parcel.writeInt(0);
        } else {
            j4.q(parcel, 1, d2);
        }
        PaymentViewData paymentViewData = this.paymentView;
        if (paymentViewData == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            paymentViewData.writeToParcel(parcel, i2);
        }
        OverlayCtaType overlayCtaType = this.overlayCta;
        if (overlayCtaType == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            overlayCtaType.writeToParcel(parcel, i2);
        }
        parcel.writeInt(this.showPaidStamp ? 1 : 0);
    }

    public PaymentInfo() {
        this(null, null, null, null, null, false);
    }
}
