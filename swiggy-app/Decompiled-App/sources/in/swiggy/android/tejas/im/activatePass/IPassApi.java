package in.swiggy.android.tejas.im.activatePass;

import kotlin.Metadata;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;
import retrofit2.Response;
import retrofit2.http.Body;
import retrofit2.http.Header;
import retrofit2.http.POST;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\bf\u0018\u0000 \n2\u00020\u0001:\u0001\u000bJ,\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u00062\b\b\u0001\u0010\u0003\u001a\u00020\u00022\n\b\u0001\u0010\u0005\u001a\u0004\u0018\u00010\u0004H§@¢\u0006\u0004\b\b\u0010\t¨\u0006\fÀ\u0006\u0003"}, d2 = {"Lin/swiggy/android/tejas/im/activatePass/IPassApi;", "", "Lin/swiggy/android/tejas/im/activatePass/b;", "request", "", "metaInfo", "Lretrofit2/Response;", "Lin/swiggy/android/tejas/im/activatePass/c;", "activatePass", "(Lin/swiggy/android/tejas/im/activatePass/b;Ljava/lang/String;Lkotlin/coroutines/d;)Ljava/lang/Object;", "Companion", "a", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public interface IPassApi {

    @NotNull
    public static final String ACTIVATE_PASS_URL = "/api/v1/instamart/pass/activate";

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = Companion.$$INSTANCE;

    @NotNull
    public static final String META_INFO = "metainfo";

    /* JADX INFO: renamed from: in.swiggy.android.tejas.im.activatePass.IPassApi$a, reason: from kotlin metadata */
    public static final class Companion {
        static final /* synthetic */ Companion $$INSTANCE = new Companion();

        @NotNull
        public static final String ACTIVATE_PASS_URL = "/api/v1/instamart/pass/activate";

        @NotNull
        public static final String META_INFO = "metainfo";

        private Companion() {
        }
    }

    @POST("/api/v1/instamart/pass/activate")
    Object activatePass(@Body @NotNull b bVar, @Header("metainfo") String str, @NotNull kotlin.coroutines.d<? super Response<c>> dVar);
}
