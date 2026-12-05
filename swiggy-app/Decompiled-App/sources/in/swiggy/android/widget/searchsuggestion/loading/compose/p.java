package in.swiggy.android.widget.searchsuggestion.loading.compose;

import defpackage.w;

/* JADX INFO: loaded from: classes8.dex */
public final class p implements q {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f78262a;

    public p(String str) {
        this.f78262a = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof p) && this.f78262a.equals(((p) obj).f78262a);
    }

    public final int hashCode() {
        return this.f78262a.hashCode();
    }

    public final String toString() {
        return w.D("Url(value=", this.f78262a, ")");
    }
}
