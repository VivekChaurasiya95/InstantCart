package in.swiggy.android.menu.header;

import androidx.lifecycle.MutableLiveData;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;

/* JADX INFO: loaded from: classes6.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.menu.header.MenuClosingTimerViewModel$showEndTimerText$1", f = "MenuClosingTimerViewModel.kt", l = {379}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)V"}, k = 3, mv = {2, 2, 0})
final class MenuClosingTimerViewModel$showEndTimerText$1 extends SuspendLambda implements Function2<kotlinx.coroutines.d0, kotlin.coroutines.d<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f55803a;
    public final /* synthetic */ j b;

    /* JADX INFO: renamed from: in.swiggy.android.menu.header.MenuClosingTimerViewModel$showEndTimerText$1$1, reason: invalid class name */
    @kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.menu.header.MenuClosingTimerViewModel$showEndTimerText$1$1", f = "MenuClosingTimerViewModel.kt", l = {382}, m = "invokeSuspend", v = 1)
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)V"}, k = 3, mv = {2, 2, 0})
    final class AnonymousClass1 extends SuspendLambda implements Function2<kotlinx.coroutines.d0, kotlin.coroutines.d<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f55804a;
        public final /* synthetic */ j b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ int f55805c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final /* synthetic */ long f55806d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(j jVar, int i2, long j2, kotlin.coroutines.d dVar) {
            super(2, dVar);
            this.b = jVar;
            this.f55805c = i2;
            this.f55806d = j2;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
            return new AnonymousClass1(this.b, this.f55805c, this.f55806d, dVar);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((AnonymousClass1) create((kotlinx.coroutines.d0) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            in.swiggy.matchhours_kit.data.a aVarA;
            in.swiggy.android.tejas.feature.home.model.pageconfig.matchhour.e eVar;
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            int i2 = this.f55804a;
            List listM = null;
            j jVar = this.b;
            if (i2 == 0) {
                kotlin.l.b(obj);
                MutableLiveData mutableLiveData = jVar.v;
                in.swiggy.matchhours_kit.state.f fVar = jVar.p;
                if (fVar != null && (aVarA = fVar.a()) != null && (eVar = aVarA.b) != null) {
                    listM = eVar.m();
                }
                mutableLiveData.setValue(listM);
                jVar.D.f("0m 0s");
                long j2 = ((long) this.f55805c) * this.f55806d * 1000;
                this.f55804a = 1;
                if (kotlinx.coroutines.n.l(j2, this) == coroutineSingletons) {
                    return coroutineSingletons;
                }
            } else {
                if (i2 != 1) {
                    defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                kotlin.l.b(obj);
            }
            jVar.G.f(false);
            return Unit.f87273a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MenuClosingTimerViewModel$showEndTimerText$1(j jVar, kotlin.coroutines.d dVar) {
        super(2, dVar);
        this.b = jVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
        return new MenuClosingTimerViewModel$showEndTimerText$1(this.b, dVar);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((MenuClosingTimerViewModel$showEndTimerText$1) create((kotlinx.coroutines.d0) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        in.swiggy.matchhours_kit.data.a aVarA;
        in.swiggy.android.tejas.feature.home.model.pageconfig.matchhour.e eVar;
        Long lC;
        in.swiggy.matchhours_kit.data.a aVarA2;
        in.swiggy.android.tejas.feature.home.model.pageconfig.matchhour.e eVar2;
        List listM;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i2 = this.f55803a;
        if (i2 == 0) {
            kotlin.l.b(obj);
            j jVar = this.b;
            jVar.t.invoke();
            in.swiggy.matchhours_kit.state.f fVar = jVar.p;
            int size = (fVar == null || (aVarA2 = fVar.a()) == null || (eVar2 = aVarA2.b) == null || (listM = eVar2.m()) == null) ? 0 : listM.size();
            in.swiggy.matchhours_kit.state.f fVar2 = jVar.p;
            long jLongValue = (fVar2 == null || (aVarA = fVar2.a()) == null || (eVar = aVarA.b) == null || (lC = eVar.c()) == null) ? 0L : lC.longValue();
            kotlinx.coroutines.scheduling.e eVar3 = kotlinx.coroutines.o0.f88175a;
            kotlinx.coroutines.android.d dVar = kotlinx.coroutines.internal.m.f88127a;
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(jVar, size, jLongValue, null);
            this.f55803a = 1;
            if (kotlinx.coroutines.n.D(dVar, anonymousClass1, this) == coroutineSingletons) {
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
