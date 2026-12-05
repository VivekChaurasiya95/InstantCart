package in.swiggy.android.track.addressUpdate.models;

import com.google.gson.annotations.SerializedName;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0087\b\u0018\u00002\u00020\u0001R\"\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u0005\u001a\u0004\b\u0004\u0010\u0006R\"\u0010\t\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\b\u0010\u0005\u001a\u0004\b\b\u0010\u0006¨\u0006\n"}, d2 = {"Lin/swiggy/android/track/addressUpdate/models/e;", "", "", "Lin/swiggy/android/track/addressUpdate/models/b;", "a", "Ljava/util/List;", "()Ljava/util/List;", "eligibleAddresses", "b", "ineligibleAddresses", "track"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final /* data */ class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    @SerializedName("eligibleAddresses")
    private final List<b> eligibleAddresses = null;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @SerializedName("ineligibleAddresses")
    private final List<b> ineligibleAddresses = null;

    /* JADX INFO: renamed from: a, reason: from getter */
    public final List getEligibleAddresses() {
        return this.eligibleAddresses;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final List getIneligibleAddresses() {
        return this.ineligibleAddresses;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof e)) {
            return false;
        }
        e eVar = (e) obj;
        return Intrinsics.e(this.eligibleAddresses, eVar.eligibleAddresses) && Intrinsics.e(this.ineligibleAddresses, eVar.ineligibleAddresses);
    }

    public final int hashCode() {
        List<b> list = this.eligibleAddresses;
        int iHashCode = (list == null ? 0 : list.hashCode()) * 31;
        List<b> list2 = this.ineligibleAddresses;
        return iHashCode + (list2 != null ? list2.hashCode() : 0);
    }

    public final String toString() {
        return "EligibleAddressesData(eligibleAddresses=" + this.eligibleAddresses + ", ineligibleAddresses=" + this.ineligibleAddresses + ")";
    }
}
