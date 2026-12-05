package in.swiggy.android.nux.loginsignup.analytics.locationpermission;

import com.newrelic.agent.android.instrumentation.LogInstrumentation;
import kotlin.Pair;
import kotlin.collections.o0;
import kotlinx.serialization.json.m;
import kotlinx.serialization.json.z;

/* JADX INFO: loaded from: classes.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f60644a;
    public final in.swiggy.android.analytics.interfaces.a b;

    public a(in.swiggy.android.analytics.interfaces.a aVar, String str) {
        str.getClass();
        this.f60644a = str;
        this.b = aVar;
    }

    public final void a() {
        c(LocationPermissionAnalyticsHandlerImpl$Permission.Allowed);
    }

    public final void b() {
        c(LocationPermissionAnalyticsHandlerImpl$Permission.Denied);
    }

    public final void c(LocationPermissionAnalyticsHandlerImpl$Permission locationPermissionAnalyticsHandlerImpl$Permission) {
        z zVar = new z(o0.b(new Pair("location_permission", m.c(locationPermissionAnalyticsHandlerImpl$Permission.getValue()))));
        String string = zVar.toString();
        in.swiggy.android.analytics.interfaces.a aVar = this.b;
        aVar.a(aVar.q(this.f60644a, "impression-location-permission", "-", "-", string));
        LogInstrumentation.d("LocationPermissionAnaly", "sendLocationPermissionImpression: screenName: " + this.f60644a + ", objectName: impression-location-permission, objectValue: -, pos: -, source: " + zVar);
    }
}
