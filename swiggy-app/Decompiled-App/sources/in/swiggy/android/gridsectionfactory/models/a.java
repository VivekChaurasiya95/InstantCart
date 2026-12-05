package in.swiggy.android.gridsectionfactory.models;

import androidx.camera.camera2.internal.l;
import defpackage.w;
import in.swiggy.android.commons.utils.imageutil.BusinessLine;
import in.swiggy.android.tejas.commons.feature.listing.metadata.model.HighPriorityMetaData;
import in.swiggy.android.tejas.commons.listing.analytics.model.AnalyticsData;
import in.swiggy.android.tejas.commons.listing.grid.model.GridLayout;
import in.swiggy.android.tejas.commons.listing.grid.model.ThemeInfo;
import in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b;
import java.util.HashMap;
import java.util.Map;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.c;
import kotlin.jvm.functions.d;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f51709a;
    public final GridLayout b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f51710c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f51711d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f51712e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final String f51713f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final String f51714g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final BusinessLine f51715h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final c f51716i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final d f51717j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final Map f51718k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final Function0 f51719l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final HashMap f51720m;
    public final HashMap n;
    public final AnalyticsData o;
    public final String p;
    public final boolean q;
    public final ThemeInfo r;
    public final String s;
    public final String t;
    public final Map u;
    public final HighPriorityMetaData v;
    public final Function0 w;
    public final float x;

    public a(String str, GridLayout gridLayout, int i2, int i3, int i4, String str2, String str3, BusinessLine businessLine, c cVar, d dVar, Map map, Function0 function0, HashMap map2, HashMap map3, AnalyticsData analyticsData, String str4, boolean z, ThemeInfo themeInfo, String str5, String str6, Map map4, HighPriorityMetaData highPriorityMetaData, Function0 function1, float f2, int i5) {
        String str7 = (i5 & 262144) != 0 ? null : str5;
        String str8 = (i5 & 524288) != 0 ? null : str6;
        HighPriorityMetaData highPriorityMetaData2 = (i5 & 2097152) == 0 ? highPriorityMetaData : null;
        float f3 = (i5 & 8388608) != 0 ? b.DEFAULT_ASPECT_RATIO : f2;
        str.getClass();
        gridLayout.getClass();
        str2.getClass();
        businessLine.getClass();
        this.f51709a = str;
        this.b = gridLayout;
        this.f51710c = i2;
        this.f51711d = i3;
        this.f51712e = i4;
        this.f51713f = str2;
        this.f51714g = str3;
        this.f51715h = businessLine;
        this.f51716i = cVar;
        this.f51717j = dVar;
        this.f51718k = map;
        this.f51719l = function0;
        this.f51720m = map2;
        this.n = map3;
        this.o = analyticsData;
        this.p = str4;
        this.q = z;
        this.r = themeInfo;
        this.s = str7;
        this.t = str8;
        this.u = map4;
        this.v = highPriorityMetaData2;
        this.w = function1;
        this.x = f3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        return Intrinsics.e(this.f51709a, aVar.f51709a) && Intrinsics.e(this.b, aVar.b) && this.f51710c == aVar.f51710c && this.f51711d == aVar.f51711d && this.f51712e == aVar.f51712e && Intrinsics.e(this.f51713f, aVar.f51713f) && this.f51714g.equals(aVar.f51714g) && this.f51715h == aVar.f51715h && this.f51716i.equals(aVar.f51716i) && this.f51717j.equals(aVar.f51717j) && Intrinsics.e(this.f51718k, aVar.f51718k) && Intrinsics.e(this.f51719l, aVar.f51719l) && Intrinsics.e(this.f51720m, aVar.f51720m) && Intrinsics.e(this.n, aVar.n) && Intrinsics.e(this.o, aVar.o) && Intrinsics.e(this.p, aVar.p) && this.q == aVar.q && Intrinsics.e(this.r, aVar.r) && Intrinsics.e(this.s, aVar.s) && Intrinsics.e(this.t, aVar.t) && Intrinsics.e(this.u, aVar.u) && Intrinsics.e(this.v, aVar.v) && this.w.equals(aVar.w) && Float.compare(this.x, aVar.x) == 0;
    }

    public final int hashCode() {
        int iHashCode = (this.f51717j.hashCode() + ((this.f51716i.hashCode() + ((this.f51715h.hashCode() + w.b(w.b(l.b(this.f51712e, l.b(this.f51711d, l.b(this.f51710c, (this.b.hashCode() + (this.f51709a.hashCode() * 31)) * 31, 31), 31), 31), 31, this.f51713f), 31, this.f51714g)) * 31)) * 31)) * 31;
        Map map = this.f51718k;
        int iHashCode2 = (iHashCode + (map == null ? 0 : map.hashCode())) * 31;
        Function0 function0 = this.f51719l;
        int iHashCode3 = (iHashCode2 + (function0 == null ? 0 : function0.hashCode())) * 31;
        HashMap map2 = this.f51720m;
        int iHashCode4 = (iHashCode3 + (map2 == null ? 0 : map2.hashCode())) * 31;
        HashMap map3 = this.n;
        int iHashCode5 = (iHashCode4 + (map3 == null ? 0 : map3.hashCode())) * 31;
        AnalyticsData analyticsData = this.o;
        int iHashCode6 = (iHashCode5 + (analyticsData == null ? 0 : analyticsData.hashCode())) * 31;
        String str = this.p;
        int iC = w.c((iHashCode6 + (str == null ? 0 : str.hashCode())) * 31, 31, this.q);
        ThemeInfo themeInfo = this.r;
        int iHashCode7 = (iC + (themeInfo == null ? 0 : themeInfo.hashCode())) * 31;
        String str2 = this.s;
        int iHashCode8 = (iHashCode7 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.t;
        int iHashCode9 = (iHashCode8 + (str3 == null ? 0 : str3.hashCode())) * 31;
        Map map4 = this.u;
        int iHashCode10 = (iHashCode9 + (map4 == null ? 0 : map4.hashCode())) * 31;
        HighPriorityMetaData highPriorityMetaData = this.v;
        return Float.hashCode(this.x) + androidx.activity.a.e(this.w, (iHashCode10 + (highPriorityMetaData != null ? highPriorityMetaData.hashCode() : 0)) * 31, 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("GridSectionFactoryParams(widgetId=");
        sb.append(this.f51709a);
        sb.append(", layout=");
        sb.append(this.b);
        sb.append(", numOfRows=");
        l.B(this.f51710c, this.f51711d, ", numOfColumns=", ", position=", sb);
        androidx.compose.ui.unit.a.x(sb, this.f51712e, ", screenName=", this.f51713f, ", requestId=");
        sb.append(this.f51714g);
        sb.append(", businessLine=");
        sb.append(this.f51715h);
        sb.append(", cta=");
        sb.append(this.f51716i);
        sb.append(", ctaWithParentData=");
        sb.append(this.f51717j);
        sb.append(", parentAnalyticsParams=");
        sb.append(this.f51718k);
        sb.append(", parentData=");
        sb.append(this.f51719l);
        sb.append(", parentWidgetData=");
        sb.append(this.f51720m);
        sb.append(", variantMap=");
        sb.append(this.n);
        sb.append(", analyticsData=");
        sb.append(this.o);
        sb.append(", orderId=");
        sb.append(this.p);
        sb.append(", cpvImpressionEnabled=");
        sb.append(this.q);
        sb.append(", themeInfo=");
        sb.append(this.r);
        sb.append(", tabId=");
        androidx.compose.ui.unit.a.z(sb, this.s, ", tabName=", this.t, ", analyticsExtras=");
        sb.append(this.u);
        sb.append(", highPriorityMetaData=");
        sb.append(this.v);
        sb.append(", isISPEnabled=");
        sb.append(this.w);
        sb.append(", parentHorizontalSpace=");
        sb.append(this.x);
        sb.append(")");
        return sb.toString();
    }
}
