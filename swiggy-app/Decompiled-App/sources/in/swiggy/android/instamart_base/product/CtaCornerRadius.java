package in.swiggy.android.instamart_base.product;

import android.os.Parcel;
import android.os.Parcelable;
import in.swiggy.android.dagger.n0;
import java.io.Serializable;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.b;
import kotlinx.serialization.g;
import kotlinx.serialization.internal.e0;
import kotlinx.serialization.internal.u1;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0002\b\u0006\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\n\b\u0087\b\u0018\u0000 42\u00020\u00012\u00020\u0002:\u000254B7\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\b\u0010\tBC\b\u0010\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\r\u001a\u0004\u0018\u00010\f¢\u0006\u0004\b\b\u0010\u000eJ'\u0010\u0017\u001a\u00020\u00142\u0006\u0010\u000f\u001a\u00020\u00002\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0013\u001a\u00020\u0012H\u0001¢\u0006\u0004\b\u0015\u0010\u0016J\r\u0010\u0018\u001a\u00020\n¢\u0006\u0004\b\u0018\u0010\u0019J\u001d\u0010\u001d\u001a\u00020\u00142\u0006\u0010\u001b\u001a\u00020\u001a2\u0006\u0010\u001c\u001a\u00020\n¢\u0006\u0004\b\u001d\u0010\u001eJ\u0012\u0010\u001f\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0004\b\u001f\u0010 J\u0012\u0010!\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0004\b!\u0010 J\u0012\u0010\"\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0004\b\"\u0010 J\u0012\u0010#\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0004\b#\u0010 J@\u0010$\u001a\u00020\u00002\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0003HÆ\u0001¢\u0006\u0004\b$\u0010%J\u0010\u0010'\u001a\u00020&HÖ\u0001¢\u0006\u0004\b'\u0010(J\u0010\u0010)\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b)\u0010\u0019J\u001a\u0010-\u001a\u00020,2\b\u0010+\u001a\u0004\u0018\u00010*HÖ\u0003¢\u0006\u0004\b-\u0010.R\u0019\u0010\u0004\u001a\u0004\u0018\u00010\u00038\u0006¢\u0006\f\n\u0004\b\u0004\u0010/\u001a\u0004\b0\u0010 R\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00038\u0006¢\u0006\f\n\u0004\b\u0005\u0010/\u001a\u0004\b1\u0010 R\u0019\u0010\u0006\u001a\u0004\u0018\u00010\u00038\u0006¢\u0006\f\n\u0004\b\u0006\u0010/\u001a\u0004\b2\u0010 R\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00038\u0006¢\u0006\f\n\u0004\b\u0007\u0010/\u001a\u0004\b3\u0010 ¨\u00066"}, d2 = {"Lin/swiggy/android/instamart_base/product/CtaCornerRadius;", "Ljava/io/Serializable;", "Landroid/os/Parcelable;", "", "topLeft", "topRight", "bottomLeft", "bottomRight", "<init>", "(Ljava/lang/Float;Ljava/lang/Float;Ljava/lang/Float;Ljava/lang/Float;)V", "", "seen0", "Lkotlinx/serialization/internal/u1;", "serializationConstructorMarker", "(ILjava/lang/Float;Ljava/lang/Float;Ljava/lang/Float;Ljava/lang/Float;Lkotlinx/serialization/internal/u1;)V", "self", "Lkotlinx/serialization/encoding/b;", "output", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "serialDesc", "", "write$Self$instamart_base", "(Lin/swiggy/android/instamart_base/product/CtaCornerRadius;Lkotlinx/serialization/encoding/b;Lkotlinx/serialization/descriptors/SerialDescriptor;)V", "write$Self", "describeContents", "()I", "Landroid/os/Parcel;", "dest", "flags", "writeToParcel", "(Landroid/os/Parcel;I)V", "component1", "()Ljava/lang/Float;", "component2", "component3", "component4", "copy", "(Ljava/lang/Float;Ljava/lang/Float;Ljava/lang/Float;Ljava/lang/Float;)Lin/swiggy/android/instamart_base/product/CtaCornerRadius;", "", "toString", "()Ljava/lang/String;", "hashCode", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/Float;", "getTopLeft", "getTopRight", "getBottomLeft", "getBottomRight", "Companion", "$serializer", "instamart-base"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
@g
public final /* data */ class CtaCornerRadius implements Serializable, Parcelable {
    private final Float bottomLeft;
    private final Float bottomRight;
    private final Float topLeft;
    private final Float topRight;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    @NotNull
    public static final Parcelable.Creator<CtaCornerRadius> CREATOR = new Creator();

    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¨\u0006\u0007"}, d2 = {"Lin/swiggy/android/instamart_base/product/CtaCornerRadius$Companion;", "", "<init>", "()V", "serializer", "Lkotlinx/serialization/KSerializer;", "Lin/swiggy/android/instamart_base/product/CtaCornerRadius;", "instamart-base"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final KSerializer serializer() {
            return CtaCornerRadius$$serializer.INSTANCE;
        }

        private Companion() {
        }
    }

    @Metadata(k = 3, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final class Creator implements Parcelable.Creator<CtaCornerRadius> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final CtaCornerRadius createFromParcel(Parcel parcel) {
            parcel.getClass();
            return new CtaCornerRadius(parcel.readInt() == 0 ? null : Float.valueOf(parcel.readFloat()), parcel.readInt() == 0 ? null : Float.valueOf(parcel.readFloat()), parcel.readInt() == 0 ? null : Float.valueOf(parcel.readFloat()), parcel.readInt() != 0 ? Float.valueOf(parcel.readFloat()) : null);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final CtaCornerRadius[] newArray(int i2) {
            return new CtaCornerRadius[i2];
        }
    }

    public /* synthetic */ CtaCornerRadius(int i2, Float f2, Float f3, Float f4, Float f5, u1 u1Var) {
        if ((i2 & 1) == 0) {
            this.topLeft = null;
        } else {
            this.topLeft = f2;
        }
        if ((i2 & 2) == 0) {
            this.topRight = null;
        } else {
            this.topRight = f3;
        }
        if ((i2 & 4) == 0) {
            this.bottomLeft = null;
        } else {
            this.bottomLeft = f4;
        }
        if ((i2 & 8) == 0) {
            this.bottomRight = null;
        } else {
            this.bottomRight = f5;
        }
    }

    public static /* synthetic */ CtaCornerRadius copy$default(CtaCornerRadius ctaCornerRadius, Float f2, Float f3, Float f4, Float f5, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            f2 = ctaCornerRadius.topLeft;
        }
        if ((i2 & 2) != 0) {
            f3 = ctaCornerRadius.topRight;
        }
        if ((i2 & 4) != 0) {
            f4 = ctaCornerRadius.bottomLeft;
        }
        if ((i2 & 8) != 0) {
            f5 = ctaCornerRadius.bottomRight;
        }
        return ctaCornerRadius.copy(f2, f3, f4, f5);
    }

    public static final /* synthetic */ void write$Self$instamart_base(CtaCornerRadius self, b output, SerialDescriptor serialDesc) {
        if (output.o(serialDesc) || self.topLeft != null) {
            output.i(serialDesc, 0, e0.f88518a, self.topLeft);
        }
        if (output.o(serialDesc) || self.topRight != null) {
            output.i(serialDesc, 1, e0.f88518a, self.topRight);
        }
        if (output.o(serialDesc) || self.bottomLeft != null) {
            output.i(serialDesc, 2, e0.f88518a, self.bottomLeft);
        }
        if (!output.o(serialDesc) && self.bottomRight == null) {
            return;
        }
        output.i(serialDesc, 3, e0.f88518a, self.bottomRight);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final Float getTopLeft() {
        return this.topLeft;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final Float getTopRight() {
        return this.topRight;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final Float getBottomLeft() {
        return this.bottomLeft;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final Float getBottomRight() {
        return this.bottomRight;
    }

    @NotNull
    public final CtaCornerRadius copy(Float topLeft, Float topRight, Float bottomLeft, Float bottomRight) {
        return new CtaCornerRadius(topLeft, topRight, bottomLeft, bottomRight);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof CtaCornerRadius)) {
            return false;
        }
        CtaCornerRadius ctaCornerRadius = (CtaCornerRadius) other;
        return Intrinsics.e(this.topLeft, ctaCornerRadius.topLeft) && Intrinsics.e(this.topRight, ctaCornerRadius.topRight) && Intrinsics.e(this.bottomLeft, ctaCornerRadius.bottomLeft) && Intrinsics.e(this.bottomRight, ctaCornerRadius.bottomRight);
    }

    public final Float getBottomLeft() {
        return this.bottomLeft;
    }

    public final Float getBottomRight() {
        return this.bottomRight;
    }

    public final Float getTopLeft() {
        return this.topLeft;
    }

    public final Float getTopRight() {
        return this.topRight;
    }

    public int hashCode() {
        Float f2 = this.topLeft;
        int iHashCode = (f2 == null ? 0 : f2.hashCode()) * 31;
        Float f3 = this.topRight;
        int iHashCode2 = (iHashCode + (f3 == null ? 0 : f3.hashCode())) * 31;
        Float f4 = this.bottomLeft;
        int iHashCode3 = (iHashCode2 + (f4 == null ? 0 : f4.hashCode())) * 31;
        Float f5 = this.bottomRight;
        return iHashCode3 + (f5 != null ? f5.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "CtaCornerRadius(topLeft=" + this.topLeft + ", topRight=" + this.topRight + ", bottomLeft=" + this.bottomLeft + ", bottomRight=" + this.bottomRight + ")";
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(@NotNull Parcel dest, int flags) {
        dest.getClass();
        Float f2 = this.topLeft;
        if (f2 == null) {
            dest.writeInt(0);
        } else {
            n0.y(dest, 1, f2);
        }
        Float f3 = this.topRight;
        if (f3 == null) {
            dest.writeInt(0);
        } else {
            n0.y(dest, 1, f3);
        }
        Float f4 = this.bottomLeft;
        if (f4 == null) {
            dest.writeInt(0);
        } else {
            n0.y(dest, 1, f4);
        }
        Float f5 = this.bottomRight;
        if (f5 == null) {
            dest.writeInt(0);
        } else {
            n0.y(dest, 1, f5);
        }
    }

    public CtaCornerRadius() {
        this((Float) null, (Float) null, (Float) null, (Float) null, 15, (DefaultConstructorMarker) null);
    }

    public CtaCornerRadius(Float f2, Float f3, Float f4, Float f5) {
        this.topLeft = f2;
        this.topRight = f3;
        this.bottomLeft = f4;
        this.bottomRight = f5;
    }

    public /* synthetic */ CtaCornerRadius(Float f2, Float f3, Float f4, Float f5, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? null : f2, (i2 & 2) != 0 ? null : f3, (i2 & 4) != 0 ? null : f4, (i2 & 8) != 0 ? null : f5);
    }
}
