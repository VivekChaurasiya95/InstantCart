package in.swiggy.android.widget.animated.carousel.compose;

import android.view.View;
import androidx.compose.runtime.h1;
import androidx.compose.runtime.t;
import androidx.compose.runtime.y2;
import java.util.HashMap;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.d0;

/* JADX INFO: loaded from: classes8.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.widget.animated.carousel.compose.AnimatedCarouselRendererKt$AnimatedCarouselPager$1$1", f = "AnimatedCarouselRenderer.kt", l = {434}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)V"}, k = 3, mv = {2, 2, 0})
final class AnimatedCarouselRendererKt$AnimatedCarouselPager$1$1 extends SuspendLambda implements Function2<d0, kotlin.coroutines.d<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f68770a;
    public final /* synthetic */ androidx.compose.foundation.pager.c b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ boolean f68771c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ y2 f68772d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f68773e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ Function1 f68774f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ View f68775g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ Function1 f68776h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ HashMap f68777i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ HashMap f68778j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final /* synthetic */ h1 f68779k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final /* synthetic */ h1 f68780l;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AnimatedCarouselRendererKt$AnimatedCarouselPager$1$1(androidx.compose.foundation.pager.c cVar, boolean z, y2 y2Var, int i2, Function1 function1, View view, Function1 function2, HashMap map, HashMap map2, h1 h1Var, h1 h1Var2, kotlin.coroutines.d dVar) {
        super(2, dVar);
        this.b = cVar;
        this.f68771c = z;
        this.f68772d = y2Var;
        this.f68773e = i2;
        this.f68774f = function1;
        this.f68775g = view;
        this.f68776h = function2;
        this.f68777i = map;
        this.f68778j = map2;
        this.f68779k = h1Var;
        this.f68780l = h1Var2;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
        return new AnimatedCarouselRendererKt$AnimatedCarouselPager$1$1(this.b, this.f68771c, this.f68772d, this.f68773e, this.f68774f, this.f68775g, this.f68776h, this.f68777i, this.f68778j, this.f68779k, this.f68780l, dVar);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((AnimatedCarouselRendererKt$AnimatedCarouselPager$1$1) create((d0) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i2 = this.f68770a;
        if (i2 == 0) {
            kotlin.l.b(obj);
            kotlinx.coroutines.flow.g gVarI = kotlinx.coroutines.flow.i.i(t.y(new in.swiggy.address.v5.ui.map.j(this.b, this.f68771c, this.f68772d, 10)));
            o oVar = new o(this.f68773e, this.f68774f, this.f68772d, this.f68775g, this.f68776h, this.f68777i, this.f68778j, this.f68779k, this.f68780l);
            this.f68770a = 1;
            if (gVarI.collect(oVar, this) == coroutineSingletons) {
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
