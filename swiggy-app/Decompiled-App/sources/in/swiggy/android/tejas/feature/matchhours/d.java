package in.swiggy.android.tejas.feature.matchhours;

import com.google.gson.annotations.SerializedName;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\t\n\u0002\b\u0007\b\u0086\b\u0018\u00002\u00020\u0001R\u001c\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006R\u001c\u0010\u0007\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010\u0004\u001a\u0004\b\b\u0010\u0006¨\u0006\t"}, d2 = {"Lin/swiggy/android/tejas/feature/matchhours/d;", "", "", "debounce", "Ljava/lang/Long;", "getDebounce", "()Ljava/lang/Long;", "interval", "a", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final /* data */ class d {

    @SerializedName("debounce")
    private final Long debounce;

    @SerializedName("interval")
    private final Long interval;

    public d(Long l2, Long l3) {
        this.debounce = l2;
        this.interval = l3;
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final Long getInterval() {
        return this.interval;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof d)) {
            return false;
        }
        d dVar = (d) obj;
        return Intrinsics.e(this.debounce, dVar.debounce) && Intrinsics.e(this.interval, dVar.interval);
    }

    public final int hashCode() {
        Long l2 = this.debounce;
        int iHashCode = (l2 == null ? 0 : l2.hashCode()) * 31;
        Long l3 = this.interval;
        return iHashCode + (l3 != null ? l3.hashCode() : 0);
    }

    public final String toString() {
        return "MatchHourPollingConfig(debounce=" + this.debounce + ", interval=" + this.interval + ")";
    }

    public d() {
        this(null, null);
    }
}
