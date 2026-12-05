package in.swiggy.android.tejas.feature.timeline.model;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.gson.annotations.SerializedName;
import com.swiggy.gandalf.widgets.v2.h;
import in.swiggy.android.dagger.j4;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u008c\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0087\b\u0018\u00002\u00020\u0001R$\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\bR*\u0010\u000b\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\t8\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u000b\u0010\f\u001a\u0004\b\r\u0010\u000e\"\u0004\b\u000f\u0010\u0010R$\u0010\u0012\u001a\u0004\u0018\u00010\u00118\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015\"\u0004\b\u0016\u0010\u0017R$\u0010\u0019\u001a\u0004\u0018\u00010\u00188\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u001b\u0010\u001c\"\u0004\b\u001d\u0010\u001eR*\u0010 \u001a\n\u0012\u0004\u0012\u00020\u001f\u0018\u00010\t8\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b \u0010\f\u001a\u0004\b!\u0010\u000e\"\u0004\b\"\u0010\u0010R$\u0010$\u001a\u0004\u0018\u00010#8\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b$\u0010%\u001a\u0004\b&\u0010'\"\u0004\b(\u0010)R$\u0010+\u001a\u0004\u0018\u00010*8\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b+\u0010,\u001a\u0004\b-\u0010.\"\u0004\b/\u00100R$\u00102\u001a\u0004\u0018\u0001018\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b2\u00103\u001a\u0004\b4\u00105\"\u0004\b6\u00107R$\u00109\u001a\u0004\u0018\u0001088\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b9\u0010:\u001a\u0004\b;\u0010<\"\u0004\b=\u0010>R$\u0010@\u001a\u0004\u0018\u00010?8\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b@\u0010A\u001a\u0004\bB\u0010C\"\u0004\bD\u0010ER$\u0010G\u001a\u0004\u0018\u00010F8\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\bG\u0010H\u001a\u0004\bI\u0010J\"\u0004\bK\u0010LR$\u0010N\u001a\u0004\u0018\u00010M8\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\bN\u0010O\u001a\u0004\bP\u0010Q\"\u0004\bR\u0010SR$\u0010U\u001a\u0004\u0018\u00010T8\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\bU\u0010V\u001a\u0004\bW\u0010X\"\u0004\bY\u0010ZR*\u0010\\\u001a\n\u0012\u0004\u0012\u00020[\u0018\u00010\t8\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\\\u0010\f\u001a\u0004\b]\u0010\u000e\"\u0004\b^\u0010\u0010R\u001c\u0010`\u001a\u0004\u0018\u00010_8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b`\u0010a\u001a\u0004\bb\u0010cR\u001c\u0010e\u001a\u0004\u0018\u00010d8\u0006X\u0087\u0004¢\u0006\f\n\u0004\be\u0010f\u001a\u0004\bg\u0010h¨\u0006i"}, d2 = {"Lin/swiggy/android/tejas/feature/timeline/model/MetaInfo;", "Landroid/os/Parcelable;", "Lin/swiggy/android/tejas/feature/timeline/model/InstructionData;", "instructionData", "Lin/swiggy/android/tejas/feature/timeline/model/InstructionData;", "j", "()Lin/swiggy/android/tejas/feature/timeline/model/InstructionData;", "setInstructionData", "(Lin/swiggy/android/tejas/feature/timeline/model/InstructionData;)V", "", "Lin/swiggy/android/tejas/feature/timeline/model/Destination;", "destinationInfo", "Ljava/util/List;", "h", "()Ljava/util/List;", "setDestinationInfo", "(Ljava/util/List;)V", "Lin/swiggy/android/tejas/feature/timeline/model/StoreData;", "storeData", "Lin/swiggy/android/tejas/feature/timeline/model/StoreData;", "o", "()Lin/swiggy/android/tejas/feature/timeline/model/StoreData;", "setStoreData", "(Lin/swiggy/android/tejas/feature/timeline/model/StoreData;)V", "Lin/swiggy/android/tejas/feature/timeline/model/CartInfo;", "cartInfo", "Lin/swiggy/android/tejas/feature/timeline/model/CartInfo;", "f", "()Lin/swiggy/android/tejas/feature/timeline/model/CartInfo;", "setCartInfo", "(Lin/swiggy/android/tejas/feature/timeline/model/CartInfo;)V", "Lin/swiggy/android/tejas/feature/timeline/model/PaymentDetailUnit;", "chargeDetails", "g", "setChargeDetails", "Lin/swiggy/android/tejas/feature/timeline/model/PaymentInfo;", "paymentInfo", "Lin/swiggy/android/tejas/feature/timeline/model/PaymentInfo;", "n", "()Lin/swiggy/android/tejas/feature/timeline/model/PaymentInfo;", "setPaymentInfo", "(Lin/swiggy/android/tejas/feature/timeline/model/PaymentInfo;)V", "Lin/swiggy/android/tejas/feature/timeline/model/ItemInfo;", "itemInfo", "Lin/swiggy/android/tejas/feature/timeline/model/ItemInfo;", "l", "()Lin/swiggy/android/tejas/feature/timeline/model/ItemInfo;", "setItemInfo", "(Lin/swiggy/android/tejas/feature/timeline/model/ItemInfo;)V", "Lin/swiggy/android/tejas/feature/timeline/model/ImageInfo;", "imageInfo", "Lin/swiggy/android/tejas/feature/timeline/model/ImageInfo;", "i", "()Lin/swiggy/android/tejas/feature/timeline/model/ImageInfo;", "setImageInfo", "(Lin/swiggy/android/tejas/feature/timeline/model/ImageInfo;)V", "Lin/swiggy/android/tejas/feature/timeline/model/CarouselInfo;", "carouselInfo", "Lin/swiggy/android/tejas/feature/timeline/model/CarouselInfo;", "e", "()Lin/swiggy/android/tejas/feature/timeline/model/CarouselInfo;", "setCarouselInfo", "(Lin/swiggy/android/tejas/feature/timeline/model/CarouselInfo;)V", "Lin/swiggy/android/tejas/feature/timeline/model/TextGifInfo;", "textGifInfo", "Lin/swiggy/android/tejas/feature/timeline/model/TextGifInfo;", "s", "()Lin/swiggy/android/tejas/feature/timeline/model/TextGifInfo;", "setTextGifInfo", "(Lin/swiggy/android/tejas/feature/timeline/model/TextGifInfo;)V", "Lin/swiggy/android/tejas/feature/timeline/model/TextDetailInfo;", "textDetailInfo", "Lin/swiggy/android/tejas/feature/timeline/model/TextDetailInfo;", "p", "()Lin/swiggy/android/tejas/feature/timeline/model/TextDetailInfo;", "setTextDetailInfo", "(Lin/swiggy/android/tejas/feature/timeline/model/TextDetailInfo;)V", "Lin/swiggy/android/tejas/feature/timeline/model/TextLabelInfo;", "textLabelInfo", "Lin/swiggy/android/tejas/feature/timeline/model/TextLabelInfo;", "t", "()Lin/swiggy/android/tejas/feature/timeline/model/TextLabelInfo;", "setTextLabelInfo", "(Lin/swiggy/android/tejas/feature/timeline/model/TextLabelInfo;)V", "Lin/swiggy/android/tejas/feature/timeline/model/AdditionalDetail;", "additionalDetails", "Lin/swiggy/android/tejas/feature/timeline/model/AdditionalDetail;", "c", "()Lin/swiggy/android/tejas/feature/timeline/model/AdditionalDetail;", "setAdditionalDetails", "(Lin/swiggy/android/tejas/feature/timeline/model/AdditionalDetail;)V", "Lin/swiggy/android/tejas/feature/timeline/model/DashAction;", "actionList", "b", "setActionList", "Lin/swiggy/android/tejas/feature/timeline/model/OtpInfo;", "otpInfo", "Lin/swiggy/android/tejas/feature/timeline/model/OtpInfo;", "m", "()Lin/swiggy/android/tejas/feature/timeline/model/OtpInfo;", "Lin/swiggy/android/tejas/feature/timeline/model/PopupInfo;", "popupInfo", "Lin/swiggy/android/tejas/feature/timeline/model/PopupInfo;", "getPopupInfo", "()Lin/swiggy/android/tejas/feature/timeline/model/PopupInfo;", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final /* data */ class MetaInfo implements Parcelable {

    @NotNull
    public static final Parcelable.Creator<MetaInfo> CREATOR = new a();

    @SerializedName("actions")
    private List<DashAction> actionList;

    @SerializedName("additional_details")
    private AdditionalDetail additionalDetails;

    @SerializedName("carousel_info")
    private CarouselInfo carouselInfo;

    @SerializedName("cart_info")
    private CartInfo cartInfo;

    @SerializedName("bill_info")
    private List<PaymentDetailUnit> chargeDetails;

    @SerializedName("destination_info")
    private List<Destination> destinationInfo;

    @SerializedName("image_info")
    private ImageInfo imageInfo;

    @SerializedName("instructions")
    private InstructionData instructionData;

    @SerializedName("item_info")
    private ItemInfo itemInfo;

    @SerializedName("otp_info")
    private final OtpInfo otpInfo;

    @SerializedName("payment_info")
    private PaymentInfo paymentInfo;

    @SerializedName("popup_info")
    private final PopupInfo popupInfo;

    @SerializedName("store_info")
    private StoreData storeData;

    @SerializedName("item_detail_view")
    private TextDetailInfo textDetailInfo;

    @SerializedName("text_gif")
    private TextGifInfo textGifInfo;

    @SerializedName("text_label")
    private TextLabelInfo textLabelInfo;

    public static final class a implements Parcelable.Creator {
        @Override // android.os.Parcelable.Creator
        public final Object createFromParcel(Parcel parcel) {
            ArrayList arrayList;
            ArrayList arrayList2;
            ArrayList arrayList3;
            StoreData storeData;
            parcel.getClass();
            InstructionData instructionDataCreateFromParcel = parcel.readInt() == 0 ? null : InstructionData.CREATOR.createFromParcel(parcel);
            if (parcel.readInt() == 0) {
                arrayList = null;
            } else {
                int i2 = parcel.readInt();
                arrayList = new ArrayList(i2);
                int iA = 0;
                while (iA != i2) {
                    iA = h.a(Destination.CREATOR, parcel, arrayList, iA, 1);
                }
            }
            StoreData storeDataCreateFromParcel = parcel.readInt() == 0 ? null : StoreData.CREATOR.createFromParcel(parcel);
            CartInfo cartInfoCreateFromParcel = parcel.readInt() == 0 ? null : CartInfo.CREATOR.createFromParcel(parcel);
            if (parcel.readInt() == 0) {
                arrayList2 = null;
            } else {
                int i3 = parcel.readInt();
                ArrayList arrayList4 = new ArrayList(i3);
                int iA2 = 0;
                while (iA2 != i3) {
                    iA2 = h.a(PaymentDetailUnit.CREATOR, parcel, arrayList4, iA2, 1);
                }
                arrayList2 = arrayList4;
            }
            PaymentInfo paymentInfoCreateFromParcel = parcel.readInt() == 0 ? null : PaymentInfo.CREATOR.createFromParcel(parcel);
            ItemInfo itemInfoCreateFromParcel = parcel.readInt() == 0 ? null : ItemInfo.CREATOR.createFromParcel(parcel);
            ImageInfo imageInfoCreateFromParcel = parcel.readInt() == 0 ? null : ImageInfo.CREATOR.createFromParcel(parcel);
            CarouselInfo carouselInfoCreateFromParcel = parcel.readInt() == 0 ? null : CarouselInfo.CREATOR.createFromParcel(parcel);
            TextGifInfo textGifInfoCreateFromParcel = parcel.readInt() == 0 ? null : TextGifInfo.CREATOR.createFromParcel(parcel);
            TextDetailInfo textDetailInfoCreateFromParcel = parcel.readInt() == 0 ? null : TextDetailInfo.CREATOR.createFromParcel(parcel);
            TextLabelInfo textLabelInfoCreateFromParcel = parcel.readInt() == 0 ? null : TextLabelInfo.CREATOR.createFromParcel(parcel);
            AdditionalDetail additionalDetailCreateFromParcel = parcel.readInt() == 0 ? null : AdditionalDetail.CREATOR.createFromParcel(parcel);
            if (parcel.readInt() != 0) {
                int i4 = parcel.readInt();
                arrayList3 = new ArrayList(i4);
                int iA3 = 0;
                while (true) {
                    storeData = storeDataCreateFromParcel;
                    if (iA3 == i4) {
                        break;
                    }
                    iA3 = h.a(DashAction.CREATOR, parcel, arrayList3, iA3, 1);
                    storeDataCreateFromParcel = storeData;
                    i4 = i4;
                }
            } else {
                arrayList3 = null;
                storeData = storeDataCreateFromParcel;
            }
            return new MetaInfo(instructionDataCreateFromParcel, arrayList, storeData, cartInfoCreateFromParcel, arrayList2, paymentInfoCreateFromParcel, itemInfoCreateFromParcel, imageInfoCreateFromParcel, carouselInfoCreateFromParcel, textGifInfoCreateFromParcel, textDetailInfoCreateFromParcel, textLabelInfoCreateFromParcel, additionalDetailCreateFromParcel, arrayList3, parcel.readInt() == 0 ? null : OtpInfo.CREATOR.createFromParcel(parcel), parcel.readInt() == 0 ? null : PopupInfo.CREATOR.createFromParcel(parcel));
        }

        @Override // android.os.Parcelable.Creator
        public final Object[] newArray(int i2) {
            return new MetaInfo[i2];
        }
    }

    public MetaInfo(InstructionData instructionData, List list, StoreData storeData, CartInfo cartInfo, List list2, PaymentInfo paymentInfo, ItemInfo itemInfo, ImageInfo imageInfo, CarouselInfo carouselInfo, TextGifInfo textGifInfo, TextDetailInfo textDetailInfo, TextLabelInfo textLabelInfo, AdditionalDetail additionalDetail, List list3, OtpInfo otpInfo, PopupInfo popupInfo) {
        this.instructionData = instructionData;
        this.destinationInfo = list;
        this.storeData = storeData;
        this.cartInfo = cartInfo;
        this.chargeDetails = list2;
        this.paymentInfo = paymentInfo;
        this.itemInfo = itemInfo;
        this.imageInfo = imageInfo;
        this.carouselInfo = carouselInfo;
        this.textGifInfo = textGifInfo;
        this.textDetailInfo = textDetailInfo;
        this.textLabelInfo = textLabelInfo;
        this.additionalDetails = additionalDetail;
        this.actionList = list3;
        this.otpInfo = otpInfo;
        this.popupInfo = popupInfo;
    }

    public static MetaInfo a(MetaInfo metaInfo, List list) {
        return new MetaInfo(metaInfo.instructionData, metaInfo.destinationInfo, metaInfo.storeData, metaInfo.cartInfo, metaInfo.chargeDetails, metaInfo.paymentInfo, metaInfo.itemInfo, metaInfo.imageInfo, metaInfo.carouselInfo, metaInfo.textGifInfo, metaInfo.textDetailInfo, metaInfo.textLabelInfo, metaInfo.additionalDetails, list, metaInfo.otpInfo, metaInfo.popupInfo);
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final List getActionList() {
        return this.actionList;
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public final AdditionalDetail getAdditionalDetails() {
        return this.additionalDetails;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    /* JADX INFO: renamed from: e, reason: from getter */
    public final CarouselInfo getCarouselInfo() {
        return this.carouselInfo;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof MetaInfo)) {
            return false;
        }
        MetaInfo metaInfo = (MetaInfo) obj;
        return Intrinsics.e(this.instructionData, metaInfo.instructionData) && Intrinsics.e(this.destinationInfo, metaInfo.destinationInfo) && Intrinsics.e(this.storeData, metaInfo.storeData) && Intrinsics.e(this.cartInfo, metaInfo.cartInfo) && Intrinsics.e(this.chargeDetails, metaInfo.chargeDetails) && Intrinsics.e(this.paymentInfo, metaInfo.paymentInfo) && Intrinsics.e(this.itemInfo, metaInfo.itemInfo) && Intrinsics.e(this.imageInfo, metaInfo.imageInfo) && Intrinsics.e(this.carouselInfo, metaInfo.carouselInfo) && Intrinsics.e(this.textGifInfo, metaInfo.textGifInfo) && Intrinsics.e(this.textDetailInfo, metaInfo.textDetailInfo) && Intrinsics.e(this.textLabelInfo, metaInfo.textLabelInfo) && Intrinsics.e(this.additionalDetails, metaInfo.additionalDetails) && Intrinsics.e(this.actionList, metaInfo.actionList) && Intrinsics.e(this.otpInfo, metaInfo.otpInfo) && Intrinsics.e(this.popupInfo, metaInfo.popupInfo);
    }

    /* JADX INFO: renamed from: f, reason: from getter */
    public final CartInfo getCartInfo() {
        return this.cartInfo;
    }

    /* JADX INFO: renamed from: g, reason: from getter */
    public final List getChargeDetails() {
        return this.chargeDetails;
    }

    /* JADX INFO: renamed from: h, reason: from getter */
    public final List getDestinationInfo() {
        return this.destinationInfo;
    }

    public final int hashCode() {
        InstructionData instructionData = this.instructionData;
        int iHashCode = (instructionData == null ? 0 : instructionData.hashCode()) * 31;
        List<Destination> list = this.destinationInfo;
        int iHashCode2 = (iHashCode + (list == null ? 0 : list.hashCode())) * 31;
        StoreData storeData = this.storeData;
        int iHashCode3 = (iHashCode2 + (storeData == null ? 0 : storeData.hashCode())) * 31;
        CartInfo cartInfo = this.cartInfo;
        int iHashCode4 = (iHashCode3 + (cartInfo == null ? 0 : cartInfo.hashCode())) * 31;
        List<PaymentDetailUnit> list2 = this.chargeDetails;
        int iHashCode5 = (iHashCode4 + (list2 == null ? 0 : list2.hashCode())) * 31;
        PaymentInfo paymentInfo = this.paymentInfo;
        int iHashCode6 = (iHashCode5 + (paymentInfo == null ? 0 : paymentInfo.hashCode())) * 31;
        ItemInfo itemInfo = this.itemInfo;
        int iHashCode7 = (iHashCode6 + (itemInfo == null ? 0 : itemInfo.hashCode())) * 31;
        ImageInfo imageInfo = this.imageInfo;
        int iHashCode8 = (iHashCode7 + (imageInfo == null ? 0 : imageInfo.hashCode())) * 31;
        CarouselInfo carouselInfo = this.carouselInfo;
        int iHashCode9 = (iHashCode8 + (carouselInfo == null ? 0 : carouselInfo.hashCode())) * 31;
        TextGifInfo textGifInfo = this.textGifInfo;
        int iHashCode10 = (iHashCode9 + (textGifInfo == null ? 0 : textGifInfo.hashCode())) * 31;
        TextDetailInfo textDetailInfo = this.textDetailInfo;
        int iHashCode11 = (iHashCode10 + (textDetailInfo == null ? 0 : textDetailInfo.hashCode())) * 31;
        TextLabelInfo textLabelInfo = this.textLabelInfo;
        int iHashCode12 = (iHashCode11 + (textLabelInfo == null ? 0 : textLabelInfo.hashCode())) * 31;
        AdditionalDetail additionalDetail = this.additionalDetails;
        int iHashCode13 = (iHashCode12 + (additionalDetail == null ? 0 : additionalDetail.hashCode())) * 31;
        List<DashAction> list3 = this.actionList;
        int iHashCode14 = (iHashCode13 + (list3 == null ? 0 : list3.hashCode())) * 31;
        OtpInfo otpInfo = this.otpInfo;
        int iHashCode15 = (iHashCode14 + (otpInfo == null ? 0 : otpInfo.hashCode())) * 31;
        PopupInfo popupInfo = this.popupInfo;
        return iHashCode15 + (popupInfo != null ? popupInfo.hashCode() : 0);
    }

    /* JADX INFO: renamed from: i, reason: from getter */
    public final ImageInfo getImageInfo() {
        return this.imageInfo;
    }

    /* JADX INFO: renamed from: j, reason: from getter */
    public final InstructionData getInstructionData() {
        return this.instructionData;
    }

    /* JADX INFO: renamed from: l, reason: from getter */
    public final ItemInfo getItemInfo() {
        return this.itemInfo;
    }

    /* JADX INFO: renamed from: m, reason: from getter */
    public final OtpInfo getOtpInfo() {
        return this.otpInfo;
    }

    /* JADX INFO: renamed from: n, reason: from getter */
    public final PaymentInfo getPaymentInfo() {
        return this.paymentInfo;
    }

    /* JADX INFO: renamed from: o, reason: from getter */
    public final StoreData getStoreData() {
        return this.storeData;
    }

    /* JADX INFO: renamed from: p, reason: from getter */
    public final TextDetailInfo getTextDetailInfo() {
        return this.textDetailInfo;
    }

    /* JADX INFO: renamed from: s, reason: from getter */
    public final TextGifInfo getTextGifInfo() {
        return this.textGifInfo;
    }

    /* JADX INFO: renamed from: t, reason: from getter */
    public final TextLabelInfo getTextLabelInfo() {
        return this.textLabelInfo;
    }

    public final String toString() {
        return "MetaInfo(instructionData=" + this.instructionData + ", destinationInfo=" + this.destinationInfo + ", storeData=" + this.storeData + ", cartInfo=" + this.cartInfo + ", chargeDetails=" + this.chargeDetails + ", paymentInfo=" + this.paymentInfo + ", itemInfo=" + this.itemInfo + ", imageInfo=" + this.imageInfo + ", carouselInfo=" + this.carouselInfo + ", textGifInfo=" + this.textGifInfo + ", textDetailInfo=" + this.textDetailInfo + ", textLabelInfo=" + this.textLabelInfo + ", additionalDetails=" + this.additionalDetails + ", actionList=" + this.actionList + ", otpInfo=" + this.otpInfo + ", popupInfo=" + this.popupInfo + ")";
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i2) {
        parcel.getClass();
        InstructionData instructionData = this.instructionData;
        if (instructionData == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            instructionData.writeToParcel(parcel, i2);
        }
        List<Destination> list = this.destinationInfo;
        if (list == null) {
            parcel.writeInt(0);
        } else {
            Iterator itN = j4.n(parcel, 1, list);
            while (itN.hasNext()) {
                ((Destination) itN.next()).writeToParcel(parcel, i2);
            }
        }
        StoreData storeData = this.storeData;
        if (storeData == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            storeData.writeToParcel(parcel, i2);
        }
        CartInfo cartInfo = this.cartInfo;
        if (cartInfo == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            cartInfo.writeToParcel(parcel, i2);
        }
        List<PaymentDetailUnit> list2 = this.chargeDetails;
        if (list2 == null) {
            parcel.writeInt(0);
        } else {
            Iterator itN2 = j4.n(parcel, 1, list2);
            while (itN2.hasNext()) {
                ((PaymentDetailUnit) itN2.next()).writeToParcel(parcel, i2);
            }
        }
        PaymentInfo paymentInfo = this.paymentInfo;
        if (paymentInfo == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            paymentInfo.writeToParcel(parcel, i2);
        }
        ItemInfo itemInfo = this.itemInfo;
        if (itemInfo == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            itemInfo.writeToParcel(parcel, i2);
        }
        ImageInfo imageInfo = this.imageInfo;
        if (imageInfo == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            imageInfo.writeToParcel(parcel, i2);
        }
        CarouselInfo carouselInfo = this.carouselInfo;
        if (carouselInfo == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            carouselInfo.writeToParcel(parcel, i2);
        }
        TextGifInfo textGifInfo = this.textGifInfo;
        if (textGifInfo == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            textGifInfo.writeToParcel(parcel, i2);
        }
        TextDetailInfo textDetailInfo = this.textDetailInfo;
        if (textDetailInfo == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            textDetailInfo.writeToParcel(parcel, i2);
        }
        TextLabelInfo textLabelInfo = this.textLabelInfo;
        if (textLabelInfo == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            textLabelInfo.writeToParcel(parcel, i2);
        }
        AdditionalDetail additionalDetail = this.additionalDetails;
        if (additionalDetail == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            additionalDetail.writeToParcel(parcel, i2);
        }
        List<DashAction> list3 = this.actionList;
        if (list3 == null) {
            parcel.writeInt(0);
        } else {
            Iterator itN3 = j4.n(parcel, 1, list3);
            while (itN3.hasNext()) {
                ((DashAction) itN3.next()).writeToParcel(parcel, i2);
            }
        }
        OtpInfo otpInfo = this.otpInfo;
        if (otpInfo == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            otpInfo.writeToParcel(parcel, i2);
        }
        PopupInfo popupInfo = this.popupInfo;
        if (popupInfo == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            popupInfo.writeToParcel(parcel, i2);
        }
    }

    public MetaInfo() {
        this(null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null);
    }
}
