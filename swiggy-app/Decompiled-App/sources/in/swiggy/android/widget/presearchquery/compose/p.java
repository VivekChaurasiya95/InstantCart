package in.swiggy.android.widget.presearchquery.compose;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes8.dex */
public final class p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f76229a;
    public final boolean b;

    public p(String str, boolean z) {
        str.getClass();
        this.f76229a = str;
        this.b = z;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof p)) {
            return false;
        }
        p pVar = (p) obj;
        return Intrinsics.e(this.f76229a, pVar.f76229a) && this.b == pVar.b;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.b) + (this.f76229a.hashCode() * 31);
    }

    public final String toString() {
        return com.google.android.gms.internal.ads.a.g("PreSearchQueryTitleSegment(text=", this.f76229a, ", emphasized=", this.b, ")");
    }
}
