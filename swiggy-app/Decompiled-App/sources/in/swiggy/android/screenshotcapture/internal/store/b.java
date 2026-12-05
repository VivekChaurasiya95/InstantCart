package in.swiggy.android.screenshotcapture.internal.store;

import in.swiggy.android.screenshotcapture.kit.FailureReason;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
public final class b implements d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final FailureReason f63187a;
    public final Throwable b;

    public b(FailureReason failureReason, Exception exc) {
        failureReason.getClass();
        this.f63187a = failureReason;
        this.b = exc;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof b)) {
            return false;
        }
        b bVar = (b) obj;
        return this.f63187a == bVar.f63187a && Intrinsics.e(this.b, bVar.b);
    }

    public final int hashCode() {
        int iHashCode = this.f63187a.hashCode() * 31;
        Throwable th = this.b;
        return iHashCode + (th == null ? 0 : th.hashCode());
    }

    public final String toString() {
        return "Failed(reason=" + this.f63187a + ", cause=" + this.b + ")";
    }
}
