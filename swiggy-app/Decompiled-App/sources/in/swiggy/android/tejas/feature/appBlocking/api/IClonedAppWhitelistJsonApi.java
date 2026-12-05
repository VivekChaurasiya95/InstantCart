package in.swiggy.android.tejas.feature.appBlocking.api;

import com.swiggy.tns.duplix.v1.WhitelistClonedUserRequest;
import com.swiggy.tns.duplix.v1.WhitelistClonedUserResponse;
import in.swiggy.android.tejas.network.utils.l;
import kotlin.Metadata;
import kotlinx.coroutines.flow.g;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;
import retrofit2.Response;
import retrofit2.http.Body;
import retrofit2.http.POST;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J;\u0010\n\u001a \u0012\u000e\u0012\f\u0012\b\u0012\u00060\u0007j\u0002`\b0\u00060\u0005j\f\u0012\b\u0012\u00060\u0007j\u0002`\b`\t2\f\b\u0001\u0010\u0004\u001a\u00060\u0002j\u0002`\u0003H'¢\u0006\u0004\b\n\u0010\u000b¨\u0006\fÀ\u0006\u0003"}, d2 = {"Lin/swiggy/android/tejas/feature/appBlocking/api/IClonedAppWhitelistJsonApi;", "Lin/swiggy/android/tejas/feature/appBlocking/api/IClonedAppWhiteListApi;", "Lcom/swiggy/tns/duplix/v1/WhitelistClonedUserRequest;", "Lin/swiggy/android/tejas/feature/appBlocking/WhitelistRequest;", "requestBody", "Lkotlinx/coroutines/flow/g;", "Lretrofit2/Response;", "Lcom/swiggy/tns/duplix/v1/WhitelistClonedUserResponse;", "Lin/swiggy/android/tejas/feature/appBlocking/WhitelistResponse;", "Lin/swiggy/android/tejas/api/ProtoResponseFlow;", "requestForWhiteList", "(Lcom/swiggy/tns/duplix/v1/WhitelistClonedUserRequest;)Lkotlinx/coroutines/flow/g;", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public interface IClonedAppWhitelistJsonApi extends IClonedAppWhiteListApi {
    @Override // in.swiggy.android.tejas.feature.appBlocking.api.IClonedAppWhiteListApi
    @POST("/api/v1/cloned-user/whitelist")
    @l
    @NotNull
    g<Response<WhitelistClonedUserResponse>> requestForWhiteList(@Body @NotNull WhitelistClonedUserRequest requestBody);
}
