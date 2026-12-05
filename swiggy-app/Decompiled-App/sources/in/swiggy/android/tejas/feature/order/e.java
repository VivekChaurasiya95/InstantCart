package in.swiggy.android.tejas.feature.order;

import in.swiggy.android.tejas.feature.order.model.network.j;
import in.swiggy.android.tejas.feature.order.model.network.k;
import in.swiggy.android.tejas.feature.order.model.network.l;
import in.swiggy.android.tejas.feature.order.model.network.m;
import in.swiggy.android.tejas.feature.order.model.network.n;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public final class e implements in.swiggy.android.tejas.commons.transformers.c {

    @NotNull
    private final in.swiggy.android.tejas.commons.transformers.c orderJobTransformer;

    public e(in.swiggy.android.tejas.commons.transformers.c cVar) {
        cVar.getClass();
        this.orderJobTransformer = cVar;
    }

    @Override // in.swiggy.android.tejas.commons.transformers.c
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public final m transform(in.swiggy.android.tejas.feature.order.model.network.serialized.d dVar) {
        String str;
        List arrayList;
        in.swiggy.android.tejas.feature.order.model.network.serialized.a aVar;
        List orderJobs;
        in.swiggy.android.tejas.feature.order.model.network.serialized.b bVar;
        dVar.getClass();
        ArrayList arrayList2 = new ArrayList();
        List<in.swiggy.android.tejas.feature.order.model.network.serialized.a> orders = dVar.getOrders();
        if (orders != null) {
            String type = null;
            for (in.swiggy.android.tejas.feature.order.model.network.serialized.a aVar2 : orders) {
                ArrayList arrayList3 = new ArrayList();
                List orderJobs2 = aVar2.getOrderJobs();
                if (orderJobs2 != null) {
                    Iterator it = orderJobs2.iterator();
                    while (it.hasNext()) {
                        l lVar = (l) this.orderJobTransformer.transform((in.swiggy.android.tejas.feature.order.model.network.serialized.b) it.next());
                        if (lVar != null) {
                            arrayList3.add(lVar);
                        }
                    }
                }
                if (!arrayList3.isEmpty()) {
                    j metadata = ((l) arrayList3.get(0)).getMetadata();
                    type = metadata != null ? metadata.getType() : null;
                }
                arrayList2.add(new k(aVar2.getId(), aVar2.getOrderType(), arrayList3, aVar2.getCouponCode(), aVar2.getCreationTime()));
            }
            str = type;
        } else {
            str = null;
        }
        String groupId = dVar.getGroupId();
        long customerId = dVar.getCustomerId();
        List orders2 = dVar.getOrders();
        if (orders2 == null || (aVar = (in.swiggy.android.tejas.feature.order.model.network.serialized.a) CollectionsKt.firstOrNull(orders2)) == null || (orderJobs = aVar.getOrderJobs()) == null || (bVar = (in.swiggy.android.tejas.feature.order.model.network.serialized.b) CollectionsKt.firstOrNull(orderJobs)) == null || (arrayList = bVar.getPaymentInfo()) == null) {
            arrayList = new ArrayList();
        }
        return new m(new n(groupId, customerId, arrayList2, arrayList, dVar.getCreationTime(), str));
    }
}
