package in.swiggy.android.imOverlay.viewmodels;

import in.swiggy.android.imCart.operations.i;
import in.swiggy.android.imCart.y;
import in.swiggy.android.imOverlay.multivariant.viewmodel.m;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.l;
import kotlinx.coroutines.d0;
import kotlinx.coroutines.flow.j0;

/* JADX INFO: loaded from: classes6.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.imOverlay.viewmodels.MiniMxnFragmentViewModel$listenCartUpdates$1", f = "MiniMxnFragmentViewModel.kt", l = {267}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)V"}, k = 3, mv = {2, 2, 0})
final class MiniMxnFragmentViewModel$listenCartUpdates$1 extends SuspendLambda implements Function2<d0, kotlin.coroutines.d<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f52691a;
    public final /* synthetic */ MiniMxnFragmentViewModel b;

    /* JADX INFO: renamed from: in.swiggy.android.imOverlay.viewmodels.MiniMxnFragmentViewModel$listenCartUpdates$1$1, reason: invalid class name */
    @kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.imOverlay.viewmodels.MiniMxnFragmentViewModel$listenCartUpdates$1$1", f = "MiniMxnFragmentViewModel.kt", l = {}, m = "invokeSuspend", v = 1)
    @Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Lin/swiggy/android/imCart/operations/i;", "operation", "", "<anonymous>", "(Lin/swiggy/android/imCart/operations/i;)V"}, k = 3, mv = {2, 2, 0})
    final class AnonymousClass1 extends SuspendLambda implements Function2<i, kotlin.coroutines.d<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public /* synthetic */ Object f52692a;
        public final /* synthetic */ MiniMxnFragmentViewModel b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(MiniMxnFragmentViewModel miniMxnFragmentViewModel, kotlin.coroutines.d dVar) {
            super(2, dVar);
            this.b = miniMxnFragmentViewModel;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.b, dVar);
            anonymousClass1.f52692a = obj;
            return anonymousClass1;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((AnonymousClass1) create((i) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            i iVar = (i) this.f52692a;
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            l.b(obj);
            MiniMxnFragmentViewModel miniMxnFragmentViewModel = this.b;
            for (in.swiggy.android.mvvm.base.a aVar : miniMxnFragmentViewModel.S3().k()) {
                if (aVar instanceof in.swiggy.android.imCart.listeners.b) {
                    ((in.swiggy.android.imCart.listeners.b) aVar).n1(iVar);
                }
            }
            miniMxnFragmentViewModel.T3().n1(iVar);
            in.swiggy.android.instamart_overlay_kit.minimxn.b bVarS3 = miniMxnFragmentViewModel.S3();
            m mVar = bVarS3 instanceof m ? (m) bVarS3 : null;
            if (mVar != null) {
                mVar.D();
            }
            return Unit.f87273a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MiniMxnFragmentViewModel$listenCartUpdates$1(MiniMxnFragmentViewModel miniMxnFragmentViewModel, kotlin.coroutines.d dVar) {
        super(2, dVar);
        this.b = miniMxnFragmentViewModel;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
        return new MiniMxnFragmentViewModel$listenCartUpdates$1(this.b, dVar);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((MiniMxnFragmentViewModel$listenCartUpdates$1) create((d0) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i2 = this.f52691a;
        if (i2 == 0) {
            l.b(obj);
            MiniMxnFragmentViewModel miniMxnFragmentViewModel = this.b;
            dagger.a aVar = miniMxnFragmentViewModel.f52683f;
            if (aVar == null) {
                Intrinsics.l("instamartNativeCart");
                throw null;
            }
            j0 j0VarX = ((y) aVar.get()).x();
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(miniMxnFragmentViewModel, null);
            this.f52691a = 1;
            if (kotlinx.coroutines.flow.i.h(j0VarX, anonymousClass1, this) == coroutineSingletons) {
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
