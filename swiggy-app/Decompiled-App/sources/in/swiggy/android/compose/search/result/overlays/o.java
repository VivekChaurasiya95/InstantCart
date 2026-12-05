package in.swiggy.android.compose.search.result.overlays;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes5.dex */
public final class o {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f37094a;
    public final String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f37095c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final boolean f37096d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final boolean f37097e;

    public o(String str, String str2, String str3, boolean z, boolean z2) {
        str.getClass();
        this.f37094a = str;
        this.b = str2;
        this.f37095c = str3;
        this.f37096d = z;
        this.f37097e = z2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof o)) {
            return false;
        }
        o oVar = (o) obj;
        return Intrinsics.e(this.f37094a, oVar.f37094a) && Intrinsics.e(this.b, oVar.b) && Intrinsics.e(this.f37095c, oVar.f37095c) && this.f37096d == oVar.f37096d && this.f37097e == oVar.f37097e;
    }

    public final int hashCode() {
        int iHashCode = this.f37094a.hashCode() * 31;
        String str = this.b;
        return Boolean.hashCode(this.f37097e) + defpackage.w.c(defpackage.w.c(defpackage.w.b((iHashCode + (str == null ? 0 : str.hashCode())) * 31, 31, this.f37095c), 31, this.f37096d), 31, false);
    }

    public final String toString() {
        StringBuilder sbW = defpackage.w.w("SearchCategoryHeaderState(text=", this.f37094a, ", categoryLabel=", this.b, ", prefix=");
        androidx.compose.ui.unit.a.A(sbW, this.f37095c, ", showArrow=", this.f37096d, ", equitable=false, importantForAccessibility=");
        return defpackage.w.q(sbW, this.f37097e, ")");
    }
}
