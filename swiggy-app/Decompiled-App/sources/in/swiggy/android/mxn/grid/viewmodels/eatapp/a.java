package in.swiggy.android.mxn.grid.viewmodels.eatapp;

import androidx.databinding.ObservableField;
import com.newrelic.agent.android.instrumentation.JSONObjectInstrumentation;
import in.swiggy.android.apputils.g0;
import in.swiggy.android.commons.utils.w;
import in.swiggy.android.commonsui.utils.dls.i;
import in.swiggy.android.commonsui.utils.dls.j;
import in.swiggy.android.dls.imageloading.e;
import in.swiggy.android.mndutils.interfaces.p;
import in.swiggy.android.tejas.commons.feature.dineout.widgets.model.LogoCtx;
import in.swiggy.android.tejas.commons.feature.home.model.eatapp.DynamicBannerEntity;
import in.swiggy.android.tejas.commons.feature.home.model.eatapp.DynamicBannerLogoStyle;
import in.swiggy.android.tejas.commons.feature.listing.clusterwidget.datamodel.WidgetMargin;
import in.swiggy.android.tejas.commons.listing.analytics.model.AnalyticsData;
import in.swiggy.android.tejas.commons.listing.cta.model.CTA;
import in.swiggy.android.tejas.commons.listing.grid.model.Dimension;
import in.swiggy.android.widget.commons.d;
import in.swiggy.dls.common_component_kit.model.DoTextInfoV2;
import in.swiggy.dls.common_component_kit.model.l;
import in.swiggy.dls.componentkit.deals.datamodels.CtaType;
import in.swiggy.dls.componentkit.eatapp.datamodel.b;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes6.dex */
public final class a extends d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final DynamicBannerEntity f59569a;
    public final int b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f59570c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final in.swiggy.android.analytics.interfaces.a f59571d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final j f59572e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final i f59573f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final p f59574g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final boolean f59575h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final ObservableField f59576i;

    public a(DynamicBannerEntity dynamicBannerEntity, int i2, int i3, in.swiggy.android.analytics.interfaces.a aVar, j jVar, i iVar, p pVar) {
        String link;
        aVar.getClass();
        jVar.getClass();
        iVar.getClass();
        pVar.getClass();
        this.f59569a = dynamicBannerEntity;
        this.b = i2;
        this.f59570c = i3;
        this.f59571d = aVar;
        this.f59572e = jVar;
        this.f59573f = iVar;
        this.f59574g = pVar;
        CTA action = dynamicBannerEntity.getAction();
        boolean z = false;
        if (action != null && (link = action.getLink()) != null && link.length() > 0) {
            z = true;
        }
        this.f59575h = z;
        this.f59576i = new ObservableField();
    }

    @Override // in.swiggy.android.widget.commons.d, in.swiggy.android.mvvm.base.a
    public final void init() {
        String logo;
        String name;
        String string;
        String context;
        Dimension width;
        Dimension height;
        DynamicBannerEntity dynamicBannerEntity = this.f59569a;
        DynamicBannerLogoStyle logoStyle = dynamicBannerEntity.getLogoStyle();
        WidgetMargin margin = logoStyle != null ? logoStyle.getMargin() : null;
        DoTextInfoV2 doTextInfoV2C = g0.c(dynamicBannerEntity.getTitle());
        DoTextInfoV2 doTextInfoV2C2 = g0.c(dynamicBannerEntity.getText());
        DoTextInfoV2 doTextInfoV2C3 = g0.c(dynamicBannerEntity.getSubText());
        String iconUrl = dynamicBannerEntity.getIconUrl();
        String str = "";
        if (iconUrl == null) {
            iconUrl = "";
        }
        e eVar = new e(iconUrl, j.b(this.f59572e, false, null, null, false, false, 511), i.c(this.f59573f, 0, false, null, false, 31));
        CTA action = dynamicBannerEntity.getAction();
        if (action != null) {
            action.getText();
            action.getLink();
            CtaType.Primary.getClass();
        }
        String backgroundImageId = dynamicBannerEntity.getBackgroundImageId();
        if (backgroundImageId == null) {
            backgroundImageId = "";
        }
        e eVar2 = new e(backgroundImageId, j.b(this.f59572e, false, null, null, false, false, 511), i.c(this.f59573f, 0, false, null, false, 31));
        DoTextInfoV2 doTextInfoV2C4 = g0.c(dynamicBannerEntity.getFooter());
        LogoCtx logo2 = dynamicBannerEntity.getLogo();
        if (logo2 == null || (logo = logo2.getLogo()) == null) {
            logo = "";
        }
        e eVar3 = new e(logo, j.b(this.f59572e, false, null, null, false, false, 511), i.c(this.f59573f, 0, false, null, false, 31));
        DynamicBannerLogoStyle logoStyle2 = dynamicBannerEntity.getLogoStyle();
        Float fValueOf = (logoStyle2 == null || (height = logoStyle2.getHeight()) == null) ? null : Float.valueOf(height.getValue());
        DynamicBannerLogoStyle logoStyle3 = dynamicBannerEntity.getLogoStyle();
        this.f59576i.f(new in.swiggy.dls.componentkit.eatapp.datamodel.a(doTextInfoV2C, doTextInfoV2C2, doTextInfoV2C3, eVar, eVar2, doTextInfoV2C4, eVar3, new b(fValueOf, (logoStyle3 == null || (width = logoStyle3.getWidth()) == null) ? null : Float.valueOf(width.getValue()), new l(margin != 0 ? margin.getStart() : 0, margin != null ? margin.getTop() : 0, margin != 0 ? margin.getEnd() : 0, margin != null ? margin.getBottom() : 0))));
        try {
            AnalyticsData analyticsData = dynamicBannerEntity.getAnalyticsData();
            JSONObject jSONObject = (analyticsData == null || (context = analyticsData.getContext()) == null) ? null : new JSONObject(context);
            if (jSONObject != null) {
                jSONObject.put("ctaAvailable", String.valueOf(this.f59575h));
            }
            if (jSONObject != null && (string = JSONObjectInstrumentation.toString(jSONObject)) != null) {
                str = string;
            }
        } catch (Exception e2) {
            if (a.class.isAnonymousClass()) {
                name = a.class.getName();
                if (name.length() > 23) {
                    name = name.substring(name.length() - 23, name.length());
                }
            } else {
                name = a.class.getSimpleName();
                if (name.length() > 23) {
                    name = name.substring(0, 23);
                }
            }
            w.l(name, e2);
        }
        String str2 = str;
        AnalyticsData analyticsData2 = dynamicBannerEntity.getAnalyticsData();
        String screenName = analyticsData2 != null ? analyticsData2.getScreenName() : null;
        AnalyticsData analyticsData3 = dynamicBannerEntity.getAnalyticsData();
        String impressionObjectName = analyticsData3 != null ? analyticsData3.getImpressionObjectName() : null;
        AnalyticsData analyticsData4 = dynamicBannerEntity.getAnalyticsData();
        this.f59571d.a(this.f59571d.q(screenName, impressionObjectName, "", String.valueOf(analyticsData4 != null ? analyticsData4.getPosition() : null), str2));
    }
}
