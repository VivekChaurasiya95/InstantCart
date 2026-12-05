package in.swiggy.android.discovery.utils.cache;

import android.content.SharedPreferences;
import in.swiggy.android.commons.utils.w;
import java.util.concurrent.TimeUnit;
import kotlin.Result;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
public final class f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final SharedPreferences f43139a;
    public in.swiggy.koordinates.core.e b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Long f43140c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public String f43141d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public String f43142e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public boolean f43143f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public dagger.a f43144g;

    public f(SharedPreferences sharedPreferences) {
        sharedPreferences.getClass();
        this.f43139a = sharedPreferences;
    }

    public final boolean a() {
        dagger.a aVar = this.f43144g;
        if (aVar != null) {
            return ((in.swiggy.android.discovery.datamanager.c) ((in.swiggy.android.discovery.pageskeleton.datamanager.b) aVar.get())).f41792i.a().b();
        }
        Intrinsics.l("pageSkeletonDataManager");
        throw null;
    }

    public final long b() {
        Object failure;
        String name;
        Long l2 = this.f43140c;
        if (l2 != null) {
            return l2.longValue();
        }
        try {
            kotlin.k kVar = Result.b;
            TimeUnit timeUnit = TimeUnit.SECONDS;
            String string = this.f43139a.getString("android_food_page_cache_ttl_in_sec", "60");
            if (string == null) {
                string = "";
            }
            failure = Long.valueOf(timeUnit.toMillis(Long.parseLong(string)));
        } catch (Throwable th) {
            kotlin.k kVar2 = Result.b;
            failure = new Result.Failure(th);
        }
        Throwable thA = Result.a(failure);
        if (thA != null) {
            if (f.class.isAnonymousClass()) {
                name = f.class.getName();
                if (name.length() > 23) {
                    name = name.substring(name.length() - 23, name.length());
                }
            } else {
                name = f.class.getSimpleName();
                if (name.length() > 23) {
                    name = name.substring(0, 23);
                }
            }
            w.l(name, thA);
            failure = 60000L;
        }
        long jLongValue = ((Number) failure).longValue();
        this.f43140c = Long.valueOf(jLongValue);
        return jLongValue;
    }
}
