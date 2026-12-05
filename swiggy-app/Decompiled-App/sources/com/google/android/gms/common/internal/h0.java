package com.google.android.gms.common.internal;

import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.RemoteException;
import com.google.android.gms.common.ConnectionResult;
import com.newrelic.agent.android.instrumentation.LogInstrumentation;

/* JADX INFO: loaded from: classes.dex */
public final class h0 extends x {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final IBinder f20764g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ f f20765h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h0(f fVar, int i2, IBinder iBinder, Bundle bundle) {
        super(fVar, i2, bundle);
        this.f20765h = fVar;
        this.f20764g = iBinder;
    }

    @Override // com.google.android.gms.common.internal.x
    public final boolean a() {
        IBinder iBinder = this.f20764g;
        try {
            c0.i(iBinder);
            String interfaceDescriptor = iBinder.getInterfaceDescriptor();
            f fVar = this.f20765h;
            if (!fVar.getServiceDescriptor().equals(interfaceDescriptor)) {
                String serviceDescriptor = fVar.getServiceDescriptor();
                LogInstrumentation.w("GmsClient", androidx.camera.camera2.internal.l.w(new StringBuilder(String.valueOf(serviceDescriptor).length() + 34 + String.valueOf(interfaceDescriptor).length()), "service descriptor mismatch: ", serviceDescriptor, " vs. ", interfaceDescriptor));
                return false;
            }
            IInterface iInterfaceCreateServiceInterface = fVar.createServiceInterface(iBinder);
            if (iInterfaceCreateServiceInterface == null || !(fVar.zze(2, 4, iInterfaceCreateServiceInterface) || fVar.zze(3, 4, iInterfaceCreateServiceInterface))) {
                return false;
            }
            fVar.zzn(null);
            b bVarZzk = fVar.zzk();
            Bundle connectionHint = fVar.getConnectionHint();
            if (bVarZzk == null) {
                return true;
            }
            fVar.zzk().onConnected(connectionHint);
            return true;
        } catch (RemoteException unused) {
            LogInstrumentation.w("GmsClient", "service probably died");
            return false;
        }
    }

    @Override // com.google.android.gms.common.internal.x
    public final void b(ConnectionResult connectionResult) {
        f fVar = this.f20765h;
        if (fVar.zzl() != null) {
            fVar.zzl().onConnectionFailed(connectionResult);
        }
        fVar.onConnectionFailed(connectionResult);
    }
}
