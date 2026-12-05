package in.swiggy.android.mxn.instamart.shoppingList;

import in.swiggy.android.tejas.commons.instamart.analytics.IMProductWithAnalytics;
import java.util.ArrayList;
import java.util.HashMap;

/* JADX INFO: loaded from: classes6.dex */
public interface b {
    void a(IMProductWithAnalytics iMProductWithAnalytics, String str, ArrayList arrayList, HashMap map);

    default void b(IMProductWithAnalytics iMProductWithAnalytics) {
        iMProductWithAnalytics.getClass();
    }

    void c(String str);

    default void d(String str, String str2, String str3, String str4, String str5) {
        str2.getClass();
        str3.getClass();
    }
}
