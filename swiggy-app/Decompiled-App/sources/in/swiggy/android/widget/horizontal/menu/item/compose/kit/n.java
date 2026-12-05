package in.swiggy.android.widget.horizontal.menu.item.compose.kit;

import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes8.dex */
public final class n implements q {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final List f73207a;
    public final String b;

    public n(List list, String str) {
        list.getClass();
        str.getClass();
        this.f73207a = list;
        this.b = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof n)) {
            return false;
        }
        n nVar = (n) obj;
        return Intrinsics.e(this.f73207a, nVar.f73207a) && Intrinsics.e(this.b, nVar.b);
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.f73207a.hashCode() * 31);
    }

    public final String toString() {
        return "BackendGradient(colors=" + this.f73207a + ", orientation=" + this.b + ")";
    }
}
