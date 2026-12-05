package in.swiggy.android.compose.search.result.filters;

import androidx.appcompat.widget.a1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes5.dex */
public final class a0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f36666a;
    public final String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f36667c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f36668d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final String f36669e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final boolean f36670f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final boolean f36671g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final SearchResultFacetType f36672h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final String f36673i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final String f36674j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final Integer f36675k;

    public a0(String str, String str2, String str3, String str4, String str5, boolean z, boolean z2, SearchResultFacetType searchResultFacetType, String str6, String str7, Integer num) {
        str.getClass();
        str2.getClass();
        str3.getClass();
        searchResultFacetType.getClass();
        this.f36666a = str;
        this.b = str2;
        this.f36667c = str3;
        this.f36668d = str4;
        this.f36669e = str5;
        this.f36670f = z;
        this.f36671g = z2;
        this.f36672h = searchResultFacetType;
        this.f36673i = str6;
        this.f36674j = str7;
        this.f36675k = num;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a0)) {
            return false;
        }
        a0 a0Var = (a0) obj;
        return Intrinsics.e(this.f36666a, a0Var.f36666a) && Intrinsics.e(this.b, a0Var.b) && Intrinsics.e(this.f36667c, a0Var.f36667c) && Intrinsics.e(this.f36668d, a0Var.f36668d) && Intrinsics.e(this.f36669e, a0Var.f36669e) && this.f36670f == a0Var.f36670f && this.f36671g == a0Var.f36671g && this.f36672h == a0Var.f36672h && Intrinsics.e(this.f36673i, a0Var.f36673i) && Intrinsics.e(this.f36674j, a0Var.f36674j) && Intrinsics.e(this.f36675k, a0Var.f36675k);
    }

    public final int hashCode() {
        int iB = defpackage.w.b(defpackage.w.b(this.f36666a.hashCode() * 31, 31, this.b), 31, this.f36667c);
        String str = this.f36668d;
        int iHashCode = (iB + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.f36669e;
        int iHashCode2 = (this.f36672h.hashCode() + defpackage.w.c(defpackage.w.c((iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31, 31, this.f36670f), 31, this.f36671g)) * 31;
        String str3 = this.f36673i;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.f36674j;
        int iHashCode4 = (iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
        Integer num = this.f36675k;
        return iHashCode4 + (num != null ? num.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sbW = defpackage.w.w("SearchResultFacet(id=", this.f36666a, ", value=", this.b, ", label=");
        androidx.compose.ui.unit.a.z(sbW, this.f36667c, ", operator=", this.f36668d, ", subtitle=");
        androidx.compose.ui.unit.a.A(sbW, this.f36669e, ", selected=", this.f36670f, ", openFilter=");
        sbW.append(this.f36671g);
        sbW.append(", facetType=");
        sbW.append(this.f36672h);
        sbW.append(", icon=");
        androidx.compose.ui.unit.a.z(sbW, this.f36673i, ", selectedIcon=", this.f36674j, ", ranking=");
        return a1.l(sbW, this.f36675k, ")");
    }
}
