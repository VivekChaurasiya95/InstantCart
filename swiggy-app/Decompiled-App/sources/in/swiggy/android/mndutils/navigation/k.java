package in.swiggy.android.mndutils.navigation;

import in.swiggy.android.commons.utils.imageutil.BusinessLine;
import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: classes6.dex */
public final class k extends u4 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final in.swiggy.android.widget.instamart.item.grid.viewModel.e f57309a;
    public final BusinessLine b;

    public k(in.swiggy.android.widget.instamart.item.grid.viewModel.e eVar, BusinessLine businessLine) {
        businessLine.getClass();
        this.f57309a = eVar;
        this.b = businessLine;
    }

    public final BusinessLine a() {
        return this.b;
    }

    public final Function1 b() {
        return this.f57309a;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof k) {
            k kVar = (k) obj;
            if (this.f57309a == kVar.f57309a && this.b == kVar.b) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.f57309a.hashCode() * 31);
    }

    public final String toString() {
        return "CheckAndRequestPNPermission(permissionCallback=" + this.f57309a + ", businessLine=" + this.b + ")";
    }
}
