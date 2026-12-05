package in.swiggy.android.feature.loyalty;

import defpackage.e;
import in.swiggy.android.commons.utils.f;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.d;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.coroutines.jvm.internal.c;
import kotlin.jvm.functions.Function2;
import kotlin.l;
import kotlinx.coroutines.d0;
import kotlinx.coroutines.n;

/* JADX INFO: loaded from: classes6.dex */
@c(c = "in.swiggy.android.feature.loyalty.LoyaltyStore$updateLoyaltyContext$1$1", f = "LoyaltyStore.kt", l = {113}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)V"}, k = 3, mv = {2, 2, 0})
final class LoyaltyStore$updateLoyaltyContext$1$1 extends SuspendLambda implements Function2<d0, d<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f49563a;
    public final /* synthetic */ a b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ String f49564c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LoyaltyStore$updateLoyaltyContext$1$1(a aVar, String str, d dVar) {
        super(2, dVar);
        this.b = aVar;
        this.f49564c = str;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final d create(Object obj, d dVar) {
        return new LoyaltyStore$updateLoyaltyContext$1$1(this.b, this.f49564c, dVar);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((LoyaltyStore$updateLoyaltyContext$1$1) create((d0) obj, (d) obj2)).invokeSuspend(Unit.f87273a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i2 = this.f49563a;
        if (i2 == 0) {
            l.b(obj);
            CoroutineContext coroutineContextI = com.google.android.gms.internal.mlkit_genai_prompt.a.i(f.c());
            LoyaltyStore$updateLoyaltyContext$1$1$invokeSuspend$$inlined$ioWith$1 loyaltyStore$updateLoyaltyContext$1$1$invokeSuspend$$inlined$ioWith$1 = new LoyaltyStore$updateLoyaltyContext$1$1$invokeSuspend$$inlined$ioWith$1(this.b, this.f49564c, null);
            this.f49563a = 1;
            if (n.D(coroutineContextI, loyaltyStore$updateLoyaltyContext$1$1$invokeSuspend$$inlined$ioWith$1, this) == coroutineSingletons) {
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
