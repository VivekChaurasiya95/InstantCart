package in.swiggy.android.tejas.oldapi.network.responses;

import com.google.gson.annotations.SerializedName;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0086\b\u0018\u00002\u00020\u0001R\u001c\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006R(\u0010\n\u001a\u0010\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\t\u0018\u00010\u00078\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\n\u0010\u000b\u001a\u0004\b\f\u0010\r¨\u0006\u000e"}, d2 = {"Lin/swiggy/android/tejas/oldapi/network/responses/i;", "", "", "enableMenuEdgeCache", "Ljava/lang/Boolean;", "b", "()Ljava/lang/Boolean;", "", "", "Lin/swiggy/android/tejas/oldapi/network/responses/j;", "edgeCacheApiHeaders", "Ljava/util/Map;", "a", "()Ljava/util/Map;", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final /* data */ class i {

    @SerializedName("edge_cache_api_headers")
    private final Map<String, j> edgeCacheApiHeaders;

    @SerializedName("enable_menu_edge_cache")
    private final Boolean enableMenuEdgeCache;

    public i(Boolean bool, LinkedHashMap linkedHashMap) {
        this.enableMenuEdgeCache = bool;
        this.edgeCacheApiHeaders = linkedHashMap;
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final Map getEdgeCacheApiHeaders() {
        return this.edgeCacheApiHeaders;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final Boolean getEnableMenuEdgeCache() {
        return this.enableMenuEdgeCache;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof i)) {
            return false;
        }
        i iVar = (i) obj;
        return Intrinsics.e(this.enableMenuEdgeCache, iVar.enableMenuEdgeCache) && Intrinsics.e(this.edgeCacheApiHeaders, iVar.edgeCacheApiHeaders);
    }

    public final int hashCode() {
        Boolean bool = this.enableMenuEdgeCache;
        int iHashCode = (bool == null ? 0 : bool.hashCode()) * 31;
        Map<String, j> map = this.edgeCacheApiHeaders;
        return iHashCode + (map != null ? map.hashCode() : 0);
    }

    public final String toString() {
        return "EdgeCacheApiConfiguration(enableMenuEdgeCache=" + this.enableMenuEdgeCache + ", edgeCacheApiHeaders=" + this.edgeCacheApiHeaders + ")";
    }
}
