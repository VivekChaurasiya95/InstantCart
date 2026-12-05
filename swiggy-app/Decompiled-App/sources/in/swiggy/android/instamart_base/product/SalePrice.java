package in.swiggy.android.instamart_base.product;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.appcompat.widget.a1;
import androidx.camera.camera2.internal.l;
import com.swiggy.gandalf.widgets.v2.h;
import defpackage.w;
import in.swiggy.android.dagger.j4;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.b;
import kotlinx.serialization.g;
import kotlinx.serialization.internal.a2;
import kotlinx.serialization.internal.b0;
import kotlinx.serialization.internal.e;
import kotlinx.serialization.internal.u1;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000d\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0006\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0012\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0010\b\u0087\b\u0018\u0000 C2\u00020\u00012\u00020\u0002:\u0002DCBC\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\b\b\u0002\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\n\u001a\u00020\t\u0012\u0006\u0010\u000b\u001a\u00020\u0007\u0012\u0010\b\u0002\u0010\u000e\u001a\n\u0012\u0004\u0012\u00020\r\u0018\u00010\f¢\u0006\u0004\b\u000f\u0010\u0010BY\b\u0010\u0012\u0006\u0010\u0011\u001a\u00020\t\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0007\u0012\u0006\u0010\n\u001a\u00020\t\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\u0007\u0012\u000e\u0010\u000e\u001a\n\u0012\u0004\u0012\u00020\r\u0018\u00010\f\u0012\b\u0010\u0013\u001a\u0004\u0018\u00010\u0012¢\u0006\u0004\b\u000f\u0010\u0014J'\u0010\u001d\u001a\u00020\u001a2\u0006\u0010\u0015\u001a\u00020\u00002\u0006\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0019\u001a\u00020\u0018H\u0001¢\u0006\u0004\b\u001b\u0010\u001cJ\r\u0010\u001e\u001a\u00020\t¢\u0006\u0004\b\u001e\u0010\u001fJ\u001d\u0010#\u001a\u00020\u001a2\u0006\u0010!\u001a\u00020 2\u0006\u0010\"\u001a\u00020\t¢\u0006\u0004\b#\u0010$J\u0010\u0010%\u001a\u00020\u0003HÆ\u0003¢\u0006\u0004\b%\u0010&J\u0010\u0010'\u001a\u00020\u0005HÆ\u0003¢\u0006\u0004\b'\u0010(J\u0010\u0010)\u001a\u00020\u0007HÆ\u0003¢\u0006\u0004\b)\u0010*J\u0010\u0010+\u001a\u00020\tHÆ\u0003¢\u0006\u0004\b+\u0010\u001fJ\u0010\u0010,\u001a\u00020\u0007HÆ\u0003¢\u0006\u0004\b,\u0010*J\u0018\u0010-\u001a\n\u0012\u0004\u0012\u00020\r\u0018\u00010\fHÆ\u0003¢\u0006\u0004\b-\u0010.JT\u0010/\u001a\u00020\u00002\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\b\u001a\u00020\u00072\b\b\u0002\u0010\n\u001a\u00020\t2\b\b\u0002\u0010\u000b\u001a\u00020\u00072\u0010\b\u0002\u0010\u000e\u001a\n\u0012\u0004\u0012\u00020\r\u0018\u00010\fHÆ\u0001¢\u0006\u0004\b/\u00100J\u0010\u00101\u001a\u00020\u0007HÖ\u0001¢\u0006\u0004\b1\u0010*J\u0010\u00102\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b2\u0010\u001fJ\u001a\u00106\u001a\u0002052\b\u00104\u001a\u0004\u0018\u000103HÖ\u0003¢\u0006\u0004\b6\u00107R\u0017\u0010\u0004\u001a\u00020\u00038\u0006¢\u0006\f\n\u0004\b\u0004\u00108\u001a\u0004\b9\u0010&R\u0017\u0010\u0006\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b\u0006\u0010:\u001a\u0004\b;\u0010(R\u0017\u0010\b\u001a\u00020\u00078\u0006¢\u0006\f\n\u0004\b\b\u0010<\u001a\u0004\b=\u0010*R\u0017\u0010\n\u001a\u00020\t8\u0006¢\u0006\f\n\u0004\b\n\u0010>\u001a\u0004\b?\u0010\u001fR\u0017\u0010\u000b\u001a\u00020\u00078\u0006¢\u0006\f\n\u0004\b\u000b\u0010<\u001a\u0004\b@\u0010*R\u001f\u0010\u000e\u001a\n\u0012\u0004\u0012\u00020\r\u0018\u00010\f8\u0006¢\u0006\f\n\u0004\b\u000e\u0010A\u001a\u0004\bB\u0010.¨\u0006E"}, d2 = {"Lin/swiggy/android/instamart_base/product/SalePrice;", "Ljava/io/Serializable;", "Landroid/os/Parcelable;", "Lin/swiggy/android/instamart_base/product/SalePriceType;", "priceType", "", "offerPrice", "", "unitLevelPrice", "", "maxAllowedQuantity", "halfCardText", "", "Lin/swiggy/android/instamart_base/product/OfferHighlights;", "offerHighlights", "<init>", "(Lin/swiggy/android/instamart_base/product/SalePriceType;DLjava/lang/String;ILjava/lang/String;Ljava/util/List;)V", "seen0", "Lkotlinx/serialization/internal/u1;", "serializationConstructorMarker", "(ILin/swiggy/android/instamart_base/product/SalePriceType;DLjava/lang/String;ILjava/lang/String;Ljava/util/List;Lkotlinx/serialization/internal/u1;)V", "self", "Lkotlinx/serialization/encoding/b;", "output", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "serialDesc", "", "write$Self$instamart_base", "(Lin/swiggy/android/instamart_base/product/SalePrice;Lkotlinx/serialization/encoding/b;Lkotlinx/serialization/descriptors/SerialDescriptor;)V", "write$Self", "describeContents", "()I", "Landroid/os/Parcel;", "dest", "flags", "writeToParcel", "(Landroid/os/Parcel;I)V", "component1", "()Lin/swiggy/android/instamart_base/product/SalePriceType;", "component2", "()D", "component3", "()Ljava/lang/String;", "component4", "component5", "component6", "()Ljava/util/List;", "copy", "(Lin/swiggy/android/instamart_base/product/SalePriceType;DLjava/lang/String;ILjava/lang/String;Ljava/util/List;)Lin/swiggy/android/instamart_base/product/SalePrice;", "toString", "hashCode", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "Lin/swiggy/android/instamart_base/product/SalePriceType;", "getPriceType", "D", "getOfferPrice", "Ljava/lang/String;", "getUnitLevelPrice", "I", "getMaxAllowedQuantity", "getHalfCardText", "Ljava/util/List;", "getOfferHighlights", "Companion", "$serializer", "instamart-base"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
@g
public final /* data */ class SalePrice implements Serializable, Parcelable {

    @NotNull
    private static final Lazy<KSerializer>[] $childSerializers;

    @NotNull
    private final String halfCardText;
    private final int maxAllowedQuantity;
    private final List<OfferHighlights> offerHighlights;
    private final double offerPrice;

    @NotNull
    private final SalePriceType priceType;

    @NotNull
    private final String unitLevelPrice;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    @NotNull
    public static final Parcelable.Creator<SalePrice> CREATOR = new Creator();

    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¨\u0006\u0007"}, d2 = {"Lin/swiggy/android/instamart_base/product/SalePrice$Companion;", "", "<init>", "()V", "serializer", "Lkotlinx/serialization/KSerializer;", "Lin/swiggy/android/instamart_base/product/SalePrice;", "instamart-base"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final KSerializer serializer() {
            return SalePrice$$serializer.INSTANCE;
        }

        private Companion() {
        }
    }

    @Metadata(k = 3, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final class Creator implements Parcelable.Creator<SalePrice> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final SalePrice createFromParcel(Parcel parcel) {
            ArrayList arrayList;
            parcel.getClass();
            SalePriceType salePriceTypeValueOf = SalePriceType.valueOf(parcel.readString());
            double d2 = parcel.readDouble();
            String string = parcel.readString();
            int i2 = parcel.readInt();
            String string2 = parcel.readString();
            if (parcel.readInt() == 0) {
                arrayList = null;
            } else {
                int i3 = parcel.readInt();
                ArrayList arrayList2 = new ArrayList(i3);
                int iA = 0;
                while (iA != i3) {
                    iA = h.a(OfferHighlights.CREATOR, parcel, arrayList2, iA, 1);
                }
                arrayList = arrayList2;
            }
            return new SalePrice(salePriceTypeValueOf, d2, string, i2, string2, arrayList);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final SalePrice[] newArray(int i2) {
            return new SalePrice[i2];
        }
    }

    static {
        LazyThreadSafetyMode lazyThreadSafetyMode = LazyThreadSafetyMode.PUBLICATION;
        $childSerializers = new Lazy[]{LazyKt.lazy(lazyThreadSafetyMode, (Function0) new a(3)), null, null, null, null, LazyKt.lazy(lazyThreadSafetyMode, (Function0) new a(4))};
    }

    public /* synthetic */ SalePrice(int i2, SalePriceType salePriceType, double d2, String str, int i3, String str2, List list, u1 u1Var) {
        if (27 != (i2 & 27)) {
            a2.b(i2, 27, SalePrice$$serializer.INSTANCE.getDescriptor());
            throw null;
        }
        this.priceType = salePriceType;
        this.offerPrice = d2;
        if ((i2 & 4) == 0) {
            this.unitLevelPrice = "";
        } else {
            this.unitLevelPrice = str;
        }
        this.maxAllowedQuantity = i3;
        this.halfCardText = str2;
        if ((i2 & 32) == 0) {
            this.offerHighlights = null;
        } else {
            this.offerHighlights = list;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final KSerializer _childSerializers$_anonymous_() {
        SalePriceType[] salePriceTypeArrValues = SalePriceType.values();
        salePriceTypeArrValues.getClass();
        return new b0("in.swiggy.android.instamart_base.product.SalePriceType", salePriceTypeArrValues);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final /* synthetic */ KSerializer _childSerializers$_anonymous_$0() {
        return new e(OfferHighlights$$serializer.INSTANCE, 0);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ SalePrice copy$default(SalePrice salePrice, SalePriceType salePriceType, double d2, String str, int i2, String str2, List list, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            salePriceType = salePrice.priceType;
        }
        if ((i3 & 2) != 0) {
            d2 = salePrice.offerPrice;
        }
        if ((i3 & 4) != 0) {
            str = salePrice.unitLevelPrice;
        }
        if ((i3 & 8) != 0) {
            i2 = salePrice.maxAllowedQuantity;
        }
        if ((i3 & 16) != 0) {
            str2 = salePrice.halfCardText;
        }
        if ((i3 & 32) != 0) {
            list = salePrice.offerHighlights;
        }
        return salePrice.copy(salePriceType, d2, str, i2, str2, list);
    }

    public static final /* synthetic */ void write$Self$instamart_base(SalePrice self, b output, SerialDescriptor serialDesc) {
        Lazy<KSerializer>[] lazyArr = $childSerializers;
        output.C(serialDesc, 0, lazyArr[0].getF87262a(), self.priceType);
        output.E(serialDesc, 1, self.offerPrice);
        if (output.o(serialDesc) || !Intrinsics.e(self.unitLevelPrice, "")) {
            output.z(serialDesc, 2, self.unitLevelPrice);
        }
        output.u(3, self.maxAllowedQuantity, serialDesc);
        output.z(serialDesc, 4, self.halfCardText);
        if (!output.o(serialDesc) && self.offerHighlights == null) {
            return;
        }
        output.i(serialDesc, 5, lazyArr[5].getF87262a(), self.offerHighlights);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final SalePriceType getPriceType() {
        return this.priceType;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final double getOfferPrice() {
        return this.offerPrice;
    }

    @NotNull
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getUnitLevelPrice() {
        return this.unitLevelPrice;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final int getMaxAllowedQuantity() {
        return this.maxAllowedQuantity;
    }

    @NotNull
    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getHalfCardText() {
        return this.halfCardText;
    }

    public final List<OfferHighlights> component6() {
        return this.offerHighlights;
    }

    @NotNull
    public final SalePrice copy(@NotNull SalePriceType priceType, double offerPrice, @NotNull String unitLevelPrice, int maxAllowedQuantity, @NotNull String halfCardText, List<OfferHighlights> offerHighlights) {
        priceType.getClass();
        unitLevelPrice.getClass();
        halfCardText.getClass();
        return new SalePrice(priceType, offerPrice, unitLevelPrice, maxAllowedQuantity, halfCardText, offerHighlights);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof SalePrice)) {
            return false;
        }
        SalePrice salePrice = (SalePrice) other;
        return this.priceType == salePrice.priceType && Double.compare(this.offerPrice, salePrice.offerPrice) == 0 && Intrinsics.e(this.unitLevelPrice, salePrice.unitLevelPrice) && this.maxAllowedQuantity == salePrice.maxAllowedQuantity && Intrinsics.e(this.halfCardText, salePrice.halfCardText) && Intrinsics.e(this.offerHighlights, salePrice.offerHighlights);
    }

    @NotNull
    public final String getHalfCardText() {
        return this.halfCardText;
    }

    public final int getMaxAllowedQuantity() {
        return this.maxAllowedQuantity;
    }

    public final List<OfferHighlights> getOfferHighlights() {
        return this.offerHighlights;
    }

    public final double getOfferPrice() {
        return this.offerPrice;
    }

    @NotNull
    public final SalePriceType getPriceType() {
        return this.priceType;
    }

    @NotNull
    public final String getUnitLevelPrice() {
        return this.unitLevelPrice;
    }

    public int hashCode() {
        int iB = w.b(l.b(this.maxAllowedQuantity, w.b(a1.b(this.offerPrice, this.priceType.hashCode() * 31, 31), 31, this.unitLevelPrice), 31), 31, this.halfCardText);
        List<OfferHighlights> list = this.offerHighlights;
        return iB + (list == null ? 0 : list.hashCode());
    }

    @NotNull
    public String toString() {
        return "SalePrice(priceType=" + this.priceType + ", offerPrice=" + this.offerPrice + ", unitLevelPrice=" + this.unitLevelPrice + ", maxAllowedQuantity=" + this.maxAllowedQuantity + ", halfCardText=" + this.halfCardText + ", offerHighlights=" + this.offerHighlights + ")";
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(@NotNull Parcel dest, int flags) {
        dest.getClass();
        dest.writeString(this.priceType.name());
        dest.writeDouble(this.offerPrice);
        dest.writeString(this.unitLevelPrice);
        dest.writeInt(this.maxAllowedQuantity);
        dest.writeString(this.halfCardText);
        List<OfferHighlights> list = this.offerHighlights;
        if (list == null) {
            dest.writeInt(0);
            return;
        }
        Iterator itN = j4.n(dest, 1, list);
        while (itN.hasNext()) {
            ((OfferHighlights) itN.next()).writeToParcel(dest, flags);
        }
    }

    public SalePrice(@NotNull SalePriceType salePriceType, double d2, @NotNull String str, int i2, @NotNull String str2, List<OfferHighlights> list) {
        salePriceType.getClass();
        str.getClass();
        str2.getClass();
        this.priceType = salePriceType;
        this.offerPrice = d2;
        this.unitLevelPrice = str;
        this.maxAllowedQuantity = i2;
        this.halfCardText = str2;
        this.offerHighlights = list;
    }

    public /* synthetic */ SalePrice(SalePriceType salePriceType, double d2, String str, int i2, String str2, List list, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this(salePriceType, d2, (i3 & 4) != 0 ? "" : str, i2, str2, (i3 & 32) != 0 ? null : list);
    }
}
