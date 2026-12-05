package in.swiggy.android.menucommons.intefaces;

import in.swiggy.android.tejas.commons.oldapi.models.menu.MenuScrollConfig;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f56130a;
    public final MenuScrollConfig b;

    public b(String str, MenuScrollConfig menuScrollConfig) {
        str.getClass();
        this.f56130a = str;
        this.b = menuScrollConfig;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof b)) {
            return false;
        }
        b bVar = (b) obj;
        return Intrinsics.e(this.f56130a, bVar.f56130a) && Intrinsics.e(this.b, bVar.b);
    }

    public final int hashCode() {
        int iHashCode = this.f56130a.hashCode() * 31;
        MenuScrollConfig menuScrollConfig = this.b;
        return iHashCode + (menuScrollConfig == null ? 0 : menuScrollConfig.hashCode());
    }

    public final String toString() {
        return "CurrentMenuItemData(menuItemId=" + this.f56130a + ", menuItemScrollConfig=" + this.b + ")";
    }
}
