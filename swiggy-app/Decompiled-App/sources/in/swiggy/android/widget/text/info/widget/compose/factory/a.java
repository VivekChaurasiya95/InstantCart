package in.swiggy.android.widget.text.info.widget.compose.factory;

import com.google.firebase.remoteconfig.FirebaseRemoteConfig;
import in.swiggy.android.dls.textview.TextColor;
import in.swiggy.android.dls.textview.TextStyleV2;
import in.swiggy.android.dls.theme.ThemeColorMode;
import in.swiggy.android.doutils.f;
import in.swiggy.android.tejas.commons.feature.dineout.widgets.model.TextInfoWidgetData;
import in.swiggy.android.tejas.commons.listing.analytics.model.AnalyticsData;
import in.swiggy.android.tejas.commons.listing.cta.model.CTA;
import in.swiggy.android.tejas.commons.listing.grid.model.ThemeInfo;
import in.swiggy.android.tejas.commons.listing.grid.model.WidgetTheme;
import in.swiggy.android.tejas.commons.oldapi.models.listing.cards.CTAData;
import in.swiggy.android.widget.compose.kit.b2;
import in.swiggy.android.widget.compose.kit.h1;
import in.swiggy.android.widget.compose.kit.o;
import in.swiggy.dls.common_component_kit.model.DoTextInfoV2;
import java.util.HashMap;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlin.text.w;
import kotlinx.coroutines.flow.e0;
import kotlinx.coroutines.flow.i;
import kotlinx.coroutines.flow.p0;

/* JADX INFO: loaded from: classes8.dex */
public final class a extends o {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final TextInfoWidgetData f78820a;
    public final b2 b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final in.swiggy.android.analytics.interfaces.a f78821c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final AnalyticsData f78822d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Function0 f78823e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public boolean f78824f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final e0 f78825g;

    /* JADX WARN: Code duplicated, block: B:46:0x00ed  */
    public a(String str, TextInfoWidgetData textInfoWidgetData, b2 b2Var, in.swiggy.android.analytics.interfaces.a aVar, AnalyticsData analyticsData, Function0 function0) {
        ThemeInfo defaultMode;
        String backgroundColor;
        ThemeInfo defaultMode2;
        ThemeInfo darkMode;
        String str2;
        String str3;
        ThemeColorMode themeColorMode = ThemeColorMode.Light;
        textInfoWidgetData.getClass();
        b2Var.getClass();
        aVar.getClass();
        themeColorMode.getClass();
        this.f78820a = textInfoWidgetData;
        this.b = b2Var;
        this.f78821c = aVar;
        this.f78822d = analyticsData;
        this.f78823e = function0;
        DoTextInfoV2 doTextInfoV2A = f.a(textInfoWidgetData.getTitle());
        DoTextInfoV2 doTextInfoV2A2 = f.a(textInfoWidgetData.getDescription());
        HashMap<String, String> metaInfoMap = textInfoWidgetData.getMetaInfoMap();
        Double dF = (metaInfoMap == null || (str3 = metaInfoMap.get("lat")) == null) ? null : w.f(str3);
        HashMap<String, String> metaInfoMap2 = textInfoWidgetData.getMetaInfoMap();
        Double dF2 = (metaInfoMap2 == null || (str2 = metaInfoMap2.get("lng")) == null) ? null : w.f(str2);
        HashMap<String, String> metaInfoMap3 = textInfoWidgetData.getMetaInfoMap();
        boolean z = Intrinsics.e(metaInfoMap3 != null ? metaInfoMap3.get("showMap") : null, "true") && dF != null && dF.doubleValue() > FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE && dF2 != null && dF2.doubleValue() > FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE;
        String str4 = doTextInfoV2A.f79601a;
        TextColor textColor = doTextInfoV2A.b;
        TextStyleV2 textStyleV2 = doTextInfoV2A.f79602c;
        boolean z2 = doTextInfoV2A.f79603d;
        String str5 = doTextInfoV2A2.f79601a;
        TextColor textColor2 = doTextInfoV2A2.b;
        TextStyleV2 textStyleV3 = doTextInfoV2A2.f79602c;
        boolean z3 = doTextInfoV2A2.f79603d;
        String iconUrl = textInfoWidgetData.getIconUrl();
        CTA cta = textInfoWidgetData.getCta();
        String link = cta != null ? cta.getLink() : null;
        if (themeColorMode == ThemeColorMode.Dark) {
            WidgetTheme widgetTheme = textInfoWidgetData.getWidgetTheme();
            if (widgetTheme == null || (darkMode = widgetTheme.getDarkMode()) == null || (backgroundColor = darkMode.getBackgroundColor()) == null) {
                WidgetTheme widgetTheme2 = textInfoWidgetData.getWidgetTheme();
                if (widgetTheme2 == null || (defaultMode2 = widgetTheme2.getDefaultMode()) == null) {
                    backgroundColor = null;
                } else {
                    backgroundColor = defaultMode2.getBackgroundColor();
                }
            }
        } else {
            WidgetTheme widgetTheme3 = textInfoWidgetData.getWidgetTheme();
            if (widgetTheme3 == null || (defaultMode = widgetTheme3.getDefaultMode()) == null) {
                backgroundColor = null;
            } else {
                backgroundColor = defaultMode.getBackgroundColor();
            }
        }
        this.f78825g = i.d(i.a(new in.swiggy.android.widget.text.info.widget.compose.kit.b(str, str4, textColor, textStyleV2, z2, str5, textColor2, textStyleV3, z3, iconUrl, link, backgroundColor, dF, dF2, z, textInfoWidgetData.getHideSeparator(), themeColorMode)));
    }

    @Override // in.swiggy.android.widget.compose.kit.o
    public final p0 b() {
        return this.f78825g;
    }

    @Override // in.swiggy.android.widget.compose.kit.o
    public final void c(in.swiggy.android.widget.compose.kit.b bVar) {
        String type;
        bVar.getClass();
        if ((bVar instanceof in.swiggy.android.widget.text.info.widget.compose.kit.a) && ((Boolean) this.f78823e.invoke()).booleanValue()) {
            TextInfoWidgetData textInfoWidgetData = this.f78820a;
            CTA cta = textInfoWidgetData.getCta();
            if (cta == null || (type = cta.getType()) == null) {
                type = CTAData.TYPE_MAPS_DIRECTION;
            }
            CTA cta2 = textInfoWidgetData.getCta();
            this.b.f69854a.a(new h1(type, cta2 != null ? cta2.getLink() : null, null, null, null, null, new TextInfoWidgetComposeViewModel$onAction$1(0, this, a.class, "sendDirectionsClickEvent", "sendDirectionsClickEvent()V", 0), this.f78823e, 60));
        }
    }

    @Override // in.swiggy.android.widget.compose.kit.o
    public final void n() {
        if (((Boolean) this.f78823e.invoke()).booleanValue() && !this.f78824f) {
            this.f78824f = true;
            AnalyticsData analyticsData = this.f78822d;
            String screenName = analyticsData != null ? analyticsData.getScreenName() : null;
            if (screenName == null || StringsKt.T(screenName)) {
                return;
            }
            String impressionObjectName = analyticsData.getImpressionObjectName();
            String value = analyticsData.getValue();
            Integer position = analyticsData.getPosition();
            int iIntValue = position != null ? position.intValue() : -1;
            in.swiggy.android.analytics.interfaces.a aVar = this.f78821c;
            aVar.a(aVar.t(screenName, impressionObjectName, value, iIntValue));
        }
    }
}
