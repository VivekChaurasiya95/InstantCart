package in.swiggy.android.dorestaurantdetail.factories;

import androidx.compose.foundation.lazy.b0;
import dagger.b;
import in.swiggy.android.apputils.d0;
import in.swiggy.android.commons.featureFlags.IFeatureFlags;
import in.swiggy.android.commons.utils.contextservice.c;
import in.swiggy.android.commons.utils.imageutil.BusinessLine;
import in.swiggy.android.commonsui.utils.dls.i;
import in.swiggy.android.commonsui.utils.dls.j;
import in.swiggy.android.commonsui.view.fonts.DlsFontV2;
import in.swiggy.android.dls.textview.TextStyleV2;
import in.swiggy.android.dls.theme.ThemeType;
import in.swiggy.android.docombinedinventory.viewmodels.combinedinventory.k;
import in.swiggy.android.dodineoutwidgets.viewmodels.g;
import in.swiggy.android.dodineoutwidgets.viewmodels.offers.d;
import in.swiggy.android.menu.header.s;
import in.swiggy.android.mndutils.interfaces.p;
import in.swiggy.android.tejas.commons.feature.dineout.menu.model.MenuImagesEntity;
import in.swiggy.android.tejas.commons.feature.dineout.offers.model.DealAndOfferInfoEntity;
import in.swiggy.android.tejas.commons.feature.dineout.offers.model.DealNoteEntity;
import in.swiggy.android.tejas.commons.feature.dineout.pagesection.model.PageSectionNavigatorEntity;
import in.swiggy.android.tejas.commons.feature.dineout.restaurant.detail.model.EntityInfoWithMastheadData;
import in.swiggy.android.tejas.commons.feature.dineout.restaurant.detail.model.EntityInfoWithMastheadEntity;
import in.swiggy.android.tejas.commons.feature.dineout.restaurant.detail.model.EntityShortInfoData;
import in.swiggy.android.tejas.commons.feature.dineout.widgets.model.RestaurantHighlightsEntity;
import in.swiggy.android.tejas.commons.feature.dineout.widgets.model.RestaurantHighlightsType;
import in.swiggy.android.tejas.commons.feature.dineout.widgets.model.TextInfoWidgetEntity;
import in.swiggy.android.tejas.commons.feature.dineout.widgets.model.bot.AIReviewSummaryEntity;
import in.swiggy.android.tejas.commons.feature.home.model.pageconfig.splash.TextInfo;
import in.swiggy.android.tejas.commons.feature.listing.ListingCardEntity;
import in.swiggy.android.tejas.commons.feature.listing.label.model.LabelEntity;
import in.swiggy.android.tejas.commons.feature.listing.label.model.SearchLabel;
import in.swiggy.android.tejas.commons.listing.analytics.model.AnalyticsData;
import in.swiggy.android.tejas.commons.listing.grid.model.ThemeInfo;
import in.swiggy.android.tejas.commons.listing.grid.model.WidgetTheme;
import in.swiggy.android.tejas.commons.model.LabelFont;
import in.swiggy.android.tejas.feature.events.ticketPurchase.model.l;
import in.swiggy.android.tejas.feature.restaurant.model.ActionType;
import in.swiggy.android.viewmodelfactoryutils.e;
import in.swiggy.dls.common_component_kit.model.DealNoteType;
import in.swiggy.dls.common_component_kit.model.DoTextInfoV2;
import in.swiggy.dls.common_component_kit.model.f;
import java.util.HashMap;
import java.util.List;
import java.util.Set;
import kotlin.collections.CollectionsKt;
import kotlin.collections.x;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.q;

/* JADX INFO: loaded from: classes6.dex */
public final class a implements e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final in.swiggy.android.listingkit.interfaces.e f47221a;
    public final String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f47222c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final b f47223d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final b f47224e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final b f47225f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final b f47226g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final b f47227h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final b f47228i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final b f47229j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final b f47230k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final b f47231l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final b f47232m;
    public final b n;
    public final b o;
    public final b p;
    public final b q;
    public IFeatureFlags r;
    public c s;
    public i t;
    public j u;
    public p v;
    public d0 w;

    public a(in.swiggy.android.listingkit.interfaces.e eVar, String str, String str2, b bVar, b bVar2, b bVar3, b bVar4, b bVar5, b bVar6, b bVar7, b bVar8, b bVar9, b bVar10, b bVar11, b bVar12, b bVar13, b bVar14) {
        eVar.getClass();
        str.getClass();
        str2.getClass();
        bVar.getClass();
        bVar2.getClass();
        bVar3.getClass();
        bVar4.getClass();
        bVar5.getClass();
        bVar6.getClass();
        bVar7.getClass();
        bVar8.getClass();
        bVar9.getClass();
        bVar10.getClass();
        bVar11.getClass();
        bVar12.getClass();
        bVar13.getClass();
        bVar14.getClass();
        this.f47221a = eVar;
        this.b = str;
        this.f47222c = str2;
        this.f47223d = bVar;
        this.f47224e = bVar2;
        this.f47225f = bVar3;
        this.f47226g = bVar4;
        this.f47227h = bVar5;
        this.f47228i = bVar6;
        this.f47229j = bVar7;
        this.f47230k = bVar8;
        this.f47231l = bVar9;
        this.f47232m = bVar10;
        this.n = bVar11;
        this.o = bVar12;
        this.p = bVar13;
        this.q = bVar14;
    }

    @Override // in.swiggy.android.viewmodelfactoryutils.e
    public final Set a() {
        return x.U(new kotlin.reflect.c[]{q.a(EntityInfoWithMastheadEntity.class), q.a(RestaurantHighlightsEntity.class), q.a(TextInfoWidgetEntity.class), q.a(DealAndOfferInfoEntity.class), q.a(MenuImagesEntity.class), q.a(DealNoteEntity.class), q.a(PageSectionNavigatorEntity.class), q.a(l.class), q.a(in.swiggy.android.tejas.feature.listing.cta.model.a.class), q.a(in.swiggy.android.tejas.feature.events.ticketPurchase.model.i.class), q.a(AIReviewSummaryEntity.class)});
    }

    /* JADX WARN: Code duplicated, block: B:69:0x01b2  */
    @Override // in.swiggy.android.viewmodelfactoryutils.e
    public final in.swiggy.android.mvvm.base.a c(int i2, ListingCardEntity listingCardEntity, List list, HashMap map, BusinessLine businessLine, Function0 function0, HashMap map2) {
        SearchLabel data;
        ThemeInfo defaultMode;
        String backgroundColor;
        Integer numValueOf;
        Integer num;
        LabelFont titleFont;
        DlsFontV2 dlsFontV2B0;
        ThemeInfo defaultMode2;
        String backgroundColor2;
        ThemeInfo darkMode;
        String backgroundColor3;
        listingCardEntity.getClass();
        list.getClass();
        businessLine.getClass();
        AnalyticsData analyticsData = (AnalyticsData) this.f47221a.a(i2, listingCardEntity);
        if (listingCardEntity instanceof PageSectionNavigatorEntity) {
            in.swiggy.android.dodineoutwidgets.viewmodels.rdp.a aVar = new in.swiggy.android.dodineoutwidgets.viewmodels.rdp.a(((PageSectionNavigatorEntity) listingCardEntity).getData(), i2, this.b, analyticsData, this.f47222c);
            this.f47231l.injectMembers(aVar);
            return aVar;
        }
        boolean z = listingCardEntity instanceof EntityInfoWithMastheadEntity;
        String str = this.f47222c;
        if (z) {
            EntityInfoWithMastheadEntity entityInfoWithMastheadEntity = (EntityInfoWithMastheadEntity) listingCardEntity;
            EntityShortInfoData info = entityInfoWithMastheadEntity.getData().getInfo();
            if (info == null || info.getMastHeadEntityType() != 5) {
                EntityInfoWithMastheadData data2 = entityInfoWithMastheadEntity.getData();
                data2.getClass();
                str.getClass();
                in.swiggy.android.mxn.feature.dineout.entityTile.viewModel.l lVar = new in.swiggy.android.mxn.feature.dineout.entityTile.viewModel.l(data2, i2, analyticsData, BusinessLine.Dineout, str);
                this.f47223d.injectMembers(lVar);
                return lVar;
            }
            EntityInfoWithMastheadData data3 = entityInfoWithMastheadEntity.getData();
            data3.getClass();
            str.getClass();
            in.swiggy.android.mxn.feature.dineout.entityTile.viewModel.i iVar = new in.swiggy.android.mxn.feature.dineout.entityTile.viewModel.i(data3, i2, analyticsData, BusinessLine.Events, str);
            this.f47224e.injectMembers(iVar);
            return iVar;
        }
        if (listingCardEntity instanceof RestaurantHighlightsEntity) {
            RestaurantHighlightsEntity restaurantHighlightsEntity = (RestaurantHighlightsEntity) listingCardEntity;
            if (restaurantHighlightsEntity.getData().getRestaurantHighlightsType() == RestaurantHighlightsType.RESTAURANT_HIGHLIGHTS_TYPE_EVENT) {
                in.swiggy.android.dodineoutwidgets.viewmodels.rdp.c cVar = new in.swiggy.android.dodineoutwidgets.viewmodels.rdp.c(restaurantHighlightsEntity.getData(), businessLine);
                this.f47226g.injectMembers(cVar);
                return cVar;
            }
            in.swiggy.android.dodineoutwidgets.viewmodels.rdp.b bVar = new in.swiggy.android.dodineoutwidgets.viewmodels.rdp.b(restaurantHighlightsEntity.getData());
            this.f47225f.injectMembers(bVar);
            return bVar;
        }
        if (listingCardEntity instanceof TextInfoWidgetEntity) {
            in.swiggy.android.dodineoutwidgets.viewmodels.rdp.e eVar = new in.swiggy.android.dodineoutwidgets.viewmodels.rdp.e(((TextInfoWidgetEntity) listingCardEntity).getData(), analyticsData, i2, businessLine, this.f47222c);
            this.f47227h.injectMembers(eVar);
            return eVar;
        }
        if (listingCardEntity instanceof DealAndOfferInfoEntity) {
            d dVar = new d((DealAndOfferInfoEntity) listingCardEntity, str, businessLine, false);
            this.f47228i.injectMembers(dVar);
            dVar.q = new in.swiggy.android.dodigitalmenu.ui.bottomsheet.b(this, 7);
            return dVar;
        }
        if (listingCardEntity instanceof MenuImagesEntity) {
            d0 d0Var = this.w;
            if (d0Var == null) {
                Intrinsics.l("themeManager");
                throw null;
            }
            in.swiggy.android.dogallery.viewmodels.menu.e eVar2 = new in.swiggy.android.dogallery.viewmodels.menu.e(businessLine, d0Var.e(businessLine, null, str), (MenuImagesEntity) listingCardEntity);
            this.f47229j.injectMembers(eVar2);
            return eVar2;
        }
        if (listingCardEntity instanceof DealNoteEntity) {
            DealNoteEntity dealNoteEntity = (DealNoteEntity) listingCardEntity;
            d0 d0Var2 = this.w;
            if (d0Var2 == null) {
                Intrinsics.l("themeManager");
                throw null;
            }
            ThemeType themeTypeE = d0Var2.e(businessLine, null, str);
            TextInfo tnc = dealNoteEntity.getData().getTnc();
            String title = tnc != null ? tnc.getTitle() : null;
            TextInfo tnc2 = dealNoteEntity.getData().getTnc();
            String subtitle = tnc2 != null ? tnc2.getSubtitle() : null;
            DealNoteType dealNoteType = DealNoteType.TNC;
            boolean defaultCollapsed = dealNoteEntity.getData().getDefaultCollapsed();
            if (s.w(themeTypeE)) {
                WidgetTheme widgetTheme = dealNoteEntity.getData().getWidgetTheme();
                if (widgetTheme == null || (darkMode = widgetTheme.getDarkMode()) == null || (backgroundColor3 = darkMode.getBackgroundColor()) == null) {
                    WidgetTheme widgetTheme2 = dealNoteEntity.getData().getWidgetTheme();
                    if (widgetTheme2 == null || (defaultMode2 = widgetTheme2.getDefaultMode()) == null || (backgroundColor2 = defaultMode2.getBackgroundColor()) == null) {
                        num = null;
                    } else {
                        numValueOf = Integer.valueOf(in.swiggy.android.foodcartcommons.services.c.N(backgroundColor2, 0));
                    }
                } else {
                    numValueOf = Integer.valueOf(in.swiggy.android.foodcartcommons.services.c.N(backgroundColor3, 0));
                }
                num = numValueOf;
            } else {
                WidgetTheme widgetTheme3 = dealNoteEntity.getData().getWidgetTheme();
                if (widgetTheme3 == null || (defaultMode = widgetTheme3.getDefaultMode()) == null || (backgroundColor = defaultMode.getBackgroundColor()) == null) {
                    num = null;
                } else {
                    numValueOf = Integer.valueOf(in.swiggy.android.foodcartcommons.services.c.N(backgroundColor, 0));
                    num = numValueOf;
                }
            }
            boolean zW = s.w(themeTypeE);
            TextInfo tnc3 = dealNoteEntity.getData().getTnc();
            in.swiggy.android.docombinedinventory.viewmodels.combinedinventory.i iVar2 = new in.swiggy.android.docombinedinventory.viewmodels.combinedinventory.i(new f(title, subtitle, dealNoteType, defaultCollapsed, new b0(this, i2, 11), num, true, zW, (tnc3 == null || (titleFont = tnc3.getTitleFont()) == null || (dlsFontV2B0 = in.swiggy.android.instamart_widgets.di.b.b0(titleFont, null)) == null) ? null : androidx.camera.core.impl.utils.executor.i.l0(dlsFontV2B0), null, null, null, null, 7680), analyticsData, null);
            this.f47230k.injectMembers(iVar2);
            return iVar2;
        }
        if (listingCardEntity instanceof in.swiggy.android.tejas.feature.listing.cta.model.a) {
            in.swiggy.android.tejas.feature.listing.cta.model.a aVar2 = (in.swiggy.android.tejas.feature.listing.cta.model.a) listingCardEntity;
            if (aVar2.a().e() == ActionType.ACTION_TYPE_VOUCHER_CHECKOUT) {
                k kVar = new k(aVar2, str);
                this.n.injectMembers(kVar);
                return kVar;
            }
            in.swiggy.android.docombinedinventory.viewmodels.combinedinventory.l lVar2 = new in.swiggy.android.docombinedinventory.viewmodels.combinedinventory.l(aVar2, analyticsData, true, null, 48);
            this.f47232m.injectMembers(lVar2);
            return lVar2;
        }
        if (listingCardEntity instanceof l) {
            in.swiggy.android.dodineoutwidgets.viewmodels.events.c cVar2 = new in.swiggy.android.dodineoutwidgets.viewmodels.events.c((l) listingCardEntity, analyticsData, map2);
            this.o.injectMembers(cVar2);
            return cVar2;
        }
        if (listingCardEntity instanceof in.swiggy.android.tejas.feature.events.ticketPurchase.model.i) {
            in.swiggy.android.tejas.feature.events.ticketPurchase.model.i iVar3 = (in.swiggy.android.tejas.feature.events.ticketPurchase.model.i) listingCardEntity;
            g gVar = new g();
            LabelEntity labelEntityC = iVar3.a().c();
            g.F0(gVar, labelEntityC != null ? labelEntityC.getData() : null, TextStyleV2.BODY1_NEUTRAL_BOLD);
            LabelEntity labelEntityB = iVar3.a().b();
            DoTextInfoV2 doTextInfoV2F0 = (labelEntityB == null || (data = labelEntityB.getData()) == null) ? null : g.F0(gVar, data, TextStyleV2.OVERLINE_NEUTRAL_MEDIUM);
            if (doTextInfoV2F0 != null) {
                String str2 = (String) CollectionsKt.firstOrNull(iVar3.a().a());
                if (str2 == null) {
                    str2 = "";
                }
                DoTextInfoV2.a(doTextInfoV2F0, str2, null, null, 14);
            }
            this.p.injectMembers(gVar);
            return gVar;
        }
        if (!(listingCardEntity instanceof AIReviewSummaryEntity)) {
            return null;
        }
        AIReviewSummaryEntity aIReviewSummaryEntity = (AIReviewSummaryEntity) listingCardEntity;
        c cVar3 = this.s;
        if (cVar3 == null) {
            Intrinsics.l("contextService");
            throw null;
        }
        j jVar = this.u;
        if (jVar == null) {
            Intrinsics.l("dlsImageUrlBuilder");
            throw null;
        }
        i iVar4 = this.t;
        if (iVar4 == null) {
            Intrinsics.l("dlsImageLoader");
            throw null;
        }
        in.swiggy.android.dodineoutwidgets.viewmodels.bot.a aVar3 = new in.swiggy.android.dodineoutwidgets.viewmodels.bot.a(aIReviewSummaryEntity, cVar3, jVar, iVar4);
        this.q.injectMembers(aVar3);
        return aVar3;
    }
}
