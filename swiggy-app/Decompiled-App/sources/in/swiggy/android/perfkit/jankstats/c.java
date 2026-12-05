package in.swiggy.android.perfkit.jankstats;

import com.swiggy.assure.v1.x0;
import defpackage.w;

/* JADX INFO: loaded from: classes6.dex */
public final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final boolean f61869a;
    public final boolean b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final boolean f61870c;

    public c(boolean z, boolean z2, boolean z3) {
        this.f61869a = z;
        this.b = z2;
        this.f61870c = z3;
    }

    public final boolean a() {
        return this.f61870c;
    }

    public final boolean b() {
        return this.f61869a;
    }

    public final boolean c() {
        return this.b;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof c)) {
            return false;
        }
        c cVar = (c) obj;
        return this.f61869a == cVar.f61869a && this.b == cVar.b && this.f61870c == cVar.f61870c;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.f61870c) + w.c(Boolean.hashCode(this.f61869a) * 31, 31, this.b);
    }

    public final String toString() {
        return w.q(x0.q("JankMonitorConfig(enableRVMonitoring=", ", enableScreenMemoryMetrics=", ", enableMemoryAnomalyEvents=", this.f61869a, this.b), this.f61870c, ")");
    }
}
