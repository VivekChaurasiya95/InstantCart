package in.swiggy.android.screenshotcapture.internal.upload;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
public final class e implements g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Integer f63290a;
    public final Throwable b;

    public /* synthetic */ e(Integer num, Throwable th, int i2) {
        this((i2 & 1) != 0 ? null : num, (i2 & 2) != 0 ? null : th);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof e)) {
            return false;
        }
        e eVar = (e) obj;
        return Intrinsics.e(this.f63290a, eVar.f63290a) && Intrinsics.e(this.b, eVar.b);
    }

    public final int hashCode() {
        Integer num = this.f63290a;
        int iHashCode = (num == null ? 0 : num.hashCode()) * 31;
        Throwable th = this.b;
        return iHashCode + (th != null ? th.hashCode() : 0);
    }

    public final String toString() {
        return "Retryable(code=" + this.f63290a + ", cause=" + this.b + ")";
    }

    public e(Integer num, Throwable th) {
        this.f63290a = num;
        this.b = th;
    }
}
