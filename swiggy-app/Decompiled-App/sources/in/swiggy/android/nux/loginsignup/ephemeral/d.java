package in.swiggy.android.nux.loginsignup.ephemeral;

import com.google.gson.annotations.SerializedName;
import in.juspay.hyper.constants.LogSubCategory;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0087\b\u0018\u00002\u00020\u0001R\u001c\u0010\u0006\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0003\u0010\u0005¨\u0006\u0007"}, d2 = {"Lin/swiggy/android/nux/loginsignup/ephemeral/d;", "", "Lin/swiggy/android/nux/loginsignup/ephemeral/e;", "a", "Lin/swiggy/android/nux/loginsignup/ephemeral/e;", "()Lin/swiggy/android/nux/loginsignup/ephemeral/e;", LogSubCategory.Action.USER, "nux"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final /* data */ class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    @SerializedName(LogSubCategory.Action.USER)
    private final e user = null;

    /* JADX INFO: renamed from: a, reason: from getter */
    public final e getUser() {
        return this.user;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof d) && Intrinsics.e(this.user, ((d) obj).user);
    }

    public final int hashCode() {
        e eVar = this.user;
        if (eVar == null) {
            return 0;
        }
        return eVar.hashCode();
    }

    public final String toString() {
        return "SessionData(user=" + this.user + ")";
    }
}
