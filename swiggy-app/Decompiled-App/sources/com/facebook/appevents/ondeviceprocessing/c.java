package com.facebook.appevents.ondeviceprocessing;

import android.os.Bundle;
import com.facebook.appevents.AppEvent;
import com.facebook.internal.o;
import com.facebook.internal.q;
import com.newrelic.agent.android.instrumentation.JSONArrayInstrumentation;
import com.payu.threeDS2.constants.LoggingConstants;
import java.util.ArrayList;
import java.util.List;
import java.util.Set;
import kotlin.collections.CollectionsKt;
import org.json.JSONArray;

/* JADX INFO: loaded from: classes3.dex */
public final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final c f16210a = new c();

    public static final Bundle a(RemoteServiceWrapper$EventType remoteServiceWrapper$EventType, String str, List list) {
        if (!com.facebook.internal.instrument.crashshield.a.f16296a.contains(c.class)) {
            try {
                remoteServiceWrapper$EventType.getClass();
                list.getClass();
                Bundle bundle = new Bundle();
                bundle.putString(LoggingConstants.THREE_DS_EVENT, remoteServiceWrapper$EventType.getEventType());
                bundle.putString("app_id", str);
                if (RemoteServiceWrapper$EventType.CUSTOM_APP_EVENTS != remoteServiceWrapper$EventType) {
                    return bundle;
                }
                JSONArray jSONArrayB = f16210a.b(str, list);
                if (jSONArrayB.length() != 0) {
                    bundle.putString("custom_events", JSONArrayInstrumentation.toString(jSONArrayB));
                    return bundle;
                }
            } catch (Throwable th) {
                com.facebook.internal.instrument.crashshield.a.a(th, c.class);
                return null;
            }
        }
        return null;
    }

    public final JSONArray b(String str, List list) {
        Set set = com.facebook.internal.instrument.crashshield.a.f16296a;
        if (set.contains(this)) {
            return null;
        }
        try {
            JSONArray jSONArray = new JSONArray();
            ArrayList<AppEvent> arrayListG0 = CollectionsKt.G0(list);
            com.facebook.appevents.eventdeactivation.b.b(arrayListG0);
            boolean z = false;
            if (!set.contains(this)) {
                try {
                    o oVarK = q.k(str, false);
                    if (oVarK != null) {
                        z = oVarK.f16310a;
                    }
                } catch (Throwable th) {
                    com.facebook.internal.instrument.crashshield.a.a(th, this);
                }
            }
            for (AppEvent appEvent : arrayListG0) {
                boolean z2 = appEvent.f15931c;
                if (!z2 || (z2 && z)) {
                    jSONArray.put(appEvent.f15930a);
                }
            }
            return jSONArray;
        } catch (Throwable th2) {
            com.facebook.internal.instrument.crashshield.a.a(th2, this);
            return null;
        }
    }
}
