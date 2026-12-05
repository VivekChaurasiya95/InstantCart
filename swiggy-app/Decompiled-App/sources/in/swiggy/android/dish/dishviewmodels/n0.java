package in.swiggy.android.dish.dishviewmodels;

import androidx.databinding.ObservableField;
import in.swiggy.android.dagger.r1;
import in.swiggy.android.dls.textview.TextStyleV2;
import in.swiggy.android.dls.theme.ThemeType;
import in.swiggy.android.repositories.cart.services.CartServiceProviderContext;
import in.swiggy.android.repositories.cart.services.ICartServiceProvider;
import in.swiggy.android.tejas.commons.feature.menu.virtualcombos.model.MenuComboItem;
import in.swiggy.android.tejas.commons.oldapi.models.restaurant.Restaurant;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
public final /* synthetic */ class n0 implements Function0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f43637a;
    public final /* synthetic */ p0 b;

    public /* synthetic */ n0(p0 p0Var, int i2) {
        this.f43637a = i2;
        this.b = p0Var;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        int i2 = this.f43637a;
        int i3 = 8;
        int i4 = 7;
        boolean z = false;
        p0 p0Var = this.b;
        switch (i2) {
            case 0:
                p0 p0Var2 = this.b;
                return new in.swiggy.android.dls.addbutton.f(new n0(p0Var2, i4), new n0(p0Var2, i3), new MenuComboItemViewModel$addButtonDataModel$2$1(0, p0Var2, p0.class, "goToCart", "goToCart()V", 0), p0Var2.U3(), p0Var2.x.b, null, 96);
            case 1:
                p0 p0Var3 = this.b;
                String strU3 = p0Var3.U3();
                n0 n0Var = new n0(p0Var3, i4);
                n0 n0Var2 = new n0(p0Var3, i3);
                MenuComboItemViewModel$addButtonDataModelV2$2$1 menuComboItemViewModel$addButtonDataModelV2$2$1 = new MenuComboItemViewModel$addButtonDataModelV2$2$1(0, p0Var3, p0.class, "goToCart", "goToCart()V", 0);
                int i5 = p0Var3.x.b;
                in.swiggy.android.dls.addbutton.q qVar = in.swiggy.android.dls.addbutton.q.f43981c;
                if (p0Var3.o != null) {
                    return new in.swiggy.android.dls.addbutton.g(qVar, n0Var, n0Var2, menuComboItemViewModel$addButtonDataModelV2$2$1, strU3, i5, null, null, null, null, ThemeType.DEFAULT, null, null, null, null, null, null, 260032);
                }
                Intrinsics.l("differentialAppExperienceProvider");
                throw null;
            case 2:
                in.swiggy.android.commons.utils.a aVar = p0Var.n;
                if (aVar != null) {
                    return r1.b((in.swiggy.android.dependencyconfig.d) aVar);
                }
                Intrinsics.l("appBuildDetails");
                throw null;
            case 3:
                return new ObservableField(((Boolean) p0Var.G.getF87262a()).booleanValue() ? TextStyleV2.OVERLINE_NEUTRAL_MEDIUM : TextStyleV2.BODY1_NEUTRAL_MEDIUM);
            case 4:
                if (p0Var.A.isServiceable()) {
                    in.swiggy.android.commons.utils.a aVar2 = p0Var.n;
                    if (aVar2 == null) {
                        Intrinsics.l("appBuildDetails");
                        throw null;
                    }
                    if (!com.bumptech.glide.d.h0(((in.swiggy.android.dependencyconfig.d) aVar2).a())) {
                        z = true;
                    }
                }
                return Boolean.valueOf(z);
            case 5:
                if (p0Var.A.isServiceable()) {
                    in.swiggy.android.commons.utils.a aVar3 = p0Var.n;
                    if (aVar3 == null) {
                        Intrinsics.l("appBuildDetails");
                        throw null;
                    }
                    if (com.bumptech.glide.d.h0(((in.swiggy.android.dependencyconfig.d) aVar3).a())) {
                        z = true;
                    }
                }
                return Boolean.valueOf(z);
            case 6:
                in.swiggy.android.commons.utils.contextservice.c cVar = p0Var.f43645h;
                if (cVar != null) {
                    return new l0(cVar, p0Var.X3(), p0Var.V3(), p0Var.f43641d, p0Var.A.hasBigCard());
                }
                Intrinsics.l("contextService");
                throw null;
            case 7:
                Restaurant restaurant = p0Var.C;
                if (restaurant != null) {
                    String str = p0Var.x.b == 0 ? "-add" : "-increment";
                    in.swiggy.android.dish.impl.a aVarV3 = p0Var.V3();
                    MenuComboItem menuComboItem = p0Var.A;
                    menuComboItem.getClass();
                    aVarV3.f43725a.setValue(new in.swiggy.android.commons.utils.l(new in.swiggy.android.dishkit.p(menuComboItem, restaurant)));
                    p0Var.Z3(str);
                }
                return Unit.f87273a;
            case 8:
                Restaurant restaurant2 = p0Var.C;
                if (restaurant2 != null) {
                    in.swiggy.android.dish.impl.a aVarV4 = p0Var.V3();
                    MenuComboItem menuComboItem2 = p0Var.A;
                    menuComboItem2.getClass();
                    aVarV4.f43725a.setValue(new in.swiggy.android.commons.utils.l(new in.swiggy.android.dishkit.l(menuComboItem2, restaurant2)));
                    p0Var.Z3("-decrement");
                }
                return Unit.f87273a;
            default:
                ICartServiceProvider iCartServiceProvider = p0Var.f43648k;
                if (iCartServiceProvider == null) {
                    Intrinsics.l("cartServiceProvider");
                    throw null;
                }
                Restaurant restaurant3 = p0Var.C;
                String str2 = restaurant3 != null ? restaurant3.mId : null;
                if (str2 == null) {
                    str2 = "";
                }
                return iCartServiceProvider.getCartService(new CartServiceProviderContext(str2, null, 2, null));
        }
    }
}
