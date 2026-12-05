package in.swiggy.android.mndutils.navigation;

import java.util.HashMap;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
public final class q1 extends u4 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final HashMap f57359a;

    public q1(HashMap map) {
        this.f57359a = map;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof q1) && Intrinsics.e(this.f57359a, ((q1) obj).f57359a);
    }

    public final int hashCode() {
        HashMap map = this.f57359a;
        if (map == null) {
            return 0;
        }
        return map.hashCode();
    }

    public final String toString() {
        return "LaunchShareIntent(meta=" + this.f57359a + ")";
    }
}
