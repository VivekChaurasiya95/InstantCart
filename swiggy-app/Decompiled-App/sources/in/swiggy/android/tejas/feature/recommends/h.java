package in.swiggy.android.tejas.feature.recommends;

import com.google.gson.annotations.SerializedName;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\n\b\u0086\b\u0018\u00002\u00020\u0001R$\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\bR$\u0010\t\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\t\u0010\u0004\u001a\u0004\b\n\u0010\u0006\"\u0004\b\u000b\u0010\b¨\u0006\f"}, d2 = {"Lin/swiggy/android/tejas/feature/recommends/h;", "", "Lin/swiggy/android/tejas/feature/recommends/e;", "northeast", "Lin/swiggy/android/tejas/feature/recommends/e;", "getNortheast", "()Lin/swiggy/android/tejas/feature/recommends/e;", "setNortheast", "(Lin/swiggy/android/tejas/feature/recommends/e;)V", "southwest", "getSouthwest", "setSouthwest", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final /* data */ class h {

    @SerializedName("northeast")
    private e northeast = null;

    @SerializedName("southwest")
    private e southwest = null;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof h)) {
            return false;
        }
        h hVar = (h) obj;
        return Intrinsics.e(this.northeast, hVar.northeast) && Intrinsics.e(this.southwest, hVar.southwest);
    }

    public final int hashCode() {
        e eVar = this.northeast;
        int iHashCode = (eVar == null ? 0 : eVar.hashCode()) * 31;
        e eVar2 = this.southwest;
        return iHashCode + (eVar2 != null ? eVar2.hashCode() : 0);
    }

    public final String toString() {
        return "RecommendsViewport(northeast=" + this.northeast + ", southwest=" + this.southwest + ")";
    }
}
