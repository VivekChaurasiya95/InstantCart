package in.swiggy.android.dovoucher.usecase;

import com.newrelic.agent.android.instrumentation.Instrumented;
import com.newrelic.agent.android.instrumentation.LogInstrumentation;
import in.swiggy.android.dovoucher.models.VoucherCartData;
import java.util.Map;
import java.util.concurrent.CancellationException;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.l;
import kotlinx.coroutines.d0;
import kotlinx.coroutines.n;

/* JADX INFO: loaded from: classes6.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.dovoucher.usecase.VoucherCartService$schedulePostCartUpdate$1", f = "VoucherCartService.kt", l = {195, 197}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)V"}, k = 3, mv = {2, 2, 0})
@Instrumented
final class VoucherCartService$schedulePostCartUpdate$1 extends SuspendLambda implements Function2<d0, kotlin.coroutines.d<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f47403a;
    public final /* synthetic */ b b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Map f47404c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public VoucherCartService$schedulePostCartUpdate$1(b bVar, Map map, kotlin.coroutines.d dVar) {
        super(2, dVar);
        this.b = bVar;
        this.f47404c = map;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
        return new VoucherCartService$schedulePostCartUpdate$1(this.b, this.f47404c, dVar);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((VoucherCartService$schedulePostCartUpdate$1) create((d0) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
    }

    /* JADX WARN: Code restructure failed: missing block: B:15:0x0046, code lost:
    
        if (r7.b("STEAL_DEAL_CART", r2, r6) == r1) goto L16;
     */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i2 = this.f47403a;
        try {
            if (i2 == 0) {
                l.b(obj);
                this.f47403a = 1;
                if (n.l(200L, this) != coroutineSingletons) {
                }
                return coroutineSingletons;
            }
            if (i2 == 1) {
                l.b(obj);
            } else {
                if (i2 != 2) {
                    defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                l.b(obj);
            }
            return Unit.f87273a;
            in.swiggy.android.dineout.cart.a aVar = this.b.b;
            VoucherCartData voucherCartData = new VoucherCartData(CollectionsKt.E0(this.f47404c.values()));
            this.f47403a = 2;
        } catch (CancellationException e2) {
            throw e2;
        } catch (Exception e3) {
            LogInstrumentation.e("VoucherCartService", "postCart update failed for STEAL_DEAL_CART", e3);
        }
    }
}
