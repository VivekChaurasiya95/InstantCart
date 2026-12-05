package in.swiggy.android.widget.primary.filters.compose;

import androidx.compose.animation.n;
import androidx.compose.runtime.h1;
import androidx.compose.runtime.t;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.d0;

/* JADX INFO: loaded from: classes8.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.widget.primary.filters.compose.PrimaryFiltersRendererKt$SyncHorizontalScrollState$4$1", f = "PrimaryFiltersRenderer.kt", l = {421}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)V"}, k = 3, mv = {2, 2, 0})
final class PrimaryFiltersRendererKt$SyncHorizontalScrollState$4$1 extends SuspendLambda implements Function2<d0, kotlin.coroutines.d<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f76276a;
    public final /* synthetic */ int b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ androidx.compose.foundation.lazy.d0 f76277c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ h1 f76278d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ b f76279e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ h1 f76280f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ h1 f76281g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PrimaryFiltersRendererKt$SyncHorizontalScrollState$4$1(int i2, androidx.compose.foundation.lazy.d0 d0Var, h1 h1Var, b bVar, h1 h1Var2, h1 h1Var3, kotlin.coroutines.d dVar) {
        super(2, dVar);
        this.b = i2;
        this.f76277c = d0Var;
        this.f76278d = h1Var;
        this.f76279e = bVar;
        this.f76280f = h1Var2;
        this.f76281g = h1Var3;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
        return new PrimaryFiltersRendererKt$SyncHorizontalScrollState$4$1(this.b, this.f76277c, this.f76278d, this.f76279e, this.f76280f, this.f76281g, dVar);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((PrimaryFiltersRendererKt$SyncHorizontalScrollState$4$1) create((d0) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i2 = this.f76276a;
        if (i2 == 0) {
            kotlin.l.b(obj);
            if (this.b <= 0) {
                return Unit.f87273a;
            }
            kotlinx.coroutines.flow.g gVarI = kotlinx.coroutines.flow.i.i(t.y(new in.swiggy.address.v5.ui.map.h(this.f76277c, this.f76278d, 3)));
            n nVar = new n(this.f76279e, this.f76280f, this.f76281g, 7);
            this.f76276a = 1;
            if (gVarI.collect(nVar, this) == coroutineSingletons) {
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
