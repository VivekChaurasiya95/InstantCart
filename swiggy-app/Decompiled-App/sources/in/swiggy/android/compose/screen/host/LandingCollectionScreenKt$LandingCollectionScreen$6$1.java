package in.swiggy.android.compose.screen.host;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;

/* JADX INFO: loaded from: classes5.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.compose.screen.host.LandingCollectionScreenKt$LandingCollectionScreen$6$1", f = "LandingCollectionScreen.kt", l = {157}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)V"}, k = 3, mv = {2, 2, 0})
final class LandingCollectionScreenKt$LandingCollectionScreen$6$1 extends SuspendLambda implements Function2<kotlinx.coroutines.d0, kotlin.coroutines.d<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f34067a;
    public final /* synthetic */ j1 b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ androidx.compose.foundation.lazy.grid.y f34068c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ androidx.compose.runtime.h1 f34069d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ androidx.compose.runtime.y2 f34070e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LandingCollectionScreenKt$LandingCollectionScreen$6$1(j1 j1Var, androidx.compose.foundation.lazy.grid.y yVar, androidx.compose.runtime.h1 h1Var, androidx.compose.runtime.y2 y2Var, kotlin.coroutines.d dVar) {
        super(2, dVar);
        this.b = j1Var;
        this.f34068c = yVar;
        this.f34069d = h1Var;
        this.f34070e = y2Var;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
        return new LandingCollectionScreenKt$LandingCollectionScreen$6$1(this.b, this.f34068c, this.f34069d, this.f34070e, dVar);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((LandingCollectionScreenKt$LandingCollectionScreen$6$1) create((kotlinx.coroutines.d0) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i2 = this.f34067a;
        if (i2 == 0) {
            kotlin.l.b(obj);
            androidx.compose.runtime.h1 h1Var = this.f34069d;
            boolean zBooleanValue = ((Boolean) h1Var.getValue()).booleanValue();
            androidx.compose.runtime.y2 y2Var = this.f34070e;
            if (zBooleanValue == ((Boolean) y2Var.getValue()).booleanValue()) {
                return Unit.f87273a;
            }
            Boolean bool = (Boolean) y2Var.getValue();
            bool.booleanValue();
            h1Var.setValue(bool);
            if (this.b.W3()) {
                this.f34067a = 1;
                androidx.work.impl.model.e eVar = androidx.compose.foundation.lazy.grid.y.w;
                if (this.f34068c.j(0, 0, this) == coroutineSingletons) {
                    return coroutineSingletons;
                }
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
