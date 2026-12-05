package in.swiggy.android.discovery.helpers;

import androidx.databinding.ObservableArrayList;
import androidx.databinding.ObservableBoolean;
import in.swiggy.android.clusterwidget.k;
import in.swiggy.android.discovery.models.ApiSource;
import in.swiggy.android.discovery.models.d;
import in.swiggy.android.menu.header.s;
import in.swiggy.android.mxn.feature.stackedwidget.n;
import in.swiggy.android.mxn.feature.stackedwidget.tabs.r;
import in.swiggy.android.tejas.commons.feature.listing.ListingCardEntity;
import in.swiggy.android.tejas.commons.feature.listing.restaurant.model.RestaurantEntity;
import in.swiggy.android.tejas.commons.listing.grid.model.GridEntity;
import in.swiggy.android.tejas.commons.listing.grid.model.GridWidgetItem;
import in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.CardListType;
import in.swiggy.android.tejas.feature.listing.l;
import in.swiggy.dls.componentkit.tabs.h;
import in.swiggy.dls.componentkit.tabs.i;
import in.swiggy.dls.componentkit.tabs.j;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.collections.EmptyList;
import kotlin.collections.a0;
import kotlin.collections.b0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
public final class c {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static Boolean f42003d;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final d f42004a;
    public final ObservableArrayList b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final ArrayList f42005c;

    public c(d dVar, ObservableArrayList observableArrayList) {
        dVar.getClass();
        observableArrayList.getClass();
        this.f42004a = dVar;
        this.b = observableArrayList;
        this.f42005c = new ArrayList();
    }

    public static ArrayList d(List list) {
        List info;
        ArrayList arrayList = new ArrayList();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            ListingCardEntity listingCardEntity = (ListingCardEntity) it.next();
            if (listingCardEntity instanceof GridEntity) {
                GridEntity gridEntity = (GridEntity) listingCardEntity;
                if (gridEntity.getData().getWidgetItem() instanceof in.swiggy.android.tejas.feature.home.grid.model.favourite.b) {
                    GridWidgetItem widgetItem = gridEntity.getData().getWidgetItem();
                    in.swiggy.android.tejas.feature.home.grid.model.favourite.b bVar = widgetItem instanceof in.swiggy.android.tejas.feature.home.grid.model.favourite.b ? (in.swiggy.android.tejas.feature.home.grid.model.favourite.b) widgetItem : null;
                    if (bVar == null || (info = bVar.getInfo()) == null) {
                        info = EmptyList.f87280a;
                    }
                    info.getClass();
                    List<RestaurantEntity> list2 = info;
                    ArrayList arrayList2 = new ArrayList(b0.q(list2, 10));
                    for (RestaurantEntity restaurantEntity : list2) {
                        restaurantEntity.getClass();
                        String str = restaurantEntity.getData().mId;
                        if (str == null) {
                            str = "";
                        }
                        arrayList2.add(str);
                    }
                    arrayList.add(new b(CollectionsKt.b0(new arrow.core.d(arrayList2), null, null, null, new in.swiggy.android.dagger.generated.c(25), 31)));
                }
            }
            arrayList.add(listingCardEntity);
        }
        return arrayList;
    }

    public final void a(ApiSource apiSource) {
        apiSource.getClass();
        d dVar = this.f42004a;
        dVar.getClass();
        if ((dVar instanceof in.swiggy.android.discovery.models.c) && s.x(apiSource)) {
            this.b.add(((in.swiggy.android.discovery.models.c) dVar).f42011a);
        }
    }

    public final void b() {
        ArrayList arrayList = this.f42005c;
        arrayList.clear();
        ArrayList arrayList2 = new ArrayList();
        for (Object obj : this.b) {
            if (obj instanceof n) {
                arrayList2.add(obj);
            }
        }
        arrayList.addAll(arrayList2);
    }

    public final k c() {
        Object objFirstOrNull = CollectionsKt.firstOrNull(this.b);
        if (objFirstOrNull instanceof k) {
            return (k) objFirstOrNull;
        }
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:23:0x005e  */
    public final void e(in.swiggy.android.mvvm.base.a aVar, ApiSource apiSource) {
        Object next;
        boolean z;
        r rVarS3;
        h hVar;
        apiSource.getClass();
        if (g(apiSource) && (aVar instanceof n)) {
            n nVar = (n) aVar;
            String strI = nVar.M.i();
            Iterator it = this.f42005c.iterator();
            do {
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
            } while (!Intrinsics.e(((n) next).M.i(), strI));
            n nVar2 = (n) next;
            int i2 = 0;
            if (nVar2 == null || (rVarS3 = nVar2.S3()) == null || (hVar = rVarS3.U) == null) {
                z = false;
            } else if (nVar.S3().U.f82138a.size() == hVar.f82138a.size()) {
                z = true;
            } else {
                z = false;
            }
            if (nVar2 == null || !z) {
                return;
            }
            for (Object obj : nVar.S3().U.f82138a) {
                int i3 = i2 + 1;
                if (i2 < 0) {
                    a0.p();
                    throw null;
                }
                in.swiggy.dls.componentkit.tabs.k kVar = (in.swiggy.dls.componentkit.tabs.k) obj;
                in.swiggy.dls.componentkit.tabs.k kVar2 = (in.swiggy.dls.componentkit.tabs.k) nVar2.S3().U.f82138a.get(i2);
                if ((kVar instanceof i) && (kVar2 instanceof i)) {
                    i iVar = (i) kVar;
                    i iVar2 = (i) kVar2;
                    if (iVar.f82142c.equals(iVar2.f82142c) && Intrinsics.e(iVar.b.f82168a, iVar2.b.f82168a)) {
                        kVar.f82156a = kVar2.f82156a;
                    }
                } else if ((kVar instanceof j) && (kVar2 instanceof j)) {
                    j jVar = (j) kVar;
                    j jVar2 = (j) kVar2;
                    if (Intrinsics.e(jVar.b.f82168a, jVar2.b.f82168a) && Intrinsics.e(jVar.f82148c.f82168a, jVar2.f82148c.f82168a) && jVar.f82150e.equals(jVar2.f82150e) && jVar.f82151f.equals(jVar2.f82151f)) {
                        kVar.f82156a = kVar2.f82156a;
                    }
                    kVar.f82156a = kVar2.f82156a;
                }
                i2 = i3;
            }
        }
    }

    public final boolean f(ApiSource apiSource) {
        apiSource.getClass();
        return g(apiSource);
    }

    public final boolean g(ApiSource apiSource) {
        return (this.f42004a instanceof in.swiggy.android.discovery.models.b) && (apiSource == ApiSource.PullToRefresh);
    }

    public final boolean h(ApiSource apiSource) {
        apiSource.getClass();
        apiSource.getClass();
        d dVar = this.f42004a;
        dVar.getClass();
        return !(dVar instanceof in.swiggy.android.discovery.models.a) && s.x(apiSource);
    }

    public final boolean i(ApiSource apiSource, l lVar) {
        in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.d dVarA;
        ObservableBoolean observableBoolean;
        apiSource.getClass();
        lVar.getClass();
        if (!g(apiSource)) {
            return true;
        }
        boolean zE = false;
        Object objW = CollectionsKt.W(0, this.b);
        in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.d dVarA2 = null;
        k kVar = objW instanceof k ? (k) objW : null;
        if ((kVar == null || (observableBoolean = kVar.y1) == null || !observableBoolean.b) && (kVar == null || !kVar.D)) {
            List listI = lVar.i();
            ArrayList arrayList = new ArrayList();
            for (Object obj : listI) {
                if (obj instanceof in.swiggy.android.tejas.feature.listing.clusterwidget.entity.b) {
                    arrayList.add(obj);
                }
            }
            in.swiggy.android.tejas.feature.listing.clusterwidget.entity.b bVar = (in.swiggy.android.tejas.feature.listing.clusterwidget.entity.b) CollectionsKt.firstOrNull(arrayList);
            in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.d dVarA3 = bVar != null ? bVar.a() : null;
            in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.d dVarA4 = kVar != null ? kVar.f31194c.a() : null;
            if (dVarA3 != null) {
                ArrayList arrayListD = d(dVarA3.g());
                List listS = dVarA3.s();
                dVarA = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.d.a(dVarA3, arrayListD, listS != null ? d(listS) : null);
            } else {
                dVarA = null;
            }
            if (dVarA4 != null) {
                ArrayList arrayListD2 = d(dVarA4.g());
                List listS2 = dVarA4.s();
                dVarA2 = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.d.a(dVarA4, arrayListD2, listS2 != null ? d(listS2) : null);
            }
            zE = Intrinsics.e(dVarA, dVarA2);
        }
        return !zE;
    }

    public final boolean j(ApiSource apiSource, l lVar) {
        apiSource.getClass();
        lVar.getClass();
        if (i(apiSource, lVar) || c() == null) {
            return false;
        }
        k kVarC = c();
        return (kVarC != null ? kVarC.C : null) == CardListType.MASTHEAD;
    }

    public final void k(k kVar) {
        kVar.getClass();
        k kVarC = c();
        if (kVarC == null) {
            return;
        }
        String str = kVar.e1;
        str.getClass();
        kVarC.e1 = str;
    }
}
