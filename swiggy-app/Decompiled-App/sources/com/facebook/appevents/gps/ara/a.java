package com.facebook.appevents.gps.ara;

import com.facebook.appevents.AppEvent;
import com.facebook.appevents.ondeviceprocessing.RemoteServiceWrapper$EventType;
import com.facebook.appevents.ondeviceprocessing.e;
import java.util.List;
import java.util.Set;
import kotlin.collections.z;

/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class a implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f16039a;
    public final /* synthetic */ String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ AppEvent f16040c;

    public /* synthetic */ a(String str, AppEvent appEvent, int i2) {
        this.f16039a = i2;
        this.b = str;
        this.f16040c = appEvent;
    }

    @Override // java.lang.Runnable
    public final void run() {
        e eVar = e.f16212a;
        int i2 = this.f16039a;
        AppEvent appEvent = this.f16040c;
        String str = this.b;
        switch (i2) {
            case 0:
                if (!com.facebook.internal.instrument.crashshield.a.f16296a.contains(c.class)) {
                    try {
                        c.f16042a.d(str, appEvent);
                    } catch (Throwable th) {
                        com.facebook.internal.instrument.crashshield.a.a(th, c.class);
                        return;
                    }
                    break;
                }
                break;
            default:
                Set set = com.facebook.internal.instrument.crashshield.a.f16296a;
                if (!set.contains(com.facebook.appevents.ondeviceprocessing.b.class)) {
                    try {
                        List listC = z.c(appEvent);
                        if (!set.contains(e.class)) {
                            try {
                                listC.getClass();
                                eVar.b(RemoteServiceWrapper$EventType.CUSTOM_APP_EVENTS, str, listC);
                            } catch (Throwable th2) {
                                com.facebook.internal.instrument.crashshield.a.a(th2, e.class);
                            }
                        }
                    } catch (Throwable th3) {
                        com.facebook.internal.instrument.crashshield.a.a(th3, com.facebook.appevents.ondeviceprocessing.b.class);
                        return;
                    }
                    break;
                }
                break;
        }
    }
}
