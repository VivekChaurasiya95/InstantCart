package in.swiggy.android.tejas.feature.order;

import in.swiggy.android.searchpagecommons.l;
import in.swiggy.android.tejas.feature.order.model.network.m;
import io.reactivex.internal.operators.flowable.c0;
import io.reactivex.internal.operators.flowable.k0;
import io.reactivex.internal.operators.flowable.z;
import org.jetbrains.annotations.NotNull;
import retrofit2.Response;

/* JADX INFO: loaded from: classes7.dex */
public final class b {

    @NotNull
    private final in.swiggy.android.tejas.c api;

    @NotNull
    private final in.swiggy.android.tejas.commons.transformers.c serializedTransformer;

    public b(in.swiggy.android.tejas.c cVar, in.swiggy.android.tejas.commons.transformers.c cVar2) {
        cVar2.getClass();
        this.api = cVar;
        this.serializedTransformer = cVar2;
    }

    public static m a(b bVar, in.swiggy.android.tejas.feature.order.model.network.serialized.c cVar) {
        cVar.getClass();
        return (m) bVar.serializedTransformer.transform(cVar);
    }

    public final io.reactivex.internal.operators.single.b b(String str) {
        str.getClass();
        io.reactivex.d<Response<in.swiggy.android.tejas.feature.order.model.network.serialized.c>> orderByJobId = this.api.getOrderByJobId(str);
        l lVar = new l(new in.swiggy.android.tejas.feature.dishfirst.b(17), 29);
        orderByJobId.getClass();
        return new io.reactivex.internal.operators.single.b(new k0(new z(new c0(orderByJobId, lVar, 2), new a(0, new in.swiggy.android.tejas.feature.dishfirst.b(18)))), new a(1, new in.swiggy.android.swiggylynx.webchromeclient.a(this, 2)), 2);
    }
}
