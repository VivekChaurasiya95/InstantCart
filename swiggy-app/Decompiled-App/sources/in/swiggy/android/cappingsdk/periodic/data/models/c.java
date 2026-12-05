package in.swiggy.android.cappingsdk.periodic.data.models;

import com.google.gson.annotations.SerializedName;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0086\b\u0018\u00002\u00020\u0001R&\u0010\b\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0005\u0010\u0007¨\u0006\t"}, d2 = {"Lin/swiggy/android/cappingsdk/periodic/data/models/c;", "", "", "", "Lin/swiggy/android/cappingsdk/periodic/data/models/a;", "a", "Ljava/util/Map;", "()Ljava/util/Map;", "periodicCappingDetailsStore", "frequency-capping"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final /* data */ class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    @SerializedName("a")
    @NotNull
    private final Map<String, a> periodicCappingDetailsStore;

    public c(Map map) {
        this.periodicCappingDetailsStore = map;
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final Map getPeriodicCappingDetailsStore() {
        return this.periodicCappingDetailsStore;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof c) && Intrinsics.e(this.periodicCappingDetailsStore, ((c) obj).periodicCappingDetailsStore);
    }

    public final int hashCode() {
        return this.periodicCappingDetailsStore.hashCode();
    }

    public final String toString() {
        return "PeriodicCappingDetailsWrapper(periodicCappingDetailsStore=" + this.periodicCappingDetailsStore + ")";
    }
}
