package in.swiggy.android.search.query.compose;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes7.dex */
public final class p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f63470a;
    public final long b;

    public p(String str, long j2) {
        str.getClass();
        this.f63470a = str;
        this.b = j2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof p)) {
            return false;
        }
        p pVar = (p) obj;
        return Intrinsics.e(this.f63470a, pVar.f63470a) && this.b == pVar.b;
    }

    public final int hashCode() {
        return Long.hashCode(this.b) + (this.f63470a.hashCode() * 31);
    }

    public final String toString() {
        StringBuilder sbO = androidx.compose.ui.unit.a.o(this.b, "SearchQueryHintFrame(text=", this.f63470a, ", transitionKey=");
        sbO.append(")");
        return sbO.toString();
    }
}
