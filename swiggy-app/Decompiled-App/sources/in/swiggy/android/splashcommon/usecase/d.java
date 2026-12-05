package in.swiggy.android.splashcommon.usecase;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes7.dex */
public final class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final long f64571a;
    public final in.swiggy.koordinates.core.c b;

    public d(long j2, in.swiggy.koordinates.core.c cVar) {
        cVar.getClass();
        this.f64571a = j2;
        this.b = cVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof d)) {
            return false;
        }
        d dVar = (d) obj;
        return this.f64571a == dVar.f64571a && Intrinsics.e(this.b, dVar.b);
    }

    public final int hashCode() {
        return this.b.hashCode() + (Long.hashCode(this.f64571a) * 31);
    }

    public final String toString() {
        return "StoredGeocodedAddressEntry(timestampMillis=" + this.f64571a + ", geocodedAddress=" + this.b + ")";
    }
}
