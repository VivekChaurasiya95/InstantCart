package in.swiggy.android.dodigitalmenu.usecase;

import in.swiggy.android.tejas.commons.error.r;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes6.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.dodigitalmenu.usecase.FetchCombinedDigitalMenuUseCase$invoke$digitalMenuFlow$1", f = "FetchCombinedDigitalMenuUseCase.kt", l = {SkeinParameters.PARAM_TYPE_MESSAGE}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0003\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0006\u001a\u00020\u0005*\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00020\u00010\u00002\u0006\u0010\u0004\u001a\u00020\u0003H\n¢\u0006\u0004\b\u0006\u0010\u0007"}, d2 = {"Lkotlinx/coroutines/flow/h;", "Lin/swiggy/android/tejas/f;", "Lin/swiggy/android/tejas/feature/listing/l;", "", "throwable", "", "<anonymous>", "(Lkotlinx/coroutines/flow/h;Ljava/lang/Throwable;)V"}, k = 3, mv = {2, 2, 0})
final class FetchCombinedDigitalMenuUseCase$invoke$digitalMenuFlow$1 extends SuspendLambda implements kotlin.jvm.functions.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f46225a;
    public /* synthetic */ kotlinx.coroutines.flow.h b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public /* synthetic */ Throwable f46226c;

    @Override // kotlin.jvm.functions.c
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        FetchCombinedDigitalMenuUseCase$invoke$digitalMenuFlow$1 fetchCombinedDigitalMenuUseCase$invoke$digitalMenuFlow$1 = new FetchCombinedDigitalMenuUseCase$invoke$digitalMenuFlow$1(3, (kotlin.coroutines.d) obj3);
        fetchCombinedDigitalMenuUseCase$invoke$digitalMenuFlow$1.b = (kotlinx.coroutines.flow.h) obj;
        fetchCombinedDigitalMenuUseCase$invoke$digitalMenuFlow$1.f46226c = (Throwable) obj2;
        return fetchCombinedDigitalMenuUseCase$invoke$digitalMenuFlow$1.invokeSuspend(Unit.f87273a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        kotlinx.coroutines.flow.h hVar = this.b;
        Throwable th = this.f46226c;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i2 = this.f46225a;
        if (i2 == 0) {
            kotlin.l.b(obj);
            in.swiggy.android.tejas.g gVar = new in.swiggy.android.tejas.g(new r(2, null, th), null, null, 30);
            this.b = null;
            this.f46226c = null;
            this.f46225a = 1;
            if (hVar.emit(gVar, this) == coroutineSingletons) {
                return coroutineSingletons;
            }
        } else {
            if (i2 != 1) {
                defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            kotlin.l.b(obj);
        }
        return Unit.f87273a;
    }
}
