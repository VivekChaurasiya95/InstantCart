package in.swiggy.android.widget.entity.masthead.compose.kit;

import androidx.appcompat.widget.a1;
import com.swiggy.assure.v1.x0;
import defpackage.w;
import in.swiggy.android.compose.screen.host.o6;
import in.swiggy.android.dls.textview.TextColor;
import in.swiggy.android.dls.textview.TextStyleV2;
import in.swiggy.android.widget.compose.kit.c2;
import in.swiggy.android.widget.compose.kit.k2;
import in.swiggy.android.widget.compose.kit.l2;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes8.dex */
public final class i extends c2 {
    public final TextColor A;
    public final TextStyleV2 B;
    public final m C;
    public final boolean D;
    public final boolean E;
    public final boolean F;
    public final boolean G;
    public final j H;
    public final l I;
    public final k2 J;
    public final l2 K;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f71313c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final MastheadVariant f71314d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final List f71315e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final int f71316f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final boolean f71317g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final float f71318h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final float f71319i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final k f71320j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final float f71321k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final boolean f71322l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final String f71323m;
    public final String n;
    public final n o;
    public final String p;
    public final k q;
    public final String r;
    public final String s;
    public final String t;
    public final String u;
    public final String v;
    public final String w;
    public final TextColor x;
    public final TextStyleV2 y;
    public final String z;

    public i(String str, MastheadVariant mastheadVariant, List list, int i2, boolean z, float f2, float f3, k kVar, float f4, boolean z2, String str2, String str3, n nVar, String str4, k kVar2, String str5, String str6, String str7, String str8, String str9, String str10, TextColor textColor, TextStyleV2 textStyleV2, String str11, TextColor textColor2, TextStyleV2 textStyleV3, m mVar, boolean z3, boolean z4, boolean z5, boolean z6, j jVar, l lVar) {
        str.getClass();
        mastheadVariant.getClass();
        list.getClass();
        kVar.getClass();
        kVar2.getClass();
        str5.getClass();
        str9.getClass();
        str10.getClass();
        textColor.getClass();
        textStyleV2.getClass();
        str11.getClass();
        textColor2.getClass();
        textStyleV3.getClass();
        this.f71313c = str;
        this.f71314d = mastheadVariant;
        this.f71315e = list;
        this.f71316f = i2;
        this.f71317g = z;
        this.f71318h = f2;
        this.f71319i = f3;
        this.f71320j = kVar;
        this.f71321k = f4;
        this.f71322l = z2;
        this.f71323m = str2;
        this.n = str3;
        this.o = nVar;
        this.p = str4;
        this.q = kVar2;
        this.r = str5;
        this.s = str6;
        this.t = str7;
        this.u = str8;
        this.v = str9;
        this.w = str10;
        this.x = textColor;
        this.y = textStyleV2;
        this.z = str11;
        this.A = textColor2;
        this.B = textStyleV3;
        this.C = mVar;
        this.D = z3;
        this.E = z4;
        this.F = z5;
        this.G = z6;
        this.H = jVar;
        this.I = lVar;
        this.J = new k2(1.0f);
        this.K = l2.b;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof i)) {
            return false;
        }
        i iVar = (i) obj;
        return Intrinsics.e(this.f71313c, iVar.f71313c) && this.f71314d == iVar.f71314d && Intrinsics.e(this.f71315e, iVar.f71315e) && this.f71316f == iVar.f71316f && this.f71317g == iVar.f71317g && Float.compare(this.f71318h, iVar.f71318h) == 0 && Float.compare(this.f71319i, iVar.f71319i) == 0 && Intrinsics.e(this.f71320j, iVar.f71320j) && Float.compare(this.f71321k, iVar.f71321k) == 0 && this.f71322l == iVar.f71322l && Intrinsics.e(this.f71323m, iVar.f71323m) && Intrinsics.e(this.n, iVar.n) && Intrinsics.e(this.o, iVar.o) && Intrinsics.e(this.p, iVar.p) && Intrinsics.e(this.q, iVar.q) && Intrinsics.e(this.r, iVar.r) && Intrinsics.e(this.s, iVar.s) && Intrinsics.e(this.t, iVar.t) && Intrinsics.e(this.u, iVar.u) && Intrinsics.e(this.v, iVar.v) && Intrinsics.e(this.w, iVar.w) && this.x == iVar.x && this.y == iVar.y && Intrinsics.e(this.z, iVar.z) && this.A == iVar.A && this.B == iVar.B && Intrinsics.e(this.C, iVar.C) && this.D == iVar.D && this.E == iVar.E && this.F == iVar.F && this.G == iVar.G && Intrinsics.e(this.H, iVar.H) && Intrinsics.e(this.I, iVar.I);
    }

    public final int hashCode() {
        int iC = w.c(a1.c(this.f71321k, (this.f71320j.hashCode() + a1.c(this.f71319i, a1.c(this.f71318h, w.c(androidx.camera.camera2.internal.l.b(this.f71316f, androidx.camera.camera2.internal.l.d((this.f71314d.hashCode() + (this.f71313c.hashCode() * 31)) * 31, 31, this.f71315e), 31), 31, this.f71317g), 31), 31)) * 31, 31), 31, this.f71322l);
        String str = this.f71323m;
        int iHashCode = (iC + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.n;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        n nVar = this.o;
        int iHashCode3 = (iHashCode2 + (nVar == null ? 0 : nVar.hashCode())) * 31;
        String str3 = this.p;
        int iB = w.b((this.q.hashCode() + ((iHashCode3 + (str3 == null ? 0 : str3.hashCode())) * 31)) * 31, 31, this.r);
        String str4 = this.s;
        int iHashCode4 = (iB + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.t;
        int iHashCode5 = (iHashCode4 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.u;
        int iB2 = com.swiggy.gandalf.widgets.v2.h.b(this.B, x0.c(this.A, w.b(com.swiggy.gandalf.widgets.v2.h.b(this.y, x0.c(this.x, w.b(w.b((iHashCode5 + (str6 == null ? 0 : str6.hashCode())) * 31, 31, this.v), 31, this.w), 31), 31), 31, this.z), 31), 31);
        m mVar = this.C;
        int iC2 = w.c(w.c(w.c(w.c((iB2 + (mVar == null ? 0 : mVar.hashCode())) * 31, 31, this.D), 31, this.E), 31, this.F), 31, this.G);
        j jVar = this.H;
        int iHashCode6 = (iC2 + (jVar == null ? 0 : jVar.hashCode())) * 31;
        l lVar = this.I;
        return iHashCode6 + (lVar != null ? lVar.hashCode() : 0);
    }

    @Override // in.swiggy.android.widget.compose.kit.c2
    public final Object i() {
        return "entity_masthead";
    }

    @Override // in.swiggy.android.widget.compose.kit.c2
    public final in.swiggy.android.widget.griddishfirst.view.di.a j() {
        return this.K;
    }

    @Override // in.swiggy.android.widget.compose.kit.c2
    public final String k() {
        return this.f71313c;
    }

    @Override // in.swiggy.android.widget.compose.kit.c2
    public final in.swiggy.android.widget.griddishfirst.view.di.a m() {
        return this.J;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("EntityMastheadUiItem(id=");
        sb.append(this.f71313c);
        sb.append(", variant=");
        sb.append(this.f71314d);
        sb.append(", imageUrls=");
        sb.append(this.f71315e);
        sb.append(", autoScrollDurationSec=");
        sb.append(this.f71316f);
        sb.append(", enableParallax=");
        sb.append(this.f71317g);
        sb.append(", mainImageHeightDp=");
        sb.append(this.f71318h);
        sb.append(", mediaHeightRatioOfWidth=");
        sb.append(this.f71319i);
        sb.append(", mediaCornerRadius=");
        sb.append(this.f71320j);
        sb.append(", reflectionCropFraction=");
        com.appsflyer.internal.k.z(sb, this.f71321k, ", showImageCounter=", this.f71322l, ", galleryDeeplink=");
        androidx.compose.ui.unit.a.z(sb, this.f71323m, ", galleryDeeplinkType=", this.n, ", video=");
        sb.append(this.o);
        sb.append(", cardBackgroundColorHex=");
        sb.append(this.p);
        sb.append(", cardCornerRadius=");
        sb.append(this.q);
        sb.append(", restaurantName=");
        sb.append(this.r);
        sb.append(", distanceAndAddress=");
        androidx.compose.ui.unit.a.z(sb, this.s, ", addressChevronIconUrl=", this.t, ", vegClassifier=");
        androidx.compose.ui.unit.a.z(sb, this.u, ", menuInfo=", this.v, ", statusText=");
        o6.y(sb, this.w, ", statusColor=", this.x, ", statusStyle=");
        sb.append(this.y);
        sb.append(", messageText=");
        sb.append(this.z);
        sb.append(", messageColor=");
        in.swiggy.android.widget.deal.and.offer.compose.kit.b.e(this.A, this.B, ", messageStyle=", ", rating=", sb);
        sb.append(this.C);
        sb.append(", showTimingPill=");
        sb.append(this.D);
        sb.append(", showOutletTimingChevron=");
        com.airbnb.lottie.compose.a.A(sb, this.E, ", showDirectionIcon=", this.F, ", showCallIcon=");
        sb.append(this.G);
        sb.append(", callout=");
        sb.append(this.H);
        sb.append(", eventInfo=");
        sb.append(this.I);
        sb.append(")");
        return sb.toString();
    }
}
