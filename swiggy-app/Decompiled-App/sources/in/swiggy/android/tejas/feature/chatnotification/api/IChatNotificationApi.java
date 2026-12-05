package in.swiggy.android.tejas.feature.chatnotification.api;

import in.swiggy.android.tejas.commons.api.models.a;
import in.swiggy.android.tejas.feature.chatnotification.model.b;
import in.swiggy.android.tejas.feature.chatnotification.model.c;
import kotlin.Metadata;
import kotlin.coroutines.d;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;
import retrofit2.Response;
import retrofit2.http.Body;
import retrofit2.http.Header;
import retrofit2.http.Headers;
import retrofit2.http.POST;
import retrofit2.http.Path;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\bf\u0018\u0000 \f2\u00020\u0001:\u0001\rJ:\u0010\n\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\t0\b0\u00072\b\b\u0001\u0010\u0003\u001a\u00020\u00022\b\b\u0001\u0010\u0004\u001a\u00020\u00022\b\b\u0001\u0010\u0006\u001a\u00020\u0005H§@¢\u0006\u0004\b\n\u0010\u000b¨\u0006\u000eÀ\u0006\u0003"}, d2 = {"Lin/swiggy/android/tejas/feature/chatnotification/api/IChatNotificationApi;", "", "", "conversationId", "messageId", "Lin/swiggy/android/tejas/feature/chatnotification/model/b;", "message", "Lretrofit2/Response;", "Lin/swiggy/android/tejas/commons/api/models/a;", "Lin/swiggy/android/tejas/feature/chatnotification/model/c;", "sendChatMessageApi", "(Ljava/lang/String;Ljava/lang/String;Lin/swiggy/android/tejas/feature/chatnotification/model/b;Lkotlin/coroutines/d;)Ljava/lang/Object;", "Companion", "a", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public interface IChatNotificationApi {

    @NotNull
    public static final String CHAT_NOTIF_API = "chat/v1/conversations/{conversationID}/messages";

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = Companion.$$INSTANCE;

    /* JADX INFO: renamed from: in.swiggy.android.tejas.feature.chatnotification.api.IChatNotificationApi$a, reason: from kotlin metadata */
    public static final class Companion {
        static final /* synthetic */ Companion $$INSTANCE = new Companion();

        @NotNull
        public static final String CHAT_NOTIF_API = "chat/v1/conversations/{conversationID}/messages";

        private Companion() {
        }
    }

    @Headers({"x-org-id:marketplace"})
    @POST("chat/v1/conversations/{conversationID}/messages")
    Object sendChatMessageApi(@Path("conversationID") @NotNull String str, @Header("x-message-id") @NotNull String str2, @Body @NotNull b bVar, @NotNull d<? super Response<a<c>>> dVar);
}
