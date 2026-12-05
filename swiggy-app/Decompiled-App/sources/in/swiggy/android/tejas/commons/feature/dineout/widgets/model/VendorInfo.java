package in.swiggy.android.tejas.commons.feature.dineout.widgets.model;

import android.os.Parcel;
import android.os.Parcelable;
import in.swiggy.android.tejas.commons.listing.cta.model.CTA;
import in.swiggy.android.tejas.commons.model.TextInfoV2;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0011\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u000e\b\u0087\b\u0018\u00002\u00020\u0001BC\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\t\u001a\u0004\u0018\u00010\b\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\f\u001a\u0004\u0018\u00010\u000b¢\u0006\u0004\b\r\u0010\u000eJ\r\u0010\u0010\u001a\u00020\u000f¢\u0006\u0004\b\u0010\u0010\u0011J\u001d\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0014\u001a\u00020\u000f¢\u0006\u0004\b\u0016\u0010\u0017J\u0012\u0010\u0018\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u0018\u0010\u0019J\u0012\u0010\u001a\u001a\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\b\u001a\u0010\u001bJ\u0012\u0010\u001c\u001a\u0004\u0018\u00010\u0006HÆ\u0003¢\u0006\u0004\b\u001c\u0010\u001dJ\u0012\u0010\u001e\u001a\u0004\u0018\u00010\bHÆ\u0003¢\u0006\u0004\b\u001e\u0010\u001fJ\u0012\u0010 \u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b \u0010\u0019J\u0012\u0010!\u001a\u0004\u0018\u00010\u000bHÆ\u0003¢\u0006\u0004\b!\u0010\"JX\u0010#\u001a\u00020\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\b2\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u000bHÆ\u0001¢\u0006\u0004\b#\u0010$J\u0010\u0010%\u001a\u00020\bHÖ\u0001¢\u0006\u0004\b%\u0010\u001fJ\u0010\u0010&\u001a\u00020\u000fHÖ\u0001¢\u0006\u0004\b&\u0010\u0011J\u001a\u0010*\u001a\u00020)2\b\u0010(\u001a\u0004\u0018\u00010'HÖ\u0003¢\u0006\u0004\b*\u0010+R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010,\u001a\u0004\b-\u0010\u0019R\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010.\u001a\u0004\b/\u0010\u001bR\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b\u0007\u00100\u001a\u0004\b1\u0010\u001dR\u0019\u0010\t\u001a\u0004\u0018\u00010\b8\u0006¢\u0006\f\n\u0004\b\t\u00102\u001a\u0004\b3\u0010\u001fR\u0019\u0010\n\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\n\u0010,\u001a\u0004\b4\u0010\u0019R\u0019\u0010\f\u001a\u0004\u0018\u00010\u000b8\u0006¢\u0006\f\n\u0004\b\f\u00105\u001a\u0004\b6\u0010\"¨\u00067"}, d2 = {"Lin/swiggy/android/tejas/commons/feature/dineout/widgets/model/VendorInfo;", "Landroid/os/Parcelable;", "Lin/swiggy/android/tejas/commons/model/TextInfoV2;", "vendorName", "Lin/swiggy/android/tejas/commons/feature/dineout/widgets/model/VendorType;", "vendorType", "Lin/swiggy/android/tejas/commons/feature/dineout/widgets/model/Rating;", "rating", "", "vendorLogo", "displayAddress", "Lin/swiggy/android/tejas/commons/listing/cta/model/CTA;", "cta", "<init>", "(Lin/swiggy/android/tejas/commons/model/TextInfoV2;Lin/swiggy/android/tejas/commons/feature/dineout/widgets/model/VendorType;Lin/swiggy/android/tejas/commons/feature/dineout/widgets/model/Rating;Ljava/lang/String;Lin/swiggy/android/tejas/commons/model/TextInfoV2;Lin/swiggy/android/tejas/commons/listing/cta/model/CTA;)V", "", "describeContents", "()I", "Landroid/os/Parcel;", "dest", "flags", "", "writeToParcel", "(Landroid/os/Parcel;I)V", "component1", "()Lin/swiggy/android/tejas/commons/model/TextInfoV2;", "component2", "()Lin/swiggy/android/tejas/commons/feature/dineout/widgets/model/VendorType;", "component3", "()Lin/swiggy/android/tejas/commons/feature/dineout/widgets/model/Rating;", "component4", "()Ljava/lang/String;", "component5", "component6", "()Lin/swiggy/android/tejas/commons/listing/cta/model/CTA;", "copy", "(Lin/swiggy/android/tejas/commons/model/TextInfoV2;Lin/swiggy/android/tejas/commons/feature/dineout/widgets/model/VendorType;Lin/swiggy/android/tejas/commons/feature/dineout/widgets/model/Rating;Ljava/lang/String;Lin/swiggy/android/tejas/commons/model/TextInfoV2;Lin/swiggy/android/tejas/commons/listing/cta/model/CTA;)Lin/swiggy/android/tejas/commons/feature/dineout/widgets/model/VendorInfo;", "toString", "hashCode", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "Lin/swiggy/android/tejas/commons/model/TextInfoV2;", "getVendorName", "Lin/swiggy/android/tejas/commons/feature/dineout/widgets/model/VendorType;", "getVendorType", "Lin/swiggy/android/tejas/commons/feature/dineout/widgets/model/Rating;", "getRating", "Ljava/lang/String;", "getVendorLogo", "getDisplayAddress", "Lin/swiggy/android/tejas/commons/listing/cta/model/CTA;", "getCta", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final /* data */ class VendorInfo implements Parcelable {

    @NotNull
    public static final Parcelable.Creator<VendorInfo> CREATOR = new Creator();
    private final CTA cta;
    private final TextInfoV2 displayAddress;
    private final Rating rating;
    private final String vendorLogo;
    private final TextInfoV2 vendorName;
    private final VendorType vendorType;

    @Metadata(k = 3, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final class Creator implements Parcelable.Creator<VendorInfo> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final VendorInfo createFromParcel(Parcel parcel) {
            parcel.getClass();
            return new VendorInfo((TextInfoV2) parcel.readSerializable(), parcel.readInt() == 0 ? null : VendorType.valueOf(parcel.readString()), parcel.readInt() == 0 ? null : Rating.CREATOR.createFromParcel(parcel), parcel.readString(), (TextInfoV2) parcel.readSerializable(), parcel.readInt() != 0 ? CTA.CREATOR.createFromParcel(parcel) : null);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final VendorInfo[] newArray(int i2) {
            return new VendorInfo[i2];
        }
    }

    public VendorInfo(TextInfoV2 textInfoV2, VendorType vendorType, Rating rating, String str, TextInfoV2 textInfoV3, CTA cta) {
        this.vendorName = textInfoV2;
        this.vendorType = vendorType;
        this.rating = rating;
        this.vendorLogo = str;
        this.displayAddress = textInfoV3;
        this.cta = cta;
    }

    public static /* synthetic */ VendorInfo copy$default(VendorInfo vendorInfo, TextInfoV2 textInfoV2, VendorType vendorType, Rating rating, String str, TextInfoV2 textInfoV3, CTA cta, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            textInfoV2 = vendorInfo.vendorName;
        }
        if ((i2 & 2) != 0) {
            vendorType = vendorInfo.vendorType;
        }
        if ((i2 & 4) != 0) {
            rating = vendorInfo.rating;
        }
        if ((i2 & 8) != 0) {
            str = vendorInfo.vendorLogo;
        }
        if ((i2 & 16) != 0) {
            textInfoV3 = vendorInfo.displayAddress;
        }
        if ((i2 & 32) != 0) {
            cta = vendorInfo.cta;
        }
        TextInfoV2 textInfoV4 = textInfoV3;
        CTA cta2 = cta;
        return vendorInfo.copy(textInfoV2, vendorType, rating, str, textInfoV4, cta2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final TextInfoV2 getVendorName() {
        return this.vendorName;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final VendorType getVendorType() {
        return this.vendorType;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final Rating getRating() {
        return this.rating;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getVendorLogo() {
        return this.vendorLogo;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final TextInfoV2 getDisplayAddress() {
        return this.displayAddress;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final CTA getCta() {
        return this.cta;
    }

    @NotNull
    public final VendorInfo copy(TextInfoV2 vendorName, VendorType vendorType, Rating rating, String vendorLogo, TextInfoV2 displayAddress, CTA cta) {
        return new VendorInfo(vendorName, vendorType, rating, vendorLogo, displayAddress, cta);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof VendorInfo)) {
            return false;
        }
        VendorInfo vendorInfo = (VendorInfo) other;
        return Intrinsics.e(this.vendorName, vendorInfo.vendorName) && this.vendorType == vendorInfo.vendorType && Intrinsics.e(this.rating, vendorInfo.rating) && Intrinsics.e(this.vendorLogo, vendorInfo.vendorLogo) && Intrinsics.e(this.displayAddress, vendorInfo.displayAddress) && Intrinsics.e(this.cta, vendorInfo.cta);
    }

    public final CTA getCta() {
        return this.cta;
    }

    public final TextInfoV2 getDisplayAddress() {
        return this.displayAddress;
    }

    public final Rating getRating() {
        return this.rating;
    }

    public final String getVendorLogo() {
        return this.vendorLogo;
    }

    public final TextInfoV2 getVendorName() {
        return this.vendorName;
    }

    public final VendorType getVendorType() {
        return this.vendorType;
    }

    public int hashCode() {
        TextInfoV2 textInfoV2 = this.vendorName;
        int iHashCode = (textInfoV2 == null ? 0 : textInfoV2.hashCode()) * 31;
        VendorType vendorType = this.vendorType;
        int iHashCode2 = (iHashCode + (vendorType == null ? 0 : vendorType.hashCode())) * 31;
        Rating rating = this.rating;
        int iHashCode3 = (iHashCode2 + (rating == null ? 0 : rating.hashCode())) * 31;
        String str = this.vendorLogo;
        int iHashCode4 = (iHashCode3 + (str == null ? 0 : str.hashCode())) * 31;
        TextInfoV2 textInfoV3 = this.displayAddress;
        int iHashCode5 = (iHashCode4 + (textInfoV3 == null ? 0 : textInfoV3.hashCode())) * 31;
        CTA cta = this.cta;
        return iHashCode5 + (cta != null ? cta.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "VendorInfo(vendorName=" + this.vendorName + ", vendorType=" + this.vendorType + ", rating=" + this.rating + ", vendorLogo=" + this.vendorLogo + ", displayAddress=" + this.displayAddress + ", cta=" + this.cta + ")";
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(@NotNull Parcel dest, int flags) {
        dest.getClass();
        dest.writeSerializable(this.vendorName);
        VendorType vendorType = this.vendorType;
        if (vendorType == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeString(vendorType.name());
        }
        Rating rating = this.rating;
        if (rating == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            rating.writeToParcel(dest, flags);
        }
        dest.writeString(this.vendorLogo);
        dest.writeSerializable(this.displayAddress);
        CTA cta = this.cta;
        if (cta == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            cta.writeToParcel(dest, flags);
        }
    }
}
