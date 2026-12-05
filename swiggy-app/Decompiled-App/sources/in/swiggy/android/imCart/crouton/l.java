package in.swiggy.android.imCart.crouton;

import androidx.databinding.ObservableBoolean;
import androidx.databinding.ObservableField;
import in.swiggy.android.commons.featureFlags.IFeatureFlags;
import in.swiggy.android.discovery.usecases.e1;
import in.swiggy.android.tejas.commons.listing.analytics.model.AnalyticsData;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.collections.p0;

/* JADX INFO: loaded from: classes6.dex */
public final class l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final in.swiggy.android.commonsui.utils.dls.g f52145a;
    public final in.swiggy.android.commonsui.utils.dls.a b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final in.swiggy.android.analytics.interfaces.a f52146c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final in.swiggy.android.instamart.repository.i f52147d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final e1 f52148e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final IFeatureFlags f52149f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public io.reactivex.disposables.b f52150g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final ObservableBoolean f52151h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final ObservableBoolean f52152i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final ObservableField f52153j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final ObservableField f52154k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final ObservableBoolean f52155l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final ObservableField f52156m;
    public final ObservableField n;
    public String o;
    public AnalyticsData p;
    public final Lazy q;

    public l(in.swiggy.android.commonsui.utils.dls.g gVar, in.swiggy.android.commonsui.utils.dls.a aVar, in.swiggy.android.analytics.interfaces.a aVar2, in.swiggy.android.instamart.repository.i iVar, e1 e1Var, IFeatureFlags iFeatureFlags) {
        aVar2.getClass();
        iFeatureFlags.getClass();
        this.f52145a = gVar;
        this.b = aVar;
        this.f52146c = aVar2;
        this.f52147d = iVar;
        this.f52148e = e1Var;
        this.f52149f = iFeatureFlags;
        this.f52151h = new ObservableBoolean(false);
        this.f52152i = new ObservableBoolean(false);
        this.f52153j = new ObservableField("");
        this.f52154k = new ObservableField("");
        this.f52155l = new ObservableBoolean(false);
        this.f52156m = new ObservableField("");
        this.n = new ObservableField();
        this.o = "";
        this.q = LazyKt.lazy(new in.swiggy.android.fragments.scenesOnboarding.c(this, 5));
    }

    public final void a(boolean z) {
        AnalyticsData analyticsData = this.p;
        if (analyticsData != null) {
            in.swiggy.android.analytics.interfaces.a aVar = this.f52146c;
            if (z) {
                String clickObjectName = analyticsData.getClickObjectName();
                OfferToastHandler$sendEvent$1$1 offerToastHandler$sendEvent$1$1 = new OfferToastHandler$sendEvent$1$1(1, this.f52146c, in.swiggy.android.analytics.interfaces.a.class, "handleOnClickEvent", "handleOnClickEvent(Lin/swiggy/android/analytics/gtm/GtmEventData;)V", 0);
                aVar.getClass();
                String screenName = analyticsData.getScreenName();
                String value = analyticsData.getValue();
                String str = value == null ? "-" : value;
                String context = analyticsData.getContext();
                String str2 = context == null ? "-" : context;
                Integer position = analyticsData.getPosition();
                int iIntValue = position != null ? position.intValue() : 9999;
                Map<String, String> extraData = analyticsData.getExtraData();
                if (extraData == null) {
                    extraData = p0.c();
                }
                Map<String, String> map = extraData;
                if (screenName == null || clickObjectName == null) {
                    return;
                }
                in.swiggy.android.analytics.gtm.c cVarS = aVar.s(screenName, clickObjectName, str, iIntValue, str2, map);
                cVarS.getClass();
                offerToastHandler$sendEvent$1$1.invoke(cVarS);
                return;
            }
            String impressionObjectName = analyticsData.getImpressionObjectName();
            OfferToastHandler$sendEvent$1$2 offerToastHandler$sendEvent$1$2 = new OfferToastHandler$sendEvent$1$2(1, this.f52146c, in.swiggy.android.analytics.interfaces.a.class, "handleImpressionEvent", "handleImpressionEvent(Lin/swiggy/android/analytics/gtm/GtmEventData;)V", 0);
            aVar.getClass();
            String screenName2 = analyticsData.getScreenName();
            String value2 = analyticsData.getValue();
            String str3 = value2 == null ? "-" : value2;
            String context2 = analyticsData.getContext();
            String str4 = context2 == null ? "-" : context2;
            Integer position2 = analyticsData.getPosition();
            int iIntValue2 = position2 != null ? position2.intValue() : 9999;
            Map<String, String> extraData2 = analyticsData.getExtraData();
            if (extraData2 == null) {
                extraData2 = p0.c();
            }
            Map<String, String> map2 = extraData2;
            if (screenName2 == null || impressionObjectName == null) {
                return;
            }
            in.swiggy.android.analytics.gtm.c cVarS2 = aVar.s(screenName2, impressionObjectName, str3, iIntValue2, str4, map2);
            cVarS2.getClass();
            offerToastHandler$sendEvent$1$2.invoke(cVarS2);
        }
    }
}
