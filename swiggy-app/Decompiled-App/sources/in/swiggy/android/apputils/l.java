package in.swiggy.android.apputils;

import android.content.SharedPreferences;
import kotlin.Lazy;
import kotlin.LazyKt;

/* JADX INFO: loaded from: classes.dex */
public final class l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final SharedPreferences f30342a;
    public final long b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Lazy f30343c;

    public l(SharedPreferences sharedPreferences) {
        sharedPreferences.getClass();
        this.f30342a = sharedPreferences;
        this.b = 240L;
        this.f30343c = LazyKt.lazy(new in.swiggy.android.accounts.components.ui.header.c(this, 4));
        this.b = com.facebook.appevents.j.U(240L, sharedPreferences.getString("android_listing_cache_expiry_default_time_in_seconds", "240"));
    }

    public final long a(Integer num) {
        long jIntValue = num != null ? num.intValue() : 0L;
        return jIntValue <= 0 ? this.b : jIntValue;
    }
}
