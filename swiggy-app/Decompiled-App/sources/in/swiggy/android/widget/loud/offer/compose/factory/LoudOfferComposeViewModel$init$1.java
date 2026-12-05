package in.swiggy.android.widget.loud.offer.compose.factory;

import defpackage.e;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.d;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.l;
import kotlinx.coroutines.d0;
import kotlinx.coroutines.flow.q0;
import kotlinx.coroutines.n;

/* JADX INFO: loaded from: classes8.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.widget.loud.offer.compose.factory.LoudOfferComposeViewModel$init$1", f = "LoudOfferComposeViewModel.kt", l = {79}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)V"}, k = 3, mv = {2, 2, 0})
final class LoudOfferComposeViewModel$init$1 extends SuspendLambda implements Function2<d0, d<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f74812a;
    public /* synthetic */ Object b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ a f74813c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LoudOfferComposeViewModel$init$1(a aVar, d dVar) {
        super(2, dVar);
        this.f74813c = aVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final d create(Object obj, d dVar) {
        LoudOfferComposeViewModel$init$1 loudOfferComposeViewModel$init$1 = new LoudOfferComposeViewModel$init$1(this.f74813c, dVar);
        loudOfferComposeViewModel$init$1.b = obj;
        return loudOfferComposeViewModel$init$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((LoudOfferComposeViewModel$init$1) create((d0) obj, (d) obj2)).invokeSuspend(Unit.f87273a);
    }

    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:14:0x0035 -> B:16:0x0038). Please report as a decompilation issue!!! */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        d0 d0Var = (d0) this.b;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i2 = this.f74812a;
        a aVar = this.f74813c;
        if (i2 == 0) {
            l.b(obj);
            if (n.u(d0Var) || aVar.f74823k <= 0) {
                return Unit.f87273a;
            }
            this.b = d0Var;
            this.f74812a = 1;
            if (n.l(1000L, this) == coroutineSingletons) {
                return coroutineSingletons;
            }
        } else {
            if (i2 != 1) {
                e.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            l.b(obj);
        }
        long j2 = aVar.f74823k - 1;
        aVar.f74823k = j2;
        if (j2 <= 0) {
            aVar.f74824l = true;
            Function1 function1 = aVar.b.f69942a.f69926a.p;
            String strP = aVar.f74820h.p();
            if (strP == null) {
                strP = "";
            }
            function1.invoke(new in.swiggy.android.widget.loud.offer.compose.kit.c(strP));
        }
        q0 q0Var = aVar.n;
        in.swiggy.android.widget.loud.offer.compose.kit.b bVarH = aVar.h();
        q0Var.getClass();
        q0Var.l(null, bVarH);
        if (n.u(d0Var)) {
        }
        return Unit.f87273a;
    }
}
