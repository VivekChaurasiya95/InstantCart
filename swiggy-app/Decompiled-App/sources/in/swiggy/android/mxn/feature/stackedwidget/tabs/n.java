package in.swiggy.android.mxn.feature.stackedwidget.tabs;

import androidx.databinding.ObservableBoolean;
import androidx.databinding.ObservableField;
import in.swiggy.android.tejas.commons.listing.analytics.model.AnalyticsData;
import in.swiggy.android.tejas.commons.listing.navigation.model.Tab;

/* JADX INFO: loaded from: classes6.dex */
public final class n implements s {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Tab f59281a;
    public final AnalyticsData b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final in.swiggy.android.analytics.interfaces.a f59282c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final in.swiggy.android.mvvm.services.k f59283d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final o f59284e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final o f59285f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public boolean f59286g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final ObservableBoolean f59287h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final ObservableField f59288i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final ObservableField f59289j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public com.moengage.richnotification.internal.b f59290k;

    public n(Tab tab, AnalyticsData analyticsData, in.swiggy.android.analytics.interfaces.a aVar, in.swiggy.android.mvvm.services.k kVar, o oVar, o oVar2) {
        tab.getClass();
        aVar.getClass();
        kVar.getClass();
        this.f59281a = tab;
        this.b = analyticsData;
        this.f59282c = aVar;
        this.f59283d = kVar;
        this.f59284e = oVar;
        this.f59285f = oVar2;
        this.f59287h = new ObservableBoolean(tab.isSelected());
        this.f59288i = new ObservableField(Integer.valueOf(in.swiggy.android.dls.g.orange1));
        this.f59289j = new ObservableField(Float.valueOf(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO));
    }

    @Override // in.swiggy.android.mxn.feature.stackedwidget.tabs.s
    public final Tab E() {
        return this.f59281a;
    }

    @Override // in.swiggy.android.mxn.feature.stackedwidget.tabs.s
    public final void N(boolean z) {
        this.f59281a.setSelected(z);
        this.f59287h.f(z);
    }

    @Override // in.swiggy.android.listingkit.interfaces.a
    public final in.swiggy.android.analytics.interfaces.a k() {
        return this.f59282c;
    }

    @Override // in.swiggy.android.listingkit.interfaces.a
    public final AnalyticsData l() {
        return this.b;
    }
}
