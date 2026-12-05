package in.swiggy.matchhours.ui.countdown;

import defpackage.w;

/* JADX INFO: loaded from: classes8.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final long f85296a;

    public a(long j2) {
        this.f85296a = j2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof a) && this.f85296a == ((a) obj).f85296a;
    }

    public final int hashCode() {
        return Long.hashCode(1000L) + (Long.hashCode(this.f85296a) * 31);
    }

    public final String toString() {
        return w.h(this.f85296a, "CountdownConfig(endTimestamp=", ", interval=1000)");
    }
}
