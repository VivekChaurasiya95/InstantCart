package in.swiggy.android.dish.dishviewmodels;

import androidx.databinding.ObservableInt;
import in.swiggy.android.repositories.cart.services.ICartService;
import in.swiggy.android.tejas.commons.feature.menu.virtualcombos.model.MenuComboItem;
import in.swiggy.android.tejas.commons.oldapi.models.restaurant.Restaurant;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: classes6.dex */
public final /* synthetic */ class m0 implements Function1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f43624a;
    public final /* synthetic */ p0 b;

    public /* synthetic */ m0(p0 p0Var, int i2) {
        this.f43624a = i2;
        this.b = p0Var;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        in.swiggy.android.repositories.cart.interfaces.cart.a cart;
        int i2 = this.f43624a;
        p0 p0Var = this.b;
        switch (i2) {
            case 0:
                ObservableInt observableInt = p0Var.x;
                ICartService iCartServiceS3 = p0Var.S3();
                observableInt.f((iCartServiceS3 == null || (cart = iCartServiceS3.getCart()) == null) ? 0 : cart.k(p0Var.A));
                break;
            default:
                Restaurant restaurant = p0Var.C;
                MenuComboItem menuComboItem = p0Var.A;
                o0 o0Var = new o0(p0Var);
                if (restaurant != null && menuComboItem != null) {
                    o0Var.invoke(restaurant, menuComboItem);
                }
                break;
        }
        return Unit.f87273a;
    }
}
