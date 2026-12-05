package androidx.appcompat.view.menu;

import android.animation.ValueAnimator;
import android.content.Context;
import android.net.Uri;
import android.os.Bundle;
import android.os.RemoteException;
import android.text.TextUtils;
import android.view.View;
import androidx.core.view.m1;
import androidx.core.view.s1;
import com.amazon.identity.auth.device.AuthError;
import com.amazon.identity.auth.device.api.workflow.RequestContext;
import com.amazon.identity.auth.device.interactive.InteractiveListener;
import com.amazon.identity.auth.device.interactive.InteractiveRequestRecord;
import com.google.android.gms.internal.ads.zzbmq;
import com.google.android.gms.internal.ads.zzbui;
import com.google.android.gms.internal.measurement.zzdl;
import com.google.android.gms.measurement.internal.AppMeasurementDynamiteService;
import com.google.android.gms.measurement.internal.a4;
import com.google.android.gms.measurement.internal.b3;
import com.google.android.gms.measurement.internal.f1;
import com.google.android.gms.measurement.internal.r3;
import com.google.android.gms.measurement.internal.u2;
import com.google.android.gms.measurement.internal.u3;
import com.google.android.gms.measurement.internal.x1;
import com.google.android.gms.measurement.internal.zzbh;
import com.google.android.gms.measurement.internal.zzp;
import com.newrelic.agent.android.sessionReplay.compose.ComposeSessionReplayConstants;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Objects;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes3.dex */
public final class f implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f448a;
    public final /* synthetic */ Object b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f449c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Object f450d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Object f451e;

    public /* synthetic */ f(Object obj, Object obj2, Object obj3, Object obj4, int i2) {
        this.f448a = i2;
        this.f451e = obj;
        this.b = obj2;
        this.f449c = obj3;
        this.f450d = obj4;
    }

    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:20:0x00ae -> B:99:0x00b5). Please report as a decompilation issue!!! */
    @Override // java.lang.Runnable
    public final void run() throws Throwable {
        byte[] bArrD = null;
        switch (this.f448a) {
            case 0:
                h hVar = (h) ((f.b) this.f451e).f27420a;
                p pVar = (p) this.f449c;
                g gVar = (g) this.b;
                if (gVar != null) {
                    hVar.z = true;
                    gVar.b.d(false);
                    hVar.z = false;
                }
                if (pVar.isEnabled() && pVar.hasSubMenu()) {
                    ((n) this.f450d).r(pVar, null, 4);
                    return;
                }
                return;
            case 1:
                m1.i((View) this.b, (s1) this.f449c, (androidx.compose.foundation.text.input.internal.n) this.f450d);
                ((ValueAnimator) this.f451e).start();
                return;
            case 2:
                RequestContext requestContext = (RequestContext) this.f451e;
                Uri uri = (Uri) this.f449c;
                Context context = (Context) this.b;
                try {
                    com.amazon.identity.auth.device.d dVar = com.amazon.identity.auth.device.d.getInstance(context);
                    dVar.getClass();
                    String strA = com.amazon.identity.auth.device.d.a(uri);
                    uri.toString();
                    com.amazon.identity.auth.device.c cVar = (com.amazon.identity.auth.device.c) dVar.f14792a.remove(strA);
                    if (cVar != null) {
                        cVar.getOriginalRequest().setRequestContext(requestContext);
                        if (cVar.handleResponse(uri, context)) {
                            return;
                        }
                        dVar.b(cVar, context);
                        return;
                    }
                    String queryParameter = uri.getQueryParameter("state");
                    if (queryParameter == null) {
                        throw new AuthError("Response does not have a state parameter: " + uri.toString(), AuthError.ERROR_TYPE.ERROR_SERVER_REPSONSE);
                    }
                    HashMap map = new HashMap();
                    for (String str : TextUtils.split(queryParameter, "&")) {
                        String[] strArrSplit = TextUtils.split(str, "=");
                        if (strArrSplit != null && strArrSplit.length == 2) {
                            map.put(strArrSplit[0], strArrSplit[1]);
                        }
                    }
                    Iterator it = requestContext.a((String) map.get("InteractiveRequestType"), InteractiveListener.class).iterator();
                    while (it.hasNext()) {
                        ((InteractiveListener) it.next()).onRequestCompletion(context, (InteractiveRequestRecord) this.f450d, uri);
                    }
                    return;
                } catch (Exception unused) {
                    Objects.toString(requestContext.f14733a);
                    return;
                }
            case 3:
                Context context2 = (Context) this.b;
                try {
                    new zzbmq(context2, (String) this.f449c).zza(((com.google.android.gms.ads.f) this.f450d).f20023a, (com.google.android.gms.ads.interstitial.b) this.f451e);
                    return;
                } catch (IllegalStateException e2) {
                    zzbui.zza(context2).zzh(e2, "InterstitialAd.load");
                    return;
                }
            case 4:
                u2 u2VarM = ((AppMeasurementDynamiteService) this.f451e).f21316a.m();
                zzdl zzdlVar = (zzdl) this.b;
                zzbh zzbhVar = (zzbh) this.f449c;
                String str2 = (String) this.f450d;
                u2VarM.v();
                u2VarM.z();
                if (com.google.android.gms.common.d.b.c(((f1) u2VarM.u().b).f21411a, 12451000) == 0) {
                    u2VarM.E(new f(u2VarM, zzbhVar, str2, zzdlVar, 7));
                    return;
                } else {
                    u2VarM.zzj().f21446j.b("Not bundling data. Service unavailable or out of date");
                    u2VarM.u().V(zzdlVar, new byte[0]);
                    return;
                }
            case 5:
                u2 u2VarM2 = ((f1) ((x1) this.f451e).b).m();
                AtomicReference atomicReference = (AtomicReference) this.b;
                String str3 = (String) this.f449c;
                String str4 = (String) this.f450d;
                u2VarM2.v();
                u2VarM2.z();
                u2VarM2.E(new b3(u2VarM2, atomicReference, str3, str4, u2VarM2.O(false)));
                return;
            case 6:
                synchronized (((AtomicReference) this.b)) {
                    try {
                        try {
                            u2 u2Var = (u2) this.f451e;
                            com.google.android.gms.measurement.internal.c0 c0Var = u2Var.f21653e;
                            if (c0Var == null) {
                                u2Var.zzj().f21443g.b("Failed to get trigger URIs; not connected to service");
                                ((AtomicReference) this.b).notify();
                                return;
                            } else {
                                ((AtomicReference) this.b).set(c0Var.a((Bundle) this.f450d, (zzp) this.f449c));
                                ((u2) this.f451e).N();
                                ((AtomicReference) this.b).notify();
                                return;
                            }
                        } catch (RemoteException e3) {
                            ((u2) this.f451e).zzj().f21443g.c("Failed to get trigger URIs; remote exception", e3);
                            ((AtomicReference) this.b).notify();
                        }
                    } catch (Throwable th) {
                        ((AtomicReference) this.b).notify();
                        throw th;
                    }
                }
                break;
            case 7:
                zzdl zzdlVar2 = (zzdl) this.f450d;
                u2 u2Var2 = (u2) this.f451e;
                try {
                    try {
                        com.google.android.gms.measurement.internal.c0 c0Var2 = u2Var2.f21653e;
                        if (c0Var2 == null) {
                            u2Var2.zzj().f21443g.b("Discarding data. Failed to send event to service to bundle");
                            u2Var2.u().V(zzdlVar2, null);
                        } else {
                            bArrD = c0Var2.D((zzbh) this.b, (String) this.f449c);
                            u2Var2.N();
                            u2Var2.u().V(zzdlVar2, bArrD);
                        }
                    } catch (Throwable th2) {
                        u2Var2.u().V(zzdlVar2, bArrD);
                        throw th2;
                    }
                } catch (RemoteException e4) {
                    u2Var2.zzj().f21443g.c("Failed to send event to the service to bundle", e4);
                    u2Var2.u().V(zzdlVar2, bArrD);
                }
                return;
            case 8:
                u2 u2VarM3 = ((AppMeasurementDynamiteService) this.f451e).f21316a.m();
                zzdl zzdlVar3 = (zzdl) this.b;
                String str5 = (String) this.f449c;
                String str6 = (String) this.f450d;
                u2VarM3.v();
                u2VarM3.z();
                u2VarM3.E(new b3(u2VarM3, str5, str6, u2VarM3.O(false), zzdlVar3));
                return;
            default:
                u3 u3Var = ((r3) this.f451e).b;
                a4 a4VarW = u3Var.W();
                String str7 = (String) this.f449c;
                Bundle bundle = (Bundle) this.f450d;
                ((com.google.android.gms.common.util.c) u3Var.zzb()).getClass();
                zzbh zzbhVarI = a4VarW.I(str7, bundle, ComposeSessionReplayConstants.CSS.AUTO, System.currentTimeMillis(), false);
                com.google.android.gms.common.internal.c0.i(zzbhVarI);
                u3Var.n(zzbhVarI, (String) this.b);
                return;
        }
    }

    public /* synthetic */ f(Object obj, Object obj2, Object obj3, Object obj4, boolean z, int i2) {
        this.f448a = i2;
        this.b = obj;
        this.f449c = obj2;
        this.f450d = obj3;
        this.f451e = obj4;
    }
}
