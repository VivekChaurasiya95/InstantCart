package in.swiggy.android.tejas.feature.relevance;

import io.reactivex.t;
import kotlin.Metadata;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;
import retrofit2.Response;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0006\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J?\u0010\u000b\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\n0\t0\b2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u00042\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0001H&¢\u0006\u0004\b\u000b\u0010\f¨\u0006\rÀ\u0006\u0003"}, d2 = {"Lin/swiggy/android/tejas/feature/relevance/IRelevanceResultsAPI;", "", "", "sectionId", "", in.swiggy.android.tejas.feature.swiggygoogle.swiggyplacesearch.b.LATITUDE, in.swiggy.android.tejas.feature.swiggygoogle.swiggyplacesearch.b.LONGITUDE, "requestBody", "Lio/reactivex/t;", "Lretrofit2/Response;", "Lcom/swiggy/gandalf/widgets/v2/Response;", "getRelevantItems", "(Ljava/lang/String;DDLjava/lang/Object;)Lio/reactivex/t;", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public interface IRelevanceResultsAPI {
    static /* synthetic */ t getRelevantItems$default(IRelevanceResultsAPI iRelevanceResultsAPI, String str, double d2, double d3, Object obj, int i2, Object obj2) {
        if (obj2 != null) {
            kotlinx.io.a.y("Super calls with default arguments not supported in this target, function: getRelevantItems");
            return null;
        }
        if ((i2 & 8) != 0) {
            obj = null;
        }
        return iRelevanceResultsAPI.getRelevantItems(str, d2, d3, obj);
    }

    @NotNull
    t<Response<com.swiggy.gandalf.widgets.v2.Response>> getRelevantItems(@NotNull String sectionId, double latitude, double longitude, Object requestBody);
}
