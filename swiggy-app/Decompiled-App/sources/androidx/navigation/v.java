package androidx.navigation;

import java.util.LinkedHashMap;
import kotlin.Pair;

/* JADX INFO: loaded from: classes3.dex */
public final class v {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public String f11093a;
    public String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public String f11094c;

    public x a() {
        return new x(this.f11093a, this.b, this.f11094c);
    }

    public LinkedHashMap b(boolean z) {
        LinkedHashMap linkedHashMapI = kotlin.collections.p0.i(new Pair("page_type", this.f11093a), new Pair("screen_name", this.b));
        if (z && this.f11094c.length() > 0) {
            linkedHashMapI.put("query_params", this.f11094c);
        }
        return linkedHashMapI;
    }

    public void c(String str) {
        str.getClass();
        if (str.length() > 0) {
            this.b = str;
        } else {
            com.google.gson.internal.c.t("The NavDeepLink cannot have an empty action.");
        }
    }

    public void d(String str) {
        str.getClass();
        this.f11094c = str;
    }

    public void e(String str) {
        str.getClass();
        this.f11093a = str;
    }
}
