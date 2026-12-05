package in.swiggy.android.tejas.feature.search.request.srp;

import com.google.gson.annotations.SerializedName;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0005\b\u0086\b\u0018\u00002\u00020\u0001R\"\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u0005\u001a\u0004\b\u0006\u0010\u0007R\u001c\u0010\t\u001a\u0004\u0018\u00010\b8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\t\u0010\n\u001a\u0004\b\u000b\u0010\f¨\u0006\r"}, d2 = {"Lin/swiggy/android/tejas/feature/search/request/srp/d;", "", "", "Lin/swiggy/android/tejas/feature/search/request/srp/b;", "facets", "Ljava/util/List;", "getFacets", "()Ljava/util/List;", "", "sortKey", "Ljava/lang/String;", "getSortKey", "()Ljava/lang/String;", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final /* data */ class d {

    @SerializedName("facets")
    private final List<b> facets;

    @SerializedName("sort_attribute")
    private final String sortKey;

    public d(String str, ArrayList arrayList) {
        this.facets = arrayList;
        this.sortKey = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof d)) {
            return false;
        }
        d dVar = (d) obj;
        return Intrinsics.e(this.facets, dVar.facets) && Intrinsics.e(this.sortKey, dVar.sortKey);
    }

    public final int hashCode() {
        List<b> list = this.facets;
        int iHashCode = (list == null ? 0 : list.hashCode()) * 31;
        String str = this.sortKey;
        return iHashCode + (str != null ? str.hashCode() : 0);
    }

    public final String toString() {
        return "InstamartRequestBody(facets=" + this.facets + ", sortKey=" + this.sortKey + ")";
    }

    public d() {
        this(null, null);
    }
}
