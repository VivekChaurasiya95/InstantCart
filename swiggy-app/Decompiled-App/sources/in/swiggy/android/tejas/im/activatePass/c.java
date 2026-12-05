package in.swiggy.android.tejas.im.activatePass;

import com.google.gson.annotations.SerializedName;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.EmptyList;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\b\u0018\u00002\u00020\u0001R \u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u0005\u001a\u0004\b\u0006\u0010\u0007R \u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\t\u0010\u0005\u001a\u0004\b\n\u0010\u0007¨\u0006\u000b"}, d2 = {"Lin/swiggy/android/tejas/im/activatePass/c;", "", "", "Lin/swiggy/android/tejas/im/activatePass/i;", "activatedUserPasses", "Ljava/util/List;", "a", "()Ljava/util/List;", "Lin/swiggy/android/tejas/im/activatePass/d;", "failedUserPasses", "b", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final /* data */ class c {

    @SerializedName("activatedUserPasses")
    @NotNull
    private final List<i> activatedUserPasses;

    @SerializedName("failedUserPasses")
    @NotNull
    private final List<d> failedUserPasses;

    public c() {
        EmptyList emptyList = EmptyList.f87280a;
        emptyList.getClass();
        emptyList.getClass();
        this.activatedUserPasses = emptyList;
        this.failedUserPasses = emptyList;
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final List getActivatedUserPasses() {
        return this.activatedUserPasses;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final List getFailedUserPasses() {
        return this.failedUserPasses;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof c)) {
            return false;
        }
        c cVar = (c) obj;
        return Intrinsics.e(this.activatedUserPasses, cVar.activatedUserPasses) && Intrinsics.e(this.failedUserPasses, cVar.failedUserPasses);
    }

    public final int hashCode() {
        return this.failedUserPasses.hashCode() + (this.activatedUserPasses.hashCode() * 31);
    }

    public final String toString() {
        return "ActivatePassResponse(activatedUserPasses=" + this.activatedUserPasses + ", failedUserPasses=" + this.failedUserPasses + ")";
    }
}
