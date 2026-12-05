package in.swiggy.android.imCart.crouton.compose;

import in.swiggy.android.tejas.im.feature.model.cartdata.instamartitem.toast.OfferToastInfo;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.l;
import kotlinx.coroutines.flow.f0;
import kotlinx.coroutines.flow.i;

/* JADX INFO: loaded from: classes6.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.imCart.crouton.compose.InstamartCartCroutonStateProvider$croutonState$$inlined$flatMapLatest$1", f = "InstamartCartCroutonStateProvider.kt", l = {189}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\u0010\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0005\u001a\u00020\u0004\"\u0004\b\u0000\u0010\u0000\"\u0004\b\u0001\u0010\u0001*\b\u0012\u0004\u0012\u00028\u00000\u00022\u0006\u0010\u0003\u001a\u00028\u0001H\n"}, d2 = {"R", "T", "Lkotlinx/coroutines/flow/h;", "it", "", "<anonymous>"}, k = 3, mv = {2, 2, 0})
public final class InstamartCartCroutonStateProvider$croutonState$$inlined$flatMapLatest$1 extends SuspendLambda implements kotlin.jvm.functions.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f52051a;
    public /* synthetic */ kotlinx.coroutines.flow.h b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public /* synthetic */ Object f52052c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ h f52053d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public InstamartCartCroutonStateProvider$croutonState$$inlined$flatMapLatest$1(kotlin.coroutines.d dVar, h hVar) {
        super(3, dVar);
        this.f52053d = hVar;
    }

    @Override // kotlin.jvm.functions.c
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        InstamartCartCroutonStateProvider$croutonState$$inlined$flatMapLatest$1 instamartCartCroutonStateProvider$croutonState$$inlined$flatMapLatest$1 = new InstamartCartCroutonStateProvider$croutonState$$inlined$flatMapLatest$1((kotlin.coroutines.d) obj3, this.f52053d);
        instamartCartCroutonStateProvider$croutonState$$inlined$flatMapLatest$1.b = (kotlinx.coroutines.flow.h) obj;
        instamartCartCroutonStateProvider$croutonState$$inlined$flatMapLatest$1.f52052c = obj2;
        return instamartCartCroutonStateProvider$croutonState$$inlined$flatMapLatest$1.invokeSuspend(Unit.f87273a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i2 = this.f52051a;
        if (i2 == 0) {
            l.b(obj);
            kotlinx.coroutines.flow.h hVar = this.b;
            f0 f0Var = new f0(new InstamartCartCroutonStateProvider$croutonState$toastTrigger$1$1((OfferToastInfo) this.f52052c, this.f52053d, null));
            this.b = null;
            this.f52052c = null;
            this.f52051a = 1;
            if (i.j(hVar, f0Var, this) == coroutineSingletons) {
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
