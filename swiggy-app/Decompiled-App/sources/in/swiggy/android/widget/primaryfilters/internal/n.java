package in.swiggy.android.widget.primaryfilters.internal;

import androidx.databinding.ObservableField;
import androidx.databinding.ObservableFloat;
import in.swiggy.android.listingkit.interfaces.s;
import in.swiggy.android.tejas.commons.listing.analytics.model.AnalyticsData;
import in.swiggy.android.widget.primaryfilters.vegmode.VegModeState;
import in.swiggy.dls.componentkit.vegmode.VegModeToggleState;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.jvm.functions.Function0;

/* JADX INFO: loaded from: classes8.dex */
public final class n implements a, s, in.swiggy.android.listingkit.interfaces.d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final in.swiggy.android.tejas.feature.home.model.primaryfilter.h f76458a;
    public final in.swiggy.android.mvvm.services.k b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f76459c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final in.swiggy.android.analytics.interfaces.a f76460d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final in.swiggy.android.listingkit.handlers.c f76461e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final AnalyticsData f76462f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final String f76463g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final String f76464h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final ObservableFloat f76465i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final Lazy f76466j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final Lazy f76467k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final ObservableField f76468l;

    public n(in.swiggy.android.tejas.feature.home.model.primaryfilter.h hVar, in.swiggy.android.mvvm.services.k kVar, int i2, in.swiggy.android.commons.utils.contextservice.c cVar, in.swiggy.android.analytics.interfaces.a aVar, in.swiggy.android.listingkit.handlers.c cVar2, AnalyticsData analyticsData, String str, String str2) {
        VegModeToggleState vegModeToggleState;
        kVar.getClass();
        cVar.getClass();
        aVar.getClass();
        str.getClass();
        str2.getClass();
        this.f76458a = hVar;
        this.b = kVar;
        this.f76459c = i2;
        this.f76460d = aVar;
        this.f76461e = cVar2;
        this.f76462f = analyticsData;
        this.f76463g = str;
        this.f76464h = str2;
        this.f76465i = new ObservableFloat(1.0f);
        int iN = (i2 - kVar.n(in.swiggy.android.commonsui.ui.g.dimen_40dp)) / 2;
        final int i3 = 0;
        this.f76466j = LazyKt.lazy(new Function0(this) { // from class: in.swiggy.android.widget.primaryfilters.internal.l
            public final /* synthetic */ n b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i4 = i3;
                n nVar = this.b;
                switch (i4) {
                    case 0:
                        in.swiggy.android.analytics.interfaces.a aVar2 = nVar.f76460d;
                        AnalyticsData analyticsData2 = nVar.f76462f;
                        return new b(aVar2, analyticsData2.getScreenName(), analyticsData2.getPosition(), analyticsData2.getImpressionObjectName(), analyticsData2.getValue(), analyticsData2.getContext());
                    default:
                        in.swiggy.android.analytics.interfaces.a aVar3 = nVar.f76460d;
                        AnalyticsData analyticsData3 = nVar.f76462f;
                        String screenName = analyticsData3.getScreenName();
                        Integer position = analyticsData3.getPosition();
                        String clickObjectName = analyticsData3.getClickObjectName();
                        String value = analyticsData3.getValue();
                        String context = analyticsData3.getContext();
                        String str3 = nVar.f76464h;
                        Integer position2 = analyticsData3.getPosition();
                        Integer numValueOf = Integer.valueOf(position2 != null ? position2.intValue() : 9999);
                        Integer position3 = analyticsData3.getPosition();
                        return new in.swiggy.android.listingkit.analytics.c(aVar3, screenName, position, clickObjectName, value, context, "image_card", str3, null, numValueOf, Integer.valueOf(position3 != null ? position3.intValue() : 9999), "collection");
                }
            }
        });
        final int i4 = 1;
        this.f76467k = LazyKt.lazy(new Function0(this) { // from class: in.swiggy.android.widget.primaryfilters.internal.l
            public final /* synthetic */ n b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i5 = i4;
                n nVar = this.b;
                switch (i5) {
                    case 0:
                        in.swiggy.android.analytics.interfaces.a aVar2 = nVar.f76460d;
                        AnalyticsData analyticsData2 = nVar.f76462f;
                        return new b(aVar2, analyticsData2.getScreenName(), analyticsData2.getPosition(), analyticsData2.getImpressionObjectName(), analyticsData2.getValue(), analyticsData2.getContext());
                    default:
                        in.swiggy.android.analytics.interfaces.a aVar3 = nVar.f76460d;
                        AnalyticsData analyticsData3 = nVar.f76462f;
                        String screenName = analyticsData3.getScreenName();
                        Integer position = analyticsData3.getPosition();
                        String clickObjectName = analyticsData3.getClickObjectName();
                        String value = analyticsData3.getValue();
                        String context = analyticsData3.getContext();
                        String str3 = nVar.f76464h;
                        Integer position2 = analyticsData3.getPosition();
                        Integer numValueOf = Integer.valueOf(position2 != null ? position2.intValue() : 9999);
                        Integer position3 = analyticsData3.getPosition();
                        return new in.swiggy.android.listingkit.analytics.c(aVar3, screenName, position, clickObjectName, value, context, "image_card", str3, null, numValueOf, Integer.valueOf(position3 != null ? position3.intValue() : 9999), "collection");
                }
            }
        });
        int i5 = m.f76457a[hVar.d().ordinal()];
        if (i5 != 1) {
            vegModeToggleState = i5 != 2 ? VegModeToggleState.NONE : VegModeToggleState.VEG;
        } else {
            vegModeToggleState = VegModeToggleState.PURE_VEG;
        }
        this.f76468l = new ObservableField(new VegModeState(vegModeToggleState, hVar.getTitle(), iN <= 0 ? 0 : iN, i2));
    }

    @Override // in.swiggy.android.widget.primaryfilters.internal.a
    public final void J0(float f2) {
        if (f2 <= 1.0f) {
            this.f76465i.f(f2);
        }
    }

    @Override // in.swiggy.android.mvvm.base.a
    public final void init() {
        int i2 = in.swiggy.android.commonsui.ui.g.dimen_40dp;
        in.swiggy.android.mvvm.services.k kVar = this.b;
        int iN = kVar.n(i2);
        int i3 = this.f76459c;
        if (i3 > iN) {
            J0(i3 / (kVar.n(in.swiggy.android.commonsui.ui.g.dimen_40dp) * 1.0f));
        }
    }

    @Override // in.swiggy.android.listingkit.interfaces.s, in.swiggy.android.commonsui.analytics.a
    public final void n() {
        ((b) this.f76466j.getF87262a()).m(this.f76462f.getExtraData());
    }

    @Override // in.swiggy.android.listingkit.interfaces.d
    public final void onClick() {
        in.swiggy.android.listingkit.handlers.c cVar = this.f76461e;
        if (cVar != null) {
            cVar.I2(new h(this.f76458a), this);
        }
        Lazy lazy = this.f76467k;
        in.swiggy.android.listingkit.analytics.c cVar2 = (in.swiggy.android.listingkit.analytics.c) lazy.getF87262a();
        AnalyticsData analyticsData = this.f76462f;
        cVar2.Z0(analyticsData.getExtraData());
        in.swiggy.android.listingkit.interfaces.c.d0((in.swiggy.android.listingkit.analytics.c) lazy.getF87262a(), this.f76463g, null, analyticsData.getExtraData(), 6);
    }
}
