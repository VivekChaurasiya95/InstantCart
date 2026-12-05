package in.swiggy.android.dodigitalmenu.ui.compose;

import androidx.compose.animation.core.r;
import androidx.compose.animation.core.w1;
import androidx.compose.runtime.q2;
import com.google.mlkit.common.MlKitException;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.d0;

/* JADX INFO: loaded from: classes6.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.dodigitalmenu.ui.compose.DMBottomBarWithFabComposable$FabSection$1$1$1", f = "DMBottomBarWithFabComposable.kt", l = {MlKitException.LOW_LIGHT_AUTO_EXPOSURE_COMPUTATION_FAILURE}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)V"}, k = 3, mv = {2, 2, 0})
final class DMBottomBarWithFabComposable$FabSection$1$1$1 extends SuspendLambda implements Function2<d0, kotlin.coroutines.d<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f46129a;
    public final /* synthetic */ in.swiggy.android.dodigitalmenu.model.l b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ float f46130c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ q2 f46131d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DMBottomBarWithFabComposable$FabSection$1$1$1(in.swiggy.android.dodigitalmenu.model.l lVar, float f2, q2 q2Var, kotlin.coroutines.d dVar) {
        super(2, dVar);
        this.b = lVar;
        this.f46130c = f2;
        this.f46131d = q2Var;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
        return new DMBottomBarWithFabComposable$FabSection$1$1$1(this.b, this.f46130c, this.f46131d, dVar);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((DMBottomBarWithFabComposable$FabSection$1$1$1) create((d0) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        boolean z;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i2 = this.f46129a;
        if (i2 == 0) {
            kotlin.l.b(obj);
            in.swiggy.android.dodigitalmenu.model.l lVar = this.b;
            boolean z2 = lVar instanceof in.swiggy.android.dodigitalmenu.model.k;
            q2 q2Var = this.f46131d;
            if (z2 || ((z = lVar instanceof in.swiggy.android.dodigitalmenu.model.j))) {
                g gVar = g.f46166a;
                q2Var.j(1.0f);
            } else if (this.f46130c >= 1.0f && (lVar instanceof in.swiggy.android.dodigitalmenu.model.i)) {
                g gVar2 = g.f46166a;
                q2Var.j(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
                w1 w1VarI = androidx.compose.animation.core.c.i(800, 0, null, 6);
                in.swiggy.android.composer.feature.shoppingList.ui.i iVar = new in.swiggy.android.composer.feature.shoppingList.ui.i(q2Var, 1);
                this.f46129a = 1;
                if (r.d(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 1.0f, w1VarI, iVar, this, 4) == coroutineSingletons) {
                    return coroutineSingletons;
                }
            } else if (!(lVar instanceof in.swiggy.android.dodigitalmenu.model.i) && !z2 && !z) {
                g gVar3 = g.f46166a;
                q2Var.j(1.0f);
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
