package in.swiggy.android.widget.compose.kit;

/* JADX INFO: loaded from: classes8.dex */
public final class g1 extends a2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f69876a;

    public g1(String str) {
        this.f69876a = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof g1) && this.f69876a.equals(((g1) obj).f69876a);
    }

    public final int hashCode() {
        return this.f69876a.hashCode();
    }

    public final String toString() {
        return defpackage.w.D("ChangeBackgroundLayoutTheme(widgetId=", this.f69876a, ")");
    }
}
