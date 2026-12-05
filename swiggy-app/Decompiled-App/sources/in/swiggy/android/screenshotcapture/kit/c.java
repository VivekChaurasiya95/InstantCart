package in.swiggy.android.screenshotcapture.kit;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
public final class c implements f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final FailureReason f63331a;
    public final Throwable b;

    public c(FailureReason failureReason, Throwable th) {
        failureReason.getClass();
        this.f63331a = failureReason;
        this.b = th;
    }

    public final Throwable a() {
        return this.b;
    }

    public final FailureReason b() {
        return this.f63331a;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof c)) {
            return false;
        }
        c cVar = (c) obj;
        return this.f63331a == cVar.f63331a && Intrinsics.e(this.b, cVar.b);
    }

    public final int hashCode() {
        int iHashCode = this.f63331a.hashCode() * 31;
        Throwable th = this.b;
        return iHashCode + (th == null ? 0 : th.hashCode());
    }

    public final String toString() {
        return "Failure(reason=" + this.f63331a + ", cause=" + this.b + ")";
    }
}
