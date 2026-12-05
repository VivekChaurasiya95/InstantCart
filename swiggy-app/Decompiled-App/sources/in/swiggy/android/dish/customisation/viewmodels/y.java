package in.swiggy.android.dish.customisation.viewmodels;

import android.os.Bundle;
import androidx.databinding.ObservableBoolean;
import androidx.databinding.ObservableField;
import androidx.databinding.ObservableInt;
import in.swiggy.android.dish.customisation.fragments.V2ProgressiveCustomizationFragment;
import in.swiggy.android.dls.theme.ThemeType;
import in.swiggy.android.repositories.cart.services.ICartService;
import in.swiggy.android.tejas.commons.oldapi.models.menu.MenuItem;
import in.swiggy.android.tejas.commons.oldapi.models.menu.MenuItemInCart;
import in.swiggy.android.tejas.commons.oldapi.models.restaurant.Restaurant;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
public final class y extends w {
    public static final /* synthetic */ int y1 = 0;
    public in.swiggy.android.commons.utils.a W;
    public Bundle X;
    public final ObservableField Y = new ObservableField();
    public final ObservableField Z = new ObservableField();
    public final ObservableBoolean c0 = new ObservableBoolean(false);
    public final ObservableBoolean p0 = new ObservableBoolean();
    public final Lazy A0 = LazyKt.lazy(new x(this, 0));
    public final ObservableField C0 = new ObservableField();
    public final ObservableField c1 = new ObservableField(ThemeType.DEFAULT);
    public final ObservableField e1 = new ObservableField(0);
    public final Lazy g1 = LazyKt.lazy(new x(this, 1));
    public final Lazy p1 = LazyKt.lazy(new x(this, 2));
    public final Lazy x1 = LazyKt.lazy(new x(this, 3));

    @Override // in.swiggy.android.dish.customisation.viewmodels.w
    public final void Z3() {
        super.Z3();
        this.c0.f(false);
        this.Z.f(this.O.getString(in.swiggy.android.dish.j.customized_half_cut_view_customized_items));
    }

    public final ObservableField h4() {
        return this.e1;
    }

    public final int i4() {
        return ((Number) this.A0.getF87262a()).intValue();
    }

    @Override // in.swiggy.android.dish.customisation.viewmodels.w, in.swiggy.android.mvvm.aarch.a, in.swiggy.android.mvvm.base.a
    public final void init() {
        b0 b0Var;
        ObservableBoolean observableBoolean;
        this.S.getClass();
        this.C0.f(null);
        this.S.getClass();
        this.c1.f(ThemeType.DEFAULT);
        Bundle bundle = this.X;
        if (bundle != null) {
            String string = bundle.getString(V2ProgressiveCustomizationFragment.g2);
            if (string != null) {
                this.f43503l = (MenuItem) kotlin.jvm.internal.m.t().a(string, MenuItem.class);
            }
            String string2 = bundle.getString(V2ProgressiveCustomizationFragment.h2);
            if (string2 != null) {
                MenuItemInCart menuItemInCart = (MenuItemInCart) kotlin.jvm.internal.m.t().a(string2, MenuItemInCart.class);
                this.f43501j = menuItemInCart;
                this.f43503l = menuItemInCart.m();
            }
            String string3 = bundle.getString(V2ProgressiveCustomizationFragment.j2);
            if (string3 != null) {
                Restaurant restaurant = (Restaurant) kotlin.jvm.internal.m.t().a(string3, Restaurant.class);
                this.f43500i = restaurant;
                this.L = restaurant.enableBulkEditQuantity;
            }
            String string4 = bundle.getString(V2ProgressiveCustomizationFragment.l2);
            if (string4 != null) {
                this.E = string4;
            }
            String string5 = bundle.getString(V2ProgressiveCustomizationFragment.m2);
            if (string5 != null) {
                this.F = string5;
            }
            this.f43502k = bundle.getBoolean(V2ProgressiveCustomizationFragment.i2, false);
            this.I = bundle.getBoolean("shouldNotRepeatViewForWebCart", false);
            this.H = bundle.getBoolean(V2ProgressiveCustomizationFragment.k2, false);
            this.N = Intrinsics.e(bundle.getString(V2ProgressiveCustomizationFragment.n2, MenuItem.NON_VEG), MenuItem.VEG);
        }
        MenuItemInCart menuItemInCart2 = this.f43501j;
        this.G.f(menuItemInCart2 != null ? menuItemInCart2.p() : 1);
        this.s = new ObservableInt(0);
        this.u.e(this.f43503l.n());
        Boolean bool = this.f43503l.isStrikeThrough;
        bool.getClass();
        this.w.f(bool.booleanValue());
        this.B = new ObservableBoolean(false);
        this.p0.f(!this.H);
        super.init();
        boolean z = this.B.b;
        in.swiggy.android.mvvm.services.k kVar = this.O;
        ObservableField observableField = this.Y;
        if (z) {
            observableField.f(kVar.getString(in.swiggy.android.dish.j.customized_half_cut_subtitle));
        } else {
            observableField.f(kVar.getString(in.swiggy.android.dish.j.repeat_previous_customisation));
        }
        this.Z.f(this.O.getString(in.swiggy.android.dish.j.customized_half_cut_view_customized_items));
        if (!this.I && (b0Var = this.C) != null && (observableBoolean = b0Var.f43405k) != null) {
            observableBoolean.f(true);
        }
        String str = this.f43503l.mId;
        String str2 = this.F;
        if (str2 == null) {
            str2 = "";
        }
        this.Q.a(this.Q.q("item-customisation", "view-customisation", "", "", defpackage.w.m(str, "~", str2)));
    }

    public final void j4(Bundle bundle) {
        this.X = bundle;
    }

    public final void k4(ICartService iCartService) {
        iCartService.getClass();
        this.J = iCartService;
    }
}
