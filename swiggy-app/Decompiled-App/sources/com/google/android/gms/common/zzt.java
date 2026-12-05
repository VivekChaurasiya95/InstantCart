package com.google.android.gms.common;

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.Parcelable;
import android.os.RemoteException;
import com.facebook.internal.x;
import com.google.android.gms.common.internal.q0;
import com.google.android.gms.common.internal.r0;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.newrelic.agent.android.instrumentation.Instrumented;
import com.newrelic.agent.android.instrumentation.LogInstrumentation;

/* JADX INFO: loaded from: classes4.dex */
@Instrumented
public final class zzt extends AbstractSafeParcelable {
    public static final Parcelable.Creator<zzt> CREATOR = new com.google.android.gms.common.moduleinstall.b(7);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f20917a;
    public final k b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final boolean f20918c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final boolean f20919d;

    public zzt(String str, IBinder iBinder, boolean z, boolean z2) {
        this.f20917a = str;
        k kVar = null;
        if (iBinder != null) {
            try {
                int i2 = j.b;
                IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.common.internal.ICertData");
                com.google.android.gms.dynamic.a aVarZzd = (iInterfaceQueryLocalInterface instanceof r0 ? (r0) iInterfaceQueryLocalInterface : new q0(iBinder, "com.google.android.gms.common.internal.ICertData")).zzd();
                byte[] bArr = aVarZzd == null ? null : (byte[]) com.google.android.gms.dynamic.b.k(aVarZzd);
                if (bArr != null) {
                    kVar = new k(bArr);
                } else {
                    LogInstrumentation.e("GoogleCertificatesQuery", "Could not unwrap certificate");
                }
            } catch (RemoteException e2) {
                LogInstrumentation.e("GoogleCertificatesQuery", "Could not unwrap certificate", e2);
            }
        }
        this.b = kVar;
        this.f20918c = z;
        this.f20919d = z2;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i2) {
        int iE1 = x.e1(20293, parcel);
        x.Y0(parcel, 1, this.f20917a, false);
        k kVar = this.b;
        if (kVar == null) {
            LogInstrumentation.w("GoogleCertificatesQuery", "certificate binder is null");
            kVar = null;
        }
        x.T0(parcel, 2, kVar);
        x.d1(parcel, 3, 4);
        parcel.writeInt(this.f20918c ? 1 : 0);
        x.d1(parcel, 4, 4);
        parcel.writeInt(this.f20919d ? 1 : 0);
        x.f1(iE1, parcel);
    }

    public zzt(String str, k kVar, boolean z, boolean z2) {
        this.f20917a = str;
        this.b = kVar;
        this.f20918c = z;
        this.f20919d = z2;
    }
}
