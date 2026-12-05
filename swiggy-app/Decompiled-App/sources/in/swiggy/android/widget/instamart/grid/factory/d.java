package in.swiggy.android.widget.instamart.grid.factory;

import in.swiggy.android.commons.utils.imageutil.BusinessLine;
import in.swiggy.android.commonsui.ui.f;
import in.swiggy.android.commonsui.utils.dls.i;
import in.swiggy.android.commonsui.utils.dls.j;
import in.swiggy.android.imCart.y;
import in.swiggy.android.listingkit.interfaces.k;
import in.swiggy.android.listingkit.utils.InstamartAssetExtensionReporter$AssetType;
import in.swiggy.android.listingkit.utils.g;
import in.swiggy.android.listingkit.utils.h;
import in.swiggy.android.tejas.commons.listing.grid.model.GridItemOrdering;
import in.swiggy.android.tejas.commons.listing.grid.model.GridWidgetItem;
import in.swiggy.android.widget.instamart.grid.viewModel.section.o;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import kotlin.collections.a0;
import kotlin.collections.builders.MapBuilder;
import kotlin.collections.f0;
import kotlin.jvm.functions.Function0;

/* JADX INFO: loaded from: classes8.dex */
public final class d implements in.swiggy.android.gridsectionfactory.interfaces.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final j f73619a;
    public final i b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final in.swiggy.android.analytics.interfaces.a f73620c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final y f73621d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final dagger.a f73622e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final k f73623f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final in.swiggy.android.widget.instamart.item.kit.dependencies.a f73624g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final h f73625h;

    public d(j jVar, i iVar, in.swiggy.android.analytics.interfaces.a aVar, y yVar, dagger.a aVar2, k kVar, in.swiggy.android.widget.instamart.item.kit.dependencies.a aVar3, h hVar) {
        jVar.getClass();
        iVar.getClass();
        aVar.getClass();
        aVar2.getClass();
        kVar.getClass();
        aVar3.getClass();
        this.f73619a = jVar;
        this.b = iVar;
        this.f73620c = aVar;
        this.f73621d = yVar;
        this.f73622e = aVar2;
        this.f73623f = kVar;
        this.f73624g = aVar3;
        this.f73625h = hVar;
    }

    @Override // in.swiggy.android.gridsectionfactory.interfaces.a
    public final in.swiggy.android.widget.commons.grid.a a(GridWidgetItem gridWidgetItem, in.swiggy.android.gridsectionfactory.models.a aVar, MapBuilder mapBuilder) {
        gridWidgetItem.getClass();
        if (gridWidgetItem instanceof in.swiggy.android.tejas.im.valuePerception.a) {
            Object obj = mapBuilder.get("INSTAMART_CART_UPDATE_MANAGER");
            in.swiggy.android.imCart.listeners.k kVar = obj instanceof in.swiggy.android.imCart.listeners.k ? (in.swiggy.android.imCart.listeners.k) obj : null;
            if (kVar != null) {
                BusinessLine businessLine = aVar.f51715h;
                if (businessLine == BusinessLine.Instamart) {
                    String str = aVar.f51709a;
                    List<in.swiggy.android.tejas.im.analytics.d> listA = ((in.swiggy.android.tejas.im.valuePerception.a) gridWidgetItem).a();
                    ArrayList arrayList = new ArrayList();
                    for (in.swiggy.android.tejas.im.analytics.d dVar : listA) {
                        String str2 = dVar.b().f54258a;
                        InstamartAssetExtensionReporter$AssetType instamartAssetExtensionReporter$AssetType = InstamartAssetExtensionReporter$AssetType.IMAGE;
                        f0.u(a0.j(new g(str2, instamartAssetExtensionReporter$AssetType, null, "background_image_id"), new g(dVar.b().b, instamartAssetExtensionReporter$AssetType, null, "price_icon_id")), arrayList);
                    }
                    this.f73625h.b(businessLine, str, arrayList, null);
                }
                List listA2 = ((in.swiggy.android.tejas.im.valuePerception.a) gridWidgetItem).a();
                kotlin.jvm.functions.d dVar2 = aVar.f51717j;
                in.swiggy.android.commonsui.utils.dls.a aVarA = j.a(this.f73619a, BusinessLine.Instamart, null, null, false, false, 1022);
                in.swiggy.android.commonsui.utils.dls.g gVarC = i.c(this.b, in.swiggy.android.widget_instamart_item.d.value_perception_placeholder, false, null, false, 30);
                in.swiggy.android.commonsui.utils.dls.g gVarC2 = i.c(this.b, f.transparent, false, null, false, 30);
                Map map = aVar.f51718k;
                int i2 = aVar.f51710c;
                int i3 = aVar.f51711d;
                GridItemOrdering itemOrdering = aVar.b.getItemOrdering();
                Function0 function0 = aVar.f51719l;
                ValuePerceptionSectionFactory$createSectionViewModel$2 valuePerceptionSectionFactory$createSectionViewModel$2 = new ValuePerceptionSectionFactory$createSectionViewModel$2(1, this, d.class, "getStoreType", "getStoreType(Ljava/lang/String;)Ljava/lang/String;", 0);
                BusinessLine businessLine2 = aVar.f51715h;
                String str3 = aVar.f51709a;
                Map map2 = aVar.f51718k;
                return new o(listA2, kVar, dVar2, aVarA, gVarC, gVarC2, map, this.f73620c, i2, i3, itemOrdering, function0, this.f73621d, this.f73623f, valuePerceptionSectionFactory$createSectionViewModel$2, this.f73624g, businessLine2, str3, map2 != null ? (String) map2.get("collection_id") : null, aVar.f51713f);
            }
        }
        return null;
    }
}
