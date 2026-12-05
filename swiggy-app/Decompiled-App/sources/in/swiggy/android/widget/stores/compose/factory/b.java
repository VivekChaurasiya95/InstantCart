package in.swiggy.android.widget.stores.compose.factory;

import in.swiggy.android.tejas.commons.feature.dineout.grid.model.GridGenericDinersoneRestaurantSection;
import in.swiggy.android.tejas.commons.feature.dineout.widgets.model.DinersoneRestaurantEntity;
import in.swiggy.android.tejas.commons.feature.listing.metadata.model.RequestContextMetadata;
import in.swiggy.android.tejas.commons.listing.grid.model.GridEntity;
import in.swiggy.android.tejas.commons.listing.grid.model.GridWidgetItem;
import in.swiggy.android.tejas.feature.home.grid.model.stores.h;
import in.swiggy.android.widget.compose.kit.b2;
import in.swiggy.android.widget.compose.kit.m;
import in.swiggy.android.widget.compose.kit.n;
import in.swiggy.android.widget.compose.kit.o;
import in.swiggy.android.widget.compose.kit.q;

/* JADX INFO: loaded from: classes8.dex */
public final class b implements n {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f78744a = 2;
    public final b2 b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Object f78745c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final in.swiggy.android.analytics.interfaces.a f78746d;

    public b(b2 b2Var, in.swiggy.android.analytics.interfaces.a aVar, String str) {
        b2Var.getClass();
        aVar.getClass();
        str.getClass();
        this.b = b2Var;
        this.f78746d = aVar;
        this.f78745c = str;
    }

    @Override // in.swiggy.android.widget.compose.kit.n
    public final boolean a(Object obj) {
        int i2 = this.f78744a;
        obj.getClass();
        switch (i2) {
            case 0:
                return obj instanceof h;
            case 1:
                return obj instanceof in.swiggy.android.tejas.feature.home.grid.model.fliptext.a;
            default:
                return obj instanceof DinersoneRestaurantEntity;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // in.swiggy.android.widget.compose.kit.n
    public final o b(Object obj, in.swiggy.android.widget.griddishfirst.view.di.a aVar, in.swiggy.android.widget.griddishfirst.view.di.a aVar2, q qVar) {
        int i2 = this.f78744a;
        Object obj2 = this.f78745c;
        obj.getClass();
        switch (i2) {
            case 0:
                h hVar = obj instanceof h ? (h) obj : null;
                if (hVar == null) {
                    return null;
                }
                GridEntity gridEntity = qVar.f69942a.b;
                String str = (String) obj2;
                int i3 = qVar.b;
                String widgetId = gridEntity.getWidgetId();
                RequestContextMetadata contextMetadata = gridEntity.getContextMetadata();
                Object requestId = contextMetadata != null ? contextMetadata.getRequestId() : null;
                if (requestId == null) {
                    requestId = "";
                }
                return new a(hVar, aVar, aVar2, this.b, this.f78746d, str, i3, widgetId, requestId);
            case 1:
                m mVar = qVar.f69942a;
                return new in.swiggy.android.widget.widget.grid.dynamic.fliptext.compose.b((in.swiggy.android.tejas.feature.home.grid.model.fliptext.a) obj, aVar, aVar2, this.b, (String) obj2, this.f78746d, mVar.b.getData().getId(), qVar.b, mVar.f69926a.f69877a, mVar.f69927c);
            default:
                GridWidgetItem widgetItem = qVar.f69942a.b.getData().getWidgetItem();
                GridGenericDinersoneRestaurantSection gridGenericDinersoneRestaurantSection = widgetItem instanceof GridGenericDinersoneRestaurantSection ? (GridGenericDinersoneRestaurantSection) widgetItem : null;
                return new in.swiggy.android.widget.grid.dinersone.restaurant.compose.factory.a((DinersoneRestaurantEntity) obj, aVar, aVar2, gridGenericDinersoneRestaurantSection != null ? gridGenericDinersoneRestaurantSection.getStyle() : null, this.b, this.f78746d, (in.swiggy.android.apputils.configurablerating.b) obj2, qVar.b);
        }
    }

    public b(b2 b2Var, String str, in.swiggy.android.analytics.interfaces.a aVar) {
        b2Var.getClass();
        str.getClass();
        aVar.getClass();
        this.b = b2Var;
        this.f78745c = str;
        this.f78746d = aVar;
    }

    public b(b2 b2Var, in.swiggy.android.analytics.interfaces.a aVar, in.swiggy.android.apputils.configurablerating.b bVar) {
        b2Var.getClass();
        aVar.getClass();
        this.b = b2Var;
        this.f78746d = aVar;
        this.f78745c = bVar;
    }
}
