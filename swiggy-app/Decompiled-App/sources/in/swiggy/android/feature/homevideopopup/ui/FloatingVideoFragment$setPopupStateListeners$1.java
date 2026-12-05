package in.swiggy.android.feature.homevideopopup.ui;

import androidx.constraintlayout.widget.ConstraintLayout;
import in.swiggy.android.commonapp.databinding.w1;
import in.swiggy.android.feature.homevideopopup.model.VideoEndReason;
import in.swiggy.android.imCart.y;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.d0;
import kotlinx.coroutines.flow.j0;

/* JADX INFO: loaded from: classes6.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.feature.homevideopopup.ui.FloatingVideoFragment$setPopupStateListeners$1", f = "FloatingVideoFragment.kt", l = {1371}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)V"}, k = 3, mv = {2, 2, 0})
final class FloatingVideoFragment$setPopupStateListeners$1 extends SuspendLambda implements Function2<d0, kotlin.coroutines.d<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f49154a;
    public final /* synthetic */ FloatingVideoFragment b;

    /* JADX INFO: renamed from: in.swiggy.android.feature.homevideopopup.ui.FloatingVideoFragment$setPopupStateListeners$1$1, reason: invalid class name */
    @kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.feature.homevideopopup.ui.FloatingVideoFragment$setPopupStateListeners$1$1", f = "FloatingVideoFragment.kt", l = {}, m = "invokeSuspend", v = 1)
    @Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Lin/swiggy/android/imCart/operations/i;", "it", "", "<anonymous>", "(Lin/swiggy/android/imCart/operations/i;)V"}, k = 3, mv = {2, 2, 0})
    final class AnonymousClass1 extends SuspendLambda implements Function2<in.swiggy.android.imCart.operations.i, kotlin.coroutines.d<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ FloatingVideoFragment f49155a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(FloatingVideoFragment floatingVideoFragment, kotlin.coroutines.d dVar) {
            super(2, dVar);
            this.f49155a = floatingVideoFragment;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
            return new AnonymousClass1(this.f49155a, dVar);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((AnonymousClass1) create((in.swiggy.android.imCart.operations.i) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            kotlin.l.b(obj);
            FloatingVideoFragment floatingVideoFragment = this.f49155a;
            ConstraintLayout constraintLayout = ((w1) floatingVideoFragment.t1()).G;
            constraintLayout.getClass();
            if (constraintLayout.getVisibility() == 0) {
                floatingVideoFragment.z1(true, VideoEndReason.NONE);
            }
            return Unit.f87273a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FloatingVideoFragment$setPopupStateListeners$1(FloatingVideoFragment floatingVideoFragment, kotlin.coroutines.d dVar) {
        super(2, dVar);
        this.b = floatingVideoFragment;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
        return new FloatingVideoFragment$setPopupStateListeners$1(this.b, dVar);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((FloatingVideoFragment$setPopupStateListeners$1) create((d0) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i2 = this.f49154a;
        if (i2 == 0) {
            kotlin.l.b(obj);
            FloatingVideoFragment floatingVideoFragment = this.b;
            if (floatingVideoFragment.L1()) {
                y yVar = floatingVideoFragment.p0;
                if (yVar == null) {
                    Intrinsics.l("cart");
                    throw null;
                }
                j0 j0VarX = yVar.x();
                AnonymousClass1 anonymousClass1 = new AnonymousClass1(floatingVideoFragment, null);
                this.f49154a = 1;
                if (kotlinx.coroutines.flow.i.h(j0VarX, anonymousClass1, this) == coroutineSingletons) {
                    return coroutineSingletons;
                }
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
