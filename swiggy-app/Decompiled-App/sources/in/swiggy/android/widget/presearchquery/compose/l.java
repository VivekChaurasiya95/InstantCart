package in.swiggy.android.widget.presearchquery.compose;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes8.dex */
public final class l implements m {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f76222a;
    public final PreSearchQueryIconTint b;

    public l(String str, PreSearchQueryIconTint preSearchQueryIconTint) {
        str.getClass();
        this.f76222a = str;
        this.b = preSearchQueryIconTint;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof l)) {
            return false;
        }
        l lVar = (l) obj;
        return Intrinsics.e(this.f76222a, lVar.f76222a) && this.b == lVar.b;
    }

    public final int hashCode() {
        int iHashCode = this.f76222a.hashCode() * 31;
        PreSearchQueryIconTint preSearchQueryIconTint = this.b;
        return iHashCode + (preSearchQueryIconTint == null ? 0 : preSearchQueryIconTint.hashCode());
    }

    public final String toString() {
        return "Remote(url=" + this.f76222a + ", tint=" + this.b + ")";
    }
}
