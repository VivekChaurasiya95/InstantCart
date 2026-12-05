package in.swiggy.android.mndutils;

import android.content.SharedPreferences;
import in.swiggy.android.tejas.feature.listing.v;

/* JADX INFO: loaded from: classes6.dex */
public final class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final SharedPreferences f57093a;
    public boolean b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f57094c;

    public d(SharedPreferences sharedPreferences) {
        sharedPreferences.getClass();
        this.f57093a = sharedPreferences;
    }

    public final boolean a() {
        SharedPreferences sharedPreferences = this.f57093a;
        String string = sharedPreferences.getString("enable_home_full_screen_fireworks_anim", v.DISABLE_PARALLEL_TRANSFORMATION_DEFAULT);
        if (string == null) {
            string = "";
        }
        boolean zO = com.facebook.appevents.j.O(string, false);
        String string2 = sharedPreferences.getString("home_screen_fireworks_anim_start_time_in_millis", "1584873000000");
        if (string2 == null) {
            string2 = "";
        }
        long jU = com.facebook.appevents.j.U(1584873000000L, string2);
        String string3 = sharedPreferences.getString("home_screen_fireworks_anim_end_time_in_millis", "1584878400000");
        long jU2 = com.facebook.appevents.j.U(1584878400000L, string3 != null ? string3 : "");
        long jCurrentTimeMillis = System.currentTimeMillis();
        return zO && !this.b && ((jU > jCurrentTimeMillis ? 1 : (jU == jCurrentTimeMillis ? 0 : -1)) <= 0 && (jCurrentTimeMillis > jU2 ? 1 : (jCurrentTimeMillis == jU2 ? 0 : -1)) <= 0);
    }
}
