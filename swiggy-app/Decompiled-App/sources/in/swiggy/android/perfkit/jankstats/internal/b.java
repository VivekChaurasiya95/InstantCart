package in.swiggy.android.perfkit.jankstats.internal;

import androidx.camera.camera2.internal.l;

/* JADX INFO: loaded from: classes6.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f61878a;
    public final long b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final h f61879c;

    public b(String str, long j2, h hVar) {
        this.f61878a = str;
        this.b = j2;
        this.f61879c = hVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof b)) {
            return false;
        }
        b bVar = (b) obj;
        return this.f61878a.equals(bVar.f61878a) && this.b == bVar.b && this.f61879c.equals(bVar.f61879c);
    }

    public final int hashCode() {
        return this.f61879c.hashCode() + l.c(this.f61878a.hashCode() * 31, 31, this.b);
    }

    public final String toString() {
        StringBuilder sbO = androidx.compose.ui.unit.a.o(this.b, "ActiveScreenVisit(token=", this.f61878a, ", startedAtMs=");
        sbO.append(", context=");
        sbO.append(this.f61879c);
        sbO.append(")");
        return sbO.toString();
    }
}
