package in.swiggy.android.widget.grid.dinersone.restaurant.compose;

import androidx.compose.runtime.h1;
import com.airbnb.lottie.compose.f;
import com.airbnb.lottie.j;
import defpackage.e;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.d;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.coroutines.jvm.internal.c;
import kotlin.jvm.functions.Function2;
import kotlin.l;
import kotlinx.coroutines.d0;

/* JADX INFO: loaded from: classes8.dex */
@c(c = "in.swiggy.android.widget.grid.dinersone.restaurant.compose.DinersoneRestaurantFavoriteIconKt$DinersoneRestaurantFavoriteIcon$1$1", f = "DinersoneRestaurantFavoriteIcon.kt", l = {36}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)V"}, k = 3, mv = {2, 2, 0})
final class DinersoneRestaurantFavoriteIconKt$DinersoneRestaurantFavoriteIcon$1$1 extends SuspendLambda implements Function2<d0, d<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f71798a;
    public final /* synthetic */ j b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ f f71799c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ boolean f71800d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ h1 f71801e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ h1 f71802f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DinersoneRestaurantFavoriteIconKt$DinersoneRestaurantFavoriteIcon$1$1(j jVar, f fVar, boolean z, h1 h1Var, h1 h1Var2, d dVar) {
        super(2, dVar);
        this.b = jVar;
        this.f71799c = fVar;
        this.f71800d = z;
        this.f71801e = h1Var;
        this.f71802f = h1Var2;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final d create(Object obj, d dVar) {
        return new DinersoneRestaurantFavoriteIconKt$DinersoneRestaurantFavoriteIcon$1$1(this.b, this.f71799c, this.f71800d, this.f71801e, this.f71802f, dVar);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((DinersoneRestaurantFavoriteIconKt$DinersoneRestaurantFavoriteIcon$1$1) create((d0) obj, (d) obj2)).invokeSuspend(Unit.f87273a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i2 = this.f71798a;
        h1 h1Var = this.f71801e;
        if (i2 == 0) {
            l.b(obj);
            j jVar = this.b;
            if (jVar == null || ((Boolean) h1Var.getValue()).booleanValue()) {
                return Unit.f87273a;
            }
            this.f71798a = 1;
            if (com.airbnb.lottie.compose.c.h(this.f71799c, jVar, 1.0f, this, 12) == coroutineSingletons) {
                return coroutineSingletons;
            }
        } else {
            if (i2 != 1) {
                e.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            l.b(obj);
        }
        h1Var.setValue(Boolean.TRUE);
        this.f71802f.setValue(Boolean.valueOf(this.f71800d));
        return Unit.f87273a;
    }
}
