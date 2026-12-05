package in.swiggy.android.tejas.feature.address.v2.api;

import com.newrelic.agent.android.analytics.AnalyticsAttribute;
import com.swiggy.locationplatform.centraladdressservice.v1.CreateAddressRequest;
import com.swiggy.locationplatform.centraladdressservice.v1.CreateAddressResponse;
import com.swiggy.locationplatform.centraladdressservice.v1.DeleteAddressRequest;
import com.swiggy.locationplatform.centraladdressservice.v1.DeleteAddressResponse;
import com.swiggy.locationplatform.centraladdressservice.v1.GetAddressByAddressIDResponse;
import com.swiggy.locationplatform.centraladdressservice.v1.GetAddressesResponse;
import com.swiggy.locationplatform.centraladdressservice.v1.GetDefaultedAddressesResponse;
import com.swiggy.locationplatform.centraladdressservice.v1.UpdateAddressEvent;
import com.swiggy.locationplatform.centraladdressservice.v1.UpdateAddressRequest;
import com.swiggy.locationplatform.centraladdressservice.v1.UpdateAddressResponse;
import in.swiggy.android.tejas.network.utils.l;
import kotlin.Metadata;
import kotlin.coroutines.d;
import kotlinx.coroutines.flow.g;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;
import retrofit2.Response;
import retrofit2.http.Body;
import retrofit2.http.GET;
import retrofit2.http.HTTP;
import retrofit2.http.POST;
import retrofit2.http.PUT;
import retrofit2.http.Query;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000h\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\b`\u0018\u00002\u00020\u0001J/\u0010\b\u001a\u0018\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00060\u00050\u0004j\b\u0012\u0004\u0012\u00020\u0006`\u00072\b\b\u0001\u0010\u0003\u001a\u00020\u0002H'¢\u0006\u0004\b\b\u0010\tJ \u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00060\u00052\b\b\u0001\u0010\u0003\u001a\u00020\u0002H§@¢\u0006\u0004\b\n\u0010\u000bJ/\u0010\u000e\u001a\u0018\u0012\n\u0012\b\u0012\u0004\u0012\u00020\r0\u00050\u0004j\b\u0012\u0004\u0012\u00020\r`\u00072\b\b\u0001\u0010\u0003\u001a\u00020\fH'¢\u0006\u0004\b\u000e\u0010\u000fJ \u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\r0\u00052\b\b\u0001\u0010\u0003\u001a\u00020\fH§@¢\u0006\u0004\b\u0010\u0010\u0011J/\u0010\u0014\u001a\u0018\u0012\n\u0012\b\u0012\u0004\u0012\u00020\r0\u00050\u0004j\b\u0012\u0004\u0012\u00020\r`\u00072\b\b\u0001\u0010\u0013\u001a\u00020\u0012H'¢\u0006\u0004\b\u0014\u0010\u0015JC\u0010\u001c\u001a\u0018\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u001b0\u00050\u0004j\b\u0012\u0004\u0012\u00020\u001b`\u00072\b\b\u0001\u0010\u0017\u001a\u00020\u00162\b\b\u0001\u0010\u0019\u001a\u00020\u00182\b\b\u0001\u0010\u001a\u001a\u00020\u0018H'¢\u0006\u0004\b\u001c\u0010\u001dJ/\u0010 \u001a\u0018\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u001f0\u00050\u0004j\b\u0012\u0004\u0012\u00020\u001f`\u00072\b\b\u0001\u0010\u001e\u001a\u00020\u0016H'¢\u0006\u0004\b \u0010!J/\u0010$\u001a\u0018\u0012\n\u0012\b\u0012\u0004\u0012\u00020#0\u00050\u0004j\b\u0012\u0004\u0012\u00020#`\u00072\b\b\u0001\u0010\u0003\u001a\u00020\"H'¢\u0006\u0004\b$\u0010%Ja\u0010*\u001a\u0018\u0012\n\u0012\b\u0012\u0004\u0012\u00020)0\u00050\u0004j\b\u0012\u0004\u0012\u00020)`\u00072\b\b\u0001\u0010\u0017\u001a\u00020\u00162\b\b\u0001\u0010&\u001a\u00020\u00182\b\b\u0001\u0010'\u001a\u00020\u00162\b\b\u0001\u0010(\u001a\u00020\u00182\b\b\u0001\u0010\u0019\u001a\u00020\u00182\b\b\u0001\u0010\u001a\u001a\u00020\u0018H'¢\u0006\u0004\b*\u0010+¨\u0006,À\u0006\u0003"}, d2 = {"Lin/swiggy/android/tejas/feature/address/v2/api/IAddressMapsJsonApi;", "Lin/swiggy/android/tejas/feature/address/v2/api/IAddressMapsProtoApi;", "Lcom/swiggy/locationplatform/centraladdressservice/v1/CreateAddressRequest;", "address", "Lkotlinx/coroutines/flow/g;", "Lretrofit2/Response;", "Lcom/swiggy/locationplatform/centraladdressservice/v1/CreateAddressResponse;", "Lin/swiggy/android/tejas/api/ProtoResponseFlow;", "addAddress", "(Lcom/swiggy/locationplatform/centraladdressservice/v1/CreateAddressRequest;)Lkotlinx/coroutines/flow/g;", "addAddressV2", "(Lcom/swiggy/locationplatform/centraladdressservice/v1/CreateAddressRequest;Lkotlin/coroutines/d;)Ljava/lang/Object;", "Lcom/swiggy/locationplatform/centraladdressservice/v1/UpdateAddressRequest;", "Lcom/swiggy/locationplatform/centraladdressservice/v1/UpdateAddressResponse;", "updateAddress", "(Lcom/swiggy/locationplatform/centraladdressservice/v1/UpdateAddressRequest;)Lkotlinx/coroutines/flow/g;", "updateAddressV2", "(Lcom/swiggy/locationplatform/centraladdressservice/v1/UpdateAddressRequest;Lkotlin/coroutines/d;)Ljava/lang/Object;", "Lcom/swiggy/locationplatform/centraladdressservice/v1/UpdateAddressEvent;", "updateAddressEvent", "partialAddressUpdate", "(Lcom/swiggy/locationplatform/centraladdressservice/v1/UpdateAddressEvent;)Lkotlinx/coroutines/flow/g;", "", AnalyticsAttribute.USER_ID_ATTRIBUTE, "", "entityType", "marketPlaceId", "Lcom/swiggy/locationplatform/centraladdressservice/v1/GetAddressesResponse;", "getAllAddresses", "(Ljava/lang/String;II)Lkotlinx/coroutines/flow/g;", "id", "Lcom/swiggy/locationplatform/centraladdressservice/v1/GetAddressByAddressIDResponse;", "getAddressById", "(Ljava/lang/String;)Lkotlinx/coroutines/flow/g;", "Lcom/swiggy/locationplatform/centraladdressservice/v1/DeleteAddressRequest;", "Lcom/swiggy/locationplatform/centraladdressservice/v1/DeleteAddressResponse;", "deleteAddress", "(Lcom/swiggy/locationplatform/centraladdressservice/v1/DeleteAddressRequest;)Lkotlinx/coroutines/flow/g;", "isGPSOn", "requestId", "source", "Lcom/swiggy/locationplatform/centraladdressservice/v1/GetDefaultedAddressesResponse;", "getAllDefaultingAddresses", "(Ljava/lang/String;ILjava/lang/String;III)Lkotlinx/coroutines/flow/g;", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public interface IAddressMapsJsonApi extends IAddressMapsProtoApi {
    @Override // in.swiggy.android.tejas.feature.address.v2.api.IAddressMapsProtoApi
    @POST("addresses/v1")
    @l
    @NotNull
    g<Response<CreateAddressResponse>> addAddress(@Body @NotNull CreateAddressRequest address);

    @Override // in.swiggy.android.tejas.feature.address.v2.api.IAddressMapsProtoApi
    @POST("addresses/v1")
    @l
    Object addAddressV2(@Body @NotNull CreateAddressRequest createAddressRequest, @NotNull d<? super Response<CreateAddressResponse>> dVar);

    @Override // in.swiggy.android.tejas.feature.address.v2.api.IAddressMapsProtoApi
    @l
    @NotNull
    @HTTP(hasBody = true, method = "DELETE", path = "addresses/v1")
    g<Response<DeleteAddressResponse>> deleteAddress(@Body @NotNull DeleteAddressRequest address);

    @Override // in.swiggy.android.tejas.feature.address.v2.api.IAddressMapsProtoApi
    @GET("addresses/v1")
    @l
    @NotNull
    g<Response<GetAddressByAddressIDResponse>> getAddressById(@NotNull @Query("id") String id);

    @Override // in.swiggy.android.tejas.feature.address.v2.api.IAddressMapsProtoApi
    @GET("addresses/v1/all?client_id=android-consumer-app")
    @l
    @NotNull
    g<Response<GetAddressesResponse>> getAllAddresses(@NotNull @Query("entityId") String userId, @Query("entityType") int entityType, @Query("marketPlaceId") int marketPlaceId);

    @Override // in.swiggy.android.tejas.feature.address.v2.api.IAddressMapsProtoApi
    @GET("addresses/defaulting/v1/all?clientId=android-consumer-app")
    @l
    @NotNull
    g<Response<GetDefaultedAddressesResponse>> getAllDefaultingAddresses(@NotNull @Query("entityId") String userId, @Query("isGPSOn") int isGPSOn, @NotNull @Query("requestId") String requestId, @Query("source") int source, @Query("entityType") int entityType, @Query("marketPlaceId") int marketPlaceId);

    @Override // in.swiggy.android.tejas.feature.address.v2.api.IAddressMapsProtoApi
    @PUT("addresses/event/v1")
    @l
    @NotNull
    g<Response<UpdateAddressResponse>> partialAddressUpdate(@Body @NotNull UpdateAddressEvent updateAddressEvent);

    @Override // in.swiggy.android.tejas.feature.address.v2.api.IAddressMapsProtoApi
    @PUT("addresses/v1")
    @l
    @NotNull
    g<Response<UpdateAddressResponse>> updateAddress(@Body @NotNull UpdateAddressRequest address);

    @Override // in.swiggy.android.tejas.feature.address.v2.api.IAddressMapsProtoApi
    @PUT("addresses/v1")
    @l
    Object updateAddressV2(@Body @NotNull UpdateAddressRequest updateAddressRequest, @NotNull d<? super Response<UpdateAddressResponse>> dVar);
}
