package in.swiggy.android.addresskit.models;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.camera.camera2.internal.l;
import in.swiggy.android.accounts.servicelines.o;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.internal.a2;
import kotlinx.serialization.internal.u1;
import kotlinx.serialization.internal.z1;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0010\b\u0087\b\u0018\u0000 82\u00020\u0001:\u00029:B!\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\b\u0010\tB9\b\u0010\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\r\u001a\u0004\u0018\u00010\f¢\u0006\u0004\b\b\u0010\u000eJ'\u0010\u0017\u001a\u00020\u00142\u0006\u0010\u000f\u001a\u00020\u00002\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0013\u001a\u00020\u0012H\u0001¢\u0006\u0004\b\u0015\u0010\u0016J\r\u0010\u0018\u001a\u00020\n¢\u0006\u0004\b\u0018\u0010\u0019J\u001d\u0010\u001d\u001a\u00020\u00142\u0006\u0010\u001b\u001a\u00020\u001a2\u0006\u0010\u001c\u001a\u00020\n¢\u0006\u0004\b\u001d\u0010\u001eJ\u0010\u0010\u001f\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u001f\u0010 J\u0010\u0010!\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b!\u0010\"J\u0012\u0010#\u001a\u0004\u0018\u00010\u0006HÆ\u0003¢\u0006\u0004\b#\u0010$J0\u0010%\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006HÆ\u0001¢\u0006\u0004\b%\u0010&J\u0010\u0010'\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b'\u0010$J\u0010\u0010(\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b(\u0010\u0019J\u001a\u0010,\u001a\u00020+2\b\u0010*\u001a\u0004\u0018\u00010)HÖ\u0003¢\u0006\u0004\b,\u0010-R \u0010\u0003\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u0003\u0010.\u0012\u0004\b0\u00101\u001a\u0004\b/\u0010 R \u0010\u0005\u001a\u00020\u00048\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u0005\u00102\u0012\u0004\b4\u00101\u001a\u0004\b3\u0010\"R\"\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u0007\u00105\u0012\u0004\b7\u00101\u001a\u0004\b6\u0010$¨\u0006;"}, d2 = {"Lin/swiggy/android/addresskit/models/NudgeActions;", "Landroid/os/Parcelable;", "Lin/swiggy/android/addresskit/models/NudgeActionType;", "type", "Lin/swiggy/android/addresskit/models/NudgeActionTarget;", "targetField", "", "suggestedValue", "<init>", "(Lin/swiggy/android/addresskit/models/NudgeActionType;Lin/swiggy/android/addresskit/models/NudgeActionTarget;Ljava/lang/String;)V", "", "seen0", "Lkotlinx/serialization/internal/u1;", "serializationConstructorMarker", "(ILin/swiggy/android/addresskit/models/NudgeActionType;Lin/swiggy/android/addresskit/models/NudgeActionTarget;Ljava/lang/String;Lkotlinx/serialization/internal/u1;)V", "self", "Lkotlinx/serialization/encoding/b;", "output", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "serialDesc", "", "write$Self$address_kit", "(Lin/swiggy/android/addresskit/models/NudgeActions;Lkotlinx/serialization/encoding/b;Lkotlinx/serialization/descriptors/SerialDescriptor;)V", "write$Self", "describeContents", "()I", "Landroid/os/Parcel;", "dest", "flags", "writeToParcel", "(Landroid/os/Parcel;I)V", "component1", "()Lin/swiggy/android/addresskit/models/NudgeActionType;", "component2", "()Lin/swiggy/android/addresskit/models/NudgeActionTarget;", "component3", "()Ljava/lang/String;", "copy", "(Lin/swiggy/android/addresskit/models/NudgeActionType;Lin/swiggy/android/addresskit/models/NudgeActionTarget;Ljava/lang/String;)Lin/swiggy/android/addresskit/models/NudgeActions;", "toString", "hashCode", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "Lin/swiggy/android/addresskit/models/NudgeActionType;", "getType", "getType$annotations", "()V", "Lin/swiggy/android/addresskit/models/NudgeActionTarget;", "getTargetField", "getTargetField$annotations", "Ljava/lang/String;", "getSuggestedValue", "getSuggestedValue$annotations", "Companion", "in/swiggy/android/addresskit/models/h", "in/swiggy/android/addresskit/models/i", "address-kit"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
@kotlinx.serialization.g
public final /* data */ class NudgeActions implements Parcelable {

    @NotNull
    private static final Lazy<KSerializer>[] $childSerializers;
    private final String suggestedValue;

    @NotNull
    private final NudgeActionTarget targetField;

    @NotNull
    private final NudgeActionType type;

    @NotNull
    public static final i Companion = new i();

    @NotNull
    public static final Parcelable.Creator<NudgeActions> CREATOR = new Creator();

    @Metadata(k = 3, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final class Creator implements Parcelable.Creator<NudgeActions> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final NudgeActions createFromParcel(Parcel parcel) {
            parcel.getClass();
            return new NudgeActions(NudgeActionType.valueOf(parcel.readString()), NudgeActionTarget.valueOf(parcel.readString()), parcel.readString());
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final NudgeActions[] newArray(int i2) {
            return new NudgeActions[i2];
        }
    }

    static {
        LazyThreadSafetyMode lazyThreadSafetyMode = LazyThreadSafetyMode.PUBLICATION;
        $childSerializers = new Lazy[]{LazyKt.lazy(lazyThreadSafetyMode, (Function0) new o(16)), LazyKt.lazy(lazyThreadSafetyMode, (Function0) new o(17)), null};
    }

    public /* synthetic */ NudgeActions(int i2, NudgeActionType nudgeActionType, NudgeActionTarget nudgeActionTarget, String str, u1 u1Var) {
        if (7 != (i2 & 7)) {
            a2.b(i2, 7, h.f29946a.getDescriptor());
            throw null;
        }
        this.type = nudgeActionType;
        this.targetField = nudgeActionTarget;
        this.suggestedValue = str;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final /* synthetic */ KSerializer _childSerializers$_anonymous_() {
        return NudgeActionType.Companion.serializer();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final /* synthetic */ KSerializer _childSerializers$_anonymous_$0() {
        return NudgeActionTarget.Companion.serializer();
    }

    public static /* synthetic */ NudgeActions copy$default(NudgeActions nudgeActions, NudgeActionType nudgeActionType, NudgeActionTarget nudgeActionTarget, String str, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            nudgeActionType = nudgeActions.type;
        }
        if ((i2 & 2) != 0) {
            nudgeActionTarget = nudgeActions.targetField;
        }
        if ((i2 & 4) != 0) {
            str = nudgeActions.suggestedValue;
        }
        return nudgeActions.copy(nudgeActionType, nudgeActionTarget, str);
    }

    public static /* synthetic */ void getSuggestedValue$annotations() {
    }

    public static /* synthetic */ void getTargetField$annotations() {
    }

    public static /* synthetic */ void getType$annotations() {
    }

    public static final /* synthetic */ void write$Self$address_kit(NudgeActions self, kotlinx.serialization.encoding.b output, SerialDescriptor serialDesc) {
        Lazy<KSerializer>[] lazyArr = $childSerializers;
        output.C(serialDesc, 0, lazyArr[0].getF87262a(), self.type);
        output.C(serialDesc, 1, lazyArr[1].getF87262a(), self.targetField);
        output.i(serialDesc, 2, z1.f88597a, self.suggestedValue);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final NudgeActionType getType() {
        return this.type;
    }

    @NotNull
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final NudgeActionTarget getTargetField() {
        return this.targetField;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getSuggestedValue() {
        return this.suggestedValue;
    }

    @NotNull
    public final NudgeActions copy(@NotNull NudgeActionType type, @NotNull NudgeActionTarget targetField, String suggestedValue) {
        type.getClass();
        targetField.getClass();
        return new NudgeActions(type, targetField, suggestedValue);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof NudgeActions)) {
            return false;
        }
        NudgeActions nudgeActions = (NudgeActions) other;
        return this.type == nudgeActions.type && this.targetField == nudgeActions.targetField && Intrinsics.e(this.suggestedValue, nudgeActions.suggestedValue);
    }

    public final String getSuggestedValue() {
        return this.suggestedValue;
    }

    @NotNull
    public final NudgeActionTarget getTargetField() {
        return this.targetField;
    }

    @NotNull
    public final NudgeActionType getType() {
        return this.type;
    }

    public int hashCode() {
        int iHashCode = (this.targetField.hashCode() + (this.type.hashCode() * 31)) * 31;
        String str = this.suggestedValue;
        return iHashCode + (str == null ? 0 : str.hashCode());
    }

    @NotNull
    public String toString() {
        NudgeActionType nudgeActionType = this.type;
        NudgeActionTarget nudgeActionTarget = this.targetField;
        String str = this.suggestedValue;
        StringBuilder sb = new StringBuilder("NudgeActions(type=");
        sb.append(nudgeActionType);
        sb.append(", targetField=");
        sb.append(nudgeActionTarget);
        sb.append(", suggestedValue=");
        return l.v(sb, str, ")");
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(@NotNull Parcel dest, int flags) {
        dest.getClass();
        dest.writeString(this.type.name());
        dest.writeString(this.targetField.name());
        dest.writeString(this.suggestedValue);
    }

    public NudgeActions(@NotNull NudgeActionType nudgeActionType, @NotNull NudgeActionTarget nudgeActionTarget, String str) {
        nudgeActionType.getClass();
        nudgeActionTarget.getClass();
        this.type = nudgeActionType;
        this.targetField = nudgeActionTarget;
        this.suggestedValue = str;
    }
}
