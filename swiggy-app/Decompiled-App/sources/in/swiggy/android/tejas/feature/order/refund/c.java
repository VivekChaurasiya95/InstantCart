package in.swiggy.android.tejas.feature.order.refund;

import in.swiggy.android.tejas.feature.order.refund.api.IDashRefundDetailsApi;
import in.swiggy.android.tejas.feature.order.refund.api.IRefundDetailsApi;
import io.reactivex.internal.operators.maybe.e;
import io.reactivex.t;
import java.util.Map;
import org.jetbrains.annotations.NotNull;
import retrofit2.Response;

/* JADX INFO: loaded from: classes7.dex */
public final class c {

    @NotNull
    private final IDashRefundDetailsApi dashRefundApi;

    @NotNull
    private final IRefundDetailsApi refundDetailsApi;

    public c(IRefundDetailsApi iRefundDetailsApi, IDashRefundDetailsApi iDashRefundDetailsApi) {
        this.refundDetailsApi = iRefundDetailsApi;
        this.dashRefundApi = iDashRefundDetailsApi;
    }

    public static e c(t tVar) {
        in.swiggy.android.tejas.feature.order.a aVar = new in.swiggy.android.tejas.feature.order.a(3, new in.swiggy.android.tejas.feature.dishfirst.b(21));
        tVar.getClass();
        return new e(new io.reactivex.internal.operators.maybe.b(new io.reactivex.internal.operators.maybe.b(new io.reactivex.internal.operators.maybe.c(tVar, aVar), new in.swiggy.android.tejas.feature.order.a(4, new in.swiggy.android.tejas.feature.dishfirst.b(22)), 0), new in.swiggy.android.tejas.feature.order.a(5, new in.swiggy.android.tejas.feature.dishfirst.b(23)), 1), 0);
    }

    public final e a(String str) {
        str.getClass();
        return c(this.dashRefundApi.getDashRefundDetails(str));
    }

    public final e b(String str) {
        str.getClass();
        return c(this.refundDetailsApi.getRefundDetails(str));
    }

    public final e d(Map map) {
        t<Response<in.swiggy.android.tejas.commons.api.models.b>> tVarUpdateRefundFeedback = this.refundDetailsApi.updateRefundFeedback(map);
        in.swiggy.android.tejas.feature.order.a aVar = new in.swiggy.android.tejas.feature.order.a(2, new in.swiggy.android.tejas.feature.dishfirst.b(19));
        tVarUpdateRefundFeedback.getClass();
        return new e(new io.reactivex.internal.operators.maybe.b(new io.reactivex.internal.operators.maybe.c(tVarUpdateRefundFeedback, aVar), new in.swiggy.android.perfkit.perfprofiling.network.a(17, new in.swiggy.android.tejas.feature.dishfirst.b(20)), 1), 0);
    }
}
