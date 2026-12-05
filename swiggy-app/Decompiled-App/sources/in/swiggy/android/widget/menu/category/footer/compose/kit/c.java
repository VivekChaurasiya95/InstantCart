package in.swiggy.android.widget.menu.category.footer.compose.kit;

import androidx.appcompat.widget.a1;
import defpackage.w;
import in.swiggy.android.widget.compose.kit.c2;
import in.swiggy.android.widget.compose.kit.k2;
import in.swiggy.android.widget.compose.kit.l2;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes8.dex */
public final class c extends c2 {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f74899c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f74900d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final float f74901e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final float f74902f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final float f74903g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final float f74904h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final float f74905i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final float f74906j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final float f74907k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final float f74908l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final float f74909m;
    public final k2 n = new k2(1.0f);
    public final l2 o = l2.b;
    public final String p = "MenuCategoryFooterUiItem";

    public c(String str, String str2, float f2, float f3, float f4, float f5, float f6, float f7, float f8, float f9, float f10) {
        this.f74899c = str;
        this.f74900d = str2;
        this.f74901e = f2;
        this.f74902f = f3;
        this.f74903g = f4;
        this.f74904h = f5;
        this.f74905i = f6;
        this.f74906j = f7;
        this.f74907k = f8;
        this.f74908l = f9;
        this.f74909m = f10;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof c)) {
            return false;
        }
        c cVar = (c) obj;
        return Intrinsics.e(this.f74899c, cVar.f74899c) && Intrinsics.e(this.f74900d, cVar.f74900d) && Float.compare(this.f74901e, cVar.f74901e) == 0 && Float.compare(this.f74902f, cVar.f74902f) == 0 && Float.compare(this.f74903g, cVar.f74903g) == 0 && Float.compare(this.f74904h, cVar.f74904h) == 0 && Float.compare(this.f74905i, cVar.f74905i) == 0 && Float.compare(this.f74906j, cVar.f74906j) == 0 && Float.compare(this.f74907k, cVar.f74907k) == 0 && Float.compare(this.f74908l, cVar.f74908l) == 0 && Float.compare(this.f74909m, cVar.f74909m) == 0;
    }

    public final int hashCode() {
        return Float.hashCode(this.f74909m) + a1.c(this.f74908l, a1.c(this.f74907k, a1.c(this.f74906j, a1.c(this.f74905i, a1.c(this.f74904h, a1.c(this.f74903g, a1.c(this.f74902f, a1.c(this.f74901e, w.b(this.f74899c.hashCode() * 31, 31, this.f74900d), 31), 31), 31), 31), 31), 31), 31), 31);
    }

    @Override // in.swiggy.android.widget.compose.kit.c2
    public final Object i() {
        return this.p;
    }

    @Override // in.swiggy.android.widget.compose.kit.c2
    public final in.swiggy.android.widget.griddishfirst.view.di.a j() {
        return this.o;
    }

    @Override // in.swiggy.android.widget.compose.kit.c2
    public final String k() {
        return this.f74899c;
    }

    @Override // in.swiggy.android.widget.compose.kit.c2
    public final in.swiggy.android.widget.griddishfirst.view.di.a m() {
        return this.n;
    }

    public final String toString() {
        StringBuilder sbW = w.w("MenuCategoryFooterUiItem(id=", this.f74899c, ", label=", this.f74900d, ", marginStartDp=");
        com.google.android.gms.internal.ads.a.x(sbW, this.f74901e, ", marginTopDp=", this.f74902f, ", marginEndDp=");
        com.google.android.gms.internal.ads.a.x(sbW, this.f74903g, ", marginBottomDp=", this.f74904h, ", separatorHeightDp=");
        com.google.android.gms.internal.ads.a.x(sbW, this.f74905i, ", separatorPaddingStartDp=", this.f74906j, ", separatorPaddingTopDp=");
        com.google.android.gms.internal.ads.a.x(sbW, this.f74907k, ", separatorPaddingEndDp=", this.f74908l, ", separatorPaddingBottomDp=");
        return androidx.activity.a.h(this.f74909m, ")", sbW);
    }
}
