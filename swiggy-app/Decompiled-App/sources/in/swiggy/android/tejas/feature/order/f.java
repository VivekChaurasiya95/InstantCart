package in.swiggy.android.tejas.feature.order;

import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public final class f implements in.swiggy.android.tejas.commons.transformers.c {

    @NotNull
    private final e serializedOrderResponseBodyTransformer;

    public f(e eVar) {
        this.serializedOrderResponseBodyTransformer = eVar;
    }

    @Override // in.swiggy.android.tejas.commons.transformers.c
    public final Object transform(Object obj) {
        in.swiggy.android.tejas.feature.order.model.network.serialized.c cVar = (in.swiggy.android.tejas.feature.order.model.network.serialized.c) obj;
        cVar.getClass();
        in.swiggy.android.tejas.feature.order.model.network.serialized.d body = cVar.getBody();
        if (body != null) {
            return this.serializedOrderResponseBodyTransformer.transform(body);
        }
        return null;
    }
}
