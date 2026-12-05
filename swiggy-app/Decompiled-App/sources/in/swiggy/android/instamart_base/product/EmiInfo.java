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
import kotlinx.serialization.internal.u1;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000Z\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\t\b\u0087\b\u0018\u0000 12\u00020\u00012\u00020\u0002:\u000221B\u001f\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0007\u0010\bB/\b\u0010\u0012\u0006\u0010\n\u001a\u00020\t\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\f\u001a\u0004\u0018\u00010\u000b¢\u0006\u0004\b\u0007\u0010\rJ'\u0010\u0016\u001a\u00020\u00132\u0006\u0010\u000e\u001a\u00020\u00002\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0012\u001a\u00020\u0011H\u0001¢\u0006\u0004\b\u0014\u0010\u0015J\r\u0010\u0017\u001a\u00020\t¢\u0006\u0004\b\u0017\u0010\u0018J\u001d\u0010\u001c\u001a\u00020\u00132\u0006\u0010\u001a\u001a\u00020\u00192\u0006\u0010\u001b\u001a\u00020\t¢\u0006\u0004\b\u001c\u0010\u001dJ\u0012\u0010\u001e\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0004\b\u001e\u0010\u001fJ\u0012\u0010 \u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0004\b \u0010!J(\u0010\"\u001a\u00020\u00002\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005HÆ\u0001¢\u0006\u0004\b\"\u0010#J\u0010\u0010%\u001a\u00020$HÖ\u0001¢\u0006\u0004\b%\u0010&J\u0010\u0010'\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b'\u0010\u0018J\u001a\u0010+\u001a\u00020*2\b\u0010)\u001a\u0004\u0018\u00010(HÖ\u0003¢\u0006\u0004\b+\u0010,R\u0019\u0010\u0004\u001a\u0004\u0018\u00010\u00038\u0006¢\u0006\f\n\u0004\b\u0004\u0010-\u001a\u0004\b.\u0010\u001fR\u0019\u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0006¢\u0006\f\n\u0004\b\u0006\u0010/\u001a\u0004\b0\u0010!¨\u00063"}, d2 = {"Lin/swiggy/android/instamart_base/product/EmiInfo;", "Ljava/io/Serializable;", "Landroid/os/Parcelable;", "Lin/swiggy/android/instamart_base/product/Cta;", "cta", "Lin/swiggy/android/instamart_base/product/EmiTag;", "emiTag", "<init>", "(Lin/swiggy/android/instamart_base/product/Cta;Lin/swiggy/android/instamart_base/product/EmiTag;)V", "", "seen0", "Lkotlinx/serialization/internal/u1;", "serializationConstructorMarker", "(ILin/swiggy/android/instamart_base/product/Cta;Lin/swiggy/android/instamart_base/product/EmiTag;Lkotlinx/serialization/internal/u1;)V", "self", "Lkotlinx/serialization/encoding/b;", "output", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "serialDesc", "", "write$Self$instamart_base", "(Lin/swiggy/android/instamart_base/product/EmiInfo;Lkotlinx/serialization/encoding/b;Lkotlinx/serialization/descriptors/SerialDescriptor;)V", "write$Self", "describeContents", "()I", "Landroid/os/Parcel;", "dest", "flags", "writeToParcel", "(Landroid/os/Parcel;I)V", "component1", "()Lin/swiggy/android/instamart_base/product/Cta;", "component2", "()Lin/swiggy/android/instamart_base/product/EmiTag;", "copy", "(Lin/swiggy/android/instamart_base/product/Cta;Lin/swiggy/android/instamart_base/product/EmiTag;)Lin/swiggy/android/instamart_base/product/EmiInfo;", "", "toString", "()Ljava/lang/String;", "hashCode", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "Lin/swiggy/android/instamart_base/product/Cta;", "getCta", "Lin/swiggy/android/instamart_base/product/EmiTag;", "getEmiTag", "Companion", "$serializer", "instamart-base"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
@g
public final /* data */ class EmiInfo implements Serializable, Parcelable {
    private final Cta cta;
    private final EmiTag emiTag;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    @NotNull
    public static final Parcelable.Creator<EmiInfo> CREATOR = new Creator();

    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¨\u0006\u0007"}, d2 = {"Lin/swiggy/android/instamart_base/product/EmiInfo$Companion;", "", "<init>", "()V", "serializer", "Lkotlinx/serialization/KSerializer;", "Lin/swiggy/android/instamart_base/product/EmiInfo;", "instamart-base"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final KSerializer serializer() {
            return EmiInfo$$serializer.INSTANCE;
        }

        private Companion() {
        }
    }

    @Metadata(k = 3, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final class Creator implements Parcelable.Creator<EmiInfo> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final EmiInfo createFromParcel(Parcel parcel) {
            parcel.getClass();
            return new EmiInfo(parcel.readInt() == 0 ? null : Cta.CREATOR.createFromParcel(parcel), parcel.readInt() != 0 ? EmiTag.CREATOR.createFromParcel(parcel) : null);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final EmiInfo[] newArray(int i2) {
            return new EmiInfo[i2];
        }
    }

    public /* synthetic */ EmiInfo(int i2, Cta cta, EmiTag emiTag, u1 u1Var) {
        if ((i2 & 1) == 0) {
            this.cta = null;
        } else {
            this.cta = cta;
        }
        if ((i2 & 2) == 0) {
            this.emiTag = null;
        } else {
            this.emiTag = emiTag;
        }
    }

    public static /* synthetic */ EmiInfo copy$default(EmiInfo emiInfo, Cta cta, EmiTag emiTag, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            cta = emiInfo.cta;
        }
        if ((i2 & 2) != 0) {
            emiTag = emiInfo.emiTag;
        }
        return emiInfo.copy(cta, emiTag);
    }

    public static final /* synthetic */ void write$Self$instamart_base(EmiInfo self, b output, SerialDescriptor serialDesc) {
        if (output.o(serialDesc) || self.cta != null) {
            output.i(serialDesc, 0, Cta$$serializer.INSTANCE, self.cta);
        }
        if (!output.o(serialDesc) && self.emiTag == null) {
            return;
        }
        output.i(serialDesc, 1, EmiTag$$serializer.INSTANCE, self.emiTag);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final Cta getCta() {
        return this.cta;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final EmiTag getEmiTag() {
        return this.emiTag;
    }

    @NotNull
    public final EmiInfo copy(Cta cta, EmiTag emiTag) {
        return new EmiInfo(cta, emiTag);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof EmiInfo)) {
            return false;
        }
        EmiInfo emiInfo = (EmiInfo) other;
        return Intrinsics.e(this.cta, emiInfo.cta) && Intrinsics.e(this.emiTag, emiInfo.emiTag);
    }

    public final Cta getCta() {
        return this.cta;
    }

    public final EmiTag getEmiTag() {
        return this.emiTag;
    }

    public int hashCode() {
        Cta cta = this.cta;
        int iHashCode = (cta == null ? 0 : cta.hashCode()) * 31;
        EmiTag emiTag = this.emiTag;
        return iHashCode + (emiTag != null ? emiTag.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "EmiInfo(cta=" + this.cta + ", emiTag=" + this.emiTag + ")";
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(@NotNull Parcel dest, int flags) {
        dest.getClass();
        Cta cta = this.cta;
        if (cta == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            cta.writeToParcel(dest, flags);
        }
        EmiTag emiTag = this.emiTag;
        if (emiTag == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            emiTag.writeToParcel(dest, flags);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public EmiInfo() {
        this((Cta) null, (EmiTag) (0 == true ? 1 : 0), 3, (DefaultConstructorMarker) (0 == true ? 1 : 0));
    }

    public EmiInfo(Cta cta, EmiTag emiTag) {
        this.cta = cta;
        this.emiTag = emiTag;
    }

    public /* synthetic */ EmiInfo(Cta cta, EmiTag emiTag, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? null : cta, (i2 & 2) != 0 ? null : emiTag);
    }
}
