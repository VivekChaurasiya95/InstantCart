package in.swiggy.android.feature.dbbpopup.datamodel;

import androidx.appcompat.widget.a1;
import androidx.camera.camera2.internal.l;
import in.swiggy.android.tejas.commons.home.model.AutoscrollConfig;
import in.swiggy.android.tejas.feature.home.model.pageconfig.PopUpWidgetCrossButtonPosition;
import in.swiggy.android.tejas.feature.home.model.pageconfig.dbbpopup.BannerType;
import in.swiggy.android.tejas.feature.home.model.pageconfig.dbbpopup.BottomToolTipCardType;
import java.util.ArrayList;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f48291a;
    public final PopUpWidgetCrossButtonPosition b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final long f48292c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final AutoscrollConfig f48293d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f48294e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final ArrayList f48295f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final BannerType f48296g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final BottomToolTipCardType f48297h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final int f48298i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final g f48299j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final float f48300k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final float f48301l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final j f48302m;
    public final in.swiggy.android.feature.dbbpopup.provider.a n;
    public final in.swiggy.android.feature.dbbpopup.provider.b o;
    public final in.swiggy.android.customisationsheets.sheets.viewmodels.h p;
    public final a q;
    public final d r;
    public final boolean s;

    public b(String str, PopUpWidgetCrossButtonPosition popUpWidgetCrossButtonPosition, long j2, AutoscrollConfig autoscrollConfig, int i2, ArrayList arrayList, BannerType bannerType, BottomToolTipCardType bottomToolTipCardType, int i3, g gVar, float f2, float f3, j jVar, in.swiggy.android.feature.dbbpopup.provider.a aVar, in.swiggy.android.feature.dbbpopup.provider.b bVar, in.swiggy.android.customisationsheets.sheets.viewmodels.h hVar, a aVar2, d dVar, boolean z) {
        str.getClass();
        popUpWidgetCrossButtonPosition.getClass();
        bottomToolTipCardType.getClass();
        this.f48291a = str;
        this.b = popUpWidgetCrossButtonPosition;
        this.f48292c = j2;
        this.f48293d = autoscrollConfig;
        this.f48294e = i2;
        this.f48295f = arrayList;
        this.f48296g = bannerType;
        this.f48297h = bottomToolTipCardType;
        this.f48298i = i3;
        this.f48299j = gVar;
        this.f48300k = f2;
        this.f48301l = f3;
        this.f48302m = jVar;
        this.n = aVar;
        this.o = bVar;
        this.p = hVar;
        this.q = aVar2;
        this.r = dVar;
        this.s = z;
    }

    public final Function1 a() {
        return this.n;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof b) {
            b bVar = (b) obj;
            if (Intrinsics.e(this.f48291a, bVar.f48291a) && this.b == bVar.b && this.f48292c == bVar.f48292c && Intrinsics.e(this.f48293d, bVar.f48293d) && this.f48294e == bVar.f48294e && this.f48295f.equals(bVar.f48295f) && this.f48296g == bVar.f48296g && this.f48297h == bVar.f48297h && this.f48298i == bVar.f48298i && this.f48299j.equals(bVar.f48299j) && Float.compare(this.f48300k, bVar.f48300k) == 0 && Float.compare(this.f48301l, bVar.f48301l) == 0 && this.f48302m.equals(bVar.f48302m) && this.n == bVar.n && this.o == bVar.o && this.p == bVar.p && this.q.equals(bVar.q) && Intrinsics.e(this.r, bVar.r) && this.s == bVar.s) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        int iC = l.c((this.b.hashCode() + (this.f48291a.hashCode() * 31)) * 31, 31, this.f48292c);
        AutoscrollConfig autoscrollConfig = this.f48293d;
        int iC2 = androidx.activity.a.c(this.f48295f, l.b(this.f48294e, (iC + (autoscrollConfig == null ? 0 : autoscrollConfig.hashCode())) * 31, 31), 31);
        BannerType bannerType = this.f48296g;
        int iHashCode = (this.q.hashCode() + ((this.p.hashCode() + ((this.o.hashCode() + ((this.n.hashCode() + ((this.f48302m.hashCode() + a1.c(this.f48301l, a1.c(this.f48300k, (this.f48299j.hashCode() + l.b(this.f48298i, (this.f48297h.hashCode() + ((iC2 + (bannerType == null ? 0 : bannerType.hashCode())) * 31)) * 31, 31)) * 31, 31), 31)) * 31)) * 31)) * 31)) * 31)) * 31;
        d dVar = this.r;
        return Boolean.hashCode(this.s) + ((iHashCode + (dVar != null ? dVar.hashCode() : 0)) * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("BottomBarPopupModel(id=");
        sb.append(this.f48291a);
        sb.append(", crossButtonPosition=");
        sb.append(this.b);
        sb.append(", autoCloseTimeInSeconds=");
        sb.append(this.f48292c);
        sb.append(", autoscrollConfig=");
        sb.append(this.f48293d);
        sb.append(", tabCount=");
        sb.append(this.f48294e);
        sb.append(", items=");
        sb.append(this.f48295f);
        sb.append(", bannerType=");
        sb.append(this.f48296g);
        sb.append(", cardSize=");
        sb.append(this.f48297h);
        sb.append(", backgroundColor=");
        sb.append(this.f48298i);
        sb.append(", highlightedBusinessLineInfo=");
        sb.append(this.f48299j);
        sb.append(", bottomBarHeight=");
        sb.append(this.f48300k);
        sb.append(", cornerRadius=");
        sb.append(this.f48301l);
        sb.append(", tailSpec=");
        sb.append(this.f48302m);
        sb.append(", onCloseClick=");
        sb.append(this.n);
        sb.append(", onAutoClose=");
        sb.append(this.o);
        sb.append(", onCtaClick=");
        sb.append(this.p);
        sb.append(", analyticsCallback=");
        sb.append(this.q);
        sb.append(", closeIcon=");
        sb.append(this.r);
        return com.airbnb.lottie.compose.a.q(sb, ", isSticky=", this.s, ")");
    }
}
