package in.swiggy.android.composer.feature.referral.data;

import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes5.dex */
public final class s extends t {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final List f38280a;
    public final n0 b;

    public s(List list, n0 n0Var) {
        list.getClass();
        this.f38280a = list;
        this.b = n0Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof s)) {
            return false;
        }
        s sVar = (s) obj;
        return Intrinsics.e(this.f38280a, sVar.f38280a) && Intrinsics.e(this.b, sVar.b);
    }

    public final int hashCode() {
        int iHashCode = this.f38280a.hashCode() * 31;
        n0 n0Var = this.b;
        return iHashCode + (n0Var == null ? 0 : n0Var.hashCode());
    }

    public final String toString() {
        return "Success(data=" + this.f38280a + ", pageConfig=" + this.b + ")";
    }
}
