package in.swiggy.android.tejas.im.cache;

import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import kotlin.Metadata;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0005\b\u0086\b\u0018\u00002\u00020\u0001R\u001a\u0010\u0003\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006R\u001a\u0010\b\u001a\u00020\u00078\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\b\u0010\t\u001a\u0004\b\n\u0010\u000b¨\u0006\f"}, d2 = {"Lin/swiggy/android/tejas/im/cache/CacheEvaluatePageWPConfig;", "Ljava/io/Serializable;", "", "ttl_in_seconds", "J", "a", "()J", "", "is_enabled", "Z", "b", "()Z", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final /* data */ class CacheEvaluatePageWPConfig implements Serializable {

    @SerializedName("ttl_in_seconds")
    private final long ttl_in_seconds = 84000;

    @SerializedName("is_enabled")
    private final boolean is_enabled = false;

    /* JADX INFO: renamed from: a, reason: from getter */
    public final long getTtl_in_seconds() {
        return this.ttl_in_seconds;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final boolean getIs_enabled() {
        return this.is_enabled;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof CacheEvaluatePageWPConfig)) {
            return false;
        }
        CacheEvaluatePageWPConfig cacheEvaluatePageWPConfig = (CacheEvaluatePageWPConfig) obj;
        return this.ttl_in_seconds == cacheEvaluatePageWPConfig.ttl_in_seconds && this.is_enabled == cacheEvaluatePageWPConfig.is_enabled;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.is_enabled) + (Long.hashCode(this.ttl_in_seconds) * 31);
    }

    public final String toString() {
        return "CacheEvaluatePageWPConfig(ttl_in_seconds=" + this.ttl_in_seconds + ", is_enabled=" + this.is_enabled + ")";
    }
}
