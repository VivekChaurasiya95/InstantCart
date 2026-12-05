package in.swiggy.android.instamart_base.product;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.appcompat.widget.a1;
import androidx.camera.camera2.internal.l;
import defpackage.w;
import java.io.Serializable;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.b;
import kotlinx.serialization.g;
import kotlinx.serialization.internal.a2;
import kotlinx.serialization.internal.u1;
import kotlinx.serialization.internal.z1;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000V\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0006\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0013\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0011\b\u0087\b\u0018\u0000 E2\u00020\u00012\u00020\u0002:\u0002FEB[\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\b\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\u0006\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\u000f\u0010\u0010Bo\b\u0010\u0012\u0006\u0010\u0011\u001a\u00020\n\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\t\u001a\u0004\u0018\u00010\u0006\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\b\u0010\f\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\r\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\u000e\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\u0013\u001a\u0004\u0018\u00010\u0012¢\u0006\u0004\b\u000f\u0010\u0014J'\u0010\u001d\u001a\u00020\u001a2\u0006\u0010\u0015\u001a\u00020\u00002\u0006\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0019\u001a\u00020\u0018H\u0001¢\u0006\u0004\b\u001b\u0010\u001cJ\r\u0010\u001e\u001a\u00020\n¢\u0006\u0004\b\u001e\u0010\u001fJ\u001d\u0010#\u001a\u00020\u001a2\u0006\u0010!\u001a\u00020 2\u0006\u0010\"\u001a\u00020\n¢\u0006\u0004\b#\u0010$J\u0010\u0010%\u001a\u00020\u0003HÆ\u0003¢\u0006\u0004\b%\u0010&J\u0010\u0010'\u001a\u00020\u0003HÆ\u0003¢\u0006\u0004\b'\u0010&J\u0010\u0010(\u001a\u00020\u0006HÆ\u0003¢\u0006\u0004\b(\u0010)J\u0010\u0010*\u001a\u00020\u0006HÆ\u0003¢\u0006\u0004\b*\u0010)J\u0010\u0010+\u001a\u00020\u0006HÆ\u0003¢\u0006\u0004\b+\u0010)J\u0010\u0010,\u001a\u00020\nHÆ\u0003¢\u0006\u0004\b,\u0010\u001fJ\u0012\u0010-\u001a\u0004\u0018\u00010\u0006HÆ\u0003¢\u0006\u0004\b-\u0010)J\u0012\u0010.\u001a\u0004\u0018\u00010\u0006HÆ\u0003¢\u0006\u0004\b.\u0010)J\u0012\u0010/\u001a\u0004\u0018\u00010\u0006HÆ\u0003¢\u0006\u0004\b/\u0010)Jp\u00100\u001a\u00020\u00002\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0007\u001a\u00020\u00062\b\b\u0002\u0010\b\u001a\u00020\u00062\b\b\u0002\u0010\t\u001a\u00020\u00062\b\b\u0002\u0010\u000b\u001a\u00020\n2\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u0006HÆ\u0001¢\u0006\u0004\b0\u00101J\u0010\u00102\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b2\u0010)J\u0010\u00103\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b3\u0010\u001fJ\u001a\u00107\u001a\u0002062\b\u00105\u001a\u0004\u0018\u000104HÖ\u0003¢\u0006\u0004\b7\u00108R\u0017\u0010\u0004\u001a\u00020\u00038\u0006¢\u0006\f\n\u0004\b\u0004\u00109\u001a\u0004\b:\u0010&R\u0017\u0010\u0005\u001a\u00020\u00038\u0006¢\u0006\f\n\u0004\b\u0005\u00109\u001a\u0004\b;\u0010&R\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u0007\u0010<\u001a\u0004\b=\u0010)R\u0017\u0010\b\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\b\u0010<\u001a\u0004\b>\u0010)R\u0017\u0010\t\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\t\u0010<\u001a\u0004\b?\u0010)R\u0017\u0010\u000b\u001a\u00020\n8\u0006¢\u0006\f\n\u0004\b\u000b\u0010@\u001a\u0004\bA\u0010\u001fR\u0019\u0010\f\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b\f\u0010<\u001a\u0004\bB\u0010)R\u0019\u0010\r\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b\r\u0010<\u001a\u0004\bC\u0010)R\u0019\u0010\u000e\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b\u000e\u0010<\u001a\u0004\bD\u0010)¨\u0006G"}, d2 = {"Lin/swiggy/android/instamart_base/product/FlashSalePrice;", "Ljava/io/Serializable;", "Landroid/os/Parcelable;", "", "flashSalePrice", "nonFlashSalePrice", "", "listingDescription", "halfCardText", "nonFlashSaleUnitLevelPrice", "", "redemptionUnits", "itemSubText", "flashSaleEndTime", "halfCardTitleText", "<init>", "(DDLjava/lang/String;Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "seen0", "Lkotlinx/serialization/internal/u1;", "serializationConstructorMarker", "(IDDLjava/lang/String;Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Lkotlinx/serialization/internal/u1;)V", "self", "Lkotlinx/serialization/encoding/b;", "output", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "serialDesc", "", "write$Self$instamart_base", "(Lin/swiggy/android/instamart_base/product/FlashSalePrice;Lkotlinx/serialization/encoding/b;Lkotlinx/serialization/descriptors/SerialDescriptor;)V", "write$Self", "describeContents", "()I", "Landroid/os/Parcel;", "dest", "flags", "writeToParcel", "(Landroid/os/Parcel;I)V", "component1", "()D", "component2", "component3", "()Ljava/lang/String;", "component4", "component5", "component6", "component7", "component8", "component9", "copy", "(DDLjava/lang/String;Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;)Lin/swiggy/android/instamart_base/product/FlashSalePrice;", "toString", "hashCode", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "D", "getFlashSalePrice", "getNonFlashSalePrice", "Ljava/lang/String;", "getListingDescription", "getHalfCardText", "getNonFlashSaleUnitLevelPrice", "I", "getRedemptionUnits", "getItemSubText", "getFlashSaleEndTime", "getHalfCardTitleText", "Companion", "$serializer", "instamart-base"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
@g
public final /* data */ class FlashSalePrice implements Serializable, Parcelable {
    private final String flashSaleEndTime;
    private final double flashSalePrice;

    @NotNull
    private final String halfCardText;
    private final String halfCardTitleText;
    private final String itemSubText;

    @NotNull
    private final String listingDescription;
    private final double nonFlashSalePrice;

    @NotNull
    private final String nonFlashSaleUnitLevelPrice;
    private final int redemptionUnits;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    @NotNull
    public static final Parcelable.Creator<FlashSalePrice> CREATOR = new Creator();

    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¨\u0006\u0007"}, d2 = {"Lin/swiggy/android/instamart_base/product/FlashSalePrice$Companion;", "", "<init>", "()V", "serializer", "Lkotlinx/serialization/KSerializer;", "Lin/swiggy/android/instamart_base/product/FlashSalePrice;", "instamart-base"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final KSerializer serializer() {
            return FlashSalePrice$$serializer.INSTANCE;
        }

        private Companion() {
        }
    }

    @Metadata(k = 3, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final class Creator implements Parcelable.Creator<FlashSalePrice> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final FlashSalePrice createFromParcel(Parcel parcel) {
            parcel.getClass();
            return new FlashSalePrice(parcel.readDouble(), parcel.readDouble(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readInt(), parcel.readString(), parcel.readString(), parcel.readString());
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final FlashSalePrice[] newArray(int i2) {
            return new FlashSalePrice[i2];
        }
    }

    public /* synthetic */ FlashSalePrice(int i2, double d2, double d3, String str, String str2, String str3, int i3, String str4, String str5, String str6, u1 u1Var) {
        if (63 != (i2 & 63)) {
            a2.b(i2, 63, FlashSalePrice$$serializer.INSTANCE.getDescriptor());
            throw null;
        }
        this.flashSalePrice = d2;
        this.nonFlashSalePrice = d3;
        this.listingDescription = str;
        this.halfCardText = str2;
        this.nonFlashSaleUnitLevelPrice = str3;
        this.redemptionUnits = i3;
        if ((i2 & 64) == 0) {
            this.itemSubText = null;
        } else {
            this.itemSubText = str4;
        }
        if ((i2 & 128) == 0) {
            this.flashSaleEndTime = null;
        } else {
            this.flashSaleEndTime = str5;
        }
        if ((i2 & 256) == 0) {
            this.halfCardTitleText = null;
        } else {
            this.halfCardTitleText = str6;
        }
    }

    public static /* synthetic */ FlashSalePrice copy$default(FlashSalePrice flashSalePrice, double d2, double d3, String str, String str2, String str3, int i2, String str4, String str5, String str6, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            d2 = flashSalePrice.flashSalePrice;
        }
        return flashSalePrice.copy(d2, (i3 & 2) != 0 ? flashSalePrice.nonFlashSalePrice : d3, (i3 & 4) != 0 ? flashSalePrice.listingDescription : str, (i3 & 8) != 0 ? flashSalePrice.halfCardText : str2, (i3 & 16) != 0 ? flashSalePrice.nonFlashSaleUnitLevelPrice : str3, (i3 & 32) != 0 ? flashSalePrice.redemptionUnits : i2, (i3 & 64) != 0 ? flashSalePrice.itemSubText : str4, (i3 & 128) != 0 ? flashSalePrice.flashSaleEndTime : str5, (i3 & 256) != 0 ? flashSalePrice.halfCardTitleText : str6);
    }

    public static final /* synthetic */ void write$Self$instamart_base(FlashSalePrice self, b output, SerialDescriptor serialDesc) {
        output.E(serialDesc, 0, self.flashSalePrice);
        output.E(serialDesc, 1, self.nonFlashSalePrice);
        output.z(serialDesc, 2, self.listingDescription);
        output.z(serialDesc, 3, self.halfCardText);
        output.z(serialDesc, 4, self.nonFlashSaleUnitLevelPrice);
        output.u(5, self.redemptionUnits, serialDesc);
        if (output.o(serialDesc) || self.itemSubText != null) {
            output.i(serialDesc, 6, z1.f88597a, self.itemSubText);
        }
        if (output.o(serialDesc) || self.flashSaleEndTime != null) {
            output.i(serialDesc, 7, z1.f88597a, self.flashSaleEndTime);
        }
        if (!output.o(serialDesc) && self.halfCardTitleText == null) {
            return;
        }
        output.i(serialDesc, 8, z1.f88597a, self.halfCardTitleText);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final double getFlashSalePrice() {
        return this.flashSalePrice;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final double getNonFlashSalePrice() {
        return this.nonFlashSalePrice;
    }

    @NotNull
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getListingDescription() {
        return this.listingDescription;
    }

    @NotNull
    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getHalfCardText() {
        return this.halfCardText;
    }

    @NotNull
    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getNonFlashSaleUnitLevelPrice() {
        return this.nonFlashSaleUnitLevelPrice;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final int getRedemptionUnits() {
        return this.redemptionUnits;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final String getItemSubText() {
        return this.itemSubText;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final String getFlashSaleEndTime() {
        return this.flashSaleEndTime;
    }

    /* JADX INFO: renamed from: component9, reason: from getter */
    public final String getHalfCardTitleText() {
        return this.halfCardTitleText;
    }

    @NotNull
    public final FlashSalePrice copy(double flashSalePrice, double nonFlashSalePrice, @NotNull String listingDescription, @NotNull String halfCardText, @NotNull String nonFlashSaleUnitLevelPrice, int redemptionUnits, String itemSubText, String flashSaleEndTime, String halfCardTitleText) {
        listingDescription.getClass();
        halfCardText.getClass();
        nonFlashSaleUnitLevelPrice.getClass();
        return new FlashSalePrice(flashSalePrice, nonFlashSalePrice, listingDescription, halfCardText, nonFlashSaleUnitLevelPrice, redemptionUnits, itemSubText, flashSaleEndTime, halfCardTitleText);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof FlashSalePrice)) {
            return false;
        }
        FlashSalePrice flashSalePrice = (FlashSalePrice) other;
        return Double.compare(this.flashSalePrice, flashSalePrice.flashSalePrice) == 0 && Double.compare(this.nonFlashSalePrice, flashSalePrice.nonFlashSalePrice) == 0 && Intrinsics.e(this.listingDescription, flashSalePrice.listingDescription) && Intrinsics.e(this.halfCardText, flashSalePrice.halfCardText) && Intrinsics.e(this.nonFlashSaleUnitLevelPrice, flashSalePrice.nonFlashSaleUnitLevelPrice) && this.redemptionUnits == flashSalePrice.redemptionUnits && Intrinsics.e(this.itemSubText, flashSalePrice.itemSubText) && Intrinsics.e(this.flashSaleEndTime, flashSalePrice.flashSaleEndTime) && Intrinsics.e(this.halfCardTitleText, flashSalePrice.halfCardTitleText);
    }

    public final String getFlashSaleEndTime() {
        return this.flashSaleEndTime;
    }

    public final double getFlashSalePrice() {
        return this.flashSalePrice;
    }

    @NotNull
    public final String getHalfCardText() {
        return this.halfCardText;
    }

    public final String getHalfCardTitleText() {
        return this.halfCardTitleText;
    }

    public final String getItemSubText() {
        return this.itemSubText;
    }

    @NotNull
    public final String getListingDescription() {
        return this.listingDescription;
    }

    public final double getNonFlashSalePrice() {
        return this.nonFlashSalePrice;
    }

    @NotNull
    public final String getNonFlashSaleUnitLevelPrice() {
        return this.nonFlashSaleUnitLevelPrice;
    }

    public final int getRedemptionUnits() {
        return this.redemptionUnits;
    }

    public int hashCode() {
        int iB = l.b(this.redemptionUnits, w.b(w.b(w.b(a1.b(this.nonFlashSalePrice, Double.hashCode(this.flashSalePrice) * 31, 31), 31, this.listingDescription), 31, this.halfCardText), 31, this.nonFlashSaleUnitLevelPrice), 31);
        String str = this.itemSubText;
        int iHashCode = (iB + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.flashSaleEndTime;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.halfCardTitleText;
        return iHashCode2 + (str3 != null ? str3.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        double d2 = this.flashSalePrice;
        double d3 = this.nonFlashSalePrice;
        String str = this.listingDescription;
        String str2 = this.halfCardText;
        String str3 = this.nonFlashSaleUnitLevelPrice;
        int i2 = this.redemptionUnits;
        String str4 = this.itemSubText;
        String str5 = this.flashSaleEndTime;
        String str6 = this.halfCardTitleText;
        StringBuilder sbP = a1.p("FlashSalePrice(flashSalePrice=", ", nonFlashSalePrice=", d2);
        sbP.append(d3);
        sbP.append(", listingDescription=");
        sbP.append(str);
        androidx.compose.ui.unit.a.z(sbP, ", halfCardText=", str2, ", nonFlashSaleUnitLevelPrice=", str3);
        sbP.append(", redemptionUnits=");
        sbP.append(i2);
        sbP.append(", itemSubText=");
        sbP.append(str4);
        androidx.compose.ui.unit.a.z(sbP, ", flashSaleEndTime=", str5, ", halfCardTitleText=", str6);
        sbP.append(")");
        return sbP.toString();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(@NotNull Parcel dest, int flags) {
        dest.getClass();
        dest.writeDouble(this.flashSalePrice);
        dest.writeDouble(this.nonFlashSalePrice);
        dest.writeString(this.listingDescription);
        dest.writeString(this.halfCardText);
        dest.writeString(this.nonFlashSaleUnitLevelPrice);
        dest.writeInt(this.redemptionUnits);
        dest.writeString(this.itemSubText);
        dest.writeString(this.flashSaleEndTime);
        dest.writeString(this.halfCardTitleText);
    }

    public FlashSalePrice(double d2, double d3, @NotNull String str, @NotNull String str2, @NotNull String str3, int i2, String str4, String str5, String str6) {
        androidx.compose.ui.unit.a.u(str, str2, str3);
        this.flashSalePrice = d2;
        this.nonFlashSalePrice = d3;
        this.listingDescription = str;
        this.halfCardText = str2;
        this.nonFlashSaleUnitLevelPrice = str3;
        this.redemptionUnits = i2;
        this.itemSubText = str4;
        this.flashSaleEndTime = str5;
        this.halfCardTitleText = str6;
    }

    public /* synthetic */ FlashSalePrice(double d2, double d3, String str, String str2, String str3, int i2, String str4, String str5, String str6, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this(d2, d3, str, str2, str3, i2, (i3 & 64) != 0 ? null : str4, (i3 & 128) != 0 ? null : str5, (i3 & 256) != 0 ? null : str6);
    }
}
