package in.swiggy.android.mndutils.navigation;

import java.util.HashMap;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
public final class d3 extends u4 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final HashMap f57250a;

    public d3(HashMap map) {
        this.f57250a = map;
    }

    public final HashMap a() {
        return this.f57250a;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof d3) && Intrinsics.e(this.f57250a, ((d3) obj).f57250a);
    }

    public final int hashCode() {
        HashMap map = this.f57250a;
        if (map == null) {
            return 0;
        }
        return map.hashCode();
    }

    public final String toString() {
        return "ShowClearCartPopUp(meta=" + this.f57250a + ")";
    }
}
