package in.swiggy.android.menupage.utils.cart;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.d0;
import kotlinx.coroutines.n;

/* JADX INFO: loaded from: classes6.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.menupage.utils.cart.MroPrefetchService$triggerFlushCarts$1", f = "MroPrefetchService.kt", l = {142, 143}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)V"}, k = 3, mv = {2, 2, 0})
final class MroPrefetchService$triggerFlushCarts$1 extends SuspendLambda implements Function2<d0, kotlin.coroutines.d<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f56729a;
    public final /* synthetic */ k b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ String f56730c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MroPrefetchService$triggerFlushCarts$1(k kVar, String str, kotlin.coroutines.d dVar) {
        super(2, dVar);
        this.b = kVar;
        this.f56730c = str;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
        return new MroPrefetchService$triggerFlushCarts$1(this.b, this.f56730c, dVar);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((MroPrefetchService$triggerFlushCarts$1) create((d0) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
    }

    /* JADX WARN: Code restructure failed: missing block: B:20:0x005f, code lost:
    
        if (r8 == r0) goto L21;
     */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) throws Throwable {
        Object obj2 = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i2 = this.f56729a;
        k kVar = this.b;
        if (i2 != 0) {
            if (i2 == 1) {
                kotlin.l.b(obj);
            } else {
                if (i2 != 2) {
                    defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                kotlin.l.b(obj);
            }
            return Unit.f87273a;
        }
        kotlin.l.b(obj);
        String value = kVar.f56771f.getValue("android_cart_prefetch_config");
        if (value == null) {
            value = "{\"enabled\":\"false\",\"cache_ttl_ms\":\"10000\",\"debounce_ms\":\"300\",\"network_gating_enabled\":\"false\",\"network_gating_speed\":[]}";
        }
        long jB = d.a(kVar, value).b();
        this.f56729a = 1;
        if (n.l(jB, this) != obj2) {
        }
        return obj2;
        com.moengage.core.internal.utils.f fVar = kVar.b;
        this.f56729a = 2;
        Object objD = n.D(in.swiggy.android.commons.utils.f.b().R0(), new MroFlushCartUsecase$invoke$2(fVar, androidx.compose.ui.unit.a.q("x-cart-type", this.f56730c), null), this);
        if (objD != obj2) {
            objD = Unit.f87273a;
        }
    }
}
