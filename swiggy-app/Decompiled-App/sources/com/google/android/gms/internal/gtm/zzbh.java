package com.google.android.gms.internal.gtm;

import android.text.TextUtils;
import com.airbnb.lottie.compose.a;
import com.google.android.gms.analytics.j;
import com.google.gson.internal.c;
import com.newrelic.agent.android.instrumentation.Instrumented;
import com.newrelic.agent.android.instrumentation.LogInstrumentation;
import java.util.HashMap;
import java.util.UUID;

/* JADX INFO: loaded from: classes4.dex */
@Instrumented
public final class zzbh extends j {
    private int zza;

    public zzbh() {
        UUID uuidRandomUUID = UUID.randomUUID();
        int leastSignificantBits = (int) (uuidRandomUUID.getLeastSignificantBits() & 2147483647L);
        if (leastSignificantBits == 0 && (leastSignificantBits = (int) (uuidRandomUUID.getMostSignificantBits() & 2147483647L)) == 0) {
            LogInstrumentation.e("GAv4", "UUID.randomUUID() returned 0.");
            leastSignificantBits = Integer.MAX_VALUE;
        }
        if (leastSignificantBits != 0) {
            this.zza = leastSignificantBits;
        } else {
            c.t("Given Integer is zero");
            throw null;
        }
    }

    public final String toString() {
        HashMap map = new HashMap();
        map.put("screenName", null);
        Boolean bool = Boolean.FALSE;
        map.put("interstitial", bool);
        map.put("automatic", bool);
        a.w(this.zza, map, "screenId", 0, "referrerScreenId");
        map.put("referrerScreenName", null);
        map.put("referrerUri", null);
        return j.zza(map);
    }

    @Override // com.google.android.gms.analytics.j
    public final /* bridge */ /* synthetic */ void zzc(j jVar) {
        zzbh zzbhVar = (zzbh) jVar;
        TextUtils.isEmpty(null);
        int i2 = this.zza;
        if (i2 != 0) {
            zzbhVar.zza = i2;
        }
        TextUtils.isEmpty(null);
        if (TextUtils.isEmpty(null)) {
            return;
        }
        TextUtils.isEmpty(null);
    }

    public final int zzd() {
        return this.zza;
    }
}
