package in.swiggy.android.analytics.thirdparty;

import android.content.Context;
import android.content.SharedPreferences;
import com.google.android.play.core.integrity.d;
import in.swiggy.android.analytics.thirdparty.moengage.b;
import in.swiggy.android.commons.utils.AppType;
import in.swiggy.android.tejas.commons.oldapi.models.restaurant.Restaurant;
import in.swiggy.android.tejas.feature.order.legacy.model.Order;
import in.swiggy.android.tejas.feature.orderdetails.DashOrderExtraEventParams;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.z;

/* JADX INFO: loaded from: classes.dex */
public final class a implements in.swiggy.android.analytics.generated.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final List f30116a;

    public a(Context context, SharedPreferences sharedPreferences, AppType appType, in.swiggy.android.dataencryption.userdetails.a aVar, in.swiggy.android.repositories.interfaces.a aVar2, boolean z) {
        context.getClass();
        sharedPreferences.getClass();
        appType.getClass();
        this.f30116a = z.c(new b(context, sharedPreferences, appType, aVar, aVar2, z));
    }

    @Override // in.swiggy.android.analytics.generated.a
    public final void a() {
        List list = this.f30116a;
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            arrayList.add(obj);
        }
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            ((in.swiggy.android.analytics.generated.a) it.next()).a();
        }
    }

    @Override // in.swiggy.android.analytics.generated.a
    public final void b() {
        List list = this.f30116a;
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            arrayList.add(obj);
        }
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            ((in.swiggy.android.analytics.generated.a) it.next()).b();
        }
    }

    @Override // in.swiggy.android.analytics.generated.a
    public final void c(Order order) {
        List list = this.f30116a;
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            arrayList.add(obj);
        }
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            ((in.swiggy.android.analytics.generated.a) it.next()).c(order);
        }
    }

    @Override // in.swiggy.android.analytics.generated.a
    public final void d(String str, boolean z, String str2, String str3, List list, List list2, List list3) {
        List list4 = this.f30116a;
        ArrayList arrayList = new ArrayList();
        for (Object obj : list4) {
            arrayList.add(obj);
        }
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            ((in.swiggy.android.analytics.generated.a) it.next()).d(str, z, str2, str3, list, list2, list3);
        }
    }

    @Override // in.swiggy.android.analytics.generated.a
    public final void e(String str, String str2, String str3, d dVar) {
        List list = this.f30116a;
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            arrayList.add(obj);
        }
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            ((in.swiggy.android.analytics.generated.a) it.next()).e(str, str2, str3, dVar);
        }
    }

    @Override // in.swiggy.android.analytics.generated.a
    public final void f(String str, String str2, String str3) {
        List list = this.f30116a;
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            arrayList.add(obj);
        }
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            ((in.swiggy.android.analytics.generated.a) it.next()).f(str, str2, str3);
        }
    }

    @Override // in.swiggy.android.analytics.generated.a
    public final void g(String str, String str2) {
        List list = this.f30116a;
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            arrayList.add(obj);
        }
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            ((in.swiggy.android.analytics.generated.a) it.next()).g(str, str2);
        }
    }

    @Override // in.swiggy.android.analytics.generated.a
    public final void h(String str, String str2) {
        List list = this.f30116a;
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            arrayList.add(obj);
        }
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            ((in.swiggy.android.analytics.generated.a) it.next()).h(str, str2);
        }
    }

    @Override // in.swiggy.android.analytics.generated.a
    public final void i(DashOrderExtraEventParams dashOrderExtraEventParams, int i2) {
        List list = this.f30116a;
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            arrayList.add(obj);
        }
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            ((in.swiggy.android.analytics.generated.a) it.next()).i(dashOrderExtraEventParams, i2);
        }
    }

    @Override // in.swiggy.android.analytics.generated.a
    public final void j(String str, HashMap map) {
        str.getClass();
        List list = this.f30116a;
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            arrayList.add(obj);
        }
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            ((in.swiggy.android.analytics.generated.a) it.next()).j(str, map);
        }
    }

    @Override // in.swiggy.android.analytics.generated.a
    public final void k(in.swiggy.android.repositories.cart.interfaces.cart.a aVar, in.swiggy.android.tejas.oldapi.models.order.Order order) {
        List list = this.f30116a;
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            arrayList.add(obj);
        }
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            ((in.swiggy.android.analytics.generated.a) it.next()).k(aVar, order);
        }
    }

    @Override // in.swiggy.android.analytics.generated.a
    public final void l(String str) {
        List list = this.f30116a;
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            arrayList.add(obj);
        }
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            ((in.swiggy.android.analytics.generated.a) it.next()).l(str);
        }
    }

    @Override // in.swiggy.android.analytics.generated.a
    public final void m(DashOrderExtraEventParams dashOrderExtraEventParams) {
        List list = this.f30116a;
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            arrayList.add(obj);
        }
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            ((in.swiggy.android.analytics.generated.a) it.next()).m(dashOrderExtraEventParams);
        }
    }

    @Override // in.swiggy.android.analytics.generated.a
    public final void n(String str) {
        List list = this.f30116a;
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            arrayList.add(obj);
        }
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            ((in.swiggy.android.analytics.generated.a) it.next()).n(str);
        }
    }

    @Override // in.swiggy.android.analytics.generated.a
    public final void o(Restaurant restaurant, d dVar, Boolean bool) {
        List list = this.f30116a;
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            arrayList.add(obj);
        }
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            ((in.swiggy.android.analytics.generated.a) it.next()).o(restaurant, dVar, bool);
        }
    }

    @Override // in.swiggy.android.analytics.generated.a
    public final void p(in.swiggy.android.repositories.cart.interfaces.cart.a aVar, in.swiggy.android.tejas.oldapi.models.order.Order order) {
        List list = this.f30116a;
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            arrayList.add(obj);
        }
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            ((in.swiggy.android.analytics.generated.a) it.next()).p(aVar, order);
        }
    }

    @Override // in.swiggy.android.analytics.generated.a
    public final void q(String str) {
        List list = this.f30116a;
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            arrayList.add(obj);
        }
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            ((in.swiggy.android.analytics.generated.a) it.next()).q(str);
        }
    }

    @Override // in.swiggy.android.analytics.generated.a
    public final void r(String str, String str2) {
        List list = this.f30116a;
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            arrayList.add(obj);
        }
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            ((in.swiggy.android.analytics.generated.a) it.next()).r(str, str2);
        }
    }

    @Override // in.swiggy.android.analytics.generated.a
    public final void s(String str) {
        List list = this.f30116a;
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            arrayList.add(obj);
        }
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            ((in.swiggy.android.analytics.generated.a) it.next()).s(str);
        }
    }

    @Override // in.swiggy.android.analytics.generated.a
    public final void t(double d2, double d3) {
        List list = this.f30116a;
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            arrayList.add(obj);
        }
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            ((in.swiggy.android.analytics.generated.a) it.next()).t(d2, d3);
        }
    }

    @Override // in.swiggy.android.analytics.generated.a
    public final void u(String str, String str2, String str3) {
        List list = this.f30116a;
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            arrayList.add(obj);
        }
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            ((in.swiggy.android.analytics.generated.a) it.next()).u(str, str2, str3);
        }
    }

    @Override // in.swiggy.android.analytics.generated.a
    public final void v() {
        List list = this.f30116a;
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            arrayList.add(obj);
        }
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            ((in.swiggy.android.analytics.generated.a) it.next()).v();
        }
    }

    @Override // in.swiggy.android.analytics.generated.a
    public final void w() {
        List list = this.f30116a;
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            arrayList.add(obj);
        }
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            ((in.swiggy.android.analytics.generated.a) it.next()).w();
        }
    }

    @Override // in.swiggy.android.analytics.generated.a
    public final void x(int i2, String str) {
        List list = this.f30116a;
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            arrayList.add(obj);
        }
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            ((in.swiggy.android.analytics.generated.a) it.next()).x(i2, str);
        }
    }

    @Override // in.swiggy.android.analytics.generated.a
    public final void y(String str, String str2) {
        List list = this.f30116a;
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            arrayList.add(obj);
        }
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            ((in.swiggy.android.analytics.generated.a) it.next()).y(str, str2);
        }
    }

    @Override // in.swiggy.android.analytics.generated.a
    public final void z() {
        List list = this.f30116a;
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            arrayList.add(obj);
        }
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            ((in.swiggy.android.analytics.generated.a) it.next()).z();
        }
    }
}
