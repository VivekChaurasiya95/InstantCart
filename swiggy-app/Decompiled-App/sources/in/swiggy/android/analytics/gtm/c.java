package in.swiggy.android.analytics.gtm;

import android.content.SharedPreferences;
import android.text.TextUtils;
import in.swiggy.android.commons.utils.w;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final in.swiggy.android.repositories.interfaces.a f30016a;
    public final SharedPreferences b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final in.swiggy.android.commons.utils.contextservice.c f30017c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final in.swiggy.android.commons.utils.a f30018d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public String f30019e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final String f30020f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public String f30021g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public String f30022h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final long f30023i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final long f30024j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final String f30025k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public String f30026l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final long f30027m;
    public String n;
    public Map o;
    public List p;
    public String q;
    public String r;
    public String s;
    public String t;
    public String u;

    public c(String str, String str2, String str3, String str4, in.swiggy.android.repositories.interfaces.a aVar, SharedPreferences sharedPreferences, in.swiggy.android.commons.utils.contextservice.c cVar, in.swiggy.android.commons.utils.a aVar2) {
        this.n = "-";
        this.f30016a = aVar;
        this.b = sharedPreferences;
        this.f30017c = cVar;
        this.f30018d = aVar2;
        String strB = b(str);
        this.f30020f = strB;
        if (((in.swiggy.android.dependencyconfig.d) aVar2).f()) {
            if (strB == null || strB.trim().isEmpty()) {
                com.google.gson.internal.c.t("screen name cant be blank or null");
                throw null;
            }
            if (str2 == null || str2.trim().isEmpty()) {
                com.google.gson.internal.c.t("object name cant be blank or null");
                throw null;
            }
        }
        this.f30021g = b(str2);
        this.f30022h = d(strB).booleanValue() ? str3 : b(str3);
        if (!TextUtils.isEmpty(str4) && TextUtils.isDigitsOnly(str4)) {
            try {
                this.f30023i = Long.parseLong(str4);
            } catch (NumberFormatException e2) {
                w.h("GtmEventData", e2.getMessage());
            }
        }
        this.f30024j = a(this.b);
        this.f30025k = com.bumptech.glide.d.e0(b.f30014f) ? b.f30014f : "-";
        this.f30026l = b.f30011c;
        this.f30027m = System.currentTimeMillis();
        c();
    }

    public static long a(SharedPreferences sharedPreferences) {
        long j2;
        synchronized ("gtm_sequence_number") {
            try {
                j2 = sharedPreferences.contains("gtm_sequence_number") ? 1 + sharedPreferences.getLong("gtm_sequence_number", 0L) : 1L;
                sharedPreferences.edit().putLong("gtm_sequence_number", j2).apply();
            } catch (Throwable th) {
                throw th;
            }
        }
        return j2;
    }

    public static String b(String str) {
        return str != null ? str.trim().replace(" ", "-") : str;
    }

    public static Boolean d(String str) {
        if (str == null) {
            return Boolean.FALSE;
        }
        return Boolean.valueOf(str.equalsIgnoreCase("store-menu-search-instamart") || str.equalsIgnoreCase("store-menu-search-suggestion-instamart") || str.equalsIgnoreCase("instamart"));
    }

    public final void c() {
        if (com.facebook.appevents.f.b) {
            if (this.o == null) {
                HashMap map = new HashMap();
                this.o = map;
                map.put("is_irctc_event", "true");
            } else {
                HashMap map2 = new HashMap(this.o);
                map2.put("is_irctc_event", "true");
                this.o = map2;
            }
        }
    }

    public c(String str, String str2, String str3, int i2, in.swiggy.android.repositories.interfaces.a aVar, SharedPreferences sharedPreferences, in.swiggy.android.commons.utils.contextservice.c cVar, in.swiggy.android.commons.utils.a aVar2) {
        this.n = "-";
        this.f30016a = aVar;
        this.b = sharedPreferences;
        this.f30017c = cVar;
        this.f30018d = aVar2;
        String strB = b(str);
        this.f30020f = strB;
        if (((in.swiggy.android.dependencyconfig.d) aVar2).f()) {
            if (strB != null && !strB.trim().isEmpty()) {
                if (str2 == null || str2.trim().isEmpty()) {
                    com.google.gson.internal.c.t("object name cant be blank or null");
                    throw null;
                }
            } else {
                com.google.gson.internal.c.t("screen name cant be blank or null");
                throw null;
            }
        }
        this.f30021g = b(str2);
        this.f30022h = d(strB).booleanValue() ? str3 : b(str3);
        this.f30023i = i2;
        this.f30024j = a(sharedPreferences);
        this.f30025k = com.bumptech.glide.d.e0(b.f30014f) ? b.f30014f : "-";
        this.f30026l = b.f30011c;
        this.f30027m = System.currentTimeMillis();
        c();
    }

    public c(String str, String str2, String str3, int i2, String str4, Map map, in.swiggy.android.repositories.interfaces.a aVar, SharedPreferences sharedPreferences, in.swiggy.android.commons.utils.contextservice.c cVar, in.swiggy.android.commons.utils.a aVar2) {
        this(str, str2, str3, i2, aVar, sharedPreferences, cVar, aVar2);
        this.o = map;
        this.n = str4;
        c();
    }
}
