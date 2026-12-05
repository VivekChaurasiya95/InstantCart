package in.swiggy.android.menucommons.datamodel;

import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: classes6.dex */
public final class m extends g1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Function1 f56077a;

    public m(Function1 function1) {
        this.f56077a = function1;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof m) && this.f56077a.equals(((m) obj).f56077a);
    }

    public final int hashCode() {
        return this.f56077a.hashCode() + 1215356747;
    }

    public final String toString() {
        return "IsBrandPagesInExpandedMode(tag=MenuFragmentViewModel, brandPagesInExpandedModeAction=" + this.f56077a + ")";
    }
}
