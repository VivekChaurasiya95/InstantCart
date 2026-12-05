package in.swiggy.android.tejas.feature.address.v2.api;

import com.newrelic.agent.android.analytics.AnalyticsAttribute;
import com.swiggy.locationplatform.centraladdressservice.v1.CreateAddressRequest;
import com.swiggy.locationplatform.centraladdressservice.v1.CreateAddressResponse;
import com.swiggy.locationplatform.centraladdressservice.v1.DeleteAddressRequest;
import com.swiggy.locationplatform.centraladdressservice.v1.DeleteAddressResponse;
import com.swiggy.locationplatform.centraladdressservice.v1.EntityType;
import com.swiggy.locationplatform.centraladdressservice.v1.GetAddressByAddressIDResponse;
import com.swiggy.locationplatform.centraladdressservice.v1.GetAddressesResponse;
import com.swiggy.locationplatform.centraladdressservice.v1.GetDefaultedAddressesResponse;
import com.swiggy.locationplatform.centraladdressservice.v1.UpdateAddressEvent;
import com.swiggy.locationplatform.centraladdressservice.v1.UpdateAddressRequest;
import com.swiggy.locationplatform.centraladdressservice.v1.UpdateAddressResponse;
import com.swiggy.platform.shared.marketplace.v1.MarketPlaceId;
import in.swiggy.android.tejas.feature.address.model.i;
import in.swiggy.android.tejas.network.utils.k;
import kotlin.Metadata;
import kotlin.coroutines.d;
import kotlinx.coroutines.flow.g;
import kotlinx.io.a;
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
@Metadata(d1 = {"\u0000|\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\b`\u0018\u0000 22\u00020\u0001:\u00013J5\u0010\t\u001a\u001e\u0012\u0010\u0012\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00070\u00060\u00050\u0004j\b\u0012\u0004\u0012\u00020\u0007`\b2\b\b\u0001\u0010\u0003\u001a\u00020\u0002H'¢\u0006\u0004\b\t\u0010\nJ/\u0010\u000e\u001a\u0018\u0012\n\u0012\b\u0012\u0004\u0012\u00020\f0\u00050\u0004j\b\u0012\u0004\u0012\u00020\f`\r2\b\b\u0001\u0010\u0003\u001a\u00020\u000bH'¢\u0006\u0004\b\u000e\u0010\u000fJ \u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\f0\u00052\b\b\u0001\u0010\u0003\u001a\u00020\u000bH§@¢\u0006\u0004\b\u0010\u0010\u0011J/\u0010\u0014\u001a\u0018\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00130\u00050\u0004j\b\u0012\u0004\u0012\u00020\u0013`\r2\b\b\u0001\u0010\u0003\u001a\u00020\u0012H'¢\u0006\u0004\b\u0014\u0010\u0015J \u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00130\u00052\b\b\u0001\u0010\u0003\u001a\u00020\u0012H§@¢\u0006\u0004\b\u0016\u0010\u0017J/\u0010\u001a\u001a\u0018\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00130\u00050\u0004j\b\u0012\u0004\u0012\u00020\u0013`\r2\b\b\u0001\u0010\u0019\u001a\u00020\u0018H'¢\u0006\u0004\b\u001a\u0010\u001bJ/\u0010\u001f\u001a\u0018\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u001e0\u00050\u0004j\b\u0012\u0004\u0012\u00020\u001e`\r2\b\b\u0001\u0010\u001d\u001a\u00020\u001cH'¢\u0006\u0004\b\u001f\u0010 JC\u0010&\u001a\u0018\u0012\n\u0012\b\u0012\u0004\u0012\u00020%0\u00050\u0004j\b\u0012\u0004\u0012\u00020%`\r2\b\b\u0001\u0010!\u001a\u00020\u001c2\b\b\u0003\u0010#\u001a\u00020\"2\b\b\u0003\u0010$\u001a\u00020\"H'¢\u0006\u0004\b&\u0010'J/\u0010*\u001a\u0018\u0012\n\u0012\b\u0012\u0004\u0012\u00020)0\u00050\u0004j\b\u0012\u0004\u0012\u00020)`\r2\b\b\u0001\u0010\u0003\u001a\u00020(H'¢\u0006\u0004\b*\u0010+Ja\u00100\u001a\u0018\u0012\n\u0012\b\u0012\u0004\u0012\u00020/0\u00050\u0004j\b\u0012\u0004\u0012\u00020/`\r2\b\b\u0001\u0010!\u001a\u00020\u001c2\b\b\u0001\u0010,\u001a\u00020\"2\b\b\u0001\u0010-\u001a\u00020\u001c2\b\b\u0001\u0010.\u001a\u00020\"2\b\b\u0003\u0010#\u001a\u00020\"2\b\b\u0003\u0010$\u001a\u00020\"H'¢\u0006\u0004\b0\u00101¨\u00064À\u0006\u0003"}, d2 = {"Lin/swiggy/android/tejas/feature/address/v2/api/IAddressMapsProtoApi;", "", "Lin/swiggy/android/tejas/feature/address/model/i;", "address", "Lkotlinx/coroutines/flow/g;", "Lretrofit2/Response;", "Lin/swiggy/android/tejas/commons/api/models/a;", "Lin/swiggy/android/tejas/feature/address/model/a;", "Lin/swiggy/android/tejas/api/RetroResponseFlow;", "addPopAddress", "(Lin/swiggy/android/tejas/feature/address/model/i;)Lkotlinx/coroutines/flow/g;", "Lcom/swiggy/locationplatform/centraladdressservice/v1/CreateAddressRequest;", "Lcom/swiggy/locationplatform/centraladdressservice/v1/CreateAddressResponse;", "Lin/swiggy/android/tejas/api/ProtoResponseFlow;", "addAddress", "(Lcom/swiggy/locationplatform/centraladdressservice/v1/CreateAddressRequest;)Lkotlinx/coroutines/flow/g;", "addAddressV2", "(Lcom/swiggy/locationplatform/centraladdressservice/v1/CreateAddressRequest;Lkotlin/coroutines/d;)Ljava/lang/Object;", "Lcom/swiggy/locationplatform/centraladdressservice/v1/UpdateAddressRequest;", "Lcom/swiggy/locationplatform/centraladdressservice/v1/UpdateAddressResponse;", "updateAddress", "(Lcom/swiggy/locationplatform/centraladdressservice/v1/UpdateAddressRequest;)Lkotlinx/coroutines/flow/g;", "updateAddressV2", "(Lcom/swiggy/locationplatform/centraladdressservice/v1/UpdateAddressRequest;Lkotlin/coroutines/d;)Ljava/lang/Object;", "Lcom/swiggy/locationplatform/centraladdressservice/v1/UpdateAddressEvent;", "updateAddressEvent", "partialAddressUpdate", "(Lcom/swiggy/locationplatform/centraladdressservice/v1/UpdateAddressEvent;)Lkotlinx/coroutines/flow/g;", "", "id", "Lcom/swiggy/locationplatform/centraladdressservice/v1/GetAddressByAddressIDResponse;", "getAddressById", "(Ljava/lang/String;)Lkotlinx/coroutines/flow/g;", AnalyticsAttribute.USER_ID_ATTRIBUTE, "", "entityType", "marketPlaceId", "Lcom/swiggy/locationplatform/centraladdressservice/v1/GetAddressesResponse;", "getAllAddresses", "(Ljava/lang/String;II)Lkotlinx/coroutines/flow/g;", "Lcom/swiggy/locationplatform/centraladdressservice/v1/DeleteAddressRequest;", "Lcom/swiggy/locationplatform/centraladdressservice/v1/DeleteAddressResponse;", "deleteAddress", "(Lcom/swiggy/locationplatform/centraladdressservice/v1/DeleteAddressRequest;)Lkotlinx/coroutines/flow/g;", "isGPSOn", "requestId", "source", "Lcom/swiggy/locationplatform/centraladdressservice/v1/GetDefaultedAddressesResponse;", "getAllDefaultingAddresses", "(Ljava/lang/String;ILjava/lang/String;III)Lkotlinx/coroutines/flow/g;", "Companion", "a", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public interface IAddressMapsProtoApi {

    @NotNull
    public static final String ADDRESS_GET_ALL = "addresses/v1/all?client_id=android-consumer-app";

    @NotNull
    public static final String ADDRESS_PATH = "addresses/v1";

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = Companion.$$INSTANCE;

    @NotNull
    public static final String GET_ADDRESS_DEFAULTING_ALL = "addresses/defaulting/v1/all?clientId=android-consumer-app";

    @NotNull
    public static final String PARTIAL_EDIT_PATH = "addresses/event/v1";

    /* JADX INFO: renamed from: in.swiggy.android.tejas.feature.address.v2.api.IAddressMapsProtoApi$a, reason: from kotlin metadata */
    public static final class Companion {
        static final /* synthetic */ Companion $$INSTANCE = new Companion();

        @NotNull
        public static final String ADDRESS_GET_ALL = "addresses/v1/all?client_id=android-consumer-app";

        @NotNull
        public static final String ADDRESS_PATH = "addresses/v1";

        @NotNull
        public static final String GET_ADDRESS_DEFAULTING_ALL = "addresses/defaulting/v1/all?clientId=android-consumer-app";

        @NotNull
        public static final String PARTIAL_EDIT_PATH = "addresses/event/v1";

        private Companion() {
        }
    }

    static g getAllAddresses$default(IAddressMapsProtoApi iAddressMapsProtoApi, String str, int i2, int i3, int i4, Object obj) {
        if (obj != null) {
            a.y("Super calls with default arguments not supported in this target, function: getAllAddresses");
            return null;
        }
        if ((i4 & 2) != 0) {
            i2 = EntityType.ENTITY_TYPE_CUSTOMER.INSTANCE.f26919a;
        }
        if ((i4 & 4) != 0) {
            i3 = MarketPlaceId.MARKET_PLACE_ID_SWIGGY_IN.INSTANCE.f27026a;
        }
        return iAddressMapsProtoApi.getAllAddresses(str, i2, i3);
    }

    static g getAllDefaultingAddresses$default(IAddressMapsProtoApi iAddressMapsProtoApi, String str, int i2, String str2, int i3, int i4, int i5, int i6, Object obj) {
        if (obj != null) {
            a.y("Super calls with default arguments not supported in this target, function: getAllDefaultingAddresses");
            return null;
        }
        if ((i6 & 16) != 0) {
            i4 = EntityType.ENTITY_TYPE_CUSTOMER.INSTANCE.f26919a;
        }
        int i7 = i4;
        if ((i6 & 32) != 0) {
            i5 = MarketPlaceId.MARKET_PLACE_ID_SWIGGY_IN.INSTANCE.f27026a;
        }
        return iAddressMapsProtoApi.getAllDefaultingAddresses(str, i2, str2, i3, i7, i5);
    }

    @k
    @POST("addresses/v1")
    @NotNull
    g<Response<CreateAddressResponse>> addAddress(@Body @NotNull CreateAddressRequest address);

    @k
    @POST("addresses/v1")
    Object addAddressV2(@Body @NotNull CreateAddressRequest createAddressRequest, @NotNull d<? super Response<CreateAddressResponse>> dVar);

    @POST("api/v2/pop/address/add")
    @NotNull
    g<Response<in.swiggy.android.tejas.commons.api.models.a<in.swiggy.android.tejas.feature.address.model.a>>> addPopAddress(@Body @NotNull i address);

    @k
    @NotNull
    @HTTP(hasBody = true, method = "DELETE", path = "addresses/v1")
    g<Response<DeleteAddressResponse>> deleteAddress(@Body @NotNull DeleteAddressRequest address);

    @k
    @GET("addresses/v1")
    @NotNull
    g<Response<GetAddressByAddressIDResponse>> getAddressById(@NotNull @Query("id") String id);

    @k
    @GET("addresses/v1/all?client_id=android-consumer-app")
    @NotNull
    g<Response<GetAddressesResponse>> getAllAddresses(@NotNull @Query("entityId") String userId, @Query("entityType") int entityType, @Query("marketPlaceId") int marketPlaceId);

    @k
    @GET("addresses/defaulting/v1/all?clientId=android-consumer-app")
    @NotNull
    g<Response<GetDefaultedAddressesResponse>> getAllDefaultingAddresses(@NotNull @Query("entityId") String userId, @Query("isGPSOn") int isGPSOn, @NotNull @Query("requestId") String requestId, @Query("source") int source, @Query("entityType") int entityType, @Query("marketPlaceId") int marketPlaceId);

    @k
    @PUT("addresses/event/v1")
    @NotNull
    g<Response<UpdateAddressResponse>> partialAddressUpdate(@Body @NotNull UpdateAddressEvent updateAddressEvent);

    @k
    @PUT("addresses/v1")
    @NotNull
    g<Response<UpdateAddressResponse>> updateAddress(@Body @NotNull UpdateAddressRequest address);

    @k
    @PUT("addresses/v1")
    Object updateAddressV2(@Body @NotNull UpdateAddressRequest updateAddressRequest, @NotNull d<? super Response<UpdateAddressResponse>> dVar);
}
