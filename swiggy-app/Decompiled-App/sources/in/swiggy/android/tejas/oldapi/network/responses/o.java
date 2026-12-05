package in.swiggy.android.tejas.oldapi.network.responses;

import com.google.gson.annotations.SerializedName;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0086\b\u0018\u00002\u00020\u0001R\"\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u0005\u001a\u0004\b\u0006\u0010\u0007R\u001c\u0010\t\u001a\u0004\u0018\u00010\b8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\t\u0010\n\u001a\u0004\b\u000b\u0010\f¨\u0006\r"}, d2 = {"Lin/swiggy/android/tejas/oldapi/network/responses/o;", "", "", "Lin/swiggy/android/tejas/oldapi/network/responses/d;", "generic", "Ljava/util/List;", "b", "()Ljava/util/List;", "Lin/swiggy/android/tejas/oldapi/network/responses/i;", "edgeCacheApiConfiguration", "Lin/swiggy/android/tejas/oldapi/network/responses/i;", "a", "()Lin/swiggy/android/tejas/oldapi/network/responses/i;", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final /* data */ class o {

    @SerializedName("edge_cache_api_configuration")
    private final i edgeCacheApiConfiguration;

    @SerializedName("generic")
    private final List<d> generic;

    public o(ArrayList arrayList, i iVar) {
        this.generic = arrayList;
        this.edgeCacheApiConfiguration = iVar;
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final i getEdgeCacheApiConfiguration() {
        return this.edgeCacheApiConfiguration;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final List getGeneric() {
        return this.generic;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof o)) {
            return false;
        }
        o oVar = (o) obj;
        return Intrinsics.e(this.generic, oVar.generic) && Intrinsics.e(this.edgeCacheApiConfiguration, oVar.edgeCacheApiConfiguration);
    }

    public final int hashCode() {
        List<d> list = this.generic;
        int iHashCode = (list == null ? 0 : list.hashCode()) * 31;
        i iVar = this.edgeCacheApiConfiguration;
        return iHashCode + (iVar != null ? iVar.hashCode() : 0);
    }

    public final String toString() {
        return "LaunchConfigV2(generic=" + this.generic + ", edgeCacheApiConfiguration=" + this.edgeCacheApiConfiguration + ")";
    }
}
