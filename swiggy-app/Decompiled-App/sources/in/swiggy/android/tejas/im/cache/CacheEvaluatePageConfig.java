package in.swiggy.android.tejas.im.cache;

import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0005\b\u0086\b\u0018\u00002\u00020\u0001R\u001a\u0010\u0003\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006R\u001a\u0010\b\u001a\u00020\u00078\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\b\u0010\t\u001a\u0004\b\n\u0010\u000b¨\u0006\f"}, d2 = {"Lin/swiggy/android/tejas/im/cache/CacheEvaluatePageConfig;", "Ljava/io/Serializable;", "", "lastSaveTime", "J", "a", "()J", "", "response", "Ljava/lang/String;", "b", "()Ljava/lang/String;", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final /* data */ class CacheEvaluatePageConfig implements Serializable {

    @SerializedName("lastSaveTime")
    private final long lastSaveTime;

    @SerializedName("response")
    @NotNull
    private final String response;

    public CacheEvaluatePageConfig(long j2, String str) {
        this.lastSaveTime = j2;
        this.response = str;
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final long getLastSaveTime() {
        return this.lastSaveTime;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final String getResponse() {
        return this.response;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof CacheEvaluatePageConfig)) {
            return false;
        }
        CacheEvaluatePageConfig cacheEvaluatePageConfig = (CacheEvaluatePageConfig) obj;
        return this.lastSaveTime == cacheEvaluatePageConfig.lastSaveTime && Intrinsics.e(this.response, cacheEvaluatePageConfig.response);
    }

    public final int hashCode() {
        return this.response.hashCode() + (Long.hashCode(this.lastSaveTime) * 31);
    }

    public final String toString() {
        return "CacheEvaluatePageConfig(lastSaveTime=" + this.lastSaveTime + ", response=" + this.response + ")";
    }
}
