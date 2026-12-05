package in.swiggy.dls.componentkit.srp;

import android.text.Spanned;
import androidx.camera.camera2.internal.l;
import com.appsflyer.internal.k;
import defpackage.w;
import in.swiggy.android.compose.screen.host.o6;
import in.swiggy.android.dls.theme.ThemeType;
import in.swiggy.android.widget.rxcards.viewmodels.rig.h;
import in.swiggy.dls.componentkit.menuitem.z;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes8.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f82086a;
    public final int b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Spanned f82087c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f82088d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final in.swiggy.android.dls.imageloading.e f82089e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final z f82090f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final in.swiggy.dls.componentkit.menuitem.rating.e f82091g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final h f82092h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final Integer f82093i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final Function0 f82094j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final Boolean f82095k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final String f82096l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final String f82097m;
    public final boolean n;
    public final boolean o;
    public final String p;
    public final RatingLayout q;
    public final RatingPosition r;
    public final ThemeType s;
    public boolean t;
    public Integer u;
    public d v;
    public final e w;
    public final Integer x;

    public b(String str, int i2, Spanned spanned, String str2, in.swiggy.android.dls.imageloading.e eVar, z zVar, in.swiggy.dls.componentkit.menuitem.rating.e eVar2, h hVar, Integer num, Function0 function0, Boolean bool, String str3, String str4, boolean z, String str5, RatingLayout ratingLayout, RatingPosition ratingPosition, ThemeType themeType, boolean z2, e eVar3, Integer num2, int i3) {
        boolean z3 = (i3 & 16384) != 0;
        boolean z4 = (32768 & i3) == 0 ? z : true;
        String str6 = (65536 & i3) != 0 ? "" : str5;
        boolean z5 = (1048576 & i3) == 0 ? z2 : false;
        Integer num3 = (i3 & 16777216) != 0 ? null : num2;
        str.getClass();
        str3.getClass();
        str4.getClass();
        ratingLayout.getClass();
        ratingPosition.getClass();
        themeType.getClass();
        this.f82086a = str;
        this.b = i2;
        this.f82087c = spanned;
        this.f82088d = str2;
        this.f82089e = eVar;
        this.f82090f = zVar;
        this.f82091g = eVar2;
        this.f82092h = hVar;
        this.f82093i = num;
        this.f82094j = function0;
        this.f82095k = bool;
        this.f82096l = str3;
        this.f82097m = str4;
        this.n = z3;
        this.o = z4;
        this.p = str6;
        this.q = ratingLayout;
        this.r = ratingPosition;
        this.s = themeType;
        this.t = z5;
        this.u = null;
        this.v = null;
        this.w = eVar3;
        this.x = num3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof b)) {
            return false;
        }
        b bVar = (b) obj;
        return Intrinsics.e(this.f82086a, bVar.f82086a) && this.b == bVar.b && Intrinsics.e(this.f82087c, bVar.f82087c) && Intrinsics.e(this.f82088d, bVar.f82088d) && Intrinsics.e(this.f82089e, bVar.f82089e) && Intrinsics.e(this.f82090f, bVar.f82090f) && Intrinsics.e(this.f82091g, bVar.f82091g) && Intrinsics.e(this.f82092h, bVar.f82092h) && Intrinsics.e(this.f82093i, bVar.f82093i) && Intrinsics.e(this.f82094j, bVar.f82094j) && Intrinsics.e(this.f82095k, bVar.f82095k) && Intrinsics.e(this.f82096l, bVar.f82096l) && Intrinsics.e(this.f82097m, bVar.f82097m) && this.n == bVar.n && this.o == bVar.o && Intrinsics.e(this.p, bVar.p) && this.q == bVar.q && this.r == bVar.r && this.s == bVar.s && this.t == bVar.t && Intrinsics.e(this.u, bVar.u) && Intrinsics.e(this.v, bVar.v) && Intrinsics.e(this.w, bVar.w) && Intrinsics.e(this.x, bVar.x);
    }

    public final int hashCode() {
        int iB = l.b(this.b, this.f82086a.hashCode() * 31, 31);
        Spanned spanned = this.f82087c;
        int iHashCode = (iB + (spanned == null ? 0 : spanned.hashCode())) * 31;
        String str = this.f82088d;
        int iA = o6.a((iHashCode + (str == null ? 0 : str.hashCode())) * 31, 31, this.f82089e);
        z zVar = this.f82090f;
        int iHashCode2 = (iA + (zVar == null ? 0 : zVar.hashCode())) * 31;
        in.swiggy.dls.componentkit.menuitem.rating.e eVar = this.f82091g;
        int iHashCode3 = (this.f82092h.hashCode() + ((iHashCode2 + (eVar == null ? 0 : eVar.hashCode())) * 31)) * 31;
        Integer num = this.f82093i;
        int iHashCode4 = (iHashCode3 + (num == null ? 0 : num.hashCode())) * 31;
        Function0 function0 = this.f82094j;
        int iHashCode5 = (iHashCode4 + (function0 == null ? 0 : function0.hashCode())) * 961;
        Boolean bool = this.f82095k;
        int iC = w.c((this.s.hashCode() + ((this.r.hashCode() + ((this.q.hashCode() + w.b(w.c(w.c(w.b(w.b((iHashCode5 + (bool == null ? 0 : bool.hashCode())) * 31, 31, this.f82096l), 31, this.f82097m), 31, this.n), 31, this.o), 31, this.p)) * 31)) * 31)) * 31, 31, this.t);
        Integer num2 = this.u;
        int iHashCode6 = (iC + (num2 == null ? 0 : num2.hashCode())) * 31;
        d dVar = this.v;
        int iHashCode7 = (iHashCode6 + (dVar == null ? 0 : dVar.hashCode())) * 31;
        e eVar2 = this.w;
        int iHashCode8 = (iHashCode7 + (eVar2 == null ? 0 : eVar2.hashCode())) * 31;
        Integer num3 = this.x;
        return iHashCode8 + (num3 != null ? num3.hashCode() : 0);
    }

    public final String toString() {
        boolean z = this.t;
        Integer num = this.u;
        d dVar = this.v;
        StringBuilder sbR = androidx.activity.a.r(this.b, "CompactMenuItemDataModel(name=", this.f82086a, ", startDrawable=", ", price=");
        sbR.append((Object) this.f82087c);
        sbR.append(", strikeThroughPrice=");
        sbR.append(this.f82088d);
        sbR.append(", imageData=");
        sbR.append(this.f82089e);
        sbR.append(", ratingDataModel=");
        sbR.append(this.f82090f);
        sbR.append(", menuItemRatingDataModel=");
        sbR.append(this.f82091g);
        sbR.append(", actionButton=");
        sbR.append(this.f82092h);
        sbR.append(", quantity=");
        sbR.append(this.f82093i);
        sbR.append(", onImageClickListener=");
        sbR.append(this.f82094j);
        sbR.append(", onImageClickListenerWithView=null, isUnavailable=");
        k.A(sbR, this.f82095k, ", overlayImageText=", this.f82096l, ", tag=");
        androidx.compose.ui.unit.a.A(sbR, this.f82097m, ", shouldAddRightSpacing=", this.n, ", showStrikeThroughVariantV2=");
        androidx.compose.ui.unit.a.B(sbR, this.o, ", restaurantName=", this.p, ", ratingLayout=");
        sbR.append(this.q);
        sbR.append(", ratingPosition=");
        sbR.append(this.r);
        sbR.append(", themeType=");
        sbR.append(this.s);
        sbR.append(", isEnlarged=");
        sbR.append(z);
        sbR.append(", enlargedImageSizeRes=");
        sbR.append(num);
        sbR.append(", dishOfferValueData=");
        sbR.append(dVar);
        sbR.append(", offerDataModel=");
        sbR.append(this.w);
        sbR.append(", addButtonMarginRes=");
        sbR.append(this.x);
        sbR.append(")");
        return sbR.toString();
    }
}
