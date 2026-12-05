package in.swiggy.android.mxn.feature.stackedwidget.tabs;

import androidx.databinding.ObservableBoolean;
import in.swiggy.android.tejas.commons.listing.analytics.model.AnalyticsData;
import in.swiggy.android.tejas.commons.listing.navigation.model.Tab;

/* JADX INFO: loaded from: classes6.dex */
public final class t implements s {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Tab f59305a;
    public final AnalyticsData b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final in.swiggy.android.analytics.interfaces.a f59306c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final o f59307d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final ObservableBoolean f59308e;

    public t(Tab tab, AnalyticsData analyticsData, in.swiggy.android.analytics.interfaces.a aVar, o oVar) {
        tab.getClass();
        aVar.getClass();
        this.f59305a = tab;
        this.b = analyticsData;
        this.f59306c = aVar;
        this.f59307d = oVar;
        this.f59308e = new ObservableBoolean(tab.isSelected());
    }

    @Override // in.swiggy.android.mxn.feature.stackedwidget.tabs.s
    public final Tab E() {
        return this.f59305a;
    }

    @Override // in.swiggy.android.mxn.feature.stackedwidget.tabs.s
    public final void N(boolean z) {
        this.f59305a.setSelected(z);
        this.f59308e.f(z);
    }

    @Override // in.swiggy.android.mxn.feature.stackedwidget.tabs.s, in.swiggy.android.mvvm.base.a
    public final void init() {
    }

    @Override // in.swiggy.android.listingkit.interfaces.a
    public final in.swiggy.android.analytics.interfaces.a k() {
        return this.f59306c;
    }

    @Override // in.swiggy.android.listingkit.interfaces.a
    public final AnalyticsData l() {
        return this.b;
    }
}
