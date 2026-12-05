package in.swiggy.android.pnrscan.network;

import kotlin.Metadata;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;
import retrofit2.Response;
import retrofit2.http.Body;
import retrofit2.http.POST;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J&\u0010\u0007\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00060\u00050\u00042\b\b\u0001\u0010\u0003\u001a\u00020\u0002H§@¢\u0006\u0004\b\u0007\u0010\b¨\u0006\tÀ\u0006\u0003"}, d2 = {"Lin/swiggy/android/pnrscan/network/a;", "", "Lin/swiggy/android/pnrscan/network/b;", "requestBody", "Lretrofit2/Response;", "Lin/swiggy/android/tejas/commons/api/models/a;", "Lin/swiggy/android/pnrscan/network/c;", "a", "(Lin/swiggy/android/pnrscan/network/b;Lkotlin/coroutines/d;)Ljava/lang/Object;", "pnr-scan"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public interface a {
    @POST("/api/v1/ai/analyze")
    Object a(@Body @NotNull b bVar, @NotNull kotlin.coroutines.d<? super Response<in.swiggy.android.tejas.commons.api.models.a<c>>> dVar);
}
