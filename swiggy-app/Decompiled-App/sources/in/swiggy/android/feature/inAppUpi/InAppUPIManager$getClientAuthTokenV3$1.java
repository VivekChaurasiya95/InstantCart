package in.swiggy.android.feature.inAppUpi;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.l;
import kotlinx.coroutines.d0;

/* JADX INFO: loaded from: classes6.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.feature.inAppUpi.InAppUPIManager$getClientAuthTokenV3$1", f = "InAppUPIManager.kt", l = {194}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)V"}, k = 3, mv = {2, 2, 0})
final class InAppUPIManager$getClientAuthTokenV3$1 extends SuspendLambda implements Function2<d0, kotlin.coroutines.d<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f49184a;
    public final /* synthetic */ e b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ String f49185c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ in.swiggy.android.payment.utility.a f49186d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public InAppUPIManager$getClientAuthTokenV3$1(e eVar, String str, in.swiggy.android.payment.utility.a aVar, kotlin.coroutines.d dVar) {
        super(2, dVar);
        this.b = eVar;
        this.f49185c = str;
        this.f49186d = aVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
        return new InAppUPIManager$getClientAuthTokenV3$1(this.b, this.f49185c, this.f49186d, dVar);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((InAppUPIManager$getClientAuthTokenV3$1) create((d0) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i2 = this.f49184a;
        if (i2 == 0) {
            l.b(obj);
            this.f49184a = 1;
            if (this.b.a(this.f49185c, this.f49186d, this) == coroutineSingletons) {
                return coroutineSingletons;
            }
        } else {
            if (i2 != 1) {
                defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            l.b(obj);
        }
        return Unit.f87273a;
    }
}
