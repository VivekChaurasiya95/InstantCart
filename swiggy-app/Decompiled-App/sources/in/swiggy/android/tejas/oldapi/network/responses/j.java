package in.swiggy.android.tejas.oldapi.network.responses;

import com.google.gson.annotations.SerializedName;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010$\n\u0002\b\u0005\b\u0086\b\u0018\u00002\u00020\u0001R\u001a\u0010\u0003\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006R&\u0010\b\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00020\u00078\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\b\u0010\t\u001a\u0004\b\n\u0010\u000b¨\u0006\f"}, d2 = {"Lin/swiggy/android/tejas/oldapi/network/responses/j;", "", "", "apiPath", "Ljava/lang/String;", "a", "()Ljava/lang/String;", "", "headers", "Ljava/util/Map;", "b", "()Ljava/util/Map;", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final /* data */ class j {

    @SerializedName("api_path")
    @NotNull
    private final String apiPath;

    @SerializedName("headers")
    @NotNull
    private final Map<String, String> headers;

    public j(String str, Map map) {
        str.getClass();
        map.getClass();
        this.apiPath = str;
        this.headers = map;
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final String getApiPath() {
        return this.apiPath;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final Map getHeaders() {
        return this.headers;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof j)) {
            return false;
        }
        j jVar = (j) obj;
        return Intrinsics.e(this.apiPath, jVar.apiPath) && Intrinsics.e(this.headers, jVar.headers);
    }

    public final int hashCode() {
        return this.headers.hashCode() + (this.apiPath.hashCode() * 31);
    }

    public final String toString() {
        return "EdgeCacheApiHeaders(apiPath=" + this.apiPath + ", headers=" + this.headers + ")";
    }
}
