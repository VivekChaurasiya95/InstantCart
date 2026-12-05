package in.swiggy.android.mndutils;

import android.content.SharedPreferences;

/* JADX INFO: loaded from: classes6.dex */
public final class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final SharedPreferences f57122a;

    public e(SharedPreferences sharedPreferences) {
        sharedPreferences.getClass();
        this.f57122a = sharedPreferences;
    }

    public final void a() {
        if (b()) {
            SharedPreferences sharedPreferences = this.f57122a;
            com.facebook.appevents.internal.e.P(sharedPreferences, "cleared_app_version", 1895);
            if (sharedPreferences.getBoolean("home_old_cache_cleared", false)) {
                return;
            }
            com.bumptech.glide.f.O(new in.swiggy.android.instamart_widgets.pdp.infocard.d(this, 22));
        }
    }

    public final boolean b() {
        return 1895 != this.f57122a.getInt("cleared_app_version", -1);
    }
}
