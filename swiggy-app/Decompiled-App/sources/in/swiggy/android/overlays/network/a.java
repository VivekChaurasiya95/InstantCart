package in.swiggy.android.overlays.network;

import com.swiggy.sf.foundation.gateway.v1.OverlayPollingRequest;
import com.swiggy.sf.foundation.gateway.v1.OverlayResponse;
import kotlin.Metadata;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;
import retrofit2.Response;
import retrofit2.http.Body;
import retrofit2.http.GET;
import retrofit2.http.POST;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\bf\u0018\u00002\u00020\u0001J\u0016\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002H§@¢\u0006\u0004\b\u0004\u0010\u0005J \u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00030\u00022\b\b\u0001\u0010\u0007\u001a\u00020\u0006H§@¢\u0006\u0004\b\b\u0010\t¨\u0006\nÀ\u0006\u0003"}, d2 = {"Lin/swiggy/android/overlays/network/a;", "", "Lretrofit2/Response;", "Lcom/swiggy/sf/foundation/gateway/v1/OverlayResponse;", "b", "(Lkotlin/coroutines/d;)Ljava/lang/Object;", "Lcom/swiggy/sf/foundation/gateway/v1/OverlayPollingRequest;", "overlayPollingRequest", "a", "(Lcom/swiggy/sf/foundation/gateway/v1/OverlayPollingRequest;Lkotlin/coroutines/d;)Ljava/lang/Object;", "overlays"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public interface a {
    @POST("/api/v1/overlays/poll")
    Object a(@Body @NotNull OverlayPollingRequest overlayPollingRequest, @NotNull kotlin.coroutines.d<? super Response<OverlayResponse>> dVar);

    @GET("/api/v1/overlays")
    Object b(@NotNull kotlin.coroutines.d<? super Response<OverlayResponse>> dVar);
}
