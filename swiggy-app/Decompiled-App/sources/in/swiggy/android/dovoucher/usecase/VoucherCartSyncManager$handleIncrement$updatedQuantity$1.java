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
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.dovoucher.usecase.VoucherCartSyncManager$handleIncrement$updatedQuantity$1", f = "VoucherCartSyncManager.kt", l = {148}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)I"}, k = 3, mv = {2, 2, 0})
final class VoucherCartSyncManager$handleIncrement$updatedQuantity$1 extends SuspendLambda implements Function2<d0, kotlin.coroutines.d<? super Integer>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f47459a;
    public final /* synthetic */ d b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ VoucherItem f47460c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f47461d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public VoucherCartSyncManager$handleIncrement$updatedQuantity$1(d dVar, VoucherItem voucherItem, int i2, kotlin.coroutines.d dVar2) {
        super(2, dVar2);
        this.b = dVar;
        this.f47460c = voucherItem;
        this.f47461d = i2;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
        return new VoucherCartSyncManager$handleIncrement$updatedQuantity$1(this.b, this.f47460c, this.f47461d, dVar);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((VoucherCartSyncManager$handleIncrement$updatedQuantity$1) create((d0) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i2 = this.f47459a;
        if (i2 != 0) {
            if (i2 == 1) {
                l.b(obj);
                return obj;
            }
            defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        l.b(obj);
        b bVar = this.b.f47480a;
        this.f47459a = 1;
        Object objD = bVar.d(this.f47460c, this.f47461d, true, this);
        return objD == coroutineSingletons ? coroutineSingletons : objD;
    }
}
