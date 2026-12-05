package in.swiggy.android.tejas.feature.chathead.api;

import in.swiggy.android.tejas.commons.api.models.a;
import in.swiggy.android.tejas.feature.chathead.models.v2.c;
import kotlin.Metadata;
import kotlin.coroutines.d;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;
import retrofit2.Response;
import retrofit2.http.GET;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\bf\u0018\u0000 \u00072\u00020\u0001:\u0001\bJ\u001c\u0010\u0005\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\u00030\u0002H§@¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\tÀ\u0006\u0003"}, d2 = {"Lin/swiggy/android/tejas/feature/chathead/api/IChatV2Api;", "", "Lretrofit2/Response;", "Lin/swiggy/android/tejas/commons/api/models/a;", "Lin/swiggy/android/tejas/feature/chathead/models/v2/c;", "fetchActiveChats", "(Lkotlin/coroutines/d;)Ljava/lang/Object;", "Companion", "a", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public interface IChatV2Api {

    @NotNull
    public static final String CHAT_V2_API = "/api/v4/help/conversations?conversationStatus=open";

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = Companion.$$INSTANCE;

    /* JADX INFO: renamed from: in.swiggy.android.tejas.feature.chathead.api.IChatV2Api$a, reason: from kotlin metadata */
    public static final class Companion {
        static final /* synthetic */ Companion $$INSTANCE = new Companion();

        @NotNull
        public static final String CHAT_V2_API = "/api/v4/help/conversations?conversationStatus=open";

        private Companion() {
        }
    }

    @GET("/api/v4/help/conversations?conversationStatus=open")
    Object fetchActiveChats(@NotNull d<? super Response<a<c>>> dVar);
}
