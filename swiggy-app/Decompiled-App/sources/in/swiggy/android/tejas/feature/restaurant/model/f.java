package in.swiggy.android.tejas.feature.restaurant.model;

import com.google.gson.annotations.SerializedName;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\b\u0086\b\u0018\u00002\u00020\u0001R\u001a\u0010\u0003\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006R\u001a\u0010\u0007\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010\u0004\u001a\u0004\b\b\u0010\u0006¨\u0006\t"}, d2 = {"Lin/swiggy/android/tejas/feature/restaurant/model/f;", "", "", "selectedMode", "Ljava/lang/String;", "a", "()Ljava/lang/String;", "selectedPosition", "b", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final /* data */ class f {

    @SerializedName("selectedPrimaryFilterSource")
    @NotNull
    private final String selectedMode;

    @SerializedName("selectedPrimaryFilterPosition")
    @NotNull
    private final String selectedPosition;

    public f(String str, String str2) {
        str.getClass();
        str2.getClass();
        this.selectedMode = str;
        this.selectedPosition = str2;
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final String getSelectedMode() {
        return this.selectedMode;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final String getSelectedPosition() {
        return this.selectedPosition;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof f)) {
            return false;
        }
        f fVar = (f) obj;
        return Intrinsics.e(this.selectedMode, fVar.selectedMode) && Intrinsics.e(this.selectedPosition, fVar.selectedPosition);
    }

    public final int hashCode() {
        return this.selectedPosition.hashCode() + (this.selectedMode.hashCode() * 31);
    }

    public final String toString() {
        return androidx.camera.camera2.internal.l.q("PrimaryFilterMetaDetails(selectedMode=", this.selectedMode, ", selectedPosition=", this.selectedPosition, ")");
    }
}
