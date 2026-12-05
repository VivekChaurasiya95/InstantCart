package in.swiggy.android.screenshotcapture.internal.capture;

import in.swiggy.android.screenshotcapture.kit.FailureReason;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
public final class b implements e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final FailureReason f63032a;
    public final Throwable b;

    public b(FailureReason failureReason, Throwable th) {
        failureReason.getClass();
        this.f63032a = failureReason;
        this.b = th;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof b)) {
            return false;
        }
        b bVar = (b) obj;
        return this.f63032a == bVar.f63032a && Intrinsics.e(this.b, bVar.b);
    }

    public final int hashCode() {
        int iHashCode = this.f63032a.hashCode() * 31;
        Throwable th = this.b;
        return iHashCode + (th == null ? 0 : th.hashCode());
    }

    public final String toString() {
        return "Failed(reason=" + this.f63032a + ", cause=" + this.b + ")";
    }
}
