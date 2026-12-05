package com.google.android.gms.common.api.internal;

import android.os.Bundle;
import android.os.DeadObjectException;
import android.os.Looper;
import android.os.Message;
import android.os.RemoteException;
import android.util.SparseIntArray;
import androidx.appcompat.widget.a1;
import com.google.android.gms.common.ConnectionResult;
import com.google.android.gms.common.Feature;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.api.UnsupportedApiCallException;
import com.google.android.gms.internal.base.zao;
import com.newrelic.agent.android.instrumentation.LogInstrumentation;
import com.newrelic.agent.android.payload.PayloadController;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public final class c0 implements com.google.android.gms.common.api.l, com.google.android.gms.common.api.m {
    public final com.google.android.gms.common.api.g b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final a f20607c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final androidx.work.impl.model.c f20608d;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final int f20611g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final o0 f20612h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public boolean f20613i;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final /* synthetic */ h f20617m;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final LinkedList f20606a = new LinkedList();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final HashSet f20609e = new HashSet();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final HashMap f20610f = new HashMap();

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final ArrayList f20614j = new ArrayList();

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public ConnectionResult f20615k = null;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public int f20616l = 0;

    public c0(h hVar, com.google.android.gms.common.api.k kVar) {
        this.f20617m = hVar;
        zao zaoVar = hVar.n;
        com.google.android.gms.common.api.g gVarZaa = kVar.zaa(zaoVar.getLooper(), this);
        this.b = gVarZaa;
        this.f20607c = kVar.getApiKey();
        this.f20608d = new androidx.work.impl.model.c(9);
        this.f20611g = kVar.zab();
        if (gVarZaa.requiresSignIn()) {
            this.f20612h = kVar.zac(hVar.f20627e, zaoVar);
        } else {
            this.f20612h = null;
        }
    }

    public final void a() {
        com.google.android.gms.common.api.g gVar = this.b;
        h hVar = this.f20617m;
        com.google.android.gms.common.internal.c0.d(hVar.n);
        this.f20615k = null;
        j(ConnectionResult.f20565f);
        if (this.f20613i) {
            zao zaoVar = hVar.n;
            a aVar = this.f20607c;
            zaoVar.removeMessages(11, aVar);
            zaoVar.removeMessages(9, aVar);
            this.f20613i = false;
        }
        Iterator it = this.f20610f.values().iterator();
        while (it.hasNext()) {
            try {
                ((l0) it.next()).f20646a.b(gVar, new com.google.android.gms.tasks.i());
            } catch (DeadObjectException unused) {
                onConnectionSuspended(3);
                gVar.disconnect("DeadObjectException thrown while calling register listener method.");
            } catch (RemoteException e2) {
                e = e2;
                LogInstrumentation.e("GoogleApiManager", "Failed to register listener on re-connection.", e);
                it.remove();
            } catch (RuntimeException e3) {
                e = e3;
                LogInstrumentation.e("GoogleApiManager", "Failed to register listener on re-connection.", e);
                it.remove();
            }
        }
        d();
        h();
    }

    public final void b(int i2) {
        com.google.android.gms.common.internal.c0.d(this.f20617m.n);
        this.f20615k = null;
        this.f20613i = true;
        String lastDisconnectMessage = this.b.getLastDisconnectMessage();
        androidx.work.impl.model.c cVar = this.f20608d;
        cVar.getClass();
        StringBuilder sb = new StringBuilder("The connection to Google Play services was lost");
        if (i2 == 1) {
            sb.append(" due to service disconnection.");
        } else if (i2 == 3) {
            sb.append(" due to dead object exception.");
        }
        if (lastDisconnectMessage != null) {
            sb.append(" Last reason for disconnect: ");
            sb.append(lastDisconnectMessage);
        }
        cVar.o(new Status(20, sb.toString(), null, null), true);
        a aVar = this.f20607c;
        h hVar = this.f20617m;
        zao zaoVar = hVar.n;
        zaoVar.sendMessageDelayed(Message.obtain(zaoVar, 9, aVar), 5000L);
        zao zaoVar2 = hVar.n;
        zaoVar2.sendMessageDelayed(Message.obtain(zaoVar2, 11, aVar), PayloadController.PAYLOAD_REQUEUE_PERIOD_MS);
        SparseIntArray sparseIntArray = (SparseIntArray) hVar.f20629g.b;
        synchronized (sparseIntArray) {
            sparseIntArray.clear();
        }
        Iterator it = this.f20610f.values().iterator();
        while (it.hasNext()) {
            ((l0) it.next()).f20647c.run();
        }
    }

    public final boolean c(ConnectionResult connectionResult) {
        synchronized (h.r) {
            try {
                h hVar = this.f20617m;
                boolean z = false;
                if (hVar.f20633k == null || !hVar.f20634l.contains(this.f20607c)) {
                    return false;
                }
                z zVar = hVar.f20633k;
                int i2 = this.f20611g;
                zVar.getClass();
                x0 x0Var = new x0(connectionResult, i2);
                if (a1.D(zVar.f20678c, x0Var)) {
                    zVar.f20679d.post(new androidx.camera.core.impl.utils.futures.j(zVar, x0Var, z, 10));
                }
                return true;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void d() {
        LinkedList linkedList = this.f20606a;
        ArrayList arrayList = new ArrayList(linkedList);
        int size = arrayList.size();
        for (int i2 = 0; i2 < size; i2++) {
            w0 w0Var = (w0) arrayList.get(i2);
            if (!this.b.isConnected()) {
                return;
            }
            if (e(w0Var)) {
                linkedList.remove(w0Var);
            }
        }
    }

    public final boolean e(w0 w0Var) {
        Feature feature;
        if (!(w0Var instanceof j0)) {
            androidx.work.impl.model.c cVar = this.f20608d;
            com.google.android.gms.common.api.g gVar = this.b;
            w0Var.c(cVar, gVar.requiresSignIn());
            try {
                w0Var.d(this);
                return true;
            } catch (DeadObjectException unused) {
                onConnectionSuspended(1);
                gVar.disconnect("DeadObjectException thrown while running ApiCallRunner.");
                return true;
            }
        }
        j0 j0Var = (j0) w0Var;
        Feature[] featureArrF = j0Var.f(this);
        if (featureArrF == null || featureArrF.length == 0) {
            feature = null;
            break;
        }
        Feature[] availableFeatures = this.b.getAvailableFeatures();
        if (availableFeatures == null) {
            availableFeatures = new Feature[0];
        }
        androidx.collection.g gVar2 = new androidx.collection.g(availableFeatures.length);
        for (Feature feature2 : availableFeatures) {
            gVar2.put(feature2.f20572a, Long.valueOf(feature2.a()));
        }
        int length = featureArrF.length;
        int i2 = 0;
        while (true) {
            if (i2 >= length) {
                feature = null;
                break;
            }
            feature = featureArrF[i2];
            Long l2 = (Long) gVar2.get(feature.f20572a);
            if (l2 == null || l2.longValue() < feature.a()) {
                break;
            }
            i2++;
        }
        if (feature == null) {
            androidx.work.impl.model.c cVar2 = this.f20608d;
            com.google.android.gms.common.api.g gVar3 = this.b;
            w0Var.c(cVar2, gVar3.requiresSignIn());
            try {
                w0Var.d(this);
                return true;
            } catch (DeadObjectException unused2) {
                onConnectionSuspended(1);
                gVar3.disconnect("DeadObjectException thrown while running ApiCallRunner.");
                return true;
            }
        }
        String name = this.b.getClass().getName();
        String str = feature.f20572a;
        long jA = feature.a();
        StringBuilder sb = new StringBuilder(name.length() + 53 + String.valueOf(str).length() + 2 + String.valueOf(jA).length() + 2);
        androidx.compose.ui.unit.a.z(sb, name, " could not execute call because it requires feature (", str, ", ");
        sb.append(jA);
        sb.append(").");
        LogInstrumentation.w("GoogleApiManager", sb.toString());
        h hVar = this.f20617m;
        if (!hVar.o || !j0Var.g(this)) {
            j0Var.b(new UnsupportedApiCallException(feature));
            return true;
        }
        d0 d0Var = new d0(this.f20607c, feature);
        ArrayList arrayList = this.f20614j;
        int iIndexOf = arrayList.indexOf(d0Var);
        if (iIndexOf >= 0) {
            d0 d0Var2 = (d0) arrayList.get(iIndexOf);
            hVar.n.removeMessages(15, d0Var2);
            hVar.n.sendMessageDelayed(Message.obtain(hVar.n, 15, d0Var2), 5000L);
        } else {
            arrayList.add(d0Var);
            hVar.n.sendMessageDelayed(Message.obtain(hVar.n, 15, d0Var), 5000L);
            hVar.n.sendMessageDelayed(Message.obtain(hVar.n, 16, d0Var), PayloadController.PAYLOAD_REQUEUE_PERIOD_MS);
            ConnectionResult connectionResult = new ConnectionResult(2, null, null);
            if (!c(connectionResult)) {
                hVar.i(connectionResult, this.f20611g);
            }
        }
        return false;
    }

    public final void f(Status status, Exception exc, boolean z) {
        com.google.android.gms.common.internal.c0.d(this.f20617m.n);
        if ((status == null) == (exc == null)) {
            com.google.gson.internal.c.t("Status XOR exception should be null");
            return;
        }
        Iterator it = this.f20606a.iterator();
        while (it.hasNext()) {
            w0 w0Var = (w0) it.next();
            if (!z || w0Var.f20675a == 2) {
                if (status != null) {
                    w0Var.a(status);
                } else {
                    w0Var.b(exc);
                }
                it.remove();
            }
        }
    }

    public final void g(Status status) {
        com.google.android.gms.common.internal.c0.d(this.f20617m.n);
        f(status, null, false);
    }

    public final void h() {
        h hVar = this.f20617m;
        zao zaoVar = hVar.n;
        a aVar = this.f20607c;
        zaoVar.removeMessages(12, aVar);
        zaoVar.sendMessageDelayed(zaoVar.obtainMessage(12, aVar), hVar.f20624a);
    }

    public final boolean i(boolean z) {
        com.google.android.gms.common.internal.c0.d(this.f20617m.n);
        com.google.android.gms.common.api.g gVar = this.b;
        if (!gVar.isConnected() || !this.f20610f.isEmpty()) {
            return false;
        }
        androidx.work.impl.model.c cVar = this.f20608d;
        if (((Map) cVar.f12620a).isEmpty() && ((Map) cVar.b).isEmpty()) {
            gVar.disconnect("Timing out service connection.");
            return true;
        }
        if (!z) {
            return false;
        }
        h();
        return false;
    }

    public final void j(ConnectionResult connectionResult) {
        HashSet hashSet = this.f20609e;
        Iterator it = hashSet.iterator();
        if (!it.hasNext()) {
            hashSet.clear();
        } else if (it.next() != null) {
            defpackage.e.c();
        } else {
            if (com.facebook.appevents.j.t(connectionResult, ConnectionResult.f20565f)) {
                this.b.getEndpointPackageName();
            }
            throw null;
        }
    }

    public final void k(ConnectionResult connectionResult) {
        com.google.android.gms.common.internal.c0.d(this.f20617m.n);
        com.google.android.gms.common.api.g gVar = this.b;
        String name = gVar.getClass().getName();
        String strValueOf = String.valueOf(connectionResult);
        gVar.disconnect(androidx.camera.camera2.internal.l.w(new StringBuilder(name.length() + 25 + strValueOf.length()), "onSignInFailed for ", name, " with ", strValueOf));
        l(connectionResult, null);
    }

    public final void l(ConnectionResult connectionResult, RuntimeException runtimeException) {
        h hVar = this.f20617m;
        com.google.android.gms.common.internal.c0.d(hVar.n);
        o0 o0Var = this.f20612h;
        if (o0Var != null) {
            o0Var.k();
        }
        com.google.android.gms.common.internal.c0.d(this.f20617m.n);
        this.f20615k = null;
        SparseIntArray sparseIntArray = (SparseIntArray) hVar.f20629g.b;
        synchronized (sparseIntArray) {
            sparseIntArray.clear();
        }
        j(connectionResult);
        if ((this.b instanceof com.google.android.gms.common.internal.service.c) && connectionResult.b != 24) {
            hVar.b = true;
            zao zaoVar = hVar.n;
            zaoVar.sendMessageDelayed(zaoVar.obtainMessage(19), 300000L);
        }
        int i2 = connectionResult.b;
        if (i2 == 4) {
            g(h.q);
            return;
        }
        if (i2 == 25) {
            g(h.d(this.f20607c, connectionResult));
            return;
        }
        LinkedList linkedList = this.f20606a;
        if (linkedList.isEmpty()) {
            this.f20615k = connectionResult;
            return;
        }
        if (runtimeException != null) {
            com.google.android.gms.common.internal.c0.d(hVar.n);
            f(null, runtimeException, false);
            return;
        }
        boolean z = hVar.o;
        a aVar = this.f20607c;
        if (!z) {
            g(h.d(aVar, connectionResult));
            return;
        }
        f(h.d(aVar, connectionResult), null, true);
        if (linkedList.isEmpty() || c(connectionResult) || hVar.i(connectionResult, this.f20611g)) {
            return;
        }
        if (connectionResult.b == 18) {
            this.f20613i = true;
        }
        if (!this.f20613i) {
            g(h.d(aVar, connectionResult));
        } else {
            zao zaoVar2 = hVar.n;
            zaoVar2.sendMessageDelayed(Message.obtain(zaoVar2, 9, aVar), 5000L);
        }
    }

    public final void m(w0 w0Var) {
        com.google.android.gms.common.internal.c0.d(this.f20617m.n);
        boolean zIsConnected = this.b.isConnected();
        LinkedList linkedList = this.f20606a;
        if (zIsConnected) {
            if (e(w0Var)) {
                h();
                return;
            } else {
                linkedList.add(w0Var);
                return;
            }
        }
        linkedList.add(w0Var);
        ConnectionResult connectionResult = this.f20615k;
        if (connectionResult == null || !connectionResult.a()) {
            o();
        } else {
            l(this.f20615k, null);
        }
    }

    public final void n() {
        com.google.android.gms.common.internal.c0.d(this.f20617m.n);
        Status status = h.p;
        g(status);
        this.f20608d.o(status, false);
        for (m mVar : (m[]) this.f20610f.keySet().toArray(new m[0])) {
            m(new u0(mVar, new com.google.android.gms.tasks.i()));
        }
        j(new ConnectionResult(4, null, null));
        com.google.android.gms.common.api.g gVar = this.b;
        if (gVar.isConnected()) {
            gVar.onUserSignOut(new f.b(this));
        }
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    public final void o() {
        h hVar = this.f20617m;
        com.google.android.gms.common.internal.c0.d(hVar.n);
        com.google.android.gms.common.api.g gVar = this.b;
        if (gVar.isConnected() || gVar.isConnecting()) {
            return;
        }
        try {
            int iF = hVar.f20629g.f(hVar.f20627e, gVar);
            if (iF == 0) {
                e0 e0Var = new e0(hVar, gVar, this.f20607c);
                if (gVar.requiresSignIn()) {
                    o0 o0Var = this.f20612h;
                    com.google.android.gms.common.internal.c0.i(o0Var);
                    o0Var.d(e0Var);
                }
                try {
                    gVar.connect(e0Var);
                    return;
                } catch (SecurityException e2) {
                    l(new ConnectionResult(10, null, null), e2);
                    return;
                }
            }
            ConnectionResult connectionResult = new ConnectionResult(iF, null, null);
            String name = gVar.getClass().getName();
            String string = connectionResult.toString();
            StringBuilder sb = new StringBuilder(name.length() + 35 + string.length());
            sb.append("The service for ");
            sb.append(name);
            sb.append(" is not available: ");
            sb.append(string);
            LogInstrumentation.w("GoogleApiManager", sb.toString());
            l(connectionResult, null);
        } catch (IllegalStateException e3) {
            l(new ConnectionResult(10, null, null), e3);
        }
    }

    @Override // com.google.android.gms.common.api.internal.g
    public final void onConnected(Bundle bundle) {
        zao zaoVar = this.f20617m.n;
        if (Looper.myLooper() == zaoVar.getLooper()) {
            a();
        } else {
            zaoVar.post(new androidx.appcompat.app.y(this, 24));
        }
    }

    @Override // com.google.android.gms.common.api.internal.p
    public final void onConnectionFailed(ConnectionResult connectionResult) {
        l(connectionResult, null);
    }

    @Override // com.google.android.gms.common.api.internal.g
    public final void onConnectionSuspended(int i2) {
        zao zaoVar = this.f20617m.n;
        if (Looper.myLooper() == zaoVar.getLooper()) {
            b(i2);
        } else {
            zaoVar.post(new androidx.core.provider.a(this, i2, 3));
        }
    }
}
