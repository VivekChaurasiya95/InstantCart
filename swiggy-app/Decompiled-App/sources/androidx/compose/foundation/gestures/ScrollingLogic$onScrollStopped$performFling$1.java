package androidx.compose.foundation.gestures;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;

/* JADX INFO: loaded from: classes3.dex */
@kotlin.coroutines.jvm.internal.c(c = "androidx.compose.foundation.gestures.ScrollingLogic$onScrollStopped$performFling$1", f = "Scrollable.kt", l = {864, 867, 870}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0002\u001a\u00020\u00002\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Landroidx/compose/ui/unit/q;", "velocity", "<anonymous>", "(Landroidx/compose/ui/unit/q;)Landroidx/compose/ui/unit/q;"}, k = 3, mv = {2, 1, 0})
final class ScrollingLogic$onScrollStopped$performFling$1 extends SuspendLambda implements Function2<androidx.compose.ui.unit.q, kotlin.coroutines.d<? super androidx.compose.ui.unit.q>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public long f3245a;
    public int b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public /* synthetic */ long f3246c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ j1 f3247d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ScrollingLogic$onScrollStopped$performFling$1(j1 j1Var, kotlin.coroutines.d dVar) {
        super(2, dVar);
        this.f3247d = j1Var;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
        ScrollingLogic$onScrollStopped$performFling$1 scrollingLogic$onScrollStopped$performFling$1 = new ScrollingLogic$onScrollStopped$performFling$1(this.f3247d, dVar);
        scrollingLogic$onScrollStopped$performFling$1.f3246c = ((androidx.compose.ui.unit.q) obj).f8742a;
        return scrollingLogic$onScrollStopped$performFling$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        long j2 = ((androidx.compose.ui.unit.q) obj).f8742a;
        ScrollingLogic$onScrollStopped$performFling$1 scrollingLogic$onScrollStopped$performFling$1 = new ScrollingLogic$onScrollStopped$performFling$1(this.f3247d, (kotlin.coroutines.d) obj2);
        scrollingLogic$onScrollStopped$performFling$1.f3246c = j2;
        return scrollingLogic$onScrollStopped$performFling$1.invokeSuspend(Unit.f87273a);
    }

    /* JADX WARN: Code duplicated, block: B:22:0x006e  */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) throws Throwable {
        long j2;
        long j3;
        long j4;
        long j5;
        long j6;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i2 = this.b;
        j1 j1Var = this.f3247d;
        if (i2 == 0) {
            kotlin.l.b(obj);
            j2 = this.f3246c;
            androidx.compose.ui.input.nestedscroll.b bVar = j1Var.f3378f;
            this.f3246c = j2;
            this.b = 1;
            obj = bVar.b(j2, this);
            if (obj != coroutineSingletons) {
            }
            return coroutineSingletons;
        }
        if (i2 == 1) {
            j2 = this.f3246c;
            kotlin.l.b(obj);
        } else {
            if (i2 == 2) {
                j3 = this.f3245a;
                j2 = this.f3246c;
                kotlin.l.b(obj);
                j4 = ((androidx.compose.ui.unit.q) obj).f8742a;
                androidx.compose.ui.input.nestedscroll.b bVar2 = j1Var.f3378f;
                long jE = androidx.compose.ui.unit.q.e(j3, j4);
                this.f3246c = j2;
                this.f3245a = j4;
                this.b = 3;
                obj = bVar2.a(jE, j4, this);
                if (obj != coroutineSingletons) {
                    j5 = j2;
                    j6 = j4;
                }
                return coroutineSingletons;
            }
            if (i2 != 3) {
                defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            j6 = this.f3245a;
            j5 = this.f3246c;
            kotlin.l.b(obj);
        }
        return new androidx.compose.ui.unit.q(androidx.compose.ui.unit.q.e(j5, androidx.compose.ui.unit.q.e(j6, ((androidx.compose.ui.unit.q) obj).f8742a)));
        long jE2 = androidx.compose.ui.unit.q.e(j2, ((androidx.compose.ui.unit.q) obj).f8742a);
        this.f3246c = j2;
        this.f3245a = jE2;
        this.b = 2;
        obj = j1Var.a(jE2, this);
        if (obj != coroutineSingletons) {
            j3 = jE2;
            j4 = ((androidx.compose.ui.unit.q) obj).f8742a;
            androidx.compose.ui.input.nestedscroll.b bVar3 = j1Var.f3378f;
            long jE3 = androidx.compose.ui.unit.q.e(j3, j4);
            this.f3246c = j2;
            this.f3245a = j4;
            this.b = 3;
            obj = bVar3.a(jE3, j4, this);
            if (obj != coroutineSingletons) {
                j5 = j2;
                j6 = j4;
                return new androidx.compose.ui.unit.q(androidx.compose.ui.unit.q.e(j5, androidx.compose.ui.unit.q.e(j6, ((androidx.compose.ui.unit.q) obj).f8742a)));
            }
        }
        return coroutineSingletons;
    }
}
