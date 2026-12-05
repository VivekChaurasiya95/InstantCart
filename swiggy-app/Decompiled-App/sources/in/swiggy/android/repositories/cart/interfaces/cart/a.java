package in.swiggy.android.repositories.cart.interfaces.cart;

import in.swiggy.android.tejas.commons.feature.menu.virtualcombos.model.MenuComboItem;
import in.swiggy.android.tejas.commons.oldapi.models.menu.ComboItemInCart;
import in.swiggy.android.tejas.commons.oldapi.models.menu.MenuItem;
import in.swiggy.android.tejas.commons.oldapi.models.menu.MenuItemInCart;
import in.swiggy.android.tejas.feature.address.model.Address;
import in.swiggy.android.tejas.feature.menu.FlowContext;
import in.swiggy.android.tejas.oldapi.models.cart.f1;
import in.swiggy.android.tejas.oldapi.models.cart.m0;
import in.swiggy.android.tejas.oldapi.models.cart.v0;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public interface a {
    int A(MenuComboItem menuComboItem);

    ArrayList B();

    ArrayList C();

    default void D(ComboItemInCart comboItemInCart, int i2) {
    }

    String E();

    void F(String str);

    boolean G();

    default void H(String str) {
    }

    ArrayList I();

    boolean J(MenuItem menuItem);

    f1 K();

    void L(double d2);

    Address M();

    boolean N();

    MenuItemInCart O(MenuItem menuItem);

    double P();

    void Q(MenuItem menuItem);

    void R(String str);

    int S();

    FlowContext T();

    boolean U(String str);

    void V(String str);

    boolean W();

    double X();

    int Y(MenuItem menuItem);

    void Z();

    int a();

    int a0();

    void b(List list);

    ArrayList b0(MenuItem menuItem);

    default void c(String str) {
    }

    int c0(MenuItem menuItem);

    int d();

    boolean d0(MenuItemInCart menuItemInCart);

    void decrementQuantityForMenuItemFromCart(MenuItemInCart menuItemInCart);

    void e(MenuItem menuItem);

    void e0(MenuItemInCart menuItemInCart, int i2);

    String f();

    String f0();

    void g(String str);

    String g0();

    void h(m0 m0Var);

    String h0();

    ComboItemInCart i(MenuComboItem menuComboItem);

    double i0();

    void incrementQuantityForMenuItemFromCart(MenuItemInCart menuItemInCart);

    boolean isEmpty();

    String j();

    v0 j0();

    int k(MenuComboItem menuComboItem);

    String k0();

    double l();

    void l0(Boolean bool);

    double m();

    int m0(MenuItemInCart menuItemInCart);

    String n();

    void n0(FlowContext flowContext);

    m0 o();

    Map o0();

    int p(MenuItemInCart menuItemInCart);

    int p0(MenuItem menuItem);

    void q(int i2);

    default void q0(MenuItemInCart menuItemInCart, int i2) {
    }

    long r();

    String s();

    void t(Address address);

    boolean u();

    MenuItemInCart v(MenuItem menuItem);

    double w();

    void x(f1 f1Var);

    List y();

    void z(String str);
}
