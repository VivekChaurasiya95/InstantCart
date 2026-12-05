package in.swiggy.android.ratingkit;

import android.content.Intent;
import android.content.SharedPreferences;

/* JADX INFO: loaded from: classes6.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final SharedPreferences f62425a;

    public a(SharedPreferences sharedPreferences) {
        sharedPreferences.getClass();
        this.f62425a = sharedPreferences;
    }

    public final void a(Intent intent) {
        int i2;
        intent.getClass();
        if (intent.hasExtra("rating")) {
            String stringExtra = intent.getStringExtra("rating");
            if (stringExtra != null) {
                try {
                    i2 = Integer.parseInt(stringExtra);
                } catch (NumberFormatException unused) {
                    i2 = -1;
                }
            } else {
                i2 = -1;
            }
            long jCurrentTimeMillis = System.currentTimeMillis();
            if (i2 == -1 || i2 >= 4) {
                return;
            }
            this.f62425a.edit().putLong("in_app_review_food_rating_less_than_four", jCurrentTimeMillis).apply();
        }
    }
}
