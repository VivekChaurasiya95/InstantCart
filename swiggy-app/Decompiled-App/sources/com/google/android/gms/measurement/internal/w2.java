package com.google.android.gms.measurement.internal;

import android.os.Bundle;
import android.os.RemoteException;
import android.text.TextUtils;
import com.google.android.gms.internal.measurement.zzdl;
import java.util.Collections;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes4.dex */
public final class w2 implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f21696a = 0;
    public final /* synthetic */ String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ String f21697c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ zzp f21698d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ boolean f21699e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ u2 f21700f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ Object f21701g;

    public w2(u2 u2Var, String str, String str2, zzp zzpVar, boolean z, zzdl zzdlVar) {
        this.b = str;
        this.f21697c = str2;
        this.f21698d = zzpVar;
        this.f21699e = z;
        this.f21701g = zzdlVar;
        this.f21700f = u2Var;
    }

    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:46:0x00e7 -> B:51:0x00ee). Please report as a decompilation issue!!! */
    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f21696a) {
            case 0:
                zzp zzpVar = this.f21698d;
                String str = this.f21697c;
                String str2 = this.b;
                zzdl zzdlVar = (zzdl) this.f21701g;
                u2 u2Var = this.f21700f;
                Bundle bundle = new Bundle();
                try {
                    try {
                        c0 c0Var = u2Var.f21653e;
                        if (c0Var == null) {
                            u2Var.zzj().f21443g.a(str2, "Failed to get user properties; not connected to service", str);
                            u2Var.u().S(zzdlVar, bundle);
                        } else {
                            bundle = a4.G(c0Var.v0(str2, str, this.f21699e, zzpVar));
                            u2Var.N();
                            u2Var.u().S(zzdlVar, bundle);
                        }
                    } catch (Throwable th) {
                        u2Var.u().S(zzdlVar, bundle);
                        throw th;
                    }
                } catch (RemoteException e2) {
                    u2Var.zzj().f21443g.a(str2, "Failed to get user properties; remote exception", e2);
                    u2Var.u().S(zzdlVar, bundle);
                }
                return;
            default:
                synchronized (((AtomicReference) this.f21701g)) {
                    try {
                        try {
                            u2 u2Var2 = this.f21700f;
                            c0 c0Var2 = u2Var2.f21653e;
                            if (c0Var2 == null) {
                                u2Var2.zzj().f21443g.d("(legacy) Failed to get user properties; not connected to service", null, this.b, this.f21697c);
                                ((AtomicReference) this.f21701g).set(Collections.EMPTY_LIST);
                                ((AtomicReference) this.f21701g).notify();
                                return;
                            } else {
                                if (TextUtils.isEmpty(null)) {
                                    ((AtomicReference) this.f21701g).set(c0Var2.v0(this.b, this.f21697c, this.f21699e, this.f21698d));
                                } else {
                                    ((AtomicReference) this.f21701g).set(c0Var2.g(null, this.b, this.f21697c, this.f21699e));
                                }
                                this.f21700f.N();
                                ((AtomicReference) this.f21701g).notify();
                                return;
                            }
                        } catch (RemoteException e3) {
                            this.f21700f.zzj().f21443g.d("(legacy) Failed to get user properties; remote exception", null, this.b, e3);
                            ((AtomicReference) this.f21701g).set(Collections.EMPTY_LIST);
                            ((AtomicReference) this.f21701g).notify();
                        }
                    } catch (Throwable th2) {
                        ((AtomicReference) this.f21701g).notify();
                        throw th2;
                    }
                }
                break;
        }
    }

    public w2(u2 u2Var, AtomicReference atomicReference, String str, String str2, zzp zzpVar, boolean z) {
        this.f21701g = atomicReference;
        this.b = str;
        this.f21697c = str2;
        this.f21698d = zzpVar;
        this.f21699e = z;
        this.f21700f = u2Var;
    }
}
