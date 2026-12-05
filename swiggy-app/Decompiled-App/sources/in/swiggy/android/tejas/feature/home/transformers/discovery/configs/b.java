package in.swiggy.android.tejas.feature.home.transformers.discovery.configs;

import com.squareup.wire.AnyMessage;
import com.swiggy.gandalf.widgets.v2.Card;
import com.swiggy.gandalf.widgets.v2.FtueConfig;
import com.swiggy.gandalf.widgets.v2.SuccessResponse;
import in.swiggy.android.tejas.commons.feature.home.model.pageconfig.utils.HomeConfigData;
import in.swiggy.android.tejas.commons.feature.listing.ListingCardEntity;
import in.swiggy.android.tejas.commons.listing.grid.model.GridEntity;
import in.swiggy.android.tejas.commons.transformers.c;
import in.swiggy.android.tejas.feature.home.transformers.config.d;
import in.swiggy.android.tejas.feature.home.transformers.config.f;
import in.swiggy.android.tejas.feature.home.transformers.config.g;
import in.swiggy.android.tejas.feature.home.transformers.config.j;
import in.swiggy.android.tejas.feature.home.transformers.config.k;
import in.swiggy.android.tejas.feature.home.transformers.config.l;
import in.swiggy.android.tejas.feature.home.transformers.config.m;
import in.swiggy.android.tejas.feature.home.transformers.config.n;
import in.swiggy.android.tejas.im.actionMenu.transformer.ActionMenuTransformer;
import in.swiggy.android.tejas.im.configs.e;
import in.swiggy.android.tejas.im.configs.h;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Pair;
import kotlin.collections.EmptyList;
import kotlin.collections.b0;
import kotlin.collections.builders.ListBuilder;
import kotlin.collections.p0;
import kotlin.collections.z;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public final class b {

    @NotNull
    private static final String ACTION_BUTTON = "ACTION_BUTTON";

    @NotNull
    private static final String ACTION_MENU = "ACTION_MENU";

    @NotNull
    private static final String BACK_TO_TOP = "TRIGGERED_ACTION";

    @NotNull
    private static final String CART_CROUTON_CONFIG = "CART_CROUTON_CONFIG";

    @NotNull
    private static final String CONTEXTUAL_TRIGGER = "CONTEXTUAL_TRIGGER";

    @NotNull
    private static final String CROUTONS = "CROUTONS";

    @NotNull
    public static final a Companion = new a(0);

    @NotNull
    private static final String DYNAMIC_ACTION_HEADER = "DYNAMIC_ACTION_HEADER";

    @NotNull
    private static final String FOOTER_CTA = "FOOTER_CTA";

    @NotNull
    private static final String FOOTER_LAYOUT = "FOOTER_LAYOUT";

    @NotNull
    private static final String FULL_SCREEN_OVERLAY = "FULL_SCREEN_OVERLAY";

    @NotNull
    private static final String HEADER = "HEADER";

    @NotNull
    private static final String HEADER_SECTION = "HEADER_SECTION";

    @NotNull
    public static final String IM_PAGE_CONFIGS = "IM_PAGE_CONFIGS";

    @NotNull
    private static final String IM_PDP_PAGE_CONFIG = "PDP_PAGE_CONFIGS";

    @NotNull
    private static final String IM_STRESS_COMMS = "IM_STRESS_COMMS";

    @NotNull
    private static final String IM_TOOL_BAR = "IM_TOOL_BAR";

    @NotNull
    private static final String ITEM_CUSTOMIZATION = "ITEM_CUSTOMIZATION";

    @NotNull
    private static final String ITEM_PASS_DETAILS = "ITEM_PASS_DETAILS";

    @NotNull
    private static final String ORDER_STATUS = "ORDER_STATUS";

    @NotNull
    private static final String POP_UP = "POPUP";

    @NotNull
    private static final String REDIRECTION_CONFIG = "REDIRECTION_CONFIG";

    @NotNull
    private static final String REEL_PAGE_CONFIG = "REEL_PAGE_CONFIG";

    @NotNull
    private static final String RESTAURANT_INFO = "RESTAURANT_INFO";

    @NotNull
    private static final String SEARCH_BAR_CONFIG = "SEARCH_BAR_CONFIG";

    @NotNull
    private static final String SPLASH_SCREEN = "SPLASH_SCREEN";

    @NotNull
    private static final String STATIC_LAYOUT = "STATIC_LAYOUT";

    @NotNull
    private static final String THEME_DROP = "THEME_DROP";

    @NotNull
    private static final String VEG_MODE = "VEG_MODE_LAYOUT";

    @NotNull
    private final in.swiggy.android.tejas.feature.home.transformers.config.actionbutton.a actionButtonConfigTransformer;

    @NotNull
    private final c actionMenuTransformer;

    @NotNull
    private final c backToTopConfigTransformer;

    @NotNull
    private final c cartCroutonConfigTransformer;

    @NotNull
    private final c contextualTriggerConfigTransformer;

    @NotNull
    private final c croutonConfigTransformer;

    @NotNull
    private final c dynamicHeaderConfigTransformer;

    @NotNull
    private final d footerLayoutConfigTransformer;

    @NotNull
    private final c ftuePageConfigTransformer;

    @NotNull
    private final c headerSectionConfigTransformer;

    @NotNull
    private final c imPageConfigTransformer;

    @NotNull
    private final c imToolBarConfigTransformer;

    @NotNull
    private final c pageHeaderConfigTransformer;

    @NotNull
    private final c popupConfigTransformer;

    @NotNull
    private final c redirectionConfigTransformer;

    @NotNull
    private final c restaurantConfigTransformer;

    @NotNull
    private final j searchBarConfigTransformer;

    @NotNull
    private final c splashConfigTransformer;

    @NotNull
    private final k staticLayoutConfigTransformer;

    @NotNull
    private final c stressCommConfigTransformer;

    @NotNull
    private final c themeDropConfigTransformer;

    @NotNull
    private final c vegModeConfigTransformer;

    public b(in.swiggy.android.tejas.feature.home.transformers.discovery.configs.video.a aVar, in.swiggy.android.tejas.feature.home.transformers.discovery.configs.crouton.a aVar2, in.swiggy.android.tejas.feature.home.transformers.config.crouton.a aVar3, in.swiggy.android.tejas.feature.home.transformers.discovery.configs.splash.a aVar4, m mVar, in.swiggy.android.tejas.feature.home.transformers.config.b bVar, in.swiggy.android.tejas.feature.home.transformers.config.actionbutton.a aVar5, k kVar, in.swiggy.android.tejas.feature.home.transformers.config.a aVar6, d dVar, h hVar, e eVar, l lVar, f fVar, n nVar, in.swiggy.android.tejas.feature.home.transformers.config.h hVar2, in.swiggy.android.tejas.feature.home.transformers.discovery.configs.dineoutLoyalty.a aVar7, ActionMenuTransformer actionMenuTransformer, in.swiggy.android.tejas.feature.header.transformer.a aVar8, j jVar, in.swiggy.android.tejas.feature.home.transformers.config.e eVar2, g gVar) {
        this.popupConfigTransformer = aVar;
        this.croutonConfigTransformer = aVar2;
        this.cartCroutonConfigTransformer = aVar3;
        this.splashConfigTransformer = aVar4;
        this.themeDropConfigTransformer = mVar;
        this.contextualTriggerConfigTransformer = bVar;
        this.actionButtonConfigTransformer = aVar5;
        this.staticLayoutConfigTransformer = kVar;
        this.backToTopConfigTransformer = aVar6;
        this.footerLayoutConfigTransformer = dVar;
        this.imToolBarConfigTransformer = hVar;
        this.imPageConfigTransformer = eVar;
        this.stressCommConfigTransformer = lVar;
        this.pageHeaderConfigTransformer = fVar;
        this.vegModeConfigTransformer = nVar;
        this.restaurantConfigTransformer = hVar2;
        this.dynamicHeaderConfigTransformer = aVar7;
        this.actionMenuTransformer = actionMenuTransformer;
        this.headerSectionConfigTransformer = aVar8;
        this.searchBarConfigTransformer = jVar;
        this.ftuePageConfigTransformer = eVar2;
        this.redirectionConfigTransformer = gVar;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:125:0x024a, code lost:
    
        if (r14.equals(in.swiggy.android.tejas.feature.home.transformers.discovery.configs.b.IM_PAGE_CONFIGS) == false) goto L197;
     */
    /* JADX WARN: Code restructure failed: missing block: B:170:0x02dd, code lost:
    
        if (r14.equals(in.swiggy.android.tejas.feature.home.transformers.discovery.configs.b.REEL_PAGE_CONFIG) == false) goto L197;
     */
    /* JADX WARN: Code restructure failed: missing block: B:172:0x02e0, code lost:
    
        r13 = (java.util.List) r13.imPageConfigTransformer.transform(r0);
     */
    /* JADX WARN: Code restructure failed: missing block: B:173:0x02e8, code lost:
    
        if (r13 != null) goto L224;
     */
    /* JADX WARN: Code restructure failed: missing block: B:175:0x02ec, code lost:
    
        return kotlin.collections.EmptyList.f87280a;
     */
    /* JADX WARN: Code restructure failed: missing block: B:224:?, code lost:
    
        return r13;
     */
    /* JADX WARN: Code restructure failed: missing block: B:32:0x00a6, code lost:
    
        if (r14.equals(in.swiggy.android.tejas.feature.home.transformers.discovery.configs.b.FOOTER_CTA) == false) goto L197;
     */
    /* JADX WARN: Code restructure failed: missing block: B:53:0x0137, code lost:
    
        if (r14.equals(in.swiggy.android.tejas.feature.home.transformers.discovery.configs.b.IM_PDP_PAGE_CONFIG) == false) goto L197;
     */
    /* JADX WARN: Code restructure failed: missing block: B:56:0x0141, code lost:
    
        if (r14.equals(in.swiggy.android.tejas.feature.home.transformers.discovery.configs.b.ITEM_CUSTOMIZATION) == false) goto L197;
     */
    /* JADX WARN: Code restructure failed: missing block: B:66:0x0162, code lost:
    
        if (r14.equals(in.swiggy.android.tejas.feature.home.transformers.discovery.configs.b.ITEM_PASS_DETAILS) == false) goto L197;
     */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final List a(Map.Entry entry, String str) {
        entry.getClass();
        HomeConfigData homeConfigData = new HomeConfigData((SuccessResponse.PageConfigs) entry.getValue(), p0.e(new Pair(in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.REQUEST_ID, str)));
        String str2 = (String) entry.getKey();
        switch (str2.hashCode()) {
            case -2137149634:
                if (str2.equals(BACK_TO_TOP)) {
                    List list = (List) this.backToTopConfigTransformer.transform(homeConfigData);
                    return list == null ? EmptyList.f87280a : list;
                }
                return EmptyList.f87280a;
            case -1789010597:
                if (str2.equals(ACTION_BUTTON)) {
                    return this.actionButtonConfigTransformer.transform(homeConfigData);
                }
                return EmptyList.f87280a;
            case -1387150955:
                if (str2.equals(CROUTONS)) {
                    List list2 = (List) this.croutonConfigTransformer.transform(homeConfigData);
                    return list2 == null ? EmptyList.f87280a : list2;
                }
                return EmptyList.f87280a;
            case -974101761:
                if (str2.equals(VEG_MODE)) {
                    List list3 = (List) this.vegModeConfigTransformer.transform(homeConfigData);
                    return list3 == null ? EmptyList.f87280a : list3;
                }
                return EmptyList.f87280a;
            case -930986931:
                break;
            case -754078957:
                if (str2.equals(HEADER_SECTION)) {
                    List list4 = (List) this.headerSectionConfigTransformer.transform(homeConfigData);
                    return list4 == null ? EmptyList.f87280a : list4;
                }
                return EmptyList.f87280a;
            case -528923192:
                if (str2.equals(ACTION_MENU)) {
                    List list5 = (List) this.actionMenuTransformer.transform(homeConfigData);
                    return list5 == null ? EmptyList.f87280a : list5;
                }
                return EmptyList.f87280a;
            case -465924438:
                if (str2.equals(CONTEXTUAL_TRIGGER)) {
                    List list6 = (List) this.contextualTriggerConfigTransformer.transform(homeConfigData);
                    return list6 == null ? EmptyList.f87280a : list6;
                }
                return EmptyList.f87280a;
            case -391813035:
                if (str2.equals(REDIRECTION_CONFIG)) {
                    List list7 = (List) this.redirectionConfigTransformer.transform(homeConfigData);
                    return list7 == null ? EmptyList.f87280a : list7;
                }
                return EmptyList.f87280a;
            case -389270137:
                if (str2.equals(IM_TOOL_BAR)) {
                    List list8 = (List) this.imToolBarConfigTransformer.transform(homeConfigData);
                    return list8 == null ? EmptyList.f87280a : list8;
                }
                return EmptyList.f87280a;
            case -366013662:
                if (str2.equals(CART_CROUTON_CONFIG)) {
                    List list9 = (List) this.cartCroutonConfigTransformer.transform(homeConfigData);
                    return list9 == null ? EmptyList.f87280a : list9;
                }
                return EmptyList.f87280a;
            case -296235300:
                break;
            case -218755067:
                if (str2.equals(SEARCH_BAR_CONFIG)) {
                    return z.c(this.searchBarConfigTransformer.transform(homeConfigData));
                }
                return EmptyList.f87280a;
            case -51104618:
                if (str2.equals(DYNAMIC_ACTION_HEADER)) {
                    List list10 = (List) this.dynamicHeaderConfigTransformer.transform(homeConfigData);
                    return list10 == null ? EmptyList.f87280a : list10;
                }
                return EmptyList.f87280a;
            case -12919696:
                if (str2.equals(RESTAURANT_INFO)) {
                    List list11 = (List) this.restaurantConfigTransformer.transform(homeConfigData);
                    return list11 == null ? EmptyList.f87280a : list11;
                }
                return EmptyList.f87280a;
            case 76314764:
                if (str2.equals(POP_UP)) {
                    ListBuilder listBuilderB = z.b();
                    Collection collection = (List) this.popupConfigTransformer.transform(homeConfigData);
                    if (collection == null) {
                        collection = EmptyList.f87280a;
                    }
                    listBuilderB.addAll(collection);
                    List<Card> config_info = homeConfigData.getPageConfig().getConfig_info();
                    if (!(config_info instanceof Collection) || !config_info.isEmpty()) {
                        Iterator<T> it = config_info.iterator();
                        while (it.hasNext()) {
                            AnyMessage card = ((Card) it.next()).getCard();
                            if ((card != null ? (FtueConfig) card.unpackOrNull(FtueConfig.ADAPTER) : null) != null) {
                                Collection collection2 = (List) this.ftuePageConfigTransformer.transform(homeConfigData);
                                if (collection2 == null) {
                                    collection2 = EmptyList.f87280a;
                                }
                                listBuilderB.addAll(collection2);
                            }
                        }
                    }
                    return z.a(listBuilderB);
                }
                return EmptyList.f87280a;
            case 365055566:
                if (str2.equals(FOOTER_LAYOUT)) {
                    return z.c(this.footerLayoutConfigTransformer.transform(homeConfigData));
                }
                return EmptyList.f87280a;
            case 471476151:
                if (str2.equals(IM_STRESS_COMMS)) {
                    List list12 = (List) this.stressCommConfigTransformer.transform(homeConfigData);
                    return list12 == null ? EmptyList.f87280a : list12;
                }
                return EmptyList.f87280a;
            case 1049537952:
                break;
            case 1063420869:
                if (str2.equals(THEME_DROP)) {
                    List list13 = (List) this.themeDropConfigTransformer.transform(homeConfigData);
                    return list13 == null ? EmptyList.f87280a : list13;
                }
                return EmptyList.f87280a;
            case 1162389383:
                break;
            case 1346203172:
                break;
            case 1693999651:
                if (str2.equals(ORDER_STATUS)) {
                    List<ListingCardEntity> listB = this.staticLayoutConfigTransformer.transform(homeConfigData).b();
                    ArrayList arrayList = new ArrayList(b0.q(listB, 10));
                    for (ListingCardEntity listingCardEntityCopy$default : listB) {
                        if (listingCardEntityCopy$default instanceof GridEntity) {
                            GridEntity gridEntity = (GridEntity) listingCardEntityCopy$default;
                            listingCardEntityCopy$default = GridEntity.copy$default(gridEntity, null, ORDER_STATUS, null, null, null, false, null, null, null, 509, null);
                            listingCardEntityCopy$default.setAnalyticsData(gridEntity.getAnalyticsData());
                            listingCardEntityCopy$default.setContextMetadata(gridEntity.getContextMetadata());
                            listingCardEntityCopy$default.setMenuVisitable(gridEntity.getIsMenuVisitable());
                            listingCardEntityCopy$default.setCurrentPageTab(gridEntity.getCurrentPageTab());
                        }
                        arrayList.add(listingCardEntityCopy$default);
                    }
                    return z.c(new in.swiggy.android.tejas.feature.home.transformers.g(arrayList));
                }
                return EmptyList.f87280a;
            case 1866478107:
                if (str2.equals(STATIC_LAYOUT)) {
                    return z.c(this.staticLayoutConfigTransformer.transform(homeConfigData));
                }
                return EmptyList.f87280a;
            case 1906940236:
                break;
            case 1928782148:
                if (str2.equals(SPLASH_SCREEN)) {
                    List list14 = (List) this.splashConfigTransformer.transform(homeConfigData);
                    return list14 == null ? EmptyList.f87280a : list14;
                }
                return EmptyList.f87280a;
            case 2111963917:
                if (str2.equals(FULL_SCREEN_OVERLAY)) {
                    List list15 = (List) this.dynamicHeaderConfigTransformer.transform(homeConfigData);
                    if (list15 == null) {
                        return EmptyList.f87280a;
                    }
                    List<in.swiggy.android.tejas.feature.home.model.pageconfig.a> list16 = list15;
                    ArrayList arrayList2 = new ArrayList(b0.q(list16, 10));
                    for (in.swiggy.android.tejas.feature.home.model.pageconfig.a aVar : list16) {
                        arrayList2.add(new in.swiggy.android.tejas.feature.home.model.pageconfig.c(aVar.b(), aVar.c()));
                    }
                    return arrayList2;
                }
                return EmptyList.f87280a;
            case 2127025805:
                if (str2.equals(HEADER)) {
                    List list17 = (List) this.pageHeaderConfigTransformer.transform(homeConfigData);
                    return list17 == null ? EmptyList.f87280a : list17;
                }
                return EmptyList.f87280a;
            default:
                return EmptyList.f87280a;
        }
    }
}
