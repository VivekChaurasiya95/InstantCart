package in.swiggy.android.perfkit.perfprofiling.network;

import androidx.annotation.Keep;
import in.swiggy.android.perfkit.perfprofiling.constants.PerformanceLevel;
import kotlin.Metadata;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
@Keep
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\t\b\u0087\b\u0018\u0000 \u001c2\u00020\u0001:\u0001\u001dB\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b\n\u0010\u000bJ$\u0010\f\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u0004HÆ\u0001¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000f\u001a\u00020\u000eHÖ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u0010\u0010\u0012\u001a\u00020\u0011HÖ\u0001¢\u0006\u0004\b\u0012\u0010\u0013J\u001a\u0010\u0016\u001a\u00020\u00152\b\u0010\u0014\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0016\u0010\u0017R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0018\u001a\u0004\b\u0019\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u001a\u001a\u0004\b\u001b\u0010\u000b¨\u0006\u001e"}, d2 = {"Lin/swiggy/android/perfkit/perfprofiling/network/NetworkProfile;", "", "Lin/swiggy/android/perfkit/perfprofiling/network/NetworkAvailability;", "availability", "Lin/swiggy/android/perfkit/perfprofiling/constants/PerformanceLevel;", "quality", "<init>", "(Lin/swiggy/android/perfkit/perfprofiling/network/NetworkAvailability;Lin/swiggy/android/perfkit/perfprofiling/constants/PerformanceLevel;)V", "component1", "()Lin/swiggy/android/perfkit/perfprofiling/network/NetworkAvailability;", "component2", "()Lin/swiggy/android/perfkit/perfprofiling/constants/PerformanceLevel;", "copy", "(Lin/swiggy/android/perfkit/perfprofiling/network/NetworkAvailability;Lin/swiggy/android/perfkit/perfprofiling/constants/PerformanceLevel;)Lin/swiggy/android/perfkit/perfprofiling/network/NetworkProfile;", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "Lin/swiggy/android/perfkit/perfprofiling/network/NetworkAvailability;", "getAvailability", "Lin/swiggy/android/perfkit/perfprofiling/constants/PerformanceLevel;", "getQuality", "Companion", "in/swiggy/android/perfkit/perfprofiling/network/e", "swiggy-perfkit"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final /* data */ class NetworkProfile {

    @NotNull
    public static final e Companion = new e();

    @NotNull
    public static final NetworkProfile UNKNOWN = new NetworkProfile(NetworkAvailability.UNKNOWN, PerformanceLevel.UNKNOWN);

    @NotNull
    private final NetworkAvailability availability;

    @NotNull
    private final PerformanceLevel quality;

    public NetworkProfile(@NotNull NetworkAvailability networkAvailability, @NotNull PerformanceLevel performanceLevel) {
        networkAvailability.getClass();
        performanceLevel.getClass();
        this.availability = networkAvailability;
        this.quality = performanceLevel;
    }

    public static /* synthetic */ NetworkProfile copy$default(NetworkProfile networkProfile, NetworkAvailability networkAvailability, PerformanceLevel performanceLevel, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            networkAvailability = networkProfile.availability;
        }
        if ((i2 & 2) != 0) {
            performanceLevel = networkProfile.quality;
        }
        return networkProfile.copy(networkAvailability, performanceLevel);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final NetworkAvailability getAvailability() {
        return this.availability;
    }

    @NotNull
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final PerformanceLevel getQuality() {
        return this.quality;
    }

    @NotNull
    public final NetworkProfile copy(@NotNull NetworkAvailability availability, @NotNull PerformanceLevel quality) {
        availability.getClass();
        quality.getClass();
        return new NetworkProfile(availability, quality);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof NetworkProfile)) {
            return false;
        }
        NetworkProfile networkProfile = (NetworkProfile) other;
        return this.availability == networkProfile.availability && this.quality == networkProfile.quality;
    }

    @NotNull
    public final NetworkAvailability getAvailability() {
        return this.availability;
    }

    @NotNull
    public final PerformanceLevel getQuality() {
        return this.quality;
    }

    public int hashCode() {
        return this.quality.hashCode() + (this.availability.hashCode() * 31);
    }

    @NotNull
    public String toString() {
        return "NetworkProfile(availability=" + this.availability + ", quality=" + this.quality + ")";
    }
}
