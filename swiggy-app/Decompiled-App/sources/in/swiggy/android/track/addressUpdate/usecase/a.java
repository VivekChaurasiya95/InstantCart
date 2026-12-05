package in.swiggy.android.track.addressUpdate.usecase;

import in.swiggy.android.tejas.commons.error.g;
import in.swiggy.android.tejas.commons.error.r;
import kotlin.Result;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.k;
import kotlin.l;
import kotlinx.coroutines.n;
import kotlinx.coroutines.o0;
import retrofit2.Response;

/* JADX INFO: loaded from: classes7.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final in.swiggy.android.track.addressUpdate.api.a f66247a;

    public a(in.swiggy.android.track.addressUpdate.api.a aVar, in.swiggy.android.track.addressUpdate.api.b bVar, in.swiggy.android.commons.utils.a aVar2) {
        aVar2.getClass();
        this.f66247a = ((in.swiggy.android.dependencyconfig.d) aVar2).g() ? aVar : bVar;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object a(String str, ContinuationImpl continuationImpl) {
        DeliveryAddressUpdateEligibilityUseCase$checkAddressEditEligibility$1 deliveryAddressUpdateEligibilityUseCase$checkAddressEditEligibility$1;
        Object failure;
        if (continuationImpl instanceof DeliveryAddressUpdateEligibilityUseCase$checkAddressEditEligibility$1) {
            deliveryAddressUpdateEligibilityUseCase$checkAddressEditEligibility$1 = (DeliveryAddressUpdateEligibilityUseCase$checkAddressEditEligibility$1) continuationImpl;
            int i2 = deliveryAddressUpdateEligibilityUseCase$checkAddressEditEligibility$1.f66240c;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                deliveryAddressUpdateEligibilityUseCase$checkAddressEditEligibility$1.f66240c = i2 - Integer.MIN_VALUE;
            } else {
                deliveryAddressUpdateEligibilityUseCase$checkAddressEditEligibility$1 = new DeliveryAddressUpdateEligibilityUseCase$checkAddressEditEligibility$1(this, continuationImpl);
            }
        } else {
            deliveryAddressUpdateEligibilityUseCase$checkAddressEditEligibility$1 = new DeliveryAddressUpdateEligibilityUseCase$checkAddressEditEligibility$1(this, continuationImpl);
        }
        Object objD = deliveryAddressUpdateEligibilityUseCase$checkAddressEditEligibility$1.f66239a;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i3 = deliveryAddressUpdateEligibilityUseCase$checkAddressEditEligibility$1.f66240c;
        try {
            if (i3 == 0) {
                l.b(objD);
                k kVar = Result.b;
                kotlinx.coroutines.scheduling.e eVar = o0.f88175a;
                kotlinx.coroutines.scheduling.d dVar = kotlinx.coroutines.scheduling.d.f88225a;
                DeliveryAddressUpdateEligibilityUseCase$checkAddressEditEligibility$result$1$1 deliveryAddressUpdateEligibilityUseCase$checkAddressEditEligibility$result$1$1 = new DeliveryAddressUpdateEligibilityUseCase$checkAddressEditEligibility$result$1$1(this, str, null);
                deliveryAddressUpdateEligibilityUseCase$checkAddressEditEligibility$1.f66240c = 1;
                objD = n.D(dVar, deliveryAddressUpdateEligibilityUseCase$checkAddressEditEligibility$result$1$1, deliveryAddressUpdateEligibilityUseCase$checkAddressEditEligibility$1);
                if (objD == coroutineSingletons) {
                    return coroutineSingletons;
                }
            } else {
                if (i3 != 1) {
                    defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                l.b(objD);
            }
            failure = (Response) objD;
            k kVar2 = Result.b;
        } catch (Throwable th) {
            k kVar3 = Result.b;
            failure = new Result.Failure(th);
        }
        boolean z = failure instanceof Result.Failure;
        if (z) {
            Throwable thA = Result.a(failure);
            return thA != null ? in.swiggy.android.tejas.f.a.a(in.swiggy.android.tejas.f.Companion, new r(2, null, thA), null, null, 30) : in.swiggy.android.tejas.f.a.a(in.swiggy.android.tejas.f.Companion, new g(7, null, null, null), null, null, 30);
        }
        if (z) {
            failure = null;
        }
        Response response = (Response) failure;
        if (response == null) {
            return in.swiggy.android.tejas.f.a.a(in.swiggy.android.tejas.f.Companion, new g(7, null, null, null), null, null, 30);
        }
        in.swiggy.android.tejas.r.INSTANCE.getClass();
        return in.swiggy.android.tejas.r.g(response);
    }
}
