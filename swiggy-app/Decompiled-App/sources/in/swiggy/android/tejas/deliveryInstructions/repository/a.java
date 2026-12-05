package in.swiggy.android.tejas.deliveryInstructions.repository;

import com.google.common.collect.ImmutableMap;
import com.google.gson.internal.c;
import in.swiggy.android.tejas.coroutineUtils.d;
import in.swiggy.android.tejas.deliveryInstructions.api.IEditOrderApi;
import in.swiggy.android.tejas.deliveryInstructions.api.ISingleOrderApi;
import in.swiggy.android.tejas.deliveryInstructions.e;
import in.swiggy.android.tejas.deliveryInstructions.f;
import in.swiggy.android.tejas.r;
import java.util.Map;
import kotlinx.coroutines.flow.g;
import kotlinx.coroutines.flow.n;
import org.jetbrains.annotations.NotNull;
import retrofit2.Response;

/* JADX INFO: loaded from: classes7.dex */
public final class a {

    @NotNull
    private final IEditOrderApi editOrderApi;

    @NotNull
    private final ISingleOrderApi singleOrderApi;

    @NotNull
    private final Map<Class<? extends d>, d> transformers;

    public a(IEditOrderApi iEditOrderApi, ISingleOrderApi iSingleOrderApi, ImmutableMap immutableMap) {
        immutableMap.getClass();
        this.editOrderApi = iEditOrderApi;
        this.singleOrderApi = iSingleOrderApi;
        this.transformers = immutableMap;
    }

    public final n a(e eVar) {
        eVar.getClass();
        r rVar = r.INSTANCE;
        g<Response<f>> gVarUpdateDeliveryInstructions = this.editOrderApi.updateDeliveryInstructions(eVar);
        d dVar = this.transformers.get(in.swiggy.android.tejas.deliveryInstructions.transformers.a.class);
        if (dVar != null) {
            return r.d(rVar, gVarUpdateDeliveryInstructions, null, (in.swiggy.android.tejas.deliveryInstructions.transformers.a) dVar, null, null, null, 118);
        }
        c.s("null cannot be cast to non-null type `in`.swiggy.android.tejas.deliveryInstructions.transformers.EditOrderResponseTransformer");
        return null;
    }
}
