package in.swiggy.android.swiggylocation.location;

import android.content.SharedPreferences;
import android.location.LocationManager;
import androidx.appcompat.app.AppCompatActivity;
import com.facebook.appevents.j;
import in.swiggy.android.tejas.feature.address.v2.LocationGps;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlinx.coroutines.flow.f0;
import kotlinx.coroutines.flow.i;

/* JADX INFO: loaded from: classes7.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final AppCompatActivity f64762a;
    public final long b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Lazy f64763c;

    public b(AppCompatActivity appCompatActivity, SharedPreferences sharedPreferences) {
        appCompatActivity.getClass();
        this.f64762a = appCompatActivity;
        this.b = j.U(10L, sharedPreferences.getString("android_gps_last_known_location_time_threshold_in_min", "10")) * 60000;
        this.f64763c = LazyKt.lazy(new in.swiggy.android.searchresults.shimmer.a(this, 10));
    }

    public final kotlinx.coroutines.flow.g a(LocationManager locationManager, LocationGps locationGps) {
        kotlinx.coroutines.flow.g gVarF;
        locationManager.getClass();
        float locAccuracy = locationGps.getLocAccuracy();
        AppCompatActivity appCompatActivity = this.f64762a;
        Lazy lazy = this.f64763c;
        if (locAccuracy <= in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO || locationGps.getLocAttempts() <= 1) {
            com.google.android.gms.location.b bVar = (com.google.android.gms.location.b) lazy.getF87262a();
            bVar.getClass();
            appCompatActivity.getClass();
            gVarF = i.f(new LocationUtilsKt$singleLocation$1(this.b, appCompatActivity, locationManager, bVar, locationGps, null));
        } else {
            com.google.android.gms.location.b bVar2 = (com.google.android.gms.location.b) lazy.getF87262a();
            bVar2.getClass();
            appCompatActivity.getClass();
            gVarF = new f0(new LocationUtilsKt$locationFlow$1(this.b, appCompatActivity, locationManager, bVar2, locationGps, null));
        }
        return i.n(gVarF, in.swiggy.android.commons.utils.f.b().R0());
    }
}
