package in.swiggy.android.mndutils.navigation;

import java.util.HashMap;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
public final class u1 extends u4 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final HashMap f57396a;

    public u1(HashMap map) {
        this.f57396a = map;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof u1) && Intrinsics.e(this.f57396a, ((u1) obj).f57396a);
    }

    public final int hashCode() {
        HashMap map = this.f57396a;
        if (map == null) {
            return 0;
        }
        return map.hashCode();
    }

    public final String toString() {
        return "LaunchWebCart(meta=" + this.f57396a + ")";
    }
}
