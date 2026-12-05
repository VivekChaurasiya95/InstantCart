package in.swiggy.android.mndutils.navigation;

import in.swiggy.android.nudgeFramework.Nudge;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
public final class b4 extends u4 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Nudge f57236a;

    public b4(Nudge nudge) {
        nudge.getClass();
        this.f57236a = nudge;
    }

    public final Nudge a() {
        return this.f57236a;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof b4) && Intrinsics.e(this.f57236a, ((b4) obj).f57236a);
    }

    public final int hashCode() {
        return this.f57236a.hashCode();
    }

    public final String toString() {
        return "ShowSmartAddressNudge(nudge=" + this.f57236a + ")";
    }
}
