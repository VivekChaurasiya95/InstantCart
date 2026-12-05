package in.swiggy.android.tejas.apiServices;

import com.newrelic.agent.android.util.Constants;
import in.swiggy.android.tejas.oldapi.network.requests.q;
import in.swiggy.android.tejas.oldapi.network.requests.r;
import in.swiggy.android.tejas.oldapi.network.requests.u;
import in.swiggy.android.tejas.oldapi.network.requests.w;
import in.swiggy.android.tejas.oldapi.network.responses.g0;
import in.swiggy.android.tejas.oldapi.network.responses.m0;
import in.swiggy.android.tejas.oldapi.network.responses.t;
import retrofit2.http.Body;
import retrofit2.http.GET;
import retrofit2.http.Header;
import retrofit2.http.POST;
import retrofit2.http.PUT;
import retrofit2.http.Query;

/* JADX INFO: loaded from: classes7.dex */
public interface h {
    @POST("api/v1/app/logout")
    io.reactivex.d<in.swiggy.android.tejas.commons.api.models.b> a();

    @POST("api/v2/app/signup")
    io.reactivex.d<in.swiggy.android.tejas.commons.api.models.b> b(@Body w wVar);

    @GET("api/v2/app/call_otp")
    io.reactivex.d<in.swiggy.android.tejas.commons.api.models.b> c(@Query(Constants.INSTRUMENTATION_PROVIDER_ATTRIBUTE) String str);

    @PUT("api/v1/user/profile")
    io.reactivex.d<in.swiggy.android.tejas.commons.api.models.a<Object>> d(@Body r rVar);

    @PUT("api/v1/user/mobile/otpverify")
    io.reactivex.d<in.swiggy.android.tejas.commons.api.models.a<in.swiggy.android.tejas.commons.api.models.b>> e(@Body q qVar);

    @GET("api/v2/app/login_check")
    io.reactivex.d<in.swiggy.android.tejas.commons.api.models.a<t>> f(@Query(Constants.INSTRUMENTATION_PROVIDER_ATTRIBUTE) String str);

    @GET("api/v2/app/sms_otp")
    io.reactivex.d<in.swiggy.android.tejas.commons.api.models.b> g(@Query(Constants.INSTRUMENTATION_PROVIDER_ATTRIBUTE) String str);

    @POST("api/v1/config/settings")
    io.reactivex.d<in.swiggy.android.tejas.commons.api.models.a<g0>> getSettingsResponse(@Body u uVar, @Query("silentSession") boolean z, @Header("page-type") String str);

    @GET("api/v3/app/sms_otp")
    io.reactivex.d<in.swiggy.android.tejas.commons.api.models.b> h(@Query(Constants.INSTRUMENTATION_PROVIDER_ATTRIBUTE) String str);

    @GET("api/v3/user/profile")
    io.reactivex.d<in.swiggy.android.tejas.commons.api.models.a<m0>> refreshProfile(@Header("manufacturer") String str, @Header("model-name") String str2, @Query("silentSession") boolean z, @Query("optionalKeys") String str3);

    @GET("api/v4/user/profile")
    io.reactivex.d<in.swiggy.android.tejas.commons.api.models.a<m0>> refreshProfileV4(@Header("manufacturer") String str, @Header("model-name") String str2, @Query("silentSession") boolean z, @Query("optionalKeys") String str3);
}
