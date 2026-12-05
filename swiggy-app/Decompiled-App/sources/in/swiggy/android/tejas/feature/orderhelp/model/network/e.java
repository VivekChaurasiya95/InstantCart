package in.swiggy.android.tejas.feature.orderhelp.model.network;

import com.google.gson.annotations.SerializedName;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0086\b\u0018\u00002\u00020\u0001R$\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\bR*\u0010\u000b\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\t8\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u000b\u0010\f\u001a\u0004\b\r\u0010\u000e\"\u0004\b\u000f\u0010\u0010¨\u0006\u0011"}, d2 = {"Lin/swiggy/android/tejas/feature/orderhelp/model/network/e;", "", "Lin/swiggy/android/tejas/feature/orderhelp/model/network/f;", "meta", "Lin/swiggy/android/tejas/feature/orderhelp/model/network/f;", "getMeta", "()Lin/swiggy/android/tejas/feature/orderhelp/model/network/f;", "setMeta", "(Lin/swiggy/android/tejas/feature/orderhelp/model/network/f;)V", "", "Lin/swiggy/android/tejas/feature/orderhelp/model/network/d;", "data", "Ljava/util/List;", "getData", "()Ljava/util/List;", "setData", "(Ljava/util/List;)V", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final /* data */ class e {

    @SerializedName("data")
    private List<d> data;

    @SerializedName("meta")
    private f meta;

    public e() {
        ArrayList arrayList = new ArrayList();
        this.meta = null;
        this.data = arrayList;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof e)) {
            return false;
        }
        e eVar = (e) obj;
        return Intrinsics.e(this.meta, eVar.meta) && Intrinsics.e(this.data, eVar.data);
    }

    public final int hashCode() {
        f fVar = this.meta;
        int iHashCode = (fVar == null ? 0 : fVar.hashCode()) * 31;
        List<d> list = this.data;
        return iHashCode + (list != null ? list.hashCode() : 0);
    }

    public final String toString() {
        return "Issues(meta=" + this.meta + ", data=" + this.data + ")";
    }
}
