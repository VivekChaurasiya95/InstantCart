package in.swiggy.android.track.v4.data.statuswidget.model;

import defpackage.w;
import in.swiggy.android.tejas.commons.feature.home.grid.model.remotelottie.RemoteLottieItem;
import in.swiggy.android.tejas.commons.listing.analytics.model.AnalyticsData;
import in.swiggy.android.tejas.commons.listing.grid.model.Padding;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes7.dex */
public final class n {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f66655a;
    public final j b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final i f66656c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final m f66657d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final RemoteLottieItem f66658e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final String f66659f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final Padding f66660g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final l f66661h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final k f66662i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final g f66663j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final boolean f66664k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final AnalyticsData f66665l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final Map f66666m;
    public final a n;

    public n(String str, j jVar, i iVar, m mVar, RemoteLottieItem remoteLottieItem, String str2, Padding padding, l lVar, k kVar, g gVar, boolean z, AnalyticsData analyticsData, Map map, a aVar) {
        str.getClass();
        this.f66655a = str;
        this.b = jVar;
        this.f66656c = iVar;
        this.f66657d = mVar;
        this.f66658e = remoteLottieItem;
        this.f66659f = str2;
        this.f66660g = padding;
        this.f66661h = lVar;
        this.f66662i = kVar;
        this.f66663j = gVar;
        this.f66664k = z;
        this.f66665l = analyticsData;
        this.f66666m = map;
        this.n = aVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof n)) {
            return false;
        }
        n nVar = (n) obj;
        return Intrinsics.e(this.f66655a, nVar.f66655a) && Intrinsics.e(this.b, nVar.b) && Intrinsics.e(this.f66656c, nVar.f66656c) && Intrinsics.e(this.f66657d, nVar.f66657d) && Intrinsics.e(this.f66658e, nVar.f66658e) && this.f66659f.equals(nVar.f66659f) && Intrinsics.e(this.f66660g, nVar.f66660g) && Intrinsics.e(this.f66661h, nVar.f66661h) && Intrinsics.e(this.f66662i, nVar.f66662i) && Intrinsics.e(this.f66663j, nVar.f66663j) && this.f66664k == nVar.f66664k && Intrinsics.e(this.f66665l, nVar.f66665l) && Intrinsics.e(this.f66666m, nVar.f66666m) && Intrinsics.e(this.n, nVar.n);
    }

    public final int hashCode() {
        int iHashCode = this.f66655a.hashCode() * 31;
        j jVar = this.b;
        int iHashCode2 = (iHashCode + (jVar == null ? 0 : jVar.hashCode())) * 31;
        i iVar = this.f66656c;
        int iHashCode3 = (iHashCode2 + (iVar == null ? 0 : iVar.hashCode())) * 31;
        m mVar = this.f66657d;
        int iHashCode4 = (iHashCode3 + (mVar == null ? 0 : mVar.hashCode())) * 31;
        RemoteLottieItem remoteLottieItem = this.f66658e;
        int iB = w.b((iHashCode4 + (remoteLottieItem == null ? 0 : remoteLottieItem.hashCode())) * 31, 31, this.f66659f);
        Padding padding = this.f66660g;
        int iHashCode5 = (iB + (padding == null ? 0 : padding.hashCode())) * 31;
        l lVar = this.f66661h;
        int iHashCode6 = (iHashCode5 + (lVar == null ? 0 : lVar.hashCode())) * 31;
        k kVar = this.f66662i;
        int iHashCode7 = (iHashCode6 + (kVar == null ? 0 : kVar.hashCode())) * 31;
        g gVar = this.f66663j;
        int iC = w.c((iHashCode7 + (gVar == null ? 0 : gVar.f66615a.hashCode())) * 31, 31, this.f66664k);
        AnalyticsData analyticsData = this.f66665l;
        int iHashCode8 = (iC + (analyticsData == null ? 0 : analyticsData.hashCode())) * 31;
        Map map = this.f66666m;
        int iHashCode9 = (iHashCode8 + (map == null ? 0 : map.hashCode())) * 31;
        a aVar = this.n;
        return iHashCode9 + (aVar != null ? aVar.hashCode() : 0);
    }

    public final String toString() {
        return "TrackStatusWidgetData(id=" + this.f66655a + ", headerSection=" + this.b + ", coreSection=" + this.f66656c + ", statusWidgetPill=" + this.f66657d + ", backgroundLottieItem=" + this.f66658e + ", backgroundImageId=" + this.f66659f + ", widgetPadding=" + this.f66660g + ", twoCTACard=" + this.f66661h + ", loaderCard=" + this.f66662i + ", chestOfDrawerCard=" + this.f66663j + ", showRatings=" + this.f66664k + ", analytics=" + this.f66665l + ", meta=" + this.f66666m + ", collapsedStateSection=" + this.n + ")";
    }
}
