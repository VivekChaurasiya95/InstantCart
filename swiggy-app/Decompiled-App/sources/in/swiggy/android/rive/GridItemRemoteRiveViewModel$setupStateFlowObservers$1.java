package in.swiggy.android.rive;

import kotlin.Metadata;
import kotlin.Triple;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.d0;
import kotlinx.coroutines.flow.q0;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes6.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.rive.GridItemRemoteRiveViewModel$setupStateFlowObservers$1", f = "GridItemRemoteRiveViewModel.kt", l = {291}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)V"}, k = 3, mv = {2, 2, 0})
final class GridItemRemoteRiveViewModel$setupStateFlowObservers$1 extends SuspendLambda implements Function2<d0, kotlin.coroutines.d<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f62890a;
    public /* synthetic */ Object b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ e f62891c;

    /* JADX INFO: renamed from: in.swiggy.android.rive.GridItemRemoteRiveViewModel$setupStateFlowObservers$1$1, reason: invalid class name */
    @kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.rive.GridItemRemoteRiveViewModel$setupStateFlowObservers$1$1", f = "GridItemRemoteRiveViewModel.kt", l = {278}, m = "invokeSuspend", v = 1)
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)V"}, k = 3, mv = {2, 2, 0})
    final class AnonymousClass1 extends SuspendLambda implements Function2<d0, kotlin.coroutines.d<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f62892a;
        public final /* synthetic */ e b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(e eVar, kotlin.coroutines.d dVar) {
            super(2, dVar);
            this.b = eVar;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
            return new AnonymousClass1(this.b, dVar);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((AnonymousClass1) create((d0) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            int i2 = this.f62892a;
            if (i2 == 0) {
                kotlin.l.b(obj);
                e eVar = this.b;
                q0 q0Var = eVar.M;
                d dVar = new d(eVar, 0);
                this.f62892a = 1;
                if (q0Var.collect(dVar, this) == coroutineSingletons) {
                    return coroutineSingletons;
                }
            } else {
                if (i2 != 1) {
                    defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                kotlin.l.b(obj);
            }
            androidx.work.impl.model.p.e();
            return null;
        }
    }

    /* JADX INFO: renamed from: in.swiggy.android.rive.GridItemRemoteRiveViewModel$setupStateFlowObservers$1$2, reason: invalid class name */
    @kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.rive.GridItemRemoteRiveViewModel$setupStateFlowObservers$1$2", f = "GridItemRemoteRiveViewModel.kt", l = {}, m = "invokeSuspend", v = 1)
    @Metadata(d1 = {"\u0000\u0012\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\u0010\b\n\u0002\b\u0003\u0010\u0000\u001a\u0014\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00020\u00012\u0006\u0010\u0004\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u0002H\n"}, d2 = {"<anonymous>", "Lkotlin/Triple;", "", "", "isLoaded", "visibilityPct", "foreground"}, k = 3, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    final class AnonymousClass2 extends SuspendLambda implements kotlin.jvm.functions.d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public /* synthetic */ boolean f62893a;
        public /* synthetic */ int b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public /* synthetic */ boolean f62894c;

        @Override // kotlin.jvm.functions.d
        public final Object invoke(Object obj, Object obj2, Object obj3, Object obj4) {
            boolean zBooleanValue = ((Boolean) obj).booleanValue();
            int iIntValue = ((Number) obj2).intValue();
            boolean zBooleanValue2 = ((Boolean) obj3).booleanValue();
            AnonymousClass2 anonymousClass2 = new AnonymousClass2(4, (kotlin.coroutines.d) obj4);
            anonymousClass2.f62893a = zBooleanValue;
            anonymousClass2.b = iIntValue;
            anonymousClass2.f62894c = zBooleanValue2;
            return anonymousClass2.invokeSuspend(Unit.f87273a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            boolean z = this.f62893a;
            int i2 = this.b;
            boolean z2 = this.f62894c;
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            kotlin.l.b(obj);
            return new Triple(Boolean.valueOf(z), new Integer(i2), Boolean.valueOf(z2));
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public GridItemRemoteRiveViewModel$setupStateFlowObservers$1(e eVar, kotlin.coroutines.d dVar) {
        super(2, dVar);
        this.f62891c = eVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
        GridItemRemoteRiveViewModel$setupStateFlowObservers$1 gridItemRemoteRiveViewModel$setupStateFlowObservers$1 = new GridItemRemoteRiveViewModel$setupStateFlowObservers$1(this.f62891c, dVar);
        gridItemRemoteRiveViewModel$setupStateFlowObservers$1.b = obj;
        return gridItemRemoteRiveViewModel$setupStateFlowObservers$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((GridItemRemoteRiveViewModel$setupStateFlowObservers$1) create((d0) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        d0 d0Var = (d0) this.b;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i2 = this.f62890a;
        int i3 = 1;
        if (i2 == 0) {
            kotlin.l.b(obj);
            e eVar = this.f62891c;
            kotlinx.coroutines.n.w(d0Var, null, null, new AnonymousClass1(eVar, null), 3);
            kotlinx.coroutines.flow.o oVarA = kotlinx.coroutines.flow.m.a(eVar.e1, eVar.g1, eVar.p1, new AnonymousClass2(4, null));
            d dVar = new d(eVar, i3);
            this.b = null;
            this.f62890a = 1;
            if (oVarA.collect(dVar, this) == coroutineSingletons) {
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
