package in.swiggy.android.widget.primary.filters.compose.kit;

import androidx.appcompat.widget.a1;
import defpackage.w;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes8.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f76356a;
    public final String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f76357c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f76358d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final String f76359e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final String f76360f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final boolean f76361g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final boolean f76362h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final boolean f76363i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final boolean f76364j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final PrimaryFilterFacetBehavior f76365k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final PrimaryFilterViewType f76366l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final float f76367m;
    public final float n;
    public final float o;
    public final int p;
    public final boolean q;
    public final int r;
    public final String s;
    public final String t;
    public final String u;
    public final d v;
    public final a w;

    public b(String str, String str2, String str3, String str4, String str5, String str6, boolean z, boolean z2, boolean z3, boolean z4, PrimaryFilterFacetBehavior primaryFilterFacetBehavior, PrimaryFilterViewType primaryFilterViewType, float f2, float f3, float f4, int i2, boolean z5, int i3, String str7, String str8, String str9, d dVar, a aVar) {
        androidx.compose.ui.unit.a.w(str, str2, str3, str5, str6);
        primaryFilterFacetBehavior.getClass();
        primaryFilterViewType.getClass();
        str7.getClass();
        str8.getClass();
        str9.getClass();
        this.f76356a = str;
        this.b = str2;
        this.f76357c = str3;
        this.f76358d = str4;
        this.f76359e = str5;
        this.f76360f = str6;
        this.f76361g = z;
        this.f76362h = z2;
        this.f76363i = z3;
        this.f76364j = z4;
        this.f76365k = primaryFilterFacetBehavior;
        this.f76366l = primaryFilterViewType;
        this.f76367m = f2;
        this.n = f3;
        this.o = f4;
        this.p = i2;
        this.q = z5;
        this.r = i3;
        this.s = str7;
        this.t = str8;
        this.u = str9;
        this.v = dVar;
        this.w = aVar;
    }

    public static b a(b bVar, boolean z) {
        String str = bVar.f76356a;
        String str2 = bVar.b;
        String str3 = bVar.f76357c;
        String str4 = bVar.f76358d;
        String str5 = bVar.f76359e;
        String str6 = bVar.f76360f;
        boolean z2 = bVar.f76362h;
        boolean z3 = bVar.f76363i;
        boolean z4 = bVar.f76364j;
        PrimaryFilterFacetBehavior primaryFilterFacetBehavior = bVar.f76365k;
        PrimaryFilterViewType primaryFilterViewType = bVar.f76366l;
        float f2 = bVar.f76367m;
        float f3 = bVar.n;
        float f4 = bVar.o;
        int i2 = bVar.p;
        boolean z5 = bVar.q;
        int i3 = bVar.r;
        String str7 = bVar.s;
        String str8 = bVar.t;
        String str9 = bVar.u;
        d dVar = bVar.v;
        a aVar = bVar.w;
        androidx.compose.ui.unit.a.w(str, str2, str3, str5, str6);
        primaryFilterFacetBehavior.getClass();
        primaryFilterViewType.getClass();
        str7.getClass();
        str8.getClass();
        str9.getClass();
        return new b(str, str2, str3, str4, str5, str6, z, z2, z3, z4, primaryFilterFacetBehavior, primaryFilterViewType, f2, f3, f4, i2, z5, i3, str7, str8, str9, dVar, aVar);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof b)) {
            return false;
        }
        b bVar = (b) obj;
        return Intrinsics.e(this.f76356a, bVar.f76356a) && Intrinsics.e(this.b, bVar.b) && Intrinsics.e(this.f76357c, bVar.f76357c) && Intrinsics.e(this.f76358d, bVar.f76358d) && Intrinsics.e(this.f76359e, bVar.f76359e) && Intrinsics.e(this.f76360f, bVar.f76360f) && this.f76361g == bVar.f76361g && this.f76362h == bVar.f76362h && this.f76363i == bVar.f76363i && this.f76364j == bVar.f76364j && this.f76365k == bVar.f76365k && this.f76366l == bVar.f76366l && Float.compare(this.f76367m, bVar.f76367m) == 0 && Float.compare(this.n, bVar.n) == 0 && Float.compare(this.o, bVar.o) == 0 && this.p == bVar.p && this.q == bVar.q && this.r == bVar.r && Intrinsics.e(this.s, bVar.s) && Intrinsics.e(this.t, bVar.t) && Intrinsics.e(this.u, bVar.u) && Intrinsics.e(this.v, bVar.v) && this.w.equals(bVar.w);
    }

    public final int hashCode() {
        int iB = w.b(w.b(this.f76356a.hashCode() * 31, 31, this.b), 31, this.f76357c);
        String str = this.f76358d;
        int iB2 = w.b(w.b(w.b(androidx.camera.camera2.internal.l.b(this.r, w.c(androidx.camera.camera2.internal.l.b(this.p, a1.c(this.o, a1.c(this.n, a1.c(this.f76367m, (this.f76366l.hashCode() + ((this.f76365k.hashCode() + w.c(w.c(w.c(w.c(w.b(w.b((iB + (str == null ? 0 : str.hashCode())) * 31, 31, this.f76359e), 31, this.f76360f), 31, this.f76361g), 31, this.f76362h), 31, this.f76363i), 31, this.f76364j)) * 31)) * 31, 31), 31), 31), 31), 31, this.q), 31), 31, this.s), 31, this.t), 31, this.u);
        d dVar = this.v;
        return this.w.hashCode() + ((iB2 + (dVar != null ? dVar.hashCode() : 0)) * 31);
    }

    public final String toString() {
        StringBuilder sbW = w.w("PrimaryFilterFacetUiModel(id=", this.f76356a, ", title=", this.b, ", query=");
        androidx.compose.ui.unit.a.z(sbW, this.f76357c, ", operator=", this.f76358d, ", cta=");
        androidx.compose.ui.unit.a.z(sbW, this.f76359e, ", imageUrl=", this.f76360f, ", isSelected=");
        com.airbnb.lottie.compose.a.A(sbW, this.f76361g, ", defaultFacet=", this.f76362h, ", isSingleSelection=");
        com.airbnb.lottie.compose.a.A(sbW, this.f76363i, ", isDeselectionDisabled=", this.f76364j, ", behavior=");
        sbW.append(this.f76365k);
        sbW.append(", viewType=");
        sbW.append(this.f76366l);
        sbW.append(", imageWidthDp=");
        com.google.android.gms.internal.ads.a.x(sbW, this.f76367m, ", imageHeightDp=", this.n, ", textWidthDp=");
        sbW.append(this.o);
        sbW.append(", textMaxLines=");
        sbW.append(this.p);
        sbW.append(", showChevron=");
        com.swiggy.gandalf.widgets.v2.h.C(sbW, this.q, ", itemIndex=", this.r, ", widgetId=");
        androidx.compose.ui.unit.a.z(sbW, this.s, ", cardId=", this.t, ", contentDescription=");
        sbW.append(this.u);
        sbW.append(", textInfoTag=");
        sbW.append(this.v);
        sbW.append(", analytics=");
        sbW.append(this.w);
        sbW.append(")");
        return sbW.toString();
    }
}
