package in.swiggy.android.instamart_base.product;

import android.os.Parcel;
import android.os.Parcelable;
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
@Metadata(d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\t\b\u0087\b\u0018\u0000 -2\u00020\u00012\u00020\u0002:\u0002.-B\u0017\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bB-\b\u0010\u0012\u0006\u0010\t\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\n¢\u0006\u0004\b\u0007\u0010\fJ'\u0010\u0015\u001a\u00020\u00122\u0006\u0010\r\u001a\u00020\u00002\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0011\u001a\u00020\u0010H\u0001¢\u0006\u0004\b\u0013\u0010\u0014J\r\u0010\u0016\u001a\u00020\u0003¢\u0006\u0004\b\u0016\u0010\u0017J\u001d\u0010\u001b\u001a\u00020\u00122\u0006\u0010\u0019\u001a\u00020\u00182\u0006\u0010\u001a\u001a\u00020\u0003¢\u0006\u0004\b\u001b\u0010\u001cJ\u0010\u0010\u001d\u001a\u00020\u0003HÆ\u0003¢\u0006\u0004\b\u001d\u0010\u0017J\u0010\u0010\u001e\u001a\u00020\u0005HÆ\u0003¢\u0006\u0004\b\u001e\u0010\u001fJ$\u0010 \u001a\u00020\u00002\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u0005HÆ\u0001¢\u0006\u0004\b \u0010!J\u0010\u0010\"\u001a\u00020\u0005HÖ\u0001¢\u0006\u0004\b\"\u0010\u001fJ\u0010\u0010#\u001a\u00020\u0003HÖ\u0001¢\u0006\u0004\b#\u0010\u0017J\u001a\u0010'\u001a\u00020&2\b\u0010%\u001a\u0004\u0018\u00010$HÖ\u0003¢\u0006\u0004\b'\u0010(R\u0017\u0010\u0004\u001a\u00020\u00038\u0006¢\u0006\f\n\u0004\b\u0004\u0010)\u001a\u0004\b*\u0010\u0017R\u0017\u0010\u0006\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b\u0006\u0010+\u001a\u0004\b,\u0010\u001f¨\u0006/"}, d2 = {"Lin/swiggy/android/instamart_base/product/CartConstraintsInfo;", "Ljava/io/Serializable;", "Landroid/os/Parcelable;", "", "maxAllowedQuantity", "", "quantityBreachMessage", "<init>", "(ILjava/lang/String;)V", "seen0", "Lkotlinx/serialization/internal/u1;", "serializationConstructorMarker", "(IILjava/lang/String;Lkotlinx/serialization/internal/u1;)V", "self", "Lkotlinx/serialization/encoding/b;", "output", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "serialDesc", "", "write$Self$instamart_base", "(Lin/swiggy/android/instamart_base/product/CartConstraintsInfo;Lkotlinx/serialization/encoding/b;Lkotlinx/serialization/descriptors/SerialDescriptor;)V", "write$Self", "describeContents", "()I", "Landroid/os/Parcel;", "dest", "flags", "writeToParcel", "(Landroid/os/Parcel;I)V", "component1", "component2", "()Ljava/lang/String;", "copy", "(ILjava/lang/String;)Lin/swiggy/android/instamart_base/product/CartConstraintsInfo;", "toString", "hashCode", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "I", "getMaxAllowedQuantity", "Ljava/lang/String;", "getQuantityBreachMessage", "Companion", "$serializer", "instamart-base"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
@g
public final /* data */ class CartConstraintsInfo implements Serializable, Parcelable {
    private final int maxAllowedQuantity;

    @NotNull
    private final String quantityBreachMessage;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    @NotNull
    public static final Parcelable.Creator<CartConstraintsInfo> CREATOR = new Creator();

    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¨\u0006\u0007"}, d2 = {"Lin/swiggy/android/instamart_base/product/CartConstraintsInfo$Companion;", "", "<init>", "()V", "serializer", "Lkotlinx/serialization/KSerializer;", "Lin/swiggy/android/instamart_base/product/CartConstraintsInfo;", "instamart-base"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final KSerializer serializer() {
            return CartConstraintsInfo$$serializer.INSTANCE;
        }

        private Companion() {
        }
    }

    @Metadata(k = 3, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final class Creator implements Parcelable.Creator<CartConstraintsInfo> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final CartConstraintsInfo createFromParcel(Parcel parcel) {
            parcel.getClass();
            return new CartConstraintsInfo(parcel.readInt(), parcel.readString());
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final CartConstraintsInfo[] newArray(int i2) {
            return new CartConstraintsInfo[i2];
        }
    }

    public /* synthetic */ CartConstraintsInfo(int i2, int i3, String str, u1 u1Var) {
        if (3 != (i2 & 3)) {
            a2.b(i2, 3, CartConstraintsInfo$$serializer.INSTANCE.getDescriptor());
            throw null;
        }
        this.maxAllowedQuantity = i3;
        this.quantityBreachMessage = str;
    }

    public static /* synthetic */ CartConstraintsInfo copy$default(CartConstraintsInfo cartConstraintsInfo, int i2, String str, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            i2 = cartConstraintsInfo.maxAllowedQuantity;
        }
        if ((i3 & 2) != 0) {
            str = cartConstraintsInfo.quantityBreachMessage;
        }
        return cartConstraintsInfo.copy(i2, str);
    }

    public static final /* synthetic */ void write$Self$instamart_base(CartConstraintsInfo self, b output, SerialDescriptor serialDesc) {
        output.u(0, self.maxAllowedQuantity, serialDesc);
        output.z(serialDesc, 1, self.quantityBreachMessage);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final int getMaxAllowedQuantity() {
        return this.maxAllowedQuantity;
    }

    @NotNull
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getQuantityBreachMessage() {
        return this.quantityBreachMessage;
    }

    @NotNull
    public final CartConstraintsInfo copy(int maxAllowedQuantity, @NotNull String quantityBreachMessage) {
        quantityBreachMessage.getClass();
        return new CartConstraintsInfo(maxAllowedQuantity, quantityBreachMessage);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof CartConstraintsInfo)) {
            return false;
        }
        CartConstraintsInfo cartConstraintsInfo = (CartConstraintsInfo) other;
        return this.maxAllowedQuantity == cartConstraintsInfo.maxAllowedQuantity && Intrinsics.e(this.quantityBreachMessage, cartConstraintsInfo.quantityBreachMessage);
    }

    public final int getMaxAllowedQuantity() {
        return this.maxAllowedQuantity;
    }

    @NotNull
    public final String getQuantityBreachMessage() {
        return this.quantityBreachMessage;
    }

    public int hashCode() {
        return this.quantityBreachMessage.hashCode() + (Integer.hashCode(this.maxAllowedQuantity) * 31);
    }

    @NotNull
    public String toString() {
        return com.airbnb.lottie.compose.a.k(this.maxAllowedQuantity, "CartConstraintsInfo(maxAllowedQuantity=", ", quantityBreachMessage=", this.quantityBreachMessage, ")");
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(@NotNull Parcel dest, int flags) {
        dest.getClass();
        dest.writeInt(this.maxAllowedQuantity);
        dest.writeString(this.quantityBreachMessage);
    }

    public CartConstraintsInfo(int i2, @NotNull String str) {
        str.getClass();
        this.maxAllowedQuantity = i2;
        this.quantityBreachMessage = str;
    }
}
