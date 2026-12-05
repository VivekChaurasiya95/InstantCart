package in.swiggy.android.compose.search.result;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes5.dex */
public final class a0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f36546a;
    public final String b;

    public a0(String str, String str2) {
        str.getClass();
        this.f36546a = str;
        this.b = str2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a0)) {
            return false;
        }
        a0 a0Var = (a0) obj;
        return Intrinsics.e(this.f36546a, a0Var.f36546a) && Intrinsics.e(this.b, a0Var.b);
    }

    public final int hashCode() {
        int iHashCode = this.f36546a.hashCode() * 31;
        String str = this.b;
        return iHashCode + (str == null ? 0 : str.hashCode());
    }

    public final String toString() {
        return androidx.camera.camera2.internal.l.q("SearchResultRedirection(type=", this.f36546a, ", link=", this.b, ")");
    }
}
