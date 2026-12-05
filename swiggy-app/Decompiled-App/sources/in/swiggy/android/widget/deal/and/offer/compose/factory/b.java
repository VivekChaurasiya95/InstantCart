package in.swiggy.android.widget.deal.and.offer.compose.factory;

import android.graphics.drawable.GradientDrawable;
import androidx.camera.core.impl.utils.executor.i;
import defpackage.w;
import in.swiggy.android.apputils.g0;
import in.swiggy.android.commons.utils.imageutil.BusinessLine;
import in.swiggy.android.commonsui.utils.dls.j;
import in.swiggy.android.commonsui.view.fonts.DlsFont;
import in.swiggy.android.commonsui.view.fonts.DlsFontV2;
import in.swiggy.android.dls.textview.TextColor;
import in.swiggy.android.dls.textview.TextStyle;
import in.swiggy.android.dls.textview.TextStyleV2;
import in.swiggy.android.dls.theme.ThemeColorMode;
import in.swiggy.android.dlsutils.e;
import in.swiggy.android.mndutils.datamodel.ToolTipTargetData;
import in.swiggy.android.mndutils.datamodel.ToolTipType;
import in.swiggy.android.mndutils.interfaces.p;
import in.swiggy.android.tejas.commons.events.grid.model.BackgroundDetailsV2;
import in.swiggy.android.tejas.commons.events.grid.model.ContainerStyleV2;
import in.swiggy.android.tejas.commons.feature.dineout.dynamictooltip.DynamicTooltipV2Entity;
import in.swiggy.android.tejas.commons.feature.dineout.offers.model.DayWiseOfferInfo;
import in.swiggy.android.tejas.commons.feature.dineout.offers.model.DealAndOfferInfo;
import in.swiggy.android.tejas.commons.feature.dineout.offers.model.DineoutOffer;
import in.swiggy.android.tejas.commons.feature.dineout.offers.model.OfferType;
import in.swiggy.android.tejas.commons.feature.dineout.offers.model.OffersInfo;
import in.swiggy.android.tejas.commons.feature.dineout.offers.model.OffersTab;
import in.swiggy.android.tejas.commons.feature.dineout.offers.model.SegmentInfo;
import in.swiggy.android.tejas.commons.feature.dineout.offers.model.TabsOfferInfo;
import in.swiggy.android.tejas.commons.feature.dineout.restaurant.model.Media;
import in.swiggy.android.tejas.commons.feature.dineout.widgets.model.LogoCtx;
import in.swiggy.android.tejas.commons.gradient.GradientStyle;
import in.swiggy.android.tejas.commons.home.model.AutoscrollConfig;
import in.swiggy.android.tejas.commons.listing.analytics.model.AnalyticsData;
import in.swiggy.android.tejas.commons.listing.cta.model.CTA;
import in.swiggy.android.tejas.commons.listing.grid.model.CornerRadius;
import in.swiggy.android.tejas.commons.listing.grid.model.Dimension;
import in.swiggy.android.tejas.commons.listing.grid.model.GridScrollDotIndicator;
import in.swiggy.android.tejas.commons.listing.grid.model.HeaderStyling;
import in.swiggy.android.tejas.commons.listing.grid.model.Padding;
import in.swiggy.android.tejas.commons.listing.navigation.model.Tab;
import in.swiggy.android.tejas.commons.model.LabelFont;
import in.swiggy.android.tejas.commons.model.TextInfoV2;
import in.swiggy.android.tejas.commons.reminderWidgetV2.models.CreativePositionInfo;
import in.swiggy.android.tejas.commons.widgets.model.NudgeChevron;
import in.swiggy.android.tejas.commons.widgets.model.NudgeChevronType;
import in.swiggy.android.tejas.commons.widgets.model.NudgeContent;
import in.swiggy.android.tejas.commons.widgets.model.NudgeData;
import in.swiggy.android.widget.compose.kit.b2;
import in.swiggy.android.widget.compose.kit.h1;
import in.swiggy.android.widget.compose.kit.o;
import in.swiggy.android.widget.deal.and.offer.compose.kit.d;
import in.swiggy.android.widget.deal.and.offer.compose.kit.f;
import in.swiggy.android.widget.deal.and.offer.compose.kit.g;
import in.swiggy.android.widget.deal.and.offer.compose.kit.h;
import in.swiggy.android.widget.deal.and.offer.compose.kit.k;
import in.swiggy.android.widget.deal.and.offer.compose.kit.l;
import in.swiggy.android.widget.deal.and.offer.compose.kit.m;
import in.swiggy.android.widget.deal.and.offer.compose.kit.n;
import in.swiggy.android.widget.deal.and.offer.compose.kit.q;
import in.swiggy.android.widget.deal.and.offer.compose.kit.r;
import in.swiggy.android.widget.deal.and.offer.compose.kit.s;
import in.swiggy.android.widget.deal.and.offer.compose.kit.t;
import in.swiggy.android.widget.deal.and.offer.compose.kit.u;
import in.swiggy.android.widget.deal.and.offer.compose.kit.v;
import in.swiggy.dls.common_component_kit.model.DoTextInfoV2;
import in.swiggy.dls.common_component_kit.model.tooltip.DineCashTooltipConfig;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.collections.CollectionsKt;
import kotlin.collections.EmptyList;
import kotlin.collections.b0;
import kotlin.collections.f0;
import kotlin.collections.o0;
import kotlin.collections.p0;
import kotlin.text.StringsKt;
import kotlinx.coroutines.flow.e0;

/* JADX INFO: loaded from: classes8.dex */
public final class b extends o {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f70056a;
    public final DealAndOfferInfo b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final b2 f70057c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final in.swiggy.android.analytics.interfaces.a f70058d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final AnalyticsData f70059e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final String f70060f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final j f70061g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final p f70062h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final ThemeColorMode f70063i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public boolean f70064j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final DayWiseOfferInfo f70065k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final boolean f70066l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final boolean f70067m;
    public final Map n;
    public final Map o;
    public final Map p;
    public final Map q;
    public final e0 r;

    /* JADX WARN: Code duplicated, block: B:220:0x0384 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:221:0x0386  */
    /* JADX WARN: Code duplicated, block: B:222:0x038b  */
    /* JADX WARN: Code duplicated, block: B:363:0x053a A[EDGE_INSN: B:363:0x053a->B:364:0x053b BREAK  A[LOOP:5: B:358:0x0524->B:490:?]] */
    public b(String str, DealAndOfferInfo dealAndOfferInfo, b2 b2Var, in.swiggy.android.analytics.interfaces.a aVar, AnalyticsData analyticsData, String str2, j jVar, p pVar) {
        Map linkedHashMap;
        Map linkedHashMap2;
        Map linkedHashMap3;
        Map linkedHashMap4;
        m mVar;
        boolean z;
        OffersInfo addOnOffer;
        Padding padding;
        LabelFont titleTypography;
        String titleColor;
        TextColor textColorC;
        SegmentInfo segment;
        SegmentInfo segment2;
        OffersInfo addOnOffer2;
        in.swiggy.android.widget.deal.and.offer.compose.kit.a aVar2;
        n nVar;
        OffersInfo addOnOffer3;
        in.swiggy.android.widget.deal.and.offer.compose.kit.p pVar2;
        TabsOfferInfo tabsOfferInfo;
        CornerRadius cornerRadius;
        TextInfoV2 subInfo;
        String str3;
        BackgroundDetailsV2 background;
        NudgeChevron chevron;
        NudgeChevron chevron2;
        NudgeChevron chevron3;
        Media subInfoIcon;
        Dimension width;
        Media subInfoIcon2;
        Media infoIcon;
        Dimension height;
        Media infoIcon2;
        Dimension width2;
        Media infoIcon3;
        GradientStyle gradientStyle;
        BackgroundDetailsV2 background2;
        LabelFont font;
        TextStyleV2 textStyleV2S;
        String color;
        TextColor textColorC2;
        OffersInfo dineCashInfo;
        OffersInfo dineCashInfo2;
        List<DineoutOffer> offers;
        DineoutOffer dineoutOffer;
        TextStyleV2 textStyleV2L0;
        DlsFontV2 dlsFontV2B0;
        DlsFontV2 dlsFontV2B1;
        TextStyleV2 textStyleV2L1;
        LabelFont font2;
        String color2;
        TextColor textColorC3;
        OffersInfo dineCashInfo3;
        List<DineoutOffer> offers2;
        OffersInfo addOnOffer4;
        List<DineoutOffer> offers3;
        TabsOfferInfo tabsOfferInfo2;
        List<OffersTab> offersTab;
        TabsOfferInfo tabsOfferInfo3;
        List<OffersTab> offersTab2;
        ThemeColorMode themeColorMode = ThemeColorMode.Light;
        dealAndOfferInfo.getClass();
        b2Var.getClass();
        aVar.getClass();
        str2.getClass();
        jVar.getClass();
        pVar.getClass();
        themeColorMode.getClass();
        this.f70056a = str;
        this.b = dealAndOfferInfo;
        this.f70057c = b2Var;
        this.f70058d = aVar;
        this.f70059e = analyticsData;
        this.f70060f = str2;
        this.f70061g = jVar;
        this.f70062h = pVar;
        this.f70063i = themeColorMode;
        DayWiseOfferInfo dayWiseOfferInfo = (DayWiseOfferInfo) CollectionsKt.firstOrNull(dealAndOfferInfo.getDayWiseOfferInfo());
        this.f70065k = dayWiseOfferInfo;
        this.f70066l = dealAndOfferInfo.getOfferType() == OfferType.TYPE_PILL;
        this.f70067m = dealAndOfferInfo.getOfferType() == OfferType.DEAL_AND_OFFER_INFO_TYPE_PILL_TAB_V2;
        if (dayWiseOfferInfo == null || (tabsOfferInfo3 = dayWiseOfferInfo.getTabsOfferInfo()) == null || (offersTab2 = tabsOfferInfo3.getOffersTab()) == null) {
            linkedHashMap = null;
        } else {
            ArrayList arrayList = new ArrayList();
            Iterator<T> it = offersTab2.iterator();
            while (it.hasNext()) {
                f0.u(((OffersTab) it.next()).getTabOffers().getOffers(), arrayList);
            }
            int iA = o0.a(b0.q(arrayList, 10));
            linkedHashMap = new LinkedHashMap(iA < 16 ? 16 : iA);
            for (Object obj : arrayList) {
                linkedHashMap.put(((DineoutOffer) obj).getId(), obj);
            }
        }
        this.n = linkedHashMap == null ? p0.c() : linkedHashMap;
        DayWiseOfferInfo dayWiseOfferInfo2 = this.f70065k;
        if (dayWiseOfferInfo2 == null || (tabsOfferInfo2 = dayWiseOfferInfo2.getTabsOfferInfo()) == null || (offersTab = tabsOfferInfo2.getOffersTab()) == null) {
            linkedHashMap2 = null;
        } else {
            List<OffersTab> list = offersTab;
            int iA2 = o0.a(b0.q(list, 10));
            linkedHashMap2 = new LinkedHashMap(iA2 < 16 ? 16 : iA2);
            for (Object obj2 : list) {
                linkedHashMap2.put(((OffersTab) obj2).getTabInfo().getId(), obj2);
            }
        }
        this.o = linkedHashMap2 == null ? p0.c() : linkedHashMap2;
        DayWiseOfferInfo dayWiseOfferInfo3 = this.f70065k;
        if (dayWiseOfferInfo3 == null || (addOnOffer4 = dayWiseOfferInfo3.getAddOnOffer()) == null || (offers3 = addOnOffer4.getOffers()) == null) {
            linkedHashMap3 = null;
        } else {
            List<DineoutOffer> list2 = offers3;
            int iA3 = o0.a(b0.q(list2, 10));
            linkedHashMap3 = new LinkedHashMap(iA3 < 16 ? 16 : iA3);
            for (Object obj3 : list2) {
                linkedHashMap3.put(((DineoutOffer) obj3).getId(), obj3);
            }
        }
        this.p = linkedHashMap3 == null ? p0.c() : linkedHashMap3;
        DayWiseOfferInfo dayWiseOfferInfo4 = this.f70065k;
        if (dayWiseOfferInfo4 == null || (dineCashInfo3 = dayWiseOfferInfo4.getDineCashInfo()) == null || (offers2 = dineCashInfo3.getOffers()) == null) {
            linkedHashMap4 = null;
        } else {
            List<DineoutOffer> list3 = offers2;
            int iA4 = o0.a(b0.q(list3, 10));
            linkedHashMap4 = new LinkedHashMap(iA4 >= 16 ? iA4 : 16);
            for (Object obj4 : list3) {
                linkedHashMap4.put(((DineoutOffer) obj4).getId(), obj4);
            }
        }
        this.q = linkedHashMap4 == null ? p0.c() : linkedHashMap4;
        DayWiseOfferInfo dayWiseOfferInfo5 = this.f70065k;
        DealAndOfferInfo dealAndOfferInfo2 = this.b;
        HeaderStyling headerStyling = dealAndOfferInfo2.getHeaderStyling();
        boolean z2 = this.f70066l;
        v vVarH = z2 ? h(false) : null;
        if (this.f70067m) {
            OffersInfo addOnOffer5 = dayWiseOfferInfo5 != null ? dayWiseOfferInfo5.getAddOnOffer() : null;
            List<DineoutOffer> offers4 = addOnOffer5 != null ? addOnOffer5.getOffers() : null;
            offers4 = offers4 == null ? EmptyList.f87280a : offers4;
            float f2 = 1.0f;
            if (offers4.isEmpty()) {
                aVar2 = null;
            } else {
                AutoscrollConfig autoscrollConfig = addOnOffer5 != null ? addOnOffer5.getAutoscrollConfig() : null;
                int durationInSec = autoscrollConfig != null ? autoscrollConfig.getDurationInSec() : 0;
                Integer numValueOf = durationInSec <= 0 ? null : Integer.valueOf(durationInSec);
                List<DineoutOffer> list4 = offers4;
                long jIntValue = ((long) (numValueOf != null ? numValueOf.intValue() : 0)) * 1000;
                int resetDurationInSec = autoscrollConfig != null ? autoscrollConfig.getResetDurationInSec() : 0;
                long j2 = ((long) (resetDurationInSec < 0 ? 0 : resetDurationInSec)) * 1000;
                List<DineoutOffer> list5 = list4;
                ArrayList arrayList2 = new ArrayList(b0.q(list5, 10));
                Iterator<T> it2 = list5.iterator();
                while (it2.hasNext()) {
                    arrayList2.add(p((DineoutOffer) it2.next(), true, true));
                }
                int size = list4.size();
                GridScrollDotIndicator dotIndicator = addOnOffer5 != null ? addOnOffer5.getDotIndicator() : null;
                aVar2 = new in.swiggy.android.widget.deal.and.offer.compose.kit.a(arrayList2, (dotIndicator == null || size < 2) ? null : new in.swiggy.android.widget.deal.and.offer.compose.kit.o(size, dotIndicator.getActiveColor(), dotIndicator.getInactiveColor(), dotIndicator.getActiveHeight(), dotIndicator.getInactiveMediumHeight(), dotIndicator.getDotSpacing(), 1.0f), jIntValue > 0 ? jIntValue : 0L, j2);
            }
            if (dayWiseOfferInfo5 == null || (dineCashInfo2 = dayWiseOfferInfo5.getDineCashInfo()) == null || (offers = dineCashInfo2.getOffers()) == null || (dineoutOffer = (DineoutOffer) CollectionsKt.firstOrNull(offers)) == null) {
                nVar = null;
            } else {
                String id = dineoutOffer.getId();
                TextInfoV2 titleV2 = dineoutOffer.getTitleV2();
                String title = titleV2 != null ? titleV2.getTitle() : null;
                String str4 = title == null ? "" : title;
                TextInfoV2 titleV3 = dineoutOffer.getTitleV2();
                TextColor textColor = (titleV3 == null || (color2 = titleV3.getColor()) == null || (textColorC3 = e.c(color2, "text_color_high_emphasis")) == null) ? TextColor.TEXT_COLOR_HIGHEST_EMPHASIS : textColorC3;
                TextInfoV2 titleV4 = dineoutOffer.getTitleV2();
                if (titleV4 == null || (font2 = titleV4.getFont()) == null || (textStyleV2L0 = s(font2)) == null) {
                    LabelFont titleTypography2 = dineoutOffer.getTitleTypography();
                    textStyleV2L0 = (titleTypography2 == null || (dlsFontV2B0 = in.swiggy.android.instamart_widgets.di.b.b0(titleTypography2, null)) == null) ? TextStyleV2.BODY3_NEUTRAL_BOLD : i.l0(dlsFontV2B0);
                }
                TextStyleV2 textStyleV2 = textStyleV2L0;
                String description = dineoutOffer.getDescription();
                String str5 = description == null ? "" : description;
                TextColor textColor2 = TextColor.TEXT_COLOR_LOW_EMPHASIS;
                LabelFont subtitleTypography = dineoutOffer.getSubtitleTypography();
                TextStyleV2 textStyleV3 = (subtitleTypography == null || (dlsFontV2B1 = in.swiggy.android.instamart_widgets.di.b.b0(subtitleTypography, null)) == null || (textStyleV2L1 = i.l0(dlsFontV2B1)) == null) ? TextStyleV2.OVERLINE_NEUTRAL_BOLD : textStyleV2L1;
                LogoCtx offerLogo = dineoutOffer.getOfferLogo();
                String logo = offerLogo != null ? offerLogo.getLogo() : null;
                String str6 = logo == null ? "" : logo;
                LogoCtx offerTheme = dineoutOffer.getOfferTheme();
                nVar = new n(id, str4, textColor, textStyleV2, str5, textColor2, textStyleV3, str6, offerTheme != null ? offerTheme.getLogo() : null);
            }
            DayWiseOfferInfo dayWiseOfferInfo6 = this.f70065k;
            NudgeData nudge = (dayWiseOfferInfo6 == null || (dineCashInfo = dayWiseOfferInfo6.getDineCashInfo()) == null || (nudge = dineCashInfo.getNudge()) == null) ? (dayWiseOfferInfo6 == null || (addOnOffer3 = dayWiseOfferInfo6.getAddOnOffer()) == null) ? null : addOnOffer3.getNudge() : nudge;
            if (nudge != null) {
                NudgeContent content = nudge.getContent();
                ContainerStyleV2 containerStyle = content != null ? content.getContainerStyle() : null;
                if (content != null && (subInfo = content.getInfo()) != null) {
                    String title2 = subInfo.getTitle();
                    subInfo = (title2 == null || StringsKt.T(title2)) ? null : subInfo;
                    if (subInfo == null) {
                        if (content != null) {
                            subInfo = content.getSubInfo();
                        } else {
                            subInfo = null;
                        }
                    }
                } else if (content != null) {
                    subInfo = content.getSubInfo();
                } else {
                    subInfo = null;
                }
                String title3 = subInfo != null ? subInfo.getTitle() : null;
                String str7 = title3 == null ? "" : title3;
                TextColor textColor3 = (subInfo == null || (color = subInfo.getColor()) == null || (textColorC2 = e.c(color, "text_color_high_emphasis")) == null) ? TextColor.TEXT_COLOR_HIGHEST_EMPHASIS_INVERSE : textColorC2;
                TextStyleV2 textStyleV4 = (subInfo == null || (font = subInfo.getFont()) == null || (textStyleV2S = s(font)) == null) ? TextStyleV2.BODY2_NEUTRAL_BOLD : textStyleV2S;
                if (containerStyle != null && (background2 = containerStyle.getBackground()) != null && (backgroundColor = background2.getColor()) != null) {
                    str3 = backgroundColor;
                } else if (containerStyle == null || (background = containerStyle.getBackground()) == null) {
                    str3 = null;
                } else {
                    String backgroundColor = background.getBackgroundColor();
                    str3 = backgroundColor;
                }
                List colors = (containerStyle == null || (gradientStyle = containerStyle.getGradientStyle()) == null) ? null : gradientStyle.getColors();
                List list6 = colors == null ? EmptyList.f87280a : colors;
                String url = (content == null || (infoIcon3 = content.getInfoIcon()) == null) ? null : infoIcon3.getUrl();
                float value = (content == null || (infoIcon2 = content.getInfoIcon()) == null || (width2 = infoIcon2.getWidth()) == null) ? in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO : width2.getValue();
                float value2 = (content == null || (infoIcon = content.getInfoIcon()) == null || (height = infoIcon.getHeight()) == null) ? in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO : height.getValue();
                String url2 = (content == null || (subInfoIcon2 = content.getSubInfoIcon()) == null) ? null : subInfoIcon2.getUrl();
                float value3 = (content == null || (subInfoIcon = content.getSubInfoIcon()) == null || (width = subInfoIcon.getWidth()) == null) ? 16.0f : width.getValue();
                String color3 = (containerStyle == null || (chevron3 = containerStyle.getChevron()) == null) ? null : chevron3.getColor();
                boolean z3 = ((containerStyle == null || (chevron2 = containerStyle.getChevron()) == null) ? null : chevron2.getChevronType()) == NudgeChevronType.CHEVRON_TYPE_ARROW;
                boolean z4 = content != null && content.getTextIconSeparator();
                CreativePositionInfo position = (containerStyle == null || (chevron = containerStyle.getChevron()) == null) ? null : chevron.getPosition();
                int i2 = position == null ? -1 : a.f70055a[position.ordinal()];
                if (i2 == 1 || i2 == 2) {
                    f2 = 0.25f;
                } else if (i2 == 3) {
                    f2 = 0.5f;
                }
                float f3 = f2;
                CTA cta = nudge.getCta();
                String link = cta != null ? cta.getLink() : null;
                CTA cta2 = nudge.getCta();
                pVar2 = new in.swiggy.android.widget.deal.and.offer.compose.kit.p(str7, textColor3, textStyleV4, str3, list6, url, value, value2, url2, value3, color3, z3, z4, f3, link, cta2 != null ? cta2.getType() : null);
            } else {
                pVar2 = null;
            }
            mVar = new m(h(true), aVar2, nVar, pVar2, (dayWiseOfferInfo5 == null || (tabsOfferInfo = dayWiseOfferInfo5.getTabsOfferInfo()) == null || (cornerRadius = tabsOfferInfo.getCornerRadius()) == null) ? 20.0f : cornerRadius.getTopLeft());
        } else {
            headerStyling = headerStyling;
            mVar = null;
        }
        if (vVarH == null) {
            z = false;
            break;
        }
        ArrayList arrayList3 = vVarH.f70170a;
        if (arrayList3.isEmpty()) {
            z = false;
            break;
        }
        Iterator it3 = arrayList3.iterator();
        while (true) {
            if (it3.hasNext()) {
                if (!((t) it3.next()).f70156c.isEmpty()) {
                    z = true;
                    break;
                }
            } else {
                z = false;
                break;
            }
        }
        List<DineoutOffer> offers5 = (dayWiseOfferInfo5 == null || (addOnOffer2 = dayWiseOfferInfo5.getAddOnOffer()) == null) ? null : addOnOffer2.getOffers();
        offers5 = offers5 == null ? EmptyList.f87280a : offers5;
        String str8 = this.f70056a;
        String title4 = (dayWiseOfferInfo5 == null || (segment2 = dayWiseOfferInfo5.getSegment()) == null) ? null : segment2.getTitle();
        title4 = title4 == null ? "" : title4;
        String title5 = (dayWiseOfferInfo5 == null || (segment = dayWiseOfferInfo5.getSegment()) == null) ? null : segment.getTitle();
        boolean z5 = !(title5 == null || StringsKt.T(title5));
        TextColor textColor4 = (headerStyling == null || (titleColor = headerStyling.getTitleColor()) == null || (textColorC = e.c(titleColor, "text_color_high_emphasis")) == null) ? TextColor.TEXT_COLOR_HIGHEST_EMPHASIS : textColorC;
        TextStyleV2 textStyleV2I0 = (headerStyling == null || (titleTypography = headerStyling.getTitleTypography()) == null || (textStyleV2I0 = s(titleTypography)) == null) ? com.facebook.appevents.c.I0(in.swiggy.android.widget.clustercard.di.a.L(DlsFont.Body1Medium)) : textStyleV2I0;
        float bottom = (headerStyling == null || (padding = headerStyling.getPadding()) == null) ? in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO : padding.getBottom();
        String title6 = (dayWiseOfferInfo5 == null || (addOnOffer = dayWiseOfferInfo5.getAddOnOffer()) == null) ? null : addOnOffer.getTitle();
        String str9 = title6 == null ? "" : title6;
        boolean z6 = z2 && z;
        List<DineoutOffer> list7 = offers5;
        ArrayList arrayList4 = new ArrayList(b0.q(list7, 10));
        Iterator<T> it4 = list7.iterator();
        while (it4.hasNext()) {
            arrayList4.add(p((DineoutOffer) it4.next(), z2, false));
        }
        GradientStyle gradientStyle2 = dealAndOfferInfo2.getGradientStyle();
        List colors2 = gradientStyle2 != null ? gradientStyle2.getColors() : null;
        List list8 = colors2 == null ? EmptyList.f87280a : colors2;
        GradientStyle gradientStyle3 = dealAndOfferInfo2.getGradientStyle();
        int angle = (((gradientStyle3 != null ? gradientStyle3.getAngle() : 270) % 360) + 360) % 360;
        GradientDrawable.Orientation orientation = angle != 0 ? angle != 45 ? angle != 90 ? angle != 135 ? angle != 180 ? angle != 225 ? angle != 270 ? angle != 315 ? GradientDrawable.Orientation.LEFT_RIGHT : GradientDrawable.Orientation.TL_BR : GradientDrawable.Orientation.TOP_BOTTOM : GradientDrawable.Orientation.TR_BL : GradientDrawable.Orientation.RIGHT_LEFT : GradientDrawable.Orientation.BR_TL : GradientDrawable.Orientation.BOTTOM_TOP : GradientDrawable.Orientation.BL_TR : GradientDrawable.Orientation.LEFT_RIGHT;
        Padding padding2 = dealAndOfferInfo2.getPadding();
        float left = padding2 != null ? padding2.getLeft() : in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
        Padding padding3 = dealAndOfferInfo2.getPadding();
        float top = padding3 != null ? padding3.getTop() : in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
        Padding padding4 = dealAndOfferInfo2.getPadding();
        float right = padding4 != null ? padding4.getRight() : in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
        Padding padding5 = dealAndOfferInfo2.getPadding();
        r rVar = new r(left, top, right, padding5 != null ? padding5.getBottom() : in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
        boolean z7 = this.f70066l;
        this.r = kotlinx.coroutines.flow.i.d(kotlinx.coroutines.flow.i.a(new l(str8, title4, z5, textColor4, textStyleV2I0, bottom, str9, z6, arrayList4, list8, orientation, rVar, vVarH, mVar, z7 ? 36.0f : 32.0f, z7, this.f70063i)));
    }

    public static in.swiggy.android.widget.deal.and.offer.compose.kit.c p(DineoutOffer dineoutOffer, boolean z, boolean z2) {
        TextStyleV2 textStyleV2S;
        LabelFont font;
        TextStyleV2 textStyleV2S2;
        TextStyleV2 textStyleV2L0;
        DlsFontV2 dlsFontV2B0;
        LabelFont font2;
        DlsFontV2 dlsFontV2B1;
        String id = dineoutOffer.getId();
        TextInfoV2 titleV2 = dineoutOffer.getTitleV2();
        String title = titleV2 != null ? titleV2.getTitle() : null;
        if (title == null) {
            title = "";
        }
        TextInfoV2 titleV3 = dineoutOffer.getTitleV2();
        TextColor textColorC = e.c(titleV3 != null ? titleV3.getColor() : null, "text_color_high_emphasis");
        if (z2) {
            TextInfoV2 titleV4 = dineoutOffer.getTitleV2();
            String color = titleV4 != null ? titleV4.getColor() : null;
            if (color == null || StringsKt.T(color)) {
                textColorC = null;
            }
        }
        if (textColorC == null) {
            textColorC = TextColor.TEXT_COLOR_HIGH_EMPHASIS;
        }
        if (z2) {
            LabelFont titleTypography = dineoutOffer.getTitleTypography();
            if (titleTypography == null || (dlsFontV2B1 = in.swiggy.android.instamart_widgets.di.b.b0(titleTypography, null)) == null || (textStyleV2S = i.l0(dlsFontV2B1)) == null) {
                TextInfoV2 titleV5 = dineoutOffer.getTitleV2();
                textStyleV2S = (titleV5 == null || (font2 = titleV5.getFont()) == null) ? TextStyleV2.BODY3_NEUTRAL_BOLD : s(font2);
            }
        } else {
            TextInfoV2 titleV6 = dineoutOffer.getTitleV2();
            if (titleV6 == null || (font = titleV6.getFont()) == null || (textStyleV2S2 = s(font)) == null) {
                textStyleV2S = z ? TextStyleV2.BODY2_NEUTRAL_BOLD : TextStyleV2.BODY1_NEUTRAL_MEDIUM;
            } else {
                textStyleV2S = textStyleV2S2;
            }
        }
        String description = dineoutOffer.getDescription();
        if (description == null) {
            description = "";
        }
        TextColor textColor = z2 ? TextColor.TEXT_COLOR_LOW_EMPHASIS : TextColor.TEXT_COLOR_MED_EMPHASIS;
        if (z2) {
            LabelFont subtitleTypography = dineoutOffer.getSubtitleTypography();
            if (subtitleTypography == null || (dlsFontV2B0 = in.swiggy.android.instamart_widgets.di.b.b0(subtitleTypography, null)) == null || (textStyleV2L0 = i.l0(dlsFontV2B0)) == null) {
                textStyleV2L0 = TextStyleV2.OVERLINE_NEUTRAL_BOLD;
            }
        } else {
            textStyleV2L0 = TextStyleV2.BODY3_NEUTRAL_REGULAR;
        }
        TextStyleV2 textStyleV2 = textStyleV2L0;
        LogoCtx offerLogo = dineoutOffer.getOfferLogo();
        String logo = offerLogo != null ? offerLogo.getLogo() : null;
        return new in.swiggy.android.widget.deal.and.offer.compose.kit.c(id, title, textColorC, textStyleV2S, description, textColor, textStyleV2, logo == null ? "" : logo);
    }

    public static TextStyleV2 s(LabelFont labelFont) {
        DlsFont dlsFontZ = in.swiggy.android.instamart_widgets.di.b.Z(labelFont, null);
        if (dlsFontZ == DlsFont.NOT_FOUND) {
            dlsFontZ = null;
        }
        TextStyle textStyleL = dlsFontZ != null ? in.swiggy.android.widget.clustercard.di.a.L(dlsFontZ) : null;
        return textStyleL != null ? com.facebook.appevents.c.I0(textStyleL) : i.l0(in.swiggy.android.instamart_widgets.di.b.b0(labelFont, null));
    }

    @Override // in.swiggy.android.widget.compose.kit.o
    public final kotlinx.coroutines.flow.p0 b() {
        return this.r;
    }

    /* JADX WARN: Code duplicated, block: B:96:0x0194  */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    @Override // in.swiggy.android.widget.compose.kit.o
    public final void c(in.swiggy.android.widget.compose.kit.b bVar) {
        NudgeData nudge;
        OffersInfo addOnOffer;
        CTA cta;
        OffersInfo dineCashInfo;
        DynamicTooltipV2Entity dinecashToolTip;
        AnalyticsData analyticsData;
        String str;
        String screenName;
        String link;
        bVar.getClass();
        boolean z = bVar instanceof in.swiggy.android.widget.deal.and.offer.compose.kit.e;
        Map map = this.p;
        if (z) {
            DineoutOffer dineoutOffer = (DineoutOffer) map.get(((in.swiggy.android.widget.deal.and.offer.compose.kit.e) bVar).f70096a);
            if (dineoutOffer == null) {
                return;
            }
            i(dineoutOffer.getAnalytics());
            return;
        }
        if (bVar instanceof d) {
            DineoutOffer dineoutOffer2 = (DineoutOffer) map.get(((d) bVar).f70095a);
            if (dineoutOffer2 == null) {
                return;
            }
            o(dineoutOffer2.getAnalytics());
            return;
        }
        if (bVar instanceof k) {
            OffersTab offersTab = (OffersTab) this.o.get(((k) bVar).f70102a);
            if (offersTab == null) {
                return;
            }
            i(offersTab.getTabInfo().getAnalytics());
            return;
        }
        boolean z2 = bVar instanceof in.swiggy.android.widget.deal.and.offer.compose.kit.j;
        b2 b2Var = this.f70057c;
        Map map2 = this.n;
        toolTipTargetData = null;
        toolTipTargetData = null;
        ToolTipTargetData toolTipTargetData = null;
        if (z2) {
            DineoutOffer dineoutOffer3 = (DineoutOffer) map2.get(((in.swiggy.android.widget.deal.and.offer.compose.kit.j) bVar).b);
            if (dineoutOffer3 == null) {
                return;
            }
            CTA cta2 = dineoutOffer3.getCta();
            if (cta2 != null && (link = cta2.getLink()) != null) {
                String str2 = !StringsKt.T(link) ? link : null;
                if (str2 != null) {
                    CTA cta3 = dineoutOffer3.getCta();
                    String type = cta3 != null ? cta3.getType() : null;
                    b2Var.f69854a.a(new h1(type == null ? "" : type, str2, null, null, null, null, null, null, 252));
                }
            }
            i(dineoutOffer3.getAnalytics());
            return;
        }
        if (bVar instanceof in.swiggy.android.widget.deal.and.offer.compose.kit.i) {
            DineoutOffer dineoutOffer4 = (DineoutOffer) map2.get(((in.swiggy.android.widget.deal.and.offer.compose.kit.i) bVar).b);
            if (dineoutOffer4 == null) {
                return;
            }
            o(dineoutOffer4.getAnalytics());
            return;
        }
        boolean z3 = bVar instanceof f;
        Map map3 = this.q;
        if (z3) {
            DineoutOffer dineoutOffer5 = (DineoutOffer) map3.get(((f) bVar).f70097a);
            if (dineoutOffer5 == null) {
                return;
            }
            o(dineoutOffer5.getAnalytics());
            return;
        }
        if (!(bVar instanceof g)) {
            if (bVar instanceof h) {
                DayWiseOfferInfo dayWiseOfferInfo = this.f70065k;
                if (dayWiseOfferInfo == null || (dineCashInfo = dayWiseOfferInfo.getDineCashInfo()) == null || (nudge = dineCashInfo.getNudge()) == null) {
                    nudge = (dayWiseOfferInfo == null || (addOnOffer = dayWiseOfferInfo.getAddOnOffer()) == null) ? null : addOnOffer.getNudge();
                }
                String str3 = ((h) bVar).f70099a;
                if (str3 != null) {
                    String str4 = !StringsKt.T(str3) ? str3 : null;
                    if (str4 != null) {
                        String type2 = (nudge == null || (cta = nudge.getCta()) == null) ? null : cta.getType();
                        b2Var.f69854a.a(new h1(type2 == null ? "" : type2, str4, null, null, null, null, null, null, 252));
                    }
                }
                i(nudge != null ? nudge.getAnalyticsData() : null);
                return;
            }
            return;
        }
        DineoutOffer dineoutOffer6 = (DineoutOffer) map3.get(((g) bVar).f70098a);
        if (dineoutOffer6 != null && (dinecashToolTip = dineoutOffer6.getDinecashToolTip()) != null && (dinecashToolTip.getTitle() != null || dinecashToolTip.getDescription() != null)) {
            in.swiggy.android.commonsui.utils.dls.a aVarA = j.a(this.f70061g, BusinessLine.Dineout, null, null, false, false, 1022);
            ToolTipType toolTipType = ToolTipType.DINECASH_RDP;
            in.swiggy.android.tejas.commons.feature.dineout.dynamictooltip.a frequencyCapping = dinecashToolTip.getFrequencyCapping();
            String strB = frequencyCapping != null ? frequencyCapping.b() : null;
            String str5 = strB == null ? "" : strB;
            in.swiggy.dls.common_component_kit.model.CornerRadius cornerRadius = new in.swiggy.dls.common_component_kit.model.CornerRadius(Float.valueOf(12.0f), Float.valueOf(12.0f), Float.valueOf(12.0f), Float.valueOf(12.0f));
            DoTextInfoV2 doTextInfoV2C = g0.c(dinecashToolTip.getTitle());
            DoTextInfoV2 doTextInfoV2C2 = g0.c(dinecashToolTip.getDescription());
            String thumbnailImage = dinecashToolTip.getThumbnailImage();
            DineCashTooltipConfig dineCashTooltipConfig = new DineCashTooltipConfig(260.0f, 110.0f, true, cornerRadius, doTextInfoV2C, doTextInfoV2C2, thumbnailImage != null ? aVarA.b(-1, -1, thumbnailImage) : null);
            AnalyticsData analytics = dinecashToolTip.getAnalytics();
            if (analytics == null) {
                AnalyticsData analyticsData2 = this.f70059e;
                if (analyticsData2 == null || (screenName = analyticsData2.getScreenName()) == null) {
                    str = this.f70060f;
                } else {
                    str = StringsKt.T(screenName) ? null : screenName;
                    if (str == null) {
                        str = this.f70060f;
                    }
                }
                analyticsData = new AnalyticsData(str, null, null, null, null, null, null, null, 254, null);
            } else {
                analyticsData = analytics;
            }
            toolTipTargetData = new ToolTipTargetData(toolTipType, str5, "", dineCashTooltipConfig, null, null, analyticsData, null, false, 432);
        }
        if (toolTipTargetData != null) {
            this.f70062h.D(toolTipTargetData);
        }
    }

    public final in.swiggy.android.analytics.gtm.c g(String str, AnalyticsData analyticsData) {
        String screenName = analyticsData != null ? analyticsData.getScreenName() : null;
        if (screenName == null || StringsKt.T(screenName) || str == null || StringsKt.T(str)) {
            return null;
        }
        String value = analyticsData.getValue();
        Integer position = analyticsData.getPosition();
        return this.f70058d.s(screenName, str, value, position != null ? position.intValue() : -1, analyticsData.getContext(), analyticsData.getExtraData());
    }

    /* JADX WARN: Code duplicated, block: B:105:0x018e  */
    /* JADX WARN: Code duplicated, block: B:112:0x01a1  */
    /* JADX WARN: Code duplicated, block: B:116:0x01ae  */
    /* JADX WARN: Code duplicated, block: B:118:0x01b2  */
    /* JADX WARN: Code duplicated, block: B:121:0x01bd  */
    /* JADX WARN: Code duplicated, block: B:123:0x01c1  */
    /* JADX WARN: Code duplicated, block: B:127:0x01ce  */
    /* JADX WARN: Code duplicated, block: B:130:0x01d8  */
    /* JADX WARN: Code duplicated, block: B:134:0x01e7  */
    /* JADX WARN: Code duplicated, block: B:139:0x01fb  */
    /* JADX WARN: Code duplicated, block: B:200:0x01db A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:72:0x0120  */
    /* JADX WARN: Code duplicated, block: B:74:0x0125  */
    /* JADX WARN: Code duplicated, block: B:76:0x012a  */
    /* JADX WARN: Code duplicated, block: B:78:0x012f  */
    /* JADX WARN: Code duplicated, block: B:81:0x0138  */
    /* JADX WARN: Code duplicated, block: B:82:0x013d  */
    /* JADX WARN: Code duplicated, block: B:84:0x0141  */
    /* JADX WARN: Code duplicated, block: B:85:0x0144  */
    /* JADX WARN: Code duplicated, block: B:88:0x014c  */
    /* JADX WARN: Code duplicated, block: B:89:0x0153  */
    /* JADX WARN: Code duplicated, block: B:92:0x015b  */
    /* JADX WARN: Code duplicated, block: B:93:0x0162  */
    /* JADX WARN: Code duplicated, block: B:95:0x0166  */
    /* JADX WARN: Code duplicated, block: B:98:0x0179  */
    /* JADX WARN: Multi-variable type inference failed */
    public final v h(boolean z) {
        TabsOfferInfo tabsOfferInfo;
        TextStyleV2 textStyleV2S;
        TextStyleV2 textStyleV2S2;
        TextColor textColorC;
        TextStyleV2 textStyleV2S3;
        String str;
        String strM;
        TextColor textColor;
        TextStyleV2 textStyleV2;
        LogoCtx offerLogo;
        String logo;
        String str2;
        CTA cta;
        String link;
        CTA cta2;
        String type;
        TabsOfferInfo tabsOfferInfo2;
        List list;
        String logo2;
        LogoCtx offerTheme;
        ArrayList arrayList;
        Iterator it;
        LogoCtx logoCtx;
        String logo3;
        String str3;
        TextColor textColorC2;
        TextStyleV2 textStyleV2S4;
        Object qVar;
        LabelFont textFont;
        String textColor2;
        String text;
        LabelFont font;
        DayWiseOfferInfo dayWiseOfferInfo = this.f70065k;
        if (dayWiseOfferInfo == null || (tabsOfferInfo = dayWiseOfferInfo.getTabsOfferInfo()) == null) {
            return null;
        }
        float f2 = z ? 1.0f : 0.15f;
        List<OffersTab> offersTab = tabsOfferInfo.getOffersTab();
        int i2 = 10;
        ArrayList arrayList2 = new ArrayList(b0.q(offersTab, 10));
        for (OffersTab offersTab2 : offersTab) {
            String id = offersTab2.getTabInfo().getId();
            String title = offersTab2.getTabInfo().getTitle();
            List<DineoutOffer> offers = offersTab2.getTabOffers().getOffers();
            ArrayList arrayList3 = new ArrayList(b0.q(offers, i2));
            for (DineoutOffer dineoutOffer : offers) {
                String id2 = dineoutOffer.getId();
                TextInfoV2 titleV2 = dineoutOffer.getTitleV2();
                String title2 = titleV2 != null ? titleV2.getTitle() : null;
                String str4 = title2 == null ? "" : title2;
                if (z) {
                    TextInfoV2 titleV3 = dineoutOffer.getTitleV2();
                    textColorC = e.c(titleV3 != null ? titleV3.getColor() : null, "text_color_highest_emphasis");
                } else {
                    TextInfoV2 titleV4 = dineoutOffer.getTitleV2();
                    textColorC = e.c(titleV4 != null ? titleV4.getColor() : null, "text_color_high_emphasis");
                }
                TextColor textColor3 = textColorC;
                if (z) {
                    TextInfoV2 titleV5 = dineoutOffer.getTitleV2();
                    if (titleV5 == null || (font = titleV5.getFont()) == null || (textStyleV2S3 = s(font)) == null) {
                        textStyleV2S3 = TextStyleV2.HEADER1_NEUTRAL_BOLD;
                    }
                } else {
                    textStyleV2S3 = TextStyleV2.SUBHEADING1_NEUTRAL_BOLD;
                }
                TextStyleV2 textStyleV3 = textStyleV2S3;
                String subtitle = dineoutOffer.getSubtitle();
                String str5 = subtitle == null ? "" : subtitle;
                String adjoiningSubtext = dineoutOffer.getAdjoiningSubtext();
                String description = dineoutOffer.getDescription();
                String string = adjoiningSubtext != null ? StringsKt.u0(adjoiningSubtext).toString() : null;
                if (string == null) {
                    string = "";
                }
                String string2 = description != null ? StringsKt.u0(description).toString() : null;
                if (string2 == null) {
                    string2 = "";
                }
                if (string.length() == 0) {
                    strM = string2;
                } else {
                    if (string2.length() == 0) {
                        strM = string;
                    } else {
                        str = null;
                        strM = w.m(string, " ", string2);
                    }
                    if (z) {
                        textColor = TextColor.TEXT_COLOR_LOW_EMPHASIS;
                    } else {
                        textColor = TextColor.TEXT_COLOR_MED_EMPHASIS;
                    }
                    TextColor textColor4 = textColor;
                    if (z) {
                        textStyleV2 = TextStyleV2.CAPTION_NEUTRAL_MEDIUM;
                    } else {
                        textStyleV2 = TextStyleV2.BODY2_NEUTRAL_MEDIUM;
                    }
                    TextStyleV2 textStyleV4 = textStyleV2;
                    offerLogo = dineoutOffer.getOfferLogo();
                    if (offerLogo != null) {
                        logo = offerLogo.getLogo();
                    } else {
                        logo = str;
                    }
                    if (logo == null) {
                        str2 = "";
                    } else {
                        str2 = logo;
                    }
                    cta = dineoutOffer.getCta();
                    if (cta != null) {
                        link = cta.getLink();
                    } else {
                        link = str;
                    }
                    cta2 = dineoutOffer.getCta();
                    if (cta2 != null) {
                        type = cta2.getType();
                    } else {
                        type = str;
                    }
                    if (z) {
                        ArrayList<LogoCtx> offerCalloutList = dineoutOffer.getOfferCalloutList();
                        arrayList = new ArrayList();
                        it = offerCalloutList.iterator();
                        while (it.hasNext()) {
                            logoCtx = (LogoCtx) it.next();
                            if (logoCtx != null || (logo3 = logoCtx.getLogo()) == null || StringsKt.T(logo3)) {
                                logo3 = str;
                            }
                            if (logoCtx != null || (text = logoCtx.getText()) == null || StringsKt.T(text)) {
                                str3 = str;
                            } else {
                                str3 = text;
                            }
                            if (logo3 == null || str3 != null) {
                                if (logoCtx != null || (textColor2 = logoCtx.getTextColor()) == null) {
                                    textColorC2 = str;
                                } else {
                                    textColorC2 = e.c(textColor2, "text_color_highest_emphasis");
                                }
                                if (logoCtx != null || (textFont = logoCtx.getTextFont()) == null) {
                                    textStyleV2S4 = str;
                                } else {
                                    textStyleV2S4 = s(textFont);
                                }
                                qVar = new q(textColorC2, textStyleV2S4, logo3, str3);
                            } else {
                                qVar = str;
                            }
                            if (qVar != null) {
                                arrayList.add(qVar);
                            }
                            it = it;
                            tabsOfferInfo = tabsOfferInfo;
                        }
                        tabsOfferInfo2 = tabsOfferInfo;
                        list = arrayList;
                    } else {
                        tabsOfferInfo2 = tabsOfferInfo;
                        list = EmptyList.f87280a;
                    }
                    List list2 = list;
                    if (z || (offerTheme = dineoutOffer.getOfferTheme()) == null) {
                        logo2 = str;
                    } else {
                        logo2 = offerTheme.getLogo();
                    }
                    arrayList3.add(new u(id2, str4, textColor3, textStyleV3, str5, strM, textColor4, textStyleV4, str2, link, type, list2, logo2));
                    tabsOfferInfo = tabsOfferInfo2;
                }
                str = null;
                if (z) {
                    textColor = TextColor.TEXT_COLOR_LOW_EMPHASIS;
                } else {
                    textColor = TextColor.TEXT_COLOR_MED_EMPHASIS;
                }
                TextColor textColor5 = textColor;
                if (z) {
                    textStyleV2 = TextStyleV2.CAPTION_NEUTRAL_MEDIUM;
                } else {
                    textStyleV2 = TextStyleV2.BODY2_NEUTRAL_MEDIUM;
                }
                TextStyleV2 textStyleV5 = textStyleV2;
                offerLogo = dineoutOffer.getOfferLogo();
                if (offerLogo != null) {
                    logo = offerLogo.getLogo();
                } else {
                    logo = str;
                }
                if (logo == null) {
                    str2 = "";
                } else {
                    str2 = logo;
                }
                cta = dineoutOffer.getCta();
                if (cta != null) {
                    link = cta.getLink();
                } else {
                    link = str;
                }
                cta2 = dineoutOffer.getCta();
                if (cta2 != null) {
                    type = cta2.getType();
                } else {
                    type = str;
                }
                if (z) {
                    ArrayList<LogoCtx> offerCalloutList2 = dineoutOffer.getOfferCalloutList();
                    arrayList = new ArrayList();
                    it = offerCalloutList2.iterator();
                    while (it.hasNext()) {
                        logoCtx = (LogoCtx) it.next();
                        if (logoCtx != null) {
                            logo3 = str;
                        } else {
                            logo3 = str;
                        }
                        if (logoCtx != null) {
                            str3 = str;
                        } else {
                            str3 = str;
                        }
                        if (logo3 == null) {
                            if (logoCtx != null) {
                                textColorC2 = str;
                            } else {
                                textColorC2 = str;
                            }
                            if (logoCtx != null) {
                                textStyleV2S4 = str;
                            } else {
                                textStyleV2S4 = str;
                            }
                            qVar = new q(textColorC2, textStyleV2S4, logo3, str3);
                        } else {
                            if (logoCtx != null) {
                                textColorC2 = str;
                            } else {
                                textColorC2 = str;
                            }
                            if (logoCtx != null) {
                                textStyleV2S4 = str;
                            } else {
                                textStyleV2S4 = str;
                            }
                            qVar = new q(textColorC2, textStyleV2S4, logo3, str3);
                        }
                        if (qVar != null) {
                            arrayList.add(qVar);
                        }
                        it = it;
                        tabsOfferInfo = tabsOfferInfo;
                    }
                    tabsOfferInfo2 = tabsOfferInfo;
                    list = arrayList;
                } else {
                    tabsOfferInfo2 = tabsOfferInfo;
                    list = EmptyList.f87280a;
                }
                List list3 = list;
                if (z) {
                    logo2 = str;
                } else {
                    logo2 = str;
                }
                arrayList3.add(new u(id2, str4, textColor3, textStyleV3, str5, strM, textColor5, textStyleV5, str2, link, type, list3, logo2));
                tabsOfferInfo = tabsOfferInfo2;
            }
            TabsOfferInfo tabsOfferInfo3 = tabsOfferInfo;
            int size = offersTab2.getTabOffers().getOffers().size();
            GridScrollDotIndicator dotIndicator = offersTab2.getTabOffers().getDotIndicator();
            arrayList2.add(new t(id, title, arrayList3, (dotIndicator == null || size < 2) ? null : new in.swiggy.android.widget.deal.and.offer.compose.kit.o(size, dotIndicator.getActiveColor(), dotIndicator.getInactiveColor(), dotIndicator.getActiveHeight(), dotIndicator.getInactiveMediumHeight(), dotIndicator.getDotSpacing(), f2)));
            tabsOfferInfo = tabsOfferInfo3;
            i2 = 10;
        }
        TabsOfferInfo tabsOfferInfo4 = tabsOfferInfo;
        ArrayList arrayList4 = new ArrayList();
        for (Object obj : arrayList2) {
            if (!((t) obj).f70156c.isEmpty()) {
                arrayList4.add(obj);
            }
        }
        if (arrayList4.isEmpty()) {
            return null;
        }
        List<OffersTab> offersTab3 = tabsOfferInfo4.getOffersTab();
        ArrayList arrayList5 = new ArrayList();
        for (Object obj2 : offersTab3) {
            if (!((OffersTab) obj2).getTabOffers().getOffers().isEmpty()) {
                arrayList5.add(obj2);
            }
        }
        Iterator it2 = arrayList5.iterator();
        int i3 = 0;
        while (true) {
            if (!it2.hasNext()) {
                i3 = -1;
                break;
            }
            if (((OffersTab) it2.next()).getTabInfo().isSelected()) {
                break;
            }
            i3++;
        }
        int i4 = i3 >= 0 ? i3 : 0;
        Tab data = tabsOfferInfo4.getTabEntity().getData();
        TextColor textColorC3 = e.c(data.getSelectedBgColor(), "text_color_highest_emphasis_inverse");
        TextColor textColorC4 = e.c(data.getUnselectedBgColor(), "color_background_secondary");
        TextColor textColorC5 = e.c(data.getSelectedTextColor(), "text_color_highest_emphasis");
        TextColor textColorC6 = e.c(data.getUnselectedTextColor(), "text_color_highest_emphasis");
        LabelFont titleSelectedFont = data.getTitleSelectedFont();
        if (titleSelectedFont == null || (textStyleV2S = s(titleSelectedFont)) == null) {
            textStyleV2S = TextStyleV2.BODY2_NEUTRAL_BOLD;
        }
        TextStyleV2 textStyleV6 = textStyleV2S;
        LabelFont titleUnselectedFont = data.getTitleUnselectedFont();
        if (titleUnselectedFont == null || (textStyleV2S2 = s(titleUnselectedFont)) == null) {
            textStyleV2S2 = TextStyleV2.BODY2_NEUTRAL_MEDIUM;
        }
        return new v(arrayList2, new s(textColorC3, textColorC4, textColorC5, textColorC6, textStyleV6, textStyleV2S2), i4, tabsOfferInfo4.getCornerRadius().getTopLeft());
    }

    public final void i(AnalyticsData analyticsData) {
        in.swiggy.android.analytics.gtm.c cVarG = g(analyticsData != null ? analyticsData.getClickObjectName() : null, analyticsData);
        if (cVarG != null) {
            this.f70058d.d(cVarG);
        }
    }

    @Override // in.swiggy.android.widget.compose.kit.o
    public final void n() {
        String impressionObjectName;
        SegmentInfo segment;
        AnalyticsData analytics;
        if (this.f70064j) {
            return;
        }
        this.f70064j = true;
        AnalyticsData analyticsData = this.f70059e;
        if (analyticsData == null || (impressionObjectName = analyticsData.getImpressionObjectName()) == null) {
            impressionObjectName = "offer-panel-impression";
        }
        in.swiggy.android.analytics.gtm.c cVarG = g(impressionObjectName, analyticsData);
        if (cVarG != null) {
            this.f70058d.a(cVarG);
        }
        DayWiseOfferInfo dayWiseOfferInfo = this.f70065k;
        if (dayWiseOfferInfo == null || (segment = dayWiseOfferInfo.getSegment()) == null || (analytics = segment.getAnalytics()) == null) {
            return;
        }
        o(analytics);
    }

    public final void o(AnalyticsData analyticsData) {
        in.swiggy.android.analytics.gtm.c cVarG = g(analyticsData != null ? analyticsData.getImpressionObjectName() : null, analyticsData);
        if (cVarG != null) {
            this.f70058d.a(cVarG);
        }
    }
}
