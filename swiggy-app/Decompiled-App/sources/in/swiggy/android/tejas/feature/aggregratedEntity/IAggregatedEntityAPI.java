package in.swiggy.android.tejas.feature.aggregratedEntity;

import in.swiggy.android.tejas.network.utils.k;
import in.swiggy.android.tejas.network.utils.l;
import kotlin.Metadata;
import kotlin.coroutines.d;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;
import retrofit2.Response;
import retrofit2.http.Body;
import retrofit2.http.POST;
import retrofit2.http.Path;
import retrofit2.http.Query;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\bf\u0018\u00002\u00020\u0001J>\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\u00072\b\b\u0001\u0010\u0003\u001a\u00020\u00022\b\b\u0001\u0010\u0004\u001a\u00020\u00022\b\b\u0001\u0010\u0005\u001a\u00020\u00022\b\b\u0001\u0010\u0006\u001a\u00020\u0001H§@¢\u0006\u0004\b\t\u0010\nJ>\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\b0\u00072\b\b\u0001\u0010\u0003\u001a\u00020\u00022\b\b\u0001\u0010\u0004\u001a\u00020\u00022\b\b\u0001\u0010\u0005\u001a\u00020\u00022\b\b\u0001\u0010\u0006\u001a\u00020\u0001H§@¢\u0006\u0004\b\u000b\u0010\n¨\u0006\fÀ\u0006\u0003"}, d2 = {"Lin/swiggy/android/tejas/feature/aggregratedEntity/IAggregatedEntityAPI;", "", "", "pageIdentifier", in.swiggy.android.tejas.feature.swiggygoogle.swiggyplacesearch.b.LATITUDE, in.swiggy.android.tejas.feature.swiggygoogle.swiggyplacesearch.b.LONGITUDE, "collectionRequest", "Lretrofit2/Response;", "Lcom/swiggy/gandalf/widgets/v2/Response;", "getAggregatedEntityProto", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Object;Lkotlin/coroutines/d;)Ljava/lang/Object;", "getAggregatedEntityJson", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public interface IAggregatedEntityAPI {
    @POST("/api/v1/json/aggregated-entity/{pageIdentifier}")
    @l
    Object getAggregatedEntityJson(@Path("pageIdentifier") @NotNull String str, @NotNull @Query("lat") String str2, @NotNull @Query("lng") String str3, @Body @NotNull Object obj, @NotNull d<? super Response<com.swiggy.gandalf.widgets.v2.Response>> dVar);

    @k
    @POST("/api/v1/aggregated-entity/{pageIdentifier}")
    Object getAggregatedEntityProto(@Path("pageIdentifier") @NotNull String str, @NotNull @Query("lat") String str2, @NotNull @Query("lng") String str3, @Body @NotNull Object obj, @NotNull d<? super Response<com.swiggy.gandalf.widgets.v2.Response>> dVar);
}
