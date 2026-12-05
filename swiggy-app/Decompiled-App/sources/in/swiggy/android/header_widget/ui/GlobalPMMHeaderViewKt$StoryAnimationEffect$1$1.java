package in.swiggy.android.header_widget.ui;

import in.swiggy.android.commonapp_kit.feature.header.CollapseReason;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.d0;

/* JADX INFO: loaded from: classes6.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.header_widget.ui.GlobalPMMHeaderViewKt$StoryAnimationEffect$1$1", f = "GlobalPMMHeaderView.kt", l = {399, in.swiggy.android.tejas.r.ERROR_CODE_BAD_REQUEST}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)V"}, k = 3, mv = {2, 2, 0})
final class GlobalPMMHeaderViewKt$StoryAnimationEffect$1$1 extends SuspendLambda implements Function2<d0, kotlin.coroutines.d<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f51824a;
    public final /* synthetic */ boolean b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ StoryPhase f51825c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Function1 f51826d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Function0 f51827e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ Function1 f51828f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public GlobalPMMHeaderViewKt$StoryAnimationEffect$1$1(boolean z, StoryPhase storyPhase, Function1 function1, Function0 function0, Function1 function2, kotlin.coroutines.d dVar) {
        super(2, dVar);
        this.b = z;
        this.f51825c = storyPhase;
        this.f51826d = function1;
        this.f51827e = function0;
        this.f51828f = function2;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
        return new GlobalPMMHeaderViewKt$StoryAnimationEffect$1$1(this.b, this.f51825c, this.f51826d, this.f51827e, this.f51828f, dVar);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((GlobalPMMHeaderViewKt$StoryAnimationEffect$1$1) create((d0) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
    }

    /* JADX WARN: Code restructure failed: missing block: B:18:0x003b, code lost:
    
        if (kotlinx.coroutines.n.l(2500, r6) == r0) goto L19;
     */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i2 = this.f51824a;
        Function1 function1 = this.f51826d;
        if (i2 != 0) {
            if (i2 == 1) {
                kotlin.l.b(obj);
            } else {
                if (i2 != 2) {
                    defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                kotlin.l.b(obj);
            }
            function1.invoke(StoryPhase.EXPANDING);
            this.f51827e.invoke();
            return Unit.f87273a;
        }
        kotlin.l.b(obj);
        StoryPhase storyPhase = this.f51825c;
        boolean z = this.b;
        if (z && storyPhase == StoryPhase.IDLE) {
            this.f51824a = 1;
            if (in.swiggy.android.header_widget.tooltip_manager.c.a(this) != coroutineSingletons) {
            }
            return coroutineSingletons;
        }
        if (!z && storyPhase != StoryPhase.IDLE) {
            this.f51828f.invoke(CollapseReason.AUTO_COLLAPSE);
            function1.invoke(StoryPhase.COLLAPSING);
        }
        return Unit.f87273a;
        this.f51824a = 2;
    }
}
