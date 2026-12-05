package in.swiggy.android.network.dns;

import androidx.camera.camera2.internal.l;
import in.swiggy.android.tejas.dns.DnsServer;

/* JADX INFO: loaded from: classes6.dex */
public final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final DnsServer f60208a;
    public final long b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final float f60209c;

    public c(DnsServer dnsServer, long j2, float f2) {
        this.f60208a = dnsServer;
        this.b = j2;
        this.f60209c = f2;
    }

    public final DnsServer a() {
        return this.f60208a;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof c)) {
            return false;
        }
        c cVar = (c) obj;
        return this.f60208a == cVar.f60208a && this.b == cVar.b && Float.compare(this.f60209c, cVar.f60209c) == 0;
    }

    public final int hashCode() {
        return Float.hashCode(this.f60209c) + l.c(this.f60208a.hashCode() * 31, 31, this.b);
    }

    public final String toString() {
        return "OrderedDnsServer(server=" + this.f60208a + ", point=" + this.b + ", responseTimeAverage=" + this.f60209c + ")";
    }
}
