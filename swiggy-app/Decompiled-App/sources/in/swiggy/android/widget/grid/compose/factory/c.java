package in.swiggy.android.widget.grid.compose.factory;

import androidx.transition.o;
import com.google.common.collect.ImmutableSet;
import in.swiggy.android.listingkit.interfaces.e;
import in.swiggy.android.perfmetrics.l;
import in.swiggy.android.tejas.commons.feature.listing.ListingCardEntity;
import in.swiggy.android.tejas.commons.listing.analytics.model.AnalyticsData;
import in.swiggy.android.tejas.commons.listing.grid.model.GridDishFirstSection;
import in.swiggy.android.tejas.commons.listing.grid.model.GridEntity;
import in.swiggy.android.tejas.commons.listing.grid.model.GridWidgetItem;
import in.swiggy.android.widget.compose.kit.b0;
import in.swiggy.android.widget.compose.kit.b2;
import in.swiggy.android.widget.compose.kit.c2;
import in.swiggy.android.widget.compose.kit.f;
import in.swiggy.android.widget.compose.kit.h;
import in.swiggy.android.widget.compose.kit.h0;
import in.swiggy.android.widget.compose.kit.v;
import in.swiggy.android.widget.grid.compose.i1;
import in.swiggy.android.widget.grid.compose.w;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;
import kotlin.Pair;
import kotlin.collections.CollectionsKt;
import kotlin.collections.builders.ListBuilder;
import kotlin.collections.p0;
import kotlin.collections.x;
import kotlin.collections.x0;
import kotlin.collections.y0;
import kotlin.collections.z;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.q;
import kotlin.text.StringsKt;
import kotlinx.coroutines.flow.e0;

/* JADX INFO: loaded from: classes8.dex */
public final class c implements f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Set f71588a;
    public final e b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final in.swiggy.android.analytics.interfaces.a f71589c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f71590d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final in.swiggy.android.widget.commons.relevance.b f71591e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final l f71592f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final b2 f71593g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final in.swiggy.android.analytics.newrelic.b f71594h;

    public c(ImmutableSet immutableSet, e eVar, in.swiggy.android.analytics.interfaces.a aVar, String str, in.swiggy.android.widget.commons.relevance.b bVar, l lVar, b2 b2Var, in.swiggy.android.analytics.newrelic.b bVar2) {
        immutableSet.getClass();
        eVar.getClass();
        aVar.getClass();
        str.getClass();
        bVar.getClass();
        b2Var.getClass();
        bVar2.getClass();
        this.f71588a = immutableSet;
        this.b = eVar;
        this.f71589c = aVar;
        this.f71590d = str;
        this.f71591e = bVar;
        this.f71592f = lVar;
        this.f71593g = b2Var;
        this.f71594h = bVar2;
    }

    @Override // in.swiggy.android.widget.compose.kit.f
    public final Set a() {
        return x0.b(q.a(GridEntity.class));
    }

    /* JADX WARN: Code duplicated, block: B:24:0x004e  */
    @Override // in.swiggy.android.widget.compose.kit.f
    public final h0 c(ListingCardEntity listingCardEntity, h hVar) {
        int menuCategoryCount;
        listingCardEntity.getClass();
        GridEntity gridEntity = listingCardEntity instanceof GridEntity ? (GridEntity) listingCardEntity : null;
        if (gridEntity == null) {
            return null;
        }
        e eVar = this.b;
        in.swiggy.android.mxn.analytics.c cVar = eVar instanceof in.swiggy.android.mxn.analytics.c ? (in.swiggy.android.mxn.analytics.c) eVar : null;
        if (cVar != null) {
            cVar.b = (ArrayList) hVar.f69882g.invoke();
        }
        GridWidgetItem widgetItem = gridEntity.getData().getWidgetItem();
        GridDishFirstSection gridDishFirstSection = widgetItem instanceof GridDishFirstSection ? (GridDishFirstSection) widgetItem : null;
        if (gridDishFirstSection == null) {
            menuCategoryCount = hVar.f69877a;
        } else {
            GridDishFirstSection gridDishFirstSection2 = gridDishFirstSection.getSource() == GridDishFirstSection.Source.CATEGORY ? gridDishFirstSection : null;
            if (gridDishFirstSection2 != null) {
                menuCategoryCount = gridDishFirstSection2.getMenuCategoryCount();
            } else {
                menuCategoryCount = hVar.f69877a;
            }
        }
        AnalyticsData analyticsDataG = o.G((AnalyticsData) eVar.a(menuCategoryCount, gridEntity), gridEntity, this.f71590d, hVar.f69881f);
        Map map = hVar.f69885j;
        if (!map.isEmpty()) {
            Map<String, String> extraData = analyticsDataG.getExtraData();
            if (extraData == null) {
                extraData = p0.c();
            }
            LinkedHashMap linkedHashMap = new LinkedHashMap(extraData);
            linkedHashMap.remove(in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.REQUEST_ID);
            linkedHashMap.remove(in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.WIDGET_ID);
            linkedHashMap.putAll(map);
            analyticsDataG = AnalyticsData.copy$default(analyticsDataG, null, null, null, null, null, null, null, linkedHashMap, 127, null);
        }
        return e(gridEntity, hVar, analyticsDataG, this.f71588a);
    }

    /* JADX WARN: Code duplicated, block: B:19:0x003e  */
    public final h0 e(GridEntity gridEntity, h hVar, AnalyticsData analyticsData, Set set) {
        int menuCategoryCount;
        w wVar;
        Function0 gridComposeWidgetFactory$createItemSlot$onImpression$1;
        String str;
        set.getClass();
        String str2 = hVar.f69878c;
        if (StringsKt.T(str2)) {
            str2 = null;
        }
        if (str2 == null) {
            str2 = this.f71590d;
        }
        String str3 = str2;
        GridWidgetItem widgetItem = gridEntity.getData().getWidgetItem();
        GridDishFirstSection gridDishFirstSection = widgetItem instanceof GridDishFirstSection ? (GridDishFirstSection) widgetItem : null;
        if (gridDishFirstSection == null) {
            menuCategoryCount = hVar.f69877a;
        } else {
            GridDishFirstSection gridDishFirstSection2 = gridDishFirstSection.getSource() == GridDishFirstSection.Source.CATEGORY ? gridDishFirstSection : null;
            if (gridDishFirstSection2 != null) {
                menuCategoryCount = gridDishFirstSection2.getMenuCategoryCount();
            } else {
                menuCategoryCount = hVar.f69877a;
            }
        }
        int i2 = menuCategoryCount + 1;
        h hVarA = h.a(hVar, menuCategoryCount, i2, null, false, null, null, null, null, null, null, null, null, 33554428);
        AnalyticsData analyticsDataG = o.G(analyticsData, gridEntity, str3, hVarA.f69881f);
        if (!str3.equals("DoDigitalMenu")) {
            Map<String, String> extraData = analyticsDataG.getExtraData();
            if (extraData == null) {
                extraData = p0.c();
            }
            Pair pair = new Pair(in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.POSITION, String.valueOf(i2));
            Pair pair2 = new Pair("vposw", String.valueOf(i2));
            in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a aVar = in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.INSTANCE;
            ArrayList arrayList = (ArrayList) hVar.f69882g.invoke();
            aVar.getClass();
            analyticsDataG = analyticsDataG.copyWithExtraParams(p0.k(extraData, p0.g(pair, pair2, new Pair(in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.PARAM_PARENT_DATA_KEY, in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.n(arrayList)))));
        }
        w wVar2 = new w(analyticsDataG, gridEntity, set, this.f71589c, menuCategoryCount, hVarA, this.f71594h, str3, this.f71591e, this.f71592f, this.f71593g);
        e0 e0Var = wVar2.p;
        Object value = e0Var.f87960a.getValue();
        value.getClass();
        if (((i1) value).f71620d.isEmpty()) {
            wVar2.a();
            return null;
        }
        if (gridDishFirstSection == null || gridDishFirstSection.getSource() != GridDishFirstSection.Source.CATEGORY || gridDishFirstSection.getShouldSendWidgetImpression()) {
            wVar = wVar2;
            gridComposeWidgetFactory$createItemSlot$onImpression$1 = new GridComposeWidgetFactory$createItemSlot$onImpression$1(0, wVar, w.class, "onImpression", "onImpression()V", 0);
        } else {
            gridComposeWidgetFactory$createItemSlot$onImpression$1 = new in.swiggy.android.widget.dish.compose.kit.q(6);
            wVar = wVar2;
        }
        GridComposeWidgetFactory$createItemSlot$1 gridComposeWidgetFactory$createItemSlot$1 = new GridComposeWidgetFactory$createItemSlot$1(1, wVar, w.class, "onItemClick", "onItemClick(Lin/swiggy/android/widget/compose/kit/ClickAction;)V", 0);
        GridComposeWidgetFactory$createItemSlot$2 gridComposeWidgetFactory$createItemSlot$2 = new GridComposeWidgetFactory$createItemSlot$2(0, wVar, w.class, "dispose", "dispose()V", 0);
        v vVar = new v(0.3f, null, 5);
        String widgetId = gridEntity.getWidgetId();
        String id = gridEntity.getData().getId();
        String scrollAnchorId = gridEntity.getScrollAnchorId();
        if (scrollAnchorId == null) {
            scrollAnchorId = "";
        }
        Set setU = x.U(new String[]{widgetId, id, scrollAnchorId});
        ArrayList arrayList2 = new ArrayList();
        for (Object obj : setU) {
            if (!StringsKt.T((String) obj)) {
                arrayList2.add(obj);
            }
        }
        Set setI0 = CollectionsKt.I0(arrayList2);
        ListBuilder listBuilderB = z.b();
        listBuilderB.add(new b0(((c2) e0Var.f87960a.getValue()).k(), 6, (Set) null));
        String widgetId2 = gridEntity.getWidgetId();
        String str4 = !StringsKt.T(widgetId2) ? widgetId2 : null;
        if (str4 != null) {
            listBuilderB.add(new b0(str4, 6, (Set) null));
        }
        String id2 = gridEntity.getData().getId();
        if (StringsKt.T(id2)) {
            id2 = null;
        }
        if (id2 != null) {
            listBuilderB.add(new b0(id2, 6, (Set) null));
        }
        String scrollAnchorId2 = gridEntity.getScrollAnchorId();
        if (scrollAnchorId2 != null) {
            if (StringsKt.T(scrollAnchorId2)) {
                scrollAnchorId2 = null;
            }
            if (scrollAnchorId2 != null) {
                listBuilderB.add(new b0(scrollAnchorId2, 6, (Set) null));
            }
        }
        if (gridDishFirstSection != null) {
            String scrollIdentifier = gridDishFirstSection.getScrollIdentifier();
            if (scrollIdentifier == null || StringsKt.T(scrollIdentifier)) {
                scrollIdentifier = null;
            }
            Set setE = y0.e(scrollIdentifier);
            if (setE.isEmpty()) {
                str = null;
            } else {
                str = null;
                listBuilderB.add(new b0((String) null, 5, setE));
            }
            Iterator<T> it = gridDishFirstSection.getItems().iterator();
            while (it.hasNext()) {
                String str5 = ((in.swiggy.android.tejas.commons.feature.dishfirst.a) it.next()).getMenuItem().getMenuItem().mId;
                if (str5 != null) {
                    if (StringsKt.T(str5)) {
                        str5 = str;
                    }
                    if (str5 != null) {
                        listBuilderB.add(new b0(str5, str5, setE));
                    }
                }
            }
        }
        return new h0(e0Var, gridComposeWidgetFactory$createItemSlot$1, gridComposeWidgetFactory$createItemSlot$onImpression$1, vVar, null, null, false, setI0, null, null, null, z.a(listBuilderB), gridComposeWidgetFactory$createItemSlot$2, null, null, null, 59248);
    }
}
