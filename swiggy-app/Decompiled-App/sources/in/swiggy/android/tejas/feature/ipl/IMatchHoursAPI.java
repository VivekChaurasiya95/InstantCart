package in.swiggy.android.tejas.feature.ipl;

import in.swiggy.android.tejas.commons.api.models.a;
import in.swiggy.android.tejas.feature.matchhours.c;
import in.swiggy.android.tejas.feature.matchhours.e;
import in.swiggy.android.tejas.feature.matchhours.f;
import kotlin.Metadata;
import kotlin.coroutines.d;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;
import retrofit2.http.Body;
import retrofit2.http.GET;
import retrofit2.http.POST;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J\u0016\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002H§@¢\u0006\u0004\b\u0004\u0010\u0005J \u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\u00022\b\b\u0001\u0010\u0007\u001a\u00020\u0006H§@¢\u0006\u0004\b\t\u0010\n¨\u0006\u000bÀ\u0006\u0003"}, d2 = {"Lin/swiggy/android/tejas/feature/ipl/IMatchHoursAPI;", "", "Lin/swiggy/android/tejas/commons/api/models/a;", "Lin/swiggy/android/tejas/feature/matchhours/c;", "fetchMatchState", "(Lkotlin/coroutines/d;)Ljava/lang/Object;", "Lin/swiggy/android/tejas/feature/matchhours/e;", "request", "Lin/swiggy/android/tejas/feature/matchhours/f;", "fetchMultiEventStatus", "(Lin/swiggy/android/tejas/feature/matchhours/e;Lkotlin/coroutines/d;)Ljava/lang/Object;", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public interface IMatchHoursAPI {
    @GET("api/v1/cricket/match-status")
    Object fetchMatchState(@NotNull d<? super a<c>> dVar);

    @POST("api/v1/events/event-status")
    Object fetchMultiEventStatus(@Body @NotNull e eVar, @NotNull d<? super a<f>> dVar);
}
