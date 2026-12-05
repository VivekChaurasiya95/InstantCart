package in.swiggy.android.menucommons.datamodel;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
public final class r extends g1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f56091a;
    public final Function0 b;

    public r(String str, Function0 function0) {
        str.getClass();
        this.f56091a = str;
        this.b = function0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof r)) {
            return false;
        }
        r rVar = (r) obj;
        return Intrinsics.e(this.f56091a, rVar.f56091a) && this.b.equals(rVar.b);
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.f56091a.hashCode() * 31);
    }

    public final String toString() {
        return "LaunchCreateGroupOrder(restaurantId=" + this.f56091a + ", refreshMenu=" + this.b + ")";
    }
}
