package in.swiggy.android.tejas.feature.discovery.pageskeleton;

import com.swiggy.gandalf.widgets.v2.AggregatedResponse;
import kotlin.Metadata;
import kotlinx.coroutines.flow.g;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;
import retrofit2.Response;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J-\u0010\b\u001a\u0018\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00060\u00050\u0004j\b\u0012\u0004\u0012\u00020\u0006`\u00072\u0006\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\b\u0010\t¨\u0006\nÀ\u0006\u0003"}, d2 = {"Lin/swiggy/android/tejas/feature/discovery/pageskeleton/IPageSkeletonResultAPI;", "", "Lin/swiggy/android/tejas/feature/discovery/pageskeleton/model/b;", "params", "Lkotlinx/coroutines/flow/g;", "Lretrofit2/Response;", "Lcom/swiggy/gandalf/widgets/v2/AggregatedResponse;", "Lin/swiggy/android/tejas/api/ProtoResponseFlow;", "getUnifiedPageSkeletonData", "(Lin/swiggy/android/tejas/feature/discovery/pageskeleton/model/b;)Lkotlinx/coroutines/flow/g;", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public interface IPageSkeletonResultAPI {
    @NotNull
    g<Response<AggregatedResponse>> getUnifiedPageSkeletonData(@NotNull in.swiggy.android.tejas.feature.discovery.pageskeleton.model.b params);
}
