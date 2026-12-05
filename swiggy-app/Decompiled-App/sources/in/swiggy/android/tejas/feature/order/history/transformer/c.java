package in.swiggy.android.tejas.feature.order.history.transformer;

import com.swiggy.gandalf.widgets.v2.ProductOrderDetails;
import in.swiggy.android.tejas.feature.order.history.model.g;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public final class c implements in.swiggy.android.tejas.commons.transformers.c {

    @NotNull
    private final in.swiggy.android.tejas.commons.transformers.c orderDetailTransformer;

    public c(d dVar) {
        this.orderDetailTransformer = dVar;
    }

    @Override // in.swiggy.android.tejas.commons.transformers.c
    public final Object transform(Object obj) {
        ProductOrderDetails productOrderDetails = (ProductOrderDetails) obj;
        productOrderDetails.getClass();
        in.swiggy.android.tejas.oldapi.models.order.f fVar = (in.swiggy.android.tejas.oldapi.models.order.f) this.orderDetailTransformer.transform(productOrderDetails);
        if (fVar != null) {
            return new g(fVar);
        }
        return null;
    }
}
