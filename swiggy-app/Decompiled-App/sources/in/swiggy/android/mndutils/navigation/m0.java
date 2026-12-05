package in.swiggy.android.mndutils.navigation;

import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: classes6.dex */
public final class m0 extends u4 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Function1 f57326a;

    public m0(Function1 function1) {
        this.f57326a = function1;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof m0) && this.f57326a.equals(((m0) obj).f57326a);
    }

    public final int hashCode() {
        return this.f57326a.hashCode();
    }

    public final String toString() {
        return "IsLocationHalfCardVisible(halfCardVisibilityCallback=" + this.f57326a + ")";
    }
}
