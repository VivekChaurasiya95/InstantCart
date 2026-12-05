package in.swiggy.android.feature.rating.sampling.repository;

import in.juspay.hypersdk.core.PaymentConstants;
import in.swiggy.android.feature.rating.sampling.data.g;
import in.swiggy.android.feature.rating.sampling.data.i;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.d;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;
import retrofit2.Response;
import retrofit2.http.Body;
import retrofit2.http.GET;
import retrofit2.http.POST;
import retrofit2.http.Url;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J \u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\b\b\u0001\u0010\u0003\u001a\u00020\u0002H§@¢\u0006\u0004\b\u0006\u0010\u0007J*\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\n0\u00042\b\b\u0001\u0010\u0003\u001a\u00020\u00022\b\b\u0001\u0010\t\u001a\u00020\bH§@¢\u0006\u0004\b\u000b\u0010\f¨\u0006\rÀ\u0006\u0003"}, d2 = {"Lin/swiggy/android/feature/rating/sampling/repository/a;", "", "", PaymentConstants.URL, "Lretrofit2/Response;", "Lin/swiggy/android/feature/rating/sampling/data/g;", "a", "(Ljava/lang/String;Lkotlin/coroutines/d;)Ljava/lang/Object;", "Lin/swiggy/android/feature/rating/sampling/data/i;", "request", "", "b", "(Ljava/lang/String;Lin/swiggy/android/feature/rating/sampling/data/i;Lkotlin/coroutines/d;)Ljava/lang/Object;", "commonapp"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public interface a {
    @GET
    Object a(@Url @NotNull String str, @NotNull d<? super Response<g>> dVar);

    @POST
    Object b(@Url @NotNull String str, @Body @NotNull i iVar, @NotNull d<? super Response<Unit>> dVar);
}
