package in.swiggy.android.repositories.cart.data;

import in.swiggy.android.tejas.oldapi.models.cart.b0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
public final class e extends f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final b0 f62753a;
    public final String b;

    public e(b0 b0Var, String str) {
        this.f62753a = b0Var;
        this.b = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof e)) {
            return false;
        }
        e eVar = (e) obj;
        return this.f62753a.equals(eVar.f62753a) && Intrinsics.e(this.b, eVar.b);
    }

    public final int hashCode() {
        int iHashCode = this.f62753a.hashCode() * 31;
        String str = this.b;
        return iHashCode + (str == null ? 0 : str.hashCode());
    }

    public final String toString() {
        return "Success(data=" + this.f62753a + ", cartResponseJson=" + this.b + ")";
    }
}
