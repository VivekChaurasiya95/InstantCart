package in.swiggy.android.compose.screen.host;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;

/* JADX INFO: loaded from: classes5.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.compose.screen.host.MenuFloatingCategoryFabKt$MenuFabCollapsedIcon$1$1", f = "MenuFloatingCategoryFab.kt", l = {269, 273}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)V"}, k = 3, mv = {2, 2, 0})
final class MenuFloatingCategoryFabKt$MenuFabCollapsedIcon$1$1 extends SuspendLambda implements Function2<kotlinx.coroutines.d0, kotlin.coroutines.d<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f34428a;
    public final /* synthetic */ int b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ com.airbnb.lottie.compose.f f34429c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ com.airbnb.lottie.j f34430d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ androidx.compose.runtime.h1 f34431e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MenuFloatingCategoryFabKt$MenuFabCollapsedIcon$1$1(int i2, com.airbnb.lottie.compose.f fVar, com.airbnb.lottie.j jVar, androidx.compose.runtime.h1 h1Var, kotlin.coroutines.d dVar) {
        super(2, dVar);
        this.b = i2;
        this.f34429c = fVar;
        this.f34430d = jVar;
        this.f34431e = h1Var;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
        return new MenuFloatingCategoryFabKt$MenuFabCollapsedIcon$1$1(this.b, this.f34429c, this.f34430d, this.f34431e, dVar);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((MenuFloatingCategoryFabKt$MenuFabCollapsedIcon$1$1) create((kotlinx.coroutines.d0) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
    }

    /* JADX WARN: Code restructure failed: missing block: B:21:0x0065, code lost:
    
        if (com.airbnb.lottie.compose.c.d(r12.f34429c, r3, 1, false, r6, null, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, null, r12, 2026) == r0) goto L22;
     */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i2 = this.f34428a;
        com.airbnb.lottie.j jVar = this.f34430d;
        androidx.compose.runtime.h1 h1Var = this.f34431e;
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
            return Unit.f87273a;
        }
        kotlin.l.b(obj);
        if (this.b <= 0) {
            return Unit.f87273a;
        }
        int i3 = hc.b;
        float fFloatValue = ((Number) h1Var.getValue()).floatValue();
        float f2 = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
        if (fFloatValue < in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO) {
            f2 = 1.0f;
        }
        this.f34428a = 1;
        if (com.airbnb.lottie.compose.c.h(this.f34429c, jVar, f2, this, 12) != coroutineSingletons) {
        }
        return coroutineSingletons;
        int i4 = hc.b;
        float fFloatValue2 = ((Number) h1Var.getValue()).floatValue();
        this.f34428a = 2;
    }
}
