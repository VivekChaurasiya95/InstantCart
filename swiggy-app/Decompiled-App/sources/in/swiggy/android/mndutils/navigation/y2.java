package in.swiggy.android.mndutils.navigation;

/* JADX INFO: loaded from: classes6.dex */
public final class y2 extends u4 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final in.swiggy.android.mndutils.model.m f57430a;

    public y2(in.swiggy.android.mndutils.model.m mVar) {
        this.f57430a = mVar;
    }

    public final in.swiggy.android.mndutils.model.m a() {
        return this.f57430a;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof y2) && this.f57430a.equals(((y2) obj).f57430a);
    }

    public final int hashCode() {
        return this.f57430a.hashCode();
    }

    public final String toString() {
        return "SetToolBarData(toolbarData=" + this.f57430a + ")";
    }
}
