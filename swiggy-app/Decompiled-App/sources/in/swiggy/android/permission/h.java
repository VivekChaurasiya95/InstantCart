package in.swiggy.android.permission;

import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
public final class h extends j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Map f62169a;

    public h(Map map) {
        map.getClass();
        this.f62169a = map;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof h) && Intrinsics.e(this.f62169a, ((h) obj).f62169a);
    }

    public final int hashCode() {
        return this.f62169a.hashCode();
    }

    public final String toString() {
        return "PermissionLost(result=" + this.f62169a + ")";
    }
}
