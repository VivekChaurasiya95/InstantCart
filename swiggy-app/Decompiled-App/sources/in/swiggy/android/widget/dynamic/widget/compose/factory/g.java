package in.swiggy.android.widget.dynamic.widget.compose.factory;

import com.facebook.appevents.j;
import com.swiggy.android.dw.schema.model.v2.a1;
import com.swiggy.android.dw.schema.model.v2.m1;
import com.swiggy.android.dw.schema.properties.c6;
import in.swiggy.android.apputils.d0;
import in.swiggy.android.commons.featureFlags.IFeatureFlags;
import in.swiggy.android.commons.utils.imageutil.BusinessLine;
import in.swiggy.android.mvvm.services.k;
import in.swiggy.android.tejas.commons.feature.dynamicwidget.model.DynamicCreativeConfig;
import in.swiggy.android.tejas.commons.feature.dynamicwidget.model.DynamicWidgetConfig;
import in.swiggy.android.tejas.commons.feature.home.model.FrequencyCapping;
import in.swiggy.android.tejas.commons.feature.listing.metadata.model.RequestContextMetadata;
import in.swiggy.android.tejas.commons.listing.grid.model.CardGrid;
import in.swiggy.android.tejas.commons.listing.grid.model.GridEntity;
import in.swiggy.android.tejas.commons.listing.grid.model.GridItemOrdering;
import in.swiggy.android.tejas.commons.listing.grid.model.WidgetTheme;
import in.swiggy.android.widget.compose.kit.b2;
import in.swiggy.android.widget.compose.kit.m;
import in.swiggy.android.widget.compose.kit.n;
import in.swiggy.android.widget.compose.kit.o;
import in.swiggy.android.widget.compose.kit.q;
import java.util.HashMap;
import java.util.Map;
import kotlin.jvm.functions.Function0;

/* JADX INFO: loaded from: classes8.dex */
public final class g implements n {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final dagger.a f71207a;
    public final dagger.a b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final in.swiggy.android.commonsui.utils.dls.i f71208c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final in.swiggy.android.tejas.feature.dynamicwidget.network.a f71209d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final dagger.a f71210e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final dagger.a f71211f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final in.swiggy.android.mxn.feature.dynamicwidget.utils.a f71212g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final IFeatureFlags f71213h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final in.swiggy.android.analytics.newrelic.b f71214i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final in.swiggy.android.analytics.interfaces.a f71215j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final b2 f71216k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final in.swiggy.android.cappingsdk.b f71217l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final String f71218m;
    public final k n;
    public final d0 o;

    public g(dagger.a aVar, dagger.a aVar2, in.swiggy.android.commonsui.utils.dls.i iVar, in.swiggy.android.tejas.feature.dynamicwidget.network.a aVar3, dagger.a aVar4, dagger.a aVar5, in.swiggy.android.mxn.feature.dynamicwidget.utils.a aVar6, IFeatureFlags iFeatureFlags, in.swiggy.android.analytics.newrelic.b bVar, in.swiggy.android.analytics.interfaces.a aVar7, b2 b2Var, in.swiggy.android.cappingsdk.b bVar2, String str, k kVar, d0 d0Var) {
        aVar.getClass();
        aVar2.getClass();
        iVar.getClass();
        aVar3.getClass();
        aVar4.getClass();
        aVar5.getClass();
        aVar6.getClass();
        iFeatureFlags.getClass();
        bVar.getClass();
        aVar7.getClass();
        b2Var.getClass();
        bVar2.getClass();
        str.getClass();
        kVar.getClass();
        d0Var.getClass();
        this.f71207a = aVar;
        this.b = aVar2;
        this.f71208c = iVar;
        this.f71209d = aVar3;
        this.f71210e = aVar4;
        this.f71211f = aVar5;
        this.f71212g = aVar6;
        this.f71213h = iFeatureFlags;
        this.f71214i = bVar;
        this.f71215j = aVar7;
        this.f71216k = b2Var;
        this.f71217l = bVar2;
        this.f71218m = str;
        this.n = kVar;
        this.o = d0Var;
    }

    @Override // in.swiggy.android.widget.compose.kit.n
    public final boolean a(Object obj) {
        obj.getClass();
        return obj instanceof DynamicCreativeConfig;
    }

    @Override // in.swiggy.android.widget.compose.kit.n
    public final o b(Object obj, in.swiggy.android.widget.griddishfirst.view.di.a aVar, in.swiggy.android.widget.griddishfirst.view.di.a aVar2, q qVar) {
        c6 c6Var;
        obj.getClass();
        m mVar = qVar.f69942a;
        CardGrid data = mVar.b.getData();
        GridEntity gridEntity = mVar.b;
        GridEntity gridEntity2 = mVar.b;
        in.swiggy.android.widget.compose.kit.h hVar = mVar.f69926a;
        RequestContextMetadata contextMetadata = gridEntity.getContextMetadata();
        data.getLayout().getRows();
        data.getLayout().getColumns();
        String id = data.getId();
        int i2 = qVar.b;
        Map map = mVar.f69927c;
        DynamicCreativeConfig dynamicCreativeConfig = (DynamicCreativeConfig) obj;
        BusinessLine businessLine = hVar.f69886k;
        WidgetTheme widgetTheme = data.getLayout().getWidgetTheme();
        in.swiggy.android.dynamicwidget.common.theme.b bVarB = new in.swiggy.android.dynamicwidget.common.theme.d(this.n, this.f71214i).b(this.o.g(widgetTheme != null ? widgetTheme.getDefaultMode() : null, businessLine));
        DynamicWidgetConfig dynamicWidgetConfig = dynamicCreativeConfig.getDynamicWidgetConfig();
        dynamicWidgetConfig.getClass();
        m1 m1Var = dynamicWidgetConfig.getTemplatingConfig().get("bannerEntityType");
        a1 a1Var = m1Var instanceof a1 ? (a1) m1Var : null;
        String strM = (a1Var == null || (c6Var = a1Var.f25993d) == null) ? null : in.swiggy.android.widget.rxcards.viewmodels.rdg.h.m(c6Var);
        FrequencyCapping frequencyCapping = dynamicCreativeConfig.getFrequencyCapping();
        boolean cappingEnabled = frequencyCapping != null ? frequencyCapping.getCappingEnabled() : false;
        DynamicWidgetConfig dynamicWidgetConfig2 = dynamicCreativeConfig.getDynamicWidgetConfig();
        dynamicWidgetConfig2.getClass();
        m1 m1Var2 = dynamicWidgetConfig2.getTemplatingConfig().get("bannerId");
        a1 a1Var2 = m1Var2 instanceof a1 ? (a1) m1Var2 : null;
        String strM2 = in.swiggy.android.widget.rxcards.viewmodels.rdg.h.m(a1Var2 != null ? a1Var2.f25993d : null);
        if (strM2 == null) {
            strM2 = "";
        }
        String strA = coil3.svg.internal.a.A(new in.swiggy.android.listingkit.utils.d(strM, cappingEnabled, strM2, this.f71218m, id));
        int i3 = hVar.f69877a;
        String strG = androidx.compose.ui.unit.a.g();
        String requestId = contextMetadata != null ? contextMetadata.getRequestId() : null;
        String str = requestId == null ? "" : requestId;
        Map map2 = mVar.f69927c;
        String str2 = map2 != null ? (String) map2.get("order_id") : null;
        BusinessLine businessLine2 = hVar.f69886k;
        int columns = gridEntity2.getData().getLayout().getColumns();
        int rows = gridEntity2.getData().getLayout().getRows();
        HashMap map3 = hVar.f69881f;
        GridItemOrdering gridItemOrdering = GridItemOrdering.COLUMN_WISE;
        boolean zO = j.O(this.f71213h.getValue("android_enable_cpv_impression_logic"), true);
        Function0 function0 = hVar.f69882g;
        Object obj2 = this.f71210e.get();
        obj2.getClass();
        a aVar3 = (a) obj2;
        Object obj3 = this.f71211f.get();
        obj3.getClass();
        return new f(dynamicCreativeConfig, this.f71207a, this.b, this.f71208c, this.f71209d, this.f71212g, this.f71213h, id, this.f71218m, strA, i3, i2, this.f71214i, strG, str, str2, businessLine2, columns, rows, map3, gridItemOrdering, zO, function0, this.f71215j, aVar, aVar2, this.f71216k, this.f71217l, aVar3, (b) obj3, null, null, map, bVarB.f47581a, bVarB.b, -1073741824, 1);
    }
}
