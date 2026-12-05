package in.swiggy.android.tejas.commons.feature.home.model;

import android.os.Parcel;
import android.os.Parcelable;
import com.appsflyer.internal.k;
import java.io.Serializable;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.b;
import kotlinx.serialization.g;
import kotlinx.serialization.internal.a2;
import kotlinx.serialization.internal.u1;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010\u0000\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0087\b\u0018\u0000 52\u00020\u00012\u00020\u0002:\u000265B\u0019\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bB-\b\u0010\u0012\u0006\u0010\n\u001a\u00020\t\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\f\u001a\u0004\u0018\u00010\u000b¢\u0006\u0004\b\u0007\u0010\rJ'\u0010\u0016\u001a\u00020\u00132\u0006\u0010\u000e\u001a\u00020\u00002\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0012\u001a\u00020\u0011H\u0001¢\u0006\u0004\b\u0014\u0010\u0015J\r\u0010\u0017\u001a\u00020\t¢\u0006\u0004\b\u0017\u0010\u0018J\u001d\u0010\u001c\u001a\u00020\u00132\u0006\u0010\u001a\u001a\u00020\u00192\u0006\u0010\u001b\u001a\u00020\t¢\u0006\u0004\b\u001c\u0010\u001dJ\u0010\u0010\u001e\u001a\u00020\u0003HÆ\u0003¢\u0006\u0004\b\u001e\u0010\u001fJ\u0010\u0010 \u001a\u00020\u0005HÆ\u0003¢\u0006\u0004\b \u0010!J$\u0010\"\u001a\u00020\u00002\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u0005HÆ\u0001¢\u0006\u0004\b\"\u0010#J\u0010\u0010$\u001a\u00020\u0005HÖ\u0001¢\u0006\u0004\b$\u0010!J\u0010\u0010%\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b%\u0010\u0018J\u001a\u0010(\u001a\u00020\u00032\b\u0010'\u001a\u0004\u0018\u00010&HÖ\u0003¢\u0006\u0004\b(\u0010)R \u0010\u0004\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u0004\u0010*\u0012\u0004\b,\u0010-\u001a\u0004\b+\u0010\u001fR \u0010\u0006\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u0006\u0010.\u0012\u0004\b0\u0010-\u001a\u0004\b/\u0010!R\u0011\u00104\u001a\u0002018F¢\u0006\u0006\u001a\u0004\b2\u00103¨\u00067"}, d2 = {"Lin/swiggy/android/tejas/commons/feature/home/model/FrequencyCapping;", "Landroid/os/Parcelable;", "Ljava/io/Serializable;", "", "cappingEnabled", "", "cappingMode", "<init>", "(ZLjava/lang/String;)V", "", "seen0", "Lkotlinx/serialization/internal/u1;", "serializationConstructorMarker", "(IZLjava/lang/String;Lkotlinx/serialization/internal/u1;)V", "self", "Lkotlinx/serialization/encoding/b;", "output", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "serialDesc", "", "write$Self$tejas", "(Lin/swiggy/android/tejas/commons/feature/home/model/FrequencyCapping;Lkotlinx/serialization/encoding/b;Lkotlinx/serialization/descriptors/SerialDescriptor;)V", "write$Self", "describeContents", "()I", "Landroid/os/Parcel;", "dest", "flags", "writeToParcel", "(Landroid/os/Parcel;I)V", "component1", "()Z", "component2", "()Ljava/lang/String;", "copy", "(ZLjava/lang/String;)Lin/swiggy/android/tejas/commons/feature/home/model/FrequencyCapping;", "toString", "hashCode", "", "other", "equals", "(Ljava/lang/Object;)Z", "Z", "getCappingEnabled", "getCappingEnabled$annotations", "()V", "Ljava/lang/String;", "getCappingMode", "getCappingMode$annotations", "Lin/swiggy/android/tejas/commons/feature/home/model/CappingMode;", "getMode", "()Lin/swiggy/android/tejas/commons/feature/home/model/CappingMode;", "mode", "Companion", "$serializer", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
@g
public final /* data */ class FrequencyCapping implements Parcelable, Serializable {
    private final boolean cappingEnabled;

    @NotNull
    private final String cappingMode;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    @NotNull
    public static final Parcelable.Creator<FrequencyCapping> CREATOR = new Creator();

    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¨\u0006\u0007"}, d2 = {"Lin/swiggy/android/tejas/commons/feature/home/model/FrequencyCapping$Companion;", "", "<init>", "()V", "serializer", "Lkotlinx/serialization/KSerializer;", "Lin/swiggy/android/tejas/commons/feature/home/model/FrequencyCapping;", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final KSerializer serializer() {
            return FrequencyCapping$$serializer.INSTANCE;
        }

        private Companion() {
        }
    }

    @Metadata(k = 3, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final class Creator implements Parcelable.Creator<FrequencyCapping> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final FrequencyCapping createFromParcel(Parcel parcel) {
            parcel.getClass();
            return new FrequencyCapping(parcel.readInt() != 0, parcel.readString());
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final FrequencyCapping[] newArray(int i2) {
            return new FrequencyCapping[i2];
        }
    }

    public /* synthetic */ FrequencyCapping(int i2, boolean z, String str, u1 u1Var) {
        if (2 != (i2 & 2)) {
            a2.b(i2, 2, FrequencyCapping$$serializer.INSTANCE.getDescriptor());
            throw null;
        }
        if ((i2 & 1) == 0) {
            this.cappingEnabled = false;
        } else {
            this.cappingEnabled = z;
        }
        this.cappingMode = str;
    }

    public static /* synthetic */ FrequencyCapping copy$default(FrequencyCapping frequencyCapping, boolean z, String str, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            z = frequencyCapping.cappingEnabled;
        }
        if ((i2 & 2) != 0) {
            str = frequencyCapping.cappingMode;
        }
        return frequencyCapping.copy(z, str);
    }

    public static /* synthetic */ void getCappingEnabled$annotations() {
    }

    public static /* synthetic */ void getCappingMode$annotations() {
    }

    public static final /* synthetic */ void write$Self$tejas(FrequencyCapping self, b output, SerialDescriptor serialDesc) {
        if (output.o(serialDesc) || self.cappingEnabled) {
            output.y(serialDesc, 0, self.cappingEnabled);
        }
        output.z(serialDesc, 1, self.cappingMode);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final boolean getCappingEnabled() {
        return this.cappingEnabled;
    }

    @NotNull
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getCappingMode() {
        return this.cappingMode;
    }

    @NotNull
    public final FrequencyCapping copy(boolean cappingEnabled, @NotNull String cappingMode) {
        cappingMode.getClass();
        return new FrequencyCapping(cappingEnabled, cappingMode);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof FrequencyCapping)) {
            return false;
        }
        FrequencyCapping frequencyCapping = (FrequencyCapping) other;
        return this.cappingEnabled == frequencyCapping.cappingEnabled && Intrinsics.e(this.cappingMode, frequencyCapping.cappingMode);
    }

    public final boolean getCappingEnabled() {
        return this.cappingEnabled;
    }

    @NotNull
    public final String getCappingMode() {
        return this.cappingMode;
    }

    @NotNull
    public final CappingMode getMode() {
        return StringsKt.K(this.cappingMode, "VIEW", true) ? CappingMode.VIEW : CappingMode.CLICK;
    }

    public int hashCode() {
        return this.cappingMode.hashCode() + (Boolean.hashCode(this.cappingEnabled) * 31);
    }

    @NotNull
    public String toString() {
        return k.h("FrequencyCapping(cappingEnabled=", ", cappingMode=", this.cappingMode, this.cappingEnabled, ")");
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(@NotNull Parcel dest, int flags) {
        dest.getClass();
        dest.writeInt(this.cappingEnabled ? 1 : 0);
        dest.writeString(this.cappingMode);
    }

    public FrequencyCapping(boolean z, @NotNull String str) {
        str.getClass();
        this.cappingEnabled = z;
        this.cappingMode = str;
    }

    public /* synthetic */ FrequencyCapping(boolean z, String str, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? false : z, str);
    }
}
