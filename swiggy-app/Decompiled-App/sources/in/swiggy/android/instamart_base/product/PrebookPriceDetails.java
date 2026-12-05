package in.swiggy.android.instamart_base.product;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.appcompat.widget.a1;
import com.appsflyer.internal.k;
import com.newrelic.agent.android.analytics.AnalyticsAttribute;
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
@Metadata(d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0006\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0010\u0000\n\u0002\b\u000e\b\u0087\b\u0018\u0000 :2\u00020\u00012\u00020\u0002:\u0002;:B/\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\u0007\u001a\u00020\u0003\u0012\u0006\u0010\b\u001a\u00020\u0003\u0012\u0006\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u000b\u0010\fBI\b\u0010\u0012\u0006\u0010\u000e\u001a\u00020\r\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\n\u001a\u00020\t\u0012\b\u0010\u0010\u001a\u0004\u0018\u00010\u000f¢\u0006\u0004\b\u000b\u0010\u0011J'\u0010\u001a\u001a\u00020\u00172\u0006\u0010\u0012\u001a\u00020\u00002\u0006\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0016\u001a\u00020\u0015H\u0001¢\u0006\u0004\b\u0018\u0010\u0019J\r\u0010\u001b\u001a\u00020\r¢\u0006\u0004\b\u001b\u0010\u001cJ\u001d\u0010 \u001a\u00020\u00172\u0006\u0010\u001e\u001a\u00020\u001d2\u0006\u0010\u001f\u001a\u00020\r¢\u0006\u0004\b \u0010!J\u0010\u0010\"\u001a\u00020\u0003HÆ\u0003¢\u0006\u0004\b\"\u0010#J\u0010\u0010$\u001a\u00020\u0005HÆ\u0003¢\u0006\u0004\b$\u0010%J\u0010\u0010&\u001a\u00020\u0003HÆ\u0003¢\u0006\u0004\b&\u0010#J\u0010\u0010'\u001a\u00020\u0003HÆ\u0003¢\u0006\u0004\b'\u0010#J\u0010\u0010(\u001a\u00020\tHÆ\u0003¢\u0006\u0004\b(\u0010)JB\u0010*\u001a\u00020\u00002\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\u0007\u001a\u00020\u00032\b\b\u0002\u0010\b\u001a\u00020\u00032\b\b\u0002\u0010\n\u001a\u00020\tHÆ\u0001¢\u0006\u0004\b*\u0010+J\u0010\u0010,\u001a\u00020\u0003HÖ\u0001¢\u0006\u0004\b,\u0010#J\u0010\u0010-\u001a\u00020\rHÖ\u0001¢\u0006\u0004\b-\u0010\u001cJ\u001a\u00100\u001a\u00020\t2\b\u0010/\u001a\u0004\u0018\u00010.HÖ\u0003¢\u0006\u0004\b0\u00101R\u0017\u0010\u0004\u001a\u00020\u00038\u0006¢\u0006\f\n\u0004\b\u0004\u00102\u001a\u0004\b3\u0010#R\u0017\u0010\u0006\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b\u0006\u00104\u001a\u0004\b5\u0010%R\u0017\u0010\u0007\u001a\u00020\u00038\u0006¢\u0006\f\n\u0004\b\u0007\u00102\u001a\u0004\b6\u0010#R\u0017\u0010\b\u001a\u00020\u00038\u0006¢\u0006\f\n\u0004\b\b\u00102\u001a\u0004\b7\u0010#R\u0017\u0010\n\u001a\u00020\t8\u0006¢\u0006\f\n\u0004\b\n\u00108\u001a\u0004\b9\u0010)¨\u0006<"}, d2 = {"Lin/swiggy/android/instamart_base/product/PrebookPriceDetails;", "Ljava/io/Serializable;", "Landroid/os/Parcelable;", "", AnalyticsAttribute.APP_EXIT_DESCRIPTION_ATTRIBUTE, "", "price", "priceTextColor", "priceTextStyle", "", "strikeThrough", "<init>", "(Ljava/lang/String;DLjava/lang/String;Ljava/lang/String;Z)V", "", "seen0", "Lkotlinx/serialization/internal/u1;", "serializationConstructorMarker", "(ILjava/lang/String;DLjava/lang/String;Ljava/lang/String;ZLkotlinx/serialization/internal/u1;)V", "self", "Lkotlinx/serialization/encoding/b;", "output", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "serialDesc", "", "write$Self$instamart_base", "(Lin/swiggy/android/instamart_base/product/PrebookPriceDetails;Lkotlinx/serialization/encoding/b;Lkotlinx/serialization/descriptors/SerialDescriptor;)V", "write$Self", "describeContents", "()I", "Landroid/os/Parcel;", "dest", "flags", "writeToParcel", "(Landroid/os/Parcel;I)V", "component1", "()Ljava/lang/String;", "component2", "()D", "component3", "component4", "component5", "()Z", "copy", "(Ljava/lang/String;DLjava/lang/String;Ljava/lang/String;Z)Lin/swiggy/android/instamart_base/product/PrebookPriceDetails;", "toString", "hashCode", "", "other", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "getDescription", "D", "getPrice", "getPriceTextColor", "getPriceTextStyle", "Z", "getStrikeThrough", "Companion", "$serializer", "instamart-base"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
@g
public final /* data */ class PrebookPriceDetails implements Serializable, Parcelable {

    @NotNull
    private final String description;
    private final double price;

    @NotNull
    private final String priceTextColor;

    @NotNull
    private final String priceTextStyle;
    private final boolean strikeThrough;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    @NotNull
    public static final Parcelable.Creator<PrebookPriceDetails> CREATOR = new Creator();

    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¨\u0006\u0007"}, d2 = {"Lin/swiggy/android/instamart_base/product/PrebookPriceDetails$Companion;", "", "<init>", "()V", "serializer", "Lkotlinx/serialization/KSerializer;", "Lin/swiggy/android/instamart_base/product/PrebookPriceDetails;", "instamart-base"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final KSerializer serializer() {
            return PrebookPriceDetails$$serializer.INSTANCE;
        }

        private Companion() {
        }
    }

    @Metadata(k = 3, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final class Creator implements Parcelable.Creator<PrebookPriceDetails> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final PrebookPriceDetails createFromParcel(Parcel parcel) {
            parcel.getClass();
            return new PrebookPriceDetails(parcel.readString(), parcel.readDouble(), parcel.readString(), parcel.readString(), parcel.readInt() != 0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final PrebookPriceDetails[] newArray(int i2) {
            return new PrebookPriceDetails[i2];
        }
    }

    public /* synthetic */ PrebookPriceDetails(int i2, String str, double d2, String str2, String str3, boolean z, u1 u1Var) {
        if (31 != (i2 & 31)) {
            a2.b(i2, 31, PrebookPriceDetails$$serializer.INSTANCE.getDescriptor());
            throw null;
        }
        this.description = str;
        this.price = d2;
        this.priceTextColor = str2;
        this.priceTextStyle = str3;
        this.strikeThrough = z;
    }

    public static /* synthetic */ PrebookPriceDetails copy$default(PrebookPriceDetails prebookPriceDetails, String str, double d2, String str2, String str3, boolean z, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = prebookPriceDetails.description;
        }
        if ((i2 & 2) != 0) {
            d2 = prebookPriceDetails.price;
        }
        if ((i2 & 4) != 0) {
            str2 = prebookPriceDetails.priceTextColor;
        }
        if ((i2 & 8) != 0) {
            str3 = prebookPriceDetails.priceTextStyle;
        }
        if ((i2 & 16) != 0) {
            z = prebookPriceDetails.strikeThrough;
        }
        boolean z2 = z;
        String str4 = str2;
        return prebookPriceDetails.copy(str, d2, str4, str3, z2);
    }

    public static final /* synthetic */ void write$Self$instamart_base(PrebookPriceDetails self, b output, SerialDescriptor serialDesc) {
        output.z(serialDesc, 0, self.description);
        output.E(serialDesc, 1, self.price);
        output.z(serialDesc, 2, self.priceTextColor);
        output.z(serialDesc, 3, self.priceTextStyle);
        output.y(serialDesc, 4, self.strikeThrough);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getDescription() {
        return this.description;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final double getPrice() {
        return this.price;
    }

    @NotNull
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getPriceTextColor() {
        return this.priceTextColor;
    }

    @NotNull
    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getPriceTextStyle() {
        return this.priceTextStyle;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final boolean getStrikeThrough() {
        return this.strikeThrough;
    }

    @NotNull
    public final PrebookPriceDetails copy(@NotNull String description, double price, @NotNull String priceTextColor, @NotNull String priceTextStyle, boolean strikeThrough) {
        description.getClass();
        priceTextColor.getClass();
        priceTextStyle.getClass();
        return new PrebookPriceDetails(description, price, priceTextColor, priceTextStyle, strikeThrough);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PrebookPriceDetails)) {
            return false;
        }
        PrebookPriceDetails prebookPriceDetails = (PrebookPriceDetails) other;
        return Intrinsics.e(this.description, prebookPriceDetails.description) && Double.compare(this.price, prebookPriceDetails.price) == 0 && Intrinsics.e(this.priceTextColor, prebookPriceDetails.priceTextColor) && Intrinsics.e(this.priceTextStyle, prebookPriceDetails.priceTextStyle) && this.strikeThrough == prebookPriceDetails.strikeThrough;
    }

    @NotNull
    public final String getDescription() {
        return this.description;
    }

    public final double getPrice() {
        return this.price;
    }

    @NotNull
    public final String getPriceTextColor() {
        return this.priceTextColor;
    }

    @NotNull
    public final String getPriceTextStyle() {
        return this.priceTextStyle;
    }

    public final boolean getStrikeThrough() {
        return this.strikeThrough;
    }

    public int hashCode() {
        return Boolean.hashCode(this.strikeThrough) + w.b(w.b(a1.b(this.price, this.description.hashCode() * 31, 31), 31, this.priceTextColor), 31, this.priceTextStyle);
    }

    @NotNull
    public String toString() {
        String str = this.description;
        double d2 = this.price;
        String str2 = this.priceTextColor;
        String str3 = this.priceTextStyle;
        boolean z = this.strikeThrough;
        StringBuilder sbL = k.l("PrebookPriceDetails(description=", str, d2, ", price=");
        androidx.compose.ui.unit.a.z(sbL, ", priceTextColor=", str2, ", priceTextStyle=", str3);
        return com.airbnb.lottie.compose.a.q(sbL, ", strikeThrough=", z, ")");
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(@NotNull Parcel dest, int flags) {
        dest.getClass();
        dest.writeString(this.description);
        dest.writeDouble(this.price);
        dest.writeString(this.priceTextColor);
        dest.writeString(this.priceTextStyle);
        dest.writeInt(this.strikeThrough ? 1 : 0);
    }

    public PrebookPriceDetails(@NotNull String str, double d2, @NotNull String str2, @NotNull String str3, boolean z) {
        androidx.compose.ui.unit.a.u(str, str2, str3);
        this.description = str;
        this.price = d2;
        this.priceTextColor = str2;
        this.priceTextStyle = str3;
        this.strikeThrough = z;
    }
}
