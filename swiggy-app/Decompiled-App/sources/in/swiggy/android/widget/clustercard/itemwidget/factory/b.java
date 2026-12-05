package in.swiggy.android.widget.clustercard.itemwidget.factory;

import defpackage.h;
import in.swiggy.android.commons.utils.imageutil.BusinessLine;
import in.swiggy.android.commonsui.utils.dls.i;
import in.swiggy.android.commonsui.utils.dls.j;
import in.swiggy.android.dosplitbill.presentation.ui.c;
import in.swiggy.android.listingkit.widgets.d;
import in.swiggy.android.mvvm.services.k;
import in.swiggy.android.tejas.commons.feature.listing.ListingCardEntity;
import in.swiggy.android.tejas.im.itemscard.data.ItemsCollectionCardEntity;
import in.swiggy.android.view.filtergroup.s;
import in.swiggy.android.widget.clustercard.itemwidget.ReXClusterWidgetVariant;
import in.swiggy.android.widget.clustercard.itemwidget.z;
import in.swiggy.android.widget.clustercard.y;
import java.util.HashMap;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes8.dex */
public final class b implements in.swiggy.android.listingkit.widgets.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final dagger.b f69361a;
    public final k b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public dagger.a f69362c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public dagger.a f69363d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public dagger.a f69364e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public dagger.a f69365f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public dagger.a f69366g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final Lazy f69367h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public dagger.a f69368i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public dagger.a f69369j;

    public b(dagger.b bVar, k kVar) {
        bVar.getClass();
        kVar.getClass();
        this.f69361a = bVar;
        this.b = kVar;
        this.f69367h = LazyKt.lazy(new s(this, 8));
    }

    @Override // in.swiggy.android.listingkit.widgets.a
    public final d a(int i2, String str, ListingCardEntity listingCardEntity, HashMap map, Function0 function0, HashMap map2, BusinessLine businessLine) {
        str.getClass();
        if (listingCardEntity instanceof ItemsCollectionCardEntity) {
            return d(i2, str, (ItemsCollectionCardEntity) listingCardEntity, map, function0, businessLine, null, new h(23), new c(26));
        }
        return null;
    }

    @Override // in.swiggy.android.listingkit.widgets.a
    public final int b() {
        return y.grid_items_collection_cluster_card;
    }

    @Override // in.swiggy.android.listingkit.widgets.a
    public final Class c() {
        return z.class;
    }

    public final z d(int i2, String str, ItemsCollectionCardEntity itemsCollectionCardEntity, HashMap map, Function0 function0, BusinessLine businessLine, String str2, Function0 function1, Function2 function2) {
        str.getClass();
        dagger.a aVar = this.f69363d;
        if (aVar == null) {
            Intrinsics.l("dlsImageUrlBuilder");
            throw null;
        }
        Object obj = aVar.get();
        obj.getClass();
        j jVar = (j) obj;
        dagger.a aVar2 = this.f69362c;
        if (aVar2 == null) {
            Intrinsics.l("dlsImageLoader");
            throw null;
        }
        Object obj2 = aVar2.get();
        obj2.getClass();
        i iVar = (i) obj2;
        in.swiggy.android.imCart.listeners.k kVar = (in.swiggy.android.imCart.listeners.k) this.f69367h.getF87262a();
        dagger.a aVar3 = this.f69364e;
        if (aVar3 == null) {
            Intrinsics.l("imCart");
            throw null;
        }
        Object obj3 = aVar3.get();
        obj3.getClass();
        in.swiggy.android.imCart.y yVar = (in.swiggy.android.imCart.y) obj3;
        dagger.a aVar4 = this.f69368i;
        if (aVar4 == null) {
            Intrinsics.l("eventHandler");
            throw null;
        }
        Object obj4 = aVar4.get();
        obj4.getClass();
        in.swiggy.android.analytics.interfaces.a aVar5 = (in.swiggy.android.analytics.interfaces.a) obj4;
        dagger.a aVar6 = this.f69369j;
        if (aVar6 == null) {
            Intrinsics.l("storeIdRepository");
            throw null;
        }
        Object obj5 = aVar6.get();
        obj5.getClass();
        z zVar = new z(i2, str, itemsCollectionCardEntity, jVar, iVar, this.b, kVar, yVar, aVar5, function0, (in.swiggy.android.instamart.repository.k) obj5, map != null ? new HashMap(map) : null, str2, businessLine == null ? BusinessLine.Invalid : businessLine, !itemsCollectionCardEntity.getData().i().isEmpty() ? ReXClusterWidgetVariant.TAB : ReXClusterWidgetVariant.DEFAULT, function1);
        this.f69361a.injectMembers(zVar);
        return zVar;
    }
}
