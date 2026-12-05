package in.swiggy.android.tejas.feature.discovery.pageskeleton.usecase;

import org.jetbrains.annotations.NotNull;
import retrofit2.Response;

/* JADX INFO: loaded from: classes7.dex */
public final class e {

    @NotNull
    public static final e INSTANCE = new e();
    private static boolean cacheResponseUsed;
    private static Response<com.swiggy.gandalf.widgets.v2.Response> foodResponse;
    private static boolean isCacheApiCallInProgress;
    private static boolean isFromCache;
    private static in.swiggy.koordinates.core.e location;
    private static in.swiggy.android.tejas.feature.home.model.configs.b params;

    private e() {
    }

    public static void a() {
        isCacheApiCallInProgress = false;
        cacheResponseUsed = false;
        foodResponse = null;
        location = null;
        params = null;
    }

    public static boolean b() {
        return cacheResponseUsed;
    }

    public static in.swiggy.koordinates.core.e c() {
        return location;
    }

    public static boolean d() {
        return isCacheApiCallInProgress;
    }

    public static boolean e() {
        return isFromCache;
    }

    public static void f(boolean z) {
        isCacheApiCallInProgress = z;
    }

    public static void g() {
        cacheResponseUsed = true;
    }

    public static void h(boolean z) {
        isFromCache = z;
    }

    public static void i(Response response, in.swiggy.android.tejas.feature.home.model.configs.b bVar) {
        response.getClass();
        bVar.getClass();
        foodResponse = response;
        params = bVar;
    }

    public static void j(in.swiggy.koordinates.core.e eVar) {
        location = eVar;
    }
}
