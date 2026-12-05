package com.mixpanel.android.mpmetrics;

import android.os.Bundle;
import com.newrelic.agent.android.instrumentation.LogInstrumentation;
import com.payu.threedsbase.constants.APIConstants;
import java.security.GeneralSecurityException;
import javax.net.ssl.SSLContext;
import javax.net.ssl.SSLSocketFactory;

/* JADX INFO: loaded from: classes4.dex */
public final class o {
    public static boolean v = false;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f23531a;
    public final int b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final boolean f23532c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final long f23533d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f23534e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final int f23535f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final boolean f23536g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final boolean f23537h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public String f23538i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public String f23539j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public String f23540k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public String f23541l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public String f23542m;
    public final int n;
    public final boolean o;
    public final int p;
    public final int q;
    public final boolean r;
    public final boolean s;
    public final String t;
    public final SSLSocketFactory u;

    public o(Bundle bundle) {
        long jFloatValue;
        SSLSocketFactory socketFactory = null;
        try {
            SSLContext sSLContext = SSLContext.getInstance(APIConstants.TLS);
            sSLContext.init(null, null, null);
            socketFactory = sSLContext.getSocketFactory();
        } catch (GeneralSecurityException e2) {
            if (coil3.svg.internal.a.P(4)) {
                LogInstrumentation.i("MixpanelAPI.Conf", "System has no SSL support. Built-in events editor will not be available", e2);
            }
        }
        this.u = socketFactory;
        boolean z = bundle.getBoolean("com.mixpanel.android.MPConfig.EnableDebugLogging", false);
        v = z;
        if (z) {
            coil3.svg.internal.a.f13869a = 2;
        }
        if (bundle.containsKey("com.mixpanel.android.MPConfig.DebugFlushInterval")) {
            coil3.svg.internal.a.a0("MixpanelAPI.Conf", "We do not support com.mixpanel.android.MPConfig.DebugFlushInterval anymore. There will only be one flush interval. Please, update your AndroidManifest.xml.");
        }
        this.f23531a = bundle.getInt("com.mixpanel.android.MPConfig.BulkUploadLimit", 40);
        this.b = bundle.getInt("com.mixpanel.android.MPConfig.FlushInterval", 60000);
        this.n = bundle.getInt("com.mixpanel.android.MPConfig.FlushBatchSize", 50);
        this.o = bundle.getBoolean("com.mixpanel.android.MPConfig.GzipRequestPayload", false);
        this.f23532c = bundle.getBoolean("com.mixpanel.android.MPConfig.FlushOnBackground", true);
        this.f23534e = bundle.getInt("com.mixpanel.android.MPConfig.MinimumDatabaseLimit", 20971520);
        this.f23535f = bundle.getInt("com.mixpanel.android.MPConfig.MaximumDatabaseLimit", Integer.MAX_VALUE);
        bundle.getString("com.mixpanel.android.MPConfig.ResourcePackageName");
        this.f23536g = bundle.getBoolean("com.mixpanel.android.MPConfig.DisableAppOpenEvent", true);
        this.f23537h = bundle.getBoolean("com.mixpanel.android.MPConfig.DisableExceptionHandler", false);
        this.p = bundle.getInt("com.mixpanel.android.MPConfig.MinimumSessionDuration", 10000);
        this.q = bundle.getInt("com.mixpanel.android.MPConfig.SessionTimeoutDuration", Integer.MAX_VALUE);
        this.r = bundle.getBoolean("com.mixpanel.android.MPConfig.UseIpAddressForGeolocation", true);
        this.s = bundle.getBoolean("com.mixpanel.android.MPConfig.RemoveLegacyResidualFiles", false);
        Object obj = bundle.get("com.mixpanel.android.MPConfig.DataExpiration");
        if (obj != null) {
            try {
                if (obj instanceof Integer) {
                    jFloatValue = ((Integer) obj).intValue();
                } else {
                    if (!(obj instanceof Float)) {
                        throw new NumberFormatException(obj.toString() + " is not a number.");
                    }
                    jFloatValue = (long) ((Float) obj).floatValue();
                }
            } catch (Exception e3) {
                coil3.svg.internal.a.x("MixpanelAPI.Conf", "Error parsing com.mixpanel.android.MPConfig.DataExpiration meta-data value", e3);
                jFloatValue = 432000000;
            }
        } else {
            jFloatValue = 432000000;
        }
        this.f23533d = jFloatValue;
        boolean zContainsKey = bundle.containsKey("com.mixpanel.android.MPConfig.UseIpAddressForGeolocation");
        String string = bundle.getString("com.mixpanel.android.MPConfig.EventsEndpoint");
        if (string != null) {
            this.f23538i = zContainsKey ? a(string, this.r) : string;
        } else {
            this.f23538i = a("https://api.mixpanel.com/track/", this.r);
        }
        String string2 = bundle.getString("com.mixpanel.android.MPConfig.PeopleEndpoint");
        if (string2 != null) {
            this.f23539j = zContainsKey ? a(string2, this.r) : string2;
        } else {
            this.f23539j = a("https://api.mixpanel.com/engage/", this.r);
        }
        String string3 = bundle.getString("com.mixpanel.android.MPConfig.GroupsEndpoint");
        if (string3 != null) {
            this.f23540k = zContainsKey ? a(string3, this.r) : string3;
        } else {
            this.f23540k = a("https://api.mixpanel.com/groups/", this.r);
        }
        String string4 = bundle.getString("com.mixpanel.android.MPConfig.FlagsEndpoint");
        if (string4 != null) {
            this.f23541l = string4;
        } else {
            b("https://api.mixpanel.com");
        }
        this.t = bundle.getString("com.mixpanel.android.MPConfig.BackupHost");
        coil3.svg.internal.a.Z("MixpanelAPI.Conf", toString());
    }

    public static String a(String str, boolean z) {
        if (!str.contains("?ip=")) {
            StringBuilder sbZ = androidx.camera.camera2.internal.l.z(str, "?ip=");
            sbZ.append(z ? "1" : "0");
            return sbZ.toString();
        }
        StringBuilder sb = new StringBuilder();
        sb.append(str.substring(0, str.indexOf("?ip=")));
        sb.append("?ip=");
        sb.append(z ? "1" : "0");
        return sb.toString();
    }

    public final void b(String str) {
        this.f23541l = androidx.camera.camera2.internal.l.o(str, "/flags/");
        this.f23542m = androidx.camera.camera2.internal.l.o(str, "/flags/");
    }

    public final String toString() {
        return "Mixpanel (8.5.2) configured with:\n    TrackAutomaticEvents: true\n    BulkUploadLimit " + this.f23531a + "\n    FlushInterval " + this.b + "\n    FlushInterval " + this.n + "\n    DataExpiration " + this.f23533d + "\n    MinimumDatabaseLimit " + this.f23534e + "\n    MaximumDatabaseLimit " + this.f23535f + "\n    DisableAppOpenEvent " + this.f23536g + "\n    EnableDebugLogging " + v + "\n    EventsEndpoint " + this.f23538i + "\n    PeopleEndpoint " + this.f23539j + "\n    GroupsEndpoint " + this.f23540k + "\n    FlagsEndpoint " + this.f23541l + "\n    MinimumSessionDuration: " + this.p + "\n    SessionTimeoutDuration: " + this.q + "\n    DisableExceptionHandler: " + this.f23537h + "\n    FlushOnBackground: " + this.f23532c;
    }
}
