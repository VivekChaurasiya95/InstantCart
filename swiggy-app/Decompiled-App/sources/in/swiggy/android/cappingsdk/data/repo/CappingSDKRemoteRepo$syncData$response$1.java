package in.swiggy.android.cappingsdk.data.repo;

import com.swiggy.sand.frequency.frequencyservice.v1.UpdateCounterResponse;
import defpackage.e;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.d;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.l;
import org.bouncycastle.crypto.params.SkeinParameters;
import retrofit2.Response;

/* JADX INFO: loaded from: classes3.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.cappingsdk.data.repo.CappingSDKRemoteRepo$syncData$response$1", f = "CappingSDKRemoteRepo.kt", l = {50}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001H\n"}, d2 = {"<anonymous>", "Lretrofit2/Response;", "Lcom/swiggy/sand/frequency/frequencyservice/v1/UpdateCounterResponse;"}, k = 3, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
final class CappingSDKRemoteRepo$syncData$response$1 extends SuspendLambda implements Function1<d<? super Response<UpdateCounterResponse>>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f30917a;
    public final /* synthetic */ b b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ ArrayList f30918c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CappingSDKRemoteRepo$syncData$response$1(b bVar, ArrayList arrayList, d dVar) {
        super(1, dVar);
        this.b = bVar;
        this.f30918c = arrayList;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final d create(d dVar) {
        return new CappingSDKRemoteRepo$syncData$response$1(this.b, this.f30918c, dVar);
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        return ((CappingSDKRemoteRepo$syncData$response$1) create((d) obj)).invokeSuspend(Unit.f87273a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i2 = this.f30917a;
        if (i2 == 0) {
            l.b(obj);
            this.f30917a = 1;
            Object objA = b.a(this.b, this.f30918c, this);
            return objA == coroutineSingletons ? coroutineSingletons : objA;
        }
        if (i2 == 1) {
            l.b(obj);
            return obj;
        }
        e.f("call to 'resume' before 'invoke' with coroutine");
        return null;
    }
}
