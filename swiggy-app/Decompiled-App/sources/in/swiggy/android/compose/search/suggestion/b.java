package in.swiggy.android.compose.search.suggestion;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes5.dex */
public final class b implements e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f37560a;
    public final long b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final boolean f37561c;

    public b(String str, long j2, boolean z) {
        str.getClass();
        this.f37560a = str;
        this.b = j2;
        this.f37561c = z;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof b)) {
            return false;
        }
        b bVar = (b) obj;
        return Intrinsics.e(this.f37560a, bVar.f37560a) && this.b == bVar.b && this.f37561c == bVar.f37561c;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.f37561c) + androidx.camera.camera2.internal.l.c(this.f37560a.hashCode() * 31, 31, this.b);
    }

    public final String toString() {
        return com.airbnb.lottie.compose.a.q(androidx.compose.ui.unit.a.o(this.b, "PendingEnterChanged(ownerLaunchId=", this.f37560a, ", ownerInputRevision="), ", isPending=", this.f37561c, ")");
    }
}
