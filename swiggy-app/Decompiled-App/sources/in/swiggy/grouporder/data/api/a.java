package in.swiggy.grouporder.data.api;

import com.newrelic.agent.android.analytics.AnalyticsAttribute;
import com.payu.payuanalytics.analytics.utils.PayUAnalyticsConstant;
import in.swiggy.android.tejas.network.utils.l;
import in.swiggy.grouporder.data.models.CreateGroupCartRequest;
import in.swiggy.grouporder.data.models.b;
import in.swiggy.grouporder.data.models.c;
import in.swiggy.grouporder.data.models.e;
import in.swiggy.grouporder.data.models.f;
import kotlin.Metadata;
import kotlinx.coroutines.flow.g;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;
import retrofit2.Response;
import retrofit2.http.Body;
import retrofit2.http.DELETE;
import retrofit2.http.GET;
import retrofit2.http.POST;
import retrofit2.http.Query;

/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0004\bf\u0018\u00002\u00020\u0001J5\u0010\t\u001a\u001e\u0012\u0010\u0012\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00070\u00060\u00050\u0004j\b\u0012\u0004\u0012\u00020\u0007`\b2\b\b\u0001\u0010\u0003\u001a\u00020\u0002H'¢\u0006\u0004\b\t\u0010\nJ5\u0010\r\u001a\u001e\u0012\u0010\u0012\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00070\u00060\u00050\u0004j\b\u0012\u0004\u0012\u00020\u0007`\b2\b\b\u0001\u0010\f\u001a\u00020\u000bH'¢\u0006\u0004\b\r\u0010\u000eJ5\u0010\u0011\u001a\u001e\u0012\u0010\u0012\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00070\u00060\u00050\u0004j\b\u0012\u0004\u0012\u00020\u0007`\b2\b\b\u0001\u0010\u0010\u001a\u00020\u000fH'¢\u0006\u0004\b\u0011\u0010\u0012J5\u0010\u0015\u001a\u001e\u0012\u0010\u0012\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00070\u00060\u00050\u0004j\b\u0012\u0004\u0012\u00020\u0007`\b2\b\b\u0001\u0010\u0014\u001a\u00020\u0013H'¢\u0006\u0004\b\u0015\u0010\u0016J?\u0010\u0018\u001a\u001e\u0012\u0010\u0012\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00070\u00060\u00050\u0004j\b\u0012\u0004\u0012\u00020\u0007`\b2\b\b\u0001\u0010\u0014\u001a\u00020\u00132\b\b\u0001\u0010\u0017\u001a\u00020\u0013H'¢\u0006\u0004\b\u0018\u0010\u0019J5\u0010\u001c\u001a\u001e\u0012\u0010\u0012\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00070\u00060\u00050\u0004j\b\u0012\u0004\u0012\u00020\u0007`\b2\b\b\u0001\u0010\u001b\u001a\u00020\u001aH'¢\u0006\u0004\b\u001c\u0010\u001d¨\u0006\u001eÀ\u0006\u0003"}, d2 = {"Lin/swiggy/grouporder/data/api/a;", "", "Lin/swiggy/grouporder/data/models/CreateGroupCartRequest;", "createGroupCartRequest", "Lkotlinx/coroutines/flow/g;", "Lretrofit2/Response;", "Lin/swiggy/android/tejas/commons/api/models/a;", "Lin/swiggy/grouporder/data/models/b;", "Lin/swiggy/android/tejas/api/RetroResponseFlow;", "c", "(Lin/swiggy/grouporder/data/models/CreateGroupCartRequest;)Lkotlinx/coroutines/flow/g;", "Lin/swiggy/grouporder/data/models/c;", "joinGroupCartRequest", "e", "(Lin/swiggy/grouporder/data/models/c;)Lkotlinx/coroutines/flow/g;", "Lin/swiggy/grouporder/data/models/f;", "updateGroupCartRequest", PayUAnalyticsConstant.PA_CT_DATA_PARAM, "(Lin/swiggy/grouporder/data/models/f;)Lkotlinx/coroutines/flow/g;", "", "groupCartId", "a", "(Ljava/lang/String;)Lkotlinx/coroutines/flow/g;", AnalyticsAttribute.USER_ID_ATTRIBUTE, "f", "(Ljava/lang/String;Ljava/lang/String;)Lkotlinx/coroutines/flow/g;", "Lin/swiggy/grouporder/data/models/e;", "unlockGroupCartRequest", "b", "(Lin/swiggy/grouporder/data/models/e;)Lkotlinx/coroutines/flow/g;", "grouporder"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public interface a {
    @GET("/api/v1/shared_cart")
    @l
    @NotNull
    g<Response<in.swiggy.android.tejas.commons.api.models.a<b>>> a(@NotNull @Query("group_cart_id") String groupCartId);

    @POST("/api/v1/shared_cart/unlock")
    @l
    @NotNull
    g<Response<in.swiggy.android.tejas.commons.api.models.a<b>>> b(@Body @NotNull e unlockGroupCartRequest);

    @POST("/api/v1/shared_cart/create")
    @l
    @NotNull
    g<Response<in.swiggy.android.tejas.commons.api.models.a<b>>> c(@Body @NotNull CreateGroupCartRequest createGroupCartRequest);

    @POST("/api/v1/shared_cart/update")
    @l
    @NotNull
    g<Response<in.swiggy.android.tejas.commons.api.models.a<b>>> d(@Body @NotNull f updateGroupCartRequest);

    @POST("/api/v1/shared_cart/join")
    @l
    @NotNull
    g<Response<in.swiggy.android.tejas.commons.api.models.a<b>>> e(@Body @NotNull c joinGroupCartRequest);

    @DELETE("/api/v1/shared_cart")
    @l
    @NotNull
    g<Response<in.swiggy.android.tejas.commons.api.models.a<b>>> f(@NotNull @Query("group_cart_id") String groupCartId, @NotNull @Query("user_id") String userId);
}
