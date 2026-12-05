package in.swiggy.android.tejas.feature.offers;

import in.swiggy.android.deeplinks.processor.DineoutDigitalMenuDeeplinkProcessor;
import kotlin.Metadata;
import kotlin.coroutines.d;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;
import retrofit2.Response;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u0006\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\bf\u0018\u00002\u00020\u0001J>\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\n0\t2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0002H¦@¢\u0006\u0004\b\u000b\u0010\fJF\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\n0\t2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u00022\u0006\u0010\r\u001a\u00020\u0005H¦@¢\u0006\u0004\b\u000e\u0010\u000f¨\u0006\u0010À\u0006\u0003"}, d2 = {"Lin/swiggy/android/tejas/feature/offers/IOfferV2ResultAPI;", "", "", "lat", "lng", "", "sourcePage", DineoutDigitalMenuDeeplinkProcessor.EXTRA_RESTAURANT_ID, "cartValue", "Lretrofit2/Response;", "Lcom/swiggy/gandalf/widgets/v2/Response;", "getV2CouponList", "(DDLjava/lang/String;Ljava/lang/String;DLkotlin/coroutines/d;)Ljava/lang/Object;", "dealCategory", "getV3DineoutCouponList", "(DDLjava/lang/String;Ljava/lang/String;DLjava/lang/String;Lkotlin/coroutines/d;)Ljava/lang/Object;", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public interface IOfferV2ResultAPI {
    Object getV2CouponList(double d2, double d3, @NotNull String str, @NotNull String str2, double d4, @NotNull d<? super Response<com.swiggy.gandalf.widgets.v2.Response>> dVar);

    Object getV3DineoutCouponList(double d2, double d3, @NotNull String str, @NotNull String str2, double d4, @NotNull String str3, @NotNull d<? super Response<com.swiggy.gandalf.widgets.v2.Response>> dVar);
}
