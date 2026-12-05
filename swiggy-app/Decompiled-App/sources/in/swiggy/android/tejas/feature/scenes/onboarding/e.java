package in.swiggy.android.tejas.feature.scenes.onboarding;

import com.google.gson.annotations.SerializedName;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0005\b\u0086\b\u0018\u00002\u00020\u0001R\u001a\u0010\u0003\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006R\u001a\u0010\b\u001a\u00020\u00078\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\b\u0010\t\u001a\u0004\b\n\u0010\u000b¨\u0006\f"}, d2 = {"Lin/swiggy/android/tejas/feature/scenes/onboarding/e;", "", "Lin/swiggy/android/tejas/feature/scenes/onboarding/b;", "profileAttributeDetails", "Lin/swiggy/android/tejas/feature/scenes/onboarding/b;", "getProfileAttributeDetails", "()Lin/swiggy/android/tejas/feature/scenes/onboarding/b;", "", "operation", "Ljava/lang/String;", "getOperation", "()Ljava/lang/String;", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final /* data */ class e {

    @SerializedName("operation")
    @NotNull
    private final String operation = "OPERATION_REPLACE";

    @SerializedName("profile_attribute_details")
    @NotNull
    private final b profileAttributeDetails;

    public e(b bVar) {
        this.profileAttributeDetails = bVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof e)) {
            return false;
        }
        e eVar = (e) obj;
        return Intrinsics.e(this.profileAttributeDetails, eVar.profileAttributeDetails) && Intrinsics.e(this.operation, eVar.operation);
    }

    public final int hashCode() {
        return this.operation.hashCode() + (this.profileAttributeDetails.hashCode() * 31);
    }

    public final String toString() {
        return "UpdateRequest(profileAttributeDetails=" + this.profileAttributeDetails + ", operation=" + this.operation + ")";
    }
}
