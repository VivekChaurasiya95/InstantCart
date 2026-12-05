package in.swiggy.android.track.editreceiverdetails.data;

import in.swiggy.android.composer.common.generictextfield.data.a;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\t\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\t\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b\n\u0010\u000bJ$\u0010\f\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u0004HÆ\u0001¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000f\u001a\u00020\u000eHÖ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u0010\u0010\u0012\u001a\u00020\u0011HÖ\u0001¢\u0006\u0004\b\u0012\u0010\u0013J\u001a\u0010\u0015\u001a\u00020\u00042\b\u0010\u0014\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0015\u0010\u0016R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0017\u001a\u0004\b\u0018\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u0019\u001a\u0004\b\u0005\u0010\u000b¨\u0006\u001a"}, d2 = {"Lin/swiggy/android/track/editreceiverdetails/data/FieldUpdateState;", "", "Lin/swiggy/android/composer/common/generictextfield/data/a;", "fieldState", "", "isFieldChanged", "<init>", "(Lin/swiggy/android/composer/common/generictextfield/data/a;Z)V", "component1", "()Lin/swiggy/android/composer/common/generictextfield/data/a;", "component2", "()Z", "copy", "(Lin/swiggy/android/composer/common/generictextfield/data/a;Z)Lin/swiggy/android/track/editreceiverdetails/data/FieldUpdateState;", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "equals", "(Ljava/lang/Object;)Z", "Lin/swiggy/android/composer/common/generictextfield/data/a;", "getFieldState", "Z", "track"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final /* data */ class FieldUpdateState {
    public static final int $stable = 0;

    @NotNull
    private final a fieldState;
    private final boolean isFieldChanged;

    public FieldUpdateState(@NotNull a aVar, boolean z) {
        aVar.getClass();
        this.fieldState = aVar;
        this.isFieldChanged = z;
    }

    public static /* synthetic */ FieldUpdateState copy$default(FieldUpdateState fieldUpdateState, a aVar, boolean z, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            aVar = fieldUpdateState.fieldState;
        }
        if ((i2 & 2) != 0) {
            z = fieldUpdateState.isFieldChanged;
        }
        return fieldUpdateState.copy(aVar, z);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final a getFieldState() {
        return this.fieldState;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final boolean getIsFieldChanged() {
        return this.isFieldChanged;
    }

    @NotNull
    public final FieldUpdateState copy(@NotNull a fieldState, boolean isFieldChanged) {
        fieldState.getClass();
        return new FieldUpdateState(fieldState, isFieldChanged);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof FieldUpdateState)) {
            return false;
        }
        FieldUpdateState fieldUpdateState = (FieldUpdateState) other;
        return Intrinsics.e(this.fieldState, fieldUpdateState.fieldState) && this.isFieldChanged == fieldUpdateState.isFieldChanged;
    }

    @NotNull
    public final a getFieldState() {
        return this.fieldState;
    }

    public int hashCode() {
        return Boolean.hashCode(this.isFieldChanged) + (this.fieldState.hashCode() * 31);
    }

    public final boolean isFieldChanged() {
        return this.isFieldChanged;
    }

    @NotNull
    public String toString() {
        return "FieldUpdateState(fieldState=" + this.fieldState + ", isFieldChanged=" + this.isFieldChanged + ")";
    }
}
