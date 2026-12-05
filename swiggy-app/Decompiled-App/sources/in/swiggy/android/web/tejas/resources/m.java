package in.swiggy.android.web.tejas.resources;

import androidx.appcompat.widget.a1;
import com.google.gson.annotations.SerializedName;
import com.payu.threeDS2.constants.LoggingConstants;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010$\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\b\u0018\u00002\u00020\u0001R$\u0010\t\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\bR6\u0010\u0012\u001a\u0016\u0012\u0004\u0012\u00020\u0002\u0012\n\u0012\b\u0012\u0004\u0012\u00020\f0\u000b\u0018\u00010\n8\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\r\u0010\u000e\u001a\u0004\b\u0003\u0010\u000f\"\u0004\b\u0010\u0010\u0011R6\u0010\u0015\u001a\u0016\u0012\u0004\u0012\u00020\u0002\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00130\u000b\u0018\u00010\n8\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0005\u0010\u000e\u001a\u0004\b\r\u0010\u000f\"\u0004\b\u0014\u0010\u0011¨\u0006\u0016"}, d2 = {"Lin/swiggy/android/web/tejas/resources/m;", "", "", "a", "Ljava/lang/String;", "c", "()Ljava/lang/String;", "setVersion", "(Ljava/lang/String;)V", LoggingConstants.VERSION_KEY, "", "", "Lin/swiggy/android/web/tejas/resources/l;", "b", "Ljava/util/Map;", "()Ljava/util/Map;", "setAssets", "(Ljava/util/Map;)V", "assets", "Lin/swiggy/android/web/tejas/resources/k;", "setMappedLinks", "mappedLinks", "web"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final /* data */ class m {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    @SerializedName(LoggingConstants.VERSION_KEY)
    private String version = null;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @SerializedName("links")
    private Map<String, ? extends List<l>> assets = null;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    @SerializedName("mappedLinks")
    private Map<String, ? extends List<k>> mappedLinks = null;

    /* JADX INFO: renamed from: a, reason: from getter */
    public final Map getAssets() {
        return this.assets;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final Map getMappedLinks() {
        return this.mappedLinks;
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public final String getVersion() {
        return this.version;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof m)) {
            return false;
        }
        m mVar = (m) obj;
        return Intrinsics.e(this.version, mVar.version) && Intrinsics.e(this.assets, mVar.assets) && Intrinsics.e(this.mappedLinks, mVar.mappedLinks);
    }

    public final int hashCode() {
        String str = this.version;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        Map<String, ? extends List<l>> map = this.assets;
        int iHashCode2 = (iHashCode + (map == null ? 0 : map.hashCode())) * 31;
        Map<String, ? extends List<k>> map2 = this.mappedLinks;
        return iHashCode2 + (map2 != null ? map2.hashCode() : 0);
    }

    public final String toString() {
        String str = this.version;
        Map<String, ? extends List<l>> map = this.assets;
        Map<String, ? extends List<k>> map2 = this.mappedLinks;
        StringBuilder sb = new StringBuilder("WebResourceAPIResponse(version=");
        sb.append(str);
        sb.append(", assets=");
        sb.append(map);
        sb.append(", mappedLinks=");
        return a1.n(sb, map2, ")");
    }
}
