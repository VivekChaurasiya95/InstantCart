package in.swiggy.android.compose.search.suggestion;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes5.dex */
public final class i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f37576a;
    public final String b;

    public i(String str, String str2) {
        str.getClass();
        str2.getClass();
        this.f37576a = str;
        this.b = str2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof i)) {
            return false;
        }
        i iVar = (i) obj;
        return Intrinsics.e(this.f37576a, iVar.f37576a) && Intrinsics.e(this.b, iVar.b);
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.f37576a.hashCode() * 31);
    }

    public final String toString() {
        return androidx.camera.camera2.internal.l.q("Draft(rawQuery=", this.f37576a, ", trackingId=", this.b, ")");
    }
}
