package com.mixpanel.android.mpmetrics;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import java.io.Serializable;
import java.util.HashMap;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes4.dex */
public class SessionReplayBroadcastReceiver extends BroadcastReceiver {
    public static final IntentFilter b;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final t f23493a;

    static {
        IntentFilter intentFilter = new IntentFilter();
        b = intentFilter;
        intentFilter.addAction("com.mixpanel.properties.register");
        intentFilter.addAction("com.mixpanel.properties.unregister");
    }

    public SessionReplayBroadcastReceiver(t tVar) {
        this.f23493a = tVar;
    }

    @Override // android.content.BroadcastReceiver
    public final void onReceive(Context context, Intent intent) {
        HashMap map;
        String action = intent.getAction();
        if (!"com.mixpanel.properties.register".equals(action)) {
            if ("com.mixpanel.properties.unregister".equals(action)) {
                t tVar = this.f23493a;
                if (tVar.h()) {
                    return;
                }
                x xVar = tVar.f23561g;
                synchronized (xVar.f23581g) {
                    if (xVar.f23580f == null) {
                        xVar.g();
                    }
                    xVar.f23580f.remove("$mp_replay_id");
                    xVar.j();
                }
                return;
            }
            return;
        }
        Serializable serializableExtra = intent.getSerializableExtra("data");
        if (serializableExtra instanceof HashMap) {
            try {
                map = (HashMap) serializableExtra;
            } catch (ClassCastException e2) {
                coil3.svg.internal.a.x("SessionReplayBroadcastReceiver", "Failed to cast broadcast extras data to HashMap", e2);
                coil3.svg.internal.a.r("SessionReplayBroadcastReceiver", "Broadcast extras data: " + serializableExtra);
                map = null;
            }
        } else {
            map = null;
        }
        if (map == null || !map.containsKey("$mp_replay_id")) {
            return;
        }
        t tVar2 = this.f23493a;
        if (tVar2.h()) {
            return;
        }
        try {
            tVar2.k(new JSONObject(map));
        } catch (NullPointerException unused) {
            coil3.svg.internal.a.a0("MixpanelAPI.API", "Can't have null keys in the properties of registerSuperPropertiesMap");
        }
    }
}
