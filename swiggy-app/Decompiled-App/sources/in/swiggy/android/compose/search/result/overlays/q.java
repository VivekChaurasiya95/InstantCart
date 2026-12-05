package in.swiggy.android.compose.search.result.overlays;

import com.swiggy.assure.v1.x0;
import in.swiggy.android.compose.screen.host.o6;
import in.swiggy.android.dls.textview.TextColor;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes5.dex */
public final class q {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f37110a;
    public final String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f37111c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final TextColor f37112d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final TextColor f37113e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final TextColor f37114f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final in.swiggy.android.dls.cardcontainer.a f37115g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final in.swiggy.android.dls.cardcontainer.a f37116h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final int f37117i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final String f37118j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final String f37119k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final boolean f37120l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final boolean f37121m;
    public final boolean n;
    public final String o;
    public final in.swiggy.android.dls.imageloading.a p;
    public final int q;

    public q(String str, String str2, String str3, TextColor textColor, TextColor textColor2, TextColor textColor3, in.swiggy.android.dls.cardcontainer.a aVar, in.swiggy.android.dls.cardcontainer.a aVar2, int i2, String str4, String str5, boolean z, boolean z2, boolean z3, String str6, in.swiggy.android.dls.imageloading.a aVar3, int i3) {
        str.getClass();
        str2.getClass();
        str3.getClass();
        textColor.getClass();
        textColor2.getClass();
        textColor3.getClass();
        str4.getClass();
        str5.getClass();
        aVar3.getClass();
        this.f37110a = str;
        this.b = str2;
        this.f37111c = str3;
        this.f37112d = textColor;
        this.f37113e = textColor2;
        this.f37114f = textColor3;
        this.f37115g = aVar;
        this.f37116h = aVar2;
        this.f37117i = i2;
        this.f37118j = str4;
        this.f37119k = str5;
        this.f37120l = z;
        this.f37121m = z2;
        this.n = z3;
        this.o = str6;
        this.p = aVar3;
        this.q = i3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof q)) {
            return false;
        }
        q qVar = (q) obj;
        return Intrinsics.e(this.f37110a, qVar.f37110a) && Intrinsics.e(this.b, qVar.b) && Intrinsics.e(this.f37111c, qVar.f37111c) && this.f37112d == qVar.f37112d && this.f37113e == qVar.f37113e && this.f37114f == qVar.f37114f && this.f37115g.equals(qVar.f37115g) && this.f37116h.equals(qVar.f37116h) && this.f37117i == qVar.f37117i && Intrinsics.e(this.f37118j, qVar.f37118j) && Intrinsics.e(this.f37119k, qVar.f37119k) && this.f37120l == qVar.f37120l && this.f37121m == qVar.f37121m && this.n == qVar.n && this.o.equals(qVar.o) && Intrinsics.e(this.p, qVar.p) && this.q == qVar.q;
    }

    public final int hashCode() {
        return Integer.hashCode(this.q) + x0.b(this.p, defpackage.w.b(defpackage.w.c(defpackage.w.c(defpackage.w.c(defpackage.w.b(defpackage.w.b(androidx.camera.camera2.internal.l.b(this.f37117i, (this.f37116h.hashCode() + ((this.f37115g.hashCode() + x0.c(this.f37114f, x0.c(this.f37113e, x0.c(this.f37112d, defpackage.w.b(defpackage.w.b(this.f37110a.hashCode() * 31, 31, this.b), 31, this.f37111c), 31), 31), 31)) * 31)) * 31, 31), 31, this.f37118j), 31, this.f37119k), 31, this.f37120l), 31, this.f37121m), 31, this.n), 31, this.o), 31);
    }

    public final String toString() {
        StringBuilder sbW = defpackage.w.w("SearchContextualTriggerContent(name=", this.f37110a, ", title=", this.b, ", subtitle=");
        o6.y(sbW, this.f37111c, ", titleColor=", this.f37112d, ", subtitleColor=");
        x0.B(sbW, this.f37113e, ", collapsedTitleColor=", this.f37114f, ", bodyCard=");
        sbW.append(this.f37115g);
        sbW.append(", closeCard=");
        sbW.append(this.f37116h);
        sbW.append(", closeTint=");
        androidx.compose.ui.unit.a.x(sbW, this.f37117i, ", closeLabel=", this.f37118j, ", logoUrl=");
        androidx.compose.ui.unit.a.A(sbW, this.f37119k, ", isLottie=", this.f37120l, ", isSpecialEmptyBackgroundCase=");
        com.airbnb.lottie.compose.a.A(sbW, this.f37121m, ", hideCrossIcon=", this.n, ", accessibilityText=");
        sbW.append(this.o);
        sbW.append(", imageBuilder=");
        sbW.append(this.p);
        sbW.append(", placeholderRes=");
        return androidx.camera.camera2.internal.l.r(sbW, this.q, ")");
    }
}
