package in.swiggy.android.compose.search.result.filters;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes5.dex */
public final class f0 implements g0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f36710a;
    public final String b;

    public f0(String str, String str2) {
        str.getClass();
        str2.getClass();
        this.f36710a = str;
        this.b = str2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof f0)) {
            return false;
        }
        f0 f0Var = (f0) obj;
        return Intrinsics.e(this.f36710a, f0Var.f36710a) && Intrinsics.e(this.b, f0Var.b);
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.f36710a.hashCode() * 31);
    }

    public final String toString() {
        return androidx.camera.camera2.internal.l.q("SortSelected(chipId=", this.f36710a, ", sortKey=", this.b, ")");
    }
}
