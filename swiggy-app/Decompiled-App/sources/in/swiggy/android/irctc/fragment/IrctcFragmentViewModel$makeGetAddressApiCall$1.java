package in.swiggy.android.irctc.fragment;

import androidx.work.impl.model.p;
import com.google.firebase.remoteconfig.FirebaseRemoteConfig;
import in.swiggy.android.discovery.models.ApiSource;
import in.swiggy.android.repositories.cart.services.ICartOperationsService;
import in.swiggy.android.tejas.f;
import in.swiggy.android.tejas.feature.address.model.Address;
import in.swiggy.android.tejas.g;
import in.swiggy.android.tejas.h;
import in.swiggy.koordinates.compass.core.dataModels.j;
import in.swiggy.koordinates.compass.core.dataModels.q;
import in.swiggy.koordinates.core.e;
import java.util.ArrayList;
import java.util.HashMap;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.l;

/* JADX INFO: loaded from: classes6.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.irctc.fragment.IrctcFragmentViewModel$makeGetAddressApiCall$1", f = "IrctcFragmentViewModel.kt", l = {}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0005\u001a\u00020\u00042\u0012\u0010\u0003\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, d2 = {"Lin/swiggy/android/tejas/f;", "Lin/swiggy/android/tejas/commons/api/models/a;", "Lin/swiggy/android/tejas/feature/address/model/f;", "it", "", "<anonymous>", "(Lin/swiggy/android/tejas/f;)V"}, k = 3, mv = {2, 2, 0})
final class IrctcFragmentViewModel$makeGetAddressApiCall$1 extends SuspendLambda implements Function2<f, kotlin.coroutines.d<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public /* synthetic */ Object f55268a;
    public final /* synthetic */ d b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ ApiSource f55269c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public IrctcFragmentViewModel$makeGetAddressApiCall$1(d dVar, ApiSource apiSource, kotlin.coroutines.d dVar2) {
        super(2, dVar2);
        this.b = dVar;
        this.f55269c = apiSource;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
        IrctcFragmentViewModel$makeGetAddressApiCall$1 irctcFragmentViewModel$makeGetAddressApiCall$1 = new IrctcFragmentViewModel$makeGetAddressApiCall$1(this.b, this.f55269c, dVar);
        irctcFragmentViewModel$makeGetAddressApiCall$1.f55268a = obj;
        return irctcFragmentViewModel$makeGetAddressApiCall$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((IrctcFragmentViewModel$makeGetAddressApiCall$1) create((f) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        ArrayList addresses;
        f fVar = (f) this.f55268a;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        l.b(obj);
        boolean z = fVar instanceof h;
        ApiSource apiSource = this.f55269c;
        d dVar = this.b;
        if (z) {
            in.swiggy.android.tejas.feature.address.model.f fVar2 = (in.swiggy.android.tejas.feature.address.model.f) ((in.swiggy.android.tejas.commons.api.models.a) ((h) fVar).c()).getData();
            Address address = (fVar2 == null || (addresses = fVar2.getAddresses()) == null) ? null : (Address) CollectionsKt.firstOrNull(addresses);
            if (address == null || address.getLatitude() == FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE || address.getLongitude() == FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE) {
                dVar.d8(apiSource);
            } else {
                double latitude = address.getLatitude();
                double longitude = address.getLongitude();
                e eVar = new e(latitude, longitude);
                dVar.l8 = eVar;
                HashMap map = new HashMap();
                map.put("Latitude", String.valueOf(latitude));
                map.put("Longitude", String.valueOf(longitude));
                dVar.e4().a("IRCTCLandingPageLatLong", map);
                dVar.f8().j(address.getId());
                dVar.f8().l(eVar);
                dagger.a aVar = dVar.P7;
                if (aVar == null) {
                    Intrinsics.l("irctcLocationManager");
                    throw null;
                }
                in.swiggy.android.irctc.d dVar2 = (in.swiggy.android.irctc.d) aVar.get();
                in.swiggy.koordinates.compass.core.b bVarX3 = dVar.X3();
                dVar2.getClass();
                if (dVar2.f55263a == null) {
                    dVar2.f55263a = (j) ((in.swiggy.koordinates.compass.impl.c) bVarX3).f85010f.getValue();
                }
                ((in.swiggy.koordinates.compass.impl.c) bVarX3).f(eVar);
                ICartOperationsService iCartOperationsService = dVar.O7;
                if (iCartOperationsService == null) {
                    Intrinsics.l("cartOperationsService");
                    throw null;
                }
                q qVar = ((j) ((in.swiggy.koordinates.compass.impl.c) dVar.X3()).f85010f.getValue()).b;
                iCartOperationsService.clearStaleFoodCartDeliveryAddress(qVar instanceof in.swiggy.koordinates.compass.core.dataModels.l ? ((in.swiggy.koordinates.compass.core.dataModels.l) qVar).f84868a : null);
                dVar.h8(apiSource);
            }
        } else {
            if (!(fVar instanceof g)) {
                p.j();
                return null;
            }
            dVar.d8(apiSource);
        }
        return Unit.f87273a;
    }
}
