package in.swiggy.android.imCart;

import com.google.gson.annotations.SerializedName;
import kotlin.Metadata;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\t\n\u0002\b\u0005\b\u0082\b\u0018\u00002\u00020\u0001R\u001a\u0010\u0006\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0003\u0010\u0005R\u001a\u0010\u000b\u001a\u00020\u00078\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\b\u0010\t\u001a\u0004\b\b\u0010\n¨\u0006\f"}, d2 = {"Lin/swiggy/android/imCart/f0;", "", "", "a", "Z", "()Z", "enabled", "", "b", "J", "()J", "ttlMs", "instamart-cart"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
final /* data */ class f0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    @SerializedName("enabled")
    private final boolean enabled;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @SerializedName("ttl_ms")
    private final long ttlMs;

    public f0(int i2) {
        this.enabled = true;
        this.ttlMs = 240000L;
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final boolean getEnabled() {
        return this.enabled;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final long getTtlMs() {
        return this.ttlMs;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof f0)) {
            return false;
        }
        f0 f0Var = (f0) obj;
        return this.enabled == f0Var.enabled && this.ttlMs == f0Var.ttlMs;
    }

    public final int hashCode() {
        return Long.hashCode(this.ttlMs) + (Boolean.hashCode(this.enabled) * 31);
    }

    public final String toString() {
        return "L2CartSyncConfig(enabled=" + this.enabled + ", ttlMs=" + this.ttlMs + ")";
    }

    public f0() {
        this(0);
    }
}
