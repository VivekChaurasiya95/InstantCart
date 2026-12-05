package in.swiggy.dls.componentkit.restaurantcard.datamodel;

import androidx.databinding.ObservableBoolean;
import defpackage.w;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes8.dex */
public final class l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final List f81782a;
    public final List b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f81783c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final b f81784d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final c f81785e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final String f81786f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final com.payu.crashlogger.e f81787g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final com.payu.crashlogger.e f81788h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final h f81789i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final boolean f81790j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final ObservableBoolean f81791k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final String f81792l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final String f81793m;
    public final in.swiggy.android.widget.rxcards.viewmodels.b n;
    public final boolean o;
    public final boolean p;
    public final String q;
    public final in.swiggy.android.dls.imageloading.e r;
    public final List s;
    public final DotIndicatorPosition t;
    public final in.swiggy.android.widget.rxcards.viewmodels.b u;
    public final boolean v;
    public final Integer w;
    public final boolean x;
    public final int y;

    public l(List list, List list2, String str, b bVar, c cVar, String str2, com.payu.crashlogger.e eVar, com.payu.crashlogger.e eVar2, h hVar, boolean z, String str3, String str4, in.swiggy.android.widget.rxcards.viewmodels.b bVar2, boolean z2, boolean z3, String str5, in.swiggy.android.dls.imageloading.e eVar3, List list3, DotIndicatorPosition dotIndicatorPosition, in.swiggy.android.widget.rxcards.viewmodels.b bVar3, boolean z4, Integer num, boolean z5, int i2) {
        ObservableBoolean observableBoolean = new ObservableBoolean(false);
        list.getClass();
        list2.getClass();
        str.getClass();
        str2.getClass();
        str3.getClass();
        str4.getClass();
        list3.getClass();
        dotIndicatorPosition.getClass();
        this.f81782a = list;
        this.b = list2;
        this.f81783c = str;
        this.f81784d = bVar;
        this.f81785e = cVar;
        this.f81786f = str2;
        this.f81787g = eVar;
        this.f81788h = eVar2;
        this.f81789i = hVar;
        this.f81790j = z;
        this.f81791k = observableBoolean;
        this.f81792l = str3;
        this.f81793m = str4;
        this.n = bVar2;
        this.o = z2;
        this.p = z3;
        this.q = str5;
        this.r = eVar3;
        this.s = list3;
        this.t = dotIndicatorPosition;
        this.u = bVar3;
        this.v = z4;
        this.w = num;
        this.x = z5;
        this.y = i2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof l)) {
            return false;
        }
        l lVar = (l) obj;
        return Intrinsics.e(this.f81782a, lVar.f81782a) && Intrinsics.e(this.b, lVar.b) && Intrinsics.e(this.f81783c, lVar.f81783c) && Intrinsics.e(this.f81784d, lVar.f81784d) && Intrinsics.e(this.f81785e, lVar.f81785e) && Intrinsics.e(this.f81786f, lVar.f81786f) && Intrinsics.e(this.f81787g, lVar.f81787g) && Intrinsics.e(this.f81788h, lVar.f81788h) && Intrinsics.e(this.f81789i, lVar.f81789i) && this.f81790j == lVar.f81790j && Intrinsics.e(this.f81791k, lVar.f81791k) && Intrinsics.e(this.f81792l, lVar.f81792l) && Intrinsics.e(this.f81793m, lVar.f81793m) && Intrinsics.e(this.n, lVar.n) && this.o == lVar.o && this.p == lVar.p && Intrinsics.e(this.q, lVar.q) && Intrinsics.e(this.r, lVar.r) && Intrinsics.e(this.s, lVar.s) && this.t == lVar.t && Intrinsics.e(this.u, lVar.u) && this.v == lVar.v && Intrinsics.e(this.w, lVar.w) && this.x == lVar.x && this.y == lVar.y;
    }

    public final int hashCode() {
        int iB = w.b(androidx.camera.camera2.internal.l.d(this.f81782a.hashCode() * 31, 31, this.b), 31, this.f81783c);
        b bVar = this.f81784d;
        int iC = w.c(w.c((this.n.hashCode() + w.b(w.b((this.f81791k.hashCode() + w.c((this.f81789i.hashCode() + ((this.f81788h.hashCode() + ((this.f81787g.hashCode() + w.b((this.f81785e.hashCode() + ((iB + (bVar == null ? 0 : bVar.hashCode())) * 31)) * 31, 31, this.f81786f)) * 31)) * 31)) * 31, 31, this.f81790j)) * 31, 31, this.f81792l), 31, this.f81793m)) * 31, 31, this.o), 31, this.p);
        String str = this.q;
        int iHashCode = (iC + (str == null ? 0 : str.hashCode())) * 31;
        in.swiggy.android.dls.imageloading.e eVar = this.r;
        int iHashCode2 = (this.t.hashCode() + androidx.camera.camera2.internal.l.d((iHashCode + (eVar == null ? 0 : eVar.hashCode())) * 31, 31, this.s)) * 31;
        in.swiggy.android.widget.rxcards.viewmodels.b bVar2 = this.u;
        int iC2 = w.c((iHashCode2 + (bVar2 == null ? 0 : bVar2.hashCode())) * 31, 31, this.v);
        Integer num = this.w;
        return Integer.hashCode(this.y) + w.c((iC2 + (num != null ? num.hashCode() : 0)) * 31, 31, this.x);
    }

    public final String toString() {
        StringBuilder sbN = com.appsflyer.internal.k.n(this.f81782a, this.b, "RestaurantCardDataModel(images=", ", badges=", ", name=");
        sbN.append(this.f81783c);
        sbN.append(", deliveryInfo=");
        sbN.append(this.f81784d);
        sbN.append(", description1=");
        sbN.append(this.f81785e);
        sbN.append(", description2=");
        sbN.append(this.f81786f);
        sbN.append(", comms1=");
        sbN.append(this.f81787g);
        sbN.append(", comms2=");
        sbN.append(this.f81788h);
        sbN.append(", overlayComponentsInfo=");
        sbN.append(this.f81789i);
        sbN.append(", isFoodDegradationEnabled=");
        sbN.append(this.f81790j);
        sbN.append(", viewVisibilityEvent=");
        sbN.append(this.f81791k);
        sbN.append(", accessibilityLabel=");
        sbN.append(this.f81792l);
        sbN.append(", accessibilityCtaLabel=");
        sbN.append(this.f81793m);
        sbN.append(", validateOffersVisibilityMismatch=");
        sbN.append(this.n);
        sbN.append(", enableParallax=");
        com.airbnb.lottie.compose.a.A(sbN, this.o, ", useIncreasedAspectRatio=", this.p, ", inSessionPersonalisationString=");
        sbN.append(this.q);
        sbN.append(", inSessionPersonalisationImageUrl=");
        sbN.append(this.r);
        sbN.append(", itemInfos=");
        sbN.append(this.s);
        sbN.append(", dotIndicatorPosition=");
        sbN.append(this.t);
        sbN.append(", onPositionChanged=");
        sbN.append(this.u);
        sbN.append(", showBadges=");
        sbN.append(this.v);
        sbN.append(", cardWidth=");
        sbN.append(this.w);
        sbN.append(", prioritizeImageCarouselGestures=");
        sbN.append(this.x);
        sbN.append(", horizontalMarginDp=");
        return androidx.camera.camera2.internal.l.r(sbN, this.y, ")");
    }
}
