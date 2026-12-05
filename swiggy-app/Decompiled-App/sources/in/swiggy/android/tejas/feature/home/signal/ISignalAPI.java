package in.swiggy.android.tejas.feature.home.signal;

import in.swiggy.android.tejas.network.utils.l;
import kotlin.Metadata;
import kotlin.coroutines.d;
import okhttp3.ResponseBody;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;
import retrofit2.Response;
import retrofit2.http.Body;
import retrofit2.http.PUT;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J \u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\b\b\u0001\u0010\u0003\u001a\u00020\u0002H§@¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\bÀ\u0006\u0003"}, d2 = {"Lin/swiggy/android/tejas/feature/home/signal/ISignalAPI;", "", "Lin/swiggy/android/tejas/feature/home/signal/b;", "request", "Lretrofit2/Response;", "Lokhttp3/ResponseBody;", "callSignalAPI", "(Lin/swiggy/android/tejas/feature/home/signal/b;Lkotlin/coroutines/d;)Ljava/lang/Object;", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public interface ISignalAPI {
    @PUT("api/v1/profiling/attributes")
    @l
    Object callSignalAPI(@Body @NotNull b bVar, @NotNull d<? super Response<ResponseBody>> dVar);
}
