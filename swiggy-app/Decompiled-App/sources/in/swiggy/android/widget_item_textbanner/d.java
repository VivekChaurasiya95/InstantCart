package in.swiggy.android.widget_item_textbanner;

import com.newrelic.agent.android.instrumentation.JSONObjectInstrumentation;
import in.swiggy.android.commons.utils.imageutil.BusinessLine;
import in.swiggy.android.commonsui.utils.dls.i;
import in.swiggy.android.commonsui.utils.dls.j;
import in.swiggy.android.commonsui.view.fonts.DlsFontV2;
import in.swiggy.android.dls.cardcontainer.CardThemeColor;
import in.swiggy.android.dls.cardcontainer.p;
import in.swiggy.android.dls.textview.TextColor;
import in.swiggy.android.dls.textview.TextStyleV2;
import in.swiggy.android.dlsutils.e;
import in.swiggy.android.listingkit.interfaces.k;
import in.swiggy.android.listingkit.interfaces.s;
import in.swiggy.android.tejas.commons.events.grid.model.EntityTileTextContainer;
import in.swiggy.android.tejas.commons.feature.dineout.widgets.model.TextBannerEntity;
import in.swiggy.android.tejas.commons.feature.referral.model.MastheadContactSynWidget;
import in.swiggy.android.tejas.commons.listing.analytics.model.AnalyticsData;
import in.swiggy.android.tejas.commons.model.LabelFont;
import in.swiggy.dls.componentkit.f;
import java.util.Map;
import kotlin.Pair;
import kotlin.collections.p0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes8.dex */
public final class d implements in.swiggy.android.mvvm.base.a, s {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final TextBannerEntity f79403a;
    public final int b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f79404c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final BusinessLine f79405d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final boolean f79406e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public j f79407f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public i f79408g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public k f79409h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public in.swiggy.android.analytics.interfaces.a f79410i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public in.swiggy.dls.componentkit.textbanner.d f79411j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public String f79412k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public String f79413l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public String f79414m;

    public d(TextBannerEntity textBannerEntity, int i2, String str, BusinessLine businessLine, boolean z) {
        textBannerEntity.getClass();
        str.getClass();
        businessLine.getClass();
        this.f79403a = textBannerEntity;
        this.b = i2;
        this.f79404c = str;
        this.f79405d = businessLine;
        this.f79406e = z;
    }

    public final in.swiggy.dls.componentkit.textbanner.d a() {
        in.swiggy.dls.componentkit.textbanner.b bVar;
        DlsFontV2 dlsFontV2B0;
        DlsFontV2 dlsFontV2B1;
        in.swiggy.dls.componentkit.textbanner.d dVar = this.f79411j;
        if (dVar != null) {
            return dVar;
        }
        TextBannerEntity textBannerEntity = this.f79403a;
        String title = textBannerEntity.getData().getTitle();
        String titleColor = textBannerEntity.getData().getTitleColor();
        TextColor textColor = TextColor.TEXT_COLOR_HIGH_EMPHASIS;
        TextColor textColorP = in.swiggy.android.instamart_widgets.di.a.P(titleColor, textColor);
        String subtitle = textBannerEntity.getData().getSubtitle();
        subtitle.getClass();
        String string = StringsKt.u0(subtitle).toString();
        if (string.length() == 0) {
            string = null;
        }
        in.swiggy.dls.componentkit.textbanner.c cVar = string == null ? null : new in.swiggy.dls.componentkit.textbanner.c(in.swiggy.android.dlsutils.a.a(textBannerEntity.getData().getSubtitleBackgroundColor(), CardThemeColor.COLOR_BACKGROUND_PRIMARY), in.swiggy.android.instamart_widgets.di.a.P(textBannerEntity.getData().getSubtitleColor(), textColor), textBannerEntity.getData().getSubtitle());
        in.swiggy.dls.componentkit.textbanner.a aVar = new in.swiggy.dls.componentkit.textbanner.a(textBannerEntity.getData().getBackgroundGradient().getStartColor(), textBannerEntity.getData().getBackgroundGradient().getEndColor());
        p pVarD = e.d(textBannerEntity.getData().getBorderColor(), null, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 6);
        boolean z = !(textBannerEntity.getData().getCta().length() == 0);
        if (this.f79406e && StringsKt.T(textBannerEntity.getData().getIconUrl())) {
            bVar = null;
        } else {
            int iconWidth = textBannerEntity.getData().getIconWidth();
            int iconHeight = textBannerEntity.getData().getIconHeight();
            String iconUrl = textBannerEntity.getData().getIconUrl();
            j jVar = this.f79407f;
            if (jVar == null) {
                Intrinsics.l("dlsImageUrlBuilder");
                throw null;
            }
            in.swiggy.android.commonsui.utils.dls.a aVarA = j.a(jVar, this.f79405d, null, null, false, false, 1022);
            i iVar = this.f79408g;
            if (iVar == null) {
                Intrinsics.l("dlsImageLoader");
                throw null;
            }
            bVar = new in.swiggy.dls.componentkit.textbanner.b(iconWidth, iconHeight, new in.swiggy.android.dls.imageloading.e(iconUrl, aVarA, i.c(iVar, f.placeholder_icon, false, null, false, 30)));
        }
        String altText = textBannerEntity.getData().getAccessibilityData().getAltText();
        String altTextCta = textBannerEntity.getData().getAccessibilityData().getAltTextCta();
        Boolean hideChevron = textBannerEntity.getData().getHideChevron();
        LabelFont titleFont = textBannerEntity.getData().getTitleFont();
        TextStyleV2 textStyleV2L0 = (titleFont == null || (dlsFontV2B1 = in.swiggy.android.instamart_widgets.di.b.b0(titleFont, null)) == null) ? null : androidx.camera.core.impl.utils.executor.i.l0(dlsFontV2B1);
        LabelFont subtitleFont = textBannerEntity.getData().getSubtitleFont();
        in.swiggy.dls.componentkit.textbanner.d dVar2 = new in.swiggy.dls.componentkit.textbanner.d(title, textColorP, cVar, aVar, pVarD, z, bVar, altText, altTextCta, hideChevron, textStyleV2L0, (subtitleFont == null || (dlsFontV2B0 = in.swiggy.android.instamart_widgets.di.b.b0(subtitleFont, null)) == null) ? null : androidx.camera.core.impl.utils.executor.i.l0(dlsFontV2B0), new c(this, 0));
        this.f79411j = dVar2;
        return dVar2;
    }

    public final String b(String str) {
        JSONObject jSONObject;
        if (str != null) {
            try {
                jSONObject = StringsKt.T(str) ? new JSONObject() : new JSONObject(str);
            } catch (Exception unused) {
                return str == null ? "-" : str;
            }
        }
        String str2 = this.f79412k;
        if (str2 != null && str2.length() > 0) {
            jSONObject.put("parentOrderId", this.f79412k);
        }
        String str3 = this.f79413l;
        String str4 = "";
        if (str3 == null) {
            str3 = "";
        }
        jSONObject.put("pin", str3);
        String str5 = this.f79414m;
        if (str5 != null) {
            str4 = str5;
        }
        jSONObject.put("table_no", str4);
        jSONObject.put("state", MastheadContactSynWidget.COLLAPSED);
        String string = JSONObjectInstrumentation.toString(jSONObject);
        string.getClass();
        return string;
    }

    public final Map c() {
        TextBannerEntity textBannerEntity = this.f79403a;
        return p0.g(new Pair(EntityTileTextContainer.TITLE, textBannerEntity.getData().getTitle()), new Pair("cta", textBannerEntity.getData().getCta()));
    }

    @Override // in.swiggy.android.mvvm.base.a
    public final void init() {
    }

    @Override // in.swiggy.android.listingkit.interfaces.s, in.swiggy.android.commonsui.analytics.a
    public final void n() {
        String screenName;
        String impressionObjectName;
        String widgetId;
        Map<String, String> mapC;
        Integer position;
        TextBannerEntity textBannerEntity = this.f79403a;
        AnalyticsData analyticsData = textBannerEntity.getData().getAnalyticsData();
        in.swiggy.android.analytics.interfaces.a aVar = this.f79410i;
        if (aVar == null) {
            Intrinsics.l("swiggyEventHandler");
            throw null;
        }
        if (analyticsData == null || (screenName = analyticsData.getScreenName()) == null) {
            screenName = this.f79404c;
        }
        if (analyticsData == null || (impressionObjectName = analyticsData.getImpressionObjectName()) == null) {
            impressionObjectName = "impression-text-banner";
        }
        if (analyticsData == null || (widgetId = analyticsData.getValue()) == null) {
            widgetId = textBannerEntity.getData().getWidgetId();
        }
        int iIntValue = (analyticsData == null || (position = analyticsData.getPosition()) == null) ? this.b : position.intValue();
        String strB = b(analyticsData != null ? analyticsData.getContext() : null);
        if (analyticsData == null || (mapC = analyticsData.getExtraData()) == null) {
            mapC = c();
        }
        in.swiggy.android.analytics.gtm.c cVarS = aVar.s(screenName, impressionObjectName, widgetId, iIntValue, strB, mapC);
        in.swiggy.android.analytics.interfaces.a aVar2 = this.f79410i;
        if (aVar2 != null) {
            aVar2.a(cVarS);
        } else {
            Intrinsics.l("swiggyEventHandler");
            throw null;
        }
    }
}
