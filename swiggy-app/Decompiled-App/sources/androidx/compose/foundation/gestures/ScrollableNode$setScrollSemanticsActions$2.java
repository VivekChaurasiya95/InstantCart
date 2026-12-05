package androidx.compose.foundation.gestures;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;

/* JADX INFO: loaded from: classes.dex */
@kotlin.coroutines.jvm.internal.c(c = "androidx.compose.foundation.gestures.ScrollableNode$setScrollSemanticsActions$2", f = "Scrollable.kt", l = {610}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0002\u001a\u00020\u00002\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Landroidx/compose/ui/geometry/b;", "offset", "<anonymous>", "(Landroidx/compose/ui/geometry/b;)Landroidx/compose/ui/geometry/b;"}, k = 3, mv = {2, 1, 0})
final class ScrollableNode$setScrollSemanticsActions$2 extends SuspendLambda implements Function2<androidx.compose.ui.geometry.b, kotlin.coroutines.d<? super androidx.compose.ui.geometry.b>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f3233a;
    public /* synthetic */ long b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ e1 f3234c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ScrollableNode$setScrollSemanticsActions$2(e1 e1Var, kotlin.coroutines.d dVar) {
        super(2, dVar);
        this.f3234c = e1Var;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
        ScrollableNode$setScrollSemanticsActions$2 scrollableNode$setScrollSemanticsActions$2 = new ScrollableNode$setScrollSemanticsActions$2(this.f3234c, dVar);
        scrollableNode$setScrollSemanticsActions$2.b = ((androidx.compose.ui.geometry.b) obj).f6991a;
        return scrollableNode$setScrollSemanticsActions$2;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        long j2 = ((androidx.compose.ui.geometry.b) obj).f6991a;
        ScrollableNode$setScrollSemanticsActions$2 scrollableNode$setScrollSemanticsActions$2 = new ScrollableNode$setScrollSemanticsActions$2(this.f3234c, (kotlin.coroutines.d) obj2);
        scrollableNode$setScrollSemanticsActions$2.b = j2;
        return scrollableNode$setScrollSemanticsActions$2.invokeSuspend(Unit.f87273a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i2 = this.f3233a;
        if (i2 != 0) {
            if (i2 == 1) {
                kotlin.l.b(obj);
                return obj;
            }
            defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        kotlin.l.b(obj);
        long j2 = this.b;
        j1 j1Var = this.f3234c.N;
        this.f3233a = 1;
        Object objA = a1.a(j1Var, j2, this);
        return objA == coroutineSingletons ? coroutineSingletons : objA;
    }
}
