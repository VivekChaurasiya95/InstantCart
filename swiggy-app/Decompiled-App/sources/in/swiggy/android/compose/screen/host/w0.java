package in.swiggy.android.compose.screen.host;

import in.swiggy.android.repositories.cart.services.CartServiceProviderExtensionsKt;
import in.swiggy.android.repositories.cart.services.MroCartScope;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: classes5.dex */
public final /* synthetic */ class w0 implements Function1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f35819a;
    public final /* synthetic */ j1 b;

    public /* synthetic */ w0(j1 j1Var, int i2) {
        this.f35819a = i2;
        this.b = j1Var;
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        int i2 = this.f35819a;
        in.swiggy.android.composer.feature.restaurantclosing.b bVar = null;
        j1 j1Var = this.b;
        switch (i2) {
            case 0:
                String str = (String) obj;
                str.getClass();
                in.swiggy.android.repositories.cart.interfaces.cart.a cart = CartServiceProviderExtensionsKt.getCartServiceForRestaurant(j1Var.A, str).getCart();
                cart.getClass();
                return cart;
            case 1:
                String str2 = (String) obj;
                str2.getClass();
                j1Var.f35088e.f69854a.a(new in.swiggy.android.widget.compose.kit.n1(str2));
                return Unit.f87273a;
            case 2:
                j1Var.f35088e.f69854a.a(new in.swiggy.android.widget.compose.kit.h1("deeplink", (String) obj, null, null, null, null, null, null, 252));
                return Unit.f87273a;
            case 3:
                in.swiggy.android.partialcart.a0 a0Var = (in.swiggy.android.partialcart.a0) ((in.swiggy.android.commons.utils.l) obj).a();
                if (a0Var != null) {
                    kotlinx.coroutines.flow.q0 q0Var = j1Var.R2;
                    a1 a1Var = new a1(a0Var, new in.swiggy.android.partialcart.w(MroCartScope.INSTANCE.normalizeScopeValue(j1Var.I.L), j1Var.O3().k(), j1Var.n.F, j1Var.k3, 2));
                    q0Var.getClass();
                    q0Var.l(null, a1Var);
                }
                return Unit.f87273a;
            case 4:
                if (((in.swiggy.android.commons.utils.l) obj).a() != null) {
                    j1Var.O3().f61693g.c();
                    j1Var.R2.k(null);
                    j1Var.O3().h();
                }
                return Unit.f87273a;
            case 5:
                in.swiggy.android.partialcart.b0 b0Var = (in.swiggy.android.partialcart.b0) ((in.swiggy.android.commons.utils.l) obj).a();
                if (b0Var != null) {
                    kotlinx.coroutines.flow.q0 q0Var2 = j1Var.T2;
                    q0Var2.getClass();
                    q0Var2.l(null, b0Var);
                }
                return Unit.f87273a;
            case 6:
                in.swiggy.android.tejas.oldapi.models.cart.b0 b0Var2 = (in.swiggy.android.tejas.oldapi.models.cart.b0) obj;
                b0Var2.getClass();
                Object obj2 = j1Var.L.get();
                in.swiggy.android.mvvm.services.g gVar = obj2 instanceof in.swiggy.android.mvvm.services.g ? (in.swiggy.android.mvvm.services.g) obj2 : null;
                if (gVar != null) {
                    gVar.D(b0Var2);
                }
                return Unit.f87273a;
            case 7:
                in.swiggy.android.partialcart.p pVar = (in.swiggy.android.partialcart.p) obj;
                kotlinx.coroutines.flow.q0 q0Var3 = j1Var.Z2;
                if (pVar != null) {
                    String string = pVar.f61698a;
                    if (string == null) {
                        string = j1Var.q.getString(in.swiggy.android.compose.landing.collection.c.aip_restaurant_closing_default_message);
                    }
                    bVar = new in.swiggy.android.composer.feature.restaurantclosing.b(string, pVar.b);
                }
                q0Var3.k(bVar);
                return Unit.f87273a;
            default:
                String str3 = (String) obj;
                str3.getClass();
                in.swiggy.android.repositories.cart.interfaces.cart.a cart2 = CartServiceProviderExtensionsKt.getCartServiceForRestaurant(j1Var.A, str3).getCart();
                cart2.getClass();
                return cart2;
        }
    }
}
