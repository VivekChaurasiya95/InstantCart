package in.swiggy.android.widget.compose.kit;

/* JADX INFO: loaded from: classes8.dex */
public final class u1 extends a2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f69971a;

    public u1(String str) {
        this.f69971a = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof u1) && this.f69971a.equals(((u1) obj).f69971a);
    }

    public final int hashCode() {
        return this.f69971a.hashCode();
    }

    public final String toString() {
        return defpackage.w.D("ShowToast(message=", this.f69971a, ")");
    }
}
