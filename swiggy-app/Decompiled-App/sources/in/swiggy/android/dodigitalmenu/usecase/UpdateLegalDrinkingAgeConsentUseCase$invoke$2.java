package in.swiggy.android.dodigitalmenu.usecase;

import kotlin.Metadata;
import kotlin.Result;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;

/* JADX INFO: loaded from: classes6.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.dodigitalmenu.usecase.UpdateLegalDrinkingAgeConsentUseCase$invoke$2", f = "UpdateLegalDrinkingAgeConsentUseCase.kt", l = {36}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0010\u0003\n\u0002\b\u0003\u0010\u0005\u001a\u00020\u0002*\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00020\u00010\u00002\u0006\u0010\u0004\u001a\u00020\u0003H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, d2 = {"Lkotlinx/coroutines/flow/h;", "Lkotlin/Result;", "", "", "throwable", "<anonymous>", "(Lkotlinx/coroutines/flow/h;Ljava/lang/Throwable;)V"}, k = 3, mv = {2, 2, 0})
final class UpdateLegalDrinkingAgeConsentUseCase$invoke$2 extends SuspendLambda implements kotlin.jvm.functions.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f46238a;
    public /* synthetic */ kotlinx.coroutines.flow.h b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public /* synthetic */ Throwable f46239c;

    @Override // kotlin.jvm.functions.c
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        UpdateLegalDrinkingAgeConsentUseCase$invoke$2 updateLegalDrinkingAgeConsentUseCase$invoke$2 = new UpdateLegalDrinkingAgeConsentUseCase$invoke$2(3, (kotlin.coroutines.d) obj3);
        updateLegalDrinkingAgeConsentUseCase$invoke$2.b = (kotlinx.coroutines.flow.h) obj;
        updateLegalDrinkingAgeConsentUseCase$invoke$2.f46239c = (Throwable) obj2;
        return updateLegalDrinkingAgeConsentUseCase$invoke$2.invokeSuspend(Unit.f87273a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        kotlinx.coroutines.flow.h hVar = this.b;
        Throwable th = this.f46239c;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i2 = this.f46238a;
        if (i2 == 0) {
            kotlin.l.b(obj);
            kotlin.k kVar = Result.b;
            Result result = new Result(kotlin.l.a(th));
            this.b = null;
            this.f46239c = null;
            this.f46238a = 1;
            if (hVar.emit(result, this) == coroutineSingletons) {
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
