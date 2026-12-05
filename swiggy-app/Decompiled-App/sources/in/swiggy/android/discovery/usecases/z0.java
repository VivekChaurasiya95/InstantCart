package in.swiggy.android.discovery.usecases;

import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import in.swiggy.android.widget_item_dinersone_restaurant.view.DineoutRestaurantListingItemV2;
import in.swiggy.dls.common_component_kit.view.dotIndicator.CanvasDotIndicator;
import in.swiggy.dls.common_component_kit.view.dotIndicator.DotIndicator;
import in.swiggy.dls.componentkit.restaurantcard.RestaurantCardItem;
import in.swiggy.dls.componentkit.view.recycler.AutoScrollRecyclerView;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.collections.CollectionsKt;
import kotlin.collections.EmptyList;

/* JADX INFO: loaded from: classes6.dex */
public final class z0 extends androidx.recyclerview.widget.i1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f43046a;
    public int b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Object f43047c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Object f43048d;

    public /* synthetic */ z0(AutoScrollRecyclerView autoScrollRecyclerView, int i2, Object obj, int i3) {
        this.f43046a = i3;
        this.f43047c = autoScrollRecyclerView;
        this.b = i2;
        this.f43048d = obj;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v2, types: [kotlin.collections.EmptyList] */
    /* JADX WARN: Type inference failed for: r2v3 */
    /* JADX WARN: Type inference failed for: r2v5, types: [java.util.ArrayList] */
    @Override // androidx.recyclerview.widget.i1
    public final void c(RecyclerView recyclerView, int i2) {
        ?? arrayList;
        LinearLayoutManager linearLayoutManager;
        in.swiggy.android.widget.rxcards.viewmodels.b bVar;
        int i3 = this.f43046a;
        int i4 = 2;
        Object obj = this.f43048d;
        switch (i3) {
            case 0:
                io.ktor.client.plugins.api.c cVar = (io.ktor.client.plugins.api.c) obj;
                if (!((com.mixpanel.android.util.b) cVar.f85983c).c().isEmpty()) {
                    androidx.recyclerview.widget.d1 layoutManager = recyclerView.getLayoutManager();
                    LinearLayoutManager linearLayoutManager2 = layoutManager instanceof LinearLayoutManager ? (LinearLayoutManager) layoutManager : null;
                    if (linearLayoutManager2 != null) {
                        int iB1 = linearLayoutManager2.b1();
                        int iD1 = linearLayoutManager2.d1();
                        if (iB1 == -1 || iD1 == -1 || iB1 > iD1) {
                            arrayList = EmptyList.f87280a;
                        } else {
                            arrayList = new ArrayList();
                            if (iB1 <= iD1) {
                                while (true) {
                                    if (linearLayoutManager2.C(iB1) != null) {
                                        Object objW = CollectionsKt.W(iB1, (androidx.databinding.q) cVar.b);
                                        in.swiggy.android.mxn.grid.nativemxn.u uVar = objW instanceof in.swiggy.android.mxn.grid.nativemxn.u ? (in.swiggy.android.mxn.grid.nativemxn.u) objW : null;
                                        if (uVar != null && uVar.s1().e()) {
                                            arrayList.add(uVar);
                                        }
                                    }
                                    if (iB1 != iD1) {
                                        iB1++;
                                    }
                                }
                            }
                        }
                        Iterable iterable = (Iterable) arrayList;
                        Iterator it = iterable.iterator();
                        int iIdentityHashCode = 17;
                        while (it.hasNext()) {
                            iIdentityHashCode = (iIdentityHashCode * 31) + System.identityHashCode((in.swiggy.android.mxn.grid.nativemxn.u) it.next());
                        }
                        Integer num = (Integer) this.f43047c;
                        if (num == null || num.intValue() != i2 || this.b != iIdentityHashCode) {
                            this.f43047c = Integer.valueOf(i2);
                            this.b = iIdentityHashCode;
                            Iterator it2 = iterable.iterator();
                            while (it2.hasNext()) {
                                ((in.swiggy.android.mxn.grid.nativemxn.u) it2.next()).s1().i(i2);
                            }
                            break;
                        }
                    }
                }
                break;
            case 1:
                if (i2 == 0) {
                    androidx.recyclerview.widget.d1 layoutManager2 = ((AutoScrollRecyclerView) this.f43047c).getLayoutManager();
                    linearLayoutManager = layoutManager2 instanceof LinearLayoutManager ? (LinearLayoutManager) layoutManager2 : null;
                    int iB2 = (linearLayoutManager != null ? linearLayoutManager.b1() : 0) % this.b;
                    CanvasDotIndicator canvasDotIndicator = ((DineoutRestaurantListingItemV2) obj).f79342f.Q;
                    canvasDotIndicator.f79846d = iB2;
                    canvasDotIndicator.invalidate();
                }
                break;
            case 2:
                if (i2 == 0) {
                    androidx.recyclerview.widget.d1 layoutManager3 = ((AutoScrollRecyclerView) this.f43047c).getLayoutManager();
                    linearLayoutManager = layoutManager3 instanceof LinearLayoutManager ? (LinearLayoutManager) layoutManager3 : null;
                    int iB3 = linearLayoutManager != null ? linearLayoutManager.b1() : 0;
                    int i5 = this.b;
                    int i6 = iB3 % i5;
                    if (i5 > 3) {
                        int i7 = i5 - 1;
                        if (i6 != i7) {
                            i4 = (i6 <= 0 || i6 >= i7) ? 0 : 1;
                        }
                    } else {
                        i4 = i6;
                    }
                    DotIndicator dotIndicator = ((in.swiggy.dls.componentkit.combinedinventory.paymodal.adapter.d) obj).u.x;
                    dotIndicator.getClass();
                    dotIndicator.f(i4, false);
                }
                break;
            default:
                RestaurantCardItem restaurantCardItem = (RestaurantCardItem) obj;
                if (i2 == 0) {
                    androidx.recyclerview.widget.d1 layoutManager4 = ((AutoScrollRecyclerView) this.f43047c).getLayoutManager();
                    linearLayoutManager = layoutManager4 instanceof LinearLayoutManager ? (LinearLayoutManager) layoutManager4 : null;
                    int iB4 = (linearLayoutManager != null ? linearLayoutManager.b1() : 0) % this.b;
                    in.swiggy.dls.componentkit.restaurantcard.datamodel.l lVar = restaurantCardItem.f81747a;
                    if (lVar != null) {
                        int i8 = in.swiggy.dls.componentkit.restaurantcard.e.f81798a[lVar.t.ordinal()];
                        if (i8 == 1) {
                            CanvasDotIndicator canvasDotIndicator2 = restaurantCardItem.b.B;
                            canvasDotIndicator2.f79846d = iB4;
                            canvasDotIndicator2.invalidate();
                        } else if (i8 != 2) {
                            androidx.work.impl.model.p.j();
                        }
                    }
                    restaurantCardItem.setItemData(iB4);
                    in.swiggy.dls.componentkit.restaurantcard.datamodel.l lVar2 = restaurantCardItem.f81747a;
                    if (lVar2 != null && (bVar = lVar2.u) != null) {
                        bVar.invoke(Integer.valueOf(iB4));
                        break;
                    }
                }
                break;
        }
    }

    public z0(io.ktor.client.plugins.api.c cVar) {
        this.f43046a = 0;
        this.f43048d = cVar;
    }
}
