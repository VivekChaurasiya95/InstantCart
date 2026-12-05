package in.swiggy.android.mndutils.navigation;

import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: classes6.dex */
public final class c0 extends u4 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Function1 f57238a;

    public c0(Function1 function1) {
        this.f57238a = function1;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof c0) && this.f57238a.equals(((c0) obj).f57238a);
    }

    public final int hashCode() {
        return this.f57238a.hashCode();
    }

    public final String toString() {
        return "GetCurrentScreenIndex(screenIndexGetAction=" + this.f57238a + ")";
    }
}
