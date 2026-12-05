package in.swiggy.android.track.v4.viewmodels.widgetvm;

import android.content.Context;
import androidx.databinding.ObservableArrayList;
import com.swiggy.gandalf.widgets.v2.Analytics;
import com.swiggy.gandalf.widgets.v2.StylizedText;
import in.swiggy.android.commons.utils.AppType;
import in.swiggy.android.tejas.commons.listing.analytics.model.AnalyticsData;
import in.swiggy.android.tejas.commons.listing.grid.model.Padding;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes7.dex */
public final class c extends in.swiggy.android.mvvm.aarch.a implements in.swiggy.android.listingkit.interfaces.q {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public in.swiggy.android.track.v4.data.pharma.model.a f67658d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final String f67659e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final String f67660f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final AppType f67661g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final in.swiggy.android.commons.utils.contextservice.c f67662h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final in.swiggy.android.analytics.interfaces.a f67663i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final in.swiggy.android.track.v4.navigation.a f67664j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final ObservableArrayList f67665k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final in.swiggy.android.dls.span.e f67666l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final in.swiggy.android.dls.span.e f67667m;
    public final int n;
    public final int o;
    public final int p;
    public final int q;
    public final String r;
    public final String s;
    public final String t;
    public final in.swiggy.android.dls.cardcontainer.a u;
    public final String v;

    public c(in.swiggy.android.track.v4.data.pharma.model.a aVar, String str, String str2, AppType appType, in.swiggy.android.commons.utils.contextservice.c cVar, in.swiggy.android.analytics.interfaces.a aVar2, in.swiggy.android.track.v4.navigation.a aVar3) {
        Analytics analytics;
        String str3;
        String str4;
        String str5;
        aVar.getClass();
        str.getClass();
        appType.getClass();
        cVar.getClass();
        aVar2.getClass();
        aVar3.getClass();
        this.f67658d = aVar;
        this.f67659e = str;
        this.f67660f = str2;
        this.f67661g = appType;
        this.f67662h = cVar;
        this.f67663i = aVar2;
        this.f67664j = aVar3;
        this.f67665k = new ObservableArrayList();
        in.swiggy.android.track.utils.b bVar = in.swiggy.android.track.utils.b.f66413a;
        this.f67666l = in.swiggy.android.track.utils.b.c(this.f67658d.b.f66577a);
        this.f67667m = in.swiggy.android.track.utils.b.c(this.f67658d.b.b);
        Padding padding = this.f67658d.f66571d;
        float left = padding != null ? padding.getLeft() : 16.0f;
        Context context = ((in.swiggy.android.commons.utils.contextservice.b) cVar).f31949a;
        this.n = com.google.android.play.core.appupdate.b.Q(left, context);
        Padding padding2 = this.f67658d.f66571d;
        this.o = com.google.android.play.core.appupdate.b.Q(padding2 != null ? padding2.getRight() : 16.0f, context);
        Padding padding3 = this.f67658d.f66571d;
        this.p = com.google.android.play.core.appupdate.b.Q(padding3 != null ? padding3.getTop() : 16.0f, context);
        Padding padding4 = this.f67658d.f66571d;
        this.q = com.google.android.play.core.appupdate.b.Q(padding4 != null ? padding4.getBottom() : 16.0f, context);
        List list = this.f67658d.b.f66578c;
        String str6 = "";
        this.r = ((in.swiggy.android.commons.utils.contextservice.b) cVar).A(((in.swiggy.android.commons.utils.contextservice.b) cVar).r(), (list == null || (str5 = (String) CollectionsKt.W(0, list)) == null) ? "" : str5);
        List list2 = this.f67658d.b.f66578c;
        this.s = ((in.swiggy.android.commons.utils.contextservice.b) cVar).A(((in.swiggy.android.commons.utils.contextservice.b) cVar).r(), (list2 == null || (str4 = (String) CollectionsKt.W(1, list2)) == null) ? "" : str4);
        List list3 = this.f67658d.b.f66578c;
        if (list3 != null && (str3 = (String) CollectionsKt.W(2, list3)) != null) {
            str6 = str3;
        }
        this.t = ((in.swiggy.android.commons.utils.contextservice.b) cVar).A(((in.swiggy.android.commons.utils.contextservice.b) cVar).r(), str6);
        this.u = new in.swiggy.android.dls.cardcontainer.a(in.swiggy.android.dls.cardcontainer.l.b, new in.swiggy.android.dls.cardcontainer.d(in.swiggy.android.dls.h.corner_radius_large), in.swiggy.android.dls.cardcontainer.h.f44054a, null, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, false, 56);
        StylizedText stylizedText = this.f67658d.b.b;
        String click_object_name = (stylizedText == null || (analytics = stylizedText.getAnalytics()) == null) ? null : analytics.getClick_object_name();
        this.v = (click_object_name == null || click_object_name.length() == 0) ? "click-callout-widget" : click_object_name;
    }

    public final void R3(in.swiggy.android.track.v4.data.pharma.model.a aVar) {
        ObservableArrayList observableArrayList = this.f67665k;
        observableArrayList.clear();
        Iterator it = CollectionsKt.w0(aVar.f66570c, 2).iterator();
        while (it.hasNext()) {
            observableArrayList.add(new b((in.swiggy.android.track.v4.data.pharma.model.c) it.next(), this.f67664j, this.f67659e, this.f67660f, this.f67661g, this.f67663i, this.f67662h));
        }
    }

    @Override // in.swiggy.android.mvvm.aarch.a, in.swiggy.android.mvvm.base.a
    public final void init() {
        String screenName;
        String impressionObjectName;
        R3(this.f67658d);
        AnalyticsData analyticsData = this.f67658d.f66572e;
        if (analyticsData == null || (screenName = analyticsData.getScreenName()) == null) {
            screenName = "im_track_v4";
        }
        String str = screenName;
        AnalyticsData analyticsData2 = this.f67658d.f66572e;
        if (analyticsData2 == null || (impressionObjectName = analyticsData2.getImpressionObjectName()) == null) {
            impressionObjectName = "impression-callout-widget";
        }
        String str2 = impressionObjectName;
        AnalyticsData analyticsData3 = this.f67658d.f66572e;
        String context = analyticsData3 != null ? analyticsData3.getContext() : null;
        in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a aVar = in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.INSTANCE;
        in.swiggy.android.track.v4.data.pharma.model.a aVar2 = this.f67658d;
        String str3 = aVar2.f66569a;
        AnalyticsData analyticsData4 = aVar2.f66572e;
        Map<String, String> extraData = analyticsData4 != null ? analyticsData4.getExtraData() : null;
        aVar.getClass();
        LinkedHashMap linkedHashMapE = in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.e(this.f67660f, str3, extraData);
        in.swiggy.android.analytics.interfaces.a aVar3 = this.f67663i;
        aVar3.a(aVar3.s(str, str2, this.f67659e, 9999, context, linkedHashMapE));
    }

    @Override // in.swiggy.android.listingkit.interfaces.q
    public final void v2(Object obj) {
        if (obj instanceof in.swiggy.android.track.v4.data.pharma.model.a) {
            in.swiggy.android.track.v4.data.pharma.model.a aVar = (in.swiggy.android.track.v4.data.pharma.model.a) obj;
            if (Intrinsics.e(this.f67658d, aVar)) {
                return;
            }
            this.f67658d = aVar;
            R3(aVar);
        }
    }
}
