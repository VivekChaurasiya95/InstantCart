package in.swiggy.android.cappingsdk.data;

import com.swiggy.sand.frequency.frequencyservice.v1.UpdateCounterRequest;
import com.swiggy.sand.frequency.frequencyservice.v1.UpdateCounterResponse;
import in.swiggy.android.cappingsdk.data.models.f;
import in.swiggy.android.tejas.network.utils.l;
import kotlin.Metadata;
import kotlin.coroutines.d;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;
import retrofit2.Response;
import retrofit2.http.Body;
import retrofit2.http.POST;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J \u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\b\b\u0001\u0010\u0003\u001a\u00020\u0002H§@¢\u0006\u0004\b\u0006\u0010\u0007J \u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\b\b\u0001\u0010\u0003\u001a\u00020\bH§@¢\u0006\u0004\b\t\u0010\n¨\u0006\u000bÀ\u0006\u0003"}, d2 = {"Lin/swiggy/android/cappingsdk/data/c;", "", "Lcom/swiggy/sand/frequency/frequencyservice/v1/UpdateCounterRequest;", "syncRequest", "Lretrofit2/Response;", "Lcom/swiggy/sand/frequency/frequencyservice/v1/UpdateCounterResponse;", "b", "(Lcom/swiggy/sand/frequency/frequencyservice/v1/UpdateCounterRequest;Lkotlin/coroutines/d;)Ljava/lang/Object;", "Lin/swiggy/android/cappingsdk/data/models/f;", "a", "(Lin/swiggy/android/cappingsdk/data/models/f;Lkotlin/coroutines/d;)Ljava/lang/Object;", "frequency-capping"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public interface c {
    @POST("/api/v1/json/update_frequency_counter")
    @l
    Object a(@Body @NotNull f fVar, @NotNull d<? super Response<UpdateCounterResponse>> dVar);

    @in.swiggy.android.tejas.network.utils.c
    @POST("/api/v1/update_frequency_counter")
    Object b(@Body @NotNull UpdateCounterRequest updateCounterRequest, @NotNull d<? super Response<UpdateCounterResponse>> dVar);
}
