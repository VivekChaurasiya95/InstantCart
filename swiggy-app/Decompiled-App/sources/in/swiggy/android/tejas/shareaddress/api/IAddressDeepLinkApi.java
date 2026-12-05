package in.swiggy.android.tejas.shareaddress.api;

import in.swiggy.android.tejas.commons.api.models.a;
import in.swiggy.android.tejas.shareaddress.b;
import io.reactivex.d;
import kotlin.Metadata;
import kotlinx.coroutines.flow.g;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;
import retrofit2.Response;
import retrofit2.http.GET;
import retrofit2.http.Query;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\bf\u0018\u0000 \u00102\u00020\u0001:\u0001\u0011J5\u0010\t\u001a\u001e\u0012\u0010\u0012\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00070\u00060\u00050\u0004j\b\u0012\u0004\u0012\u00020\u0007`\b2\b\b\u0001\u0010\u0003\u001a\u00020\u0002H'¢\u0006\u0004\b\t\u0010\nJ+\u0010\f\u001a\u0014\u0012\u0010\u0012\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00070\u00060\u00050\u000b2\b\b\u0001\u0010\u0003\u001a\u00020\u0002H'¢\u0006\u0004\b\f\u0010\rJ&\u0010\u000e\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00070\u00060\u00052\b\b\u0001\u0010\u0003\u001a\u00020\u0002H§@¢\u0006\u0004\b\u000e\u0010\u000f¨\u0006\u0012À\u0006\u0003"}, d2 = {"Lin/swiggy/android/tejas/shareaddress/api/IAddressDeepLinkApi;", "", "", "addressId", "Lkotlinx/coroutines/flow/g;", "Lretrofit2/Response;", "Lin/swiggy/android/tejas/commons/api/models/a;", "Lin/swiggy/android/tejas/shareaddress/b;", "Lin/swiggy/android/tejas/api/RetroResponseFlow;", "getAddressDeepLink", "(Ljava/lang/String;)Lkotlinx/coroutines/flow/g;", "Lio/reactivex/d;", "getAddressDeepLinkRx", "(Ljava/lang/String;)Lio/reactivex/d;", "getAddressDeepLinkRxV2", "(Ljava/lang/String;Lkotlin/coroutines/d;)Ljava/lang/Object;", "Companion", "a", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public interface IAddressDeepLinkApi {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = Companion.$$INSTANCE;

    /* JADX INFO: renamed from: in.swiggy.android.tejas.shareaddress.api.IAddressDeepLinkApi$a, reason: from kotlin metadata */
    public static final class Companion {
        static final /* synthetic */ Companion $$INSTANCE = new Companion();

        @NotNull
        private static final String GET_ADDRESS_DEEPLINK_API = "getlink/v1";

        private Companion() {
        }
    }

    @GET("getlink/v1")
    @NotNull
    g<Response<a<b>>> getAddressDeepLink(@NotNull @Query("aid") String addressId);

    @GET("getlink/v1")
    @NotNull
    d<Response<a<b>>> getAddressDeepLinkRx(@NotNull @Query("aid") String addressId);

    @GET("getlink/v1")
    Object getAddressDeepLinkRxV2(@NotNull @Query("aid") String str, @NotNull kotlin.coroutines.d<? super Response<a<b>>> dVar);
}
