package in.swiggy.android.mndutils.navigation;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
public final class n3 extends u4 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f57341a;
    public final String b;

    public n3(String str, String str2) {
        this.f57341a = str;
        this.b = str2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof n3)) {
            return false;
        }
        n3 n3Var = (n3) obj;
        return Intrinsics.e(this.f57341a, n3Var.f57341a) && Intrinsics.e(this.b, n3Var.b);
    }

    public final int hashCode() {
        String str = this.f57341a;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.b;
        return iHashCode + (str2 != null ? str2.hashCode() : 0);
    }

    public final String toString() {
        return androidx.camera.camera2.internal.l.q("ShowImageStaticHc(title=", this.f57341a, ", imageId=", this.b, ")");
    }
}
