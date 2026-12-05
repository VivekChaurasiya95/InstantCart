package in.swiggy.android.apputils.swiggymoneywallet;

import androidx.camera.camera2.internal.l;
import com.google.gson.annotations.SerializedName;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\b\u0086\b\u0018\u00002\u00020\u0001R\u001c\u0010\u0007\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006R\u001c\u0010\b\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u0004\u001a\u0004\b\u0003\u0010\u0006¨\u0006\t"}, d2 = {"Lin/swiggy/android/apputils/swiggymoneywallet/a;", "", "", "a", "Ljava/lang/String;", "b", "()Ljava/lang/String;", "oldConfig", "newConfig", "apputils"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final /* data */ class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    @SerializedName("old_config")
    private final String oldConfig = null;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @SerializedName("new_config")
    private final String newConfig = null;

    /* JADX INFO: renamed from: a, reason: from getter */
    public final String getNewConfig() {
        return this.newConfig;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final String getOldConfig() {
        return this.oldConfig;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        return Intrinsics.e(this.oldConfig, aVar.oldConfig) && Intrinsics.e(this.newConfig, aVar.newConfig);
    }

    public final int hashCode() {
        String str = this.oldConfig;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.newConfig;
        return iHashCode + (str2 != null ? str2.hashCode() : 0);
    }

    public final String toString() {
        return l.q("NewStackMapping(oldConfig=", this.oldConfig, ", newConfig=", this.newConfig, ")");
    }
}
