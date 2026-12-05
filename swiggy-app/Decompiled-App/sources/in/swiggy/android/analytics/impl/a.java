package in.swiggy.android.analytics.impl;

import android.app.Application;
import android.content.Context;
import android.content.SharedPreferences;
import com.appsflyer.AFInAppEventType;
import com.appsflyer.AppsFlyerConversionListener;
import in.swiggy.android.analytics.appsflyer.i;
import in.swiggy.android.analytics.firebase.b;
import in.swiggy.android.commons.utils.w;
import in.swiggy.android.deeplinks.processor.CollectionLinkProcessor;
import in.swiggy.android.dependencyconfig.d;
import in.swiggy.android.mndutils.n;
import in.swiggy.android.tejas.commons.oldapi.models.menu.MenuItem;
import in.swiggy.android.tejas.commons.oldapi.models.restaurant.Restaurant;
import java.util.HashMap;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Context f30054a;
    public final b b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final in.swiggy.android.repositories.interfaces.a f30055c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final in.swiggy.android.dataencryption.userdetails.a f30056d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final SharedPreferences f30057e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public in.swiggy.android.analytics.appsflyer.b f30058f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public n f30059g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public in.swiggy.android.analytics.thirdparty.a f30060h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final in.swiggy.android.dependencyconfig.a f30061i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final in.swiggy.android.commons.utils.a f30062j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final AppsFlyerConversionListener f30063k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final in.swiggy.android.analytics.gtm.b f30064l;

    public a(in.swiggy.android.dependencyconfig.a aVar, in.swiggy.android.commons.utils.a aVar2, Application application, SharedPreferences sharedPreferences, in.swiggy.android.repositories.interfaces.a aVar3, b bVar, AppsFlyerConversionListener appsFlyerConversionListener, in.swiggy.android.dataencryption.userdetails.a aVar4, in.swiggy.android.analytics.gtm.b bVar2) {
        this.f30054a = application;
        this.f30055c = aVar3;
        this.f30056d = aVar4;
        this.b = bVar;
        this.f30057e = sharedPreferences;
        this.f30061i = aVar;
        this.f30062j = aVar2;
        this.f30063k = appsFlyerConversionListener;
        this.f30064l = bVar2;
    }

    public static void i(Throwable th) {
        w.l("a", th);
    }

    public final in.swiggy.android.analytics.appsflyer.b a() {
        if (this.f30058f == null) {
            d dVar = (d) this.f30062j;
            this.f30058f = new in.swiggy.android.analytics.appsflyer.b(this.f30054a, this.f30055c, this.f30057e, this.f30061i, dVar.f(), this.f30063k, this.f30064l, dVar.a());
        }
        return this.f30058f;
    }

    public final in.swiggy.android.analytics.generated.a b() {
        if (this.f30060h == null) {
            boolean zH = ((in.swiggy.android.commons.utils.contextservice.b) this.f30061i.b).H();
            this.f30060h = new in.swiggy.android.analytics.thirdparty.a(this.f30054a, this.f30057e, ((d) this.f30062j).a(), this.f30056d, this.f30055c, zH);
        }
        return this.f30060h;
    }

    public final n c() {
        if (this.f30059g == null) {
            this.f30059g = new n(this.b, this.f30057e, ((d) this.f30062j).a());
        }
        return this.f30059g;
    }

    public final void d(String str) {
        try {
            if (a().f29959f.b()) {
                in.swiggy.android.analytics.appsflyer.b bVarA = a();
                bVarA.getClass();
                HashMap map = new HashMap();
                map.put(in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.COLLECTION_NAME, str);
                bVarA.a("do_collection_view", map);
            }
        } catch (Throwable th) {
            i(th);
        }
    }

    public final void e(String str) {
        try {
            if (a().f29959f.b()) {
                in.swiggy.android.analytics.appsflyer.b bVarA = a();
                bVarA.getClass();
                if (str != null && !str.isEmpty()) {
                    HashMap map = new HashMap();
                    map.put(CollectionLinkProcessor.QUERY_PARAM_REST_ID, str);
                    bVarA.a("do_paybill_cta_click", map);
                }
            }
        } catch (Throwable th) {
            i(th);
        }
    }

    public final void f(String str) {
        try {
            if (a().f29959f.b()) {
                in.swiggy.android.analytics.appsflyer.b bVarA = a();
                bVarA.getClass();
                if (str.isEmpty()) {
                    return;
                }
                HashMap map = new HashMap();
                map.put("voucher_id", str);
                bVarA.a("Dineout_StealDeals_AddtoCart", map);
            }
        } catch (Throwable th) {
            i(th);
        }
    }

    public final void g(String str) {
        try {
            if (a().f29959f.b()) {
                in.swiggy.android.analytics.appsflyer.b bVarA = a();
                bVarA.getClass();
                if (str.isEmpty()) {
                    return;
                }
                HashMap map = new HashMap();
                map.put("voucher_id", str);
                bVarA.a("Dineout_StealDeals_DishVoucherCard", map);
            }
        } catch (Throwable th) {
            i(th);
        }
    }

    public final void h() {
        try {
            if (a().f29959f.b()) {
                in.swiggy.android.analytics.appsflyer.b bVarA = a();
                bVarA.getClass();
                bVarA.a("Dineout_StealDeals_PageView", new HashMap());
            }
        } catch (Throwable th) {
            i(th);
        }
    }

    public final void j(String str, HashMap map) {
        try {
            if (a().f29959f.b()) {
                a().a(str, map);
            }
        } catch (Throwable th) {
            i(th);
        }
    }

    public final void k(String str, HashMap map) {
        try {
            ((in.swiggy.android.analytics.thirdparty.a) b()).getClass();
            ((in.swiggy.android.analytics.thirdparty.a) b()).j(str, map);
        } catch (Throwable th) {
            i(th);
        }
    }

    public final void l(String str) {
        try {
            if (a().f29959f.b()) {
                in.swiggy.android.analytics.appsflyer.b bVarA = a();
                bVarA.getClass();
                HashMap map = new HashMap();
                map.put("user_state", str);
                bVarA.a("af_one_ppp_view", map);
            }
        } catch (Throwable th) {
            i(th);
        }
    }

    public final void m(String str, String str2, String str3, String str4) {
        try {
            if (a().f29959f.b()) {
                in.swiggy.android.analytics.appsflyer.b bVarA = a();
                bVarA.getClass();
                HashMap map = new HashMap();
                map.put("user_state", str2);
                map.put("plan_ID", str);
                map.put("plan_duration", str3);
                map.put("plan_price_per_month", str4);
                bVarA.a("af_one_plan_added_cart", map);
            }
        } catch (Throwable th) {
            i(th);
        }
    }

    public final void n(String str, String str2, String str3, com.google.android.play.core.integrity.d dVar) {
        try {
            ((in.swiggy.android.analytics.thirdparty.a) b()).getClass();
            ((in.swiggy.android.analytics.thirdparty.a) b()).e(str, str2, str3, dVar);
        } catch (Throwable th) {
            i(th);
        }
    }

    public final void o(String str, boolean z, String str2, String str3, List list, List list2, List list3) {
        try {
            ((in.swiggy.android.analytics.thirdparty.a) b()).getClass();
            ((in.swiggy.android.analytics.thirdparty.a) b()).d(str, z, str2, str3, list, list2, list3);
        } catch (Throwable th) {
            i(th);
        }
    }

    public final void p() {
        try {
            if (a().f29959f.b()) {
                a().getClass();
            }
        } catch (Throwable th) {
            i(th);
        }
        try {
            ((in.swiggy.android.analytics.thirdparty.a) b()).getClass();
            ((in.swiggy.android.analytics.thirdparty.a) b()).w();
        } catch (Throwable th2) {
            i(th2);
        }
    }

    public final void q(String str, String str2, String str3) {
        try {
            ((in.swiggy.android.analytics.thirdparty.a) b()).getClass();
            ((in.swiggy.android.analytics.thirdparty.a) b()).f(str, str2, str3);
        } catch (Throwable th) {
            i(th);
        }
    }

    public final void r(String str, String str2) {
        try {
            ((in.swiggy.android.analytics.thirdparty.a) b()).getClass();
            ((in.swiggy.android.analytics.thirdparty.a) b()).r(str, str2);
        } catch (Throwable th) {
            i(th);
        }
    }

    public final void s(MenuItem menuItem, in.swiggy.android.repositories.cart.interfaces.cart.a aVar) {
        try {
            if (c().y()) {
                c().E(menuItem);
            }
        } catch (Throwable th) {
            i(th);
        }
        try {
            if (a().f29959f.b()) {
                a().getClass();
            }
        } catch (Throwable th2) {
            i(th2);
        }
    }

    public final void t(MenuItem menuItem, String str, String str2) {
        try {
            if (a().f29959f.b()) {
                a().c(menuItem, str, str2);
            }
        } catch (Throwable th) {
            i(th);
        }
    }

    public final void u(Restaurant restaurant, com.google.android.play.core.integrity.d dVar, Boolean bool) {
        try {
            if (a().f29959f.b()) {
                a().getClass();
            }
        } catch (Throwable th) {
            i(th);
        }
        try {
            ((in.swiggy.android.analytics.thirdparty.a) b()).getClass();
            ((in.swiggy.android.analytics.thirdparty.a) b()).o(restaurant, dVar, bool);
        } catch (Throwable th2) {
            i(th2);
        }
    }

    public final void v(int i2, String str) {
        try {
            ((in.swiggy.android.analytics.thirdparty.a) b()).getClass();
            ((in.swiggy.android.analytics.thirdparty.a) b()).x(i2, str);
        } catch (Throwable th) {
            i(th);
        }
    }

    public final void w(String str) {
        try {
            if (a().f29959f.b()) {
                in.swiggy.android.analytics.appsflyer.b bVarA = a();
                bVarA.getClass();
                bVarA.a(AFInAppEventType.LOGIN, new HashMap());
            }
        } catch (Throwable th) {
            i(th);
        }
        try {
            ((in.swiggy.android.analytics.thirdparty.a) b()).getClass();
            ((in.swiggy.android.analytics.thirdparty.a) b()).s(str);
        } catch (Throwable th2) {
            i(th2);
        }
    }

    public final void x() {
        try {
            if (a().f29959f.b()) {
                in.swiggy.android.analytics.appsflyer.b bVarA = a();
                bVarA.a(i.f29967j.Q(bVarA.f29958e), null);
            }
        } catch (Throwable th) {
            i(th);
        }
        try {
            ((in.swiggy.android.analytics.thirdparty.a) b()).getClass();
            ((in.swiggy.android.analytics.thirdparty.a) b()).v();
        } catch (Throwable th2) {
            i(th2);
        }
        try {
            if (c().y()) {
                c().I();
            }
        } catch (Throwable th3) {
            i(th3);
        }
    }

    public final void y(String str) {
        try {
            ((in.swiggy.android.analytics.thirdparty.a) b()).getClass();
            ((in.swiggy.android.analytics.thirdparty.a) b()).l(str);
        } catch (Throwable th) {
            i(th);
        }
    }
}
