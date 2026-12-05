package in.swiggy.android.fragments.quickoverlay;

import androidx.databinding.ObservableArrayList;
import in.swiggy.android.instamart_base.product.Price;
import in.swiggy.android.instamart_base.product.Variation;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.AdaptedFunctionReference;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.d0;
import kotlinx.coroutines.flow.q0;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes6.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.fragments.quickoverlay.QuickOverlayViewModel$listenForMaxSaverUnlockUpdate$1", f = "QuickOverlayViewModel.kt", l = {3629}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)V"}, k = 3, mv = {2, 2, 0})
final class QuickOverlayViewModel$listenForMaxSaverUnlockUpdate$1 extends SuspendLambda implements Function2<d0, kotlin.coroutines.d<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f51459a;
    public final /* synthetic */ v b;

    /* JADX INFO: renamed from: in.swiggy.android.fragments.quickoverlay.QuickOverlayViewModel$listenForMaxSaverUnlockUpdate$1$1, reason: invalid class name */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    final /* synthetic */ class AnonymousClass1 extends AdaptedFunctionReference implements Function2<Boolean, kotlin.coroutines.d<? super Unit>, Object> {
        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            Price price;
            boolean zBooleanValue = ((Boolean) obj).booleanValue();
            v vVar = (v) this.f87417a;
            Variation variationM5 = vVar.m5();
            if (((variationM5 == null || (price = variationM5.getPrice()) == null) ? null : price.getFlashSalePrice()) == null) {
                vVar.a3.f(zBooleanValue);
            }
            vVar.U5();
            Variation variation = vVar.V1;
            if (variation != null) {
                vVar.T5(variation);
                vVar.V5(variation);
            }
            dagger.a aVar = vVar.E;
            if (aVar == null) {
                Intrinsics.l("maxSaverStateUpdateHandler");
                throw null;
            }
            in.swiggy.android.imCart.listeners.l lVar = (in.swiggy.android.imCart.listeners.l) aVar.get();
            ObservableArrayList observableArrayList = vVar.R2;
            lVar.getClass();
            in.swiggy.android.imCart.listeners.l.a(observableArrayList, zBooleanValue);
            dagger.a aVar2 = vVar.E;
            if (aVar2 == null) {
                Intrinsics.l("maxSaverStateUpdateHandler");
                throw null;
            }
            in.swiggy.android.imCart.listeners.l lVar2 = (in.swiggy.android.imCart.listeners.l) aVar2.get();
            ObservableArrayList observableArrayList2 = vVar.V2;
            lVar2.getClass();
            in.swiggy.android.imCart.listeners.l.a(observableArrayList2, zBooleanValue);
            vVar.W5();
            return Unit.f87273a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public QuickOverlayViewModel$listenForMaxSaverUnlockUpdate$1(v vVar, kotlin.coroutines.d dVar) {
        super(2, dVar);
        this.b = vVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
        return new QuickOverlayViewModel$listenForMaxSaverUnlockUpdate$1(this.b, dVar);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((QuickOverlayViewModel$listenForMaxSaverUnlockUpdate$1) create((d0) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i2 = this.f51459a;
        if (i2 == 0) {
            kotlin.l.b(obj);
            q0 q0VarH = this.b.F4().h();
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(2, this.b, v.class, "onMaxSaverStateUpdate", "onMaxSaverStateUpdate(Z)V", 4);
            q0VarH.getClass();
            this.f51459a = 1;
            if (kotlinx.coroutines.flow.i.h(q0VarH, anonymousClass1, this) == coroutineSingletons) {
                return coroutineSingletons;
            }
        } else {
            if (i2 != 1) {
                defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            kotlin.l.b(obj);
        }
        defpackage.e.f("SharedFlow never completes, this call should never return.");
        return null;
    }
}
