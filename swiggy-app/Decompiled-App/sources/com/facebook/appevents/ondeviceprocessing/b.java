package com.facebook.appevents.ondeviceprocessing;

import com.facebook.appevents.AppEvent;
import com.facebook.k;
import java.util.Set;
import kotlin.collections.x;

/* JADX INFO: loaded from: classes3.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final b f16209a = new b();
    public static final Set b = x.U(new String[]{"fb_mobile_purchase", "StartTrial", "Subscribe"});

    /* JADX WARN: Code duplicated, block: B:12:0x0027  */
    public static final boolean a() {
        boolean zBooleanValue;
        e eVar = e.f16212a;
        Set set = com.facebook.internal.instrument.crashshield.a.f16296a;
        if (set.contains(b.class)) {
            return false;
        }
        try {
            if (k.e(k.a()) || com.facebook.internal.x.l0()) {
                return false;
            }
            if (set.contains(e.class)) {
                zBooleanValue = false;
            } else {
                try {
                    if (e.b == null) {
                        e.b = Boolean.valueOf(eVar.a(k.a()) != null);
                    }
                    Boolean bool = e.b;
                    if (bool != null) {
                        zBooleanValue = bool.booleanValue();
                    } else {
                        zBooleanValue = false;
                    }
                } catch (Throwable th) {
                    com.facebook.internal.instrument.crashshield.a.a(th, e.class);
                }
            }
            return zBooleanValue;
        } catch (Throwable th2) {
            com.facebook.internal.instrument.crashshield.a.a(th2, b.class);
            return false;
        }
    }

    /* JADX WARN: Code duplicated, block: B:15:0x002a  */
    public static final void b(String str, AppEvent appEvent) {
        boolean z;
        boolean z2 = appEvent.f15931c;
        Set set = com.facebook.internal.instrument.crashshield.a.f16296a;
        if (set.contains(b.class)) {
            return;
        }
        try {
            b bVar = f16209a;
            if (set.contains(bVar)) {
                return;
            }
            if (z2) {
                try {
                    if (b.contains(appEvent.f15933e)) {
                        z = true;
                    } else {
                        z = false;
                    }
                } catch (Throwable th) {
                    com.facebook.internal.instrument.crashshield.a.a(th, bVar);
                    return;
                }
            } else {
                z = false;
            }
            if (z2 && !z) {
                return;
            }
            k.c().execute(new com.facebook.appevents.gps.ara.a(str, appEvent, 1));
        } catch (Throwable th2) {
            com.facebook.internal.instrument.crashshield.a.a(th2, b.class);
        }
    }

    public static final void c(String str) {
        if (com.facebook.internal.instrument.crashshield.a.f16296a.contains(b.class)) {
            return;
        }
        try {
            k.c().execute(new a(k.a(), 0, str));
        } catch (Throwable th) {
            com.facebook.internal.instrument.crashshield.a.a(th, b.class);
        }
    }
}
