package androidx.appcompat.app;

import android.content.DialogInterface;
import android.media.MediaCodec;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import com.newrelic.agent.android.instrumentation.LogInstrumentation;
import java.lang.ref.WeakReference;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.concurrent.atomic.AtomicReference;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes3.dex */
public final class f extends Handler {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f245a;
    public Object b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ f(int i2, Looper looper, Object obj) {
        super(looper);
        this.f245a = i2;
        this.b = obj;
    }

    @Override // android.os.Handler
    public final void handleMessage(Message message) {
        com.google.android.exoplayer2.mediacodec.d dVar = null;
        jSONObject = null;
        jSONObject = null;
        JSONObject jSONObject = null;
        dVar = null;
        dVar = null;
        switch (this.f245a) {
            case 0:
                int i2 = message.what;
                if (i2 == -3 || i2 == -2 || i2 == -1) {
                    ((DialogInterface.OnClickListener) message.obj).onClick((DialogInterface) ((WeakReference) this.b).get(), message.what);
                    return;
                } else {
                    if (i2 != 1) {
                        return;
                    }
                    ((DialogInterface) message.obj).dismiss();
                    return;
                }
            case 1:
                com.google.android.exoplayer2.mediacodec.e eVar = (com.google.android.exoplayer2.mediacodec.e) this.b;
                eVar.getClass();
                int i3 = message.what;
                if (i3 == 0) {
                    com.google.android.exoplayer2.mediacodec.d dVar2 = (com.google.android.exoplayer2.mediacodec.d) message.obj;
                    try {
                        eVar.f17914a.queueInputBuffer(dVar2.f17908a, 0, dVar2.b, dVar2.f17910d, dVar2.f17911e);
                        break;
                    } catch (RuntimeException e2) {
                        AtomicReference atomicReference = eVar.f17916d;
                        while (!atomicReference.compareAndSet(null, e2) && atomicReference.get() == null) {
                        }
                    }
                    dVar = dVar2;
                } else if (i3 == 1) {
                    com.google.android.exoplayer2.mediacodec.d dVar3 = (com.google.android.exoplayer2.mediacodec.d) message.obj;
                    int i4 = dVar3.f17908a;
                    MediaCodec.CryptoInfo cryptoInfo = dVar3.f17909c;
                    long j2 = dVar3.f17910d;
                    int i5 = dVar3.f17911e;
                    try {
                        synchronized (com.google.android.exoplayer2.mediacodec.e.f17913h) {
                            eVar.f17914a.queueSecureInputBuffer(i4, 0, cryptoInfo, j2, i5);
                            break;
                        }
                    } catch (RuntimeException e3) {
                        AtomicReference atomicReference2 = eVar.f17916d;
                        while (!atomicReference2.compareAndSet(null, e3) && atomicReference2.get() == null) {
                        }
                    }
                    dVar = dVar3;
                } else if (i3 != 2) {
                    AtomicReference atomicReference3 = eVar.f17916d;
                    IllegalStateException illegalStateException = new IllegalStateException(String.valueOf(i3));
                    while (!atomicReference3.compareAndSet(null, illegalStateException) && atomicReference3.get() == null) {
                    }
                } else {
                    eVar.f17917e.k();
                }
                if (dVar != null) {
                    ArrayDeque arrayDeque = com.google.android.exoplayer2.mediacodec.e.f17912g;
                    synchronized (arrayDeque) {
                        arrayDeque.add(dVar);
                        break;
                    }
                    return;
                }
                return;
            default:
                int i6 = message.what;
                if (i6 == 0) {
                    ((com.mixpanel.android.mpmetrics.l) this.b).b.getClass();
                    if (coil3.svg.internal.a.P(4)) {
                        LogInstrumentation.i("MixpanelAPI.FeatureFlagManager", "Feature flags are disabled, not fetching.");
                        return;
                    }
                    return;
                }
                if (i6 != 1) {
                    coil3.svg.internal.a.w("MixpanelAPI.FeatureFlagManager", "Unknown message type " + message.what);
                    return;
                }
                Bundle data = message.getData();
                boolean z = data.getBoolean("success");
                String string = data.getString("responseJson");
                String string2 = data.getString("errorMessage");
                if (z && string != null) {
                    try {
                        jSONObject = new JSONObject(string);
                    } catch (JSONException e4) {
                        coil3.svg.internal.a.x("MixpanelAPI.FeatureFlagManager", "Could not parse response JSON string in completeFetch", e4);
                        string2 = "Failed to parse flags response JSON.";
                        z = false;
                    }
                }
                if (!z && string2 != null) {
                    coil3.svg.internal.a.a0("MixpanelAPI.FeatureFlagManager", "Flag fetch failed: ".concat(string2));
                }
                com.mixpanel.android.mpmetrics.l lVar = (com.mixpanel.android.mpmetrics.l) this.b;
                coil3.svg.internal.a.r("MixpanelAPI.FeatureFlagManager", "Completing fetch request. Success: " + z);
                ArrayList arrayList = lVar.f23521i;
                lVar.f23521i = new ArrayList();
                if (!z || jSONObject == null) {
                    coil3.svg.internal.a.a0("MixpanelAPI.FeatureFlagManager", "Flag fetch failed or response missing/invalid. Keeping existing flags (if any).");
                } else {
                    try {
                        HashMap mapQ = coil3.network.g.Q(jSONObject);
                        HashMap mapC = com.mixpanel.android.mpmetrics.l.c(jSONObject);
                        lVar.b(mapQ, mapC);
                        synchronized (lVar.f23519g) {
                            lVar.f23520h = Collections.unmodifiableMap(mapQ);
                            break;
                        }
                        lVar.f23522j = mapC;
                        coil3.svg.internal.a.Z("MixpanelAPI.FeatureFlagManager", "Flags updated: " + lVar.f23520h.size() + " flags loaded, " + mapC.size() + " pending first-time events.");
                    } catch (Exception e5) {
                        coil3.svg.internal.a.x("MixpanelAPI.FeatureFlagManager", "Unexpected error parsing flags response", e5);
                    }
                }
                if (arrayList.isEmpty()) {
                    coil3.svg.internal.a.r("MixpanelAPI.FeatureFlagManager", "No fetch completion handlers to call.");
                    return;
                }
                coil3.svg.internal.a.r("MixpanelAPI.FeatureFlagManager", "Calling " + arrayList.size() + " fetch completion handlers.");
                Iterator it = arrayList.iterator();
                while (it.hasNext()) {
                    if (it.next() != null) {
                        defpackage.e.c();
                        return;
                    }
                }
                return;
        }
    }

    public /* synthetic */ f() {
        this.f245a = 0;
    }
}
