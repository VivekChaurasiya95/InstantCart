package in.swiggy.android.tejas.oldapi.network.responses;

import java.util.HashMap;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes7.dex */
public final class r {
    private final HashMap<String, String> appConfigList;
    private final o configV2;
    private final q launchData;

    public r(q qVar, o oVar, HashMap map) {
        this.launchData = qVar;
        this.configV2 = oVar;
        this.appConfigList = map;
    }

    public final HashMap a() {
        return this.appConfigList;
    }

    public final o b() {
        return this.configV2;
    }

    public final q c() {
        return this.launchData;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof r)) {
            return false;
        }
        r rVar = (r) obj;
        return Intrinsics.e(this.launchData, rVar.launchData) && Intrinsics.e(this.configV2, rVar.configV2) && Intrinsics.e(this.appConfigList, rVar.appConfigList);
    }

    public final int hashCode() {
        q qVar = this.launchData;
        int iHashCode = (qVar == null ? 0 : qVar.hashCode()) * 31;
        o oVar = this.configV2;
        int iHashCode2 = (iHashCode + (oVar == null ? 0 : oVar.hashCode())) * 31;
        HashMap<String, String> map = this.appConfigList;
        return iHashCode2 + (map != null ? map.hashCode() : 0);
    }

    public final String toString() {
        return "LaunchDataWithConfigV2(launchData=" + this.launchData + ", configV2=" + this.configV2 + ", appConfigList=" + this.appConfigList + ")";
    }
}
