package in.swiggy.android.dodigitalmenu.usecase;

import androidx.work.impl.model.p;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;

/* JADX INFO: loaded from: classes6.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.dodigitalmenu.usecase.FetchCombinedDigitalMenuUseCase$invoke$1", f = "FetchCombinedDigitalMenuUseCase.kt", l = {}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0005\u001a\u00020\u00042\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u00002\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, d2 = {"Lin/swiggy/android/tejas/f;", "Lin/swiggy/android/tejas/feature/listing/l;", "curtainRaiserResponse", "digitalMenuResponse", "Lin/swiggy/android/dodigitalmenu/usecase/g;", "<anonymous>", "(Lin/swiggy/android/tejas/f;Lin/swiggy/android/tejas/f;)Lin/swiggy/android/dodigitalmenu/usecase/g;"}, k = 3, mv = {2, 2, 0})
final class FetchCombinedDigitalMenuUseCase$invoke$1 extends SuspendLambda implements kotlin.jvm.functions.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public /* synthetic */ in.swiggy.android.tejas.f f46222a;
    public /* synthetic */ in.swiggy.android.tejas.f b;

    @Override // kotlin.jvm.functions.c
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        FetchCombinedDigitalMenuUseCase$invoke$1 fetchCombinedDigitalMenuUseCase$invoke$1 = new FetchCombinedDigitalMenuUseCase$invoke$1(3, (kotlin.coroutines.d) obj3);
        fetchCombinedDigitalMenuUseCase$invoke$1.f46222a = (in.swiggy.android.tejas.f) obj;
        fetchCombinedDigitalMenuUseCase$invoke$1.b = (in.swiggy.android.tejas.f) obj2;
        return fetchCombinedDigitalMenuUseCase$invoke$1.invokeSuspend(Unit.f87273a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object failure;
        Object failure2;
        in.swiggy.android.tejas.f fVar = this.f46222a;
        in.swiggy.android.tejas.f fVar2 = this.b;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        kotlin.l.b(obj);
        if (fVar instanceof in.swiggy.android.tejas.h) {
            kotlin.k kVar = Result.b;
            failure = ((in.swiggy.android.tejas.h) fVar).c();
        } else {
            if (!(fVar instanceof in.swiggy.android.tejas.g)) {
                p.j();
                return null;
            }
            kotlin.k kVar2 = Result.b;
            failure = new Result.Failure(new Exception(((in.swiggy.android.tejas.g) fVar).a().toString()));
        }
        if (fVar2 instanceof in.swiggy.android.tejas.h) {
            failure2 = ((in.swiggy.android.tejas.h) fVar2).c();
        } else {
            if (!(fVar2 instanceof in.swiggy.android.tejas.g)) {
                p.j();
                return null;
            }
            failure2 = new Result.Failure(new Exception(((in.swiggy.android.tejas.g) fVar2).a().toString()));
        }
        return new g(failure, failure2);
    }
}
