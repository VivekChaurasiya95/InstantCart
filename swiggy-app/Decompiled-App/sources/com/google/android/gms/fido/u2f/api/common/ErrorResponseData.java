package com.google.android.gms.fido.u2f.api.common;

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
@Deprecated
public class ErrorResponseData extends ResponseData {

    @NonNull
    public static final Parcelable.Creator<ErrorResponseData> CREATOR = new com.google.android.gms.common.moduleinstall.a(26);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ErrorCode f21037a;
    public final String b;

    public ErrorResponseData(int i2, String str) {
        this.f21037a = ErrorCode.toErrorCode(i2);
        this.b = str;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof ErrorResponseData)) {
            return false;
        }
        ErrorResponseData errorResponseData = (ErrorResponseData) obj;
        return j.t(this.f21037a, errorResponseData.f21037a) && j.t(this.b, errorResponseData.b);
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.f21037a, this.b});
    }

    public final String toString() {
        zzaj zzajVarZza = zzak.zza(this);
        zzajVarZza.zza(CLConstants.FIELD_ERROR_CODE, this.f21037a.getCode());
        String str = this.b;
        if (str != null) {
            zzajVarZza.zzb("errorMessage", str);
        }
        return zzajVarZza.toString();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i2) {
        int iE1 = x.e1(20293, parcel);
        int code = this.f21037a.getCode();
        x.d1(parcel, 2, 4);
        parcel.writeInt(code);
        x.Y0(parcel, 3, this.b, false);
        x.f1(iE1, parcel);
    }
}
