package in.swiggy.android.analytics.newrelic;

import android.content.SharedPreferences;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.functions.Function1;
import kotlin.text.StringsKt;
import kotlin.text.StringsKt__StringsKt;

/* JADX INFO: loaded from: classes.dex */
public final class f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final SharedPreferences f30090a;
    public final Function1 b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public LinkedHashMap f30091c;

    public f(SharedPreferences sharedPreferences, Function1 function1) {
        sharedPreferences.getClass();
        this.f30090a = sharedPreferences;
        this.b = function1;
    }

    public final Map a() {
        Function1 function1;
        LinkedHashMap linkedHashMap;
        LinkedHashMap linkedHashMap2;
        if (this.f30091c == null) {
            this.f30091c = new LinkedHashMap();
            SharedPreferences sharedPreferences = this.f30090a;
            String string = sharedPreferences.getString("newrelic_xp_logger", "");
            if (string == null) {
                string = "";
            }
            Iterator it = StringsKt__StringsKt.split$default(string, new String[]{","}, false, 0, 6, null).iterator();
            while (true) {
                boolean zHasNext = it.hasNext();
                function1 = this.b;
                if (!zHasNext) {
                    break;
                }
                String str = (String) it.next();
                if (!StringsKt.T(str)) {
                    if (sharedPreferences.contains(str)) {
                        String string2 = sharedPreferences.getString(str, "");
                        if (string2 == null) {
                            string2 = "";
                        }
                        LinkedHashMap linkedHashMap3 = this.f30091c;
                        if (linkedHashMap3 != null) {
                            linkedHashMap3.put(str, string2);
                        }
                    } else {
                        String str2 = (String) function1.invoke(str);
                        if (str2 != null && (linkedHashMap2 = this.f30091c) != null) {
                            linkedHashMap2.put(str, str2);
                        }
                    }
                }
            }
            String str3 = (String) function1.invoke("android_launch_settings_proto_enabled");
            if (str3 != null && (linkedHashMap = this.f30091c) != null) {
                linkedHashMap.put("android_launch_settings_proto_enabled", str3);
            }
        }
        LinkedHashMap linkedHashMap4 = this.f30091c;
        return linkedHashMap4 == null ? new LinkedHashMap() : linkedHashMap4;
    }
}
