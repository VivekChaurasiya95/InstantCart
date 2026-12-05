package in.swiggy.android.dls.onelabel;

import defpackage.w;

/* JADX INFO: loaded from: classes6.dex */
public final class b extends e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f45179a;

    public b(String str) {
        this.f45179a = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof b) && this.f45179a.equals(((b) obj).f45179a);
    }

    public final int hashCode() {
        return this.f45179a.hashCode();
    }

    public final String toString() {
        return w.D("WithImageAndText(bannerText=", this.f45179a, ")");
    }
}
