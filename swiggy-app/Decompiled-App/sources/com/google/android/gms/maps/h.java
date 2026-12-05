package com.google.android.gms.maps;

import android.content.Context;
import android.os.Parcel;
import android.os.RemoteException;
import com.google.android.gms.common.GooglePlayServicesNotAvailableException;
import com.google.android.gms.common.internal.c0;
import com.google.android.gms.internal.maps.zzc;
import com.google.android.gms.internal.maps.zzj;
import com.google.android.gms.internal.maps.zzk;
import com.google.android.gms.maps.model.RuntimeRemoteException;
import com.newrelic.agent.android.instrumentation.LogInstrumentation;

/* JADX INFO: loaded from: classes4.dex */
public abstract class h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static boolean f21191a = false;
    public static MapsInitializer$Renderer b = MapsInitializer$Renderer.LEGACY;

    public static synchronized int a(Context context) {
        try {
            c0.j(context, "Context is null");
            LogInstrumentation.d("h", "preferredRenderer: ".concat("null"));
            if (!f21191a) {
                try {
                    com.google.android.gms.maps.internal.c cVarM0 = androidx.camera.core.impl.utils.executor.i.m0(context);
                    try {
                        com.google.android.gms.maps.internal.a aVarD = cVarM0.d();
                        c0.i(aVarD);
                        in.swiggy.android.utils.toolargetool.d.b = aVarD;
                        Parcel parcelZzJ = cVarM0.zzJ(5, cVarM0.zza());
                        zzk zzkVarZzb = zzj.zzb(parcelZzJ.readStrongBinder());
                        parcelZzJ.recycle();
                        if (in.swiggy.android.widget.clustercard.di.a.f69296a == null) {
                            c0.j(zzkVarZzb, "delegate must not be null");
                            in.swiggy.android.widget.clustercard.di.a.f69296a = zzkVarZzb;
                        }
                        f21191a = true;
                        try {
                            Parcel parcelZzJ2 = cVarM0.zzJ(9, cVarM0.zza());
                            int i2 = parcelZzJ2.readInt();
                            parcelZzJ2.recycle();
                            if (i2 == 2) {
                                b = MapsInitializer$Renderer.LATEST;
                            }
                            com.google.android.gms.dynamic.b bVar = new com.google.android.gms.dynamic.b(context);
                            Parcel parcelZza = cVarM0.zza();
                            zzc.zzg(parcelZza, bVar);
                            parcelZza.writeInt(0);
                            cVarM0.zzc(10, parcelZza);
                        } catch (RemoteException e2) {
                            LogInstrumentation.e("h", "Failed to retrieve renderer type or log initialization.", e2);
                        }
                        LogInstrumentation.d("h", "loadedRenderer: ".concat(String.valueOf(b)));
                    } catch (RemoteException e3) {
                        throw new RuntimeRemoteException(e3);
                    }
                } catch (GooglePlayServicesNotAvailableException e4) {
                    return e4.f20575a;
                }
            }
        } catch (Throwable th) {
            throw th;
        }
        return 0;
    }

    public static synchronized void b(Context context) {
        a(context);
    }
}
