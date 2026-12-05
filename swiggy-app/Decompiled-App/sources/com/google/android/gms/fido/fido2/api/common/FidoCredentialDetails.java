package com.google.android.gms.fido.fido2.api.common;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.NonNull;
import com.facebook.appevents.j;
import com.facebook.internal.x;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import java.util.Arrays;

/* JADX INFO: loaded from: classes4.dex */
public class FidoCredentialDetails extends AbstractSafeParcelable {

    @NonNull
    public static final Parcelable.Creator<FidoCredentialDetails> CREATOR = new com.google.android.gms.common.moduleinstall.b(24);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f20979a;
    public final String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final byte[] f20980c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final byte[] f20981d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final boolean f20982e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final boolean f20983f;

    public FidoCredentialDetails(String str, String str2, byte[] bArr, byte[] bArr2, boolean z, boolean z2) {
        this.f20979a = str;
        this.b = str2;
        this.f20980c = bArr;
        this.f20981d = bArr2;
        this.f20982e = z;
        this.f20983f = z2;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof FidoCredentialDetails)) {
            return false;
        }
        FidoCredentialDetails fidoCredentialDetails = (FidoCredentialDetails) obj;
        return j.t(this.f20979a, fidoCredentialDetails.f20979a) && j.t(this.b, fidoCredentialDetails.b) && Arrays.equals(this.f20980c, fidoCredentialDetails.f20980c) && Arrays.equals(this.f20981d, fidoCredentialDetails.f20981d) && this.f20982e == fidoCredentialDetails.f20982e && this.f20983f == fidoCredentialDetails.f20983f;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.f20979a, this.b, this.f20980c, this.f20981d, Boolean.valueOf(this.f20982e), Boolean.valueOf(this.f20983f)});
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i2) {
        int iE1 = x.e1(20293, parcel);
        x.Y0(parcel, 1, this.f20979a, false);
        x.Y0(parcel, 2, this.b, false);
        x.P0(parcel, 3, this.f20980c, false);
        x.P0(parcel, 4, this.f20981d, false);
        x.d1(parcel, 5, 4);
        parcel.writeInt(this.f20982e ? 1 : 0);
        x.d1(parcel, 6, 4);
        parcel.writeInt(this.f20983f ? 1 : 0);
        x.f1(iE1, parcel);
    }
}
