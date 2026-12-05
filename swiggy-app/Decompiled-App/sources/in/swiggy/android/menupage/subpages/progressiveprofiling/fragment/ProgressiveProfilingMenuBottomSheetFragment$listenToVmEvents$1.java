package in.swiggy.android.menupage.subpages.progressiveprofiling.fragment;

import androidx.work.impl.model.p;
import defpackage.e;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.d;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.l;
import kotlinx.coroutines.d0;
import kotlinx.coroutines.flow.i;

/* JADX INFO: loaded from: classes6.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.menupage.subpages.progressiveprofiling.fragment.ProgressiveProfilingMenuBottomSheetFragment$listenToVmEvents$1", f = "ProgressiveProfilingMenuBottomSheetFragment.kt", l = {69}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)V"}, k = 3, mv = {2, 2, 0})
final class ProgressiveProfilingMenuBottomSheetFragment$listenToVmEvents$1 extends SuspendLambda implements Function2<d0, d<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f56661a;
    public final /* synthetic */ ProgressiveProfilingMenuBottomSheetFragment b;

    /* JADX INFO: renamed from: in.swiggy.android.menupage.subpages.progressiveprofiling.fragment.ProgressiveProfilingMenuBottomSheetFragment$listenToVmEvents$1$1, reason: invalid class name */
    @kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.menupage.subpages.progressiveprofiling.fragment.ProgressiveProfilingMenuBottomSheetFragment$listenToVmEvents$1$1", f = "ProgressiveProfilingMenuBottomSheetFragment.kt", l = {}, m = "invokeSuspend", v = 1)
    @Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Lin/swiggy/android/menupage/subpages/progressiveprofiling/fragment/b;", "it", "", "<anonymous>", "(Lin/swiggy/android/menupage/subpages/progressiveprofiling/fragment/b;)V"}, k = 3, mv = {2, 2, 0})
    final class AnonymousClass1 extends SuspendLambda implements Function2<b, d<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public /* synthetic */ Object f56662a;
        public final /* synthetic */ ProgressiveProfilingMenuBottomSheetFragment b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(ProgressiveProfilingMenuBottomSheetFragment progressiveProfilingMenuBottomSheetFragment, d dVar) {
            super(2, dVar);
            this.b = progressiveProfilingMenuBottomSheetFragment;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final d create(Object obj, d dVar) {
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.b, dVar);
            anonymousClass1.f56662a = obj;
            return anonymousClass1;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((AnonymousClass1) create((b) obj, (d) obj2)).invokeSuspend(Unit.f87273a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            b bVar = (b) this.f56662a;
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            l.b(obj);
            if (bVar instanceof b) {
                this.b.dismiss();
                return Unit.f87273a;
            }
            p.j();
            return null;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ProgressiveProfilingMenuBottomSheetFragment$listenToVmEvents$1(ProgressiveProfilingMenuBottomSheetFragment progressiveProfilingMenuBottomSheetFragment, d dVar) {
        super(2, dVar);
        this.b = progressiveProfilingMenuBottomSheetFragment;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final d create(Object obj, d dVar) {
        return new ProgressiveProfilingMenuBottomSheetFragment$listenToVmEvents$1(this.b, dVar);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((ProgressiveProfilingMenuBottomSheetFragment$listenToVmEvents$1) create((d0) obj, (d) obj2)).invokeSuspend(Unit.f87273a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i2 = this.f56661a;
        if (i2 == 0) {
            l.b(obj);
            ProgressiveProfilingMenuBottomSheetFragment progressiveProfilingMenuBottomSheetFragment = this.b;
            kotlinx.coroutines.flow.d0 d0Var = ((c) progressiveProfilingMenuBottomSheetFragment.E1()).f56675k;
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(progressiveProfilingMenuBottomSheetFragment, null);
            this.f56661a = 1;
            if (i.h(d0Var, anonymousClass1, this) == coroutineSingletons) {
                return coroutineSingletons;
            }
        } else {
            if (i2 != 1) {
                e.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            l.b(obj);
        }
        return Unit.f87273a;
    }
}
