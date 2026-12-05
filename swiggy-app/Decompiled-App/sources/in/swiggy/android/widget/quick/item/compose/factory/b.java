package in.swiggy.android.widget.quick.item.compose.factory;

import in.swiggy.android.tejas.commons.oldapi.models.menu.MenuItem;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes8.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final MenuItem f76498a;
    public final boolean b;

    public b(MenuItem menuItem, boolean z) {
        menuItem.getClass();
        this.f76498a = menuItem;
        this.b = z;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof b)) {
            return false;
        }
        b bVar = (b) obj;
        return Intrinsics.e(this.f76498a, bVar.f76498a) && this.b == bVar.b;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.b) + (this.f76498a.hashCode() * 31);
    }

    public final String toString() {
        return "DishEntry(menuItem=" + this.f76498a + ", isAvailable=" + this.b + ")";
    }
}
