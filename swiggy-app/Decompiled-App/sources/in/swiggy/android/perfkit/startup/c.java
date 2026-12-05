package in.swiggy.android.perfkit.startup;

import android.content.ComponentName;
import android.content.Intent;
import android.os.Bundle;
import in.juspay.airborne.ota.Constants;
import in.swiggy.android.tejas.feature.discovery.pageskeleton.transformer.g;
import java.util.LinkedHashMap;
import java.util.Set;

/* JADX INFO: loaded from: classes.dex */
public final class c {
    public static String a(Intent intent) {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        if (intent == null) {
            return "";
        }
        try {
            Bundle extras = intent.getExtras();
            if (extras != null) {
                for (String str : extras.keySet()) {
                    if (extras.get(str) instanceof String) {
                        linkedHashMap.put(str, extras.getString(str));
                    }
                }
            }
            linkedHashMap.put("action", intent.getAction());
            linkedHashMap.put("data", intent.getDataString());
            linkedHashMap.put("type", intent.getType());
            ComponentName component = intent.getComponent();
            linkedHashMap.put("component", component != null ? component.getClassName() : null);
            linkedHashMap.put(Constants.PACKAGE_DIR_NAME, intent.getPackage());
            linkedHashMap.put("scheme", intent.getScheme());
            Set<String> categories = intent.getCategories();
            linkedHashMap.put(g.CATEGORIES_XP_KEY, categories != null ? categories.toString() : null);
            return linkedHashMap.toString();
        } catch (Exception unused) {
            return "Intent Map failed";
        }
    }
}
