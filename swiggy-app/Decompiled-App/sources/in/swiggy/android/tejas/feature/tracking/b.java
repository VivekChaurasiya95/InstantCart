package in.swiggy.android.tejas.feature.tracking;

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
    private final in.swiggy.android.tejas.commons.transformers.c transformer;

    public b(in.swiggy.android.tejas.c cVar, in.swiggy.android.tejas.commons.transformers.c cVar2) {
        cVar2.getClass();
        this.api = cVar;
        this.transformer = cVar2;
    }

    public static in.swiggy.android.tejas.feature.tracking.model.consumable.c a(b bVar, in.swiggy.android.tejas.commons.api.models.a aVar) {
        aVar.getClass();
        return (in.swiggy.android.tejas.feature.tracking.model.consumable.c) bVar.transformer.transform(aVar);
    }

    public final io.reactivex.internal.operators.single.b b(String str) {
        str.getClass();
        io.reactivex.d<Response<in.swiggy.android.tejas.commons.api.models.a<in.swiggy.android.tejas.feature.tracking.model.network.e>>> dVarF = this.api.f(str);
        in.swiggy.android.tejas.feature.order.a aVar = new in.swiggy.android.tejas.feature.order.a(22, new a(0));
        dVarF.getClass();
        return new io.reactivex.internal.operators.single.b(new k0(new z(new c0(dVarF, aVar, 2), new in.swiggy.android.tejas.feature.order.a(23, new a(1)))), new in.swiggy.android.tejas.feature.order.a(24, new in.swiggy.android.swiggylynx.webchromeclient.a(this, 5)), 2);
    }

    public final k0 c(String str) {
        io.reactivex.d<in.swiggy.android.tejas.commons.api.models.b> dVarG = this.api.g(str);
        dVarG.getClass();
        return new k0(dVarG);
    }
}
