package in.swiggy.android.widget.animated.carousel.compose.kit;

import defpackage.w;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes8.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f68882a;
    public final String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f68883c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f68884d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final String f68885e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final String f68886f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final String f68887g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final String f68888h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final String f68889i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final boolean f68890j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final String f68891k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final boolean f68892l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final boolean f68893m;
    public final String n;

    public a(String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, boolean z, String str10, boolean z2, boolean z3, String str11) {
        androidx.compose.ui.unit.a.u(str4, str6, str7);
        this.f68882a = str;
        this.b = str2;
        this.f68883c = str3;
        this.f68884d = str4;
        this.f68885e = str5;
        this.f68886f = str6;
        this.f68887g = str7;
        this.f68888h = str8;
        this.f68889i = str9;
        this.f68890j = z;
        this.f68891k = str10;
        this.f68892l = z2;
        this.f68893m = z3;
        this.n = str11;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        return this.f68882a.equals(aVar.f68882a) && this.b.equals(aVar.b) && this.f68883c.equals(aVar.f68883c) && Intrinsics.e(this.f68884d, aVar.f68884d) && this.f68885e.equals(aVar.f68885e) && Intrinsics.e(this.f68886f, aVar.f68886f) && Intrinsics.e(this.f68887g, aVar.f68887g) && this.f68888h.equals(aVar.f68888h) && this.f68889i.equals(aVar.f68889i) && this.f68890j == aVar.f68890j && this.f68891k.equals(aVar.f68891k) && this.f68892l == aVar.f68892l && this.f68893m == aVar.f68893m && this.n.equals(aVar.n);
    }

    public final int hashCode() {
        return this.n.hashCode() + w.c(w.c(w.b(w.c(w.b(w.b(w.b(w.b(w.b(w.b(w.b(w.b(this.f68882a.hashCode() * 31, 31, this.b), 31, this.f68883c), 31, this.f68884d), 31, this.f68885e), 31, this.f68886f), 31, this.f68887g), 31, this.f68888h), 31, this.f68889i), 31, this.f68890j), 31, this.f68891k), 31, this.f68892l), 31, this.f68893m);
    }

    public final String toString() {
        StringBuilder sbW = w.w("AnimatedCarouselCardUiModel(id=", this.f68882a, ", thumbnailUrl=", this.b, ", videoUrl=");
        androidx.compose.ui.unit.a.z(sbW, this.f68883c, ", title=", this.f68884d, ", restaurantName=");
        androidx.compose.ui.unit.a.z(sbW, this.f68885e, ", rating=", this.f68886f, ", deliveryTime=");
        androidx.compose.ui.unit.a.z(sbW, this.f68887g, ", price=", this.f68888h, ", finalPrice=");
        androidx.compose.ui.unit.a.A(sbW, this.f68889i, ", shouldShowOriginalPrice=", this.f68890j, ", offerText=");
        androidx.compose.ui.unit.a.A(sbW, this.f68891k, ", isVeg=", this.f68892l, ", isAiVideo=");
        sbW.append(this.f68893m);
        sbW.append(", accessibilityLabel=");
        sbW.append(this.n);
        sbW.append(")");
        return sbW.toString();
    }
}
