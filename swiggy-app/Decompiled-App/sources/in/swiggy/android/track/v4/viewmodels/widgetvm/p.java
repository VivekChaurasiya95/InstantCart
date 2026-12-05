package in.swiggy.android.track.v4.viewmodels.widgetvm;

import android.content.Context;
import androidx.databinding.ObservableArrayList;
import androidx.lifecycle.MutableLiveData;
import in.swiggy.android.tejas.commons.listing.analytics.model.AnalyticsData;
import in.swiggy.android.tejas.commons.listing.grid.model.Padding;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes7.dex */
public final class p extends in.swiggy.android.mvvm.aarch.a implements in.swiggy.android.listingkit.interfaces.q {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public List f67760d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Padding f67761e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final in.swiggy.android.commons.utils.contextservice.c f67762f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final in.swiggy.android.mvvm.services.k f67763g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final in.swiggy.android.track.v4.navigation.a f67764h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final AnalyticsData f67765i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final String f67766j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final int f67767k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final String f67768l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final String f67769m;
    public final in.swiggy.android.differentialapps.b n;
    public boolean o;
    public final in.swiggy.android.dls.cardcontainer.a p;
    public final ObservableArrayList q;
    public final MutableLiveData r;
    public final MutableLiveData s;
    public final MutableLiveData t;
    public final MutableLiveData u;
    public String v;
    public in.swiggy.android.analytics.interfaces.a w;

    public p(List list, Padding padding, in.swiggy.android.commons.utils.contextservice.c cVar, in.swiggy.android.mvvm.services.k kVar, in.swiggy.android.track.v4.navigation.a aVar, AnalyticsData analyticsData, String str, int i2, String str2, String str3, in.swiggy.android.differentialapps.b bVar) {
        list.getClass();
        cVar.getClass();
        kVar.getClass();
        aVar.getClass();
        str.getClass();
        str3.getClass();
        bVar.getClass();
        this.f67760d = list;
        this.f67761e = padding;
        this.f67762f = cVar;
        this.f67763g = kVar;
        this.f67764h = aVar;
        this.f67765i = analyticsData;
        this.f67766j = str;
        this.f67767k = i2;
        this.f67768l = str2;
        this.f67769m = str3;
        this.n = bVar;
        this.p = new in.swiggy.android.dls.cardcontainer.a(in.swiggy.android.dls.cardcontainer.n.b, new in.swiggy.android.dls.cardcontainer.d(in.swiggy.android.dls.h.corner_radius_large), in.swiggy.android.dls.cardcontainer.h.f44054a, null, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, false, 56);
        this.q = new ObservableArrayList();
        int iN = kVar.n(in.swiggy.android.dls.h.spacing_medium);
        this.r = new MutableLiveData(Integer.valueOf(iN));
        this.s = new MutableLiveData(Integer.valueOf(iN));
        this.t = new MutableLiveData(Integer.valueOf(iN));
        this.u = new MutableLiveData(Integer.valueOf(iN));
    }

    public final void R3(List list) {
        String screenName;
        String value;
        String clickObjectName;
        ObservableArrayList observableArrayList = this.q;
        observableArrayList.clear();
        int i2 = 0;
        for (Object obj : list) {
            int i3 = i2 + 1;
            if (i2 < 0) {
                kotlin.collections.a0.p();
                throw null;
            }
            in.swiggy.android.track.v4.data.actionableinfo.model.a aVar = (in.swiggy.android.track.v4.data.actionableinfo.model.a) obj;
            int i4 = in.swiggy.android.commonsui.ui.g.dimen_32dp;
            in.swiggy.android.mvvm.services.k kVar = this.f67763g;
            int iN = kVar.n(i4);
            AnalyticsData analyticsData = aVar.f66421g;
            if ((analyticsData == null || (screenName = analyticsData.getScreenName()) == null) && (screenName = this.v) == null) {
                Intrinsics.l("screenName");
                throw null;
            }
            String str = screenName;
            if (analyticsData == null || (value = analyticsData.getValue()) == null) {
                value = this.f67766j;
            }
            String str2 = value;
            String context = analyticsData != null ? analyticsData.getContext() : null;
            String impressionObjectName = analyticsData != null ? analyticsData.getImpressionObjectName() : null;
            if (analyticsData == null || (clickObjectName = analyticsData.getClickObjectName()) == null) {
                clickObjectName = "click-actionable-info";
            }
            String str3 = clickObjectName;
            Integer numValueOf = Integer.valueOf(i2);
            String attributionContext = analyticsData != null ? analyticsData.getAttributionContext() : null;
            in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a aVar2 = in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.INSTANCE;
            AnalyticsData analyticsData2 = this.f67765i;
            Map<String, String> extraData = analyticsData2 != null ? analyticsData2.getExtraData() : null;
            aVar2.getClass();
            AnalyticsData analyticsData3 = new AnalyticsData(str, str2, context, impressionObjectName, str3, numValueOf, attributionContext, in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.e(this.f67768l, this.f67769m, extraData));
            in.swiggy.android.analytics.interfaces.a aVar3 = this.w;
            if (aVar3 == null) {
                Intrinsics.l("swiggyEventHandler");
                throw null;
            }
            observableArrayList.add(new m(aVar, this.f67762f, kVar, this.f67764h, iN, analyticsData3, aVar3, this.n));
            i2 = i3;
        }
    }

    @Override // in.swiggy.android.mvvm.aarch.a, in.swiggy.android.mvvm.base.a
    public final void init() {
        String screenName;
        String impressionObjectName;
        String value;
        String context;
        Padding padding = this.f67761e;
        if (padding != null) {
            float top = padding.getTop();
            in.swiggy.android.commons.utils.contextservice.b bVar = (in.swiggy.android.commons.utils.contextservice.b) this.f67762f;
            Context context2 = bVar.f31949a;
            Context context3 = bVar.f31949a;
            this.r.setValue(Integer.valueOf(com.google.android.play.core.appupdate.b.Q(top, context2)));
            this.s.setValue(Integer.valueOf(com.google.android.play.core.appupdate.b.Q(padding.getBottom(), context3)));
            this.t.setValue(Integer.valueOf(com.google.android.play.core.appupdate.b.Q(padding.getLeft(), context3)));
            this.u.setValue(Integer.valueOf(com.google.android.play.core.appupdate.b.Q(padding.getRight(), context3)));
        }
        R3(this.f67760d);
        if (this.o) {
            return;
        }
        in.swiggy.android.analytics.interfaces.a aVar = this.w;
        if (aVar == null) {
            Intrinsics.l("swiggyEventHandler");
            throw null;
        }
        if (aVar == null) {
            Intrinsics.l("swiggyEventHandler");
            throw null;
        }
        AnalyticsData analyticsData = this.f67765i;
        if ((analyticsData == null || (screenName = analyticsData.getScreenName()) == null) && (screenName = this.v) == null) {
            Intrinsics.l("screenName");
            throw null;
        }
        if (analyticsData == null || (impressionObjectName = analyticsData.getImpressionObjectName()) == null) {
            impressionObjectName = "impression-actionable-info";
        }
        if (analyticsData == null || (value = analyticsData.getValue()) == null) {
            value = this.f67766j;
        }
        if (analyticsData == null || (context = analyticsData.getContext()) == null) {
            context = "-";
        }
        in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a aVar2 = in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.INSTANCE;
        Map<String, String> extraData = analyticsData != null ? analyticsData.getExtraData() : null;
        aVar2.getClass();
        aVar.a(aVar.s(screenName, impressionObjectName, value, this.f67767k, context, in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.e(this.f67768l, this.f67769m, extraData)));
        this.o = true;
    }

    @Override // in.swiggy.android.listingkit.interfaces.q
    public final void v2(Object obj) {
        if (obj instanceof in.swiggy.android.track.v4.data.actionableinfo.model.b) {
            List list = ((in.swiggy.android.track.v4.data.actionableinfo.model.b) obj).b;
            if (list.size() == this.f67760d.size() && list.equals(this.f67760d)) {
                return;
            }
            this.f67760d = list;
            R3(list);
        }
    }
}
