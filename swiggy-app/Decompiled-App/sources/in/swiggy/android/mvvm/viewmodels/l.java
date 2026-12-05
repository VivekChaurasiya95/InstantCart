package in.swiggy.android.mvvm.viewmodels;

import android.text.SpannableString;
import androidx.databinding.ObservableBoolean;
import androidx.databinding.ObservableField;
import androidx.databinding.ObservableFloat;
import com.google.firebase.remoteconfig.FirebaseRemoteConfig;
import in.swiggy.android.commons.featureFlags.IFeatureFlags;
import in.swiggy.android.tejas.commons.oldapi.models.menu.ComboItemInCart;
import in.swiggy.android.tejas.commons.oldapi.models.menu.MenuItem;
import in.swiggy.android.tejas.commons.oldapi.models.menu.MenuItemInCart;
import java.util.Iterator;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
public final class l extends k {
    public final ObservableField v2;
    public final ObservableField w2;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public l(in.swiggy.android.cartkit.interfaces.b bVar, io.reactivex.disposables.a aVar, in.swiggy.android.menupage.service.b bVar2, in.swiggy.android.tejas.feature.relevance.b bVar3) {
        super(bVar, aVar, bVar2, bVar3);
        bVar.getClass();
        aVar.getClass();
        this.v2 = new ObservableField();
        this.w2 = new ObservableField(Boolean.FALSE);
    }

    @Override // in.swiggy.android.mvvm.viewmodels.k
    public final void H4() {
        double d2;
        int i2;
        double dN;
        double d3;
        String strG0;
        MenuItem menuItemM;
        this.I.f(f4().getString(in.swiggy.android.foodcommons.i.cart_crouton_view_cart_v4));
        SpannableString spannableString = new SpannableString("");
        in.swiggy.android.repositories.cart.interfaces.cart.a aVarN4 = n4();
        double dX = aVarN4 != null ? aVarN4.X() : 0.0d;
        in.swiggy.android.repositories.cart.interfaces.cart.a aVarN5 = n4();
        int iD = aVarN5 != null ? aVarN5.d() : 0;
        ObservableField observableField = this.z;
        ObservableField observableField2 = this.y;
        ObservableField observableField3 = this.x;
        if (iD <= 0) {
            observableField3.f(f4().getString(in.swiggy.android.foodcommons.i.cart_crouton_no_items_added_yet));
            observableField2.f("");
            observableField.f(spannableString.toString());
        } else {
            in.swiggy.android.repositories.cart.interfaces.cart.a aVarN6 = n4();
            observableField3.f(String.valueOf(aVarN6 != null ? aVarN6.d() : 0));
            ObservableBoolean observableBoolean = this.A0;
            observableBoolean.f(false);
            in.swiggy.android.repositories.cart.interfaces.cart.a aVarN7 = n4();
            double dI0 = aVarN7 != null ? aVarN7.i0() : 0.0d;
            if (l4().getIsFromReorder().booleanValue()) {
                dI0 = h4();
            }
            if (dI0 > FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE) {
                String strQ = in.swiggy.android.dish.dishviewmodels.s.q(dI0);
                in.swiggy.android.repositories.cart.interfaces.cart.a aVarN8 = n4();
                d2 = 0.0d;
                if (kotlin.text.x.q(aVarN8 != null ? aVarN8.n() : null, "FinalPrice", true) && dX > FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE) {
                    spannableString = in.swiggy.android.widget.instamart.item.kit.marker.c.C(this, in.swiggy.android.dish.dishviewmodels.s.q(dI0 + dX), strQ);
                } else if (dX > FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE) {
                    spannableString = in.swiggy.android.widget.instamart.item.kit.marker.c.C(this, strQ, in.swiggy.android.dish.dishviewmodels.s.q(dI0 - dX));
                } else {
                    SpannableString spannableString2 = new SpannableString(strQ);
                    this.A.f("");
                    spannableString = spannableString2;
                }
            } else {
                d2 = 0.0d;
            }
            observableBoolean.f(true);
            IFeatureFlags iFeatureFlagsO4 = o4();
            in.swiggy.android.commons.utils.a aVar = this.n2;
            if (aVar == null) {
                Intrinsics.l("appBuildDetails");
                throw null;
            }
            if (in.swiggy.android.dovoucher.di.a.u(iFeatureFlagsO4, aVar)) {
                in.swiggy.android.repositories.cart.interfaces.cart.a aVarN9 = n4();
                if (aVarN9 != null) {
                    dN = d2;
                    for (MenuItemInCart menuItemInCart : aVarN9.B()) {
                        dN += (menuItemInCart == null || (menuItemM = menuItemInCart.m()) == null || menuItemM.z() || !menuItemM.u()) ? d2 : (menuItemM.n() - menuItemM.e()) * ((double) menuItemInCart.p());
                    }
                } else {
                    dN = d2;
                }
                in.swiggy.android.repositories.cart.interfaces.cart.a aVarN10 = n4();
                if (aVarN10 != null) {
                    Iterator it = aVarN10.I().iterator();
                    double quantity = d2;
                    while (it.hasNext()) {
                        ComboItemInCart comboItemInCart = (ComboItemInCart) it.next();
                        double dN2 = d2;
                        for (MenuItemInCart menuItemInCart2 : comboItemInCart.getComboItems()) {
                            MenuItem menuItemM2 = menuItemInCart2.m();
                            if (menuItemM2 != null && !menuItemM2.z() && menuItemM2.u()) {
                                dN2 = ((menuItemM2.n() - menuItemM2.e()) * ((double) (menuItemInCart2.p() > 0 ? menuItemInCart2.p() : 1))) + dN2;
                            }
                            it = it;
                            comboItemInCart = comboItemInCart;
                        }
                        quantity = (dN2 * ((double) comboItemInCart.getQuantity())) + quantity;
                        it = it;
                    }
                    d3 = quantity;
                } else {
                    d3 = d2;
                }
                double d4 = dN + d3;
                ObservableField observableField4 = this.C;
                ObservableField observableField5 = this.w2;
                if (d4 >= 1.0d) {
                    observableField5.f(Boolean.TRUE);
                    observableField4.f("₹" + ((long) d4));
                    observableBoolean.f(true);
                    in.swiggy.android.analytics.interfaces.a aVarB4 = b4();
                    in.swiggy.android.repositories.cart.interfaces.cart.a aVarN11 = n4();
                    b4().a(aVarB4.v(9999, "menu", "impression-savings-reinforcement", (aVarN11 == null || (strG0 = aVarN11.g0()) == null) ? "" : strG0, androidx.compose.ui.unit.a.q("savings_amount", String.valueOf(d4))));
                    i2 = 0;
                } else {
                    observableField5.f(Boolean.FALSE);
                    observableField4.f("");
                    i2 = 0;
                    observableBoolean.f(false);
                }
            } else {
                i2 = 0;
            }
            if (observableBoolean.b) {
                in.swiggy.android.mvvm.services.k kVarF4 = f4();
                int i3 = in.swiggy.android.foodcommons.g.cart_crouton_item;
                in.swiggy.android.repositories.cart.interfaces.cart.a aVarN12 = n4();
                observableField2.f(kVarF4.j(i3, aVarN12 != null ? aVarN12.d() : i2));
            } else {
                in.swiggy.android.mvvm.services.k kVarF5 = f4();
                int i4 = in.swiggy.android.foodcommons.g.cart_crouton_item_with_added;
                in.swiggy.android.repositories.cart.interfaces.cart.a aVarN13 = n4();
                observableField2.f(kVarF5.j(i4, aVarN13 != null ? aVarN13.d() : i2));
            }
            observableField.f(spannableString.toString());
        }
        j4();
        L4(dX);
    }

    @Override // in.swiggy.android.mvvm.viewmodels.k
    public final boolean J4() {
        return false;
    }

    /* JADX WARN: Code duplicated, block: B:13:0x0024  */
    public final void L4(double d2) {
        int i2;
        if (this.J.b) {
            return;
        }
        if (d2 > FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE) {
            IFeatureFlags iFeatureFlagsO4 = o4();
            in.swiggy.android.commons.utils.a aVar = this.n2;
            if (aVar == null) {
                Intrinsics.l("appBuildDetails");
                throw null;
            }
            if (in.swiggy.android.dovoucher.di.a.u(iFeatureFlagsO4, aVar)) {
                i2 = in.swiggy.android.commonsui.ui.g.dimen_16dp;
            } else {
                i2 = in.swiggy.android.commonsui.ui.g.dimen_20dp;
            }
        } else {
            i2 = in.swiggy.android.commonsui.ui.g.dimen_20dp;
        }
        int iN = f4().n(i2);
        this.O.f(f4().n(i2));
        this.N.f(iN);
    }

    @Override // in.swiggy.android.mvvm.viewmodels.k
    public final kotlin.jvm.functions.i u4() {
        return new i(this, 1);
    }

    @Override // in.swiggy.android.mvvm.viewmodels.k
    public final void x4() {
        boolean z = this.J.b;
        ObservableFloat observableFloat = this.P;
        ObservableBoolean observableBoolean = this.e2;
        if (!z) {
            q4();
            in.swiggy.android.commonapp.navigator.e.N(true);
            in.swiggy.android.repositories.cart.interfaces.cart.a aVarN4 = n4();
            L4(aVarN4 != null ? aVarN4.X() : FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE);
            observableBoolean.f(true);
            observableFloat.f(f4().n(in.swiggy.android.commonsui.ui.g.dimen_88dp));
            return;
        }
        q4();
        in.swiggy.android.commonapp.navigator.e.N(false);
        int iN = f4().n(in.swiggy.android.commonsui.ui.g.dimen_9dp);
        int iN2 = f4().n(in.swiggy.android.commonsui.ui.g.dimen_13dp);
        observableBoolean.f(false);
        this.O.f(iN2);
        this.N.f(iN);
        observableFloat.f(f4().n(in.swiggy.android.commonsui.ui.g.dimen_98dp));
    }
}
