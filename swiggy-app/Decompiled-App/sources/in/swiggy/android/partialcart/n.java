package in.swiggy.android.partialcart;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
public final class n {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f61695a;
    public final long b;

    public n(String str, long j2) {
        this.f61695a = str;
        this.b = j2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof n)) {
            return false;
        }
        n nVar = (n) obj;
        return Intrinsics.e(this.f61695a, nVar.f61695a) && this.b == nVar.b;
    }

    public final int hashCode() {
        String str = this.f61695a;
        return Long.hashCode(this.b) + ((str == null ? 0 : str.hashCode()) * 31);
    }

    public final String toString() {
        StringBuilder sbO = androidx.compose.ui.unit.a.o(this.b, "ClosingCrouton(message=", this.f61695a, ", endTimestampMs=");
        sbO.append(")");
        return sbO.toString();
    }
}
