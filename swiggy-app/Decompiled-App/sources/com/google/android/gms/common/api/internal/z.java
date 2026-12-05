package com.google.android.gms.common.api.internal;

import android.app.PendingIntent;
import android.content.DialogInterface;
import android.content.Intent;
import android.os.Bundle;
import android.os.Looper;
import com.google.android.gms.common.ConnectionResult;
import com.google.android.gms.internal.base.zao;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes.dex */
public final class z extends k implements DialogInterface.OnCancelListener {
    public volatile boolean b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final AtomicReference f20678c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final zao f20679d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final com.google.android.gms.common.c f20680e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final androidx.collection.h f20681f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final h f20682g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public z(l lVar, h hVar) {
        super(lVar);
        com.google.android.gms.common.c cVar = com.google.android.gms.common.c.f20694d;
        this.f20678c = new AtomicReference(null);
        this.f20679d = new zao(Looper.getMainLooper());
        this.f20680e = cVar;
        this.f20681f = new androidx.collection.h(0);
        this.f20682g = hVar;
        lVar.g("ConnectionlessLifecycleHelper", this);
    }

    @Override // com.google.android.gms.common.api.internal.k
    public final void c(int i2, int i3, Intent intent) {
        AtomicReference atomicReference = this.f20678c;
        x0 x0Var = (x0) atomicReference.get();
        h hVar = this.f20682g;
        if (i2 != 1) {
            if (i2 == 2) {
                int iC = this.f20680e.c(a(), com.google.android.gms.common.d.f20695a);
                if (iC == 0) {
                    atomicReference.set(null);
                    zao zaoVar = hVar.n;
                    zaoVar.sendMessage(zaoVar.obtainMessage(3));
                    return;
                } else {
                    if (x0Var == null) {
                        return;
                    }
                    if (x0Var.b().b == 18 && iC == 18) {
                        return;
                    }
                }
            }
        } else if (i3 == -1) {
            atomicReference.set(null);
            zao zaoVar2 = hVar.n;
            zaoVar2.sendMessage(zaoVar2.obtainMessage(3));
            return;
        } else if (i3 == 0) {
            if (x0Var != null) {
                ConnectionResult connectionResult = new ConnectionResult(intent != null ? intent.getIntExtra("<<ResolutionFailureErrorDetail>>", 13) : 13, x0Var.b().toString(), null);
                int iA = x0Var.a();
                atomicReference.set(null);
                hVar.j(connectionResult, iA);
                return;
            }
            return;
        }
        if (x0Var != null) {
            ConnectionResult connectionResultB = x0Var.b();
            int iA2 = x0Var.a();
            atomicReference.set(null);
            hVar.j(connectionResultB, iA2);
        }
    }

    @Override // com.google.android.gms.common.api.internal.k
    public final void d(Bundle bundle) {
        if (bundle != null) {
            this.f20678c.set(bundle.getBoolean("resolving_error", false) ? new x0(new ConnectionResult(bundle.getInt("failed_status"), null, (PendingIntent) bundle.getParcelable("failed_resolution")), bundle.getInt("failed_client_id", -1)) : null);
        }
    }

    @Override // com.google.android.gms.common.api.internal.k
    public final void e() {
        if (this.f20681f.isEmpty()) {
            return;
        }
        this.f20682g.f(this);
    }

    @Override // com.google.android.gms.common.api.internal.k
    public final void f(Bundle bundle) {
        x0 x0Var = (x0) this.f20678c.get();
        if (x0Var == null) {
            return;
        }
        bundle.putBoolean("resolving_error", true);
        bundle.putInt("failed_client_id", x0Var.a());
        bundle.putInt("failed_status", x0Var.b().b);
        bundle.putParcelable("failed_resolution", x0Var.b().f20567c);
    }

    @Override // com.google.android.gms.common.api.internal.k
    public final void g() {
        this.b = true;
        if (this.f20681f.isEmpty()) {
            return;
        }
        this.f20682g.f(this);
    }

    @Override // com.google.android.gms.common.api.internal.k
    public final void h() {
        this.b = false;
        h hVar = this.f20682g;
        hVar.getClass();
        synchronized (h.r) {
            try {
                if (hVar.f20633k == this) {
                    hVar.f20633k = null;
                    hVar.f20634l.clear();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // android.content.DialogInterface.OnCancelListener
    public final void onCancel(DialogInterface dialogInterface) {
        ConnectionResult connectionResult = new ConnectionResult(13, null, null);
        AtomicReference atomicReference = this.f20678c;
        x0 x0Var = (x0) atomicReference.get();
        int iA = x0Var == null ? -1 : x0Var.a();
        atomicReference.set(null);
        this.f20682g.j(connectionResult, iA);
    }
}
