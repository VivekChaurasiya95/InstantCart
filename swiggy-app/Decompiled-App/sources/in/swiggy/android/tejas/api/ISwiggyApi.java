package in.swiggy.android.tejas.api;

import in.swiggy.android.tejas.commons.feature.tracking.cards.model.CardList;
import in.swiggy.android.tejas.commons.feature.tracking.cards.model.CardRequest;
import kotlin.Metadata;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;
import retrofit2.Response;
import retrofit2.http.Body;
import retrofit2.http.POST;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J+\u0010\b\u001a\u0014\u0012\u0010\u0012\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00070\u00060\u00050\u00042\b\b\u0001\u0010\u0003\u001a\u00020\u0002H'¢\u0006\u0004\b\b\u0010\t¨\u0006\nÀ\u0006\u0003"}, d2 = {"Lin/swiggy/android/tejas/api/ISwiggyApi;", "", "Lin/swiggy/android/tejas/commons/feature/tracking/cards/model/CardRequest;", "cardRequest", "Lio/reactivex/d;", "Lretrofit2/Response;", "Lin/swiggy/android/tejas/commons/api/models/a;", "Lin/swiggy/android/tejas/commons/feature/tracking/cards/model/CardList;", "getTrackCardList", "(Lin/swiggy/android/tejas/commons/feature/tracking/cards/model/CardRequest;)Lio/reactivex/d;", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public interface ISwiggyApi {
    @POST("api/v1/track/card")
    @NotNull
    io.reactivex.d<Response<in.swiggy.android.tejas.commons.api.models.a<CardList>>> getTrackCardList(@Body @NotNull CardRequest cardRequest);
}
