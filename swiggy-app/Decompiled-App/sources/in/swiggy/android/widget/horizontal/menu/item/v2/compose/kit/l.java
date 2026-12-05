package in.swiggy.android.widget.horizontal.menu.item.v2.compose.kit;

import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes8.dex */
public final class l implements o {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final List f73330a;
    public final String b;

    public l(List list, String str) {
        list.getClass();
        str.getClass();
        this.f73330a = list;
        this.b = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof l)) {
            return false;
        }
        l lVar = (l) obj;
        return Intrinsics.e(this.f73330a, lVar.f73330a) && Intrinsics.e(this.b, lVar.b);
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.f73330a.hashCode() * 31);
    }

    public final String toString() {
        return "BackendGradient(colors=" + this.f73330a + ", orientation=" + this.b + ")";
    }
}
