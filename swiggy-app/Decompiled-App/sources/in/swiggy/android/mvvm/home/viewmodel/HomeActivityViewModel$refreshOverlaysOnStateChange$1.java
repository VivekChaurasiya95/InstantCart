package in.swiggy.android.mvvm.home.viewmodel;

import in.swiggy.grouporder.states.InteractionType;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.flow.q0;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.mvvm.home.viewmodel.HomeActivityViewModel$refreshOverlaysOnStateChange$1", f = "HomeActivityViewModel.kt", l = {3051}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)V"}, k = 3, mv = {2, 2, 0})
final class HomeActivityViewModel$refreshOverlaysOnStateChange$1 extends SuspendLambda implements Function2<kotlinx.coroutines.d0, kotlin.coroutines.d<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f57785a;
    public final /* synthetic */ w b;

    /* JADX INFO: renamed from: in.swiggy.android.mvvm.home.viewmodel.HomeActivityViewModel$refreshOverlaysOnStateChange$1$1, reason: invalid class name */
    @kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.mvvm.home.viewmodel.HomeActivityViewModel$refreshOverlaysOnStateChange$1$1", f = "HomeActivityViewModel.kt", l = {3053}, m = "invokeSuspend", v = 1)
    @Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n"}, d2 = {"<anonymous>", "", "it", "Lin/swiggy/grouporder/states/InteractionType;"}, k = 3, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    final class AnonymousClass1 extends SuspendLambda implements Function2<InteractionType, kotlin.coroutines.d<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f57786a;
        public /* synthetic */ Object b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ w f57787c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(w wVar, kotlin.coroutines.d dVar) {
            super(2, dVar);
            this.f57787c = wVar;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.f57787c, dVar);
            anonymousClass1.b = obj;
            return anonymousClass1;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((AnonymousClass1) create((InteractionType) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            InteractionType interactionType = (InteractionType) this.b;
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            int i2 = this.f57786a;
            w wVar = this.f57787c;
            if (i2 == 0) {
                kotlin.l.b(obj);
                if (interactionType != InteractionType.IDLE) {
                    in.swiggy.android.overlays.groupOrderCrouton.store.a aVar = (in.swiggy.android.overlays.groupOrderCrouton.store.a) wVar.f57865k.get();
                    this.b = null;
                    this.f57786a = 1;
                    Object objD = ((in.swiggy.android.overlays.impl.a) ((in.swiggy.android.overlays.groupOrderCrouton.store.b) aVar).f61359a).d(this);
                    if (objD != coroutineSingletons) {
                        objD = Unit.f87273a;
                    }
                    if (objD == coroutineSingletons) {
                        return coroutineSingletons;
                    }
                }
                return Unit.f87273a;
            }
            if (i2 != 1) {
                defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            kotlin.l.b(obj);
            wVar.A5();
            return Unit.f87273a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public HomeActivityViewModel$refreshOverlaysOnStateChange$1(w wVar, kotlin.coroutines.d dVar) {
        super(2, dVar);
        this.b = wVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
        return new HomeActivityViewModel$refreshOverlaysOnStateChange$1(this.b, dVar);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((HomeActivityViewModel$refreshOverlaysOnStateChange$1) create((kotlinx.coroutines.d0) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i2 = this.f57785a;
        if (i2 == 0) {
            kotlin.l.b(obj);
            w wVar = this.b;
            dagger.a aVar = wVar.X2;
            if (aVar == null) {
                Intrinsics.l("groupCartSessionHandler");
                throw null;
            }
            q0 q0Var = ((in.swiggy.grouporder.m) aVar.get()).r;
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(wVar, null);
            this.f57785a = 1;
            if (kotlinx.coroutines.flow.i.h(q0Var, anonymousClass1, this) == coroutineSingletons) {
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
