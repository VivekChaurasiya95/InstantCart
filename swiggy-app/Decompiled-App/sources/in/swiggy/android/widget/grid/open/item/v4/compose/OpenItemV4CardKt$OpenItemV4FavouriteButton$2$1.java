package in.swiggy.android.widget.grid.open.item.v4.compose;

import androidx.compose.runtime.h1;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;

/* JADX INFO: loaded from: classes8.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.widget.grid.open.item.v4.compose.OpenItemV4CardKt$OpenItemV4FavouriteButton$2$1", f = "OpenItemV4Card.kt", l = {855}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)V"}, k = 3, mv = {2, 2, 0})
final class OpenItemV4CardKt$OpenItemV4FavouriteButton$2$1 extends SuspendLambda implements Function2<kotlinx.coroutines.d0, kotlin.coroutines.d<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f72401a;
    public final /* synthetic */ com.airbnb.lottie.j b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ com.airbnb.lottie.compose.f f72402c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ h1 f72403d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ h1 f72404e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public OpenItemV4CardKt$OpenItemV4FavouriteButton$2$1(com.airbnb.lottie.j jVar, com.airbnb.lottie.compose.f fVar, h1 h1Var, h1 h1Var2, kotlin.coroutines.d dVar) {
        super(2, dVar);
        this.b = jVar;
        this.f72402c = fVar;
        this.f72403d = h1Var;
        this.f72404e = h1Var2;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
        return new OpenItemV4CardKt$OpenItemV4FavouriteButton$2$1(this.b, this.f72402c, this.f72403d, this.f72404e, dVar);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((OpenItemV4CardKt$OpenItemV4FavouriteButton$2$1) create((kotlinx.coroutines.d0) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i2 = this.f72401a;
        if (i2 == 0) {
            kotlin.l.b(obj);
            com.airbnb.lottie.j jVar = this.b;
            if (jVar != null) {
                float f2 = y.f72822c;
                if (((Boolean) this.f72403d.getValue()) == null && !((Boolean) this.f72404e.getValue()).booleanValue()) {
                    this.f72401a = 1;
                    if (com.airbnb.lottie.compose.c.h(this.f72402c, jVar, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, this, 12) == coroutineSingletons) {
                        return coroutineSingletons;
                    }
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
