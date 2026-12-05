package com.google.android.gms.measurement.internal;

import android.os.RemoteException;
import android.text.TextUtils;
import com.google.android.gms.internal.measurement.zzdl;
import java.util.ArrayList;
import java.util.Collections;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes4.dex */
public final class b3 implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f21351a = 0;
    public final /* synthetic */ String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ String f21352c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ zzp f21353d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ u2 f21354e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ Object f21355f;

    public b3(u2 u2Var, String str, String str2, zzp zzpVar, zzdl zzdlVar) {
        this.b = str;
        this.f21352c = str2;
        this.f21353d = zzpVar;
        this.f21355f = zzdlVar;
        this.f21354e = u2Var;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r7v1, types: [androidx.compose.animation.core.v1, com.google.android.gms.measurement.internal.u2] */
    /* JADX WARN: Type inference failed for: r7v18 */
    /* JADX WARN: Type inference failed for: r7v19 */
    /* JADX WARN: Type inference failed for: r7v2, types: [androidx.compose.animation.core.v1] */
    /* JADX WARN: Type inference failed for: r7v4, types: [androidx.compose.animation.core.v1] */
    /* JADX WARN: Type inference failed for: r7v7 */
    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f21351a) {
            case 0:
                zzp zzpVar = this.f21353d;
                String str = this.f21352c;
                String str2 = this.b;
                zzdl zzdlVar = (zzdl) this.f21355f;
                ?? r7 = this.f21354e;
                ArrayList arrayList = new ArrayList();
                try {
                    try {
                        c0 c0Var = r7.f21653e;
                        if (c0Var == null) {
                            r7.zzj().f21443g.a(str2, "Failed to get conditional properties; not connected to service", str);
                            a4 a4VarU = r7.u();
                            a4VarU.T(zzdlVar, arrayList);
                            r7 = a4VarU;
                        } else {
                            arrayList = a4.q0(c0Var.e(str2, str, zzpVar));
                            r7.N();
                            a4 a4VarU2 = r7.u();
                            a4VarU2.T(zzdlVar, arrayList);
                            r7 = a4VarU2;
                        }
                        return;
                    } catch (RemoteException e2) {
                        r7.zzj().f21443g.d("Failed to get conditional properties; remote exception", str2, str, e2);
                        r7.u().T(zzdlVar, arrayList);
                        return;
                    }
                } catch (Throwable th) {
                    r7.u().T(zzdlVar, arrayList);
                    throw th;
                }
            default:
                synchronized (((AtomicReference) this.f21355f)) {
                    try {
                        try {
                            u2 u2Var = this.f21354e;
                            c0 c0Var2 = u2Var.f21653e;
                            if (c0Var2 == null) {
                                u2Var.zzj().f21443g.d("(legacy) Failed to get conditional properties; not connected to service", null, this.b, this.f21352c);
                                ((AtomicReference) this.f21355f).set(Collections.EMPTY_LIST);
                                ((AtomicReference) this.f21355f).notify();
                                return;
                            } else {
                                if (TextUtils.isEmpty(null)) {
                                    ((AtomicReference) this.f21355f).set(c0Var2.e(this.b, this.f21352c, this.f21353d));
                                } else {
                                    ((AtomicReference) this.f21355f).set(c0Var2.o(null, this.b, this.f21352c));
                                }
                                this.f21354e.N();
                                ((AtomicReference) this.f21355f).notify();
                                return;
                            }
                        } catch (RemoteException e3) {
                            this.f21354e.zzj().f21443g.d("(legacy) Failed to get conditional properties; remote exception", null, this.b, e3);
                            ((AtomicReference) this.f21355f).set(Collections.EMPTY_LIST);
                            ((AtomicReference) this.f21355f).notify();
                        }
                    } catch (Throwable th2) {
                        ((AtomicReference) this.f21355f).notify();
                        throw th2;
                    }
                }
                break;
        }
    }

    public b3(u2 u2Var, AtomicReference atomicReference, String str, String str2, zzp zzpVar) {
        this.f21355f = atomicReference;
        this.b = str;
        this.f21352c = str2;
        this.f21353d = zzpVar;
        this.f21354e = u2Var;
    }
}
