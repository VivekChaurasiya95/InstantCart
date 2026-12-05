package in.swiggy.android.dish.pdp.views;

import androidx.databinding.ObservableInt;
import in.swiggy.android.dls.addbutton.g;
import in.swiggy.android.dls.addbutton.q;
import in.swiggy.android.dls.theme.ThemeType;
import in.swiggy.android.repositories.cart.services.CartServiceProviderContext;
import in.swiggy.android.repositories.cart.services.ICartService;
import in.swiggy.android.repositories.cart.services.ICartServiceProvider;
import in.swiggy.android.tejas.commons.feature.menu.virtualcombos.model.MenuComboItem;
import in.swiggy.android.tejas.commons.oldapi.models.restaurant.Restaurant;
import io.reactivex.d;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.d0;
import kotlinx.coroutines.flow.i;
import kotlinx.coroutines.flow.n;
import kotlinx.coroutines.u1;

/* JADX INFO: loaded from: classes6.dex */
public final class b extends in.swiggy.android.commonsui.ui.base.a implements d0 {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ d0 f43786f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final String f43787g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final String f43788h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final String f43789i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final ObservableInt f43790j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final g f43791k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final MenuComboItem f43792l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final Restaurant f43793m;
    public final boolean n;
    public final String o;
    public final Function0 p;
    public final Function1 q;
    public in.swiggy.android.cartkit.interfaces.a r;
    public ICartServiceProvider s;
    public in.swiggy.android.differentialapps.b t;
    public u1 u;
    public final Lazy v = LazyKt.lazy(new Function0() { // from class: in.swiggy.android.dish.pdp.views.a
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            b bVar = this.f43785a;
            g gVar = bVar.f43791k;
            if (gVar != null) {
                return gVar;
            }
            q qVar = q.f43981c;
            PdpFooterViewModel$addButtonDataModel$2$1 pdpFooterViewModel$addButtonDataModel$2$1 = new PdpFooterViewModel$addButtonDataModel$2$1(0, bVar, b.class, "incrementCombo", "incrementCombo()V", 0);
            PdpFooterViewModel$addButtonDataModel$2$2 pdpFooterViewModel$addButtonDataModel$2$2 = new PdpFooterViewModel$addButtonDataModel$2$2(0, bVar, b.class, "decrementCombo", "decrementCombo()V", 0);
            int i2 = bVar.f43790j.b;
            if (bVar.t != null) {
                return new g(qVar, pdpFooterViewModel$addButtonDataModel$2$1, pdpFooterViewModel$addButtonDataModel$2$2, null, "", i2, null, null, null, null, ThemeType.DEFAULT, null, null, null, null, null, null, 260032);
            }
            Intrinsics.l("differentialAppExperienceProvider");
            throw null;
        }
    });

    public b(String str, String str2, String str3, ObservableInt observableInt, g gVar, MenuComboItem menuComboItem, Restaurant restaurant, boolean z, String str4, d0 d0Var, Function0 function0, Function1 function1) {
        this.f43786f = d0Var;
        this.f43787g = str;
        this.f43788h = str2;
        this.f43789i = str3;
        this.f43790j = observableInt;
        this.f43791k = gVar;
        this.f43792l = menuComboItem;
        this.f43793m = restaurant;
        this.n = z;
        this.o = str4;
        this.p = function0;
        this.q = function1;
    }

    public final ICartService V3() {
        ICartServiceProvider iCartServiceProvider = this.s;
        if (iCartServiceProvider == null) {
            Intrinsics.l("cartServiceProvider");
            throw null;
        }
        Restaurant restaurant = this.f43793m;
        String str = restaurant != null ? restaurant.mId : null;
        if (str == null) {
            str = "";
        }
        return iCartServiceProvider.getCartService(new CartServiceProviderContext(str, null, 2, null));
    }

    @Override // kotlinx.coroutines.d0
    public final CoroutineContext getCoroutineContext() {
        return this.f43786f.getCoroutineContext();
    }

    @Override // in.swiggy.android.mvvm.aarch.a, in.swiggy.android.mvvm.base.a
    public final void init() {
        MenuComboItem menuComboItem = this.f43792l;
        if (menuComboItem == null) {
            return;
        }
        in.swiggy.android.repositories.cart.interfaces.cart.a cart = V3().getCart();
        this.f43790j.f(cart != null ? cart.k(menuComboItem) : 0);
        u1 u1Var = this.u;
        if (u1Var != null) {
            u1Var.e(null);
        }
        d dVarSubscribeComboItemChanged = V3().subscribeComboItemChanged(menuComboItem.getId());
        dVarSubscribeComboItemChanged.getClass();
        this.u = i.o(new n(new kotlinx.coroutines.flow.q(kotlinx.coroutines.reactive.g.a(dVarSubscribeComboItemChanged), new PdpFooterViewModel$init$1(this, menuComboItem, null), 3), new PdpFooterViewModel$init$2(3, null), 1), this);
    }
}
