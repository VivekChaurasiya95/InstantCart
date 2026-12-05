package in.swiggy.android.analytics.generated;

import com.google.android.play.core.integrity.d;
import in.swiggy.android.tejas.commons.oldapi.models.restaurant.Restaurant;
import in.swiggy.android.tejas.feature.order.legacy.model.Order;
import in.swiggy.android.tejas.feature.orderdetails.DashOrderExtraEventParams;
import java.util.HashMap;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public interface a {
    void a();

    void b();

    void c(Order order);

    void d(String str, boolean z, String str2, String str3, List list, List list2, List list3);

    void e(String str, String str2, String str3, d dVar);

    void f(String str, String str2, String str3);

    void g(String str, String str2);

    void h(String str, String str2);

    void i(DashOrderExtraEventParams dashOrderExtraEventParams, int i2);

    void j(String str, HashMap map);

    void k(in.swiggy.android.repositories.cart.interfaces.cart.a aVar, in.swiggy.android.tejas.oldapi.models.order.Order order);

    void l(String str);

    void m(DashOrderExtraEventParams dashOrderExtraEventParams);

    void n(String str);

    void o(Restaurant restaurant, d dVar, Boolean bool);

    void p(in.swiggy.android.repositories.cart.interfaces.cart.a aVar, in.swiggy.android.tejas.oldapi.models.order.Order order);

    void q(String str);

    void r(String str, String str2);

    void s(String str);

    void t(double d2, double d3);

    void u(String str, String str2, String str3);

    void v();

    void w();

    void x(int i2, String str);

    void y(String str, String str2);

    void z();
}
