package in.swiggy.android.menupage.subpages.outletselector.fragment.navigation;

import java.util.HashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
public final class d extends f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Map f56612a;

    public d(HashMap map) {
        this.f56612a = map;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof d) && Intrinsics.e(this.f56612a, ((d) obj).f56612a);
    }

    public final int hashCode() {
        Map map = this.f56612a;
        if (map == null) {
            return 0;
        }
        return map.hashCode();
    }

    public final String toString() {
        return "ShowMoreOutlet(extras=" + this.f56612a + ")";
    }
}
