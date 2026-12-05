package in.swiggy.android.instamart_base.product;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.appcompat.widget.a1;
import androidx.camera.camera2.internal.l;
import com.google.firebase.analytics.FirebaseAnalytics;
import com.swiggy.gandalf.widgets.v2.h;
import defpackage.w;
import in.swiggy.android.dagger.j4;
import in.swiggy.android.instamart.config.s;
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
import kotlinx.serialization.internal.e;
import kotlinx.serialization.internal.u1;
import kotlinx.serialization.internal.z1;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000Z\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\r\b\u0087\b\u0018\u0000 :2\u00020\u00012\u00020\u0002:\u0002;:B?\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\b\b\u0002\u0010\b\u001a\u00020\u0006\u0012\u0010\b\u0002\u0010\u000b\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\t¢\u0006\u0004\b\f\u0010\rBO\b\u0010\u0012\u0006\u0010\u000e\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0006\u0012\u000e\u0010\u000b\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\t\u0012\b\u0010\u0010\u001a\u0004\u0018\u00010\u000f¢\u0006\u0004\b\f\u0010\u0011J'\u0010\u001a\u001a\u00020\u00172\u0006\u0010\u0012\u001a\u00020\u00002\u0006\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0016\u001a\u00020\u0015H\u0001¢\u0006\u0004\b\u0018\u0010\u0019J\r\u0010\u001b\u001a\u00020\u0003¢\u0006\u0004\b\u001b\u0010\u001cJ\u001d\u0010 \u001a\u00020\u00172\u0006\u0010\u001e\u001a\u00020\u001d2\u0006\u0010\u001f\u001a\u00020\u0003¢\u0006\u0004\b \u0010!J\u0010\u0010\"\u001a\u00020\u0003HÆ\u0003¢\u0006\u0004\b\"\u0010\u001cJ\u0010\u0010#\u001a\u00020\u0003HÆ\u0003¢\u0006\u0004\b#\u0010\u001cJ\u0012\u0010$\u001a\u0004\u0018\u00010\u0006HÆ\u0003¢\u0006\u0004\b$\u0010%J\u0010\u0010&\u001a\u00020\u0006HÆ\u0003¢\u0006\u0004\b&\u0010%J\u0018\u0010'\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\tHÆ\u0003¢\u0006\u0004\b'\u0010(JL\u0010)\u001a\u00020\u00002\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00062\b\b\u0002\u0010\b\u001a\u00020\u00062\u0010\b\u0002\u0010\u000b\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\tHÆ\u0001¢\u0006\u0004\b)\u0010*J\u0010\u0010+\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b+\u0010%J\u0010\u0010,\u001a\u00020\u0003HÖ\u0001¢\u0006\u0004\b,\u0010\u001cJ\u001a\u00100\u001a\u00020/2\b\u0010.\u001a\u0004\u0018\u00010-HÖ\u0003¢\u0006\u0004\b0\u00101R\u0017\u0010\u0004\u001a\u00020\u00038\u0006¢\u0006\f\n\u0004\b\u0004\u00102\u001a\u0004\b3\u0010\u001cR\u0017\u0010\u0005\u001a\u00020\u00038\u0006¢\u0006\f\n\u0004\b\u0005\u00102\u001a\u0004\b4\u0010\u001cR\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b\u0007\u00105\u001a\u0004\b6\u0010%R\u0017\u0010\b\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\b\u00105\u001a\u0004\b7\u0010%R\u001f\u0010\u000b\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\t8\u0006¢\u0006\f\n\u0004\b\u000b\u00108\u001a\u0004\b9\u0010(¨\u0006<"}, d2 = {"Lin/swiggy/android/instamart_base/product/MaxSaverPrice;", "Ljava/io/Serializable;", "Landroid/os/Parcelable;", "", "price", "mov", "", FirebaseAnalytics.Param.DISCOUNT, "pricePerUnit", "", "Lin/swiggy/android/instamart_base/product/OfferHighlights;", "offerHighlights", "<init>", "(IILjava/lang/String;Ljava/lang/String;Ljava/util/List;)V", "seen0", "Lkotlinx/serialization/internal/u1;", "serializationConstructorMarker", "(IIILjava/lang/String;Ljava/lang/String;Ljava/util/List;Lkotlinx/serialization/internal/u1;)V", "self", "Lkotlinx/serialization/encoding/b;", "output", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "serialDesc", "", "write$Self$instamart_base", "(Lin/swiggy/android/instamart_base/product/MaxSaverPrice;Lkotlinx/serialization/encoding/b;Lkotlinx/serialization/descriptors/SerialDescriptor;)V", "write$Self", "describeContents", "()I", "Landroid/os/Parcel;", "dest", "flags", "writeToParcel", "(Landroid/os/Parcel;I)V", "component1", "component2", "component3", "()Ljava/lang/String;", "component4", "component5", "()Ljava/util/List;", "copy", "(IILjava/lang/String;Ljava/lang/String;Ljava/util/List;)Lin/swiggy/android/instamart_base/product/MaxSaverPrice;", "toString", "hashCode", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "I", "getPrice", "getMov", "Ljava/lang/String;", "getDiscount", "getPricePerUnit", "Ljava/util/List;", "getOfferHighlights", "Companion", "$serializer", "instamart-base"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
@g
public final /* data */ class MaxSaverPrice implements Serializable, Parcelable {
    private final String discount;
    private final int mov;
    private final List<OfferHighlights> offerHighlights;
    private final int price;

    @NotNull
    private final String pricePerUnit;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    @NotNull
    public static final Parcelable.Creator<MaxSaverPrice> CREATOR = new Creator();

    @NotNull
    private static final Lazy<KSerializer>[] $childSerializers = {null, null, null, null, LazyKt.lazy(LazyThreadSafetyMode.PUBLICATION, (Function0) new s(26))};

    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¨\u0006\u0007"}, d2 = {"Lin/swiggy/android/instamart_base/product/MaxSaverPrice$Companion;", "", "<init>", "()V", "serializer", "Lkotlinx/serialization/KSerializer;", "Lin/swiggy/android/instamart_base/product/MaxSaverPrice;", "instamart-base"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final KSerializer serializer() {
            return MaxSaverPrice$$serializer.INSTANCE;
        }

        private Companion() {
        }
    }

    @Metadata(k = 3, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final class Creator implements Parcelable.Creator<MaxSaverPrice> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final MaxSaverPrice createFromParcel(Parcel parcel) {
            ArrayList arrayList;
            parcel.getClass();
            int i2 = parcel.readInt();
            int i3 = parcel.readInt();
            String string = parcel.readString();
            String string2 = parcel.readString();
            if (parcel.readInt() == 0) {
                arrayList = null;
            } else {
                int i4 = parcel.readInt();
                ArrayList arrayList2 = new ArrayList(i4);
                int iA = 0;
                while (iA != i4) {
                    iA = h.a(OfferHighlights.CREATOR, parcel, arrayList2, iA, 1);
                }
                arrayList = arrayList2;
            }
            return new MaxSaverPrice(i2, i3, string, string2, arrayList);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final MaxSaverPrice[] newArray(int i2) {
            return new MaxSaverPrice[i2];
        }
    }

    public /* synthetic */ MaxSaverPrice(int i2, int i3, int i4, String str, String str2, List list, u1 u1Var) {
        if (3 != (i2 & 3)) {
            a2.b(i2, 3, MaxSaverPrice$$serializer.INSTANCE.getDescriptor());
            throw null;
        }
        this.price = i3;
        this.mov = i4;
        if ((i2 & 4) == 0) {
            this.discount = null;
        } else {
            this.discount = str;
        }
        if ((i2 & 8) == 0) {
            this.pricePerUnit = "";
        } else {
            this.pricePerUnit = str2;
        }
        if ((i2 & 16) == 0) {
            this.offerHighlights = null;
        } else {
            this.offerHighlights = list;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final /* synthetic */ KSerializer _childSerializers$_anonymous_() {
        return new e(OfferHighlights$$serializer.INSTANCE, 0);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ MaxSaverPrice copy$default(MaxSaverPrice maxSaverPrice, int i2, int i3, String str, String str2, List list, int i4, Object obj) {
        if ((i4 & 1) != 0) {
            i2 = maxSaverPrice.price;
        }
        if ((i4 & 2) != 0) {
            i3 = maxSaverPrice.mov;
        }
        if ((i4 & 4) != 0) {
            str = maxSaverPrice.discount;
        }
        if ((i4 & 8) != 0) {
            str2 = maxSaverPrice.pricePerUnit;
        }
        if ((i4 & 16) != 0) {
            list = maxSaverPrice.offerHighlights;
        }
        List list2 = list;
        String str3 = str;
        return maxSaverPrice.copy(i2, i3, str3, str2, list2);
    }

    public static final /* synthetic */ void write$Self$instamart_base(MaxSaverPrice self, b output, SerialDescriptor serialDesc) {
        Lazy<KSerializer>[] lazyArr = $childSerializers;
        output.u(0, self.price, serialDesc);
        output.u(1, self.mov, serialDesc);
        if (output.o(serialDesc) || self.discount != null) {
            output.i(serialDesc, 2, z1.f88597a, self.discount);
        }
        if (output.o(serialDesc) || !Intrinsics.e(self.pricePerUnit, "")) {
            output.z(serialDesc, 3, self.pricePerUnit);
        }
        if (!output.o(serialDesc) && self.offerHighlights == null) {
            return;
        }
        output.i(serialDesc, 4, lazyArr[4].getF87262a(), self.offerHighlights);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final int getPrice() {
        return this.price;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final int getMov() {
        return this.mov;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getDiscount() {
        return this.discount;
    }

    @NotNull
    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getPricePerUnit() {
        return this.pricePerUnit;
    }

    public final List<OfferHighlights> component5() {
        return this.offerHighlights;
    }

    @NotNull
    public final MaxSaverPrice copy(int price, int mov, String discount, @NotNull String pricePerUnit, List<OfferHighlights> offerHighlights) {
        pricePerUnit.getClass();
        return new MaxSaverPrice(price, mov, discount, pricePerUnit, offerHighlights);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof MaxSaverPrice)) {
            return false;
        }
        MaxSaverPrice maxSaverPrice = (MaxSaverPrice) other;
        return this.price == maxSaverPrice.price && this.mov == maxSaverPrice.mov && Intrinsics.e(this.discount, maxSaverPrice.discount) && Intrinsics.e(this.pricePerUnit, maxSaverPrice.pricePerUnit) && Intrinsics.e(this.offerHighlights, maxSaverPrice.offerHighlights);
    }

    public final String getDiscount() {
        return this.discount;
    }

    public final int getMov() {
        return this.mov;
    }

    public final List<OfferHighlights> getOfferHighlights() {
        return this.offerHighlights;
    }

    public final int getPrice() {
        return this.price;
    }

    @NotNull
    public final String getPricePerUnit() {
        return this.pricePerUnit;
    }

    public int hashCode() {
        int iB = l.b(this.mov, Integer.hashCode(this.price) * 31, 31);
        String str = this.discount;
        int iB2 = w.b((iB + (str == null ? 0 : str.hashCode())) * 31, 31, this.pricePerUnit);
        List<OfferHighlights> list = this.offerHighlights;
        return iB2 + (list != null ? list.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        int i2 = this.price;
        int i3 = this.mov;
        String str = this.discount;
        String str2 = this.pricePerUnit;
        List<OfferHighlights> list = this.offerHighlights;
        StringBuilder sbU = w.u("MaxSaverPrice(price=", ", mov=", i2, i3, ", discount=");
        androidx.compose.ui.unit.a.z(sbU, str, ", pricePerUnit=", str2, ", offerHighlights=");
        return a1.m(sbU, list, ")");
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(@NotNull Parcel dest, int flags) {
        dest.getClass();
        dest.writeInt(this.price);
        dest.writeInt(this.mov);
        dest.writeString(this.discount);
        dest.writeString(this.pricePerUnit);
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

    public MaxSaverPrice(int i2, int i3, String str, @NotNull String str2, List<OfferHighlights> list) {
        str2.getClass();
        this.price = i2;
        this.mov = i3;
        this.discount = str;
        this.pricePerUnit = str2;
        this.offerHighlights = list;
    }

    public /* synthetic */ MaxSaverPrice(int i2, int i3, String str, String str2, List list, int i4, DefaultConstructorMarker defaultConstructorMarker) {
        this(i2, i3, (i4 & 4) != 0 ? null : str, (i4 & 8) != 0 ? "" : str2, (i4 & 16) != 0 ? null : list);
    }
}
