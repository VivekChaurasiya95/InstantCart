package in.swiggy.android.track.v4.viewmodels;

import androidx.databinding.ObservableArrayList;
import androidx.databinding.ObservableField;
import androidx.lifecycle.MutableLiveData;
import com.swiggy.gandalf.widgets.v2.Analytics;
import com.swiggy.gandalf.widgets.v2.HalfCardInfo;
import in.swiggy.android.tejas.commons.listing.analytics.model.AnalyticsData;
import java.util.List;
import kotlin.collections.EmptyList;
import kotlin.collections.a0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.MutablePropertyReference1Impl;

/* JADX INFO: loaded from: classes7.dex */
public final class r extends in.swiggy.android.mvvm.aarch.a {
    public static final /* synthetic */ kotlin.reflect.k[] u = {new MutablePropertyReference1Impl(r.class, "halfCardInfo", "getHalfCardInfo()Lcom/swiggy/gandalf/widgets/v2/HalfCardInfo;", 0), com.google.android.gms.internal.mlkit_genai_prompt.a.j(kotlin.jvm.internal.q.f87457a, r.class, "quickActionLoaderData", "getQuickActionLoaderData()Lin/swiggy/android/track/v4/deeplink/model/QuickActionLoaderData;", 0)};

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final in.swiggy.android.commons.utils.contextservice.c f67610d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final in.swiggy.android.mvvm.services.k f67611e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final in.swiggy.android.track.v4.navigation.a f67612f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final in.swiggy.android.track.v4.repository.e f67613g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final in.swiggy.android.differentialapps.b f67614h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public boolean f67615i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final MutableLiveData f67616j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final ObservableArrayList f67617k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final MutableLiveData f67618l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final ObservableField f67619m;
    public in.swiggy.android.tejas.commons.transformers.c n;
    public in.swiggy.android.analytics.interfaces.a o;
    public String p;
    public final in.swiggy.android.commonapp.navigator.e q;
    public final in.swiggy.android.commonapp.navigator.e r;
    public final MutableLiveData s;
    public final q t;

    public r(in.swiggy.android.commons.utils.contextservice.c cVar, in.swiggy.android.mvvm.services.k kVar, in.swiggy.android.track.v4.navigation.a aVar, in.swiggy.android.track.v4.repository.e eVar, in.swiggy.android.differentialapps.b bVar) {
        cVar.getClass();
        kVar.getClass();
        aVar.getClass();
        eVar.getClass();
        bVar.getClass();
        this.f67610d = cVar;
        this.f67611e = kVar;
        this.f67612f = aVar;
        this.f67613g = eVar;
        this.f67614h = bVar;
        this.f67616j = new MutableLiveData("");
        this.f67617k = new ObservableArrayList();
        Boolean bool = Boolean.FALSE;
        this.f67618l = new MutableLiveData(bool);
        this.f67619m = new ObservableField(0);
        this.q = new in.swiggy.android.commonapp.navigator.e(28);
        this.r = new in.swiggy.android.commonapp.navigator.e(28);
        this.s = new MutableLiveData(bool);
        this.t = new q(this, 1);
    }

    /* JADX WARN: Code duplicated, block: B:84:0x0174 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:85:0x0176  */
    /* JADX WARN: Code duplicated, block: B:87:0x017a  */
    /* JADX WARN: Code duplicated, block: B:89:0x018b  */
    /* JADX WARN: Code duplicated, block: B:91:0x018f  */
    /* JADX WARN: Code duplicated, block: B:93:0x0193  */
    @Override // in.swiggy.android.mvvm.aarch.a, in.swiggy.android.mvvm.base.a
    public final void init() {
        String context;
        String str;
        in.swiggy.android.analytics.interfaces.a aVar;
        String str2;
        Analytics analytics;
        Analytics analytics2;
        String str3;
        String value;
        String clickObjectName;
        String screenName;
        this.f67618l.setValue(Boolean.FALSE);
        ObservableArrayList observableArrayList = this.f67617k;
        observableArrayList.clear();
        kotlin.reflect.k[] kVarArr = u;
        int i2 = 0;
        kotlin.reflect.k kVar = kVarArr[0];
        in.swiggy.android.commonapp.navigator.e eVar = this.q;
        HalfCardInfo halfCardInfo = (HalfCardInfo) eVar.getValue(this, kVar);
        in.swiggy.android.track.v4.repository.e eVar2 = this.f67613g;
        if (halfCardInfo != null) {
            this.f67616j.setValue(halfCardInfo.getTitle());
            String title = halfCardInfo.getTitle();
            in.swiggy.android.tejas.commons.transformers.c cVar = this.n;
            if (cVar == null) {
                Intrinsics.l("actionableInfoItemListTransformer");
                throw null;
            }
            Iterable iterable = (List) cVar.transform(halfCardInfo.getItems());
            if (iterable == null) {
                iterable = EmptyList.f87280a;
            }
            title.getClass();
            iterable.getClass();
            int i3 = 0;
            for (Object obj : iterable) {
                int i4 = i3 + 1;
                if (i3 < 0) {
                    a0.p();
                    throw null;
                }
                in.swiggy.android.track.v4.data.actionableinfo.model.a aVar2 = (in.swiggy.android.track.v4.data.actionableinfo.model.a) obj;
                int i5 = in.swiggy.android.commonsui.ui.g.dimen_36dp;
                in.swiggy.android.mvvm.services.k kVar2 = this.f67611e;
                int iN = kVar2.n(i5);
                boolean z = aVar2.f66420f;
                AnalyticsData analyticsData = aVar2.f66421g;
                if (analyticsData == null || (screenName = analyticsData.getScreenName()) == null) {
                    String str4 = this.p;
                    if (str4 == null) {
                        Intrinsics.l("screenName");
                        throw null;
                    }
                    str3 = str4;
                } else {
                    str3 = screenName;
                }
                if (analyticsData == null || (value = analyticsData.getValue()) == null) {
                    value = eVar2.f66964a;
                }
                String str5 = value;
                String context2 = analyticsData != null ? analyticsData.getContext() : null;
                String impressionObjectName = analyticsData != null ? analyticsData.getImpressionObjectName() : null;
                if (analyticsData == null || (clickObjectName = analyticsData.getClickObjectName()) == null) {
                    clickObjectName = "click-actionable-half-card";
                }
                AnalyticsData analyticsData2 = new AnalyticsData(str3, str5, context2, impressionObjectName, clickObjectName, Integer.valueOf(i3), analyticsData != null ? analyticsData.getAttributionContext() : null, analyticsData != null ? analyticsData.getExtraData() : null);
                in.swiggy.android.analytics.interfaces.a aVar3 = this.o;
                if (aVar3 == null) {
                    Intrinsics.l("swiggyEventHandler");
                    throw null;
                }
                observableArrayList.add(new in.swiggy.android.track.v4.viewmodels.widgetvm.o(aVar2, this.f67610d, kVar2, this.f67612f, iN, analyticsData2, aVar3, this.f67614h, new q(this, i2)));
                i3 = i4;
                i2 = i2;
                kVarArr = kVarArr;
            }
        }
        kotlin.reflect.k[] kVarArr2 = kVarArr;
        int i6 = i2;
        if (this.f67615i) {
            return;
        }
        HalfCardInfo halfCardInfo2 = (HalfCardInfo) eVar.getValue(this, kVarArr2[i6]);
        String context3 = (halfCardInfo2 == null || (analytics2 = halfCardInfo2.getAnalytics()) == null) ? null : analytics2.getContext();
        if (context3 != null && context3.length() != 0) {
            HalfCardInfo halfCardInfo3 = (HalfCardInfo) eVar.getValue(this, kVarArr2[i6]);
            if (halfCardInfo3 == null || (analytics = halfCardInfo3.getAnalytics()) == null) {
                str = null;
            } else {
                context = analytics.getContext();
            }
            aVar = this.o;
            if (aVar != null) {
                Intrinsics.l("swiggyEventHandler");
                throw null;
            }
            if (aVar != null) {
                Intrinsics.l("swiggyEventHandler");
                throw null;
            }
            str2 = this.p;
            if (str2 != null) {
                Intrinsics.l("screenName");
                throw null;
            }
            aVar.a(aVar.f(9999, str2, "impression-actionable-half-card", eVar2.f66964a, str));
            this.f67615i = true;
        }
        context = "-";
        str = context;
        aVar = this.o;
        if (aVar != null) {
            Intrinsics.l("swiggyEventHandler");
            throw null;
        }
        if (aVar != null) {
            Intrinsics.l("swiggyEventHandler");
            throw null;
        }
        str2 = this.p;
        if (str2 != null) {
            Intrinsics.l("screenName");
            throw null;
        }
        aVar.a(aVar.f(9999, str2, "impression-actionable-half-card", eVar2.f66964a, str));
        this.f67615i = true;
    }
}
