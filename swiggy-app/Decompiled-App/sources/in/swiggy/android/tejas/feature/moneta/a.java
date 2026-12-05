package in.swiggy.android.tejas.feature.moneta;

import in.swiggy.android.searchpagecommons.l;
import io.reactivex.d;
import io.reactivex.internal.operators.flowable.c0;
import io.reactivex.internal.operators.flowable.k0;
import io.reactivex.internal.operators.single.b;
import org.jetbrains.annotations.NotNull;
import retrofit2.Response;

/* JADX INFO: loaded from: classes7.dex */
public final class a {

    @NotNull
    private final IMonetaAPI api;

    public a(IMonetaAPI iMonetaAPI) {
        this.api = iMonetaAPI;
    }

    public final b a(String str, in.swiggy.android.tejas.feature.moneta.model.a aVar) {
        d<Response<in.swiggy.android.tejas.commons.api.models.a>> dVarUpdateOrderStatus = this.api.updateOrderStatus(str, aVar);
        l lVar = new l(new in.swiggy.android.tejas.feature.dishfirst.b(15), 27);
        dVarUpdateOrderStatus.getClass();
        return new b(new k0(new c0(dVarUpdateOrderStatus, lVar, 2)), new l(new in.swiggy.android.tejas.feature.dishfirst.b(16), 28), 2);
    }
}
