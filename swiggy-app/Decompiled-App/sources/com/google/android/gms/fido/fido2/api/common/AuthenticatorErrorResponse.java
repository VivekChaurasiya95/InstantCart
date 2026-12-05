package com.google.android.gms.fido.fido2.api.common;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.NonNull;
import com.facebook.appevents.j;
import com.facebook.internal.x;
import com.google.android.gms.internal.fido.zzaj;
import com.google.android.gms.internal.fido.zzak;
import java.util.Arrays;
import org.npci.upi.security.pinactivitycomponent.CLConstants;

/* JADX INFO: loaded from: classes4.dex */
public class AuthenticatorErrorResponse extends AuthenticatorResponse {

    @NonNull
    public static final Parcelable.Creator<AuthenticatorErrorResponse> CREATOR = new com.google.android.gms.common.moduleinstall.b(20);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ErrorCode f20968a;
    public final String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f20969c;

    public AuthenticatorErrorResponse(int i2, String str, int i3) {
        try {
            this.f20968a = ErrorCode.toErrorCode(i2);
            this.b = str;
            this.f20969c = i3;
        } catch (ErrorCode.UnsupportedErrorCodeException e2) {
            com.google.gson.internal.c.q(e2);
            throw null;
        }
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof AuthenticatorErrorResponse)) {
            return false;
        }
        AuthenticatorErrorResponse authenticatorErrorResponse = (AuthenticatorErrorResponse) obj;
        return j.t(this.f20968a, authenticatorErrorResponse.f20968a) && j.t(this.b, authenticatorErrorResponse.b) && j.t(Integer.valueOf(this.f20969c), Integer.valueOf(authenticatorErrorResponse.f20969c));
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.f20968a, this.b, Integer.valueOf(this.f20969c)});
    }

    public final String toString() {
        zzaj zzajVarZza = zzak.zza(this);
        zzajVarZza.zza(CLConstants.FIELD_ERROR_CODE, this.f20968a.getCode());
        String str = this.b;
        if (str != null) {
            zzajVarZza.zzb("errorMessage", str);
        }
        return zzajVarZza.toString();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i2) {
        int iE1 = x.e1(20293, parcel);
        int code = this.f20968a.getCode();
        x.d1(parcel, 2, 4);
        parcel.writeInt(code);
        x.Y0(parcel, 3, this.b, false);
        x.d1(parcel, 4, 4);
        parcel.writeInt(this.f20969c);
        x.f1(iE1, parcel);
    }
}
