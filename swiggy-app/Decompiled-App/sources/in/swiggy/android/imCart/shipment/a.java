package in.swiggy.android.imCart.shipment;

import android.content.SharedPreferences;
import com.google.gson.reflect.TypeToken;
import in.swiggy.android.commons.utils.w;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.m;

/* JADX INFO: loaded from: classes.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final SharedPreferences f52448a;
    public final LinkedHashMap b = new LinkedHashMap();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final LinkedHashMap f52449c;

    public a(SharedPreferences sharedPreferences) {
        String name;
        this.f52448a = sharedPreferences;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        this.f52449c = linkedHashMap;
        String string = sharedPreferences.getString("KEY_SHIPMENT_SLA_MAP", null);
        if (string == null || string.length() == 0) {
            return;
        }
        try {
            Map map = (Map) m.t().b(string, new TypeToken<Map<String, ? extends b>>() { // from class: in.swiggy.android.imCart.shipment.DeliverySlaManagerImpl$loadShipmentSlaMapFromPrefs$type$1
            }.getType());
            map.getClass();
            linkedHashMap.putAll(map);
        } catch (Exception e2) {
            if (a.class.isAnonymousClass()) {
                name = a.class.getName();
                if (name.length() > 23) {
                    name = name.substring(name.length() - 23, name.length());
                }
            } else {
                name = a.class.getSimpleName();
                if (name.length() > 23) {
                    name = name.substring(0, 23);
                }
            }
            w.l(name, e2);
        }
    }

    public final void a(String str, b bVar) {
        String name;
        str.getClass();
        LinkedHashMap linkedHashMap = this.f52449c;
        linkedHashMap.put(str, bVar);
        try {
            String strC = m.t().c(linkedHashMap);
            SharedPreferences.Editor editorEdit = this.f52448a.edit();
            editorEdit.putString("KEY_SHIPMENT_SLA_MAP", strC);
            editorEdit.apply();
        } catch (Exception e2) {
            if (a.class.isAnonymousClass()) {
                name = a.class.getName();
                if (name.length() > 23) {
                    name = name.substring(name.length() - 23, name.length());
                }
            } else {
                name = a.class.getSimpleName();
                if (name.length() > 23) {
                    name = name.substring(0, 23);
                }
            }
            w.l(name, e2);
        }
    }
}
