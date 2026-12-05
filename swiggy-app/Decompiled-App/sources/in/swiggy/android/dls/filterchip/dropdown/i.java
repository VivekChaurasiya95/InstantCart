package in.swiggy.android.dls.filterchip.dropdown;

import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
public final class i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final List f45060a;
    public final Integer b;

    public i(List list, Integer num) {
        this.f45060a = list;
        this.b = num;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof i)) {
            return false;
        }
        i iVar = (i) obj;
        return this.f45060a.equals(iVar.f45060a) && Intrinsics.e(this.b, iVar.b);
    }

    public final int hashCode() {
        int iHashCode = this.f45060a.hashCode() * 31;
        Integer num = this.b;
        return iHashCode + (num == null ? 0 : num.hashCode());
    }

    public final String toString() {
        return "RadioGroup(items=" + this.f45060a + ", selectedIndex=" + this.b + ")";
    }
}
