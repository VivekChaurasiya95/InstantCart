package in.swiggy.android.menupage.usecase;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f56699a;
    public final long b;

    public b(String str, long j2) {
        str.getClass();
        this.f56699a = str;
        this.b = j2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof b)) {
            return false;
        }
        b bVar = (b) obj;
        return Intrinsics.e(this.f56699a, bVar.f56699a) && this.b == bVar.b;
    }

    public final int hashCode() {
        return Long.hashCode(this.b) + (this.f56699a.hashCode() * 31);
    }

    public final String toString() {
        StringBuilder sbO = androidx.compose.ui.unit.a.o(this.b, "LpgPresentation(lottieUrl=", this.f56699a, ", autoDismissAfterMs=");
        sbO.append(")");
        return sbO.toString();
    }
}
