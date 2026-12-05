package in.swiggy.android.widget_item_floating_progress_button;

import android.content.Context;
import androidx.databinding.ObservableFloat;
import in.swiggy.android.commons.utils.imageutil.BusinessLine;
import in.swiggy.android.listingkit.interfaces.s;
import in.swiggy.android.mvvm.services.k;
import in.swiggy.android.tejas.commons.feature.listing.clusterwidget.datamodel.WidgetMargin;
import in.swiggy.android.tejas.commons.listing.analytics.model.AnalyticsData;
import in.swiggy.android.tejas.feature.floatingprogressbutton.model.c;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes8.dex */
public final class b implements in.swiggy.android.mvvm.base.a, s {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final c f79376a;
    public in.swiggy.android.analytics.interfaces.a b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public in.swiggy.dls.componentkit.progressbutton.a f79377c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final ObservableFloat f79378d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f79379e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final int f79380f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final int f79381g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final int f79382h;

    public b(c cVar, String str, k kVar, in.swiggy.android.commons.utils.contextservice.c cVar2, BusinessLine businessLine) {
        cVar.getClass();
        str.getClass();
        kVar.getClass();
        cVar2.getClass();
        businessLine.getClass();
        this.f79376a = cVar;
        this.f79378d = new ObservableFloat();
        WidgetMargin widgetMarginG = cVar.a().g();
        widgetMarginG = widgetMarginG == null ? new WidgetMargin(0, 0, 0, 0) : widgetMarginG;
        float start = widgetMarginG.getStart();
        Context context = ((in.swiggy.android.commons.utils.contextservice.b) cVar2).f31949a;
        this.f79379e = com.google.android.play.core.appupdate.b.Q(start, context);
        this.f79380f = com.google.android.play.core.appupdate.b.Q(widgetMarginG.getTop(), context);
        this.f79381g = com.google.android.play.core.appupdate.b.Q(widgetMarginG.getEnd(), context);
        this.f79382h = com.google.android.play.core.appupdate.b.Q(widgetMarginG.getBottom(), context);
    }

    @Override // in.swiggy.android.mvvm.base.a
    public final void init() {
    }

    @Override // in.swiggy.android.listingkit.interfaces.s, in.swiggy.android.commonsui.analytics.a
    public final void n() {
        String screenName;
        in.swiggy.android.analytics.interfaces.a aVar = this.b;
        if (aVar == null) {
            Intrinsics.l("swiggyEventHandler");
            throw null;
        }
        c cVar = this.f79376a;
        AnalyticsData analyticsDataA = cVar.a().a();
        if (analyticsDataA == null || (screenName = analyticsDataA.getScreenName()) == null) {
            screenName = "-";
        }
        AnalyticsData analyticsDataA2 = cVar.a().a();
        in.swiggy.android.analytics.gtm.c cVarT = aVar.t(screenName, analyticsDataA2 != null ? analyticsDataA2.getImpressionObjectName() : null, "", 9999);
        in.swiggy.android.analytics.interfaces.a aVar2 = this.b;
        if (aVar2 != null) {
            aVar2.a(cVarT);
        } else {
            Intrinsics.l("swiggyEventHandler");
            throw null;
        }
    }
}
