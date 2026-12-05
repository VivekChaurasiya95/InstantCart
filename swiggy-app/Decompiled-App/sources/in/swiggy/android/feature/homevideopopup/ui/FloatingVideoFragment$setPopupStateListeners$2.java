package in.swiggy.android.feature.homevideopopup.ui;

import androidx.constraintlayout.widget.ConstraintLayout;
import in.swiggy.android.commonapp.databinding.w1;
import in.swiggy.android.feature.homevideopopup.model.VideoEndReason;
import in.swiggy.android.instamart.utils.VideoPopupState;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.d0;
import kotlinx.coroutines.flow.j0;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes6.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.feature.homevideopopup.ui.FloatingVideoFragment$setPopupStateListeners$2", f = "FloatingVideoFragment.kt", l = {1380}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)V"}, k = 3, mv = {2, 2, 0})
final class FloatingVideoFragment$setPopupStateListeners$2 extends SuspendLambda implements Function2<d0, kotlin.coroutines.d<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f49156a;
    public final /* synthetic */ FloatingVideoFragment b;

    /* JADX INFO: renamed from: in.swiggy.android.feature.homevideopopup.ui.FloatingVideoFragment$setPopupStateListeners$2$1, reason: invalid class name */
    @kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.feature.homevideopopup.ui.FloatingVideoFragment$setPopupStateListeners$2$1", f = "FloatingVideoFragment.kt", l = {}, m = "invokeSuspend", v = 1)
    @Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n"}, d2 = {"<anonymous>", "", "state", "Lin/swiggy/android/instamart/utils/VideoPopupState;"}, k = 3, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    final class AnonymousClass1 extends SuspendLambda implements Function2<VideoPopupState, kotlin.coroutines.d<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public /* synthetic */ Object f49157a;
        public final /* synthetic */ FloatingVideoFragment b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(FloatingVideoFragment floatingVideoFragment, kotlin.coroutines.d dVar) {
            super(2, dVar);
            this.b = floatingVideoFragment;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.b, dVar);
            anonymousClass1.f49157a = obj;
            return anonymousClass1;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((AnonymousClass1) create((VideoPopupState) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            VideoPopupState videoPopupState = (VideoPopupState) this.f49157a;
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            kotlin.l.b(obj);
            int i2 = i.f49175a[videoPopupState.ordinal()];
            FloatingVideoFragment floatingVideoFragment = this.b;
            if (i2 == 1) {
                ConstraintLayout constraintLayout = ((w1) floatingVideoFragment.t1()).G;
                constraintLayout.getClass();
                if (constraintLayout.getVisibility() == 0) {
                    floatingVideoFragment.z1(true, VideoEndReason.NONE);
                }
            } else if (i2 == 2) {
                FloatingVideoFragment.y1(floatingVideoFragment);
            } else if (i2 == 3) {
                ConstraintLayout constraintLayout2 = ((w1) floatingVideoFragment.t1()).G;
                constraintLayout2.getClass();
                if (constraintLayout2.getVisibility() == 0) {
                    floatingVideoFragment.z1(true, VideoEndReason.NONE);
                } else {
                    FloatingVideoFragment.y1(floatingVideoFragment);
                }
            }
            return Unit.f87273a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FloatingVideoFragment$setPopupStateListeners$2(FloatingVideoFragment floatingVideoFragment, kotlin.coroutines.d dVar) {
        super(2, dVar);
        this.b = floatingVideoFragment;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
        return new FloatingVideoFragment$setPopupStateListeners$2(this.b, dVar);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((FloatingVideoFragment$setPopupStateListeners$2) create((d0) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i2 = this.f49156a;
        if (i2 == 0) {
            kotlin.l.b(obj);
            FloatingVideoFragment floatingVideoFragment = this.b;
            in.swiggy.android.instamart.utils.g gVar = floatingVideoFragment.c0;
            if (gVar == null) {
                Intrinsics.l("videoPopupUtils");
                throw null;
            }
            j0 j0Var = gVar.b;
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(floatingVideoFragment, null);
            this.f49156a = 1;
            if (kotlinx.coroutines.flow.i.h(j0Var, anonymousClass1, this) == coroutineSingletons) {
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
