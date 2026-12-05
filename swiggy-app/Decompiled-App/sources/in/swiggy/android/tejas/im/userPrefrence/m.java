package in.swiggy.android.tejas.im.userPrefrence;

import com.google.gson.annotations.SerializedName;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\b\u0018\u00002\u00020\u0001R \u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u0005\u001a\u0004\b\u0006\u0010\u0007R\"\u0010\t\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\t\u0010\u0005\u001a\u0004\b\n\u0010\u0007¨\u0006\u000b"}, d2 = {"Lin/swiggy/android/tejas/im/userPrefrence/m;", "", "", "Lin/swiggy/android/tejas/im/userPrefrence/a;", "failedUpdates", "Ljava/util/List;", "b", "()Ljava/util/List;", "Lin/swiggy/android/tejas/im/userPrefrence/i;", "entityPreferences", "a", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final /* data */ class m {

    @SerializedName("entityPreferences")
    private final List<i> entityPreferences;

    @SerializedName("failedUpdates")
    @NotNull
    private final List<a> failedUpdates;

    /* JADX INFO: renamed from: a, reason: from getter */
    public final List getEntityPreferences() {
        return this.entityPreferences;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final List getFailedUpdates() {
        return this.failedUpdates;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof m)) {
            return false;
        }
        m mVar = (m) obj;
        return Intrinsics.e(this.failedUpdates, mVar.failedUpdates) && Intrinsics.e(this.entityPreferences, mVar.entityPreferences);
    }

    public final int hashCode() {
        int iHashCode = this.failedUpdates.hashCode() * 31;
        List<i> list = this.entityPreferences;
        return iHashCode + (list == null ? 0 : list.hashCode());
    }

    public final String toString() {
        return "UserPreferenceResponse(failedUpdates=" + this.failedUpdates + ", entityPreferences=" + this.entityPreferences + ")";
    }
}
