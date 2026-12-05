package androidx.work.impl.background.systemalarm;

import android.content.Intent;
import android.os.PowerManager;
import androidx.lifecycle.LifecycleService;
import androidx.work.impl.utils.p;
import androidx.work.impl.utils.q;
import androidx.work.r;
import java.util.LinkedHashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes3.dex */
public class SystemAlarmService extends LifecycleService {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final String f12450c = r.g("SystemAlarmService");

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public h f12451a;
    public boolean b;

    public final void a() {
        this.b = true;
        r.e().a(f12450c, "All commands completed in dispatcher");
        String str = p.f12768a;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        synchronized (q.f12769a) {
            linkedHashMap.putAll(q.b);
        }
        for (Map.Entry entry : linkedHashMap.entrySet()) {
            PowerManager.WakeLock wakeLock = (PowerManager.WakeLock) entry.getKey();
            String str2 = (String) entry.getValue();
            if (wakeLock != null && wakeLock.isHeld()) {
                r.e().h(p.f12768a, "WakeLock held for " + str2);
            }
        }
        stopSelf();
    }

    @Override // androidx.lifecycle.LifecycleService, android.app.Service
    public final void onCreate() {
        super.onCreate();
        h hVar = new h(this);
        this.f12451a = hVar;
        if (hVar.f12484i != null) {
            r.e().c(h.f12476k, "A completion listener for SystemAlarmDispatcher already exists.");
        } else {
            hVar.f12484i = this;
        }
        this.b = false;
    }

    @Override // androidx.lifecycle.LifecycleService, android.app.Service
    public final void onDestroy() {
        super.onDestroy();
        this.b = true;
        h hVar = this.f12451a;
        hVar.getClass();
        r.e().a(h.f12476k, "Destroying SystemAlarmDispatcher");
        hVar.f12479d.f(hVar);
        hVar.f12484i = null;
    }

    @Override // androidx.lifecycle.LifecycleService, android.app.Service
    public final int onStartCommand(Intent intent, int i2, int i3) {
        super.onStartCommand(intent, i2, i3);
        if (this.b) {
            r.e().f(f12450c, "Re-initializing SystemAlarmDispatcher after a request to shut-down.");
            h hVar = this.f12451a;
            hVar.getClass();
            r rVarE = r.e();
            String str = h.f12476k;
            rVarE.a(str, "Destroying SystemAlarmDispatcher");
            hVar.f12479d.f(hVar);
            hVar.f12484i = null;
            h hVar2 = new h(this);
            this.f12451a = hVar2;
            if (hVar2.f12484i != null) {
                r.e().c(str, "A completion listener for SystemAlarmDispatcher already exists.");
            } else {
                hVar2.f12484i = this;
            }
            this.b = false;
        }
        if (intent == null) {
            return 3;
        }
        this.f12451a.a(intent, i3);
        return 3;
    }
}
