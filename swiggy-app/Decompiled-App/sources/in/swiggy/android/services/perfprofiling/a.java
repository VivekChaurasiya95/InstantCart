package in.swiggy.android.services.perfprofiling;

import java.util.List;
import kotlin.Metadata;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;
import retrofit2.Response;
import retrofit2.http.Body;
import retrofit2.http.POST;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b`\u0018\u00002\u00020\u0001J,\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u00062\u0014\b\u0001\u0010\u0005\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\u00030\u0002H§@¢\u0006\u0004\b\b\u0010\t¨\u0006\nÀ\u0006\u0003"}, d2 = {"Lin/swiggy/android/services/perfprofiling/a;", "", "", "Lin/swiggy/android/tejas/feature/dataplatform/model/a;", "Lin/swiggy/android/tejas/feature/dataplatform/model/b;", "messages", "Lretrofit2/Response;", "Ljava/lang/Void;", "a", "(Ljava/util/List;Lkotlin/coroutines/d;)Ljava/lang/Object;", "commonapp"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public interface a {
    @POST("/message-set")
    Object a(@Body @NotNull List<in.swiggy.android.tejas.feature.dataplatform.model.a<in.swiggy.android.tejas.feature.dataplatform.model.b>> list, @NotNull kotlin.coroutines.d<? super Response<Void>> dVar);
}
