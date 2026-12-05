package in.swiggy.android.activityservices.impl.quickOverlayAnimation;

import android.view.View;
import com.google.mlkit.vision.common.InputImage;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.d0;

/* JADX INFO: loaded from: classes3.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.activityservices.impl.quickOverlayAnimation.QuickOverlayBottomSheetBehaviorUseCase$bottomSheetCallback$1$onStateChanged$1", f = "QuickOverlayBottomSheetBehaviorUseCase.kt", l = {InputImage.IMAGE_FORMAT_YUV_420_888}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)V"}, k = 3, mv = {2, 2, 0})
final class QuickOverlayBottomSheetBehaviorUseCase$bottomSheetCallback$1$onStateChanged$1 extends SuspendLambda implements Function2<d0, kotlin.coroutines.d<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f29891a;
    public final /* synthetic */ i b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public QuickOverlayBottomSheetBehaviorUseCase$bottomSheetCallback$1$onStateChanged$1(i iVar, kotlin.coroutines.d dVar) {
        super(2, dVar);
        this.b = iVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
        return new QuickOverlayBottomSheetBehaviorUseCase$bottomSheetCallback$1$onStateChanged$1(this.b, dVar);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((QuickOverlayBottomSheetBehaviorUseCase$bottomSheetCallback$1$onStateChanged$1) create((d0) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i2 = this.f29891a;
        if (i2 == 0) {
            kotlin.l.b(obj);
            this.f29891a = 1;
            if (kotlinx.coroutines.n.l(200L, this) == coroutineSingletons) {
                return coroutineSingletons;
            }
        } else {
            if (i2 != 1) {
                defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            kotlin.l.b(obj);
        }
        i iVar = this.b;
        View view = iVar.f29909c.H.f10142e;
        view.getClass();
        if (view.getVisibility() != 0) {
            iVar.c();
        }
        return Unit.f87273a;
    }
}
