package in.swiggy.android.tejas.feature.referral.api;

import in.juspay.hyper.constants.Labels;
import in.swiggy.android.tejas.commons.api.models.a;
import in.swiggy.android.tejas.commons.feature.referral.model.ContactSyncReferralData;
import in.swiggy.android.tejas.commons.feature.referral.model.ReferralListModel;
import in.swiggy.android.tejas.feature.referral.model.b;
import in.swiggy.android.tejas.feature.referral.model.c;
import in.swiggy.android.tejas.feature.referral.model.i;
import in.swiggy.android.tejas.feature.referral.model.j;
import java.util.Map;
import kotlin.Metadata;
import kotlinx.coroutines.flow.g;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;
import retrofit2.Response;
import retrofit2.http.Body;
import retrofit2.http.GET;
import retrofit2.http.Header;
import retrofit2.http.POST;
import retrofit2.http.QueryMap;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001JE\u0010\n\u001a\u001e\u0012\u0010\u0012\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\b0\u00070\u00060\u0005j\b\u0012\u0004\u0012\u00020\b`\t2\u0018\b\u0001\u0010\u0004\u001a\u0012\u0012\u0006\u0012\u0004\u0018\u00010\u0003\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u0002H'¢\u0006\u0004\b\n\u0010\u000bJO\u0010\u000e\u001a\u001e\u0012\u0010\u0012\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\r0\u00070\u00060\u0005j\b\u0012\u0004\u0012\u00020\r`\t2\b\b\u0001\u0010\f\u001a\u00020\u00032\u0018\b\u0001\u0010\u0004\u001a\u0012\u0012\u0006\u0012\u0004\u0018\u00010\u0003\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u0002H'¢\u0006\u0004\b\u000e\u0010\u000fJ5\u0010\u0013\u001a\u001e\u0012\u0010\u0012\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00120\u00070\u00060\u0005j\b\u0012\u0004\u0012\u00020\u0012`\t2\b\b\u0001\u0010\u0011\u001a\u00020\u0010H'¢\u0006\u0004\b\u0013\u0010\u0014J5\u0010\u0017\u001a\u001e\u0012\u0010\u0012\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00160\u00070\u00060\u0005j\b\u0012\u0004\u0012\u00020\u0016`\t2\b\b\u0001\u0010\u0015\u001a\u00020\u0003H'¢\u0006\u0004\b\u0017\u0010\u0018J+\u0010\u001a\u001a\u001e\u0012\u0010\u0012\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00190\u00070\u00060\u0005j\b\u0012\u0004\u0012\u00020\u0019`\tH'¢\u0006\u0004\b\u001a\u0010\u001b¨\u0006\u001cÀ\u0006\u0003"}, d2 = {"Lin/swiggy/android/tejas/feature/referral/api/IReferralApi;", "", "", "", "params", "Lkotlinx/coroutines/flow/g;", "Lretrofit2/Response;", "Lin/swiggy/android/tejas/commons/api/models/a;", "Lin/swiggy/android/tejas/feature/referral/model/j;", "Lin/swiggy/android/tejas/api/RetroResponseFlow;", "getReferralLandingScreenData", "(Ljava/util/Map;)Lkotlinx/coroutines/flow/g;", Labels.System.PERMISSION, "Lin/swiggy/android/tejas/commons/feature/referral/model/ContactSyncReferralData;", "getReferralLandingScreenDataForContactSync", "(Ljava/lang/String;Ljava/util/Map;)Lkotlinx/coroutines/flow/g;", "Lin/swiggy/android/tejas/feature/referral/model/c;", "phoneNoRequest", "Lin/swiggy/android/tejas/feature/referral/model/b;", "postPhoneNoRequestForContactSync", "(Lin/swiggy/android/tejas/feature/referral/model/c;)Lkotlinx/coroutines/flow/g;", "incentive", "Lin/swiggy/android/tejas/commons/feature/referral/model/ReferralListModel;", "renewExpiryCoupon", "(Ljava/lang/String;)Lkotlinx/coroutines/flow/g;", "Lin/swiggy/android/tejas/feature/referral/model/i;", "checkReferralEligibility", "()Lkotlinx/coroutines/flow/g;", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public interface IReferralApi {
    @GET("api/v1/referrer/check")
    @NotNull
    g<Response<a<i>>> checkReferralEligibility();

    @POST("api/v1/referrer/landing")
    @NotNull
    g<Response<a<j>>> getReferralLandingScreenData(@QueryMap @NotNull Map<String, String> params);

    @POST("api/v2/referrer/landing")
    @NotNull
    g<Response<a<ContactSyncReferralData>>> getReferralLandingScreenDataForContactSync(@Header("contacts_permission") @NotNull String permission, @QueryMap @NotNull Map<String, String> params);

    @POST("api/v1/referrer/contact")
    @NotNull
    g<Response<a<b>>> postPhoneNoRequestForContactSync(@Body @NotNull c phoneNoRequest);

    @POST("api/v1/referral/validity")
    @NotNull
    g<Response<a<ReferralListModel>>> renewExpiryCoupon(@Header("incentiveId") @NotNull String incentive);
}
