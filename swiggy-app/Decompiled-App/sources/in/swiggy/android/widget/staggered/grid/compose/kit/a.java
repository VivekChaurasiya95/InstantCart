package in.swiggy.android.widget.staggered.grid.compose.kit;

import defpackage.w;

/* JADX INFO: loaded from: classes8.dex */
public final class a implements d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f78694a;

    public a(String str) {
        this.f78694a = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof a) && this.f78694a.equals(((a) obj).f78694a);
    }

    public final int hashCode() {
        return this.f78694a.hashCode();
    }

    public final String toString() {
        return w.D("Image(imageId=", this.f78694a, ")");
    }
}
