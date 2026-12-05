package in.swiggy.android.permission.gps;

import android.content.Context;
import android.location.LocationManager;
import android.os.WorkSource;
import com.google.android.gms.internal.location.zzce;
import com.google.android.gms.location.LocationRequest;
import com.google.android.gms.location.LocationSettingsRequest;
import com.google.android.gms.location.g;
import com.google.android.gms.tasks.Task;
import com.google.firebase.analytics.FirebaseAnalytics;
import java.util.ArrayList;
import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: classes.dex */
public abstract class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Function1 f62165a;
    public final LocationSettingsRequest b;

    public b(Function1 function1) {
        this.f62165a = function1;
        g.a(100);
        LocationRequest locationRequest = new LocationRequest(100, 3600000L, 3600000L, Math.max(0L, 3600000L), Long.MAX_VALUE, Long.MAX_VALUE, Integer.MAX_VALUE, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, true, 3600000L, 0, 0, null, false, new WorkSource(null), null);
        ArrayList arrayList = new ArrayList();
        arrayList.add(locationRequest);
        this.b = new LocationSettingsRequest(arrayList, false, false);
    }

    public abstract Context a();

    public abstract androidx.activity.result.b b();

    public final void c() {
        Context contextA = a();
        Object systemService = contextA != null ? contextA.getSystemService(FirebaseAnalytics.Param.LOCATION) : null;
        LocationManager locationManager = systemService instanceof LocationManager ? (LocationManager) systemService : null;
        if (locationManager != null ? locationManager.isProviderEnabled("gps") : false) {
            this.f62165a.invoke(Boolean.TRUE);
            return;
        }
        Context contextA2 = a();
        if (contextA2 != null) {
            int i2 = com.google.android.gms.location.d.f21146a;
            Task taskCheckLocationSettings = new zzce(contextA2).checkLocationSettings(this.b);
            taskCheckLocationSettings.getClass();
            taskCheckLocationSettings.d(new in.swiggy.android.payment.services.eligibility.a(this, 11));
        }
    }
}
