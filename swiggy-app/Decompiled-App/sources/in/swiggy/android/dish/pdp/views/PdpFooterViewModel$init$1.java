package in.swiggy.android.dish.pdp.views;

import androidx.databinding.ObservableInt;
import in.swiggy.android.tejas.commons.feature.menu.virtualcombos.model.MenuComboItem;
import in.swiggy.android.tejas.commons.oldapi.models.menu.ComboItemInCart;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.d;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.coroutines.jvm.internal.c;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.l;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes6.dex */
@c(c = "in.swiggy.android.dish.pdp.views.PdpFooterViewModel$init$1", f = "PdpFooterViewModel.kt", l = {}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n"}, d2 = {"<anonymous>", "", "it", "Lin/swiggy/android/tejas/commons/oldapi/models/menu/ComboItemInCart;", "kotlin.jvm.PlatformType"}, k = 3, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
final class PdpFooterViewModel$init$1 extends SuspendLambda implements Function2<ComboItemInCart, d<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ b f43778a;
    public final /* synthetic */ MenuComboItem b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PdpFooterViewModel$init$1(b bVar, MenuComboItem menuComboItem, d dVar) {
        super(2, dVar);
        this.f43778a = bVar;
        this.b = menuComboItem;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final d create(Object obj, d dVar) {
        return new PdpFooterViewModel$init$1(this.f43778a, this.b, dVar);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((PdpFooterViewModel$init$1) create((ComboItemInCart) obj, (d) obj2)).invokeSuspend(Unit.f87273a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        l.b(obj);
        b bVar = this.f43778a;
        ObservableInt observableInt = bVar.f43790j;
        int i2 = observableInt.b;
        in.swiggy.android.repositories.cart.interfaces.cart.a cart = bVar.V3().getCart();
        int iK = cart != null ? cart.k(this.b) : 0;
        if (iK == 1 && i2 == 0) {
            Function0 function0 = bVar.p;
            if (function0 != null) {
                function0.invoke();
            }
        } else {
            observableInt.f(iK);
        }
        return Unit.f87273a;
    }
}
