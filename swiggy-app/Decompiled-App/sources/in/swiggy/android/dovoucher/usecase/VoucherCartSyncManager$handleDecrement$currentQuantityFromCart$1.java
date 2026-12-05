package in.swiggy.android.dovoucher.usecase;

import in.swiggy.android.dovoucher.models.VoucherItem;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.l;
import kotlinx.coroutines.d0;

/* JADX INFO: loaded from: classes6.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.dovoucher.usecase.VoucherCartSyncManager$handleDecrement$currentQuantityFromCart$1", f = "VoucherCartSyncManager.kt", l = {}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)I"}, k = 3, mv = {2, 2, 0})
final class VoucherCartSyncManager$handleDecrement$currentQuantityFromCart$1 extends SuspendLambda implements Function2<d0, kotlin.coroutines.d<? super Integer>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ d f47427a;
    public final /* synthetic */ VoucherItem b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public VoucherCartSyncManager$handleDecrement$currentQuantityFromCart$1(d dVar, VoucherItem voucherItem, kotlin.coroutines.d dVar2) {
        super(2, dVar2);
        this.f47427a = dVar;
        this.b = voucherItem;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
        return new VoucherCartSyncManager$handleDecrement$currentQuantityFromCart$1(this.f47427a, this.b, dVar);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((VoucherCartSyncManager$handleDecrement$currentQuantityFromCart$1) create((d0) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        l.b(obj);
        return new Integer(this.f47427a.f47480a.c(this.b.getItemId()));
    }
}
