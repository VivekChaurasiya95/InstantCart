package in.swiggy.android.widget.masthead.compose.factory;

import com.google.mlkit.vision.barcode.common.Barcode;
import in.swiggy.android.tejas.commons.feature.listing.metadata.model.RequestContextMetadata;
import in.swiggy.android.tejas.commons.listing.grid.model.CardGrid;
import in.swiggy.android.tejas.commons.listing.grid.model.ContainerStyle;
import in.swiggy.android.tejas.commons.listing.grid.model.GridEntity;
import in.swiggy.android.tejas.commons.listing.grid.model.GridLayout;
import in.swiggy.android.tejas.commons.listing.grid.model.ThemeInfo;
import in.swiggy.android.tejas.commons.listing.grid.model.WidgetTheme;
import in.swiggy.android.widget.compose.kit.c2;
import in.swiggy.android.widget.compose.kit.f;
import in.swiggy.android.widget.compose.kit.f0;
import in.swiggy.android.widget.compose.kit.g0;
import in.swiggy.android.widget.compose.kit.h;
import in.swiggy.android.widget.compose.kit.h0;
import in.swiggy.android.widget.compose.kit.o;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.q;
import kotlin.text.StringsKt;
import kotlinx.coroutines.flow.e0;
import kotlinx.coroutines.flow.i;
import kotlinx.coroutines.flow.p0;

/* JADX INFO: loaded from: classes8.dex */
public final class a extends o {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final e0 f74846a;
    public final h0 b;

    /* JADX WARN: Code duplicated, block: B:12:0x0045  */
    public a(in.swiggy.android.tejas.feature.listing.mastheadsearch.model.a aVar, dagger.a aVar2, h hVar) {
        String requestId;
        h0 h0VarC;
        aVar.getClass();
        aVar2.getClass();
        Object data = aVar.a().getData();
        data.getClass();
        in.swiggy.android.tejas.feature.listing.mastheadsearch.model.c cVar = (in.swiggy.android.tejas.feature.listing.mastheadsearch.model.c) data;
        GridEntity gridEntityC = cVar.c();
        WidgetTheme widgetTheme = gridEntityC.getData().getLayout().getWidgetTheme();
        if (widgetTheme != null) {
            String backgroundColor = gridEntityC.getData().getLayout().getBackgroundColor();
            if (backgroundColor != null) {
                backgroundColor = StringsKt.T(backgroundColor) ? null : backgroundColor;
                backgroundColor = backgroundColor == null ? "#00000000" : backgroundColor;
            }
            CardGrid data2 = gridEntityC.getData();
            GridLayout layout = gridEntityC.getData().getLayout();
            ThemeInfo themeInfoCopy$default = ThemeInfo.copy$default(widgetTheme.getDefaultMode(), backgroundColor, null, 2, null);
            ThemeInfo darkMode = widgetTheme.getDarkMode();
            GridEntity gridEntityCopy$default = GridEntity.copy$default(gridEntityC, data2.copy((16382 & 1) != 0 ? data2.header : null, (16382 & 2) != 0 ? data2.layout : GridLayout.copy$default(layout, 0, 0, false, false, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, null, null, ContainerStyle.copy$default(gridEntityC.getData().getLayout().getContainerStyle(), null, backgroundColor, null, null, null, null, null, null, null, 509, null), null, false, null, null, null, null, widgetTheme.copy(themeInfoCopy$default, ThemeInfo.copy$default(darkMode == null ? widgetTheme.getDefaultMode() : darkMode, backgroundColor, null, 2, null)), null, null, null, null, null, null, null, null, 16744191, null), (16382 & 4) != 0 ? data2.widgetItem : null, (16382 & 8) != 0 ? data2.id : null, (16382 & 16) != 0 ? data2.footer : null, (16382 & 32) != 0 ? data2.type : null, (16382 & 64) != 0 ? data2.isMenuVisitable : false, (16382 & 128) != 0 ? data2.analytics : null, (16382 & 256) != 0 ? data2.animationConfig : null, (16382 & 512) != 0 ? data2.shouldUsePercTracker : false, (16382 & 1024) != 0 ? data2.isFrequencyCappingEnabled : false, (16382 & Barcode.FORMAT_PDF417) != 0 ? data2.entityType : null, (16382 & 4096) != 0 ? data2.frequencyCapping : null, (16382 & 8192) != 0 ? data2.entityId : null), null, null, null, null, false, null, null, null, 510, null);
            gridEntityCopy$default.setAnalyticsData(gridEntityC.getAnalyticsData());
            gridEntityCopy$default.setContextMetadata(gridEntityC.getContextMetadata());
            gridEntityCopy$default.setMenuVisitable(gridEntityC.getIsMenuVisitable());
            gridEntityCopy$default.setCurrentPageTab(gridEntityC.getCurrentPageTab());
            gridEntityCopy$default.setRelevance(gridEntityC.getRelevance());
            gridEntityC = gridEntityCopy$default;
        }
        HashMap map = new HashMap();
        in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a aVar3 = in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.INSTANCE;
        RequestContextMetadata contextMetadata = aVar.getContextMetadata();
        if (contextMetadata == null || (requestId = contextMetadata.getRequestId()) == null) {
            RequestContextMetadata contextMetadata2 = cVar.c().getContextMetadata();
            requestId = contextMetadata2 != null ? contextMetadata2.getRequestId() : "null";
        }
        String widgetId = (StringsKt.T(aVar.getWidgetId()) || Intrinsics.e(aVar.getWidgetId(), "null")) ? cVar.c().getWidgetId() : aVar.getWidgetId();
        aVar3.getClass();
        map.putAll(in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.c(requestId, widgetId));
        h hVarA = h.a(hVar, 1, 1, null, false, null, map, null, null, null, null, null, null, 33554396);
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        Object obj = aVar2.get();
        obj.getClass();
        for (f fVar : (Iterable) obj) {
            for (kotlin.reflect.c cVar2 : fVar.a()) {
                Object arrayList = linkedHashMap.get(cVar2);
                if (arrayList == null) {
                    arrayList = new ArrayList();
                    linkedHashMap.put(cVar2, arrayList);
                }
                ((List) arrayList).add(fVar);
            }
        }
        List list = (List) linkedHashMap.get(q.a(GridEntity.class));
        if (list == null) {
            h0VarC = null;
            break;
        }
        Iterator it = list.iterator();
        do {
            if (!it.hasNext()) {
                h0VarC = null;
                break;
            }
            h0VarC = ((f) it.next()).c(gridEntityC, hVarA);
        } while (h0VarC == null);
        this.b = h0VarC;
        String widgetId2 = cVar.c().getWidgetId();
        RequestContextMetadata contextMetadata3 = cVar.c().getContextMetadata();
        String requestId2 = contextMetadata3 != null ? contextMetadata3.getRequestId() : null;
        String str = widgetId2 + (requestId2 == null ? "" : requestId2);
        h0VarC.getClass();
        this.f74846a = i.d(i.a(new in.swiggy.android.widget.masthead.compose.b((c2) h0VarC.f69889a.getValue(), str)));
    }

    @Override // in.swiggy.android.widget.compose.kit.o
    public final void a() {
        g0 g0Var;
        h0 h0Var = this.b;
        if (h0Var == null || (g0Var = h0Var.v) == null) {
            return;
        }
        g0Var.invoke();
    }

    @Override // in.swiggy.android.widget.compose.kit.o
    public final p0 b() {
        return this.f74846a;
    }

    @Override // in.swiggy.android.widget.compose.kit.o
    public final void c(in.swiggy.android.widget.compose.kit.b bVar) {
        f0 f0Var;
        bVar.getClass();
        h0 h0Var = this.b;
        if (h0Var == null || (f0Var = h0Var.t) == null) {
            return;
        }
        f0Var.invoke(bVar);
    }

    @Override // in.swiggy.android.widget.compose.kit.o
    public final void n() {
    }
}
