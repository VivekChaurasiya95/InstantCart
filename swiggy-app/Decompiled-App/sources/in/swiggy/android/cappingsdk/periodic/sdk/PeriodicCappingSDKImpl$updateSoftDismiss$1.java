package in.swiggy.android.cappingsdk.periodic.sdk;

import defpackage.e;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.d;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.coroutines.jvm.internal.c;
import kotlin.jvm.functions.Function2;
import kotlin.l;
import kotlinx.coroutines.d0;

/* JADX INFO: loaded from: classes3.dex */
@c(c = "in.swiggy.android.cappingsdk.periodic.sdk.PeriodicCappingSDKImpl$updateSoftDismiss$1", f = "PeriodicCappingSDKImpl.kt", l = {64}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)V"}, k = 3, mv = {2, 2, 0})
final class PeriodicCappingSDKImpl$updateSoftDismiss$1 extends SuspendLambda implements Function2<d0, d<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f31010a;
    public final /* synthetic */ a b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ in.swiggy.android.cappingsdk.periodic.data.models.d f31011c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PeriodicCappingSDKImpl$updateSoftDismiss$1(in.swiggy.android.cappingsdk.periodic.data.models.d dVar, a aVar, d dVar2) {
        super(2, dVar2);
        this.b = aVar;
        this.f31011c = dVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final d create(Object obj, d dVar) {
        return new PeriodicCappingSDKImpl$updateSoftDismiss$1(this.f31011c, this.b, dVar);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((PeriodicCappingSDKImpl$updateSoftDismiss$1) create((d0) obj, (d) obj2)).invokeSuspend(Unit.f87273a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i2 = this.f31010a;
        if (i2 == 0) {
            l.b(obj);
            in.swiggy.android.cappingsdk.periodic.usecases.a aVar = (in.swiggy.android.cappingsdk.periodic.usecases.a) this.b.b.getF87262a();
            this.f31010a = 1;
            Object objA = aVar.f31034a.a(this.f31011c, new in.swiggy.android.analytics.thirdparty.moengage.a(16), this);
            if (objA != coroutineSingletons) {
                objA = Unit.f87273a;
            }
            if (objA == coroutineSingletons) {
                return coroutineSingletons;
            }
        } else {
            if (i2 != 1) {
                e.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            l.b(obj);
        }
        return Unit.f87273a;
    }
}
