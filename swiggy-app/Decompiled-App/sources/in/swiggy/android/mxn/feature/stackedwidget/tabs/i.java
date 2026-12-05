package in.swiggy.android.mxn.feature.stackedwidget.tabs;

import androidx.databinding.ObservableBoolean;
import in.swiggy.android.commons.utils.imageutil.BusinessLine;
import in.swiggy.android.commonsui.view.fonts.DlsFontV2;
import in.swiggy.android.dls.textview.TextStyleV2;
import in.swiggy.android.dls.theme.ThemeType;
import in.swiggy.android.tejas.commons.home.model.AutoscrollConfig;
import in.swiggy.android.tejas.commons.listing.analytics.model.AnalyticsData;
import in.swiggy.android.tejas.commons.listing.navigation.model.Tab;
import in.swiggy.android.tejas.commons.model.LabelFont;

/* JADX INFO: loaded from: classes6.dex */
public final class i implements s {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Tab f59257a;
    public final AnalyticsData b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final in.swiggy.android.analytics.interfaces.a f59258c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final in.swiggy.android.dls.imageloading.h f59259d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final in.swiggy.android.commonsui.utils.dls.g f59260e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final o f59261f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final BusinessLine f59262g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final int f59263h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final int f59264i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final int f59265j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final in.swiggy.dls.im.componentkit.stackedWidget.a f59266k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final in.swiggy.dls.im.componentkit.stackedWidget.d f59267l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final ObservableBoolean f59268m;
    public in.swiggy.android.imshoppinglist.databinding.f n;
    public boolean o;

    /* JADX WARN: Code duplicated, block: B:32:0x009e  */
    public i(Tab tab, boolean z, in.swiggy.android.mvvm.services.k kVar, AnalyticsData analyticsData, in.swiggy.android.analytics.interfaces.a aVar, in.swiggy.android.commonsui.utils.dls.a aVar2, in.swiggy.android.commonsui.utils.dls.g gVar, o oVar, BusinessLine businessLine, int i2, in.swiggy.android.tejas.feature.home.model.stackedwidget.b bVar) {
        in.swiggy.dls.im.componentkit.stackedWidget.a aVar3;
        TextStyleV2 textStyleV2L0;
        TextStyleV2 textStyleV2L1;
        DlsFontV2 dlsFontV2B0;
        TextStyleV2 textStyleV2L2;
        DlsFontV2 dlsFontV2B1;
        DlsFontV2 dlsFontV2B2;
        DlsFontV2 dlsFontV2B3;
        int i3;
        Long lValueOf;
        tab.getClass();
        kVar.getClass();
        aVar.getClass();
        aVar2.getClass();
        businessLine.getClass();
        this.f59257a = tab;
        this.b = analyticsData;
        this.f59258c = aVar;
        this.f59259d = aVar2;
        this.f59260e = gVar;
        this.f59261f = oVar;
        this.f59262g = businessLine;
        this.f59263h = i2;
        this.f59264i = kVar.n(z ? in.swiggy.android.commonsui.ui.g.dimen_0dp : in.swiggy.android.commonsui.ui.g.dimen_8dp);
        BusinessLine businessLine2 = BusinessLine.Dineout;
        this.f59265j = businessLine == businessLine2 ? kVar.n(in.swiggy.android.commonsui.ui.g.dimen_30dp) : kVar.n(in.swiggy.android.commonsui.ui.g.dimen_28dp);
        if (bVar != null) {
            if (businessLine == BusinessLine.Instamart) {
                i3 = in.swiggy.android.dls.q.Theme_Swiggy_Instamart_Light;
            } else if (businessLine == businessLine2) {
                ThemeType themeType = ThemeType.DINEOUT_LIGHT;
                themeType.getClass();
                int i4 = in.swiggy.android.dlsutils.c.f45336a[themeType.ordinal()];
                if (i4 != 1) {
                    i3 = i4 != 2 ? in.swiggy.android.dls.q.Theme_Swiggy_Storefront_Light : in.swiggy.android.dls.q.Theme_Swiggy_Dineout_Dark;
                } else {
                    i3 = in.swiggy.android.dls.q.Theme_Swiggy_Dineout_Light;
                }
            } else {
                i3 = in.swiggy.android.dls.q.Theme_Swiggy_Storefront_Light;
            }
            AutoscrollConfig autoScrollConfig = tab.getAutoScrollConfig();
            if (autoScrollConfig != null) {
                int durationInSec = autoScrollConfig.getDurationInSec();
                Integer numValueOf = durationInSec <= 0 ? null : Integer.valueOf(durationInSec);
                if (numValueOf != null) {
                    lValueOf = Long.valueOf(numValueOf.intValue());
                } else {
                    lValueOf = null;
                }
            } else {
                lValueOf = null;
            }
            aVar3 = new in.swiggy.dls.im.componentkit.stackedWidget.a(lValueOf != null ? lValueOf.longValue() : bVar.d(), bVar.c(), kVar.t(in.swiggy.android.dlsutils.e.f(bVar.a(), "button_background_primary"), i3), kVar.t(in.swiggy.android.dlsutils.e.f(bVar.e(), "button_background_primary"), i3), bVar.b().getTopLeft(), bVar.b().getTopRight(), bVar.b().getBottomLeft(), bVar.b().getBottomRight());
        } else {
            aVar3 = null;
        }
        this.f59266k = aVar3;
        LabelFont titleSelectedFont = tab.getTitleSelectedFont();
        if (titleSelectedFont == null || (dlsFontV2B3 = in.swiggy.android.instamart_widgets.di.b.b0(titleSelectedFont, null)) == null || (textStyleV2L0 = androidx.camera.core.impl.utils.executor.i.l0(dlsFontV2B3)) == null) {
            textStyleV2L0 = businessLine == businessLine2 ? TextStyleV2.OVERLINE_NEUTRAL_MEDIUM : TextStyleV2.CAPTION_NEUTRAL_BOLD;
        }
        LabelFont titleUnselectedFont = tab.getTitleUnselectedFont();
        if (titleUnselectedFont == null || (dlsFontV2B2 = in.swiggy.android.instamart_widgets.di.b.b0(titleUnselectedFont, null)) == null || (textStyleV2L1 = androidx.camera.core.impl.utils.executor.i.l0(dlsFontV2B2)) == null) {
            textStyleV2L1 = businessLine == businessLine2 ? TextStyleV2.OVERLINE_NEUTRAL_MEDIUM : TextStyleV2.CAPTION_NEUTRAL_BOLD;
        }
        LabelFont subTitleSelectedFont = tab.getSubTitleSelectedFont();
        TextStyleV2 textStyleV2L3 = (subTitleSelectedFont == null || (dlsFontV2B1 = in.swiggy.android.instamart_widgets.di.b.b0(subTitleSelectedFont, null)) == null || (textStyleV2L3 = androidx.camera.core.impl.utils.executor.i.l0(dlsFontV2B1)) == null) ? TextStyleV2.CAPTION_NEUTRAL_MEDIUM : textStyleV2L3;
        LabelFont subTitleUnselectedFont = tab.getSubTitleUnselectedFont();
        this.f59267l = new in.swiggy.dls.im.componentkit.stackedWidget.d(textStyleV2L0, textStyleV2L1, textStyleV2L3, (subTitleUnselectedFont == null || (dlsFontV2B0 = in.swiggy.android.instamart_widgets.di.b.b0(subTitleUnselectedFont, null)) == null || (textStyleV2L2 = androidx.camera.core.impl.utils.executor.i.l0(dlsFontV2B0)) == null) ? TextStyleV2.CAPTION_NEUTRAL_MEDIUM : textStyleV2L2);
        this.f59268m = new ObservableBoolean(tab.isSelected());
    }

    @Override // in.swiggy.android.mxn.feature.stackedwidget.tabs.s
    public final Tab E() {
        return this.f59257a;
    }

    @Override // in.swiggy.android.mxn.feature.stackedwidget.tabs.s
    public final void N(boolean z) {
        this.f59257a.setSelected(z);
        this.f59268m.f(z);
    }

    @Override // in.swiggy.android.mxn.feature.stackedwidget.tabs.s, in.swiggy.android.mvvm.base.a
    public final void init() {
    }

    @Override // in.swiggy.android.listingkit.interfaces.a
    public final in.swiggy.android.analytics.interfaces.a k() {
        return this.f59258c;
    }

    @Override // in.swiggy.android.listingkit.interfaces.a
    public final AnalyticsData l() {
        return this.b;
    }
}
