package in.swiggy.android.perfkit.startup.internal.data;

import defpackage.w;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
public final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final long f62102a;
    public final String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Long f62103c;

    public c(long j2, String str, Long l2) {
        this.f62102a = j2;
        this.b = str;
        this.f62103c = l2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof c)) {
            return false;
        }
        c cVar = (c) obj;
        return this.f62102a == cVar.f62102a && this.b.equals(cVar.b) && Intrinsics.e(this.f62103c, cVar.f62103c);
    }

    public final int hashCode() {
        int iB = w.b(Long.hashCode(this.f62102a) * 31, 31, this.b);
        Long l2 = this.f62103c;
        return iB + (l2 == null ? 0 : l2.hashCode());
    }

    public final String toString() {
        return "LaunchInProgress(startUptimeMillis=" + this.f62102a + ", activityHash=" + this.b + ", invisibleDurationRealtimeMillis=" + this.f62103c + ")";
    }
}
