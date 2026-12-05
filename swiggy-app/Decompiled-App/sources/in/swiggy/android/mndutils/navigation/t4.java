package in.swiggy.android.mndutils.navigation;

import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: classes6.dex */
public final class t4 extends u4 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Function1 f57387a;

    public t4(Function1 function1) {
        this.f57387a = function1;
    }

    public final Function1 a() {
        return this.f57387a;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof t4) && this.f57387a.equals(((t4) obj).f57387a);
    }

    public final int hashCode() {
        return this.f57387a.hashCode();
    }

    public final String toString() {
        return "UpdatePNPermission(updatePermissionCallback=" + this.f57387a + ")";
    }
}
