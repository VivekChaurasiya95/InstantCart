package in.swiggy.android.donetwork.api.dochatbot;

import in.swiggy.android.tejas.network.utils.k;
import in.swiggy.android.tejas.network.utils.l;
import kotlin.Metadata;
import kotlin.coroutines.d;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;
import retrofit2.Response;
import retrofit2.http.Body;
import retrofit2.http.Header;
import retrofit2.http.POST;
import retrofit2.http.Query;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u0006\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\bf\u0018\u00002\u00020\u0001J¾\u0001\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00160\u00152\b\b\u0001\u0010\u0003\u001a\u00020\u00022\b\b\u0001\u0010\u0004\u001a\u00020\u00022\b\b\u0003\u0010\u0006\u001a\u00020\u00052\b\b\u0001\u0010\b\u001a\u00020\u00072\b\b\u0001\u0010\t\u001a\u00020\u00072\b\b\u0001\u0010\u000b\u001a\u00020\n2\n\b\u0001\u0010\f\u001a\u0004\u0018\u00010\u00072\n\b\u0001\u0010\r\u001a\u0004\u0018\u00010\u00072\n\b\u0001\u0010\u000e\u001a\u0004\u0018\u00010\u00072\n\b\u0001\u0010\u000f\u001a\u0004\u0018\u00010\u00072\n\b\u0001\u0010\u0010\u001a\u0004\u0018\u00010\u00072\n\b\u0001\u0010\u0011\u001a\u0004\u0018\u00010\u00072\n\b\u0001\u0010\u0012\u001a\u0004\u0018\u00010\u00072\n\b\u0001\u0010\u0013\u001a\u0004\u0018\u00010\u00072\n\b\u0003\u0010\u0014\u001a\u0004\u0018\u00010\u0001H§@¢\u0006\u0004\b\u0017\u0010\u0018J¾\u0001\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u00160\u00152\b\b\u0001\u0010\u0003\u001a\u00020\u00022\b\b\u0001\u0010\u0004\u001a\u00020\u00022\b\b\u0003\u0010\u0006\u001a\u00020\u00052\b\b\u0001\u0010\b\u001a\u00020\u00072\b\b\u0001\u0010\t\u001a\u00020\u00072\b\b\u0001\u0010\u000b\u001a\u00020\n2\n\b\u0001\u0010\f\u001a\u0004\u0018\u00010\u00072\n\b\u0001\u0010\r\u001a\u0004\u0018\u00010\u00072\n\b\u0001\u0010\u000e\u001a\u0004\u0018\u00010\u00072\n\b\u0001\u0010\u000f\u001a\u0004\u0018\u00010\u00072\n\b\u0001\u0010\u0010\u001a\u0004\u0018\u00010\u00072\n\b\u0001\u0010\u0011\u001a\u0004\u0018\u00010\u00072\n\b\u0001\u0010\u0012\u001a\u0004\u0018\u00010\u00072\n\b\u0001\u0010\u0013\u001a\u0004\u0018\u00010\u00072\n\b\u0003\u0010\u0014\u001a\u0004\u0018\u00010\u0001H§@¢\u0006\u0004\b\u0019\u0010\u0018¨\u0006\u001aÀ\u0006\u0003"}, d2 = {"Lin/swiggy/android/donetwork/api/dochatbot/a;", "", "", "lat", "lng", "", "pageLimit", "", "chatId", "businessLineId", "", "newChat", "source", "id", "userMessageId", "userParentMessageId", "botMessageId", "botParentMessageId", "subPage", "modelName", "requestBody", "Lretrofit2/Response;", "Lcom/swiggy/gandalf/widgets/v2/Response;", "b", "(DDILjava/lang/String;Ljava/lang/String;ZLjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Object;Lkotlin/coroutines/d;)Ljava/lang/Object;", "a", "do-network"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public interface a {
    @POST("/api/v1/json/chat_bot")
    @l
    Object a(@Query("lat") double d2, @Query("lng") double d3, @Query("pageLimit") int i2, @NotNull @Query("chatId") String str, @Header("business_line_id") @NotNull String str2, @Header("new_chat") boolean z, @Header("referrer") String str3, @Header("referrer_id") String str4, @Header("user_message_id") String str5, @Header("user_parent_message_id") String str6, @Header("bot_message_id") String str7, @Header("bot_parent_message_id") String str8, @Header("sub_page") String str9, @Header("model_name") String str10, @Body Object obj, @NotNull d<? super Response<com.swiggy.gandalf.widgets.v2.Response>> dVar);

    @k
    @POST("/api/v1/chat_bot")
    Object b(@Query("lat") double d2, @Query("lng") double d3, @Query("pageLimit") int i2, @NotNull @Query("chatId") String str, @Header("business_line_id") @NotNull String str2, @Header("new_chat") boolean z, @Header("referrer") String str3, @Header("referrer_id") String str4, @Header("user_message_id") String str5, @Header("user_parent_message_id") String str6, @Header("bot_message_id") String str7, @Header("bot_parent_message_id") String str8, @Header("sub_page") String str9, @Header("model_name") String str10, @Body Object obj, @NotNull d<? super Response<com.swiggy.gandalf.widgets.v2.Response>> dVar);
}
