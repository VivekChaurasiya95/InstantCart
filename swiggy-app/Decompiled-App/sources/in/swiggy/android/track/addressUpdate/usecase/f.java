package in.swiggy.android.track.addressUpdate.usecase;

import in.swiggy.android.commons.featureFlags.IFeatureFlags;
import in.swiggy.android.repositories.saveablecontexts.g;
import kotlin.Result;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.k;
import kotlin.l;
import kotlinx.coroutines.n;
import kotlinx.coroutines.o0;
import retrofit2.Response;

/* JADX INFO: loaded from: classes7.dex */
public final class f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final in.swiggy.android.track.addressUpdate.api.c f66250a;
    public final g b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final IFeatureFlags f66251c;

    public f(in.swiggy.android.track.addressUpdate.api.c cVar, g gVar, IFeatureFlags iFeatureFlags) {
        gVar.getClass();
        iFeatureFlags.getClass();
        this.f66250a = cVar;
        this.b = gVar;
        this.f66251c = iFeatureFlags;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object a(String str, String str2, float f2, in.swiggy.koordinates.core.e eVar, ContinuationImpl continuationImpl) {
        FetchEligibleAddressesUseCase$fetchFromLiApi$1 fetchEligibleAddressesUseCase$fetchFromLiApi$1;
        Object failure;
        Integer statusCode;
        if (continuationImpl instanceof FetchEligibleAddressesUseCase$fetchFromLiApi$1) {
            fetchEligibleAddressesUseCase$fetchFromLiApi$1 = (FetchEligibleAddressesUseCase$fetchFromLiApi$1) continuationImpl;
            int i2 = fetchEligibleAddressesUseCase$fetchFromLiApi$1.f66244c;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                fetchEligibleAddressesUseCase$fetchFromLiApi$1.f66244c = i2 - Integer.MIN_VALUE;
            } else {
                fetchEligibleAddressesUseCase$fetchFromLiApi$1 = new FetchEligibleAddressesUseCase$fetchFromLiApi$1(this, continuationImpl);
            }
        } else {
            fetchEligibleAddressesUseCase$fetchFromLiApi$1 = new FetchEligibleAddressesUseCase$fetchFromLiApi$1(this, continuationImpl);
        }
        Object objD = fetchEligibleAddressesUseCase$fetchFromLiApi$1.f66243a;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i3 = fetchEligibleAddressesUseCase$fetchFromLiApi$1.f66244c;
        try {
            if (i3 == 0) {
                l.b(objD);
                in.swiggy.android.track.addressUpdate.models.f fVar = new in.swiggy.android.track.addressUpdate.models.f(str, new in.swiggy.android.track.addressUpdate.models.c(eVar.f85061a, eVar.b), f2, str2);
                k kVar = Result.b;
                kotlinx.coroutines.scheduling.e eVar2 = o0.f88175a;
                kotlinx.coroutines.scheduling.d dVar = kotlinx.coroutines.scheduling.d.f88225a;
                FetchEligibleAddressesUseCase$fetchFromLiApi$2$1 fetchEligibleAddressesUseCase$fetchFromLiApi$2$1 = new FetchEligibleAddressesUseCase$fetchFromLiApi$2$1(this, fVar, null);
                fetchEligibleAddressesUseCase$fetchFromLiApi$1.f66244c = 1;
                objD = n.D(dVar, fetchEligibleAddressesUseCase$fetchFromLiApi$2$1, fetchEligibleAddressesUseCase$fetchFromLiApi$1);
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
        if (Result.a(failure) != null) {
            return new b();
        }
        Response response = (Response) failure;
        in.swiggy.android.track.addressUpdate.models.g gVar = (in.swiggy.android.track.addressUpdate.models.g) response.body();
        if (!response.isSuccessful() || gVar == null) {
            return new b();
        }
        if (gVar.getStatusCode() == null || ((statusCode = gVar.getStatusCode()) != null && statusCode.intValue() == 0)) {
            return gVar.getData() == null ? new b() : new c(gVar.getData());
        }
        return new b();
    }
}
