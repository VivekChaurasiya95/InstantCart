package in.swiggy.android.analytics.newrelic;

import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes3.dex */
public final class k {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final long f30102a;
    public final HashMap b;

    public k(long j2, HashMap map) {
        this.f30102a = j2;
        this.b = map;
    }

    public final Map a() {
        return this.b;
    }

    public final long b() {
        return this.f30102a;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof k)) {
            return false;
        }
        k kVar = (k) obj;
        return this.f30102a == kVar.f30102a && this.b.equals(kVar.b);
    }

    public final int hashCode() {
        return this.b.hashCode() + (Long.hashCode(this.f30102a) * 31);
    }

    public final String toString() {
        return "InteractionData(startTime=" + this.f30102a + ", attrs=" + this.b + ")";
    }
}
