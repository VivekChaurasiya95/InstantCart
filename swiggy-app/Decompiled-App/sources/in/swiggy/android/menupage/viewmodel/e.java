package in.swiggy.android.menupage.viewmodel;

import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
public final class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final List f56916a;
    public final List b;

    public e(List list, List list2) {
        list.getClass();
        list2.getClass();
        this.f56916a = list;
        this.b = list2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof e)) {
            return false;
        }
        e eVar = (e) obj;
        return Intrinsics.e(this.f56916a, eVar.f56916a) && Intrinsics.e(this.b, eVar.b);
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.f56916a.hashCode() * 31);
    }

    public final String toString() {
        return "MenuDataHolder(menuItems=" + this.f56916a + ", entityList=" + this.b + ")";
    }
}
