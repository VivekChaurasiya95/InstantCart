package in.swiggy.android.perfkit.startup.internal.app_lifecycle;

import defpackage.w;

/* JADX INFO: loaded from: classes.dex */
public final class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final long f62067a;

    public d(long j2) {
        this.f62067a = j2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof d) && this.f62067a == ((d) obj).f62067a;
    }

    public final int hashCode() {
        return Long.hashCode(this.f62067a);
    }

    public final String toString() {
        return w.h(this.f62067a, "OnResumeRecord(start=", ")");
    }
}
