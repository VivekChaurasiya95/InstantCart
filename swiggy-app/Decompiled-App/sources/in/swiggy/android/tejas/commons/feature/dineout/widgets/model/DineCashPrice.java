package in.swiggy.android.tejas.commons.feature.dineout.widgets.model;

import android.os.Parcel;
import android.os.Parcelable;
import in.swiggy.android.compose.screen.host.o6;
import in.swiggy.android.tejas.commons.model.TextInfoV2;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0012\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B/\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\u0013\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\fJ\u0010\u0010\u0014\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\fJ\u000b\u0010\u0015\u001a\u0004\u0018\u00010\u0006HÆ\u0003J\u000b\u0010\u0016\u001a\u0004\u0018\u00010\bHÆ\u0003J>\u0010\u0017\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\bHÆ\u0001¢\u0006\u0002\u0010\u0018J\u0006\u0010\u0019\u001a\u00020\u0003J\u0013\u0010\u001a\u001a\u00020\u001b2\b\u0010\u001c\u001a\u0004\u0018\u00010\u001dHÖ\u0003J\t\u0010\u001e\u001a\u00020\u0003HÖ\u0001J\t\u0010\u001f\u001a\u00020\bHÖ\u0001J\u0016\u0010 \u001a\u00020!2\u0006\u0010\"\u001a\u00020#2\u0006\u0010$\u001a\u00020\u0003R\u0015\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\n\n\u0002\u0010\r\u001a\u0004\b\u000b\u0010\fR\u0015\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\n\n\u0002\u0010\r\u001a\u0004\b\u000e\u0010\fR\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0013\u0010\u0007\u001a\u0004\u0018\u00010\b¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012¨\u0006%"}, d2 = {"Lin/swiggy/android/tejas/commons/feature/dineout/widgets/model/DineCashPrice;", "Landroid/os/Parcelable;", "mrp", "", "offerPrice", "textInfo", "Lin/swiggy/android/tejas/commons/model/TextInfoV2;", "icon", "", "<init>", "(Ljava/lang/Integer;Ljava/lang/Integer;Lin/swiggy/android/tejas/commons/model/TextInfoV2;Ljava/lang/String;)V", "getMrp", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "getOfferPrice", "getTextInfo", "()Lin/swiggy/android/tejas/commons/model/TextInfoV2;", "getIcon", "()Ljava/lang/String;", "component1", "component2", "component3", "component4", "copy", "(Ljava/lang/Integer;Ljava/lang/Integer;Lin/swiggy/android/tejas/commons/model/TextInfoV2;Ljava/lang/String;)Lin/swiggy/android/tejas/commons/feature/dineout/widgets/model/DineCashPrice;", "describeContents", "equals", "", "other", "", "hashCode", "toString", "writeToParcel", "", "dest", "Landroid/os/Parcel;", "flags", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final /* data */ class DineCashPrice implements Parcelable {

    @NotNull
    public static final Parcelable.Creator<DineCashPrice> CREATOR = new Creator();
    private final String icon;
    private final Integer mrp;
    private final Integer offerPrice;
    private final TextInfoV2 textInfo;

    @Metadata(k = 3, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final class Creator implements Parcelable.Creator<DineCashPrice> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final DineCashPrice createFromParcel(Parcel parcel) {
            parcel.getClass();
            return new DineCashPrice(parcel.readInt() == 0 ? null : Integer.valueOf(parcel.readInt()), parcel.readInt() != 0 ? Integer.valueOf(parcel.readInt()) : null, (TextInfoV2) parcel.readSerializable(), parcel.readString());
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final DineCashPrice[] newArray(int i2) {
            return new DineCashPrice[i2];
        }
    }

    public DineCashPrice(Integer num, Integer num2, TextInfoV2 textInfoV2, String str) {
        this.mrp = num;
        this.offerPrice = num2;
        this.textInfo = textInfoV2;
        this.icon = str;
    }

    public static /* synthetic */ DineCashPrice copy$default(DineCashPrice dineCashPrice, Integer num, Integer num2, TextInfoV2 textInfoV2, String str, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            num = dineCashPrice.mrp;
        }
        if ((i2 & 2) != 0) {
            num2 = dineCashPrice.offerPrice;
        }
        if ((i2 & 4) != 0) {
            textInfoV2 = dineCashPrice.textInfo;
        }
        if ((i2 & 8) != 0) {
            str = dineCashPrice.icon;
        }
        return dineCashPrice.copy(num, num2, textInfoV2, str);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final Integer getMrp() {
        return this.mrp;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final Integer getOfferPrice() {
        return this.offerPrice;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final TextInfoV2 getTextInfo() {
        return this.textInfo;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getIcon() {
        return this.icon;
    }

    @NotNull
    public final DineCashPrice copy(Integer mrp, Integer offerPrice, TextInfoV2 textInfo, String icon) {
        return new DineCashPrice(mrp, offerPrice, textInfo, icon);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof DineCashPrice)) {
            return false;
        }
        DineCashPrice dineCashPrice = (DineCashPrice) other;
        return Intrinsics.e(this.mrp, dineCashPrice.mrp) && Intrinsics.e(this.offerPrice, dineCashPrice.offerPrice) && Intrinsics.e(this.textInfo, dineCashPrice.textInfo) && Intrinsics.e(this.icon, dineCashPrice.icon);
    }

    public final String getIcon() {
        return this.icon;
    }

    public final Integer getMrp() {
        return this.mrp;
    }

    public final Integer getOfferPrice() {
        return this.offerPrice;
    }

    public final TextInfoV2 getTextInfo() {
        return this.textInfo;
    }

    public int hashCode() {
        Integer num = this.mrp;
        int iHashCode = (num == null ? 0 : num.hashCode()) * 31;
        Integer num2 = this.offerPrice;
        int iHashCode2 = (iHashCode + (num2 == null ? 0 : num2.hashCode())) * 31;
        TextInfoV2 textInfoV2 = this.textInfo;
        int iHashCode3 = (iHashCode2 + (textInfoV2 == null ? 0 : textInfoV2.hashCode())) * 31;
        String str = this.icon;
        return iHashCode3 + (str != null ? str.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "DineCashPrice(mrp=" + this.mrp + ", offerPrice=" + this.offerPrice + ", textInfo=" + this.textInfo + ", icon=" + this.icon + ")";
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(@NotNull Parcel dest, int flags) {
        dest.getClass();
        Integer num = this.mrp;
        if (num == null) {
            dest.writeInt(0);
        } else {
            o6.s(dest, 1, num);
        }
        Integer num2 = this.offerPrice;
        if (num2 == null) {
            dest.writeInt(0);
        } else {
            o6.s(dest, 1, num2);
        }
        dest.writeSerializable(this.textInfo);
        dest.writeString(this.icon);
    }
}
