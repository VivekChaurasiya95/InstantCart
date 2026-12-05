package in.swiggy.android.apputils.location;

import android.content.Context;
import android.content.SharedPreferences;
import android.location.LocationManager;
import androidx.concurrent.futures.q;
import com.facebook.appevents.c;
import defpackage.w;
import in.juspay.hyper.constants.LogCategory;
import in.swiggy.android.compass.defaulting.d;
import in.swiggy.koordinates.compass.core.b;
import kotlin.coroutines.g;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.n;
import kotlinx.coroutines.o0;
import kotlinx.coroutines.scheduling.e;
import kotlinx.coroutines.u1;
import kotlinx.coroutines.w1;

/* JADX INFO: loaded from: classes.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final d f30345a;
    public b b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public SharedPreferences f30346c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public Context f30347d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public LocationManager f30348e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public u1 f30349f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final q f30350g;

    public a(d dVar) {
        dVar.getClass();
        this.f30345a = dVar;
        w1 w1VarD = n.d();
        e eVar = o0.f88175a;
        this.f30350g = n.a(g.c(w1VarD, kotlinx.coroutines.scheduling.d.f88225a));
    }

    public final void a() {
        int i2;
        long j2;
        u1 u1Var = this.f30349f;
        if (u1Var != null && u1Var.a()) {
            return;
        }
        Context context = this.f30347d;
        if (context == null) {
            Intrinsics.l(LogCategory.CONTEXT);
            throw null;
        }
        LocationManager locationManager = this.f30348e;
        if (locationManager == null) {
            Intrinsics.l("locationManager");
            throw null;
        }
        if (!c.f(context, locationManager)) {
            return;
        }
        try {
            SharedPreferences sharedPreferences = this.f30346c;
            if (sharedPreferences == null) {
                Intrinsics.l("sharedPreferences");
                throw null;
            }
            String string = sharedPreferences.getString("android_gps_location_sla", "60");
            if (string == null) {
                string = "";
            }
            i2 = Integer.parseInt(string);
            b bVar = this.b;
            if (bVar == null) {
                Intrinsics.l("locationContext");
                throw null;
            }
            in.swiggy.koordinates.compass.core.dataModels.a aVar = (in.swiggy.koordinates.compass.core.dataModels.a) ((in.swiggy.koordinates.compass.impl.c) bVar).f85012h.getValue();
            if (aVar != null) {
                j2 = aVar.f84848c;
            } else {
                SharedPreferences sharedPreferences2 = this.f30346c;
                if (sharedPreferences2 == null) {
                    Intrinsics.l("sharedPreferences");
                    throw null;
                }
                j2 = sharedPreferences2.getLong("GPSLocationHelper.last_fetched_location", 0L);
            }
            long jCurrentTimeMillis = System.currentTimeMillis();
            StringBuilder sbS = w.s(j2, "Last fetched location = ", ", Current time = ");
            sbS.append(jCurrentTimeMillis);
            in.swiggy.android.commons.utils.w.e("GPSLocationHelper", sbS.toString());
            if ((jCurrentTimeMillis - j2) / 60000 > i2) {
                this.f30349f = n.w(this.f30350g, null, null, new GPSLocationHelper$makeGPSRequest$1(this, null), 3);
            }
        } catch (NumberFormatException unused) {
            i2 = Integer.parseInt("60");
        }
    }
}
