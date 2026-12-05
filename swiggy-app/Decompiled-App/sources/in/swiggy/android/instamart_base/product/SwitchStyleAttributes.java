package in.swiggy.android.instamart_base.product;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.camera.camera2.internal.l;
import java.io.Serializable;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.b;
import kotlinx.serialization.g;
import kotlinx.serialization.internal.u1;
import kotlinx.serialization.internal.z1;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u0000 ,2\u00020\u00012\u00020\u0002:\u0002-,B\u001f\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0006\u0010\u0007B/\b\u0010\u0012\u0006\u0010\t\u001a\u00020\b\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\n¢\u0006\u0004\b\u0006\u0010\fJ'\u0010\u0015\u001a\u00020\u00122\u0006\u0010\r\u001a\u00020\u00002\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0011\u001a\u00020\u0010H\u0001¢\u0006\u0004\b\u0013\u0010\u0014J\r\u0010\u0016\u001a\u00020\b¢\u0006\u0004\b\u0016\u0010\u0017J\u001d\u0010\u001b\u001a\u00020\u00122\u0006\u0010\u0019\u001a\u00020\u00182\u0006\u0010\u001a\u001a\u00020\b¢\u0006\u0004\b\u001b\u0010\u001cJ\u0012\u0010\u001d\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0004\b\u001d\u0010\u001eJ\u0012\u0010\u001f\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0004\b\u001f\u0010\u001eJ(\u0010 \u001a\u00020\u00002\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0003HÆ\u0001¢\u0006\u0004\b \u0010!J\u0010\u0010\"\u001a\u00020\u0003HÖ\u0001¢\u0006\u0004\b\"\u0010\u001eJ\u0010\u0010#\u001a\u00020\bHÖ\u0001¢\u0006\u0004\b#\u0010\u0017J\u001a\u0010'\u001a\u00020&2\b\u0010%\u001a\u0004\u0018\u00010$HÖ\u0003¢\u0006\u0004\b'\u0010(R\u0019\u0010\u0004\u001a\u0004\u0018\u00010\u00038\u0006¢\u0006\f\n\u0004\b\u0004\u0010)\u001a\u0004\b*\u0010\u001eR\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00038\u0006¢\u0006\f\n\u0004\b\u0005\u0010)\u001a\u0004\b+\u0010\u001e¨\u0006."}, d2 = {"Lin/swiggy/android/instamart_base/product/SwitchStyleAttributes;", "Ljava/io/Serializable;", "Landroid/os/Parcelable;", "", "borderColor", "offerPriceColor", "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "", "seen0", "Lkotlinx/serialization/internal/u1;", "serializationConstructorMarker", "(ILjava/lang/String;Ljava/lang/String;Lkotlinx/serialization/internal/u1;)V", "self", "Lkotlinx/serialization/encoding/b;", "output", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "serialDesc", "", "write$Self$instamart_base", "(Lin/swiggy/android/instamart_base/product/SwitchStyleAttributes;Lkotlinx/serialization/encoding/b;Lkotlinx/serialization/descriptors/SerialDescriptor;)V", "write$Self", "describeContents", "()I", "Landroid/os/Parcel;", "dest", "flags", "writeToParcel", "(Landroid/os/Parcel;I)V", "component1", "()Ljava/lang/String;", "component2", "copy", "(Ljava/lang/String;Ljava/lang/String;)Lin/swiggy/android/instamart_base/product/SwitchStyleAttributes;", "toString", "hashCode", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "getBorderColor", "getOfferPriceColor", "Companion", "$serializer", "instamart-base"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
@g
public final /* data */ class SwitchStyleAttributes implements Serializable, Parcelable {
    private final String borderColor;
    private final String offerPriceColor;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    @NotNull
    public static final Parcelable.Creator<SwitchStyleAttributes> CREATOR = new Creator();

    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¨\u0006\u0007"}, d2 = {"Lin/swiggy/android/instamart_base/product/SwitchStyleAttributes$Companion;", "", "<init>", "()V", "serializer", "Lkotlinx/serialization/KSerializer;", "Lin/swiggy/android/instamart_base/product/SwitchStyleAttributes;", "instamart-base"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final KSerializer serializer() {
            return SwitchStyleAttributes$$serializer.INSTANCE;
        }

        private Companion() {
        }
    }

    @Metadata(k = 3, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final class Creator implements Parcelable.Creator<SwitchStyleAttributes> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final SwitchStyleAttributes createFromParcel(Parcel parcel) {
            parcel.getClass();
            return new SwitchStyleAttributes(parcel.readString(), parcel.readString());
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final SwitchStyleAttributes[] newArray(int i2) {
            return new SwitchStyleAttributes[i2];
        }
    }

    public /* synthetic */ SwitchStyleAttributes(int i2, String str, String str2, u1 u1Var) {
        if ((i2 & 1) == 0) {
            this.borderColor = null;
        } else {
            this.borderColor = str;
        }
        if ((i2 & 2) == 0) {
            this.offerPriceColor = null;
        } else {
            this.offerPriceColor = str2;
        }
    }

    public static /* synthetic */ SwitchStyleAttributes copy$default(SwitchStyleAttributes switchStyleAttributes, String str, String str2, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = switchStyleAttributes.borderColor;
        }
        if ((i2 & 2) != 0) {
            str2 = switchStyleAttributes.offerPriceColor;
        }
        return switchStyleAttributes.copy(str, str2);
    }

    public static final /* synthetic */ void write$Self$instamart_base(SwitchStyleAttributes self, b output, SerialDescriptor serialDesc) {
        if (output.o(serialDesc) || self.borderColor != null) {
            output.i(serialDesc, 0, z1.f88597a, self.borderColor);
        }
        if (!output.o(serialDesc) && self.offerPriceColor == null) {
            return;
        }
        output.i(serialDesc, 1, z1.f88597a, self.offerPriceColor);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getBorderColor() {
        return this.borderColor;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getOfferPriceColor() {
        return this.offerPriceColor;
    }

    @NotNull
    public final SwitchStyleAttributes copy(String borderColor, String offerPriceColor) {
        return new SwitchStyleAttributes(borderColor, offerPriceColor);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof SwitchStyleAttributes)) {
            return false;
        }
        SwitchStyleAttributes switchStyleAttributes = (SwitchStyleAttributes) other;
        return Intrinsics.e(this.borderColor, switchStyleAttributes.borderColor) && Intrinsics.e(this.offerPriceColor, switchStyleAttributes.offerPriceColor);
    }

    public final String getBorderColor() {
        return this.borderColor;
    }

    public final String getOfferPriceColor() {
        return this.offerPriceColor;
    }

    public int hashCode() {
        String str = this.borderColor;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.offerPriceColor;
        return iHashCode + (str2 != null ? str2.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return l.q("SwitchStyleAttributes(borderColor=", this.borderColor, ", offerPriceColor=", this.offerPriceColor, ")");
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(@NotNull Parcel dest, int flags) {
        dest.getClass();
        dest.writeString(this.borderColor);
        dest.writeString(this.offerPriceColor);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public SwitchStyleAttributes() {
        this((String) null, (String) (0 == true ? 1 : 0), 3, (DefaultConstructorMarker) (0 == true ? 1 : 0));
    }

    public SwitchStyleAttributes(String str, String str2) {
        this.borderColor = str;
        this.offerPriceColor = str2;
    }

    public /* synthetic */ SwitchStyleAttributes(String str, String str2, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? null : str, (i2 & 2) != 0 ? null : str2);
    }
}
