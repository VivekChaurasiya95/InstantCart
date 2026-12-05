package in.swiggy.android.nudgeFramework.network.models;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.camera.camera2.internal.l;
import com.google.gson.annotations.SerializedName;
import defpackage.w;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\n\b\u0087\b\u0018\u00002\u00020\u0001R\u001c\u0010\u0006\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0003\u0010\u0005R\u001c\u0010\b\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010\u0004\u001a\u0004\b\u0007\u0010\u0005R\u001c\u0010\u000b\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\t\u0010\u0004\u001a\u0004\b\n\u0010\u0005¨\u0006\f"}, d2 = {"Lin/swiggy/android/nudgeFramework/network/models/NudgeAction;", "Landroid/os/Parcelable;", "", "a", "Ljava/lang/String;", "()Ljava/lang/String;", "suggestedValue", "b", "targetField", "c", "getType", "type", "nudgeFramework"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final /* data */ class NudgeAction implements Parcelable {

    @NotNull
    public static final Parcelable.Creator<NudgeAction> CREATOR = new com.google.android.material.internal.f(23);

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    @SerializedName("suggested_value")
    private final String suggestedValue;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @SerializedName("target_field")
    private final String targetField;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    @SerializedName("type")
    private final String type;

    public NudgeAction(String str, String str2, String str3) {
        this.suggestedValue = str;
        this.targetField = str2;
        this.type = str3;
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final String getSuggestedValue() {
        return this.suggestedValue;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final String getTargetField() {
        return this.targetField;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof NudgeAction)) {
            return false;
        }
        NudgeAction nudgeAction = (NudgeAction) obj;
        return Intrinsics.e(this.suggestedValue, nudgeAction.suggestedValue) && Intrinsics.e(this.targetField, nudgeAction.targetField) && Intrinsics.e(this.type, nudgeAction.type);
    }

    public final int hashCode() {
        String str = this.suggestedValue;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.targetField;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.type;
        return iHashCode2 + (str3 != null ? str3.hashCode() : 0);
    }

    public final String toString() {
        String str = this.suggestedValue;
        String str2 = this.targetField;
        return l.v(w.w("NudgeAction(suggestedValue=", str, ", targetField=", str2, ", type="), this.type, ")");
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i2) {
        parcel.getClass();
        parcel.writeString(this.suggestedValue);
        parcel.writeString(this.targetField);
        parcel.writeString(this.type);
    }
}
