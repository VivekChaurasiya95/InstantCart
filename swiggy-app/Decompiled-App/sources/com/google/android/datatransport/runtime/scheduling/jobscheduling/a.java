package com.google.android.datatransport.runtime.scheduling.jobscheduling;

import com.google.android.datatransport.Priority;
import java.util.HashMap;

/* JADX INFO: loaded from: classes.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final com.google.android.datatransport.runtime.time.a f16785a;
    public final HashMap b;

    public a(com.google.android.datatransport.runtime.time.a aVar, HashMap map) {
        this.f16785a = aVar;
        this.b = map;
    }

    public final long a(Priority priority, long j2, int i2) {
        long jE = j2 - this.f16785a.e();
        b bVar = (b) this.b.get(priority);
        long j3 = bVar.f16786a;
        int i3 = i2 - 1;
        return Math.min(Math.max((long) (Math.pow(3.0d, i3) * j3 * Math.max(1.0d, Math.log(10000.0d) / Math.log((j3 > 1 ? j3 : 2L) * ((long) i3)))), jE), bVar.b);
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        return this.f16785a.equals(aVar.f16785a) && this.b.equals(aVar.b);
    }

    public final int hashCode() {
        return this.b.hashCode() ^ ((this.f16785a.hashCode() ^ 1000003) * 1000003);
    }

    public final String toString() {
        return "SchedulerConfig{clock=" + this.f16785a + ", values=" + this.b + "}";
    }
}
