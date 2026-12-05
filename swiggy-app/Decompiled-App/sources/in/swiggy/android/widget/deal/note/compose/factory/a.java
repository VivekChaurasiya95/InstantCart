package in.swiggy.android.widget.deal.note.compose.factory;

import in.swiggy.android.analytics.gtm.c;
import in.swiggy.android.commonsui.view.fonts.DlsFontV2;
import in.swiggy.android.dls.textview.TextStyleV2;
import in.swiggy.android.dls.theme.ThemeColorMode;
import in.swiggy.android.tejas.commons.feature.dineout.offers.model.DealNoteInfo;
import in.swiggy.android.tejas.commons.feature.home.model.pageconfig.splash.TextInfo;
import in.swiggy.android.tejas.commons.listing.analytics.model.AnalyticsData;
import in.swiggy.android.tejas.commons.listing.grid.model.ThemeInfo;
import in.swiggy.android.tejas.commons.listing.grid.model.WidgetTheme;
import in.swiggy.android.tejas.commons.model.LabelFont;
import in.swiggy.android.widget.compose.kit.o;
import kotlin.text.StringsKt;
import kotlinx.coroutines.flow.e0;
import kotlinx.coroutines.flow.i;
import kotlinx.coroutines.flow.p0;

/* JADX INFO: loaded from: classes8.dex */
public final class a extends o {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final in.swiggy.android.analytics.interfaces.a f70217a;
    public final AnalyticsData b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f70218c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final e0 f70219d;

    /* JADX WARN: Code duplicated, block: B:27:0x005b  */
    public a(String str, DealNoteInfo dealNoteInfo, in.swiggy.android.analytics.interfaces.a aVar, AnalyticsData analyticsData, ThemeColorMode themeColorMode) {
        ThemeInfo defaultMode;
        String backgroundColor;
        String str2;
        LabelFont titleFont;
        DlsFontV2 dlsFontV2B0;
        TextStyleV2 textStyleV2L0;
        ThemeInfo defaultMode2;
        ThemeInfo darkMode;
        dealNoteInfo.getClass();
        aVar.getClass();
        themeColorMode.getClass();
        this.f70217a = aVar;
        this.b = analyticsData;
        TextInfo tnc = dealNoteInfo.getTnc();
        String title = tnc != null ? tnc.getTitle() : null;
        String str3 = title == null ? "" : title;
        String subtitle = tnc != null ? tnc.getSubtitle() : null;
        boolean defaultCollapsed = dealNoteInfo.getDefaultCollapsed();
        if (themeColorMode == ThemeColorMode.Dark) {
            WidgetTheme widgetTheme = dealNoteInfo.getWidgetTheme();
            if (widgetTheme == null || (darkMode = widgetTheme.getDarkMode()) == null || (backgroundColor = darkMode.getBackgroundColor()) == null) {
                WidgetTheme widgetTheme2 = dealNoteInfo.getWidgetTheme();
                if (widgetTheme2 == null || (defaultMode2 = widgetTheme2.getDefaultMode()) == null) {
                    str2 = null;
                } else {
                    backgroundColor = defaultMode2.getBackgroundColor();
                }
            }
            str2 = backgroundColor;
        } else {
            WidgetTheme widgetTheme3 = dealNoteInfo.getWidgetTheme();
            if (widgetTheme3 == null || (defaultMode = widgetTheme3.getDefaultMode()) == null) {
                str2 = null;
            } else {
                backgroundColor = defaultMode.getBackgroundColor();
                str2 = backgroundColor;
            }
        }
        this.f70219d = i.d(i.a(new in.swiggy.android.widget.deal.note.compose.kit.a(str, str3, subtitle, defaultCollapsed, str2, (tnc == null || (titleFont = tnc.getTitleFont()) == null || (dlsFontV2B0 = in.swiggy.android.instamart_widgets.di.b.b0(titleFont, null)) == null || (textStyleV2L0 = androidx.camera.core.impl.utils.executor.i.l0(dlsFontV2B0)) == null) ? TextStyleV2.BODY1_NEUTRAL_BOLD : textStyleV2L0, themeColorMode)));
    }

    @Override // in.swiggy.android.widget.compose.kit.o
    public final p0 b() {
        return this.f70219d;
    }

    @Override // in.swiggy.android.widget.compose.kit.o
    public final void c(in.swiggy.android.widget.compose.kit.b bVar) {
        bVar.getClass();
    }

    @Override // in.swiggy.android.widget.compose.kit.o
    public final void n() {
        if (this.f70218c) {
            return;
        }
        this.f70218c = true;
        c cVarS = null;
        AnalyticsData analyticsData = this.b;
        String impressionObjectName = analyticsData != null ? analyticsData.getImpressionObjectName() : null;
        String screenName = analyticsData != null ? analyticsData.getScreenName() : null;
        if (screenName != null && !StringsKt.T(screenName) && impressionObjectName != null && !StringsKt.T(impressionObjectName)) {
            String value = analyticsData.getValue();
            Integer position = analyticsData.getPosition();
            cVarS = this.f70217a.s(screenName, impressionObjectName, value, position != null ? position.intValue() : -1, analyticsData.getContext(), analyticsData.getExtraData());
        }
        if (cVarS != null) {
            this.f70217a.a(cVarS);
        }
    }
}
