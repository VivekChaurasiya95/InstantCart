package in.swiggy.android.compose.search.result;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes5.dex */
public final class d implements e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f36586a;
    public final long b;

    public d(String str, long j2) {
        str.getClass();
        this.f36586a = str;
        this.b = j2;
    }

    @Override // in.swiggy.android.compose.search.result.e
    public final long a() {
        return this.b;
    }

    @Override // in.swiggy.android.compose.search.result.e
    public final String b() {
        return this.f36586a;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof d)) {
            return false;
        }
        d dVar = (d) obj;
        return Intrinsics.e(this.f36586a, dVar.f36586a) && this.b == dVar.b;
    }

    public final int hashCode() {
        return Long.hashCode(this.b) + (this.f36586a.hashCode() * 31);
    }

    public final String toString() {
        StringBuilder sbO = androidx.compose.ui.unit.a.o(this.b, "ResultsAvailable(launchId=", this.f36586a, ", sessionId=");
        sbO.append(")");
        return sbO.toString();
    }
}
