package in.swiggy.android.tejas.feature.address.v2.repository;

import com.google.common.collect.ImmutableMap;
import com.google.protobuf.FieldMask;
import com.swiggy.locationplatform.centraladdressservice.v1.Address;
import com.swiggy.locationplatform.centraladdressservice.v1.CreateAddressRequest;
import com.swiggy.locationplatform.centraladdressservice.v1.CreateAddressResponse;
import com.swiggy.locationplatform.centraladdressservice.v1.DeleteAddressRequest;
import com.swiggy.locationplatform.centraladdressservice.v1.EntityCtx;
import com.swiggy.locationplatform.centraladdressservice.v1.EntityType;
import com.swiggy.locationplatform.centraladdressservice.v1.GetAddressByAddressIDResponse;
import com.swiggy.locationplatform.centraladdressservice.v1.InstructionUpdate;
import com.swiggy.locationplatform.centraladdressservice.v1.RequestCtx;
import com.swiggy.locationplatform.centraladdressservice.v1.UpdateAddressEvent;
import com.swiggy.locationplatform.centraladdressservice.v1.UpdateAddressRequest;
import com.swiggy.locationplatform.centraladdressservice.v1.UpdateAddressResponse;
import com.swiggy.locationplatform.centraladdressservice.v1.UpdateEvent;
import com.swiggy.locationplatform.centraladdressservice.v1.UpdateMode;
import com.swiggy.locationplatform.centraladdressservice.v1.UpdateType;
import defpackage.e;
import in.swiggy.android.deeplinks.processor.EditReceiverDetailsProcessor;
import in.swiggy.android.tejas.feature.address.model.k;
import in.swiggy.android.tejas.feature.address.model.l;
import in.swiggy.android.tejas.feature.address.v2.api.IAddressMapsJsonApi;
import in.swiggy.android.tejas.feature.address.v2.api.IAddressMapsProtoApi;
import in.swiggy.android.tejas.feature.address.v2.api.transformer.d;
import in.swiggy.android.tejas.feature.address.v2.api.transformer.f;
import in.swiggy.android.tejas.feature.address.v2.api.transformer.h;
import in.swiggy.android.tejas.feature.address.v2.api.transformer.i;
import in.swiggy.android.tejas.r;
import java.util.Map;
import kotlin.collections.a0;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.flow.g;
import org.jetbrains.annotations.NotNull;
import retrofit2.Response;

/* JADX INFO: loaded from: classes7.dex */
public final class a implements b {

    @NotNull
    private final IAddressMapsProtoApi api;

    @NotNull
    private final d createAddressResponseTransformerV2;

    @NotNull
    private final Map<Class<? extends in.swiggy.android.tejas.coroutineUtils.d>, in.swiggy.android.tejas.coroutineUtils.d> transformers;

    @NotNull
    private final i updateAddressResponseTransformerV2;

    public a(ImmutableMap immutableMap, in.swiggy.android.commons.utils.a aVar, IAddressMapsProtoApi iAddressMapsProtoApi, IAddressMapsJsonApi iAddressMapsJsonApi) {
        immutableMap.getClass();
        aVar.getClass();
        this.transformers = immutableMap;
        this.createAddressResponseTransformerV2 = new d();
        this.updateAddressResponseTransformerV2 = new i();
        this.api = ((in.swiggy.android.dependencyconfig.d) aVar).g() ? iAddressMapsProtoApi : iAddressMapsJsonApi;
    }

    @Override // in.swiggy.android.tejas.feature.address.v2.repository.b
    public final g a(l lVar) {
        InstructionUpdate instructionUpdate;
        lVar.getClass();
        if (Intrinsics.e(lVar.b(), UpdateType.UPDATE_TYPE_INVALID.INSTANCE)) {
            r rVar = r.INSTANCE;
            IAddressMapsProtoApi iAddressMapsProtoApi = this.api;
            k kVarA = lVar.a();
            kVarA.getClass();
            UpdateAddressRequest updateAddressRequest = new UpdateAddressRequest(null, null, null, null, false, null, null, null, 255, null);
            EntityCtx entityCtxC = in.swiggy.android.tejas.feature.address.v2.api.transformer.a.c(kVarA.getUserId());
            RequestCtx requestCtxE = in.swiggy.android.tejas.feature.address.v2.api.transformer.a.e(kVarA.getLaunchSource());
            Address addressA = in.swiggy.android.tejas.feature.address.v2.api.transformer.a.a(kVarA);
            String addressId = kVarA.getAddressId();
            g<Response<UpdateAddressResponse>> gVarUpdateAddress = iAddressMapsProtoApi.updateAddress(UpdateAddressRequest.a(updateAddressRequest, requestCtxE, entityCtxC, addressA, addressId == null ? "" : addressId, null, null, 240));
            in.swiggy.android.tejas.coroutineUtils.d dVar = this.transformers.get(h.class);
            if (dVar != null) {
                return r.d(rVar, gVarUpdateAddress, null, (h) dVar, null, null, null, 118);
            }
            com.google.gson.internal.c.s("null cannot be cast to non-null type `in`.swiggy.android.tejas.feature.address.v2.api.transformer.UpdateAddressResponseTransformer");
            return null;
        }
        r rVar2 = r.INSTANCE;
        IAddressMapsProtoApi iAddressMapsProtoApi2 = this.api;
        String userId = lVar.a().getUserId();
        UpdateAddressEvent updateAddressEvent = new UpdateAddressEvent(null, null, null, null, 15, null);
        EntityCtx entityCtxC2 = in.swiggy.android.tejas.feature.address.v2.api.transformer.a.c(userId);
        RequestCtx requestCtxE2 = in.swiggy.android.tejas.feature.address.v2.api.transformer.a.e(lVar.a().getLaunchSource());
        UpdateType updateTypeB = lVar.b();
        k kVarA2 = lVar.a();
        if (Intrinsics.e(updateTypeB, UpdateType.UPDATE_TYPE_INSTRUCTION.INSTANCE)) {
            String addressId2 = kVarA2.getAddressId();
            String str = addressId2 == null ? "" : addressId2;
            String directionsToReach = kVarA2.getDirectionsToReach();
            String str2 = directionsToReach == null ? "" : directionsToReach;
            String voiceDirectionsUri = kVarA2.getVoiceDirectionsUri();
            instructionUpdate = new InstructionUpdate(str, 0, str2, voiceDirectionsUri == null ? "" : voiceDirectionsUri, null, 18, null);
        } else {
            instructionUpdate = null;
        }
        g<Response<UpdateAddressResponse>> gVarPartialAddressUpdate = iAddressMapsProtoApi2.partialAddressUpdate(new UpdateAddressEvent(requestCtxE2, entityCtxC2, new UpdateEvent(updateTypeB, instructionUpdate, null, 4, null), updateAddressEvent.unknownFields()));
        in.swiggy.android.tejas.coroutineUtils.d dVar2 = this.transformers.get(h.class);
        if (dVar2 != null) {
            return r.d(rVar2, gVarPartialAddressUpdate, null, (h) dVar2, null, null, null, 118);
        }
        com.google.gson.internal.c.s("null cannot be cast to non-null type `in`.swiggy.android.tejas.feature.address.v2.api.transformer.UpdateAddressResponseTransformer");
        return null;
    }

    @Override // in.swiggy.android.tejas.feature.address.v2.repository.b
    public final g b(String str) {
        str.getClass();
        r rVar = r.INSTANCE;
        g allAddresses$default = IAddressMapsProtoApi.getAllAddresses$default(this.api, str, EntityType.ENTITY_TYPE_RAILWAY_STATION.INSTANCE.f26919a, 0, 4, null);
        in.swiggy.android.tejas.coroutineUtils.d dVar = this.transformers.get(f.class);
        if (dVar != null) {
            return r.d(rVar, allAddresses$default, null, (f) dVar, null, null, null, 118);
        }
        com.google.gson.internal.c.s("null cannot be cast to non-null type `in`.swiggy.android.tejas.feature.address.v2.api.transformer.GetAddressesResponseTransformer");
        return null;
    }

    @Override // in.swiggy.android.tejas.feature.address.v2.repository.b
    public final g c(in.swiggy.android.tejas.oldapi.network.requests.h hVar) {
        hVar.getClass();
        r rVar = r.INSTANCE;
        IAddressMapsProtoApi iAddressMapsProtoApi = this.api;
        String str = hVar.mAddressId;
        str.getClass();
        return r.d(rVar, iAddressMapsProtoApi.deleteAddress(new DeleteAddressRequest(str, null, null, null, 14, null)), null, null, null, null, null, 126);
    }

    @Override // in.swiggy.android.tejas.feature.address.v2.repository.b
    public final g d(String str) {
        str.getClass();
        r rVar = r.INSTANCE;
        g allAddresses$default = IAddressMapsProtoApi.getAllAddresses$default(this.api, str, 0, 0, 6, null);
        in.swiggy.android.tejas.coroutineUtils.d dVar = this.transformers.get(f.class);
        if (dVar != null) {
            return r.d(rVar, allAddresses$default, null, (f) dVar, null, null, null, 118);
        }
        com.google.gson.internal.c.s("null cannot be cast to non-null type `in`.swiggy.android.tejas.feature.address.v2.api.transformer.GetAddressesResponseTransformer");
        return null;
    }

    @Override // in.swiggy.android.tejas.feature.address.v2.repository.b
    public final g e(in.swiggy.android.tejas.feature.address.model.i iVar) {
        iVar.getClass();
        r rVar = r.INSTANCE;
        g<Response<CreateAddressResponse>> gVarAddAddress = this.api.addAddress(CreateAddressRequest.a(new CreateAddressRequest(null, null, null, false, null, 31, null), in.swiggy.android.tejas.feature.address.v2.api.transformer.a.e(iVar.getLaunchSource()), in.swiggy.android.tejas.feature.address.v2.api.transformer.a.c(iVar.R()), in.swiggy.android.tejas.feature.address.v2.api.transformer.a.a(iVar), null, 24));
        in.swiggy.android.tejas.coroutineUtils.d dVar = this.transformers.get(in.swiggy.android.tejas.feature.address.v2.api.transformer.c.class);
        if (dVar != null) {
            return r.d(rVar, gVarAddAddress, null, (in.swiggy.android.tejas.feature.address.v2.api.transformer.c) dVar, null, null, null, 118);
        }
        com.google.gson.internal.c.s("null cannot be cast to non-null type `in`.swiggy.android.tejas.feature.address.v2.api.transformer.CreateAddressResponseTransformer");
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    @Override // in.swiggy.android.tejas.feature.address.v2.repository.b
    public final Object f(k kVar, in.swiggy.android.tejas.feature.address.model.b bVar, kotlin.coroutines.d dVar) {
        AddressMapsRepository$updateAddressV2$1 addressMapsRepository$updateAddressV2$1;
        if (dVar instanceof AddressMapsRepository$updateAddressV2$1) {
            addressMapsRepository$updateAddressV2$1 = (AddressMapsRepository$updateAddressV2$1) dVar;
            int i2 = addressMapsRepository$updateAddressV2$1.label;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                addressMapsRepository$updateAddressV2$1.label = i2 - Integer.MIN_VALUE;
            } else {
                addressMapsRepository$updateAddressV2$1 = new AddressMapsRepository$updateAddressV2$1(this, (ContinuationImpl) dVar);
            }
        } else {
            addressMapsRepository$updateAddressV2$1 = new AddressMapsRepository$updateAddressV2$1(this, (ContinuationImpl) dVar);
        }
        Object objUpdateAddressV2 = addressMapsRepository$updateAddressV2$1.result;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i3 = addressMapsRepository$updateAddressV2$1.label;
        if (i3 == 0) {
            kotlin.l.b(objUpdateAddressV2);
            IAddressMapsProtoApi iAddressMapsProtoApi = this.api;
            kVar.getClass();
            bVar.getClass();
            EntityCtx entityCtxC = in.swiggy.android.tejas.feature.address.v2.api.transformer.a.c(kVar.getUserId());
            RequestCtx requestCtxE = in.swiggy.android.tejas.feature.address.v2.api.transformer.a.e(kVar.getLaunchSource());
            Address addressA = in.swiggy.android.tejas.feature.address.v2.api.transformer.b.a(kVar, bVar);
            String addressId = kVar.getAddressId();
            if (addressId == null) {
                addressId = "";
            }
            UpdateAddressRequest updateAddressRequest = new UpdateAddressRequest(requestCtxE, entityCtxC, addressA, addressId, true, null, null, null, 224, null);
            addressMapsRepository$updateAddressV2$1.L$0 = null;
            addressMapsRepository$updateAddressV2$1.L$1 = null;
            addressMapsRepository$updateAddressV2$1.label = 1;
            objUpdateAddressV2 = iAddressMapsProtoApi.updateAddressV2(updateAddressRequest, addressMapsRepository$updateAddressV2$1);
            if (objUpdateAddressV2 == coroutineSingletons) {
                return coroutineSingletons;
            }
        } else {
            if (i3 != 1) {
                e.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            kotlin.l.b(objUpdateAddressV2);
        }
        UpdateAddressResponse updateAddressResponse = (UpdateAddressResponse) ((Response) objUpdateAddressV2).body();
        this.updateAddressResponseTransformerV2.getClass();
        return i.a(updateAddressResponse);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0015  */
    @Override // in.swiggy.android.tejas.feature.address.v2.repository.b
    public final Object g(in.swiggy.android.tejas.feature.address.model.i iVar, in.swiggy.android.tejas.feature.address.model.b bVar, kotlin.coroutines.d dVar) {
        AddressMapsRepository$addAddressV2$1 addressMapsRepository$addAddressV2$1;
        if (dVar instanceof AddressMapsRepository$addAddressV2$1) {
            addressMapsRepository$addAddressV2$1 = (AddressMapsRepository$addAddressV2$1) dVar;
            int i2 = addressMapsRepository$addAddressV2$1.label;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                addressMapsRepository$addAddressV2$1.label = i2 - Integer.MIN_VALUE;
            } else {
                addressMapsRepository$addAddressV2$1 = new AddressMapsRepository$addAddressV2$1(this, (ContinuationImpl) dVar);
            }
        } else {
            addressMapsRepository$addAddressV2$1 = new AddressMapsRepository$addAddressV2$1(this, (ContinuationImpl) dVar);
        }
        Object objAddAddressV2 = addressMapsRepository$addAddressV2$1.result;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i3 = addressMapsRepository$addAddressV2$1.label;
        if (i3 == 0) {
            kotlin.l.b(objAddAddressV2);
            IAddressMapsProtoApi iAddressMapsProtoApi = this.api;
            iVar.getClass();
            bVar.getClass();
            CreateAddressRequest createAddressRequest = new CreateAddressRequest(in.swiggy.android.tejas.feature.address.v2.api.transformer.a.e(iVar.getLaunchSource()), in.swiggy.android.tejas.feature.address.v2.api.transformer.a.c(iVar.R()), in.swiggy.android.tejas.feature.address.v2.api.transformer.b.a(iVar, bVar), true, null, 16, null);
            addressMapsRepository$addAddressV2$1.L$0 = null;
            addressMapsRepository$addAddressV2$1.L$1 = null;
            addressMapsRepository$addAddressV2$1.label = 1;
            objAddAddressV2 = iAddressMapsProtoApi.addAddressV2(createAddressRequest, addressMapsRepository$addAddressV2$1);
            if (objAddAddressV2 == coroutineSingletons) {
                return coroutineSingletons;
            }
        } else {
            if (i3 != 1) {
                e.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            kotlin.l.b(objAddAddressV2);
        }
        CreateAddressResponse createAddressResponse = (CreateAddressResponse) ((Response) objAddAddressV2).body();
        this.createAddressResponseTransformerV2.getClass();
        return d.a(createAddressResponse);
    }

    @Override // in.swiggy.android.tejas.feature.address.v2.repository.b
    public final g getAddressById(String str) {
        str.getClass();
        r rVar = r.INSTANCE;
        g<Response<GetAddressByAddressIDResponse>> addressById = this.api.getAddressById(str);
        in.swiggy.android.tejas.coroutineUtils.d dVar = this.transformers.get(in.swiggy.android.tejas.feature.address.v2.api.transformer.e.class);
        if (dVar != null) {
            return r.d(rVar, addressById, null, (in.swiggy.android.tejas.feature.address.v2.api.transformer.e) dVar, null, null, null, 118);
        }
        com.google.gson.internal.c.s("null cannot be cast to non-null type `in`.swiggy.android.tejas.feature.address.v2.api.transformer.GetAddressByIdResponseTransformer");
        return null;
    }

    @Override // in.swiggy.android.tejas.feature.address.v2.repository.b
    public final g h(l lVar) {
        r rVar = r.INSTANCE;
        IAddressMapsProtoApi iAddressMapsProtoApi = this.api;
        k kVarA = lVar.a();
        kVarA.getClass();
        Address addressA = in.swiggy.android.tejas.feature.address.v2.api.transformer.a.a(kVarA);
        EntityCtx entityCtxC = in.swiggy.android.tejas.feature.address.v2.api.transformer.a.c(kVarA.getUserId());
        RequestCtx requestCtxE = in.swiggy.android.tejas.feature.address.v2.api.transformer.a.e(kVarA.getLaunchSource());
        String addressId = kVarA.getAddressId();
        if (addressId == null) {
            addressId = "";
        }
        g<Response<UpdateAddressResponse>> gVarUpdateAddress = iAddressMapsProtoApi.updateAddress(new UpdateAddressRequest(requestCtxE, entityCtxC, addressA, addressId, false, UpdateMode.UPDATE_MODE_PARTIAL.INSTANCE, new FieldMask(a0.j("contact_name", EditReceiverDetailsProcessor.KEY_RECEIVER_NUMBER, "address_category", "tags"), null, 2, null), null, 144, null));
        in.swiggy.android.tejas.coroutineUtils.d dVar = this.transformers.get(h.class);
        if (dVar != null) {
            return r.d(rVar, gVarUpdateAddress, null, (h) dVar, null, null, null, 118);
        }
        com.google.gson.internal.c.s("null cannot be cast to non-null type `in`.swiggy.android.tejas.feature.address.v2.api.transformer.UpdateAddressResponseTransformer");
        return null;
    }
}
