package in.swiggy.android.mndutils;

import android.content.SharedPreferences;
import in.swiggy.android.commons.utils.w;
import java.util.concurrent.TimeUnit;
import kotlin.Result;

/* JADX INFO: loaded from: classes.dex */
public final class f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final SharedPreferences f57123a;
    public in.swiggy.koordinates.core.e b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Long f57124c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public Boolean f57125d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f57126e;

    public f(SharedPreferences sharedPreferences) {
        sharedPreferences.getClass();
        this.f57123a = sharedPreferences;
    }

    public final long a() {
        Object failure;
        Long l2 = this.f57124c;
        if (l2 != null) {
            return l2.longValue();
        }
        try {
            kotlin.k kVar = Result.b;
            TimeUnit timeUnit = TimeUnit.SECONDS;
            String string = this.f57123a.getString("android_home_page_v2_cache_ttl_in_sec", "60");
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
            w.l("HomeDiscoveryCacheUtils", thA);
            failure = 60000L;
        }
        long jLongValue = ((Number) failure).longValue();
        this.f57124c = Long.valueOf(jLongValue);
        return jLongValue;
    }
}
