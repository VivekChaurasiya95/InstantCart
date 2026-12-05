package in.swiggy.android.tejas.feature.order;

import in.swiggy.android.tejas.feature.order.model.network.j;
import in.swiggy.android.tejas.feature.order.model.network.l;
import in.swiggy.android.tejas.feature.order.model.network.r;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public final class d implements in.swiggy.android.tejas.commons.transformers.c {

    @NotNull
    private final in.swiggy.android.commons.utils.gson.c gson;

    public d(in.swiggy.android.commons.utils.gson.c cVar) {
        cVar.getClass();
        this.gson = cVar;
    }

    @Override // in.swiggy.android.tejas.commons.transformers.c
    public final Object transform(Object obj) {
        in.swiggy.android.tejas.feature.order.model.network.serialized.b bVar = (in.swiggy.android.tejas.feature.order.model.network.serialized.b) obj;
        bVar.getClass();
        return new l(bVar.getJobId(), bVar.getMerchantId(), bVar.getStatus(), (j) this.gson.a(bVar.getMetadata(), j.class), (r) this.gson.a(bVar.getStatusMeta(), r.class), (in.swiggy.android.tejas.feature.order.model.network.d) this.gson.a(bVar.getCustomerMeta(), in.swiggy.android.tejas.feature.order.model.network.d.class), bVar.getCreationTime(), bVar.getUpdatedTime());
    }
}
