package in.swiggy.android.tejas.feature.orderdetails;

import in.swiggy.android.tejas.feature.order.model.network.m;
import in.swiggy.android.tejas.feature.order.model.network.o;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public final class a {

    @NotNull
    private final in.swiggy.android.tejas.feature.order.b orderManger;

    @NotNull
    private final in.swiggy.android.tejas.commons.transformers.c transformer;

    public a(in.swiggy.android.tejas.feature.order.b bVar, in.swiggy.android.tejas.commons.transformers.c cVar) {
        cVar.getClass();
        this.orderManger = bVar;
        this.transformer = cVar;
    }

    public static DashOrderDetails a(a aVar, m mVar) {
        mVar.getClass();
        return (DashOrderDetails) aVar.transformer.transform(new o(mVar, 4));
    }

    public final io.reactivex.internal.operators.single.b b(String str) {
        str.getClass();
        return new io.reactivex.internal.operators.single.b(this.orderManger.b(str), new in.swiggy.android.tejas.feature.order.a(6, new in.swiggy.android.swiggylynx.webchromeclient.a(this, 3)), 2);
    }
}
