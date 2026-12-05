package in.swiggy.android.dodineoutwidgets.viewmodels.offers;

import android.content.SharedPreferences;
import android.net.Uri;
import android.view.View;
import androidx.compose.foundation.lazy.b0;
import androidx.concurrent.futures.q;
import androidx.databinding.ObservableBoolean;
import androidx.databinding.ObservableInt;
import com.google.android.gms.ads.y;
import com.newrelic.agent.android.instrumentation.JSONObjectInstrumentation;
import in.juspay.hyper.constants.LogSubCategory;
import in.swiggy.android.apputils.d0;
import in.swiggy.android.commons.utils.imageutil.BusinessLine;
import in.swiggy.android.commonsui.utils.dls.i;
import in.swiggy.android.commonsui.utils.dls.j;
import in.swiggy.android.commonsui.view.fonts.DlsFontV2;
import in.swiggy.android.dls.cardcontainer.CardThemeColor;
import in.swiggy.android.dls.imageloading.g;
import in.swiggy.android.dls.imageloading.h;
import in.swiggy.android.dls.textview.TextColor;
import in.swiggy.android.dls.textview.TextStyle;
import in.swiggy.android.dls.textview.TextStyleV2;
import in.swiggy.android.dls.theme.ThemeType;
import in.swiggy.android.listingkit.interfaces.s;
import in.swiggy.android.mndutils.interfaces.p;
import in.swiggy.android.mxn.grid.helpers.k;
import in.swiggy.android.tejas.commons.feature.dineout.offers.model.DayWiseOfferInfo;
import in.swiggy.android.tejas.commons.feature.dineout.offers.model.DealAndOfferInfoEntity;
import in.swiggy.android.tejas.commons.feature.dineout.offers.model.DineoutOffer;
import in.swiggy.android.tejas.commons.feature.dineout.offers.model.OfferType;
import in.swiggy.android.tejas.commons.feature.dineout.offers.model.OffersInfo;
import in.swiggy.android.tejas.commons.feature.dineout.offers.model.OffersTab;
import in.swiggy.android.tejas.commons.feature.dineout.offers.model.TabsOfferInfo;
import in.swiggy.android.tejas.commons.feature.dineout.widgets.model.LogoCtx;
import in.swiggy.android.tejas.commons.feature.home.grid.model.footer.FooterEntity;
import in.swiggy.android.tejas.commons.feature.referral.model.MastheadContactSynWidget;
import in.swiggy.android.tejas.commons.gradient.GradientStyle;
import in.swiggy.android.tejas.commons.listing.analytics.model.AnalyticsData;
import in.swiggy.android.tejas.commons.listing.cta.model.CTA;
import in.swiggy.android.tejas.commons.listing.cta.model.ToolTipInfoEntity;
import in.swiggy.android.tejas.commons.listing.grid.model.CornerRadius;
import in.swiggy.android.tejas.commons.listing.grid.model.HeaderStyling;
import in.swiggy.android.tejas.commons.listing.grid.model.Padding;
import in.swiggy.android.tejas.commons.listing.grid.model.WidgetBorder;
import in.swiggy.android.tejas.commons.listing.navigation.model.TabEntity;
import in.swiggy.android.tejas.commons.model.LabelFont;
import in.swiggy.dls.common_component_kit.model.l;
import in.swiggy.dls.common_component_kit.model.u;
import in.swiggy.dls.componentkit.deals.datamodels.CtaType;
import in.swiggy.dls.do_component_kit.offerwidget.model.f;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.EmptyList;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.coroutines.n;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes6.dex */
public final class d implements in.swiggy.android.mvvm.base.a, k, s {
    public String A;
    public in.swiggy.dls.do_component_kit.offerwidget.model.e B;
    public boolean C;
    public final ObservableInt D;
    public int E;
    public final Lazy F;
    public final Lazy G;
    public final Lazy H;
    public final Lazy I;
    public final Lazy J;
    public final Lazy K;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final DealAndOfferInfoEntity f46816a;
    public final String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final BusinessLine f46817c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final boolean f46818d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public j f46819e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public i f46820f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public a f46821g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public in.swiggy.android.discovery.services.d f46822h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public in.swiggy.android.listingkit.interfaces.k f46823i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public SharedPreferences f46824j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public in.swiggy.android.repositories.interfaces.a f46825k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public in.swiggy.android.analytics.interfaces.a f46826l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public in.swiggy.android.commons.utils.contextservice.c f46827m;
    public in.swiggy.android.mvvm.services.k n;
    public d0 o;
    public p p;
    public Function0 q;
    public String r;
    public Function1 s;
    public String t;
    public String u;
    public final ObservableBoolean v;
    public final ObservableBoolean w;
    public final ObservableBoolean x;
    public boolean y;
    public boolean z;

    public d(DealAndOfferInfoEntity dealAndOfferInfoEntity, String str, BusinessLine businessLine, boolean z) {
        dealAndOfferInfoEntity.getClass();
        str.getClass();
        businessLine.getClass();
        this.f46816a = dealAndOfferInfoEntity;
        this.b = str;
        this.f46817c = businessLine;
        this.f46818d = z;
        this.v = new ObservableBoolean(false);
        this.w = new ObservableBoolean(false);
        this.x = new ObservableBoolean(false);
        this.y = true;
        this.A = "";
        this.D = new ObservableInt();
        this.F = LazyKt.lazy(new b(this, 3));
        this.G = LazyKt.lazy(new b(this, 4));
        this.H = LazyKt.lazy(new b(this, 5));
        this.I = LazyKt.lazy(new b(this, 6));
        this.J = LazyKt.lazy(new b(this, 7));
        this.K = LazyKt.lazy(new b(this, 8));
    }

    @Override // in.swiggy.android.mxn.grid.helpers.k
    public final void I1(View view) {
        Lazy lazy = this.K;
        in.swiggy.android.mndutils.tooltip.b bVar = (in.swiggy.android.mndutils.tooltip.b) lazy.getF87262a();
        q qVar = bVar.p;
        if (qVar != null) {
            n.h(qVar, null);
        }
        bVar.p = null;
        if (((in.swiggy.android.mndutils.tooltip.b) lazy.getF87262a()).q) {
            Function0 function0 = this.q;
            if (function0 != null) {
                function0.invoke();
                return;
            }
            p pVar = this.p;
            if (pVar != null) {
                pVar.w();
            } else {
                Intrinsics.l("clickActionNavigationService");
                throw null;
            }
        }
    }

    @Override // in.swiggy.android.mxn.grid.helpers.k
    public final void W(View view) {
        this.z = false;
        ((in.swiggy.android.mndutils.tooltip.b) this.K.getF87262a()).a(this.E, new b(this, 0));
    }

    /* JADX WARN: Code duplicated, block: B:125:0x041f  */
    /* JADX WARN: Code duplicated, block: B:134:0x043d  */
    /* JADX WARN: Code duplicated, block: B:143:0x045b  */
    public final in.swiggy.dls.do_component_kit.offerwidget.model.e a() throws Throwable {
        in.swiggy.dls.do_component_kit.offerwidget.model.b bVar;
        int i2;
        List colors;
        String str;
        f fVar;
        List list;
        Object next;
        String str2;
        b0 b0Var;
        DealAndOfferInfoEntity dealAndOfferInfoEntity;
        int i3;
        g gVar;
        boolean z;
        h hVar;
        h hVar2;
        h hVar3;
        List list2;
        in.swiggy.dls.do_component_kit.offerwidget.model.k kVar;
        u uVar;
        h hVar4;
        g gVar2;
        boolean z2;
        in.swiggy.dls.do_component_kit.offerwidget.model.j jVarE;
        CornerRadius cornerRadius;
        CornerRadius cornerRadius2;
        CornerRadius cornerRadius3;
        CornerRadius cornerRadius4;
        ToolTipInfoEntity tooltip;
        in.swiggy.android.dls.imageloading.e eVar;
        u uVar2;
        TextStyleV2 textStyleV2L0;
        DlsFontV2 dlsFontV2B0;
        TabEntity tabEntity;
        TextStyleV2 textStyleV2L1;
        TextStyleV2 textStyleV2L2;
        in.swiggy.android.dls.imageloading.e eVar2;
        in.swiggy.android.dls.imageloading.e eVar3;
        in.swiggy.android.dls.imageloading.e eVar4;
        DlsFontV2 dlsFontV2B1;
        DlsFontV2 dlsFontV2B2;
        List<OffersTab> offersTab;
        String logo;
        in.swiggy.dls.componentkit.deals.datamodels.a aVar;
        DlsFontV2 dlsFontV2B3;
        d dVar = this;
        in.swiggy.dls.do_component_kit.offerwidget.model.e eVar5 = dVar.B;
        if (eVar5 != null) {
            return eVar5;
        }
        DealAndOfferInfoEntity dealAndOfferInfoEntity2 = dVar.f46816a;
        OfferType offerType = dealAndOfferInfoEntity2.getData().getOfferType();
        int i4 = offerType == null ? -1 : c.f46815a[offerType.ordinal()];
        OfferType offerType2 = i4 != 1 ? i4 != 2 ? OfferType.TYPE_DEFAULT : OfferType.DEAL_AND_OFFER_INFO_TYPE_PILL_TAB_V2 : OfferType.TYPE_PILL;
        dVar.v.f(offerType2 == OfferType.TYPE_DEFAULT);
        boolean z3 = offerType2 == OfferType.TYPE_PILL;
        ObservableBoolean observableBoolean = dVar.w;
        observableBoolean.f(z3);
        dVar.x.f(offerType2 == OfferType.DEAL_AND_OFFER_INFO_TYPE_PILL_TAB_V2);
        FooterEntity footer = dealAndOfferInfoEntity2.getData().getFooter();
        final DealAndOfferViewModel$asDataModel$1$footer$1 dealAndOfferViewModel$asDataModel$1$footer$1 = new DealAndOfferViewModel$asDataModel$1$footer$1(1, dVar, d.class, "onFooterCtaClick", "onFooterCtaClick(Lin/swiggy/android/tejas/commons/listing/cta/model/CTA;)V", 0);
        String str3 = "";
        Throwable th = null;
        if (footer != null) {
            String text = footer.getText();
            final CTA cta = footer.getCta();
            if (cta != null) {
                String text2 = cta.getText();
                if (text2 == null) {
                    text2 = "";
                }
                String link = cta.getLink();
                if (link == null) {
                    link = "";
                }
                aVar = new in.swiggy.dls.componentkit.deals.datamodels.a(text2, link, CtaType.Primary, new Function0() { // from class: in.swiggy.android.dodineoutwidgets.viewmodels.offers.e
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        ((DealAndOfferViewModel$asDataModel$1$footer$1) dealAndOfferViewModel$asDataModel$1$footer$1).invoke(cta);
                        return Unit.f87273a;
                    }
                });
            } else {
                aVar = null;
            }
            Padding padding = footer.getPadding();
            l lVar = padding != null ? new l(padding.getLeft(), padding.getTop(), padding.getRight(), padding.getBottom()) : null;
            String footerTextColor = footer.getFooterTextColor();
            String backgroundColor = footer.getBackgroundColor();
            LabelFont footerTypography = footer.getFooterTypography();
            bVar = new in.swiggy.dls.do_component_kit.offerwidget.model.b(text, aVar, lVar, footerTextColor, backgroundColor, (footerTypography == null || (dlsFontV2B3 = in.swiggy.android.instamart_widgets.di.b.b0(footerTypography, null)) == null) ? null : androidx.camera.core.impl.utils.executor.i.l0(dlsFontV2B3));
        } else {
            bVar = null;
        }
        ThemeType themeTypeE = dVar.i().e(dVar.f46817c, null, dVar.b);
        int i5 = themeTypeE == null ? -1 : in.swiggy.android.dlsutils.g.b[themeTypeE.ordinal()];
        if (i5 == 1) {
            i2 = in.swiggy.android.dls.q.Theme_Swiggy_Storefront_Dark;
        } else if (i5 != 2) {
            i2 = i5 != 3 ? in.swiggy.android.dls.q.Theme_Swiggy_Storefront_Light : in.swiggy.android.dls.q.Theme_Swiggy_Dineout_Dark;
        } else {
            i2 = in.swiggy.android.dls.q.Theme_Swiggy_Dineout_Light;
        }
        int i6 = i2;
        List<DayWiseOfferInfo> dayWiseOfferInfo = dealAndOfferInfoEntity2.getData().getDayWiseOfferInfo();
        int i7 = 10;
        ArrayList arrayList = new ArrayList(kotlin.collections.b0.q(dayWiseOfferInfo, 10));
        for (DayWiseOfferInfo dayWiseOfferInfo2 : dayWiseOfferInfo) {
            h hVar5 = (h) dVar.F.getF87262a();
            g gVar3 = (g) dVar.J.getF87262a();
            SharedPreferences sharedPreferences = dVar.f46824j;
            if (sharedPreferences == null) {
                Throwable th2 = th;
                Intrinsics.l("sharedPreferences");
                throw th2;
            }
            boolean z4 = observableBoolean.b;
            g gVar4 = gVar3;
            DealAndOfferViewModel$asDataModel$1$segmentDataList$1$1 dealAndOfferViewModel$asDataModel$1$segmentDataList$1$1 = new DealAndOfferViewModel$asDataModel$1$segmentDataList$1$1(1, dVar, d.class, "onSegmentImpression", "onSegmentImpression(Ljava/lang/String;)V", 0);
            DealAndOfferViewModel$asDataModel$1$segmentDataList$1$2 dealAndOfferViewModel$asDataModel$1$segmentDataList$1$2 = new DealAndOfferViewModel$asDataModel$1$segmentDataList$1$2(2, this, d.class, "onTabClick", "onTabClick(Ljava/lang/String;Ljava/lang/String;)V", 0);
            DealAndOfferViewModel$asDataModel$1$segmentDataList$1$3 dealAndOfferViewModel$asDataModel$1$segmentDataList$1$3 = new DealAndOfferViewModel$asDataModel$1$segmentDataList$1$3(3, this, d.class, "onItemImpression", "onItemImpression(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", 0);
            DealAndOfferViewModel$asDataModel$1$segmentDataList$1$4 dealAndOfferViewModel$asDataModel$1$segmentDataList$1$4 = new DealAndOfferViewModel$asDataModel$1$segmentDataList$1$4(3, this, d.class, "onItemClick", "onItemClick(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", 0);
            DealAndOfferViewModel$asDataModel$1$segmentDataList$1$5 dealAndOfferViewModel$asDataModel$1$segmentDataList$1$5 = new DealAndOfferViewModel$asDataModel$1$segmentDataList$1$5(2, this, d.class, "onAddonItemImpression", "onAddonItemImpression(Ljava/lang/String;Ljava/lang/String;)V", 0);
            DealAndOfferViewModel$asDataModel$1$segmentDataList$1$6 dealAndOfferViewModel$asDataModel$1$segmentDataList$1$6 = new DealAndOfferViewModel$asDataModel$1$segmentDataList$1$6(2, this, d.class, "onAddonItemClick", "onAddonItemClick(Ljava/lang/String;Ljava/lang/String;)V", 0);
            DealAndOfferViewModel$asDataModel$1$segmentDataList$1$7 dealAndOfferViewModel$asDataModel$1$segmentDataList$1$7 = new DealAndOfferViewModel$asDataModel$1$segmentDataList$1$7(2, this, d.class, "onDineCashItemImpression", "onDineCashItemImpression(Ljava/lang/String;Ljava/lang/String;)V", 0);
            in.swiggy.android.commons.utils.contextservice.c cVar = this.f46827m;
            if (cVar == null) {
                Intrinsics.l("contextService");
                throw null;
            }
            DealAndOfferViewModel$asDataModel$1$segmentDataList$1$8 dealAndOfferViewModel$asDataModel$1$segmentDataList$1$8 = new DealAndOfferViewModel$asDataModel$1$segmentDataList$1$8(1, this, d.class, "onNudgeClick", "onNudgeClick(Ljava/lang/String;)V", 0);
            b0 b0Var2 = new b0(this, i6, i7);
            h hVar6 = (h) this.G.getF87262a();
            h hVar7 = (h) this.H.getF87262a();
            h hVar8 = (h) this.I.getF87262a();
            dayWiseOfferInfo2.getClass();
            hVar5.getClass();
            gVar4.getClass();
            hVar6.getClass();
            hVar7.getClass();
            hVar8.getClass();
            String id = dayWiseOfferInfo2.getSegment().getId();
            String title = dayWiseOfferInfo2.getSegment().getTitle();
            boolean zIsSelected = dayWiseOfferInfo2.getSegment().isSelected();
            TabsOfferInfo tabsOfferInfo = dayWiseOfferInfo2.getTabsOfferInfo();
            if (tabsOfferInfo == null || (offersTab = tabsOfferInfo.getOffersTab()) == null) {
                b0Var = b0Var2;
                dealAndOfferInfoEntity = dealAndOfferInfoEntity2;
                i3 = i6;
                gVar = gVar4;
                z = z4;
                hVar = hVar7;
                hVar2 = hVar8;
                hVar3 = hVar5;
                list2 = EmptyList.f87280a;
            } else {
                List<OffersTab> list3 = offersTab;
                ArrayList arrayList2 = new ArrayList(kotlin.collections.b0.q(list3, i7));
                Iterator it = list3.iterator();
                ArrayList arrayList3 = arrayList2;
                while (it.hasNext()) {
                    OffersTab offersTab2 = (OffersTab) it.next();
                    String id2 = dayWiseOfferInfo2.getSegment().getId();
                    ArrayList arrayList4 = new ArrayList();
                    Iterator<T> it2 = offersTab2.getTabOffers().getOffers().iterator();
                    while (it2.hasNext()) {
                        LogoCtx offerTheme = ((DineoutOffer) it2.next()).getOfferTheme();
                        g gVar5 = gVar4;
                        arrayList4.add(new in.swiggy.android.dls.imageloading.e((offerTheme == null || (logo = offerTheme.getLogo()) == null) ? "" : logo, hVar6, gVar5));
                        gVar4 = gVar5;
                    }
                    g gVar6 = gVar4;
                    String id3 = offersTab2.getTabInfo().getId();
                    String title2 = offersTab2.getTabInfo().getTitle();
                    boolean zIsSelected2 = offersTab2.getTabInfo().isSelected();
                    List<DineoutOffer> offers = offersTab2.getTabOffers().getOffers();
                    h hVar9 = hVar8;
                    DealAndOfferInfoEntity dealAndOfferInfoEntity3 = dealAndOfferInfoEntity2;
                    ArrayList arrayList5 = new ArrayList(kotlin.collections.b0.q(offers, 10));
                    for (DineoutOffer dineoutOffer : offers) {
                        h hVar10 = hVar6;
                        h hVar11 = hVar5;
                        boolean z5 = z4;
                        h hVar12 = hVar7;
                        g gVar7 = gVar6;
                        in.swiggy.dls.do_component_kit.offerwidget.model.d dVarD = y.D(dineoutOffer, offersTab2.getTabOffers().getOffers().size(), z5, hVar11, gVar7, dineoutOffer.getDinecashToolTip(), hVar10, hVar12);
                        hVar5 = hVar11;
                        arrayList5.add(dVarD);
                        z4 = z5;
                        hVar7 = hVar12;
                        gVar6 = gVar7;
                        hVar6 = hVar10;
                    }
                    g gVar8 = gVar6;
                    ArrayList arrayList6 = arrayList3;
                    hVar6 = hVar6;
                    arrayList6.add(new in.swiggy.dls.do_component_kit.offerwidget.model.j(id2, id3, title2, zIsSelected2, arrayList5, y.v(offersTab2.getTabOffers().getOffers().size(), offersTab2.getTabOffers().getDotIndicator(), z4, b0Var2), y.t(offersTab2.getTabOffers().getAutoscrollConfig()), arrayList4, dealAndOfferViewModel$asDataModel$1$segmentDataList$1$3, dealAndOfferViewModel$asDataModel$1$segmentDataList$1$4, dealAndOfferViewModel$asDataModel$1$segmentDataList$1$5, dealAndOfferViewModel$asDataModel$1$segmentDataList$1$6, y.B(offersTab2.getTabOffers().getNudge(), hVar5, gVar8, cVar, dealAndOfferViewModel$asDataModel$1$segmentDataList$1$8, hVar6)));
                    arrayList3 = arrayList6;
                    hVar8 = hVar9;
                    b0Var2 = b0Var2;
                    dealAndOfferInfoEntity2 = dealAndOfferInfoEntity3;
                    i6 = i6;
                    it = it;
                    gVar4 = gVar8;
                }
                b0Var = b0Var2;
                dealAndOfferInfoEntity = dealAndOfferInfoEntity2;
                i3 = i6;
                gVar = gVar4;
                z = z4;
                hVar = hVar7;
                hVar2 = hVar8;
                hVar3 = hVar5;
                list2 = arrayList3;
            }
            TabsOfferInfo tabsOfferInfo2 = dayWiseOfferInfo2.getTabsOfferInfo();
            if (tabsOfferInfo2 == null || (tabEntity = tabsOfferInfo2.getTabEntity()) == null) {
                kVar = null;
            } else {
                TextColor textColorC = in.swiggy.android.dlsutils.e.c(tabEntity.getData().getSelectedBgColor(), "text_color_highest_emphasis_inverse");
                TextColor textColorC2 = in.swiggy.android.dlsutils.e.c(tabEntity.getData().getUnselectedBgColor(), "color_background_secondary");
                TextColor textColorC3 = in.swiggy.android.dlsutils.e.c(tabEntity.getData().getSelectedTextColor(), "text_color_highest_emphasis");
                TextColor textColorC4 = in.swiggy.android.dlsutils.e.c(tabEntity.getData().getUnselectedTextColor(), "text_color_highest_emphasis");
                LabelFont titleSelectedFont = tabEntity.getData().getTitleSelectedFont();
                if (titleSelectedFont == null || (dlsFontV2B2 = in.swiggy.android.instamart_widgets.di.b.b0(titleSelectedFont, null)) == null || (textStyleV2L1 = androidx.camera.core.impl.utils.executor.i.l0(dlsFontV2B2)) == null) {
                    textStyleV2L1 = TextStyleV2.BODY2_NEUTRAL_BOLD;
                }
                TextStyleV2 textStyleV2 = textStyleV2L1;
                LabelFont titleUnselectedFont = tabEntity.getData().getTitleUnselectedFont();
                if (titleUnselectedFont == null || (dlsFontV2B1 = in.swiggy.android.instamart_widgets.di.b.b0(titleUnselectedFont, null)) == null || (textStyleV2L2 = androidx.camera.core.impl.utils.executor.i.l0(dlsFontV2B1)) == null) {
                    textStyleV2L2 = TextStyleV2.BODY2_NEUTRAL_MEDIUM;
                }
                TextStyleV2 textStyleV3 = textStyleV2L2;
                String selectedImage = tabEntity.getData().getSelectedImage();
                if (selectedImage == null) {
                    eVar2 = null;
                } else {
                    if (StringsKt.T(selectedImage)) {
                        selectedImage = null;
                    }
                    if (selectedImage != null) {
                        eVar2 = new in.swiggy.android.dls.imageloading.e(selectedImage, hVar2, gVar);
                    } else {
                        eVar2 = null;
                    }
                }
                String unselectedImage = tabEntity.getData().getUnselectedImage();
                if (unselectedImage == null) {
                    eVar3 = null;
                } else {
                    if (StringsKt.T(unselectedImage)) {
                        unselectedImage = null;
                    }
                    if (unselectedImage != null) {
                        eVar3 = new in.swiggy.android.dls.imageloading.e(unselectedImage, hVar2, gVar);
                    } else {
                        eVar3 = null;
                    }
                }
                String disabledImage = tabEntity.getData().getDisabledImage();
                if (disabledImage == null) {
                    eVar4 = null;
                } else {
                    if (StringsKt.T(disabledImage)) {
                        disabledImage = null;
                    }
                    if (disabledImage != null) {
                        eVar4 = new in.swiggy.android.dls.imageloading.e(disabledImage, hVar2, gVar);
                    } else {
                        eVar4 = null;
                    }
                }
                kVar = new in.swiggy.dls.do_component_kit.offerwidget.model.k(textColorC, textColorC2, textColorC3, textColorC4, textStyleV2, textStyleV3, null, null, eVar4, eVar2, eVar3, null, null, 12736);
            }
            TabsOfferInfo tabsOfferInfo3 = dayWiseOfferInfo2.getTabsOfferInfo();
            if (tabsOfferInfo3 == null || (tooltip = tabsOfferInfo3.getTooltip()) == null) {
                uVar = null;
            } else {
                int i8 = sharedPreferences.getInt("offers_tooltip_frequency", 0);
                Integer frequency = tooltip.getFrequency();
                if (i8 > (frequency != null ? frequency.intValue() : 0)) {
                    uVar2 = null;
                } else {
                    String icon = tooltip.getIcon();
                    if (icon == null || icon.length() == 0) {
                        eVar = null;
                    } else {
                        String icon2 = tooltip.getIcon();
                        if (icon2 == null) {
                            icon2 = "";
                        }
                        eVar = new in.swiggy.android.dls.imageloading.e(icon2, hVar3, gVar);
                    }
                    String text3 = tooltip.getText();
                    TextColor textColorC5 = in.swiggy.android.dlsutils.e.c(tooltip.getTextColor(), "text_color_highest_emphasis");
                    String bgColor = tooltip.getBgColor();
                    CardThemeColor cardThemeColor = CardThemeColor.COLOR_BACKGROUND_PRIMARY_INVERSE;
                    cardThemeColor.getClass();
                    CardThemeColor cardThemeColorA = Intrinsics.e(bgColor, "button_background_secondary") ? CardThemeColor.COLOR_BACKGROUND_BUTTON_SECONDARY : Intrinsics.e(bgColor, "background_primary") ? CardThemeColor.COLOR_BACKGROUND_PRIMARY : in.swiggy.android.dlsutils.a.a(bgColor, cardThemeColor);
                    LabelFont textFontName = tooltip.getTextFontName();
                    if (textFontName == null || (dlsFontV2B0 = in.swiggy.android.instamart_widgets.di.b.b0(textFontName, null)) == null || (textStyleV2L0 = androidx.camera.core.impl.utils.executor.i.l0(dlsFontV2B0)) == null) {
                        textStyleV2L0 = TextStyleV2.BODY3_NEUTRAL_MEDIUM;
                    }
                    uVar2 = new u(text3, textColorC5, cardThemeColorA, textStyleV2L0, tooltip.getFrequency(), tooltip.getDuration(), eVar);
                }
                uVar = uVar2;
            }
            TabsOfferInfo tabsOfferInfo4 = dayWiseOfferInfo2.getTabsOfferInfo();
            Float fValueOf = (tabsOfferInfo4 == null || (cornerRadius4 = tabsOfferInfo4.getCornerRadius()) == null) ? null : Float.valueOf(cornerRadius4.getTopLeft());
            TabsOfferInfo tabsOfferInfo5 = dayWiseOfferInfo2.getTabsOfferInfo();
            Float fValueOf2 = (tabsOfferInfo5 == null || (cornerRadius3 = tabsOfferInfo5.getCornerRadius()) == null) ? null : Float.valueOf(cornerRadius3.getTopRight());
            TabsOfferInfo tabsOfferInfo6 = dayWiseOfferInfo2.getTabsOfferInfo();
            Float fValueOf3 = (tabsOfferInfo6 == null || (cornerRadius2 = tabsOfferInfo6.getCornerRadius()) == null) ? null : Float.valueOf(cornerRadius2.getBottomLeft());
            TabsOfferInfo tabsOfferInfo7 = dayWiseOfferInfo2.getTabsOfferInfo();
            in.swiggy.dls.common_component_kit.model.CornerRadius cornerRadius5 = new in.swiggy.dls.common_component_kit.model.CornerRadius(fValueOf, fValueOf2, fValueOf3, (tabsOfferInfo7 == null || (cornerRadius = tabsOfferInfo7.getCornerRadius()) == null) ? null : Float.valueOf(cornerRadius.getBottomRight()));
            OffersInfo addOnOffer = dayWiseOfferInfo2.getAddOnOffer();
            if (addOnOffer != null) {
                hVar4 = hVar3;
                gVar2 = gVar;
                z2 = z;
                jVarE = y.E(dayWiseOfferInfo2.getSegment().getId(), addOnOffer, hVar4, gVar2, z2, dealAndOfferViewModel$asDataModel$1$segmentDataList$1$3, dealAndOfferViewModel$asDataModel$1$segmentDataList$1$4, dealAndOfferViewModel$asDataModel$1$segmentDataList$1$5, dealAndOfferViewModel$asDataModel$1$segmentDataList$1$6, cVar, dealAndOfferViewModel$asDataModel$1$segmentDataList$1$8, b0Var, hVar3, hVar3);
            } else {
                hVar4 = hVar3;
                gVar2 = gVar;
                z2 = z;
                jVarE = null;
            }
            OffersInfo dineCashInfo = dayWiseOfferInfo2.getDineCashInfo();
            arrayList.add(new in.swiggy.dls.do_component_kit.offerwidget.model.g(id, title, zIsSelected, list2, kVar, uVar, cornerRadius5, jVarE, dineCashInfo != null ? y.E(dayWiseOfferInfo2.getSegment().getId(), dineCashInfo, hVar4, gVar2, z2, dealAndOfferViewModel$asDataModel$1$segmentDataList$1$3, dealAndOfferViewModel$asDataModel$1$segmentDataList$1$4, dealAndOfferViewModel$asDataModel$1$segmentDataList$1$7, dealAndOfferViewModel$asDataModel$1$segmentDataList$1$6, cVar, dealAndOfferViewModel$asDataModel$1$segmentDataList$1$8, b0Var, hVar6, hVar) : null, dealAndOfferViewModel$asDataModel$1$segmentDataList$1$1, bVar, dealAndOfferViewModel$asDataModel$1$segmentDataList$1$2));
            dVar = this;
            dealAndOfferInfoEntity2 = dealAndOfferInfoEntity;
            i6 = i3;
            i7 = 10;
            th = null;
        }
        d dVar2 = dVar;
        DealAndOfferInfoEntity dealAndOfferInfoEntity4 = dealAndOfferInfoEntity2;
        in.swiggy.dls.do_component_kit.offerwidget.model.g gVar9 = (in.swiggy.dls.do_component_kit.offerwidget.model.g) CollectionsKt.firstOrNull(arrayList);
        if (gVar9 != null && (list = gVar9.f82986d) != null) {
            Iterator it3 = list.iterator();
            do {
                if (!it3.hasNext()) {
                    next = null;
                    break;
                }
                next = it3.next();
            } while (!((in.swiggy.dls.do_component_kit.offerwidget.model.j) next).f83010d);
            in.swiggy.dls.do_component_kit.offerwidget.model.j jVar = (in.swiggy.dls.do_component_kit.offerwidget.model.j) next;
            if (jVar != null && (str2 = jVar.b) != null) {
                str3 = str2;
            }
        }
        dVar2.A = str3;
        GradientStyle gradientStyle = dealAndOfferInfoEntity4.getData().getGradientStyle();
        if (gradientStyle == null || (colors = gradientStyle.getColors()) == null) {
            colors = EmptyList.f87280a;
        }
        GradientStyle gradientStyle2 = dealAndOfferInfoEntity4.getData().getGradientStyle();
        in.swiggy.dls.do_component_kit.view.common.a aVar2 = new in.swiggy.dls.do_component_kit.view.common.a(colors, gradientStyle2 != null ? gradientStyle2.getAngle() : 0);
        Padding padding2 = dealAndOfferInfoEntity4.getData().getPadding();
        l lVar2 = padding2 != null ? new l(padding2.getLeft(), padding2.getTop(), padding2.getRight(), padding2.getBottom()) : null;
        HeaderStyling headerStyling = dealAndOfferInfoEntity4.getData().getHeaderStyling();
        if (headerStyling != null) {
            Padding padding3 = headerStyling.getPadding();
            l lVar3 = padding3 != null ? new l(padding3.getLeft(), padding3.getTop(), padding3.getRight(), padding3.getBottom()) : null;
            str = null;
            TextStyle textStyleL = in.swiggy.android.widget.clustercard.di.a.L(in.swiggy.android.instamart_widgets.di.b.Z(headerStyling.getTitleTypography(), null));
            String titleColor = headerStyling.getTitleColor();
            fVar = new f(lVar3, textStyleL, titleColor != null ? in.swiggy.android.instamart_widgets.di.a.P(titleColor, TextColor.TEXT_COLOR_HIGH_EMPHASIS) : null);
        } else {
            str = null;
            fVar = null;
        }
        WidgetBorder borderStyle = dealAndOfferInfoEntity4.getData().getBorderStyle();
        CardThemeColor cardThemeColorA2 = in.swiggy.android.dlsutils.a.a(borderStyle != null ? borderStyle.getColor() : str, CardThemeColor.COLOR_BACKGROUND_PRIMARY);
        WidgetBorder borderStyle2 = dealAndOfferInfoEntity4.getData().getBorderStyle();
        in.swiggy.dls.do_component_kit.offerwidget.model.e eVar6 = new in.swiggy.dls.do_component_kit.offerwidget.model.e(arrayList, aVar2, lVar2, fVar, new in.swiggy.dls.common_component_kit.model.b(cardThemeColorA2, borderStyle2 != null ? borderStyle2.getHeight() : in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO), dVar2.D, new b(dVar2, 2), new DealAndOfferViewModel$asDataModel$1$3(1, dVar2, d.class, "isTabSelected", "isTabSelected(Ljava/lang/String;)Z", 0));
        dVar2.B = eVar6;
        return eVar6;
    }

    public final DineoutOffer b(String str, String str2) {
        Object obj;
        Object next;
        OffersInfo addOnOffer;
        List<DineoutOffer> offers;
        str.getClass();
        str2.getClass();
        Iterator<T> it = this.f46816a.getData().getDayWiseOfferInfo().iterator();
        do {
            obj = null;
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
        } while (!Intrinsics.e(((DayWiseOfferInfo) next).getSegment().getId(), str));
        DayWiseOfferInfo dayWiseOfferInfo = (DayWiseOfferInfo) next;
        if (dayWiseOfferInfo == null || (addOnOffer = dayWiseOfferInfo.getAddOnOffer()) == null || (offers = addOnOffer.getOffers()) == null) {
            return null;
        }
        for (Object obj2 : offers) {
            if (Intrinsics.e(((DineoutOffer) obj2).getId(), str2)) {
                obj = obj2;
                break;
            }
        }
        return (DineoutOffer) obj;
    }

    public final a c() {
        a aVar = this.f46821g;
        if (aVar != null) {
            return aVar;
        }
        Intrinsics.l("analyticsHandler");
        throw null;
    }

    public final String d(String str) {
        JSONObject jSONObject;
        if (str != null) {
            try {
                jSONObject = StringsKt.T(str) ? new JSONObject() : new JSONObject(str);
            } catch (Exception unused) {
                return str == null ? "-" : str;
            }
        }
        String str2 = this.r;
        if (str2 != null && str2.length() > 0) {
            jSONObject.put("parentOrderId", this.r);
        }
        String str3 = this.t;
        String str4 = "";
        if (str3 == null) {
            str3 = "";
        }
        jSONObject.put("pin", str3);
        String str5 = this.u;
        if (str5 != null) {
            str4 = str5;
        }
        jSONObject.put("table_no", str4);
        jSONObject.put("state", MastheadContactSynWidget.EXPANDED);
        String string = JSONObjectInstrumentation.toString(jSONObject);
        string.getClass();
        return string;
    }

    public final j e() {
        j jVar = this.f46819e;
        if (jVar != null) {
            return jVar;
        }
        Intrinsics.l("dlsImageUrlBuilder");
        throw null;
    }

    public final DineoutOffer f(String str, String str2, String str3) {
        Object obj;
        Object next;
        OffersTab offersTab;
        OffersInfo tabOffers;
        List<DineoutOffer> offers;
        TabsOfferInfo tabsOfferInfo;
        List<OffersTab> offersTab2;
        Object next2;
        androidx.compose.ui.unit.a.u(str, str2, str3);
        Iterator<T> it = this.f46816a.getData().getDayWiseOfferInfo().iterator();
        do {
            obj = null;
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
        } while (!Intrinsics.e(((DayWiseOfferInfo) next).getSegment().getId(), str));
        DayWiseOfferInfo dayWiseOfferInfo = (DayWiseOfferInfo) next;
        if (dayWiseOfferInfo == null || (tabsOfferInfo = dayWiseOfferInfo.getTabsOfferInfo()) == null || (offersTab2 = tabsOfferInfo.getOffersTab()) == null) {
            offersTab = null;
        } else {
            Iterator<T> it2 = offersTab2.iterator();
            do {
                if (!it2.hasNext()) {
                    next2 = null;
                    break;
                }
                next2 = it2.next();
            } while (!Intrinsics.e(((OffersTab) next2).getTabInfo().getId(), str2));
            offersTab = (OffersTab) next2;
        }
        if (offersTab == null || (tabOffers = offersTab.getTabOffers()) == null || (offers = tabOffers.getOffers()) == null) {
            return null;
        }
        for (Object obj2 : offers) {
            if (Intrinsics.e(((DineoutOffer) obj2).getId(), str3)) {
                obj = obj2;
                break;
            }
        }
        return (DineoutOffer) obj;
    }

    public final in.swiggy.android.mvvm.services.k g() {
        in.swiggy.android.mvvm.services.k kVar = this.n;
        if (kVar != null) {
            return kVar;
        }
        Intrinsics.l("resourcesService");
        throw null;
    }

    public final in.swiggy.android.analytics.interfaces.a h() {
        in.swiggy.android.analytics.interfaces.a aVar = this.f46826l;
        if (aVar != null) {
            return aVar;
        }
        Intrinsics.l("swiggyEventHandler");
        throw null;
    }

    public final d0 i() {
        d0 d0Var = this.o;
        if (d0Var != null) {
            return d0Var;
        }
        Intrinsics.l("themeManager");
        throw null;
    }

    @Override // in.swiggy.android.mvvm.base.a
    public final void init() {
    }

    public final void j(String str) {
        String queryParameter;
        in.swiggy.android.repositories.interfaces.a aVar = this.f46825k;
        if (aVar == null) {
            Intrinsics.l(LogSubCategory.Action.USER);
            throw null;
        }
        if (!((in.swiggy.android.repositories.saveablecontexts.f) aVar).T()) {
            in.swiggy.android.listingkit.interfaces.k kVar = this.f46823i;
            if (kVar != null) {
                in.swiggy.android.listingkit.interfaces.k.v(kVar, "login", null, null, 6);
                return;
            } else {
                Intrinsics.l("clickActionDelegate");
                throw null;
            }
        }
        I1(null);
        this.z = true;
        in.swiggy.android.listingkit.interfaces.k kVar2 = this.f46823i;
        if (kVar2 == null) {
            Intrinsics.l("clickActionDelegate");
            throw null;
        }
        Function1 function1 = this.s;
        if (function1 != null) {
            str = (String) function1.invoke(str);
        } else {
            String str2 = this.r;
            if (str2 != null) {
                if (StringsKt.T(str2)) {
                    str2 = null;
                }
                if (str2 != null) {
                    Uri uri = Uri.parse(str);
                    if (Intrinsics.e(uri.getScheme(), "swiggydiners") && Intrinsics.e(uri.getHost(), "pay") && ((queryParameter = uri.getQueryParameter("parentOrderId")) == null || StringsKt.T(queryParameter))) {
                        str = uri.buildUpon().appendQueryParameter("parentOrderId", str2).build().toString();
                        str.getClass();
                    }
                }
            }
        }
        in.swiggy.android.listingkit.interfaces.k.v(kVar2, "deeplink", str, null, 4);
    }

    @Override // in.swiggy.android.listingkit.interfaces.s, in.swiggy.android.commonsui.analytics.a
    public final void n() {
        String screenName;
        String impressionObjectName;
        String value;
        if (this.C) {
            return;
        }
        this.C = true;
        AnalyticsData analyticsData = this.f46816a.getData().getAnalyticsData();
        in.swiggy.android.analytics.interfaces.a aVarH = h();
        if (analyticsData == null || (screenName = analyticsData.getScreenName()) == null) {
            screenName = this.b;
        }
        if (analyticsData == null || (impressionObjectName = analyticsData.getImpressionObjectName()) == null) {
            impressionObjectName = "offer-carousal-impression";
        }
        if (analyticsData == null || (value = analyticsData.getValue()) == null) {
            value = "-";
        }
        h().a(aVarH.s(screenName, impressionObjectName, value, 9999, d(analyticsData != null ? analyticsData.getContext() : null), analyticsData != null ? analyticsData.getExtraData() : null));
    }

    @Override // in.swiggy.android.mvvm.base.a
    public final void onRelease() {
        this.q = null;
        in.swiggy.android.mndutils.tooltip.b bVar = (in.swiggy.android.mndutils.tooltip.b) this.K.getF87262a();
        q qVar = bVar.p;
        if (qVar != null) {
            n.h(qVar, null);
        }
        bVar.p = null;
    }
}
