package in.swiggy.android.config;

import com.google.gson.annotations.SerializedName;
import in.juspay.hyper.constants.LogLevel;
import java.util.HashMap;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0087\b\u0018\u00002\u00020\u0001R:\u0010\b\u001a\"\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u0002j\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0001\u0018\u0001`\u00048\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0005\u0010\u0007R:\u0010\n\u001a\"\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0002j\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0003\u0018\u0001`\u00048\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\t\u0010\u0006\u001a\u0004\b\t\u0010\u0007¨\u0006\u000b"}, d2 = {"Lin/swiggy/android/config/f;", "", "Ljava/util/HashMap;", "", "Lkotlin/collections/HashMap;", "a", "Ljava/util/HashMap;", "()Ljava/util/HashMap;", LogLevel.CRITICAL, "b", "nonCritical", "commonapp"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final /* data */ class f {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    @SerializedName(LogLevel.CRITICAL)
    private final HashMap<String, Object> critical = null;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @SerializedName("non-critical")
    private final HashMap<String, String> nonCritical = null;

    /* JADX INFO: renamed from: a, reason: from getter */
    public final HashMap getCritical() {
        return this.critical;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final HashMap getNonCritical() {
        return this.nonCritical;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof f)) {
            return false;
        }
        f fVar = (f) obj;
        return Intrinsics.e(this.critical, fVar.critical) && Intrinsics.e(this.nonCritical, fVar.nonCritical);
    }

    public final int hashCode() {
        HashMap<String, Object> map = this.critical;
        int iHashCode = (map == null ? 0 : map.hashCode()) * 31;
        HashMap<String, String> map2 = this.nonCritical;
        return iHashCode + (map2 != null ? map2.hashCode() : 0);
    }

    public final String toString() {
        return "RemoteConfigUpdateData(critical=" + this.critical + ", nonCritical=" + this.nonCritical + ")";
    }
}
