package in.swiggy.android.dovoucher.api;

import in.swiggy.android.tejas.network.utils.k;
import in.swiggy.android.tejas.network.utils.l;
import kotlin.Metadata;
import kotlinx.coroutines.flow.g;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;
import retrofit2.Response;
import retrofit2.http.GET;
import retrofit2.http.Path;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\bf\u0018\u00002\u00020\u0001J/\u0010\b\u001a\u0018\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00060\u00050\u0004j\b\u0012\u0004\u0012\u00020\u0006`\u00072\b\b\u0001\u0010\u0003\u001a\u00020\u0002H'¢\u0006\u0004\b\b\u0010\tJ/\u0010\n\u001a\u0018\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00060\u00050\u0004j\b\u0012\u0004\u0012\u00020\u0006`\u00072\b\b\u0001\u0010\u0003\u001a\u00020\u0002H'¢\u0006\u0004\b\n\u0010\t¨\u0006\u000bÀ\u0006\u0003"}, d2 = {"Lin/swiggy/android/dovoucher/api/a;", "", "", "voucherId", "Lkotlinx/coroutines/flow/g;", "Lretrofit2/Response;", "Lcom/swiggy/gandalf/widgets/v2/Response;", "Lin/swiggy/android/tejas/api/ProtoResponseFlow;", "b", "(Ljava/lang/String;)Lkotlinx/coroutines/flow/g;", "a", "dineout-api"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public interface a {
    @GET("/api/v1/entity/DINECASH_DEAL_DETAIL/{voucherId}/json")
    @l
    @NotNull
    g<Response<com.swiggy.gandalf.widgets.v2.Response>> a(@Path("voucherId") @NotNull String voucherId);

    @k
    @GET("/api/v1/entity/DINECASH_DEAL_DETAIL/{voucherId}")
    @NotNull
    g<Response<com.swiggy.gandalf.widgets.v2.Response>> b(@Path("voucherId") @NotNull String voucherId);
}
