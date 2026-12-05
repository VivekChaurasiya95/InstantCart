package com.google.android.gms.fido.u2f.api.common;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.NonNull;
import com.facebook.appevents.j;
import com.facebook.internal.x;
import com.google.android.gms.internal.fido.zzaj;
import com.google.android.gms.internal.fido.zzak;
import com.google.android.gms.internal.fido.zzbf;
import com.google.gson.internal.c;
import java.util.Arrays;

/* JADX INFO: loaded from: classes4.dex */
@Deprecated
public class RegisterResponseData extends ResponseData {

    @NonNull
    public static final Parcelable.Creator<RegisterResponseData> CREATOR = new com.google.android.gms.common.moduleinstall.a(28);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final byte[] f21050a;
    public final ProtocolVersion b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f21051c;

    public RegisterResponseData(String str, String str2, byte[] bArr) {
        this.f21050a = bArr;
        try {
            this.b = ProtocolVersion.fromString(str);
            this.f21051c = str2;
        } catch (ProtocolVersion.UnsupportedProtocolException e2) {
            c.q(e2);
            throw null;
        }
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof RegisterResponseData)) {
            return false;
        }
        RegisterResponseData registerResponseData = (RegisterResponseData) obj;
        return j.t(this.b, registerResponseData.b) && Arrays.equals(this.f21050a, registerResponseData.f21050a) && j.t(this.f21051c, registerResponseData.f21051c);
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.b, Integer.valueOf(Arrays.hashCode(this.f21050a)), this.f21051c});
    }

    public final String toString() {
        zzaj zzajVarZza = zzak.zza(this);
        zzajVarZza.zzb("protocolVersion", this.b);
        zzbf zzbfVarZzd = zzbf.zzd();
        byte[] bArr = this.f21050a;
        zzajVarZza.zzb("registerData", zzbfVarZzd.zze(bArr, 0, bArr.length));
        String str = this.f21051c;
        if (str != null) {
            zzajVarZza.zzb("clientDataString", str);
        }
        return zzajVarZza.toString();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i2) {
        int iE1 = x.e1(20293, parcel);
        x.P0(parcel, 2, this.f21050a, false);
        x.Y0(parcel, 3, this.b.toString(), false);
        x.Y0(parcel, 4, this.f21051c, false);
        x.f1(iE1, parcel);
    }
}
