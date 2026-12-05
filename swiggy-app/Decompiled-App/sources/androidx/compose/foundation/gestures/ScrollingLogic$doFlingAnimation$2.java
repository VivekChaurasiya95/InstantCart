package androidx.compose.foundation.gestures;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Ref$LongRef;

/* JADX INFO: loaded from: classes3.dex */
@kotlin.coroutines.jvm.internal.c(c = "androidx.compose.foundation.gestures.ScrollingLogic$doFlingAnimation$2", f = "Scrollable.kt", l = {921}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Landroidx/compose/foundation/gestures/i1;", "", "<anonymous>", "(Landroidx/compose/foundation/gestures/i1;)V"}, k = 3, mv = {2, 1, 0})
final class ScrollingLogic$doFlingAnimation$2 extends SuspendLambda implements Function2<i1, kotlin.coroutines.d<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public j1 f3238a;
    public Ref$LongRef b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public long f3239c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f3240d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public /* synthetic */ Object f3241e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ j1 f3242f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ Ref$LongRef f3243g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ long f3244h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ScrollingLogic$doFlingAnimation$2(j1 j1Var, Ref$LongRef ref$LongRef, long j2, kotlin.coroutines.d dVar) {
        super(2, dVar);
        this.f3242f = j1Var;
        this.f3243g = ref$LongRef;
        this.f3244h = j2;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
        ScrollingLogic$doFlingAnimation$2 scrollingLogic$doFlingAnimation$2 = new ScrollingLogic$doFlingAnimation$2(this.f3242f, this.f3243g, this.f3244h, dVar);
        scrollingLogic$doFlingAnimation$2.f3241e = obj;
        return scrollingLogic$doFlingAnimation$2;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((ScrollingLogic$doFlingAnimation$2) create((i1) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        j1 j1Var;
        Ref$LongRef ref$LongRef;
        j1 j1Var2;
        long j2;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i2 = this.f3240d;
        if (i2 == 0) {
            kotlin.l.b(obj);
            i1 i1Var = (i1) this.f3241e;
            j1Var = this.f3242f;
            h1 h1Var = new h1(j1Var, i1Var);
            c0 c0Var = j1Var.f3375c;
            ref$LongRef = this.f3243g;
            long j3 = ref$LongRef.f87428a;
            Orientation orientation = j1Var.f3376d;
            Orientation orientation2 = Orientation.Horizontal;
            long j4 = this.f3244h;
            float fD = j1Var.d(orientation == orientation2 ? androidx.compose.ui.unit.q.c(j4) : androidx.compose.ui.unit.q.d(j4));
            this.f3241e = j1Var;
            this.f3238a = j1Var;
            this.b = ref$LongRef;
            this.f3239c = j3;
            this.f3240d = 1;
            obj = c0Var.a(h1Var, fD, this);
            if (obj == coroutineSingletons) {
                return coroutineSingletons;
            }
            j1Var2 = j1Var;
            j2 = j3;
        } else {
            if (i2 != 1) {
                defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            j2 = this.f3239c;
            ref$LongRef = this.b;
            j1Var = this.f3238a;
            j1Var2 = (j1) this.f3241e;
            kotlin.l.b(obj);
        }
        float fD2 = j1Var2.d(((Number) obj).floatValue());
        ref$LongRef.f87428a = j1Var.f3376d == Orientation.Horizontal ? androidx.compose.ui.unit.q.b(2, fD2, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, j2) : androidx.compose.ui.unit.q.b(1, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, fD2, j2);
        return Unit.f87273a;
    }
}
