package in.swiggy.android.widget.searchlanding.loading.compose;

import defpackage.w;

/* JADX INFO: loaded from: classes8.dex */
public final class m {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f78172a;

    public m(String str) {
        this.f78172a = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof m) && this.f78172a.equals(((m) obj).f78172a);
    }

    public final int hashCode() {
        return this.f78172a.hashCode();
    }

    public final String toString() {
        return w.D("Url(value=", this.f78172a, ")");
    }
}
