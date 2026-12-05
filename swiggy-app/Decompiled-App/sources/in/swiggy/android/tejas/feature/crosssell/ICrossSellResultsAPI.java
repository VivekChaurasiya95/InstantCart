package in.swiggy.android.tejas.feature.crosssell;

import in.swiggy.android.tejas.feature.crosssell.model.a;
import kotlin.Metadata;
import kotlin.coroutines.d;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;
import retrofit2.Response;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u0006\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J.\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\u00072\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u0005H¦@¢\u0006\u0004\b\t\u0010\n¨\u0006\u000bÀ\u0006\u0003"}, d2 = {"Lin/swiggy/android/tejas/feature/crosssell/ICrossSellResultsAPI;", "", "", "lat", "lng", "Lin/swiggy/android/tejas/feature/crosssell/model/a;", "crossSellRequestBody", "Lretrofit2/Response;", "Lcom/swiggy/gandalf/widgets/v2/Response;", "getCrossSellCollection", "(DDLin/swiggy/android/tejas/feature/crosssell/model/a;Lkotlin/coroutines/d;)Ljava/lang/Object;", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public interface ICrossSellResultsAPI {
    Object getCrossSellCollection(double d2, double d3, @NotNull a aVar, @NotNull d<? super Response<com.swiggy.gandalf.widgets.v2.Response>> dVar);
}
