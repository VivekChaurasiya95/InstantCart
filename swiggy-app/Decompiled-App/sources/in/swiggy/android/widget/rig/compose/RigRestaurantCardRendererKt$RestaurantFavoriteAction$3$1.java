package in.swiggy.android.widget.rig.compose;

import android.view.View;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes8.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.widget.rig.compose.RigRestaurantCardRendererKt$RestaurantFavoriteAction$3$1", f = "RigRestaurantCardRenderer.kt", l = {759}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)V"}, k = 3, mv = {2, 2, 0})
final class RigRestaurantCardRendererKt$RestaurantFavoriteAction$3$1 extends SuspendLambda implements Function2<kotlinx.coroutines.d0, kotlin.coroutines.d<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public in.swiggy.android.widget.rig.compose.kit.m0 f77386a;
    public androidx.compose.runtime.h1 b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f77387c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ in.swiggy.android.widget.rig.compose.kit.m0 f77388d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ View f77389e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ androidx.compose.runtime.h1 f77390f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ androidx.compose.runtime.h1 f77391g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ com.airbnb.lottie.compose.l f77392h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ com.airbnb.lottie.compose.l f77393i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ com.airbnb.lottie.compose.f f77394j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RigRestaurantCardRendererKt$RestaurantFavoriteAction$3$1(in.swiggy.android.widget.rig.compose.kit.m0 m0Var, View view, androidx.compose.runtime.h1 h1Var, androidx.compose.runtime.h1 h1Var2, com.airbnb.lottie.compose.l lVar, com.airbnb.lottie.compose.l lVar2, com.airbnb.lottie.compose.f fVar, kotlin.coroutines.d dVar) {
        super(2, dVar);
        this.f77388d = m0Var;
        this.f77389e = view;
        this.f77390f = h1Var;
        this.f77391g = h1Var2;
        this.f77392h = lVar;
        this.f77393i = lVar2;
        this.f77394j = fVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
        return new RigRestaurantCardRendererKt$RestaurantFavoriteAction$3$1(this.f77388d, this.f77389e, this.f77390f, this.f77391g, this.f77392h, this.f77393i, this.f77394j, dVar);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((RigRestaurantCardRendererKt$RestaurantFavoriteAction$3$1) create((kotlinx.coroutines.d0) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        androidx.compose.runtime.h1 h1Var;
        in.swiggy.android.widget.rig.compose.kit.m0 m0Var = this.f77388d;
        boolean z = m0Var.b;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i2 = this.f77387c;
        if (i2 == 0) {
            kotlin.l.b(obj);
            if (((Boolean) this.f77390f.getValue()).booleanValue()) {
                androidx.compose.runtime.h1 h1Var2 = this.f77391g;
                if (!Intrinsics.e((Boolean) h1Var2.getValue(), Boolean.valueOf(z))) {
                    this.f77389e.announceForAccessibility(m0Var.f77761d);
                    com.airbnb.lottie.j value = z ? this.f77392h.getValue() : this.f77393i.getValue();
                    if (value != null) {
                        this.f77386a = m0Var;
                        this.b = h1Var2;
                        this.f77387c = 1;
                        if (com.airbnb.lottie.compose.c.d(this.f77394j, value, 0, false, 1.5f, null, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, null, this, 2030) == coroutineSingletons) {
                            return coroutineSingletons;
                        }
                        h1Var = h1Var2;
                    }
                    return Unit.f87273a;
                }
            }
            return Unit.f87273a;
        }
        if (i2 != 1) {
            defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        h1Var = this.b;
        m0Var = this.f77386a;
        kotlin.l.b(obj);
        h1Var.setValue(Boolean.valueOf(m0Var.b));
        return Unit.f87273a;
    }
}
