package in.swiggy.android.dls.compose.filterchip.dropdown;

import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
public final class f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final List f44226a;
    public final Integer b;

    public f(List list, Integer num) {
        list.getClass();
        this.f44226a = list;
        this.b = num;
    }

    public static f a(f fVar, Integer num) {
        List list = fVar.f44226a;
        list.getClass();
        return new f(list, num);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof f)) {
            return false;
        }
        f fVar = (f) obj;
        return Intrinsics.e(this.f44226a, fVar.f44226a) && Intrinsics.e(this.b, fVar.b);
    }

    public final int hashCode() {
        int iHashCode = this.f44226a.hashCode() * 31;
        Integer num = this.b;
        return iHashCode + (num == null ? 0 : num.hashCode());
    }

    public final String toString() {
        return "RadioGroup(items=" + this.f44226a + ", selectedIndex=" + this.b + ")";
    }
}
