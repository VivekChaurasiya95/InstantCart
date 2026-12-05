package in.swiggy.android.analytics.appsflyer;

import android.content.Context;
import android.content.SharedPreferences;
import android.preference.PreferenceManager;
import com.appsflyer.AFInAppEventParameterName;
import com.appsflyer.AppsFlyerConversionListener;
import com.google.firebase.analytics.FirebaseAnalytics;
import com.newrelic.agent.android.instrumentation.JSONArrayInstrumentation;
import in.swiggy.android.commons.utils.AppType;
import in.swiggy.android.commons.utils.w;
import in.swiggy.android.deeplinks.processor.CollectionLinkProcessor;
import in.swiggy.android.tejas.commons.oldapi.models.menu.MenuItem;
import in.swiggy.android.tejas.oldapi.models.order.Order;
import in.swiggy.android.tejas.oldapi.models.order.OrderItem;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.HashMap;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public final class b {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final /* synthetic */ int f29954h = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Context f29955a;
    public final SharedPreferences b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final in.swiggy.android.repositories.interfaces.a f29956c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final boolean f29957d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final AppType f29958e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final in.swiggy.android.dependencyconfig.a f29959f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final AppsFlyerConversionListener f29960g;

    public b(Context context, in.swiggy.android.repositories.interfaces.a aVar, SharedPreferences sharedPreferences, in.swiggy.android.dependencyconfig.a aVar2, boolean z, AppsFlyerConversionListener appsFlyerConversionListener, in.swiggy.android.analytics.gtm.b bVar, AppType appType) {
        this.f29955a = context;
        this.f29956c = aVar;
        this.b = sharedPreferences;
        this.f29957d = z;
        this.f29959f = aVar2;
        this.f29960g = appsFlyerConversionListener;
        this.f29958e = appType;
    }

    public final void a(String str, HashMap map) {
        AppsFlyerConversionListener appsFlyerConversionListener = this.f29960g;
        boolean z = this.f29957d;
        Context context = this.f29955a;
        in.swiggy.android.dependencyconfig.a aVar = this.f29959f;
        in.swiggy.android.repositories.interfaces.a aVar2 = this.f29956c;
        try {
            if (aVar.b()) {
                if (map == null) {
                    map = new HashMap();
                }
                if (com.bumptech.glide.d.e0(((in.swiggy.android.repositories.saveablecontexts.f) aVar2).G())) {
                    map.put("sid", ((in.swiggy.android.repositories.saveablecontexts.f) aVar2).G());
                }
                map.put("swuid", ((in.swiggy.android.repositories.saveablecontexts.f) aVar2).J());
                n.a(context, aVar, z, appsFlyerConversionListener).setCustomerUserId(((in.swiggy.android.repositories.saveablecontexts.f) aVar2).t());
                n.a(context, aVar, z, appsFlyerConversionListener).logEvent(context, str, map, new a());
            }
        } catch (Throwable th) {
            w.l("b", th);
        }
    }

    public final void b(HashMap map) {
        in.swiggy.android.repositories.interfaces.a aVar = this.f29956c;
        try {
            if (PreferenceManager.getDefaultSharedPreferences(this.f29955a).getString("last_sent_sid_app_launch_appsflyer", " ").equals(((in.swiggy.android.repositories.saveablecontexts.f) aVar).G())) {
                return;
            }
            this.b.edit().putString("last_sent_sid_app_launch_appsflyer", ((in.swiggy.android.repositories.saveablecontexts.f) aVar).G()).apply();
            a("af_app_launch", new HashMap(map));
        } catch (Exception e2) {
            w.l("b", e2);
        }
    }

    public final void c(MenuItem menuItem, String str, String str2) {
        HashMap map = new HashMap();
        if (!str.isEmpty()) {
            menuItem.mId.getClass();
            map.put(AFInAppEventParameterName.CONTENT_ID, str);
        }
        map.put(AFInAppEventParameterName.CONTENT_TYPE, JSONArrayInstrumentation.toString(new JSONArray((Collection) new ArrayList(Arrays.asList("product", "local_service_business")))));
        map.put(AFInAppEventParameterName.CURRENCY, "INR");
        map.put(AFInAppEventParameterName.REVENUE, Long.valueOf(Math.round(menuItem.n())));
        map.put("menu_item_id", menuItem.mId);
        map.put("af_name", menuItem.mName);
        try {
            if (!str.isEmpty()) {
                JSONArray jSONArray = new JSONArray();
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("id", str);
                jSONObject.put("quantity", 1);
                jSONArray.put(jSONObject);
                String string = JSONArrayInstrumentation.toString(jSONArray);
                string.getClass();
                map.put(AFInAppEventParameterName.CONTENT, string);
            }
        } catch (Exception e2) {
            w.e("b", e2.toString());
        }
        String strQ = d.f29962j.Q(this.f29958e);
        if (str2 != null && str2.equalsIgnoreCase("gifting")) {
            strQ = "af_add_to_cart_gifting";
        }
        a(strQ, map);
    }

    public final void d(HashMap map) {
        HashMap mapP = androidx.compose.ui.unit.a.p(AFInAppEventParameterName.CURRENCY, "INR");
        if (map.size() > 0) {
            mapP.put(AFInAppEventParameterName.CONTENT_ID, map.get(CollectionLinkProcessor.QUERY_PARAM_REST_ID));
            mapP.put(FirebaseAnalytics.Param.PAYMENT_TYPE, map.get(FirebaseAnalytics.Param.PAYMENT_TYPE));
            mapP.put("af_number_of_items", map.get("number_of_items"));
            mapP.put("order_id", map.get("order_id"));
            mapP.put("restaurant_area", map.get("restaurant_area"));
            mapP.put(AFInAppEventParameterName.REVENUE, map.get("total_amount"));
            mapP.put("first_order", map.get("first_order"));
            if (map.get("cuisine_list") != null) {
                mapP.put(AFInAppEventParameterName.CONTENT_TYPE, map.get("cuisine_list"));
            }
        }
        a("af_purchase_failure", mapP);
    }

    public final void e(Order order) {
        if (order == null || this.f29958e == AppType.Toing) {
            return;
        }
        HashMap map = new HashMap();
        map.put("first_order", order.mIsFirstOrder);
        map.put("order_id", order.mOrderId);
        map.put("order_amount", Double.valueOf(order.mTotalAmount));
        map.put(CollectionLinkProcessor.QUERY_PARAM_REST_ID, order.mRestaurantId);
        map.put("restaurant_name", order.mRestaurantName);
        a("af_first_order", map);
    }

    public final HashMap f(in.swiggy.android.repositories.cart.interfaces.cart.a aVar, Order order) {
        HashMap mapP = androidx.compose.ui.unit.a.p(AFInAppEventParameterName.CURRENCY, "INR");
        String str = order.mRestaurantId;
        List<OrderItem> list = order.mOrderItems;
        str.getClass();
        list.getClass();
        mapP.put(AFInAppEventParameterName.CONTENT_ID, str);
        mapP.put(AFInAppEventParameterName.CONTENT_TYPE, JSONArrayInstrumentation.toString(new JSONArray((Collection) new ArrayList(Arrays.asList("product", "local_service_business")))));
        mapP.put(AFInAppEventParameterName.SUCCESS, Boolean.TRUE);
        mapP.put(FirebaseAnalytics.Param.PAYMENT_TYPE, order.mOrderPaymentMethod);
        mapP.put("af_number_of_items", String.valueOf(order.mOrderItems.size()));
        mapP.put("order_id", order.mOrderId);
        if (aVar != null && aVar.M() != null && aVar.M().getArea() != null) {
            mapP.put("restaurant_area", aVar.M().getArea());
        }
        mapP.put(AFInAppEventParameterName.REVENUE, Double.valueOf(order.mTotalAmount));
        mapP.put("first_order", order.mIsFirstOrder);
        try {
            String str2 = order.mRestaurantId;
            if (str2 == null || str2.isEmpty()) {
                return mapP;
            }
            String str3 = order.mRestaurantId;
            List<OrderItem> list2 = order.mOrderItems;
            str3.getClass();
            list2.getClass();
            JSONArray jSONArray = new JSONArray();
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("id", str3);
            jSONObject.put("quantity", 1);
            jSONArray.put(jSONObject);
            String string = JSONArrayInstrumentation.toString(jSONArray);
            string.getClass();
            mapP.put(AFInAppEventParameterName.CONTENT, string);
            return mapP;
        } catch (Exception e2) {
            w.e("b", e2.toString());
            return mapP;
        }
    }
}
