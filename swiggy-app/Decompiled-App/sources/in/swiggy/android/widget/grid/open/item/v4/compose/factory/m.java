package in.swiggy.android.widget.grid.open.item.v4.compose.factory;

import in.swiggy.android.instamart_base.items.ItemWidgetType;
import in.swiggy.android.tejas.commons.feature.listing.metadata.model.RequestContextMetadata;
import in.swiggy.android.tejas.commons.instamart.analytics.IMProductWithAnalytics;
import in.swiggy.android.tejas.commons.listing.grid.model.GridWidgetItem;

/* JADX INFO: loaded from: classes8.dex */
public final class m implements in.swiggy.android.widget.compose.kit.n {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f72552a;
    public final Object b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Object f72553c;

    public m(in.swiggy.android.analytics.interfaces.a aVar, String str) {
        this.f72552a = 2;
        str.getClass();
        aVar.getClass();
        this.f72553c = str;
        this.b = aVar;
    }

    @Override // in.swiggy.android.widget.compose.kit.n
    public final boolean a(Object obj) {
        int i2 = this.f72552a;
        obj.getClass();
        switch (i2) {
            case 0:
                return obj instanceof IMProductWithAnalytics;
            case 1:
                return obj instanceof IMProductWithAnalytics;
            default:
                return obj instanceof in.swiggy.android.tejas.feature.listing.grid.transformer.v2.textbox.h;
        }
    }

    @Override // in.swiggy.android.widget.compose.kit.n
    public final in.swiggy.android.widget.compose.kit.o b(Object obj, in.swiggy.android.widget.griddishfirst.view.di.a aVar, in.swiggy.android.widget.griddishfirst.view.di.a aVar2, in.swiggy.android.widget.compose.kit.q qVar) {
        int i2 = this.f72552a;
        Object obj2 = this.f72553c;
        Object obj3 = this.b;
        switch (i2) {
            case 0:
                s sVar = (s) obj2;
                obj.getClass();
                IMProductWithAnalytics iMProductWithAnalytics = obj instanceof IMProductWithAnalytics ? (IMProductWithAnalytics) obj : null;
                if (iMProductWithAnalytics == null) {
                    return null;
                }
                in.swiggy.android.widget.compose.kit.m mVar = qVar.f69942a;
                GridWidgetItem widgetItem = mVar.b.getData().getWidgetItem();
                in.swiggy.android.tejas.commons.instamart.grid.models.a aVar3 = widgetItem instanceof in.swiggy.android.tejas.commons.instamart.grid.models.a ? (in.swiggy.android.tejas.commons.instamart.grid.models.a) widgetItem : null;
                if (aVar3 == null || aVar3.k() != ItemWidgetType.VIEW_TYPE_OIC_V4) {
                    return null;
                }
                RequestContextMetadata contextMetadata = mVar.b.getContextMetadata();
                in.swiggy.android.widget.grid.open.item.v4.compose.kit.k kVar = (in.swiggy.android.widget.grid.open.item.v4.compose.kit.k) sVar.a(iMProductWithAnalytics, aVar, aVar2, contextMetadata != null ? contextMetadata.getRequestId() : null, 0, false, mVar.f69926a.v);
                if (kVar == null) {
                    return null;
                }
                return new j(kVar, iMProductWithAnalytics, sVar, (c0) obj3, qVar, aVar, aVar2);
            case 1:
                a0 a0Var = (a0) obj2;
                obj.getClass();
                IMProductWithAnalytics iMProductWithAnalytics2 = obj instanceof IMProductWithAnalytics ? (IMProductWithAnalytics) obj : null;
                if (iMProductWithAnalytics2 == null) {
                    return null;
                }
                in.swiggy.android.widget.compose.kit.m mVar2 = qVar.f69942a;
                GridWidgetItem widgetItem2 = mVar2.b.getData().getWidgetItem();
                in.swiggy.android.tejas.commons.instamart.grid.models.a aVar4 = widgetItem2 instanceof in.swiggy.android.tejas.commons.instamart.grid.models.a ? (in.swiggy.android.tejas.commons.instamart.grid.models.a) widgetItem2 : null;
                if (aVar4 == null || aVar4.k() != ItemWidgetType.VIEW_TYPE_OIC_V4_PRICE_FIRST) {
                    return null;
                }
                RequestContextMetadata contextMetadata2 = mVar2.b.getContextMetadata();
                in.swiggy.android.widget.grid.open.item.v4.compose.kit.j jVar = (in.swiggy.android.widget.grid.open.item.v4.compose.kit.j) a0Var.a(iMProductWithAnalytics2, aVar, aVar2, contextMetadata2 != null ? contextMetadata2.getRequestId() : null, 0, false, mVar2.f69926a.v);
                if (jVar == null) {
                    return null;
                }
                return new n(jVar, iMProductWithAnalytics2, a0Var, (c0) obj3, qVar, aVar, aVar2);
            default:
                obj.getClass();
                in.swiggy.android.tejas.feature.listing.grid.transformer.v2.textbox.h hVar = obj instanceof in.swiggy.android.tejas.feature.listing.grid.transformer.v2.textbox.h ? (in.swiggy.android.tejas.feature.listing.grid.transformer.v2.textbox.h) obj : null;
                if (hVar == null) {
                    return null;
                }
                in.swiggy.android.widget.compose.kit.m mVar3 = qVar.f69942a;
                return new in.swiggy.android.widget.grid.text.box.v2.compose.factory.a(hVar, androidx.compose.ui.unit.a.i(qVar.b, mVar3.b.getData().getId(), "-text-box-"), aVar, aVar2, (in.swiggy.android.analytics.interfaces.a) obj3, (String) obj2, mVar3.f69926a.f69877a, mVar3.f69927c);
        }
    }

    public /* synthetic */ m(z zVar, c0 c0Var, int i2) {
        this.f72552a = i2;
        this.f72553c = zVar;
        this.b = c0Var;
    }
}
