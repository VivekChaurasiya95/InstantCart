package in.swiggy.android.discovery.contextualtrigger.triggers;

import in.swiggy.android.imCart.e0;
import in.swiggy.android.tejas.oldapi.models.order.t;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.d0;
import kotlinx.coroutines.flow.z;

/* JADX INFO: loaded from: classes6.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.discovery.contextualtrigger.triggers.FloatyCartOffsetHandler$setup$1", f = "FloatyCartOffsetHandler.kt", l = {65}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)V"}, k = 3, mv = {2, 2, 0})
final class FloatyCartOffsetHandler$setup$1 extends SuspendLambda implements Function2<d0, kotlin.coroutines.d<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f41697a;
    public final /* synthetic */ k b;

    /* JADX INFO: renamed from: in.swiggy.android.discovery.contextualtrigger.triggers.FloatyCartOffsetHandler$setup$1$1, reason: invalid class name */
    @kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.discovery.contextualtrigger.triggers.FloatyCartOffsetHandler$setup$1$1", f = "FloatyCartOffsetHandler.kt", l = {}, m = "invokeSuspend", v = 1)
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00020\u00042\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u0002H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, d2 = {"Lin/swiggy/android/imCart/e0;", "state", "Lin/swiggy/android/discovery/contextualtrigger/triggers/FloatyOffsetBlockReason;", t.TYPE_BLOCK, "Lkotlin/Pair;", "<anonymous>", "(Lin/swiggy/android/imCart/e0;Lin/swiggy/android/discovery/contextualtrigger/triggers/FloatyOffsetBlockReason;)Lkotlin/Pair;"}, k = 3, mv = {2, 2, 0})
    final class AnonymousClass1 extends SuspendLambda implements kotlin.jvm.functions.c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public /* synthetic */ e0 f41698a;
        public /* synthetic */ FloatyOffsetBlockReason b;

        @Override // kotlin.jvm.functions.c
        public final Object invoke(Object obj, Object obj2, Object obj3) {
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(3, (kotlin.coroutines.d) obj3);
            anonymousClass1.f41698a = (e0) obj;
            anonymousClass1.b = (FloatyOffsetBlockReason) obj2;
            return anonymousClass1.invokeSuspend(Unit.f87273a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            e0 e0Var = this.f41698a;
            FloatyOffsetBlockReason floatyOffsetBlockReason = this.b;
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            kotlin.l.b(obj);
            return new Pair(e0Var, floatyOffsetBlockReason);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FloatyCartOffsetHandler$setup$1(k kVar, kotlin.coroutines.d dVar) {
        super(2, dVar);
        this.b = kVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
        return new FloatyCartOffsetHandler$setup$1(this.b, dVar);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((FloatyCartOffsetHandler$setup$1) create((d0) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i2 = this.f41697a;
        if (i2 == 0) {
            kotlin.l.b(obj);
            k kVar = this.b;
            z zVar = new z((kotlinx.coroutines.flow.g) kVar.f41744c.F(), (kotlinx.coroutines.flow.g) kVar.f41748g, (kotlin.jvm.functions.c) new AnonymousClass1(3, null));
            j jVar = new j(kVar);
            this.f41697a = 1;
            if (zVar.collect(jVar, this) == coroutineSingletons) {
                return coroutineSingletons;
            }
        } else {
            if (i2 != 1) {
                defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            kotlin.l.b(obj);
        }
        return Unit.f87273a;
    }
}
