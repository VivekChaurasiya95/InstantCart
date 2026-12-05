package in.swiggy.android.widget.menu.header.compose.factory;

import androidx.work.impl.model.p;
import in.swiggy.android.commons.utils.imageutil.BusinessLine;
import in.swiggy.android.commonsui.utils.ThemeCategories;
import in.swiggy.android.dls.theme.ThemeType;
import in.swiggy.android.tejas.commons.feature.listing.metadata.model.RequestContextMetadata;
import in.swiggy.android.tejas.commons.listing.analytics.model.AnalyticsData;
import in.swiggy.android.tejas.commons.oldapi.models.menu.BadgePosition;
import in.swiggy.android.widget.menu.header.compose.kit.MenuHeaderBadgePosition;
import in.swiggy.android.widget.menu.header.compose.kit.c1;
import in.swiggy.android.widget.menu.header.compose.kit.z0;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.b0;
import kotlin.collections.p0;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlinx.coroutines.d0;

/* JADX INFO: loaded from: classes8.dex */
public final /* synthetic */ class b implements Function0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f75407a;
    public final /* synthetic */ f b;

    public /* synthetic */ b(f fVar, int i2) {
        this.f75407a = i2;
        this.b = fVar;
    }

    /* JADX WARN: Code duplicated, block: B:73:0x01b0  */
    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        Pair pair;
        ThemeType themeType;
        Map<String, String> extraData;
        int i2 = this.f75407a;
        f fVar = this.b;
        switch (i2) {
            case 0:
                List<in.swiggy.android.tejas.commons.oldapi.models.menu.d> list = fVar.u.widgetBadges;
                List<in.swiggy.android.tejas.commons.oldapi.models.menu.d> list2 = list;
                if (list2 == null || list2.isEmpty()) {
                    return p0.c();
                }
                Map mapG = p0.g(new Pair(MenuHeaderBadgePosition.TOP_RIGHT_CORNER, BadgePosition.BADGE_POSITION_MENU_RX_HEADER_TOP_RIGHT_CORNER_TOING), new Pair(MenuHeaderBadgePosition.ABOVE_RX_NAME, BadgePosition.BADGE_POSITION_MENU_RX_HEADER_ABOVE_RX_NAME_TOING));
                ArrayList arrayList = new ArrayList();
                for (Map.Entry entry : mapG.entrySet()) {
                    MenuHeaderBadgePosition menuHeaderBadgePosition = (MenuHeaderBadgePosition) entry.getKey();
                    BadgePosition badgePosition = (BadgePosition) entry.getValue();
                    ArrayList arrayList2 = new ArrayList();
                    for (Object obj : list) {
                        if (((in.swiggy.android.tejas.commons.oldapi.models.menu.d) obj).b() == badgePosition) {
                            arrayList2.add(obj);
                        }
                    }
                    ArrayList arrayList3 = new ArrayList(b0.q(arrayList2, 10));
                    Iterator it = arrayList2.iterator();
                    while (it.hasNext()) {
                        arrayList3.add(((in.swiggy.android.tejas.commons.oldapi.models.menu.d) it.next()).a());
                    }
                    List list3 = (List) CollectionsKt.firstOrNull(arrayList3);
                    if (list3 == null) {
                        pair = null;
                    } else {
                        if (list3.isEmpty()) {
                            list3 = null;
                        }
                        if (list3 != null) {
                            List<in.swiggy.android.tejas.commons.oldapi.models.menu.e> list4 = list3;
                            ArrayList arrayList4 = new ArrayList(b0.q(list4, 10));
                            for (in.swiggy.android.tejas.commons.oldapi.models.menu.e eVar : list4) {
                                in.swiggy.android.widget.compose.kit.h hVar = fVar.f75422d;
                                boolean z = hVar.f69879d;
                                ThemeCategories themeCategories = hVar.r;
                                BusinessLine businessLine = hVar.f69886k;
                                themeCategories.getClass();
                                businessLine.getClass();
                                if (themeCategories == ThemeCategories.THEME_GOURMET) {
                                    themeType = ThemeType.GOURMET_DARK;
                                } else if (themeCategories == ThemeCategories.THEME_DINEOUT_DARK) {
                                    themeType = ThemeType.DINEOUT_DARK;
                                } else if (businessLine == BusinessLine.Dineout) {
                                    themeType = z ? ThemeType.DINEOUT_DARK : ThemeType.DINEOUT_LIGHT;
                                } else if (z) {
                                    themeType = ThemeType.DARK;
                                } else {
                                    if (z) {
                                        p.j();
                                        return null;
                                    }
                                    themeType = ThemeType.LIGHT;
                                }
                                final in.swiggy.android.widget.dynamic.widget.compose.factory.i iVarA = fVar.r.a(eVar.b(), themeType);
                                arrayList4.add(new in.swiggy.android.widget.dynamic.widget.compose.kit.a(eVar.c(), iVarA.p, new MenuHeaderComposeViewModel$resolveHeaderBadgeSlots$1$1$1(1, iVarA, in.swiggy.android.widget.dynamic.widget.compose.factory.i.class, "getViewContext", "getViewContext(Lcom/swiggy/android/dw/renderer/compose/utils/res/ImageLoader;)Lcom/swiggy/android/dw/renderer/compose/ViewContext;", 0), eVar.b().getTemplatingConfig(), new Function1() { // from class: in.swiggy.android.widget.menu.header.compose.factory.a
                                    @Override // kotlin.jvm.functions.Function1
                                    public final Object invoke(Object obj2) {
                                        d0 d0Var = (d0) obj2;
                                        d0Var.getClass();
                                        iVarA.e(d0Var);
                                        return Unit.f87273a;
                                    }
                                }));
                            }
                            pair = new Pair(menuHeaderBadgePosition, new in.swiggy.android.widget.dynamic.widget.compose.kit.c(arrayList4, null, false));
                        } else {
                            pair = null;
                        }
                    }
                    if (pair != null) {
                        arrayList.add(pair);
                    }
                }
                return p0.n(arrayList);
            case 1:
                fVar.f75422d.p.invoke(new c1(fVar.u));
                return Unit.f87273a;
            case 2:
                fVar.f75422d.p.invoke(z0.f75618a);
                return Unit.f87273a;
            case 3:
                in.swiggy.android.tejas.feature.menu.header.model.f fVar2 = fVar.f75420a;
                AnalyticsData analyticsData = fVar2.getAnalyticsData();
                if (analyticsData != null && (extraData = analyticsData.getExtraData()) != null) {
                    return extraData;
                }
                in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a aVar = in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.INSTANCE;
                RequestContextMetadata contextMetadata = fVar2.getContextMetadata();
                String requestId = contextMetadata != null ? contextMetadata.getRequestId() : null;
                String widgetId = fVar2.getWidgetId();
                aVar.getClass();
                return in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.c(requestId, widgetId);
            default:
                if (!fVar.b) {
                    return fVar.i();
                }
                AnalyticsData analyticsData2 = fVar.f75420a.getAnalyticsData();
                Map<String, String> extraData2 = analyticsData2 != null ? analyticsData2.getExtraData() : null;
                return extraData2 == null ? p0.c() : extraData2;
        }
    }
}
