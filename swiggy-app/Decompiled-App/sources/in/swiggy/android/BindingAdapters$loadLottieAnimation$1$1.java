package in.swiggy.android;

import com.airbnb.lottie.LottieAnimationView;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.d0;

/* JADX INFO: loaded from: classes3.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.BindingAdapters$loadLottieAnimation$1$1", f = "BindingAdapters.kt", l = {}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)V"}, k = 3, mv = {2, 2, 0})
final class BindingAdapters$loadLottieAnimation$1$1 extends SuspendLambda implements Function2<d0, kotlin.coroutines.d<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ LottieAnimationView f29213a;
    public final /* synthetic */ com.airbnb.lottie.j b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ float f29214c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ boolean f29215d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BindingAdapters$loadLottieAnimation$1$1(LottieAnimationView lottieAnimationView, com.airbnb.lottie.j jVar, float f2, boolean z, kotlin.coroutines.d dVar) {
        super(2, dVar);
        this.f29213a = lottieAnimationView;
        this.b = jVar;
        this.f29214c = f2;
        this.f29215d = z;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
        return new BindingAdapters$loadLottieAnimation$1$1(this.f29213a, this.b, this.f29214c, this.f29215d, dVar);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((BindingAdapters$loadLottieAnimation$1$1) create((d0) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        kotlin.l.b(obj);
        com.airbnb.lottie.j jVar = this.b;
        LottieAnimationView lottieAnimationView = this.f29213a;
        lottieAnimationView.setComposition(jVar);
        lottieAnimationView.setProgress(this.f29214c);
        if (this.f29215d) {
            lottieAnimationView.j();
        } else {
            lottieAnimationView.i();
        }
        return Unit.f87273a;
    }
}
