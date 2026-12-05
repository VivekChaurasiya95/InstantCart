package in.swiggy.android.dovoucher.viewmodels;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.d0;

/* JADX INFO: loaded from: classes6.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.dovoucher.viewmodels.VoucherCardViewModel$onAddButtonClick$1", f = "VoucherCardViewModel.kt", l = {209}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)V"}, k = 3, mv = {2, 2, 0})
final class VoucherCardViewModel$onAddButtonClick$1 extends SuspendLambda implements Function2<d0, kotlin.coroutines.d<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f47490a;
    public final /* synthetic */ j b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ String f47491c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public VoucherCardViewModel$onAddButtonClick$1(j jVar, String str, kotlin.coroutines.d dVar) {
        super(2, dVar);
        this.b = jVar;
        this.f47491c = str;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
        return new VoucherCardViewModel$onAddButtonClick$1(this.b, this.f47491c, dVar);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((VoucherCardViewModel$onAddButtonClick$1) create((d0) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i2 = this.f47490a;
        if (i2 == 0) {
            kotlin.l.b(obj);
            this.f47490a = 1;
            if (kotlinx.coroutines.n.l(500L, this) == coroutineSingletons) {
                return coroutineSingletons;
            }
        } else {
            if (i2 != 1) {
                defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            kotlin.l.b(obj);
        }
        j jVar = this.b;
        jVar.f47521l = false;
        in.swiggy.android.listingkit.interfaces.k kVar = jVar.r;
        if (kVar != null) {
            in.swiggy.android.listingkit.interfaces.k.v(kVar, "deeplink", this.f47491c, null, 4);
            return Unit.f87273a;
        }
        Intrinsics.l("clickActionDelegate");
        throw null;
    }
}
