package in.swiggy.android.tejas.feature.timeline.model;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.firebase.analytics.FirebaseAnalytics;
import com.google.gson.annotations.SerializedName;
import com.swiggy.gandalf.widgets.v2.h;
import defpackage.w;
import in.swiggy.android.dagger.j4;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\t\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\r\b\u0087\b\u0018\u00002\u00020\u0001R$\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\bR$\u0010\t\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\t\u0010\u0004\u001a\u0004\b\n\u0010\u0006\"\u0004\b\u000b\u0010\bR*\u0010\u000e\u001a\n\u0012\u0004\u0012\u00020\r\u0018\u00010\f8\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u000e\u0010\u000f\u001a\u0004\b\u0010\u0010\u0011\"\u0004\b\u0012\u0010\u0013R$\u0010\u0015\u001a\u0004\u0018\u00010\u00148\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018\"\u0004\b\u0019\u0010\u001aR$\u0010\u001b\u001a\u0004\u0018\u00010\u00148\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u001b\u0010\u0016\u001a\u0004\b\u001c\u0010\u0018\"\u0004\b\u001d\u0010\u001aR$\u0010\u001e\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u001e\u0010\u0004\u001a\u0004\b\u001f\u0010\u0006\"\u0004\b \u0010\b¨\u0006!"}, d2 = {"Lin/swiggy/android/tejas/feature/timeline/model/ItemInfo;", "Landroid/os/Parcelable;", "", "headerTitle", "Ljava/lang/String;", "c", "()Ljava/lang/String;", "setHeaderTitle", "(Ljava/lang/String;)V", "headerBgColor", "b", "setHeaderBgColor", "", "Lin/swiggy/android/tejas/feature/timeline/model/DashItem;", "itemList", "Ljava/util/List;", "e", "()Ljava/util/List;", "setItemList", "(Ljava/util/List;)V", "Lin/swiggy/android/tejas/feature/timeline/model/PaymentDetailUnit;", "topLineItem", "Lin/swiggy/android/tejas/feature/timeline/model/PaymentDetailUnit;", "g", "()Lin/swiggy/android/tejas/feature/timeline/model/PaymentDetailUnit;", "setTopLineItem", "(Lin/swiggy/android/tejas/feature/timeline/model/PaymentDetailUnit;)V", "bottomLineItem", "a", "setBottomLineItem", "refundText", "f", "setRefundText", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final /* data */ class ItemInfo implements Parcelable {

    @NotNull
    public static final Parcelable.Creator<ItemInfo> CREATOR = new a();

    @SerializedName("bottom_line_item")
    private PaymentDetailUnit bottomLineItem;

    @SerializedName("headerBgColor")
    private String headerBgColor;

    @SerializedName("headerTitle")
    private String headerTitle;

    @SerializedName(FirebaseAnalytics.Param.ITEMS)
    private List<DashItem> itemList;

    @SerializedName("refundText")
    private String refundText;

    @SerializedName("top_line_item")
    private PaymentDetailUnit topLineItem;

    public static final class a implements Parcelable.Creator {
        @Override // android.os.Parcelable.Creator
        public final Object createFromParcel(Parcel parcel) {
            ArrayList arrayList;
            parcel.getClass();
            String string = parcel.readString();
            String string2 = parcel.readString();
            if (parcel.readInt() == 0) {
                arrayList = null;
            } else {
                int i2 = parcel.readInt();
                arrayList = new ArrayList(i2);
                int iA = 0;
                while (iA != i2) {
                    iA = h.a(DashItem.CREATOR, parcel, arrayList, iA, 1);
                }
            }
            return new ItemInfo(string, string2, arrayList, parcel.readInt() == 0 ? null : PaymentDetailUnit.CREATOR.createFromParcel(parcel), parcel.readInt() != 0 ? PaymentDetailUnit.CREATOR.createFromParcel(parcel) : null, parcel.readString());
        }

        @Override // android.os.Parcelable.Creator
        public final Object[] newArray(int i2) {
            return new ItemInfo[i2];
        }
    }

    public ItemInfo(String str, String str2, ArrayList arrayList, PaymentDetailUnit paymentDetailUnit, PaymentDetailUnit paymentDetailUnit2, String str3) {
        this.headerTitle = str;
        this.headerBgColor = str2;
        this.itemList = arrayList;
        this.topLineItem = paymentDetailUnit;
        this.bottomLineItem = paymentDetailUnit2;
        this.refundText = str3;
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final PaymentDetailUnit getBottomLineItem() {
        return this.bottomLineItem;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final String getHeaderBgColor() {
        return this.headerBgColor;
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public final String getHeaderTitle() {
        return this.headerTitle;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    /* JADX INFO: renamed from: e, reason: from getter */
    public final List getItemList() {
        return this.itemList;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ItemInfo)) {
            return false;
        }
        ItemInfo itemInfo = (ItemInfo) obj;
        return Intrinsics.e(this.headerTitle, itemInfo.headerTitle) && Intrinsics.e(this.headerBgColor, itemInfo.headerBgColor) && Intrinsics.e(this.itemList, itemInfo.itemList) && Intrinsics.e(this.topLineItem, itemInfo.topLineItem) && Intrinsics.e(this.bottomLineItem, itemInfo.bottomLineItem) && Intrinsics.e(this.refundText, itemInfo.refundText);
    }

    /* JADX INFO: renamed from: f, reason: from getter */
    public final String getRefundText() {
        return this.refundText;
    }

    /* JADX INFO: renamed from: g, reason: from getter */
    public final PaymentDetailUnit getTopLineItem() {
        return this.topLineItem;
    }

    public final int hashCode() {
        String str = this.headerTitle;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.headerBgColor;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        List<DashItem> list = this.itemList;
        int iHashCode3 = (iHashCode2 + (list == null ? 0 : list.hashCode())) * 31;
        PaymentDetailUnit paymentDetailUnit = this.topLineItem;
        int iHashCode4 = (iHashCode3 + (paymentDetailUnit == null ? 0 : paymentDetailUnit.hashCode())) * 31;
        PaymentDetailUnit paymentDetailUnit2 = this.bottomLineItem;
        int iHashCode5 = (iHashCode4 + (paymentDetailUnit2 == null ? 0 : paymentDetailUnit2.hashCode())) * 31;
        String str3 = this.refundText;
        return iHashCode5 + (str3 != null ? str3.hashCode() : 0);
    }

    public final String toString() {
        String str = this.headerTitle;
        String str2 = this.headerBgColor;
        List<DashItem> list = this.itemList;
        PaymentDetailUnit paymentDetailUnit = this.topLineItem;
        PaymentDetailUnit paymentDetailUnit2 = this.bottomLineItem;
        String str3 = this.refundText;
        StringBuilder sbW = w.w("ItemInfo(headerTitle=", str, ", headerBgColor=", str2, ", itemList=");
        sbW.append(list);
        sbW.append(", topLineItem=");
        sbW.append(paymentDetailUnit);
        sbW.append(", bottomLineItem=");
        sbW.append(paymentDetailUnit2);
        sbW.append(", refundText=");
        sbW.append(str3);
        sbW.append(")");
        return sbW.toString();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i2) {
        parcel.getClass();
        parcel.writeString(this.headerTitle);
        parcel.writeString(this.headerBgColor);
        List<DashItem> list = this.itemList;
        if (list == null) {
            parcel.writeInt(0);
        } else {
            Iterator itN = j4.n(parcel, 1, list);
            while (itN.hasNext()) {
                ((DashItem) itN.next()).writeToParcel(parcel, i2);
            }
        }
        PaymentDetailUnit paymentDetailUnit = this.topLineItem;
        if (paymentDetailUnit == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            paymentDetailUnit.writeToParcel(parcel, i2);
        }
        PaymentDetailUnit paymentDetailUnit2 = this.bottomLineItem;
        if (paymentDetailUnit2 == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            paymentDetailUnit2.writeToParcel(parcel, i2);
        }
        parcel.writeString(this.refundText);
    }

    public ItemInfo() {
        this(null, null, null, null, null, null);
    }
}
