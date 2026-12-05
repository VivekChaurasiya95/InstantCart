package in.swiggy.android.compose.search.result;

import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes5.dex */
public final class i0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Map f36889a;
    public final Map b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f36890c;

    public i0(Map map, String str, Map map2) {
        map.getClass();
        map2.getClass();
        this.f36889a = map;
        this.b = map2;
        this.f36890c = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof i0)) {
            return false;
        }
        i0 i0Var = (i0) obj;
        return Intrinsics.e(this.f36889a, i0Var.f36889a) && Intrinsics.e(this.b, i0Var.b) && Intrinsics.e(this.f36890c, i0Var.f36890c);
    }

    public final int hashCode() {
        int iD = androidx.activity.a.d(this.b, this.f36889a.hashCode() * 31, 31);
        String str = this.f36890c;
        return iD + (str == null ? 0 : str.hashCode());
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("SearchResultTabHighPriorityMetadata(context=");
        sb.append(this.f36889a);
        sb.append(", extraParams=");
        sb.append(this.b);
        sb.append(", sortBy=");
        return androidx.camera.camera2.internal.l.v(sb, this.f36890c, ")");
    }
}
