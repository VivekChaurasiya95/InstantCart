package com.google.android.gms.fido.u2f.api.common;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.NonNull;
import com.facebook.internal.x;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.gson.internal.c;
import java.util.Arrays;

/* JADX INFO: loaded from: classes4.dex */
@Deprecated
public class RegisterRequest extends AbstractSafeParcelable {

    @NonNull
    public static final Parcelable.Creator<RegisterRequest> CREATOR = new com.google.android.gms.common.moduleinstall.a(27);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f21041a;
    public final ProtocolVersion b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final byte[] f21042c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f21043d;

    public RegisterRequest(int i2, String str, String str2, byte[] bArr) {
        this.f21041a = i2;
        try {
            this.b = ProtocolVersion.fromString(str);
            this.f21042c = bArr;
            this.f21043d = str2;
        } catch (ProtocolVersion.UnsupportedProtocolException e2) {
            c.q(e2);
            throw null;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof RegisterRequest)) {
            return false;
        }
        RegisterRequest registerRequest = (RegisterRequest) obj;
        if (!Arrays.equals(this.f21042c, registerRequest.f21042c) || this.b != registerRequest.b) {
            return false;
        }
        String str = registerRequest.f21043d;
        String str2 = this.f21043d;
        if (str2 == null) {
            if (str != null) {
                return false;
            }
        } else if (!str2.equals(str)) {
            return false;
        }
        return true;
    }

    public final int hashCode() {
        int iHashCode = ((Arrays.hashCode(this.f21042c) + 31) * 31) + this.b.hashCode();
        String str = this.f21043d;
        return (iHashCode * 31) + (str == null ? 0 : str.hashCode());
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i2) {
        int iE1 = x.e1(20293, parcel);
        x.d1(parcel, 1, 4);
        parcel.writeInt(this.f21041a);
        x.Y0(parcel, 2, this.b.toString(), false);
        x.P0(parcel, 3, this.f21042c, false);
        x.Y0(parcel, 4, this.f21043d, false);
        x.f1(iE1, parcel);
    }
}
