package in.swiggy.android.instamart_base.product;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.appcompat.widget.a1;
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
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0006\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0018\n\u0002\u0010\u0000\n\u0002\b\u0015\b\u0087\b\u0018\u0000 Q2\u00020\u00012\u00020\u0002:\u0002RQB[\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\b\u001a\u00020\u0003\u0012\u0006\u0010\n\u001a\u00020\t\u0012\b\u0010\f\u001a\u0004\u0018\u00010\u000b\u0012\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\r\u0012\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u000f\u0012\b\b\u0002\u0010\u0012\u001a\u00020\u0011¢\u0006\u0004\b\u0013\u0010\u0014Bm\b\u0010\u0012\u0006\u0010\u0016\u001a\u00020\u0015\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\u0006\u0010\b\u001a\u00020\u0003\u0012\b\u0010\n\u001a\u0004\u0018\u00010\t\u0012\b\u0010\f\u001a\u0004\u0018\u00010\u000b\u0012\b\u0010\u000e\u001a\u0004\u0018\u00010\r\u0012\b\u0010\u0010\u001a\u0004\u0018\u00010\u000f\u0012\u0006\u0010\u0012\u001a\u00020\u0011\u0012\b\u0010\u0018\u001a\u0004\u0018\u00010\u0017¢\u0006\u0004\b\u0013\u0010\u0019J'\u0010\"\u001a\u00020\u001f2\u0006\u0010\u001a\u001a\u00020\u00002\u0006\u0010\u001c\u001a\u00020\u001b2\u0006\u0010\u001e\u001a\u00020\u001dH\u0001¢\u0006\u0004\b \u0010!J\r\u0010#\u001a\u00020\u0015¢\u0006\u0004\b#\u0010$J\u001d\u0010(\u001a\u00020\u001f2\u0006\u0010&\u001a\u00020%2\u0006\u0010'\u001a\u00020\u0015¢\u0006\u0004\b(\u0010)J\u0010\u0010*\u001a\u00020\u0003HÆ\u0003¢\u0006\u0004\b*\u0010+J\u0010\u0010,\u001a\u00020\u0003HÆ\u0003¢\u0006\u0004\b,\u0010+J\u0010\u0010-\u001a\u00020\u0006HÆ\u0003¢\u0006\u0004\b-\u0010.J\u0010\u0010/\u001a\u00020\u0003HÆ\u0003¢\u0006\u0004\b/\u0010+J\u0010\u00100\u001a\u00020\tHÆ\u0003¢\u0006\u0004\b0\u00101J\u0012\u00102\u001a\u0004\u0018\u00010\u000bHÆ\u0003¢\u0006\u0004\b2\u00103J\u0012\u00104\u001a\u0004\u0018\u00010\rHÆ\u0003¢\u0006\u0004\b4\u00105J\u0012\u00106\u001a\u0004\u0018\u00010\u000fHÆ\u0003¢\u0006\u0004\b6\u00107J\u0010\u00108\u001a\u00020\u0011HÆ\u0003¢\u0006\u0004\b8\u00109Jp\u0010:\u001a\u00020\u00002\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0007\u001a\u00020\u00062\b\b\u0002\u0010\b\u001a\u00020\u00032\b\b\u0002\u0010\n\u001a\u00020\t2\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u000b2\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\r2\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u000f2\b\b\u0002\u0010\u0012\u001a\u00020\u0011HÆ\u0001¢\u0006\u0004\b:\u0010;J\u0010\u0010<\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b<\u0010.J\u0010\u0010=\u001a\u00020\u0015HÖ\u0001¢\u0006\u0004\b=\u0010$J\u001a\u0010@\u001a\u00020\u00112\b\u0010?\u001a\u0004\u0018\u00010>HÖ\u0003¢\u0006\u0004\b@\u0010AR\u0017\u0010\u0004\u001a\u00020\u00038\u0006¢\u0006\f\n\u0004\b\u0004\u0010B\u001a\u0004\bC\u0010+R\u0017\u0010\u0005\u001a\u00020\u00038\u0006¢\u0006\f\n\u0004\b\u0005\u0010B\u001a\u0004\bD\u0010+R\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u0007\u0010E\u001a\u0004\bF\u0010.R\u0017\u0010\b\u001a\u00020\u00038\u0006¢\u0006\f\n\u0004\b\b\u0010B\u001a\u0004\bG\u0010+R\u0017\u0010\n\u001a\u00020\t8\u0006¢\u0006\f\n\u0004\b\n\u0010H\u001a\u0004\bI\u00101R\u0019\u0010\f\u001a\u0004\u0018\u00010\u000b8\u0006¢\u0006\f\n\u0004\b\f\u0010J\u001a\u0004\bK\u00103R\u0019\u0010\u000e\u001a\u0004\u0018\u00010\r8\u0006¢\u0006\f\n\u0004\b\u000e\u0010L\u001a\u0004\bM\u00105R\u0019\u0010\u0010\u001a\u0004\u0018\u00010\u000f8\u0006¢\u0006\f\n\u0004\b\u0010\u0010N\u001a\u0004\bO\u00107R\u0017\u0010\u0012\u001a\u00020\u00118\u0006¢\u0006\f\n\u0004\b\u0012\u0010P\u001a\u0004\b\u0012\u00109¨\u0006S"}, d2 = {"Lin/swiggy/android/instamart_base/product/Price;", "Ljava/io/Serializable;", "Landroid/os/Parcelable;", "", "actual", "discounted", "", "pricePerUnit", "discountValue", "Lin/swiggy/android/instamart_base/product/Offer;", "offer", "Lin/swiggy/android/instamart_base/product/MaxSaverPrice;", "maxSaverPrice", "Lin/swiggy/android/instamart_base/product/FlashSalePrice;", "flashSalePrice", "Lin/swiggy/android/instamart_base/product/SalePrice;", "salePrice", "", "isVmPrice", "<init>", "(DDLjava/lang/String;DLin/swiggy/android/instamart_base/product/Offer;Lin/swiggy/android/instamart_base/product/MaxSaverPrice;Lin/swiggy/android/instamart_base/product/FlashSalePrice;Lin/swiggy/android/instamart_base/product/SalePrice;Z)V", "", "seen0", "Lkotlinx/serialization/internal/u1;", "serializationConstructorMarker", "(IDDLjava/lang/String;DLin/swiggy/android/instamart_base/product/Offer;Lin/swiggy/android/instamart_base/product/MaxSaverPrice;Lin/swiggy/android/instamart_base/product/FlashSalePrice;Lin/swiggy/android/instamart_base/product/SalePrice;ZLkotlinx/serialization/internal/u1;)V", "self", "Lkotlinx/serialization/encoding/b;", "output", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "serialDesc", "", "write$Self$instamart_base", "(Lin/swiggy/android/instamart_base/product/Price;Lkotlinx/serialization/encoding/b;Lkotlinx/serialization/descriptors/SerialDescriptor;)V", "write$Self", "describeContents", "()I", "Landroid/os/Parcel;", "dest", "flags", "writeToParcel", "(Landroid/os/Parcel;I)V", "component1", "()D", "component2", "component3", "()Ljava/lang/String;", "component4", "component5", "()Lin/swiggy/android/instamart_base/product/Offer;", "component6", "()Lin/swiggy/android/instamart_base/product/MaxSaverPrice;", "component7", "()Lin/swiggy/android/instamart_base/product/FlashSalePrice;", "component8", "()Lin/swiggy/android/instamart_base/product/SalePrice;", "component9", "()Z", "copy", "(DDLjava/lang/String;DLin/swiggy/android/instamart_base/product/Offer;Lin/swiggy/android/instamart_base/product/MaxSaverPrice;Lin/swiggy/android/instamart_base/product/FlashSalePrice;Lin/swiggy/android/instamart_base/product/SalePrice;Z)Lin/swiggy/android/instamart_base/product/Price;", "toString", "hashCode", "", "other", "equals", "(Ljava/lang/Object;)Z", "D", "getActual", "getDiscounted", "Ljava/lang/String;", "getPricePerUnit", "getDiscountValue", "Lin/swiggy/android/instamart_base/product/Offer;", "getOffer", "Lin/swiggy/android/instamart_base/product/MaxSaverPrice;", "getMaxSaverPrice", "Lin/swiggy/android/instamart_base/product/FlashSalePrice;", "getFlashSalePrice", "Lin/swiggy/android/instamart_base/product/SalePrice;", "getSalePrice", "Z", "Companion", "$serializer", "instamart-base"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
@g
public final /* data */ class Price implements Serializable, Parcelable {
    private final double actual;
    private final double discountValue;
    private final double discounted;
    private final FlashSalePrice flashSalePrice;
    private final boolean isVmPrice;
    private final MaxSaverPrice maxSaverPrice;

    @NotNull
    private final Offer offer;

    @NotNull
    private final String pricePerUnit;
    private final SalePrice salePrice;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    @NotNull
    public static final Parcelable.Creator<Price> CREATOR = new Creator();

    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¨\u0006\u0007"}, d2 = {"Lin/swiggy/android/instamart_base/product/Price$Companion;", "", "<init>", "()V", "serializer", "Lkotlinx/serialization/KSerializer;", "Lin/swiggy/android/instamart_base/product/Price;", "instamart-base"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final KSerializer serializer() {
            return Price$$serializer.INSTANCE;
        }

        private Companion() {
        }
    }

    @Metadata(k = 3, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final class Creator implements Parcelable.Creator<Price> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final Price createFromParcel(Parcel parcel) {
            parcel.getClass();
            return new Price(parcel.readDouble(), parcel.readDouble(), parcel.readString(), parcel.readDouble(), Offer.CREATOR.createFromParcel(parcel), parcel.readInt() == 0 ? null : MaxSaverPrice.CREATOR.createFromParcel(parcel), parcel.readInt() == 0 ? null : FlashSalePrice.CREATOR.createFromParcel(parcel), parcel.readInt() != 0 ? SalePrice.CREATOR.createFromParcel(parcel) : null, parcel.readInt() != 0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final Price[] newArray(int i2) {
            return new Price[i2];
        }
    }

    public /* synthetic */ Price(int i2, double d2, double d3, String str, double d4, Offer offer, MaxSaverPrice maxSaverPrice, FlashSalePrice flashSalePrice, SalePrice salePrice, boolean z, u1 u1Var) {
        if (63 != (i2 & 63)) {
            a2.b(i2, 63, Price$$serializer.INSTANCE.getDescriptor());
            throw null;
        }
        this.actual = d2;
        this.discounted = d3;
        this.pricePerUnit = str;
        this.discountValue = d4;
        this.offer = offer;
        this.maxSaverPrice = maxSaverPrice;
        if ((i2 & 64) == 0) {
            this.flashSalePrice = null;
        } else {
            this.flashSalePrice = flashSalePrice;
        }
        if ((i2 & 128) == 0) {
            this.salePrice = null;
        } else {
            this.salePrice = salePrice;
        }
        this.isVmPrice = (i2 & 256) == 0 ? false : z;
    }

    public static /* synthetic */ Price copy$default(Price price, double d2, double d3, String str, double d4, Offer offer, MaxSaverPrice maxSaverPrice, FlashSalePrice flashSalePrice, SalePrice salePrice, boolean z, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            d2 = price.actual;
        }
        return price.copy(d2, (i2 & 2) != 0 ? price.discounted : d3, (i2 & 4) != 0 ? price.pricePerUnit : str, (i2 & 8) != 0 ? price.discountValue : d4, (i2 & 16) != 0 ? price.offer : offer, (i2 & 32) != 0 ? price.maxSaverPrice : maxSaverPrice, (i2 & 64) != 0 ? price.flashSalePrice : flashSalePrice, (i2 & 128) != 0 ? price.salePrice : salePrice, (i2 & 256) != 0 ? price.isVmPrice : z);
    }

    public static final /* synthetic */ void write$Self$instamart_base(Price self, b output, SerialDescriptor serialDesc) {
        output.E(serialDesc, 0, self.actual);
        output.E(serialDesc, 1, self.discounted);
        output.z(serialDesc, 2, self.pricePerUnit);
        output.E(serialDesc, 3, self.discountValue);
        output.C(serialDesc, 4, Offer$$serializer.INSTANCE, self.offer);
        output.i(serialDesc, 5, MaxSaverPrice$$serializer.INSTANCE, self.maxSaverPrice);
        if (output.o(serialDesc) || self.flashSalePrice != null) {
            output.i(serialDesc, 6, FlashSalePrice$$serializer.INSTANCE, self.flashSalePrice);
        }
        if (output.o(serialDesc) || self.salePrice != null) {
            output.i(serialDesc, 7, SalePrice$$serializer.INSTANCE, self.salePrice);
        }
        if (output.o(serialDesc) || self.isVmPrice) {
            output.y(serialDesc, 8, self.isVmPrice);
        }
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final double getActual() {
        return this.actual;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final double getDiscounted() {
        return this.discounted;
    }

    @NotNull
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getPricePerUnit() {
        return this.pricePerUnit;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final double getDiscountValue() {
        return this.discountValue;
    }

    @NotNull
    /* JADX INFO: renamed from: component5, reason: from getter */
    public final Offer getOffer() {
        return this.offer;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final MaxSaverPrice getMaxSaverPrice() {
        return this.maxSaverPrice;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final FlashSalePrice getFlashSalePrice() {
        return this.flashSalePrice;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final SalePrice getSalePrice() {
        return this.salePrice;
    }

    /* JADX INFO: renamed from: component9, reason: from getter */
    public final boolean getIsVmPrice() {
        return this.isVmPrice;
    }

    @NotNull
    public final Price copy(double actual, double discounted, @NotNull String pricePerUnit, double discountValue, @NotNull Offer offer, MaxSaverPrice maxSaverPrice, FlashSalePrice flashSalePrice, SalePrice salePrice, boolean isVmPrice) {
        pricePerUnit.getClass();
        offer.getClass();
        return new Price(actual, discounted, pricePerUnit, discountValue, offer, maxSaverPrice, flashSalePrice, salePrice, isVmPrice);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof Price)) {
            return false;
        }
        Price price = (Price) other;
        return Double.compare(this.actual, price.actual) == 0 && Double.compare(this.discounted, price.discounted) == 0 && Intrinsics.e(this.pricePerUnit, price.pricePerUnit) && Double.compare(this.discountValue, price.discountValue) == 0 && Intrinsics.e(this.offer, price.offer) && Intrinsics.e(this.maxSaverPrice, price.maxSaverPrice) && Intrinsics.e(this.flashSalePrice, price.flashSalePrice) && Intrinsics.e(this.salePrice, price.salePrice) && this.isVmPrice == price.isVmPrice;
    }

    public final double getActual() {
        return this.actual;
    }

    public final double getDiscountValue() {
        return this.discountValue;
    }

    public final double getDiscounted() {
        return this.discounted;
    }

    public final FlashSalePrice getFlashSalePrice() {
        return this.flashSalePrice;
    }

    public final MaxSaverPrice getMaxSaverPrice() {
        return this.maxSaverPrice;
    }

    @NotNull
    public final Offer getOffer() {
        return this.offer;
    }

    @NotNull
    public final String getPricePerUnit() {
        return this.pricePerUnit;
    }

    public final SalePrice getSalePrice() {
        return this.salePrice;
    }

    public int hashCode() {
        int iHashCode = (this.offer.hashCode() + a1.b(this.discountValue, w.b(a1.b(this.discounted, Double.hashCode(this.actual) * 31, 31), 31, this.pricePerUnit), 31)) * 31;
        MaxSaverPrice maxSaverPrice = this.maxSaverPrice;
        int iHashCode2 = (iHashCode + (maxSaverPrice == null ? 0 : maxSaverPrice.hashCode())) * 31;
        FlashSalePrice flashSalePrice = this.flashSalePrice;
        int iHashCode3 = (iHashCode2 + (flashSalePrice == null ? 0 : flashSalePrice.hashCode())) * 31;
        SalePrice salePrice = this.salePrice;
        return Boolean.hashCode(this.isVmPrice) + ((iHashCode3 + (salePrice != null ? salePrice.hashCode() : 0)) * 31);
    }

    public final boolean isVmPrice() {
        return this.isVmPrice;
    }

    @NotNull
    public String toString() {
        double d2 = this.actual;
        double d3 = this.discounted;
        String str = this.pricePerUnit;
        double d4 = this.discountValue;
        Offer offer = this.offer;
        MaxSaverPrice maxSaverPrice = this.maxSaverPrice;
        FlashSalePrice flashSalePrice = this.flashSalePrice;
        SalePrice salePrice = this.salePrice;
        boolean z = this.isVmPrice;
        StringBuilder sbP = a1.p("Price(actual=", ", discounted=", d2);
        sbP.append(d3);
        sbP.append(", pricePerUnit=");
        sbP.append(str);
        com.google.android.gms.internal.mlkit_genai_prompt.a.p(sbP, ", discountValue=", d4, ", offer=");
        sbP.append(offer);
        sbP.append(", maxSaverPrice=");
        sbP.append(maxSaverPrice);
        sbP.append(", flashSalePrice=");
        sbP.append(flashSalePrice);
        sbP.append(", salePrice=");
        sbP.append(salePrice);
        sbP.append(", isVmPrice=");
        return w.q(sbP, z, ")");
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(@NotNull Parcel dest, int flags) {
        dest.getClass();
        dest.writeDouble(this.actual);
        dest.writeDouble(this.discounted);
        dest.writeString(this.pricePerUnit);
        dest.writeDouble(this.discountValue);
        this.offer.writeToParcel(dest, flags);
        MaxSaverPrice maxSaverPrice = this.maxSaverPrice;
        if (maxSaverPrice == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            maxSaverPrice.writeToParcel(dest, flags);
        }
        FlashSalePrice flashSalePrice = this.flashSalePrice;
        if (flashSalePrice == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            flashSalePrice.writeToParcel(dest, flags);
        }
        SalePrice salePrice = this.salePrice;
        if (salePrice == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            salePrice.writeToParcel(dest, flags);
        }
        dest.writeInt(this.isVmPrice ? 1 : 0);
    }

    public Price(double d2, double d3, @NotNull String str, double d4, @NotNull Offer offer, MaxSaverPrice maxSaverPrice, FlashSalePrice flashSalePrice, SalePrice salePrice, boolean z) {
        str.getClass();
        offer.getClass();
        this.actual = d2;
        this.discounted = d3;
        this.pricePerUnit = str;
        this.discountValue = d4;
        this.offer = offer;
        this.maxSaverPrice = maxSaverPrice;
        this.flashSalePrice = flashSalePrice;
        this.salePrice = salePrice;
        this.isVmPrice = z;
    }

    public /* synthetic */ Price(double d2, double d3, String str, double d4, Offer offer, MaxSaverPrice maxSaverPrice, FlashSalePrice flashSalePrice, SalePrice salePrice, boolean z, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(d2, d3, str, d4, offer, maxSaverPrice, (i2 & 64) != 0 ? null : flashSalePrice, (i2 & 128) != 0 ? null : salePrice, (i2 & 256) != 0 ? false : z);
    }
}
