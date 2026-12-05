package androidx.appcompat.app;

import android.content.Context;
import android.content.IntentFilter;
import android.location.Location;
import android.location.LocationManager;
import android.os.PowerManager;
import android.util.Log;
import java.util.Calendar;

/* JADX INFO: loaded from: classes3.dex */
public final class h0 extends j0 {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ int f262c = 0;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ n0 f263d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Object f264e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h0(n0 n0Var, Context context) {
        super(n0Var);
        this.f263d = n0Var;
        this.f264e = (PowerManager) context.getApplicationContext().getSystemService("power");
    }

    @Override // androidx.appcompat.app.j0
    public final IntentFilter d() {
        switch (this.f262c) {
            case 0:
                IntentFilter intentFilter = new IntentFilter();
                intentFilter.addAction("android.os.action.POWER_SAVE_MODE_CHANGED");
                return intentFilter;
            default:
                IntentFilter intentFilter2 = new IntentFilter();
                intentFilter2.addAction("android.intent.action.TIME_SET");
                intentFilter2.addAction("android.intent.action.TIMEZONE_CHANGED");
                intentFilter2.addAction("android.intent.action.TIME_TICK");
                return intentFilter2;
        }
    }

    @Override // androidx.appcompat.app.j0
    public final void f() {
        int i2 = this.f262c;
        n0 n0Var = this.f263d;
        switch (i2) {
            case 0:
                n0Var.o(true, true);
                break;
            default:
                n0Var.o(true, true);
                break;
        }
    }

    public final int h() {
        Location location;
        boolean z;
        long j2;
        Location lastKnownLocation;
        int i2 = this.f262c;
        Object obj = this.f264e;
        switch (i2) {
            case 0:
                return a0.a((PowerManager) obj) ? 2 : 1;
            default:
                in.swiggy.android.widget.horizontal.rx.dish.revamped.toing.item.compose.factory.a aVar = (in.swiggy.android.widget.horizontal.rx.dish.revamped.toing.item.compose.factory.a) obj;
                w0 w0Var = (w0) aVar.f73384d;
                LocationManager locationManager = (LocationManager) aVar.f73383c;
                if (w0Var.b <= System.currentTimeMillis()) {
                    Context context = (Context) aVar.b;
                    Location lastKnownLocation2 = null;
                    if (com.google.android.gms.ads.y.o(context, "android.permission.ACCESS_COARSE_LOCATION") == 0) {
                        try {
                            lastKnownLocation = locationManager.isProviderEnabled("network") ? locationManager.getLastKnownLocation("network") : null;
                        } catch (Exception e2) {
                            Log.d("TwilightManager", "Failed to get last known location", e2);
                        }
                        location = lastKnownLocation;
                    } else {
                        location = null;
                    }
                    if (com.google.android.gms.ads.y.o(context, "android.permission.ACCESS_FINE_LOCATION") == 0) {
                        try {
                            if (locationManager.isProviderEnabled("gps")) {
                                lastKnownLocation2 = locationManager.getLastKnownLocation("gps");
                            }
                        } catch (Exception e3) {
                            Log.d("TwilightManager", "Failed to get last known location", e3);
                        }
                    }
                    if (lastKnownLocation2 == null || location == null ? lastKnownLocation2 != null : lastKnownLocation2.getTime() > location.getTime()) {
                        location = lastKnownLocation2;
                    }
                    z = false;
                    if (location != null) {
                        long jCurrentTimeMillis = System.currentTimeMillis();
                        if (v0.f327d == null) {
                            v0.f327d = new v0();
                        }
                        v0 v0Var = v0.f327d;
                        v0Var.a(location.getLatitude(), location.getLongitude(), jCurrentTimeMillis - 86400000);
                        v0Var.a(location.getLatitude(), location.getLongitude(), jCurrentTimeMillis);
                        z = v0Var.f329c == 1;
                        long j3 = v0Var.b;
                        long j4 = v0Var.f328a;
                        v0Var.a(location.getLatitude(), location.getLongitude(), jCurrentTimeMillis + 86400000);
                        long j5 = v0Var.b;
                        if (j3 == -1 || j4 == -1) {
                            j2 = jCurrentTimeMillis + 43200000;
                        } else {
                            if (jCurrentTimeMillis > j4) {
                                j3 = j5;
                            } else if (jCurrentTimeMillis > j3) {
                                j3 = j4;
                            }
                            j2 = j3 + 60000;
                        }
                        w0Var.f331a = z;
                        w0Var.b = j2;
                    } else {
                        Log.i("TwilightManager", "Could not get last known location. This is probably because the app does not have any location permissions. Falling back to hardcoded sunrise/sunset values.");
                        int i3 = Calendar.getInstance().get(11);
                        if (i3 < 6 || i3 >= 22) {
                            z = true;
                        }
                    }
                    break;
                } else {
                    z = w0Var.f331a;
                }
                return z ? 2 : 1;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h0(n0 n0Var, in.swiggy.android.widget.horizontal.rx.dish.revamped.toing.item.compose.factory.a aVar) {
        super(n0Var);
        this.f263d = n0Var;
        this.f264e = aVar;
    }
}
