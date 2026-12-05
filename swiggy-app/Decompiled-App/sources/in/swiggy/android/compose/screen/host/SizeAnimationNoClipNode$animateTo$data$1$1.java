package in.swiggy.android.compose.screen.host;

import androidx.compose.animation.core.AnimationEndReason;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;

/* JADX INFO: loaded from: classes5.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.compose.screen.host.SizeAnimationNoClipNode$animateTo$data$1$1", f = "AnimateContentSizeNoClip.kt", l = {167}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)V"}, k = 3, mv = {2, 2, 0})
final class SizeAnimationNoClipNode$animateTo$data$1$1 extends SuspendLambda implements Function2<kotlinx.coroutines.d0, kotlin.coroutines.d<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f34597a;
    public final /* synthetic */ th b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ long f34598c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ uh f34599d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SizeAnimationNoClipNode$animateTo$data$1$1(th thVar, long j2, uh uhVar, kotlin.coroutines.d dVar) {
        super(2, dVar);
        this.b = thVar;
        this.f34598c = j2;
        this.f34599d = uhVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
        return new SizeAnimationNoClipNode$animateTo$data$1$1(this.b, this.f34598c, this.f34599d, dVar);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((SizeAnimationNoClipNode$animateTo$data$1$1) create((kotlinx.coroutines.d0) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i2 = this.f34597a;
        if (i2 == 0) {
            kotlin.l.b(obj);
            androidx.compose.animation.core.b bVar = this.b.f35657a;
            androidx.compose.ui.unit.m mVar = new androidx.compose.ui.unit.m(this.f34598c);
            androidx.compose.animation.core.i iVar = this.f34599d.o;
            this.f34597a = 1;
            obj = androidx.compose.animation.core.b.c(bVar, mVar, iVar, null, null, this, 12);
            if (obj == coroutineSingletons) {
                return coroutineSingletons;
            }
        } else {
            if (i2 != 1) {
                defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            kotlin.l.b(obj);
        }
        AnimationEndReason animationEndReason = ((androidx.compose.animation.core.g) obj).b;
        AnimationEndReason animationEndReason2 = AnimationEndReason.BoundReached;
        return Unit.f87273a;
    }
}
