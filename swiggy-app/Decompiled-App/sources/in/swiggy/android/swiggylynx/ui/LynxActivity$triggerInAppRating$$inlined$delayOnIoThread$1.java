package in.swiggy.android.swiggylynx.ui;

import java.util.concurrent.TimeUnit;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.d0;

/* JADX INFO: loaded from: classes7.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.swiggylynx.ui.LynxActivity$triggerInAppRating$$inlined$delayOnIoThread$1", f = "LynxActivity.kt", l = {145}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)V"}, k = 3, mv = {2, 2, 0})
public final class LynxActivity$triggerInAppRating$$inlined$delayOnIoThread$1 extends SuspendLambda implements Function2<d0, kotlin.coroutines.d<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f65924a;
    public /* synthetic */ Object b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ long f65925c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ d f65926d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LynxActivity$triggerInAppRating$$inlined$delayOnIoThread$1(long j2, kotlin.coroutines.d dVar, d dVar2) {
        super(2, dVar);
        this.f65925c = j2;
        this.f65926d = dVar2;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
        LynxActivity$triggerInAppRating$$inlined$delayOnIoThread$1 lynxActivity$triggerInAppRating$$inlined$delayOnIoThread$1 = new LynxActivity$triggerInAppRating$$inlined$delayOnIoThread$1(this.f65925c, dVar, this.f65926d);
        lynxActivity$triggerInAppRating$$inlined$delayOnIoThread$1.b = obj;
        return lynxActivity$triggerInAppRating$$inlined$delayOnIoThread$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((LynxActivity$triggerInAppRating$$inlined$delayOnIoThread$1) create((d0) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        d0 d0Var = (d0) this.b;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i2 = this.f65924a;
        if (i2 == 0) {
            kotlin.l.b(obj);
            long millis = TimeUnit.SECONDS.toMillis(this.f65925c);
            this.b = d0Var;
            this.f65924a = 1;
            if (kotlinx.coroutines.n.l(millis, this) == coroutineSingletons) {
                return coroutineSingletons;
            }
        } else {
            if (i2 != 1) {
                defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            kotlin.l.b(obj);
        }
        this.f65926d.invoke();
        return Unit.f87273a;
    }
}
