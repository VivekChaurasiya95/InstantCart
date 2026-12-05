package in.swiggy.android.widget.searchsuggestion.loading.compose;

import defpackage.w;

/* JADX INFO: loaded from: classes8.dex */
public final class f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f78243a;
    public final int b;

    public f(int i2, int i3) {
        this.f78243a = i2;
        this.b = i3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof f)) {
            return false;
        }
        f fVar = (f) obj;
        return this.f78243a == fVar.f78243a && this.b == fVar.b;
    }

    public final int hashCode() {
        return Integer.hashCode(this.b) + (Integer.hashCode(this.f78243a) * 31);
    }

    public final String toString() {
        return w.l("SearchSuggestionLoadingLayout(rowCount=", ", topInsetDp=", this.f78243a, this.b, ")");
    }
}
