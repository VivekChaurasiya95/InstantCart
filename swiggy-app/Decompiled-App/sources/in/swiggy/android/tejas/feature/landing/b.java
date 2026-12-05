package in.swiggy.android.tejas.feature.landing;

import androidx.camera.camera2.internal.l;
import com.google.gson.annotations.SerializedName;
import in.swiggy.android.tejas.feature.listing.facets.model.Facet;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010$\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\n\b\u0086\b\u0018\u00002\u00020\u0001R$\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\bR4\u0010\f\u001a\u0014\u0012\u0004\u0012\u00020\u0002\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000b0\n0\t8\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\f\u0010\r\u001a\u0004\b\u000e\u0010\u000f\"\u0004\b\u0010\u0010\u0011R$\u0010\u0012\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0012\u0010\u0004\u001a\u0004\b\u0013\u0010\u0006\"\u0004\b\u0014\u0010\b¨\u0006\u0015"}, d2 = {"Lin/swiggy/android/tejas/feature/landing/b;", "", "", "collectionId", "Ljava/lang/String;", "getCollectionId", "()Ljava/lang/String;", "setCollectionId", "(Ljava/lang/String;)V", "", "", "Lin/swiggy/android/tejas/feature/listing/facets/model/Facet;", "facets", "Ljava/util/Map;", "getFacets", "()Ljava/util/Map;", "setFacets", "(Ljava/util/Map;)V", "queryId", "getQueryId", "setQueryId", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final /* data */ class b {

    @SerializedName("collection_id")
    private String collectionId;

    @SerializedName("facets")
    @NotNull
    private Map<String, ? extends List<Facet>> facets;

    @SerializedName("query_id")
    private String queryId;

    public /* synthetic */ b(String str, String str2, int i2) {
        this(new HashMap(), (i2 & 1) != 0 ? null : str, (i2 & 4) != 0 ? null : str2);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof b)) {
            return false;
        }
        b bVar = (b) obj;
        return Intrinsics.e(this.collectionId, bVar.collectionId) && Intrinsics.e(this.facets, bVar.facets) && Intrinsics.e(this.queryId, bVar.queryId);
    }

    public final int hashCode() {
        String str = this.collectionId;
        int iD = androidx.activity.a.d(this.facets, (str == null ? 0 : str.hashCode()) * 31, 31);
        String str2 = this.queryId;
        return iD + (str2 != null ? str2.hashCode() : 0);
    }

    public final String toString() {
        String str = this.collectionId;
        Map<String, ? extends List<Facet>> map = this.facets;
        String str2 = this.queryId;
        StringBuilder sb = new StringBuilder("LandingPostableRequest(collectionId=");
        sb.append(str);
        sb.append(", facets=");
        sb.append(map);
        sb.append(", queryId=");
        return l.v(sb, str2, ")");
    }

    public b(HashMap map, String str, String str2) {
        map.getClass();
        this.collectionId = str;
        this.facets = map;
        this.queryId = str2;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public b() {
        String str = null;
        this(str, str, 7);
    }
}
