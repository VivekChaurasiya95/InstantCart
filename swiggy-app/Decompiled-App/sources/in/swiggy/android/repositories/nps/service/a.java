package in.swiggy.android.repositories.nps.service;

import android.content.SharedPreferences;
import in.swiggy.android.foodcartcommons.services.c;
import in.swiggy.android.nux.loginlimit.h;
import in.swiggy.android.tejas.feature.listing.v;
import java.util.Date;

/* JADX INFO: loaded from: classes.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public in.swiggy.android.repositories.nps.repository.a f62814a;

    public final boolean a() {
        SharedPreferences sharedPreferences = this.f62814a.f62813a;
        if (c.G(sharedPreferences, "android_show_nps_new", v.DISABLE_PARALLEL_TRANSFORMATION_DEFAULT)) {
            if (sharedPreferences.getInt("android_survey_question_number_local", 1) != sharedPreferences.getInt("android_survey_question_number", 1)) {
                sharedPreferences.edit().putInt("android_survey_question_number_local", sharedPreferences.getInt("android_survey_question_number", 1)).apply();
                return true;
            }
            if (sharedPreferences.getBoolean("nps_took_survey", false)) {
                if (sharedPreferences.getInt("android_nps_local_order_count", 0) == 3) {
                    long j2 = sharedPreferences.getLong("nps_survey_took_date", 0L);
                    if ((j2 != 0 ? h.D(j2, new Date(System.currentTimeMillis()).getTime()) : 0) == 15) {
                    }
                }
            }
            return true;
        }
        return false;
    }
}
