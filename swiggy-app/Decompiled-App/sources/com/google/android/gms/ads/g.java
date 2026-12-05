package com.google.android.gms.ads;

import com.amazon.identity.auth.device.authorization.RegionUtil;
import com.google.mlkit.common.MlKitException;
import com.newrelic.agent.android.analytics.AnalyticsEvent;
import com.newrelic.agent.android.sessionReplay.compose.ComposeSessionReplayConstants;

/* JADX INFO: loaded from: classes4.dex */
public final class g {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final g f20034h = new g(320, 50, "320x50_mb");

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final g f20035i;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f20036a;
    public final int b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f20037c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public boolean f20038d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f20039e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public boolean f20040f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f20041g;

    static {
        new g(468, 60, "468x60_as");
        new g(320, 100, "320x100_as");
        new g(728, 90, "728x90_as");
        new g(MlKitException.LOW_LIGHT_AUTO_EXPOSURE_COMPUTATION_FAILURE, AnalyticsEvent.EVENT_TYPE_LIMIT, "300x250_as");
        new g(160, 600, "160x600_as");
        new g(-1, -2, "smart_banner");
        new g(-3, -4, "fluid");
        f20035i = new g(0, 0, "invalid");
        new g(50, 50, "50x50_mb");
        new g(-3, 0, "search_v2");
    }

    public g(int i2, int i3, String str) {
        if (i2 < 0 && i2 != -1 && i2 != -3) {
            com.google.gson.internal.c.t(androidx.camera.camera2.internal.l.i(i2, "Invalid width for AdSize: "));
            throw null;
        }
        if (i3 < 0 && i3 != -2 && i3 != -4) {
            com.google.gson.internal.c.t(androidx.camera.camera2.internal.l.i(i3, "Invalid height for AdSize: "));
            throw null;
        }
        this.f20036a = i2;
        this.b = i3;
        this.f20037c = str;
    }

    public final boolean equals(Object obj) {
        if (obj == null) {
            return false;
        }
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof g)) {
            return false;
        }
        g gVar = (g) obj;
        return this.f20036a == gVar.f20036a && this.b == gVar.b && this.f20037c.equals(gVar.f20037c);
    }

    public final int hashCode() {
        return this.f20037c.hashCode();
    }

    public final String toString() {
        return this.f20037c;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public g(int i2, int i3) {
        String strValueOf;
        if (i2 == -1) {
            strValueOf = "FULL";
        } else {
            strValueOf = String.valueOf(i2);
        }
        this(i2, i3, androidx.camera.camera2.internal.l.p(strValueOf, ComposeSessionReplayConstants.CacheKeys.DIMENSION_SEPARATOR, i3 == -2 ? RegionUtil.REGION_STRING_AUTO : String.valueOf(i3), "_as"));
    }
}
