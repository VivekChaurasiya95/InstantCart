package in.swiggy.android.instamart_base.product;

import android.os.Parcel;
import android.os.Parcelable;
import in.swiggy.android.instamart.config.s;
import java.io.Serializable;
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
import kotlinx.serialization.internal.u1;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000`\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u000b\b\u0087\b\u0018\u0000 72\u00020\u00012\u00020\u0002:\u000287B'\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\t\u0010\nB9\b\u0010\u0012\u0006\u0010\f\u001a\u00020\u000b\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0007\u0012\b\u0010\u000e\u001a\u0004\u0018\u00010\r¢\u0006\u0004\b\t\u0010\u000fJ'\u0010\u0018\u001a\u00020\u00152\u0006\u0010\u0010\u001a\u00020\u00002\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0014\u001a\u00020\u0013H\u0001¢\u0006\u0004\b\u0016\u0010\u0017J\r\u0010\u0019\u001a\u00020\u000b¢\u0006\u0004\b\u0019\u0010\u001aJ\u001d\u0010\u001e\u001a\u00020\u00152\u0006\u0010\u001c\u001a\u00020\u001b2\u0006\u0010\u001d\u001a\u00020\u000b¢\u0006\u0004\b\u001e\u0010\u001fJ\u0010\u0010 \u001a\u00020\u0003HÆ\u0003¢\u0006\u0004\b \u0010!J\u0012\u0010\"\u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0004\b\"\u0010#J\u0012\u0010$\u001a\u0004\u0018\u00010\u0007HÆ\u0003¢\u0006\u0004\b$\u0010%J2\u0010&\u001a\u00020\u00002\b\b\u0002\u0010\u0004\u001a\u00020\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0007HÆ\u0001¢\u0006\u0004\b&\u0010'J\u0010\u0010)\u001a\u00020(HÖ\u0001¢\u0006\u0004\b)\u0010*J\u0010\u0010+\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b+\u0010\u001aJ\u001a\u0010/\u001a\u00020.2\b\u0010-\u001a\u0004\u0018\u00010,HÖ\u0003¢\u0006\u0004\b/\u00100R\u0017\u0010\u0004\u001a\u00020\u00038\u0006¢\u0006\f\n\u0004\b\u0004\u00101\u001a\u0004\b2\u0010!R\u0019\u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0006¢\u0006\f\n\u0004\b\u0006\u00103\u001a\u0004\b4\u0010#R\u0019\u0010\b\u001a\u0004\u0018\u00010\u00078\u0006¢\u0006\f\n\u0004\b\b\u00105\u001a\u0004\b6\u0010%¨\u00069"}, d2 = {"Lin/swiggy/android/instamart_base/product/CalloutInfo;", "Ljava/io/Serializable;", "Landroid/os/Parcelable;", "Lin/swiggy/android/instamart_base/product/CalloutType;", "type", "Lin/swiggy/android/instamart_base/product/SwitchCallout;", "switchCallout", "Lin/swiggy/android/instamart_base/product/LpgCallout;", "lpgCallout", "<init>", "(Lin/swiggy/android/instamart_base/product/CalloutType;Lin/swiggy/android/instamart_base/product/SwitchCallout;Lin/swiggy/android/instamart_base/product/LpgCallout;)V", "", "seen0", "Lkotlinx/serialization/internal/u1;", "serializationConstructorMarker", "(ILin/swiggy/android/instamart_base/product/CalloutType;Lin/swiggy/android/instamart_base/product/SwitchCallout;Lin/swiggy/android/instamart_base/product/LpgCallout;Lkotlinx/serialization/internal/u1;)V", "self", "Lkotlinx/serialization/encoding/b;", "output", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "serialDesc", "", "write$Self$instamart_base", "(Lin/swiggy/android/instamart_base/product/CalloutInfo;Lkotlinx/serialization/encoding/b;Lkotlinx/serialization/descriptors/SerialDescriptor;)V", "write$Self", "describeContents", "()I", "Landroid/os/Parcel;", "dest", "flags", "writeToParcel", "(Landroid/os/Parcel;I)V", "component1", "()Lin/swiggy/android/instamart_base/product/CalloutType;", "component2", "()Lin/swiggy/android/instamart_base/product/SwitchCallout;", "component3", "()Lin/swiggy/android/instamart_base/product/LpgCallout;", "copy", "(Lin/swiggy/android/instamart_base/product/CalloutType;Lin/swiggy/android/instamart_base/product/SwitchCallout;Lin/swiggy/android/instamart_base/product/LpgCallout;)Lin/swiggy/android/instamart_base/product/CalloutInfo;", "", "toString", "()Ljava/lang/String;", "hashCode", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "Lin/swiggy/android/instamart_base/product/CalloutType;", "getType", "Lin/swiggy/android/instamart_base/product/SwitchCallout;", "getSwitchCallout", "Lin/swiggy/android/instamart_base/product/LpgCallout;", "getLpgCallout", "Companion", "$serializer", "instamart-base"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
@g
public final /* data */ class CalloutInfo implements Serializable, Parcelable {
    private final LpgCallout lpgCallout;
    private final SwitchCallout switchCallout;

    @NotNull
    private final CalloutType type;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    @NotNull
    public static final Parcelable.Creator<CalloutInfo> CREATOR = new Creator();

    @NotNull
    private static final Lazy<KSerializer>[] $childSerializers = {LazyKt.lazy(LazyThreadSafetyMode.PUBLICATION, (Function0) new s(13)), null, null};

    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¨\u0006\u0007"}, d2 = {"Lin/swiggy/android/instamart_base/product/CalloutInfo$Companion;", "", "<init>", "()V", "serializer", "Lkotlinx/serialization/KSerializer;", "Lin/swiggy/android/instamart_base/product/CalloutInfo;", "instamart-base"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final KSerializer serializer() {
            return CalloutInfo$$serializer.INSTANCE;
        }

        private Companion() {
        }
    }

    @Metadata(k = 3, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final class Creator implements Parcelable.Creator<CalloutInfo> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final CalloutInfo createFromParcel(Parcel parcel) {
            parcel.getClass();
            return new CalloutInfo(CalloutType.CREATOR.createFromParcel(parcel), parcel.readInt() == 0 ? null : SwitchCallout.CREATOR.createFromParcel(parcel), parcel.readInt() != 0 ? LpgCallout.CREATOR.createFromParcel(parcel) : null);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final CalloutInfo[] newArray(int i2) {
            return new CalloutInfo[i2];
        }
    }

    public /* synthetic */ CalloutInfo(int i2, CalloutType calloutType, SwitchCallout switchCallout, LpgCallout lpgCallout, u1 u1Var) {
        if (1 != (i2 & 1)) {
            a2.b(i2, 1, CalloutInfo$$serializer.INSTANCE.getDescriptor());
            throw null;
        }
        this.type = calloutType;
        if ((i2 & 2) == 0) {
            this.switchCallout = null;
        } else {
            this.switchCallout = switchCallout;
        }
        if ((i2 & 4) == 0) {
            this.lpgCallout = null;
        } else {
            this.lpgCallout = lpgCallout;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final KSerializer _childSerializers$_anonymous_() {
        CalloutType[] calloutTypeArrValues = CalloutType.values();
        calloutTypeArrValues.getClass();
        return new b0("in.swiggy.android.instamart_base.product.CalloutType", calloutTypeArrValues);
    }

    public static /* synthetic */ CalloutInfo copy$default(CalloutInfo calloutInfo, CalloutType calloutType, SwitchCallout switchCallout, LpgCallout lpgCallout, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            calloutType = calloutInfo.type;
        }
        if ((i2 & 2) != 0) {
            switchCallout = calloutInfo.switchCallout;
        }
        if ((i2 & 4) != 0) {
            lpgCallout = calloutInfo.lpgCallout;
        }
        return calloutInfo.copy(calloutType, switchCallout, lpgCallout);
    }

    public static final /* synthetic */ void write$Self$instamart_base(CalloutInfo self, b output, SerialDescriptor serialDesc) {
        output.C(serialDesc, 0, $childSerializers[0].getF87262a(), self.type);
        if (output.o(serialDesc) || self.switchCallout != null) {
            output.i(serialDesc, 1, SwitchCallout$$serializer.INSTANCE, self.switchCallout);
        }
        if (!output.o(serialDesc) && self.lpgCallout == null) {
            return;
        }
        output.i(serialDesc, 2, LpgCallout$$serializer.INSTANCE, self.lpgCallout);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final CalloutType getType() {
        return this.type;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final SwitchCallout getSwitchCallout() {
        return this.switchCallout;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final LpgCallout getLpgCallout() {
        return this.lpgCallout;
    }

    @NotNull
    public final CalloutInfo copy(@NotNull CalloutType type, SwitchCallout switchCallout, LpgCallout lpgCallout) {
        type.getClass();
        return new CalloutInfo(type, switchCallout, lpgCallout);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof CalloutInfo)) {
            return false;
        }
        CalloutInfo calloutInfo = (CalloutInfo) other;
        return this.type == calloutInfo.type && Intrinsics.e(this.switchCallout, calloutInfo.switchCallout) && Intrinsics.e(this.lpgCallout, calloutInfo.lpgCallout);
    }

    public final LpgCallout getLpgCallout() {
        return this.lpgCallout;
    }

    public final SwitchCallout getSwitchCallout() {
        return this.switchCallout;
    }

    @NotNull
    public final CalloutType getType() {
        return this.type;
    }

    public int hashCode() {
        int iHashCode = this.type.hashCode() * 31;
        SwitchCallout switchCallout = this.switchCallout;
        int iHashCode2 = (iHashCode + (switchCallout == null ? 0 : switchCallout.hashCode())) * 31;
        LpgCallout lpgCallout = this.lpgCallout;
        return iHashCode2 + (lpgCallout != null ? lpgCallout.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "CalloutInfo(type=" + this.type + ", switchCallout=" + this.switchCallout + ", lpgCallout=" + this.lpgCallout + ")";
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(@NotNull Parcel dest, int flags) {
        dest.getClass();
        this.type.writeToParcel(dest, flags);
        SwitchCallout switchCallout = this.switchCallout;
        if (switchCallout == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            switchCallout.writeToParcel(dest, flags);
        }
        LpgCallout lpgCallout = this.lpgCallout;
        if (lpgCallout == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            lpgCallout.writeToParcel(dest, flags);
        }
    }

    public CalloutInfo(@NotNull CalloutType calloutType, SwitchCallout switchCallout, LpgCallout lpgCallout) {
        calloutType.getClass();
        this.type = calloutType;
        this.switchCallout = switchCallout;
        this.lpgCallout = lpgCallout;
    }

    public /* synthetic */ CalloutInfo(CalloutType calloutType, SwitchCallout switchCallout, LpgCallout lpgCallout, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(calloutType, (i2 & 2) != 0 ? null : switchCallout, (i2 & 4) != 0 ? null : lpgCallout);
    }
}
