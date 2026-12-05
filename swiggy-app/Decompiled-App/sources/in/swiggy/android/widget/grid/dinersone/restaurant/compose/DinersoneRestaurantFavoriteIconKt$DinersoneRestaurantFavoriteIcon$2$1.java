package in.swiggy.android.widget.grid.dinersone.restaurant.compose;

import androidx.compose.runtime.h1;
import com.airbnb.lottie.compose.f;
import com.airbnb.lottie.compose.l;
import com.airbnb.lottie.j;
import defpackage.e;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.d;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.coroutines.jvm.internal.c;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.d0;

/* JADX INFO: loaded from: classes8.dex */
@c(c = "in.swiggy.android.widget.grid.dinersone.restaurant.compose.DinersoneRestaurantFavoriteIconKt$DinersoneRestaurantFavoriteIcon$2$1", f = "DinersoneRestaurantFavoriteIcon.kt", l = {46}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)V"}, k = 3, mv = {2, 2, 0})
final class DinersoneRestaurantFavoriteIconKt$DinersoneRestaurantFavoriteIcon$2$1 extends SuspendLambda implements Function2<d0, d<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public h1 f71803a;
    public boolean b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f71804c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ boolean f71805d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ h1 f71806e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ h1 f71807f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ l f71808g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ l f71809h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ f f71810i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DinersoneRestaurantFavoriteIconKt$DinersoneRestaurantFavoriteIcon$2$1(boolean z, h1 h1Var, h1 h1Var2, l lVar, l lVar2, f fVar, d dVar) {
        super(2, dVar);
        this.f71805d = z;
        this.f71806e = h1Var;
        this.f71807f = h1Var2;
        this.f71808g = lVar;
        this.f71809h = lVar2;
        this.f71810i = fVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final d create(Object obj, d dVar) {
        return new DinersoneRestaurantFavoriteIconKt$DinersoneRestaurantFavoriteIcon$2$1(this.f71805d, this.f71806e, this.f71807f, this.f71808g, this.f71809h, this.f71810i, dVar);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((DinersoneRestaurantFavoriteIconKt$DinersoneRestaurantFavoriteIcon$2$1) create((d0) obj, (d) obj2)).invokeSuspend(Unit.f87273a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        h1 h1Var;
        boolean z;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i2 = this.f71804c;
        if (i2 == 0) {
            kotlin.l.b(obj);
            if (!((Boolean) this.f71806e.getValue()).booleanValue()) {
                return Unit.f87273a;
            }
            h1 h1Var2 = this.f71807f;
            Boolean bool = (Boolean) h1Var2.getValue();
            boolean z2 = this.f71805d;
            if (Intrinsics.e(bool, Boolean.valueOf(z2))) {
                return Unit.f87273a;
            }
            j value = z2 ? this.f71808g.getValue() : this.f71809h.getValue();
            if (value != null) {
                this.f71803a = h1Var2;
                this.b = z2;
                this.f71804c = 1;
                if (com.airbnb.lottie.compose.c.d(this.f71810i, value, 0, false, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, null, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, null, this, 2046) == coroutineSingletons) {
                    return coroutineSingletons;
                }
                h1Var = h1Var2;
                z = z2;
            }
            return Unit.f87273a;
        }
        if (i2 != 1) {
            e.f("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        z = this.b;
        h1Var = this.f71803a;
        kotlin.l.b(obj);
        h1Var.setValue(Boolean.valueOf(z));
        return Unit.f87273a;
    }
}
