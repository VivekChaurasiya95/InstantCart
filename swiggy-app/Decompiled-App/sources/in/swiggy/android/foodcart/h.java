package in.swiggy.android.foodcart;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.net.Uri;
import android.os.Bundle;
import androidx.databinding.ObservableField;
import in.swiggy.android.commons.featureFlags.IFeatureFlags;
import in.swiggy.android.repositories.cart.services.MroCartScope;
import in.swiggy.android.swiggylynx.ui.LynxData;
import in.swiggy.android.tejas.feature.menu.FlowContext;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.collections.b0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: classes6.dex */
public final class h {
    public static Bundle a(SharedPreferences sharedPreferences, in.swiggy.android.repositories.interfaces.b bVar, IFeatureFlags iFeatureFlags, String str, String str2, FlowContext flowContext, in.swiggy.android.repositories.cart.interfaces.c cVar, in.swiggy.android.repositories.cart.interfaces.f fVar, a aVar, Integer num, Integer num2, String str3, List list, int i2) {
        sharedPreferences.getClass();
        bVar.getClass();
        iFeatureFlags.getClass();
        LynxData lynxDataA = e.a(sharedPreferences, bVar, iFeatureFlags, new f(false, null, str2, "", num, num2, 208), str, false, cVar, fVar, aVar, null, 512);
        Bundle bundle = new Bundle();
        bundle.putParcelable("lynxData", lynxDataA);
        bundle.putString("cartSource", str2);
        bundle.putString("cartEntry", "");
        if (flowContext != null) {
            bundle.putParcelable("flowContext", flowContext);
        }
        if (str3 != null) {
            String str4 = !StringsKt.T(str3) ? str3 : null;
            if (str4 != null) {
                bundle.putString("extra_mro_cart_scope", str4);
            }
        }
        if (list != null) {
            List list2 = list;
            ArrayList arrayList = new ArrayList(b0.q(list2, 10));
            Iterator it = list2.iterator();
            while (it.hasNext()) {
                arrayList.add(StringsKt.u0((String) it.next()).toString());
            }
            ArrayList arrayList2 = new ArrayList();
            for (Object obj : arrayList) {
                if (!StringsKt.T((String) obj)) {
                    arrayList2.add(obj);
                }
            }
            List listE0 = CollectionsKt.E0(CollectionsKt.H0(arrayList2));
            if (listE0 != null) {
                List list3 = listE0.isEmpty() ? null : listE0;
                if (list3 != null) {
                    bundle.putStringArrayList("selected_restaurant_ids", new ArrayList<>(list3));
                    bundle.putString("selected_restaurant_id", (String) CollectionsKt.U(list3));
                }
            }
        }
        return bundle;
    }

    public static void b(Context context, HashMap map) {
        Object obj;
        Object obj2;
        Intent intent = new Intent(context, (Class<?>) ViewCartLynxActivity.class);
        intent.putExtra("cartSource", String.valueOf(map != null ? map.get("cartSource") : null));
        intent.putExtra("cartEntry", String.valueOf(map != null ? map.get("cartEntry") : null));
        Object obj3 = map != null ? map.get("flowContext") : null;
        intent.putExtra("flowContext", obj3 instanceof FlowContext ? (FlowContext) obj3 : null);
        f(intent, (map == null || (obj2 = map.get("extra_mro_cart_scope")) == null) ? null : obj2.toString());
        g(intent, (map == null || (obj = map.get("selected_restaurant_id")) == null) ? null : obj.toString());
        in.swiggy.android.widget_item_large_dinersone_restaurant.di.a.x(intent, context instanceof Activity ? (Activity) context : null);
        context.startActivity(intent);
    }

    public static void c(Activity activity, String str, String str2, Intent intent, FlowContext flowContext) {
        String dataString;
        if (activity != null) {
            Intent intent2 = new Intent(activity, (Class<?>) ViewCartLynxActivity.class);
            intent2.putExtra("cartSource", str);
            intent2.putExtra("cartEntry", str2);
            intent2.putExtra("flowContext", flowContext);
            if (intent != null && (dataString = intent.getDataString()) != null) {
                Uri uri = Uri.parse(dataString);
                String queryParameter = uri.getQueryParameter("retainedCartOrderId");
                if (queryParameter == null) {
                    queryParameter = "";
                }
                if (!StringsKt.T(queryParameter)) {
                    intent2.putExtra("retainedCartOrderId", queryParameter);
                    intent2.putExtra("cartSource", "Retain_Cart");
                    intent2.putExtra("cartEntry", "Retain_Cart");
                }
                String queryParameter2 = uri.getQueryParameter("back_action");
                if (queryParameter2 != null && !StringsKt.T(queryParameter2)) {
                    intent2.putExtra("back_action", queryParameter2);
                }
            }
            ObservableField observableField = ViewCartLynxActivity.x1;
            f(intent2, intent != null ? intent.getStringExtra("extra_mro_cart_scope") : null);
            g(intent2, intent != null ? intent.getStringExtra("selected_restaurant_id") : null);
            in.swiggy.android.widget_item_large_dinersone_restaurant.di.a.x(intent2, activity);
            activity.startActivityForResult(intent2, 998);
        }
    }

    public static /* synthetic */ void d(Activity activity, String str, String str2, Intent intent, int i2) {
        if ((i2 & 8) != 0) {
            intent = null;
        }
        c(activity, str, str2, intent, null);
    }

    public static void e(Activity activity, LynxData lynxData, String str) {
        if (activity != null) {
            Intent intent = new Intent(activity, (Class<?>) ViewCartLynxActivity.class);
            intent.putExtra("lynxData", lynxData);
            if (str != null) {
                intent.putExtra("source_screen", str);
            }
            f(intent, Intrinsics.e(str, "irctc_food_screen") ? MroCartScope.IRCTC.getScopeValue() : null);
            in.swiggy.android.widget_item_large_dinersone_restaurant.di.a.x(intent, activity);
            activity.startActivity(intent);
        }
    }

    public static void f(Intent intent, String str) {
        if (str != null) {
            if (StringsKt.T(str)) {
                str = null;
            }
            if (str != null) {
                intent.putExtra("extra_mro_cart_scope", str);
            }
        }
    }

    public static void g(Intent intent, String str) {
        if (str != null) {
            if (StringsKt.T(str)) {
                str = null;
            }
            if (str != null) {
                intent.putExtra("selected_restaurant_id", str);
            }
        }
    }
}
