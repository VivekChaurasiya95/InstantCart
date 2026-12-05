package in.swiggy.android.header_widget.ui;

import in.swiggy.android.commonapp_kit.feature.header.CollapseReason;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.d0;

/* JADX INFO: loaded from: classes6.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.header_widget.ui.GlobalPMMHeaderViewKt$StoryAnimationEffect$2$1", f = "GlobalPMMHeaderView.kt", l = {}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)V"}, k = 3, mv = {2, 2, 0})
final class GlobalPMMHeaderViewKt$StoryAnimationEffect$2$1 extends SuspendLambda implements Function2<d0, kotlin.coroutines.d<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ boolean f51829a;
    public final /* synthetic */ boolean b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ StoryPhase f51830c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Function1 f51831d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Function1 f51832e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public GlobalPMMHeaderViewKt$StoryAnimationEffect$2$1(boolean z, boolean z2, StoryPhase storyPhase, Function1 function1, Function1 function2, kotlin.coroutines.d dVar) {
        super(2, dVar);
        this.f51829a = z;
        this.b = z2;
        this.f51830c = storyPhase;
        this.f51831d = function1;
        this.f51832e = function2;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
        return new GlobalPMMHeaderViewKt$StoryAnimationEffect$2$1(this.f51829a, this.b, this.f51830c, this.f51831d, this.f51832e, dVar);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((GlobalPMMHeaderViewKt$StoryAnimationEffect$2$1) create((d0) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        kotlin.l.b(obj);
        if (this.f51829a && !this.b) {
            StoryPhase storyPhase = StoryPhase.PLAYING;
            StoryPhase storyPhase2 = this.f51830c;
            if (storyPhase2 == storyPhase || storyPhase2 == StoryPhase.EXPANDING) {
                this.f51831d.invoke(CollapseReason.AUTO_COLLAPSE);
                this.f51832e.invoke(StoryPhase.COLLAPSING);
            }
        }
        return Unit.f87273a;
    }
}
