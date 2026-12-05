package in.swiggy.android.screenshotcapture.internal.store;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
public final class c implements d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f63188a;
    public final long b;

    public c(String str, long j2) {
        str.getClass();
        this.f63188a = str;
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
        return Intrinsics.e(this.f63188a, cVar.f63188a) && this.b == cVar.b;
    }

    public final int hashCode() {
        return Long.hashCode(this.b) + (this.f63188a.hashCode() * 31);
    }

    public final String toString() {
        StringBuilder sbO = androidx.compose.ui.unit.a.o(this.b, "Stored(screenshotId=", this.f63188a, ", fileSizeBytes=");
        sbO.append(")");
        return sbO.toString();
    }
}
