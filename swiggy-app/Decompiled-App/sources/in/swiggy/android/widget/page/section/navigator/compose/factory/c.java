package in.swiggy.android.widget.page.section.navigator.compose.factory;

import in.swiggy.android.accounts.components.ui.header.m;
import in.swiggy.android.dls.theme.ThemeColorMode;
import in.swiggy.android.listingkit.interfaces.e;
import in.swiggy.android.listingkit.interfaces.x;
import in.swiggy.android.tejas.commons.feature.dineout.pagesection.model.NavSection;
import in.swiggy.android.tejas.commons.feature.dineout.pagesection.model.PageSectionNavigatorData;
import in.swiggy.android.tejas.commons.feature.dineout.pagesection.model.PageSectionNavigatorEntity;
import in.swiggy.android.tejas.commons.feature.listing.ListingCardEntity;
import in.swiggy.android.tejas.commons.feature.listing.metadata.model.RequestContextMetadata;
import in.swiggy.android.tejas.commons.listing.analytics.model.AnalyticsData;
import in.swiggy.android.tejas.commons.listing.navigation.model.Tab;
import in.swiggy.android.tejas.commons.listing.navigation.model.TabEntity;
import in.swiggy.android.widget.compose.kit.f;
import in.swiggy.android.widget.compose.kit.h;
import in.swiggy.android.widget.compose.kit.h0;
import in.swiggy.android.widget.instamart.item.component.l0;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import kotlin.Result;
import kotlin.collections.CollectionsKt;
import kotlin.collections.x0;
import kotlin.jvm.internal.q;
import kotlin.k;
import kotlin.text.StringsKt;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes8.dex */
public final class c implements f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final e f76045a;
    public final in.swiggy.android.analytics.interfaces.a b;

    public c(in.swiggy.android.analytics.interfaces.a aVar, e eVar) {
        eVar.getClass();
        aVar.getClass();
        this.f76045a = eVar;
        this.b = aVar;
    }

    @Override // in.swiggy.android.widget.compose.kit.f
    public final Set a() {
        return x0.b(q.a(PageSectionNavigatorEntity.class));
    }

    /* JADX WARN: Code duplicated, block: B:47:0x00bc  */
    @Override // in.swiggy.android.widget.compose.kit.f
    public final h0 c(ListingCardEntity listingCardEntity, h hVar) {
        String str;
        String context;
        Object failure;
        TabEntity tabEntity;
        Tab data;
        int i2 = hVar.f69877a;
        listingCardEntity.getClass();
        PageSectionNavigatorEntity pageSectionNavigatorEntity = listingCardEntity instanceof PageSectionNavigatorEntity ? (PageSectionNavigatorEntity) listingCardEntity : null;
        if (pageSectionNavigatorEntity == null || pageSectionNavigatorEntity.getData().getNavSectionArrayList().isEmpty()) {
            return null;
        }
        NavSection navSection = (NavSection) CollectionsKt.firstOrNull(pageSectionNavigatorEntity.getData().getNavSectionArrayList());
        String id = (navSection == null || (tabEntity = navSection.getTabEntity()) == null || (data = tabEntity.getData()) == null) ? null : data.getId();
        if (id == null) {
            id = "";
        }
        RequestContextMetadata contextMetadata = pageSectionNavigatorEntity.getContextMetadata();
        String requestId = contextMetadata != null ? contextMetadata.getRequestId() : null;
        if (requestId == null) {
            requestId = "";
        }
        String strK = com.airbnb.lottie.compose.a.k(i2, "do_page_section_navigator_", "_", id, requestId);
        PageSectionNavigatorData data2 = pageSectionNavigatorEntity.getData();
        Iterator<T> it = pageSectionNavigatorEntity.getData().getNavSectionArrayList().iterator();
        do {
            if (!it.hasNext()) {
                str = null;
                break;
            }
            AnalyticsData analyticsData = ((NavSection) it.next()).getTabEntity().getAnalyticsData();
            if (analyticsData == null || (context = analyticsData.getContext()) == null) {
                str = null;
            } else {
                try {
                    k kVar = Result.b;
                    failure = new JSONObject(context).optString("rid");
                } catch (Throwable th) {
                    k kVar2 = Result.b;
                    failure = new Result.Failure(th);
                }
                if (failure instanceof Result.Failure) {
                    failure = null;
                }
                str = (String) failure;
                if (str == null || StringsKt.T(str)) {
                    str = null;
                }
            }
        } while (str == null);
        String str2 = str == null ? "" : str;
        AnalyticsData analyticsData2 = (AnalyticsData) this.f76045a.a(i2, pageSectionNavigatorEntity);
        int i3 = hVar.f69877a;
        ThemeColorMode themeColorMode = ThemeColorMode.Light;
        String screenName = analyticsData2 != null ? analyticsData2.getScreenName() : null;
        b bVar = new b(strK, data2, str2, this.b, analyticsData2, i3, themeColorMode, screenName == null ? "" : screenName, null, new defpackage.h(23));
        return new h0(bVar.f76044m, new PageSectionNavigatorComposeWidgetFactory$toItemSlots$1(1, bVar, b.class, "onAction", "onAction(Lin/swiggy/android/widget/compose/kit/ClickAction;)V", 0), new PageSectionNavigatorComposeWidgetFactory$toItemSlots$2(0, bVar, b.class, "onImpression", "onImpression()V", 0), null, null, null, false, null, null, null, null, null, null, null, null, null, 65528);
    }

    /* JADX WARN: Code duplicated, block: B:14:0x0043  */
    /* JADX WARN: Code duplicated, block: B:16:0x004b  */
    /* JADX WARN: Code duplicated, block: B:17:0x0050  */
    public final h0 e(PageSectionNavigatorEntity pageSectionNavigatorEntity, h hVar, x xVar, AnalyticsData analyticsData, m mVar) {
        AnalyticsData analyticsDataCopyWithExtraParams;
        RequestContextMetadata contextMetadata;
        String requestId;
        xVar.getClass();
        if (pageSectionNavigatorEntity.getData().getNavSectionArrayList().isEmpty()) {
            return null;
        }
        String id = ((NavSection) CollectionsKt.U(pageSectionNavigatorEntity.getData().getNavSectionArrayList())).getTabEntity().getData().getId();
        if (analyticsData != null) {
            Map<String, String> extraData = analyticsData.getExtraData();
            if (extraData == null) {
                in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a aVar = in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.INSTANCE;
                contextMetadata = pageSectionNavigatorEntity.getContextMetadata();
                if (contextMetadata != null) {
                    requestId = contextMetadata.getRequestId();
                } else {
                    requestId = null;
                }
                aVar.getClass();
                extraData = in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.c(requestId, null);
            } else {
                if (extraData.isEmpty()) {
                    extraData = null;
                }
                if (extraData == null) {
                    in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a aVar2 = in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.INSTANCE;
                    contextMetadata = pageSectionNavigatorEntity.getContextMetadata();
                    if (contextMetadata != null) {
                        requestId = contextMetadata.getRequestId();
                    } else {
                        requestId = null;
                    }
                    aVar2.getClass();
                    extraData = in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.c(requestId, null);
                }
            }
            analyticsDataCopyWithExtraParams = analyticsData.copyWithExtraParams(extraData);
        } else {
            analyticsDataCopyWithExtraParams = null;
        }
        int i2 = hVar.f69877a;
        RequestContextMetadata contextMetadata2 = pageSectionNavigatorEntity.getContextMetadata();
        String requestId2 = contextMetadata2 != null ? contextMetadata2.getRequestId() : null;
        if (requestId2 == null) {
            requestId2 = "";
        }
        b bVar = new b(com.airbnb.lottie.compose.a.k(i2, "do_page_section_navigator_", "_", id, requestId2), pageSectionNavigatorEntity.getData(), "", this.b, analyticsDataCopyWithExtraParams, hVar.f69877a, hVar.f69879d ? ThemeColorMode.Dark : ThemeColorMode.Light, hVar.f69878c, xVar, mVar);
        return new h0(bVar.f76044m, new PageSectionNavigatorComposeWidgetFactory$toSearchResultItemSlot$1(1, bVar, b.class, "onAction", "onAction(Lin/swiggy/android/widget/compose/kit/ClickAction;)V", 0), new l0(20), null, null, null, false, null, null, null, null, null, null, null, null, null, 65528);
    }
}
