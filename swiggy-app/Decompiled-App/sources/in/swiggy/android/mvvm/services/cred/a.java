package in.swiggy.android.mvvm.services.cred;

import android.content.SharedPreferences;
import com.facebook.appevents.j;

/* JADX INFO: loaded from: classes.dex */
public final class a implements in.swiggy.android.payment.services.interfaces.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final SharedPreferences f57909a;
    public final String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f57910c;

    public a(SharedPreferences sharedPreferences, String str, String str2) {
        this.f57909a = sharedPreferences;
        this.b = str;
        this.f57910c = str2;
    }

    public final void a() {
        SharedPreferences sharedPreferences = this.f57909a;
        String str = this.f57910c;
        if (sharedPreferences.contains(str)) {
            androidx.compose.ui.unit.a.s(sharedPreferences, str);
        }
        String str2 = this.b;
        if (sharedPreferences.contains(str2)) {
            androidx.compose.ui.unit.a.s(sharedPreferences, str2);
        }
    }

    public final boolean b() {
        SharedPreferences sharedPreferences = this.f57909a;
        String str = this.f57910c;
        if (!sharedPreferences.contains(str)) {
            return true;
        }
        if (!in.swiggy.android.widget.instamart.grid.di.a.n(sharedPreferences).getCredEnabled()) {
            return false;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        float f2 = jCurrentTimeMillis - sharedPreferences.getLong(str, jCurrentTimeMillis);
        return f2 == in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO || f2 / 60000.0f >= ((float) j.U(1440L, sharedPreferences.getString("cred_eligibility_threshold_in_minutes", "1440")));
    }
}
