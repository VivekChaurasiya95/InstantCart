package com.google.android.gms.ads.internal.client;

import android.content.Context;
import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.RemoteException;
import com.google.android.gms.internal.ads.zzbcv;
import com.google.android.gms.internal.ads.zzbeq;
import com.google.android.gms.internal.ads.zzbfe;

/* JADX INFO: loaded from: classes4.dex */
public abstract class t {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final s0 f20131a;

    static {
        s0 s0Var = null;
        try {
            Object objNewInstance = r.class.getClassLoader().loadClass("com.google.android.gms.ads.internal.ClientApi").getDeclaredConstructor(null).newInstance(null);
            if (objNewInstance instanceof IBinder) {
                IBinder iBinder = (IBinder) objNewInstance;
                IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.ads.internal.client.IClientApi");
                s0Var = iInterfaceQueryLocalInterface instanceof s0 ? (s0) iInterfaceQueryLocalInterface : new s0(iBinder, "com.google.android.gms.ads.internal.client.IClientApi");
            } else {
                com.google.android.gms.ads.internal.util.client.e.e("ClientApi class is not an instance of IBinder.");
            }
        } catch (Exception unused) {
            com.google.android.gms.ads.internal.util.client.e.e("Failed to instantiate ClientApi class.");
        }
        f20131a = s0Var;
    }

    public abstract Object a();

    public abstract Object b(s0 s0Var);

    public abstract Object c();

    public final Object d(Context context, boolean z) {
        boolean z2;
        Object objC;
        Object objB;
        if (!z) {
            com.google.android.gms.ads.internal.util.client.c cVar = u.f20132e.f20133a;
            if (com.google.android.gms.common.d.b.c(context, 12451000) != 0) {
                com.google.android.gms.ads.internal.util.client.e.b("Google Play Services is not available.");
                z = true;
            }
        }
        boolean z3 = false;
        boolean z4 = !(com.google.android.gms.dynamite.e.a(context, "com.google.android.gms.ads.dynamite") <= com.google.android.gms.dynamite.e.d(context, "com.google.android.gms.ads.dynamite", false));
        zzbcv.zza(context);
        if (((Boolean) zzbeq.zza.zze()).booleanValue()) {
            z2 = false;
        } else if (((Boolean) zzbeq.zzb.zze()).booleanValue()) {
            z2 = true;
            z3 = true;
        } else {
            z3 = z | z4;
            z2 = false;
        }
        s0 s0Var = f20131a;
        Object objB2 = null;
        if (z3) {
            if (s0Var != null) {
                try {
                    objB = b(s0Var);
                } catch (RemoteException e2) {
                    com.google.android.gms.ads.internal.util.client.e.f("Cannot invoke local loader using ClientApi class.", e2);
                    objB = null;
                }
                if (objB == null && !z2) {
                    try {
                        objB2 = c();
                    } catch (RemoteException e3) {
                        com.google.android.gms.ads.internal.util.client.e.f("Cannot invoke remote loader.", e3);
                    }
                    objB = objB2;
                }
            } else {
                com.google.android.gms.ads.internal.util.client.e.e("ClientApi class cannot be loaded.");
            }
            objB = null;
            if (objB == null) {
                objB2 = c();
                objB = objB2;
            }
        } else {
            try {
                objC = c();
            } catch (RemoteException e4) {
                com.google.android.gms.ads.internal.util.client.e.f("Cannot invoke remote loader.", e4);
                objC = null;
            }
            if (objC == null) {
                int iIntValue = ((Long) zzbfe.zza.zze()).intValue();
                u uVar = u.f20132e;
                if (uVar.f20135d.nextInt(iIntValue) == 0) {
                    Bundle bundle = new Bundle();
                    bundle.putString("action", "dynamite_load");
                    bundle.putInt("is_missing", 1);
                    com.google.android.gms.ads.internal.util.client.c cVar2 = uVar.f20133a;
                    String str = uVar.f20134c.f20212a;
                    cVar2.getClass();
                    com.google.android.gms.ads.internal.util.client.c.h(context, str, bundle);
                }
            }
            if (objC == null) {
                if (s0Var != null) {
                    try {
                        objB2 = b(s0Var);
                    } catch (RemoteException e5) {
                        com.google.android.gms.ads.internal.util.client.e.f("Cannot invoke local loader using ClientApi class.", e5);
                    }
                } else {
                    com.google.android.gms.ads.internal.util.client.e.e("ClientApi class cannot be loaded.");
                }
                objB = objB2;
            } else {
                objB = objC;
            }
        }
        return objB == null ? a() : objB;
    }
}
