package in.swiggy.android.tejas.feature.relevance.model;

import androidx.camera.camera2.internal.l;
import com.google.gson.annotations.SerializedName;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\b\u0086\b\u0018\u00002\u00020\u0001R\u001a\u0010\u0003\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006R\u001a\u0010\u0007\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010\u0004\u001a\u0004\b\b\u0010\u0006¨\u0006\t"}, d2 = {"Lin/swiggy/android/tejas/feature/relevance/model/e;", "", "", "type", "Ljava/lang/String;", "getType", "()Ljava/lang/String;", "thresholdBreached", "getThresholdBreached", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final /* data */ class e {

    @SerializedName("threshold_breached")
    @NotNull
    private final String thresholdBreached;

    @SerializedName("type")
    @NotNull
    private final String type;

    public e(String str) {
        str.getClass();
        this.type = "FREQUENCY_TYPE_EGREGIOUS";
        this.thresholdBreached = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof e)) {
            return false;
        }
        e eVar = (e) obj;
        return Intrinsics.e(this.type, eVar.type) && Intrinsics.e(this.thresholdBreached, eVar.thresholdBreached);
    }

    public final int hashCode() {
        return this.thresholdBreached.hashCode() + (this.type.hashCode() * 31);
    }

    public final String toString() {
        return l.q("FrequencyInfo(type=", this.type, ", thresholdBreached=", this.thresholdBreached, ")");
    }
}
