package in.swiggy.android.widget.grid.restaurant.collection.item.compose;

import androidx.compose.runtime.h1;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.d0;

/* JADX INFO: loaded from: classes8.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.widget.grid.restaurant.collection.item.compose.GridRestaurantCollectionItemRendererKt$FavoriteIcon$2$1", f = "GridRestaurantCollectionItemRenderer.kt", l = {353}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)V"}, k = 3, mv = {2, 2, 0})
final class GridRestaurantCollectionItemRendererKt$FavoriteIcon$2$1 extends SuspendLambda implements Function2<d0, kotlin.coroutines.d<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public h1 f72841a;
    public boolean b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f72842c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ boolean f72843d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ h1 f72844e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ h1 f72845f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ com.airbnb.lottie.compose.l f72846g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ com.airbnb.lottie.compose.l f72847h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ com.airbnb.lottie.compose.f f72848i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public GridRestaurantCollectionItemRendererKt$FavoriteIcon$2$1(boolean z, h1 h1Var, h1 h1Var2, com.airbnb.lottie.compose.l lVar, com.airbnb.lottie.compose.l lVar2, com.airbnb.lottie.compose.f fVar, kotlin.coroutines.d dVar) {
        super(2, dVar);
        this.f72843d = z;
        this.f72844e = h1Var;
        this.f72845f = h1Var2;
        this.f72846g = lVar;
        this.f72847h = lVar2;
        this.f72848i = fVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
        return new GridRestaurantCollectionItemRendererKt$FavoriteIcon$2$1(this.f72843d, this.f72844e, this.f72845f, this.f72846g, this.f72847h, this.f72848i, dVar);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((GridRestaurantCollectionItemRendererKt$FavoriteIcon$2$1) create((d0) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        h1 h1Var;
        boolean z;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i2 = this.f72842c;
        if (i2 == 0) {
            kotlin.l.b(obj);
            if (!((Boolean) this.f72844e.getValue()).booleanValue()) {
                return Unit.f87273a;
            }
            h1 h1Var2 = this.f72845f;
            Boolean bool = (Boolean) h1Var2.getValue();
            boolean z2 = this.f72843d;
            if (Intrinsics.e(bool, Boolean.valueOf(z2))) {
                return Unit.f87273a;
            }
            com.airbnb.lottie.j value = z2 ? this.f72846g.getValue() : this.f72847h.getValue();
            if (value != null) {
                this.f72841a = h1Var2;
                this.b = z2;
                this.f72842c = 1;
                if (com.airbnb.lottie.compose.c.d(this.f72848i, value, 0, false, 1.5f, null, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, null, this, 2030) == coroutineSingletons) {
                    return coroutineSingletons;
                }
                h1Var = h1Var2;
                z = z2;
            }
            return Unit.f87273a;
        }
        if (i2 != 1) {
            defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        z = this.b;
        h1Var = this.f72841a;
        kotlin.l.b(obj);
        h1Var.setValue(Boolean.valueOf(z));
        return Unit.f87273a;
    }
}
