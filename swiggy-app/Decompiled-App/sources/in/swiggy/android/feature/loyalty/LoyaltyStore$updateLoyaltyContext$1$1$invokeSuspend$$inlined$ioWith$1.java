package in.swiggy.android.feature.loyalty;

import com.facebook.appevents.internal.e;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.d;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.coroutines.jvm.internal.c;
import kotlin.jvm.functions.Function2;
import kotlin.l;
import kotlinx.coroutines.d0;

/* JADX INFO: loaded from: classes6.dex */
@c(c = "in.swiggy.android.feature.loyalty.LoyaltyStore$updateLoyaltyContext$1$1$invokeSuspend$$inlined$ioWith$1", f = "LoyaltyStore.kt", l = {}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\b\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0002\u001a\u00028\u0000\"\u0004\b\u0000\u0010\u0000*\u00020\u0001H\n"}, d2 = {"T", "Lkotlinx/coroutines/d0;", "<anonymous>"}, k = 3, mv = {2, 2, 0})
public final class LoyaltyStore$updateLoyaltyContext$1$1$invokeSuspend$$inlined$ioWith$1 extends SuspendLambda implements Function2<d0, d<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public /* synthetic */ Object f49565a;
    public final /* synthetic */ a b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ String f49566c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LoyaltyStore$updateLoyaltyContext$1$1$invokeSuspend$$inlined$ioWith$1(a aVar, String str, d dVar) {
        super(2, dVar);
        this.b = aVar;
        this.f49566c = str;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final d create(Object obj, d dVar) {
        LoyaltyStore$updateLoyaltyContext$1$1$invokeSuspend$$inlined$ioWith$1 loyaltyStore$updateLoyaltyContext$1$1$invokeSuspend$$inlined$ioWith$1 = new LoyaltyStore$updateLoyaltyContext$1$1$invokeSuspend$$inlined$ioWith$1(this.b, this.f49566c, dVar);
        loyaltyStore$updateLoyaltyContext$1$1$invokeSuspend$$inlined$ioWith$1.f49565a = obj;
        return loyaltyStore$updateLoyaltyContext$1$1$invokeSuspend$$inlined$ioWith$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((LoyaltyStore$updateLoyaltyContext$1$1$invokeSuspend$$inlined$ioWith$1) create((d0) obj, (d) obj2)).invokeSuspend(Unit.f87273a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        l.b(obj);
        e.P(this.b.b(), "loyalty_context", this.f49566c);
        return Unit.f87273a;
    }
}
