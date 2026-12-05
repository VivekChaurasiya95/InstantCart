package in.swiggy.android.dish.dishviewmodels;

import androidx.databinding.ObservableBoolean;
import in.swiggy.android.repositories.cart.services.ICartService;
import in.swiggy.android.tejas.commons.feature.menu.virtualcombos.model.MenuComboItem;
import in.swiggy.android.tejas.commons.oldapi.models.restaurant.Restaurant;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
public final /* synthetic */ class o0 implements Function2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ p0 f43639a;

    public /* synthetic */ o0(p0 p0Var) {
        this.f43639a = p0Var;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        Restaurant restaurant = (Restaurant) obj;
        MenuComboItem menuComboItem = (MenuComboItem) obj2;
        restaurant.getClass();
        menuComboItem.getClass();
        p0 p0Var = this.f43639a;
        ICartService iCartServiceS3 = p0Var.S3();
        ObservableBoolean observableBoolean = p0Var.Y;
        ObservableBoolean observableBoolean2 = p0Var.X;
        in.swiggy.android.repositories.interfaces.a aVar = p0Var.q;
        if (aVar == null) {
            Intrinsics.l("mUser");
            throw null;
        }
        in.swiggy.dls.componentkit.srp.d dVarZ = h0.z(restaurant, menuComboItem, iCartServiceS3, aVar, p0Var.W3());
        p0Var.V = dVarZ;
        if (dVarZ != null) {
            p0Var.W.f(new r0(dVarZ, p0Var.X3(), null));
            observableBoolean2.f(true);
            observableBoolean.f(h0.u(restaurant, p0Var.S3(), p0Var.W3()));
        } else {
            observableBoolean2.f(false);
            observableBoolean.f(false);
        }
        return Unit.f87273a;
    }
}
