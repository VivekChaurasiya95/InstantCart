package in.swiggy.android.compose.search.result.overlays;

import com.swiggy.assure.v1.x0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes5.dex */
public final class p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f37100a;
    public final String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final boolean f37101c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final boolean f37102d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final boolean f37103e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final String f37104f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final in.swiggy.android.dls.imageloading.a f37105g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final androidx.compose.ui.graphics.i f37106h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final in.swiggy.android.accounts.components.ui.header.m f37107i;

    public p(String str, String str2, boolean z, boolean z2, boolean z3, String str3, in.swiggy.android.dls.imageloading.a aVar, androidx.compose.ui.graphics.i iVar, in.swiggy.android.accounts.components.ui.header.m mVar) {
        aVar.getClass();
        this.f37100a = str;
        this.b = str2;
        this.f37101c = z;
        this.f37102d = z2;
        this.f37103e = z3;
        this.f37104f = str3;
        this.f37105g = aVar;
        this.f37106h = iVar;
        this.f37107i = mVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof p) {
            p pVar = (p) obj;
            return this.f37100a.equals(pVar.f37100a) && this.b.equals(pVar.b) && this.f37101c == pVar.f37101c && this.f37102d == pVar.f37102d && this.f37103e == pVar.f37103e && this.f37104f.equals(pVar.f37104f) && Intrinsics.e(this.f37105g, pVar.f37105g) && this.f37106h == pVar.f37106h && this.f37107i == pVar.f37107i;
        }
        return false;
    }

    public final int hashCode() {
        return this.f37107i.hashCode() + ((this.f37106h.hashCode() + x0.b(this.f37105g, defpackage.w.b(defpackage.w.c(defpackage.w.c(defpackage.w.c(defpackage.w.b(this.f37100a.hashCode() * 31, 31, this.b), 31, this.f37101c), 31, this.f37102d), 31, this.f37103e), 31, this.f37104f), 31)) * 31);
    }

    public final String toString() {
        StringBuilder sbW = defpackage.w.w("SearchCategoryItemState(title=", this.f37100a, ", subtitle=", this.b, ", selected=");
        com.airbnb.lottie.compose.a.A(sbW, this.f37101c, ", isInstamart=", this.f37102d, ", isLastItem=");
        androidx.compose.ui.unit.a.B(sbW, this.f37103e, ", imageUrl=", this.f37104f, ", imageBuilder=");
        sbW.append(this.f37105g);
        sbW.append(", placeholder=");
        sbW.append(this.f37106h);
        sbW.append(", onClick=");
        sbW.append(this.f37107i);
        sbW.append(")");
        return sbW.toString();
    }
}
