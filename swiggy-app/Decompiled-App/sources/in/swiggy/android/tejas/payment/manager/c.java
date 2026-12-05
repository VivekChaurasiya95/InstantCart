package in.swiggy.android.tejas.payment.manager;

import com.payu.threedsbase.constants.APIConstants;
import in.swiggy.android.commons.utils.k;
import in.swiggy.android.tejas.api.e;
import in.swiggy.android.tejas.payment.IDashPaymentApi;
import in.swiggy.android.tejas.payment.IPaymentApi;
import in.swiggy.android.tejas.payment.IPaymentV2Api;
import in.swiggy.android.tejas.payment.model.placeorder.f;
import io.reactivex.internal.operators.flowable.z;
import java.util.Locale;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import retrofit2.Response;

/* JADX INFO: loaded from: classes.dex */
public final class c {

    @NotNull
    private final IDashPaymentApi dashPaymentApi;

    @NotNull
    private final in.swiggy.android.tejas.api.c errorChecker;

    @NotNull
    private final in.swiggy.android.tejas.commons.transformers.c errorTransformer;

    @NotNull
    private final IPaymentV2Api payment2Api;

    @NotNull
    private final IPaymentApi paymentApi;

    @NotNull
    private final in.swiggy.android.tejas.commons.transformers.c transformer;

    public c(IPaymentApi iPaymentApi, IPaymentV2Api iPaymentV2Api, IDashPaymentApi iDashPaymentApi, in.swiggy.android.tejas.api.d dVar, in.swiggy.android.tejas.commons.transformers.c cVar, in.swiggy.android.tejas.commons.transformers.c cVar2) {
        cVar.getClass();
        cVar2.getClass();
        this.paymentApi = iPaymentApi;
        this.payment2Api = iPaymentV2Api;
        this.dashPaymentApi = iDashPaymentApi;
        this.errorChecker = dVar;
        this.transformer = cVar;
        this.errorTransformer = cVar2;
    }

    public static k a(c cVar, Response response) {
        response.getClass();
        return e.c(response, new in.swiggy.android.perfkit.perfprofiling.network.a(20), cVar.errorChecker, cVar.transformer, cVar.errorTransformer);
    }

    public static k b(c cVar, Response response) {
        response.getClass();
        return e.b(response, new in.swiggy.android.perfkit.perfprofiling.network.a(19), cVar.errorChecker, cVar.transformer, cVar.errorTransformer);
    }

    public static k c(c cVar, Response response) {
        response.getClass();
        return e.a(response, new in.swiggy.android.perfkit.perfprofiling.network.a(21), cVar.errorChecker, cVar.transformer, cVar.errorTransformer);
    }

    public final io.reactivex.d d() {
        return this.dashPaymentApi.makeConfirmPayment(new f());
    }

    public final z e(String str) {
        io.reactivex.d<Response<in.swiggy.android.tejas.commons.api.models.a<in.swiggy.android.tejas.payment.model.placeorder.d>>> dVarConfirmOrder = this.paymentApi.confirmOrder(null, str);
        b bVar = new b(new a(this, 2), 1);
        dVarConfirmOrder.getClass();
        return new z(dVarConfirmOrder, bVar);
    }

    public final z f(String str, Map map, Map map2, Map map3, String str2, boolean z) {
        map.getClass();
        String upperCase = null;
        if (z) {
            if (str2 != null) {
                upperCase = str2.toUpperCase(Locale.ROOT);
                upperCase.getClass();
            }
            boolean zE = Intrinsics.e(upperCase, APIConstants.HTTP_REQUEST_TYPE_GET);
            IPaymentApi iPaymentApi = this.paymentApi;
            io.reactivex.d<Response<in.swiggy.android.tejas.api.models.c<in.swiggy.android.tejas.commons.api.models.a<in.swiggy.android.tejas.payment.model.placeorder.d>, in.swiggy.android.tejas.payment.model.placeorder.d>>> orderConfirmationV2 = zE ? iPaymentApi.getOrderConfirmationV2(str, map, map2, map3) : iPaymentApi.postOrderConfirmationV2(str, map, map2, map3);
            in.swiggy.android.tejas.feature.order.a aVar = new in.swiggy.android.tejas.feature.order.a(29, new a(this, 0));
            orderConfirmationV2.getClass();
            return new z(orderConfirmationV2, aVar);
        }
        if (str2 != null) {
            upperCase = str2.toUpperCase(Locale.ROOT);
            upperCase.getClass();
        }
        boolean zE2 = Intrinsics.e(upperCase, APIConstants.HTTP_REQUEST_TYPE_GET);
        IPaymentApi iPaymentApi2 = this.paymentApi;
        io.reactivex.d<Response<in.swiggy.android.tejas.api.models.b<in.swiggy.android.tejas.commons.api.models.a<in.swiggy.android.tejas.payment.model.placeorder.d>>>> orderConfirmation = zE2 ? iPaymentApi2.getOrderConfirmation(str, map, map2, map3) : iPaymentApi2.postOrderConfirmation(str, map, map2, map3);
        b bVar = new b(new a(this, 1), 0);
        orderConfirmation.getClass();
        return new z(orderConfirmation, bVar);
    }

    public final io.reactivex.d g(String str) {
        return this.payment2Api.getAuthTokenForJuspayV3(str);
    }
}
