package com.google.android.gms.measurement.internal;

import android.content.pm.PackageManager;
import android.os.SystemClock;
import android.util.Pair;
import com.google.android.gms.ads.identifier.AdvertisingIdClient;
import java.math.BigInteger;
import java.security.MessageDigest;
import java.util.HashMap;
import java.util.Locale;

/* JADX INFO: loaded from: classes4.dex */
public final class e3 extends p3 {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final HashMap f21398e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final com.google.android.exoplayer2.util.s f21399f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final com.google.android.exoplayer2.util.s f21400g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final com.google.android.exoplayer2.util.s f21401h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final com.google.android.exoplayer2.util.s f21402i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final com.google.android.exoplayer2.util.s f21403j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final com.google.android.exoplayer2.util.s f21404k;

    public e3(u3 u3Var) {
        super(u3Var);
        this.f21398e = new HashMap();
        this.f21399f = new com.google.android.exoplayer2.util.s(t(), "last_delete_stale", 0L);
        this.f21400g = new com.google.android.exoplayer2.util.s(t(), "last_delete_stale_batch", 0L);
        this.f21401h = new com.google.android.exoplayer2.util.s(t(), "backoff", 0L);
        this.f21402i = new com.google.android.exoplayer2.util.s(t(), "last_upload", 0L);
        this.f21403j = new com.google.android.exoplayer2.util.s(t(), "last_upload_attempt", 0L);
        this.f21404k = new com.google.android.exoplayer2.util.s(t(), "midnight_offset", 0L);
    }

    @Override // com.google.android.gms.measurement.internal.p3
    public final boolean B() {
        return false;
    }

    public final String C(String str, boolean z) {
        v();
        String str2 = z ? (String) D(str).first : "00000000-0000-0000-0000-000000000000";
        MessageDigest messageDigestJ0 = a4.J0();
        if (messageDigestJ0 == null) {
            return null;
        }
        return String.format(Locale.US, "%032X", new BigInteger(1, messageDigestJ0.digest(str2.getBytes())));
    }

    public final Pair D(String str) {
        f3 f3Var;
        AdvertisingIdClient.Info advertisingIdInfo;
        v();
        f1 f1Var = (f1) this.b;
        com.google.android.gms.common.util.c cVar = f1Var.n;
        f fVar = f1Var.f21416g;
        cVar.getClass();
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        HashMap map = this.f21398e;
        f3 f3Var2 = (f3) map.get(str);
        if (f3Var2 != null && jElapsedRealtime < f3Var2.f21426c) {
            return new Pair(f3Var2.f21425a, Boolean.valueOf(f3Var2.b));
        }
        fVar.getClass();
        long jD = fVar.D(str, t.b) + jElapsedRealtime;
        try {
            try {
                advertisingIdInfo = AdvertisingIdClient.getAdvertisingIdInfo(f1Var.f21411a);
            } catch (PackageManager.NameNotFoundException unused) {
                if (f3Var2 != null && jElapsedRealtime < f3Var2.f21426c + fVar.D(str, t.f21623c)) {
                    return new Pair(f3Var2.f21425a, Boolean.valueOf(f3Var2.b));
                }
                advertisingIdInfo = null;
            }
            if (advertisingIdInfo == null) {
                return new Pair("00000000-0000-0000-0000-000000000000", Boolean.FALSE);
            }
            String id = advertisingIdInfo.getId();
            f3Var = id != null ? new f3(jD, id, advertisingIdInfo.isLimitAdTrackingEnabled()) : new f3(jD, "", advertisingIdInfo.isLimitAdTrackingEnabled());
            map.put(str, f3Var);
            return new Pair(f3Var.f21425a, Boolean.valueOf(f3Var.b));
        } catch (Exception e2) {
            zzj().n.c("Unable to get advertising id", e2);
            f3Var = new f3(jD, "", false);
        }
    }
}
