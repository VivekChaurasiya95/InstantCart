package com.moengage.core.internal.ads;

import android.content.Context;
import com.google.android.gms.ads.identifier.AdvertisingIdClient;
import com.google.android.gms.common.GooglePlayServicesNotAvailableException;
import com.google.android.gms.common.GooglePlayServicesRepairableException;
import com.moengage.core.internal.logger.g;
import com.moengage.core.internal.p;
import kotlin.Lazy;

/* JADX INFO: loaded from: classes4.dex */
public abstract class a {
    public static final b a(Context context) {
        context.getClass();
        try {
            AdvertisingIdClient.Info advertisingIdInfo = AdvertisingIdClient.getAdvertisingIdInfo(context);
            advertisingIdInfo.getClass();
            String id = advertisingIdInfo.getId();
            if (id != null && id.length() != 0) {
                return new b(id, advertisingIdInfo.isLimitAdTrackingEnabled() ? 1 : 0);
            }
        } catch (GooglePlayServicesNotAvailableException unused) {
            Lazy lazy = g.f24176c;
            com.moengage.firebase.a.q(1, null, null, new p(3), 6);
        } catch (GooglePlayServicesRepairableException unused2) {
            Lazy lazy2 = g.f24176c;
            com.moengage.firebase.a.q(1, null, null, new p(4), 6);
        } catch (Throwable th) {
            Lazy lazy3 = g.f24176c;
            com.moengage.firebase.a.q(1, th, null, new p(5), 4);
        }
        return null;
    }
}
