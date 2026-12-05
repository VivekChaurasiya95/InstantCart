package com.google.android.gms.dynamic;

import android.content.Context;
import android.content.pm.PackageManager;
import android.os.IBinder;
import androidx.annotation.NonNull;
import com.google.android.gms.common.internal.c0;

/* JADX INFO: loaded from: classes4.dex */
public abstract class c {
    private final String zza;
    private Object zzb;

    public c(String str) {
        this.zza = str;
    }

    public abstract Object getRemoteCreator(IBinder iBinder);

    @NonNull
    public final Object getRemoteCreatorInstance(@NonNull Context context) throws RemoteCreator$RemoteCreatorException {
        Context contextCreatePackageContext;
        if (this.zzb == null) {
            c0.i(context);
            int i2 = com.google.android.gms.common.e.f20708e;
            try {
                contextCreatePackageContext = context.createPackageContext("com.google.android.gms", 3);
            } catch (PackageManager.NameNotFoundException unused) {
                contextCreatePackageContext = null;
            }
            if (contextCreatePackageContext == null) {
                throw new RemoteCreator$RemoteCreatorException("Could not get remote context.");
            }
            try {
                this.zzb = getRemoteCreator((IBinder) contextCreatePackageContext.getClassLoader().loadClass(this.zza).newInstance());
            } catch (ClassNotFoundException e2) {
                throw new RemoteCreator$RemoteCreatorException("Could not load creator class.", e2);
            } catch (IllegalAccessException e3) {
                throw new RemoteCreator$RemoteCreatorException("Could not access creator.", e3);
            } catch (InstantiationException e4) {
                throw new RemoteCreator$RemoteCreatorException("Could not instantiate creator.", e4);
            }
        }
        return this.zzb;
    }
}
