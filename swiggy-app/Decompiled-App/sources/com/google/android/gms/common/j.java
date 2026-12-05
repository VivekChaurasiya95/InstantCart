package com.google.android.gms.common;

import android.os.Parcel;
import android.os.RemoteException;
import com.google.android.gms.common.internal.c0;
import com.google.android.gms.common.internal.r0;
import com.google.android.gms.internal.common.zzb;
import com.google.android.gms.internal.common.zzc;
import com.newrelic.agent.android.instrumentation.LogInstrumentation;
import java.io.UnsupportedEncodingException;
import java.util.Arrays;

/* JADX INFO: loaded from: classes.dex */
public abstract class j extends zzb implements r0 {
    public static final /* synthetic */ int b = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f20819a;

    public j(byte[] bArr) {
        super("com.google.android.gms.common.internal.ICertData");
        c0.a(bArr.length == 25);
        this.f20819a = Arrays.hashCode(bArr);
    }

    public static byte[] k(String str) {
        try {
            return str.getBytes("ISO-8859-1");
        } catch (UnsupportedEncodingException e2) {
            kotlinx.io.a.d(e2);
            return null;
        }
    }

    public abstract byte[] d();

    public final boolean equals(Object obj) {
        com.google.android.gms.dynamic.a aVarZzd;
        if (obj instanceof r0) {
            try {
                r0 r0Var = (r0) obj;
                if (r0Var.zze() == this.f20819a && (aVarZzd = r0Var.zzd()) != null) {
                    return Arrays.equals(d(), (byte[]) com.google.android.gms.dynamic.b.k(aVarZzd));
                }
            } catch (RemoteException e2) {
                LogInstrumentation.e("GoogleCertificates", "Failed to get Google certificates from remote", e2);
                return false;
            }
        }
        return false;
    }

    public final int hashCode() {
        return this.f20819a;
    }

    @Override // com.google.android.gms.internal.common.zzb
    public final boolean zza(int i2, Parcel parcel, Parcel parcel2, int i3) {
        if (i2 == 1) {
            com.google.android.gms.dynamic.a aVarZzd = zzd();
            parcel2.writeNoException();
            zzc.zze(parcel2, aVarZzd);
        } else {
            if (i2 != 2) {
                return false;
            }
            parcel2.writeNoException();
            parcel2.writeInt(this.f20819a);
        }
        return true;
    }

    @Override // com.google.android.gms.common.internal.r0
    public final com.google.android.gms.dynamic.a zzd() {
        return new com.google.android.gms.dynamic.b(d());
    }

    @Override // com.google.android.gms.common.internal.r0
    public final int zze() {
        return this.f20819a;
    }
}
