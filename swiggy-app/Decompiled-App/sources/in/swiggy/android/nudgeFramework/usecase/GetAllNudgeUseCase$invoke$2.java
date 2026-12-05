package in.swiggy.android.nudgeFramework.usecase;

import defpackage.e;
import in.swiggy.android.nudgeFramework.network.models.f;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.d;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.coroutines.jvm.internal.c;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Ref$ObjectRef;
import kotlin.l;
import kotlinx.coroutines.d0;
import retrofit2.Response;

/* JADX INFO: loaded from: classes6.dex */
@c(c = "in.swiggy.android.nudgeFramework.usecase.GetAllNudgeUseCase$invoke$2", f = "GetAllNudgeUseCase.kt", l = {23}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)V"}, k = 3, mv = {2, 2, 0})
final class GetAllNudgeUseCase$invoke$2 extends SuspendLambda implements Function2<d0, d<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f60542a;
    public final /* synthetic */ a b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Ref$ObjectRef f60543c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public GetAllNudgeUseCase$invoke$2(a aVar, Ref$ObjectRef ref$ObjectRef, d dVar) {
        super(2, dVar);
        this.b = aVar;
        this.f60543c = ref$ObjectRef;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final d create(Object obj, d dVar) {
        return new GetAllNudgeUseCase$invoke$2(this.b, this.f60543c, dVar);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((GetAllNudgeUseCase$invoke$2) create((d0) obj, (d) obj2)).invokeSuspend(Unit.f87273a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i2 = this.f60542a;
        if (i2 == 0) {
            l.b(obj);
            in.swiggy.android.nudgeFramework.network.api.a aVar = this.b.f60544a;
            this.f60542a = 1;
            obj = aVar.a("SWIGGY", "ADDRESS_SMART_NUDGES", "MOBILE", this);
            if (obj == coroutineSingletons) {
                return coroutineSingletons;
            }
        } else {
            if (i2 != 1) {
                e.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            l.b(obj);
        }
        Response response = (Response) obj;
        f fVar = (f) response.body();
        this.f60543c.f87429a = (!response.isSuccessful() || fVar == null || fVar.getData() == null) ? in.swiggy.android.nudgeFramework.a.f60506a : in.swiggy.android.mxn.feature.floatingwidget.view.a.R(fVar.getData());
        return Unit.f87273a;
    }
}
