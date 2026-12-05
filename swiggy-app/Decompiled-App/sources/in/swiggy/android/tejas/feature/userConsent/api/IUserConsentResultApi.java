package in.swiggy.android.tejas.feature.userConsent.api;

import com.swiggy.sf.foundation.gateway.v1.GetUserConsentResponse;
import com.swiggy.sf.foundation.gateway.v1.UpdateUserConsentResponse;
import kotlin.Metadata;
import kotlin.coroutines.d;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;
import retrofit2.Response;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J\u0016\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002H¦@¢\u0006\u0004\b\u0004\u0010\u0005J\u001e\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\u00022\u0006\u0010\u0007\u001a\u00020\u0006H¦@¢\u0006\u0004\b\t\u0010\n¨\u0006\u000bÀ\u0006\u0003"}, d2 = {"Lin/swiggy/android/tejas/feature/userConsent/api/IUserConsentResultApi;", "", "Lretrofit2/Response;", "Lcom/swiggy/sf/foundation/gateway/v1/GetUserConsentResponse;", "getUserConsent", "(Lkotlin/coroutines/d;)Ljava/lang/Object;", "", "consent", "Lcom/swiggy/sf/foundation/gateway/v1/UpdateUserConsentResponse;", "updateUserConsent", "(ZLkotlin/coroutines/d;)Ljava/lang/Object;", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public interface IUserConsentResultApi {
    Object getUserConsent(@NotNull d<? super Response<GetUserConsentResponse>> dVar);

    Object updateUserConsent(boolean z, @NotNull d<? super Response<UpdateUserConsentResponse>> dVar);
}
