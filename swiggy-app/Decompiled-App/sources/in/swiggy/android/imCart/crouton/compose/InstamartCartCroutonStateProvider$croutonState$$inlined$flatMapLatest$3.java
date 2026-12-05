package in.swiggy.android.imCart.crouton.compose;

import androidx.work.impl.model.p;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.internal.Intrinsics;
import kotlin.l;
import kotlinx.coroutines.flow.f0;
import kotlinx.coroutines.flow.i;
import kotlinx.coroutines.flow.j;

/* JADX INFO: loaded from: classes6.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.imCart.crouton.compose.InstamartCartCroutonStateProvider$croutonState$$inlined$flatMapLatest$3", f = "InstamartCartCroutonStateProvider.kt", l = {189}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\u0010\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0005\u001a\u00020\u0004\"\u0004\b\u0000\u0010\u0000\"\u0004\b\u0001\u0010\u0001*\b\u0012\u0004\u0012\u00028\u00000\u00022\u0006\u0010\u0003\u001a\u00028\u0001H\n"}, d2 = {"R", "T", "Lkotlinx/coroutines/flow/h;", "it", "", "<anonymous>"}, k = 3, mv = {2, 2, 0})
public final class InstamartCartCroutonStateProvider$croutonState$$inlined$flatMapLatest$3 extends SuspendLambda implements kotlin.jvm.functions.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f52056a;
    public /* synthetic */ kotlinx.coroutines.flow.h b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public /* synthetic */ Object f52057c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ h f52058d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public InstamartCartCroutonStateProvider$croutonState$$inlined$flatMapLatest$3(kotlin.coroutines.d dVar, h hVar) {
        super(3, dVar);
        this.f52058d = hVar;
    }

    @Override // kotlin.jvm.functions.c
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        InstamartCartCroutonStateProvider$croutonState$$inlined$flatMapLatest$3 instamartCartCroutonStateProvider$croutonState$$inlined$flatMapLatest$3 = new InstamartCartCroutonStateProvider$croutonState$$inlined$flatMapLatest$3((kotlin.coroutines.d) obj3, this.f52058d);
        instamartCartCroutonStateProvider$croutonState$$inlined$flatMapLatest$3.b = (kotlinx.coroutines.flow.h) obj;
        instamartCartCroutonStateProvider$croutonState$$inlined$flatMapLatest$3.f52057c = obj2;
        return instamartCartCroutonStateProvider$croutonState$$inlined$flatMapLatest$3.invokeSuspend(Unit.f87273a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        kotlinx.coroutines.flow.g jVar;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i2 = this.f52056a;
        if (i2 == 0) {
            l.b(obj);
            kotlinx.coroutines.flow.h hVar = this.b;
            d dVar = (d) this.f52057c;
            if (dVar instanceof c) {
                jVar = new f0(new InstamartCartCroutonStateProvider$croutonState$couponLessNudgeTrigger$3$1(this.f52058d, dVar, null));
            } else {
                if (!Intrinsics.e(dVar, b.f52082a)) {
                    p.j();
                    return null;
                }
                jVar = new j(new f(null, null, null, null, null, 63), 1);
            }
            this.b = null;
            this.f52057c = null;
            this.f52056a = 1;
            if (i.j(hVar, jVar, this) == coroutineSingletons) {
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
