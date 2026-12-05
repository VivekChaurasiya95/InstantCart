package in.swiggy.android.perfkit.memory;

/* JADX INFO: loaded from: classes6.dex */
public final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f61929a;
    public final long b;

    public c(String str, long j2) {
        this.f61929a = str;
        this.b = j2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof c)) {
            return false;
        }
        c cVar = (c) obj;
        return this.f61929a.equals(cVar.f61929a) && this.b == cVar.b;
    }

    public final int hashCode() {
        return Long.hashCode(this.b) + (this.f61929a.hashCode() * 31);
    }

    public final String toString() {
        StringBuilder sbO = androidx.compose.ui.unit.a.o(this.b, "ActiveScreen(key=", this.f61929a, ", javaHeapAtStartMb=");
        sbO.append(")");
        return sbO.toString();
    }
}
