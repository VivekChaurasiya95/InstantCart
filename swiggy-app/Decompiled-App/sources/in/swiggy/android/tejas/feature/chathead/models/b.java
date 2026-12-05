package in.swiggy.android.tejas.feature.chathead.models;

import com.google.gson.annotations.SerializedName;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0086\b\u0018\u00002\u00020\u0001R\u001c\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006R\"\u0010\t\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u00078\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\t\u0010\n\u001a\u0004\b\u000b\u0010\f¨\u0006\r"}, d2 = {"Lin/swiggy/android/tejas/feature/chathead/models/b;", "", "Lin/swiggy/android/tejas/feature/chathead/models/e;", "meta", "Lin/swiggy/android/tejas/feature/chathead/models/e;", "getMeta", "()Lin/swiggy/android/tejas/feature/chathead/models/e;", "", "Lin/swiggy/android/tejas/feature/chathead/models/a;", "aggregation", "Ljava/util/List;", "a", "()Ljava/util/List;", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final /* data */ class b {

    @SerializedName("meta")
    private final e meta = null;

    @SerializedName("aggregation")
    private final List<a> aggregation = null;

    /* JADX INFO: renamed from: a, reason: from getter */
    public final List getAggregation() {
        return this.aggregation;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof b)) {
            return false;
        }
        b bVar = (b) obj;
        return Intrinsics.e(this.meta, bVar.meta) && Intrinsics.e(this.aggregation, bVar.aggregation);
    }

    public final int hashCode() {
        e eVar = this.meta;
        int iHashCode = (eVar == null ? 0 : eVar.hashCode()) * 31;
        List<a> list = this.aggregation;
        return iHashCode + (list != null ? list.hashCode() : 0);
    }

    public final String toString() {
        return "ChatHeadResponse(meta=" + this.meta + ", aggregation=" + this.aggregation + ")";
    }
}
