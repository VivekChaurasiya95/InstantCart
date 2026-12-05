package in.swiggy.android.widget.image.compose.factory;

import com.facebook.appevents.j;
import in.swiggy.android.cappingsdk.b;
import in.swiggy.android.commonapp.search.compose.result.t;
import in.swiggy.android.commons.featureFlags.IFeatureFlags;
import in.swiggy.android.commons.utils.contextservice.c;
import in.swiggy.android.commons.utils.imageutil.BusinessLine;
import in.swiggy.android.listingkit.interfaces.x;
import in.swiggy.android.mxn_common.helpers.d;
import in.swiggy.android.tejas.commons.feature.listing.metadata.model.RequestContextMetadata;
import in.swiggy.android.tejas.commons.feature.listing.relevance.model.Relevance;
import in.swiggy.android.tejas.commons.feature.listing.relevance.model.RelevanceType;
import in.swiggy.android.tejas.commons.home.model.AutoscrollConfig;
import in.swiggy.android.tejas.commons.listing.analytics.model.AnalyticsData;
import in.swiggy.android.tejas.commons.listing.grid.model.CardGrid;
import in.swiggy.android.tejas.commons.listing.grid.model.CornerRadius;
import in.swiggy.android.tejas.commons.listing.grid.model.GridEntity;
import in.swiggy.android.tejas.commons.listing.grid.model.GridImageItem;
import in.swiggy.android.tejas.commons.listing.grid.model.GridImageSection;
import in.swiggy.android.tejas.commons.listing.grid.model.GridItemOrdering;
import in.swiggy.android.tejas.commons.listing.grid.model.GridMediaSection;
import in.swiggy.android.tejas.commons.listing.grid.model.GridWidgetItem;
import in.swiggy.android.tejas.commons.listing.grid.model.ItemStyle;
import in.swiggy.android.tejas.feature.listing.v;
import in.swiggy.android.widget.compose.kit.b2;
import in.swiggy.android.widget.compose.kit.h;
import in.swiggy.android.widget.compose.kit.m;
import in.swiggy.android.widget.compose.kit.n;
import in.swiggy.android.widget.compose.kit.o;
import in.swiggy.android.widget.compose.kit.q;
import in.swiggy.android.widget.compose.kit.w1;
import in.swiggy.android.widget.image.compose.e;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.collections.p0;
import kotlin.jvm.functions.Function0;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: classes8.dex */
public final class a implements n {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final b2 f73558a;
    public final String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final in.swiggy.android.analytics.interfaces.a f73559c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final b f73560d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final d f73561e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final IFeatureFlags f73562f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final x f73563g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final c f73564h;

    public a(b2 b2Var, String str, in.swiggy.android.analytics.interfaces.a aVar, b bVar, d dVar, IFeatureFlags iFeatureFlags, t tVar, c cVar) {
        b2Var.getClass();
        str.getClass();
        aVar.getClass();
        bVar.getClass();
        dVar.getClass();
        iFeatureFlags.getClass();
        cVar.getClass();
        this.f73558a = b2Var;
        this.b = str;
        this.f73559c = aVar;
        this.f73560d = bVar;
        this.f73561e = dVar;
        this.f73562f = iFeatureFlags;
        this.f73563g = tVar;
        this.f73564h = cVar;
    }

    @Override // in.swiggy.android.widget.compose.kit.n
    public final boolean a(Object obj) {
        obj.getClass();
        return obj instanceof GridImageItem;
    }

    /* JADX WARN: Code duplicated, block: B:65:0x0176  */
    @Override // in.swiggy.android.widget.compose.kit.n
    public final o b(Object obj, in.swiggy.android.widget.griddishfirst.view.di.a aVar, in.swiggy.android.widget.griddishfirst.view.di.a aVar2, q qVar) {
        String requestId;
        w1 w1Var;
        ItemStyle style;
        CornerRadius cornerRadius;
        AutoscrollConfig autoscrollConfig;
        obj.getClass();
        m mVar = qVar.f69942a;
        CardGrid data = mVar.b.getData();
        GridEntity gridEntity = mVar.b;
        Map map = mVar.f69927c;
        RequestContextMetadata contextMetadata = gridEntity.getContextMetadata();
        int rows = data.getLayout().getRows();
        int columns = data.getLayout().getColumns();
        h hVar = mVar.f69926a;
        String str = hVar.f69878c;
        if (StringsKt.T(str)) {
            str = this.b;
        }
        String str2 = str;
        String id = data.getId();
        int i2 = qVar.b;
        LinkedHashMap linkedHashMapS = p0.s(map);
        boolean z = !(columns == 1 && rows == 1) && j.O(this.f73562f.getValue("enable_scaling_in_mxn"), j.O(v.DISABLE_PARALLEL_TRANSFORMATION_DEFAULT, false));
        GridWidgetItem widgetItem = data.getWidgetItem();
        GridImageSection gridImageSection = widgetItem instanceof GridImageSection ? (GridImageSection) widgetItem : null;
        boolean z2 = gridImageSection != null && (autoscrollConfig = data.getLayout().getAutoscrollConfig()) != null && autoscrollConfig.isEnabled() && gridImageSection.getInfo().size() > 1 && ((Boolean) ((in.swiggy.android.commons.utils.contextservice.b) this.f73564h).f31957j.getF87262a()).booleanValue();
        int i3 = map.containsKey(in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.CLUSTER_WIDGET_ID) ? 0 : hVar.f69877a;
        GridImageItem gridImageItem = (GridImageItem) obj;
        BusinessLine businessLine = hVar.f69886k;
        if (businessLine == BusinessLine.Instamart) {
            AnalyticsData analytics = gridImageItem.getAnalytics();
            in.swiggy.android.dovoucher.di.a.C(linkedHashMapS, analytics != null ? analytics.getExtraData() : null, businessLine, i2, columns, rows, GridItemOrdering.COLUMN_WISE, hVar.f69882g);
        }
        String strA = coil3.svg.internal.a.A(new in.swiggy.android.listingkit.utils.d(gridImageItem.getEntityType(), gridImageItem.getFrequencyCappingEnabled(), gridImageItem.getId(), str2, id));
        String strG = androidx.compose.ui.unit.a.g();
        if (contextMetadata == null || (requestId = contextMetadata.getRequestId()) == null) {
            requestId = "null";
        }
        boolean z3 = hVar.f69879d;
        BusinessLine businessLine2 = hVar.f69886k;
        GridItemOrdering itemOrdering = data.getLayout().getItemOrdering();
        Function0 function0 = hVar.f69882g;
        Function0 function1 = hVar.f69887l;
        Map map2 = hVar.f69888m;
        GridWidgetItem widgetItem2 = data.getWidgetItem();
        int i4 = i3;
        GridMediaSection gridMediaSection = widgetItem2 instanceof GridMediaSection ? (GridMediaSection) widgetItem2 : null;
        in.swiggy.android.widget.image.compose.c cVar = (gridMediaSection == null || (style = gridMediaSection.getStyle()) == null || (cornerRadius = style.getCornerRadius()) == null) ? null : new in.swiggy.android.widget.image.compose.c(cornerRadius.getTopLeft(), cornerRadius.getTopRight(), cornerRadius.getBottomLeft(), cornerRadius.getBottomRight());
        Relevance relevance = mVar.b.getRelevance();
        if (relevance == null) {
            w1Var = null;
        } else {
            if (relevance.getType() != RelevanceType.HYBRID_RESTAURANTS_WIDGET) {
                relevance = null;
            }
            if (relevance != null) {
                String str3 = hVar.f69883h;
                String link = gridImageItem.getAction().getLink();
                if (link == null) {
                    link = "";
                }
                w1Var = new w1(str3, link, relevance.getSectionId(), null);
            } else {
                w1Var = null;
            }
        }
        return new e(gridImageItem, aVar, aVar2, z, this.f73558a, str2, this.f73559c, i4, i2, strA, id, requestId, strG, linkedHashMapS, z3, businessLine2, rows, columns, itemOrdering, function0, this.f73560d, this.f73561e, this.f73562f, this.f73563g, function1, null, w1Var, map2, z2, cVar);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public a(b2 b2Var, String str, in.swiggy.android.analytics.interfaces.a aVar, b bVar, d dVar, IFeatureFlags iFeatureFlags, c cVar) {
        this(b2Var, str, aVar, bVar, dVar, iFeatureFlags, null, cVar);
        b2Var.getClass();
        str.getClass();
        aVar.getClass();
        bVar.getClass();
        dVar.getClass();
        iFeatureFlags.getClass();
        cVar.getClass();
    }
}
