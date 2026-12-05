package in.swiggy.android.widget.instamart.grid.factory;

import in.swiggy.android.imCart.listeners.k;
import in.swiggy.android.mvvm.h;
import in.swiggy.android.tejas.commons.listing.grid.model.GridLayout;
import in.swiggy.android.tejas.commons.listing.grid.model.GridWidgetItem;
import in.swiggy.android.tejas.commons.listing.grid.model.ItemStyle;
import in.swiggy.android.widget.instamart.grid.viewModel.section.j;
import kotlin.collections.builders.MapBuilder;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.u;

/* JADX INFO: loaded from: classes8.dex */
public final class b implements in.swiggy.android.gridsectionfactory.interfaces.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f73617a;
    public final in.swiggy.android.widget.instamart.item.kit.dependencies.a b;

    public b(in.swiggy.android.widget.instamart.item.kit.dependencies.a aVar, int i2) {
        this.f73617a = i2;
        aVar.getClass();
        switch (i2) {
            case 1:
                this.b = aVar;
                break;
            default:
                this.b = aVar;
                break;
        }
    }

    @Override // in.swiggy.android.gridsectionfactory.interfaces.a
    public final in.swiggy.android.widget.commons.grid.a a(GridWidgetItem gridWidgetItem, in.swiggy.android.gridsectionfactory.models.a aVar, MapBuilder mapBuilder) {
        int i2 = this.f73617a;
        gridWidgetItem.getClass();
        switch (i2) {
            case 0:
                if (!(gridWidgetItem instanceof in.swiggy.android.tejas.im.multicategory.models.b)) {
                    return null;
                }
                Object obj = mapBuilder.get("INSTAMART_CART_UPDATE_MANAGER");
                k kVar = obj instanceof k ? (k) obj : null;
                if (kVar == null) {
                    return null;
                }
                Object obj2 = mapBuilder.get("INSTAMART_INJECT_SERVICE");
                h hVar = obj2 instanceof h ? (h) obj2 : null;
                if (hVar == null) {
                    return null;
                }
                Object obj3 = mapBuilder.get("INSTAMART_CLICK_ACTION_DELEGATE");
                in.swiggy.android.listingkit.interfaces.k kVar2 = obj3 instanceof in.swiggy.android.listingkit.interfaces.k ? (in.swiggy.android.listingkit.interfaces.k) obj3 : null;
                if (kVar2 == null) {
                    return null;
                }
                Object obj4 = mapBuilder.get("INSTAMART_ACTION_EVENT");
                j jVar = new j((in.swiggy.android.tejas.im.multicategory.models.b) gridWidgetItem, aVar.f51718k, aVar.f51710c, aVar.f51711d, aVar.b, aVar.f51717j, u.H(1, obj4) ? (Function1) obj4 : null, aVar.f51713f, aVar.f51712e, aVar.f51709a, hVar, aVar.f51715h, kVar, aVar.f51719l, kVar2, this.b);
                jVar.b();
                return jVar;
            default:
                if (!(gridWidgetItem instanceof in.swiggy.android.tejas.im.prebook.b)) {
                    return null;
                }
                Object obj5 = mapBuilder.get("INSTAMART_CART_UPDATE_MANAGER");
                k kVar3 = obj5 instanceof k ? (k) obj5 : null;
                if (kVar3 == null) {
                    return null;
                }
                Object obj6 = mapBuilder.get("INSTAMART_INJECT_SERVICE");
                h hVar2 = obj6 instanceof h ? (h) obj6 : null;
                if (hVar2 == null) {
                    return null;
                }
                in.swiggy.android.tejas.im.prebook.b bVar = (in.swiggy.android.tejas.im.prebook.b) gridWidgetItem;
                GridLayout gridLayout = aVar.b;
                in.swiggy.android.widget.instamart.grid.viewModel.section.k kVar4 = new in.swiggy.android.widget.instamart.grid.viewModel.section.k(bVar, gridLayout, aVar.f51713f, hVar2, aVar.f51710c, aVar.f51711d, kVar3, aVar.f51719l, this.b);
                ItemStyle itemStyle = bVar.getItemStyle();
                if (itemStyle != null) {
                    in.swiggy.swiggy.mxn_kit.common.d dVar = new in.swiggy.swiggy.mxn_kit.common.d(gridLayout, itemStyle.getWidth(), itemStyle.getHeight(), in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 24);
                    hVar2.a(dVar);
                    kVar4.f73710h = dVar.e();
                    kVar4.f73711i = dVar.d();
                }
                return kVar4;
        }
    }
}
