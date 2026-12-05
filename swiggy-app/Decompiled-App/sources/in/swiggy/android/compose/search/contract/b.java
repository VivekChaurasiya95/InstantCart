package in.swiggy.android.compose.search.contract;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes5.dex */
public final class b implements m {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f36046a;
    public final String b;

    public b(String str, String str2) {
        str.getClass();
        str2.getClass();
        this.f36046a = str;
        this.b = str2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof b)) {
            return false;
        }
        b bVar = (b) obj;
        return Intrinsics.e(this.f36046a, bVar.f36046a) && Intrinsics.e(this.b, bVar.b);
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.f36046a.hashCode() * 31);
    }

    public final String toString() {
        return androidx.camera.camera2.internal.l.q("ImeSearchClicked(query=", this.f36046a, ", trackingId=", this.b, ")");
    }
}
