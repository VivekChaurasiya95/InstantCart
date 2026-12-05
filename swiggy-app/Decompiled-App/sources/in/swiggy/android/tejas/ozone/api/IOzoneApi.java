package in.swiggy.android.tejas.ozone.api;

import in.swiggy.android.tejas.ozone.a;
import in.swiggy.android.tejas.ozone.b;
import in.swiggy.android.tejas.ozone.c;
import kotlin.Metadata;
import kotlin.coroutines.d;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;
import retrofit2.Response;
import retrofit2.http.Body;
import retrofit2.http.POST;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\bf\u0018\u0000 \u000b2\u00020\u0001:\u0001\fJ \u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\b\b\u0001\u0010\u0003\u001a\u00020\u0002H§@¢\u0006\u0004\b\u0006\u0010\u0007J \u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\b\b\u0001\u0010\u0003\u001a\u00020\bH§@¢\u0006\u0004\b\t\u0010\n¨\u0006\rÀ\u0006\u0003"}, d2 = {"Lin/swiggy/android/tejas/ozone/api/IOzoneApi;", "", "Lin/swiggy/android/tejas/ozone/b;", "requestBody", "Lretrofit2/Response;", "Lin/swiggy/android/tejas/ozone/a;", "refreshAccessToken", "(Lin/swiggy/android/tejas/ozone/b;Lkotlin/coroutines/d;)Ljava/lang/Object;", "Lin/swiggy/android/tejas/ozone/c;", "signInWithTid", "(Lin/swiggy/android/tejas/ozone/c;Lkotlin/coroutines/d;)Ljava/lang/Object;", "Companion", "a", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public interface IOzoneApi {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = Companion.$$INSTANCE;

    /* JADX INFO: renamed from: in.swiggy.android.tejas.ozone.api.IOzoneApi$a, reason: from kotlin metadata */
    /* JADX INFO: loaded from: classes7.dex */
    public static final class Companion {
        static final /* synthetic */ Companion $$INSTANCE = new Companion();

        @NotNull
        private static final String REFRESH_ACCESS_TOKEN_API = "/v1/token/refresh";

        @NotNull
        private static final String SIGN_IN_WITH_TID_API = "/v1/accounts/signInWithTID";

        private Companion() {
        }
    }

    @POST("/v1/token/refresh")
    Object refreshAccessToken(@Body @NotNull b bVar, @NotNull d<? super Response<a>> dVar);

    @POST("/v1/accounts/signInWithTID")
    Object signInWithTid(@Body @NotNull c cVar, @NotNull d<? super Response<a>> dVar);
}
