package in.swiggy.android.tejas.feature.discovery.pageskeleton.usecase;

import in.swiggy.android.commons.utils.p;
import kotlinx.coroutines.i0;
import kotlinx.coroutines.j0;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
public final class c {
    private static i0 cachedDineoutResponse;
    private static i0 cachedGiftingResponse;
    private static d earlyFetchConfig;
    private static boolean isFoodEarlyFetchEnabled;
    private static boolean isFoodPreFetchEnabled;
    private static boolean isIMEarlyFetchEnabled;

    @NotNull
    public static final c INSTANCE = new c();

    @NotNull
    private static String foodCacheCallTriggeredType = "None";

    @NotNull
    private static String instamartCacheCallTriggeredType = "None";

    @NotNull
    private static String dineoutCacheCallTriggeredType = "None";

    @NotNull
    private static String giftingCacheCallTriggeredType = "None";

    private c() {
    }

    public static void a() {
        p.c(cachedGiftingResponse);
        p.c(cachedDineoutResponse);
        cachedGiftingResponse = null;
        cachedDineoutResponse = null;
    }

    public static i0 b() {
        return cachedDineoutResponse;
    }

    public static i0 c() {
        return cachedGiftingResponse;
    }

    public static String d() {
        return dineoutCacheCallTriggeredType;
    }

    public static d e() {
        return earlyFetchConfig;
    }

    public static String f() {
        return foodCacheCallTriggeredType;
    }

    public static String g() {
        return giftingCacheCallTriggeredType;
    }

    public static String h() {
        return instamartCacheCallTriggeredType;
    }

    public static boolean i() {
        return isFoodEarlyFetchEnabled;
    }

    public static boolean j() {
        return isFoodPreFetchEnabled;
    }

    public static boolean k() {
        return isIMEarlyFetchEnabled;
    }

    public static void l(j0 j0Var) {
        cachedDineoutResponse = j0Var;
    }

    public static void m(j0 j0Var) {
        cachedGiftingResponse = j0Var;
    }

    public static void n(String str) {
        dineoutCacheCallTriggeredType = str;
    }

    public static void o(d dVar) {
        earlyFetchConfig = dVar;
    }

    public static void p(String str) {
        foodCacheCallTriggeredType = str;
    }

    public static void q(boolean z) {
        isFoodEarlyFetchEnabled = z;
    }

    public static void r(boolean z) {
        isFoodPreFetchEnabled = z;
    }

    public static void s(String str) {
        giftingCacheCallTriggeredType = str;
    }

    public static void t(boolean z) {
        isIMEarlyFetchEnabled = z;
    }

    public static void u(String str) {
        instamartCacheCallTriggeredType = str;
    }
}
