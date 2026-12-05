package in.swiggy.android.widget.primary.filters.compose;

import androidx.compose.animation.core.a0;
import androidx.compose.animation.core.w1;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.d0;
import kotlinx.coroutines.n;

/* JADX INFO: loaded from: classes8.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.widget.primary.filters.compose.PrimaryFiltersRendererKt$SquarePrimaryFilterFacet$1$1$animatePair$2", f = "PrimaryFiltersRenderer.kt", l = {702}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"Lkotlinx/coroutines/d0;", "Landroidx/compose/animation/core/g;", "", "Landroidx/compose/animation/core/k;", "<anonymous>", "(Lkotlinx/coroutines/d0;)Landroidx/compose/animation/core/g;"}, k = 3, mv = {2, 2, 0})
final class PrimaryFiltersRendererKt$SquarePrimaryFilterFacet$1$1$animatePair$2 extends SuspendLambda implements Function2<d0, kotlin.coroutines.d<? super androidx.compose.animation.core.g>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f76259a;
    public /* synthetic */ Object b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ androidx.compose.animation.core.b f76260c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ float f76261d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f76262e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ androidx.compose.animation.core.b f76263f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ float f76264g;

    /* JADX INFO: renamed from: in.swiggy.android.widget.primary.filters.compose.PrimaryFiltersRendererKt$SquarePrimaryFilterFacet$1$1$animatePair$2$1, reason: invalid class name */
    @kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.widget.primary.filters.compose.PrimaryFiltersRendererKt$SquarePrimaryFilterFacet$1$1$animatePair$2$1", f = "PrimaryFiltersRenderer.kt", l = {700}, m = "invokeSuspend", v = 1)
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)V"}, k = 3, mv = {2, 2, 0})
    final class AnonymousClass1 extends SuspendLambda implements Function2<d0, kotlin.coroutines.d<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f76265a;
        public final /* synthetic */ androidx.compose.animation.core.b b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ float f76266c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final /* synthetic */ int f76267d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(androidx.compose.animation.core.b bVar, float f2, int i2, kotlin.coroutines.d dVar) {
            super(2, dVar);
            this.b = bVar;
            this.f76266c = f2;
            this.f76267d = i2;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
            return new AnonymousClass1(this.b, this.f76266c, this.f76267d, dVar);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((AnonymousClass1) create((d0) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            int i2 = this.f76265a;
            if (i2 == 0) {
                kotlin.l.b(obj);
                Float f2 = new Float(this.f76266c);
                w1 w1VarI = androidx.compose.animation.core.c.i(this.f76267d, 0, a0.f2462a, 2);
                this.f76265a = 1;
                if (androidx.compose.animation.core.b.c(this.b, f2, w1VarI, null, null, this, 12) == coroutineSingletons) {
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

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PrimaryFiltersRendererKt$SquarePrimaryFilterFacet$1$1$animatePair$2(float f2, float f3, int i2, androidx.compose.animation.core.b bVar, androidx.compose.animation.core.b bVar2, kotlin.coroutines.d dVar) {
        super(2, dVar);
        this.f76260c = bVar;
        this.f76261d = f2;
        this.f76262e = i2;
        this.f76263f = bVar2;
        this.f76264g = f3;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
        androidx.compose.animation.core.b bVar = this.f76263f;
        PrimaryFiltersRendererKt$SquarePrimaryFilterFacet$1$1$animatePair$2 primaryFiltersRendererKt$SquarePrimaryFilterFacet$1$1$animatePair$2 = new PrimaryFiltersRendererKt$SquarePrimaryFilterFacet$1$1$animatePair$2(this.f76261d, this.f76264g, this.f76262e, this.f76260c, bVar, dVar);
        primaryFiltersRendererKt$SquarePrimaryFilterFacet$1$1$animatePair$2.b = obj;
        return primaryFiltersRendererKt$SquarePrimaryFilterFacet$1$1$animatePair$2;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((PrimaryFiltersRendererKt$SquarePrimaryFilterFacet$1$1$animatePair$2) create((d0) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        d0 d0Var = (d0) this.b;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i2 = this.f76259a;
        if (i2 != 0) {
            if (i2 == 1) {
                kotlin.l.b(obj);
                return obj;
            }
            defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        kotlin.l.b(obj);
        androidx.compose.animation.core.b bVar = this.f76263f;
        float f2 = this.f76264g;
        int i3 = this.f76262e;
        n.w(d0Var, null, null, new AnonymousClass1(bVar, f2, i3, null), 3);
        Float f3 = new Float(this.f76261d);
        w1 w1VarI = androidx.compose.animation.core.c.i(i3, 0, a0.f2462a, 2);
        this.b = null;
        this.f76259a = 1;
        Object objC = androidx.compose.animation.core.b.c(this.f76260c, f3, w1VarI, null, null, this, 12);
        return objC == coroutineSingletons ? coroutineSingletons : objC;
    }
}
